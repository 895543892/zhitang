import importlib.util
from pathlib import Path
import tempfile
import unittest
from unittest.mock import patch

BASE = Path(__file__).resolve().parents[1]


def module():
    spec = importlib.util.spec_from_file_location('release_contract', BASE / 'release-contract.py')
    loaded = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(loaded)
    return loaded


contract = module()


class ReleaseContract(unittest.TestCase):
    def test_current_source_passes(self):
        contract.check_source()

    def test_signing_pin_matches_everyone_keystore(self):
        pins = contract.allowed_signing_pins()
        self.assertTrue(pins)
        # everyone.keystore is gitignored; CI checkouts have no local signing material.
        if not contract.DEFAULT_KEYSTORE.is_file():
            self.skipTest('Common/everyone.keystore not present (gitignored)')
        contract.check_signing_pin()
        digest = contract.keystore_sha256(
            contract.DEFAULT_KEYSTORE, 'IDontKnow', 'thealias'
        )
        self.assertIn(digest, pins)

    def test_forbidden_identity_scan_passes(self):
        contract.check_forbidden_identity()

    def test_apk_names_must_use_zhitang_prefix(self):
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            (root / 'other-1.0.apk').write_bytes(b'not-an-apk')
            with self.assertRaisesRegex(ValueError, 'must start with'):
                contract.check_apks(root)

    def test_version_name_change_requires_higher_code(self):
        with patch.object(contract, 'version', return_value=('9.9', contract.LAST_PUBLISHED_CODE)):
            with patch.object(contract, 'check_signing_pin'):
                with patch.object(contract, 'check_forbidden_identity'):
                    with self.assertRaisesRegex(ValueError, 'must exceed'):
                        contract.check_source()

    def test_version_code_must_not_go_backwards(self):
        with patch.object(contract, 'version', return_value=('1.0', contract.LAST_PUBLISHED_CODE - 1)):
            with patch.object(contract, 'check_signing_pin'):
                with patch.object(contract, 'check_forbidden_identity'):
                    with self.assertRaisesRegex(ValueError, 'below last published'):
                        contract.check_source()


if __name__ == '__main__':
    unittest.main()
