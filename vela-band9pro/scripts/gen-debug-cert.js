#!/usr/bin/env node
/**
 * Generate local debug signing certs for aiot-toolkit (not committed).
 */
const fs = require('fs');
const path = require('path');
const { spawnSync } = require('child_process');

const root = path.join(__dirname, '..', 'sign', 'debug');
const keyPath = path.join(root, 'private.pem');
const certPath = path.join(root, 'certificate.pem');

if (fs.existsSync(keyPath) && fs.existsSync(certPath)) {
  console.log('debug certs already present:', root);
  process.exit(0);
}

fs.mkdirSync(root, { recursive: true });

const candidates = [
  'openssl',
  path.join('C:', 'Program Files', 'Git', 'usr', 'bin', 'openssl.exe'),
  path.join('C:', 'Program Files (x86)', 'Git', 'usr', 'bin', 'openssl.exe'),
];

for (const bin of candidates) {
  const r = spawnSync(
    bin,
    [
      'req',
      '-newkey',
      'rsa:2048',
      '-nodes',
      '-keyout',
      keyPath,
      '-x509',
      '-days',
      '3650',
      '-out',
      certPath,
      '-subj',
      '/CN=zhitang-band-debug',
    ],
    { encoding: 'utf8' }
  );
  if (r.status === 0) {
    console.log('generated debug certs via openssl:', root);
    process.exit(0);
  }
}

console.error(
  'OpenSSL not found. Install Git for Windows (includes openssl) or run:\n' +
    '  openssl req -newkey rsa:2048 -nodes -keyout sign/debug/private.pem -x509 -days 3650 -out sign/debug/certificate.pem -subj "/CN=zhitang-band-debug"'
);
process.exit(1);
