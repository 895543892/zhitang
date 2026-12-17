# Xiaomi xms-wearable AAR

`xms-wearable-lib_1.4_release.aar` — official phone-side interconnect SDK from Xiaomi’s Vela demo zip (not redistributed by Maven).

- Source zip: `https://cdn.cnbj3-fusion.fds.api.mi-img.com/quickapp-vela/interconnect_dev_test_demo.zip`
- Path inside zip: `interconnect_dev_test_demo/libs/xms-wearable-lib_1.4_release.aar`
- Expected SHA-256: `9C40FD1C5409BB948523D503AF71E2978AE522C35636AFE7D64F474C0F6BC195`

Re-fetch if missing:

```powershell
curl.exe -L -o $env:TEMP\interconnect_dev_test_demo.zip `
  https://cdn.cnbj3-fusion.fds.api.mi-img.com/quickapp-vela/interconnect_dev_test_demo.zip
tar -xf $env:TEMP\interconnect_dev_test_demo.zip -C $env:TEMP\interconnect_demo
Copy-Item $env:TEMP\interconnect_demo\interconnect_dev_test_demo\libs\xms-wearable-lib_1.4_release.aar `
  Common\libs\xms-wearable-lib_1.4_release.aar
```
