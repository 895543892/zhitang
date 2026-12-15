/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import static com.zkcarl.zhitang.Log.doLog;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import androidx.annotation.RequiresApi;

public class Flash {
    static private final String LOG_ID = "Flash";

    private interface Flasher {
        void on();

        void off();

        void end();
    };

    @SuppressWarnings("deprecation")
    static private class oldflash implements Flasher {
        private Camera.Parameters parameters;
        private Camera mCamera;

        @SuppressWarnings("deprecation")
        oldflash(Context context) {
            try {
                mCamera = Camera.open();
                SurfaceTexture dummy = new SurfaceTexture(0);
                mCamera.setPreviewTexture(dummy);
                parameters = mCamera.getParameters();
            } catch (Throwable e) {
                mCamera = null;
                Log.stack(LOG_ID, "oldflash open", e);
            }
        }

        @SuppressWarnings("deprecation")
        public void on() {
            {
                if (doLog) {
                    Log.i(LOG_ID, "Flash on");
                }
                ;
            }
            ;
            if (mCamera == null)
                return;
            try {
                mCamera.reconnect();
                // noinspection deprecation
                parameters.setFlashMode(Camera.Parameters.FLASH_MODE_TORCH);
                // noinspection deprecation
                mCamera.setParameters(parameters);
                mCamera.startPreview();
            } catch (Throwable e) {
                Log.stack(LOG_ID, "oldflash on", e);
            }
        }

        @SuppressWarnings("deprecation")
        public void off() {
            if (mCamera == null)
                return;
            {
                if (doLog) {
                    Log.i(LOG_ID, "Flash off");
                }
                ;
            }
            ;
            try {
                // noinspection deprecation
                parameters = mCamera.getParameters();
                // noinspection deprecation
                parameters.setFlashMode(Camera.Parameters.FLASH_MODE_OFF);
                // noinspection deprecation
                mCamera.setParameters(parameters);
                mCamera.stopPreview();
            } catch (Throwable e) {
                Log.stack(LOG_ID, "oldflash off", e);
            }
        }

        @SuppressWarnings("deprecation")
        public void end() {
            if (mCamera == null)
                return;
            mCamera.release();
            mCamera = null;

        }
    };

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    static class flash23 implements Flasher {

        private CameraManager camManager;
        String cameraId = null;

        public void end() {

        };

        @RequiresApi(api = Build.VERSION_CODES.M)
        flash23(Context context) {
            try {
                camManager = (CameraManager) context.getSystemService(Context.CAMERA_SERVICE);
                if (camManager != null) {
                    var camas = camManager.getCameraIdList();
                    if (camas != null && camas.length > 0) {
                        for (var c : camas) {
                            CameraCharacteristics cha = camManager.getCameraCharacteristics(c);
                            if (cha.get(CameraCharacteristics.FLASH_INFO_AVAILABLE)) {
                                cameraId = c;
                                break;
                            }
                        }
                        if (cameraId == null) {
                            {
                                if (doLog) {
                                    Log.i(LOG_ID, "No cameraId=");
                                }
                                ;
                            }
                            ;
                            cameraId = camas[0];
                        }

                        {
                            if (doLog) {
                                Log.i(LOG_ID, "cameraId=" + cameraId);
                            }
                            ;
                        }
                        ;
                    }

                }
            } catch (CameraAccessException e) {
                Log.stack(LOG_ID, "flash23 init", e);
            }
        }

        @RequiresApi(api = Build.VERSION_CODES.M)
        void set(boolean val) {
            try {
                if (cameraId != null) {
                    {
                        if (doLog) {
                            Log.i(LOG_ID, "set(" + val + ")");
                        }
                        ;
                    }
                    ;
                    camManager.setTorchMode(cameraId, val);
                } else {
                    {
                        if (doLog) {
                            Log.i(LOG_ID, "cameraID==null");
                        }
                        ;
                    }
                    ;
                }
            } catch (Throwable e) {
                Log.stack(LOG_ID, "flash23 set", e);
            }
        }

        @RequiresApi(api = Build.VERSION_CODES.M)
        public void on() {
            set(true);
        }

        @RequiresApi(api = Build.VERSION_CODES.M)
        public void off() {
            set(false);
        }
    };

    static public boolean hasFlash(Context context) {
        try {
            if (context.getPackageManager().hasSystemFeature(PackageManager.FEATURE_CAMERA_ANY)
                    && context.getPackageManager().hasSystemFeature(
                            PackageManager.FEATURE_CAMERA_FLASH)) {
                // this device has a camera
                {
                    if (doLog) {
                        Log.i(LOG_ID, "Can Flash");
                    }
                    ;
                }
                ;
                return true;
            } else {
                {
                    if (doLog) {
                        Log.i(LOG_ID, "Can not Flash");
                    }
                    ;
                }
                ;
                // no camera on this device
                return false;
            }
        } catch (Throwable e) {
            Log.stack(LOG_ID, "hasFlash", e);
            return false;
        }
    }

    static final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    static boolean onflag = false;
    static volatile boolean stopflash = false;;
    static Flasher flash = null;
    static Runnable flashmore = () -> {
        if (stopflash)
            return;
        // com.zkcarl.zhitang.Applic.RunOnUiThread(()-> {
        var wasflash = flash;
        if (wasflash != null) {
            if (onflag) {
                wasflash.off();
            } else
                wasflash.on();
            onflag = !onflag;
        }
        // });
    };
    static ScheduledFuture<?> flashschedule = null;
    static volatile int remainingFlashes = -1; // -1 means unlimited

    static void start(Context context, long period) {
        start(context, period, -1); // -1 = unlimited flashes
    }

    static void start(Context context, long period, int flashCount) {
        dostop(); // Prevent zombie schedules: Stop any existing flash first

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
            flash = new flash23(context);
        } else {
            flash = new oldflash(context);
        }

        stopflash = false;
        onflag = false; // Reset to ensure we start with ON
        remainingFlashes = flashCount; // -1 for unlimited, or specific count

        // Ensure safe minimum period
        if (period < 50)
            period = 50;
        flashschedule = scheduler.scheduleAtFixedRate(() -> {
            if (stopflash)
                return;
            var wasflash = flash;
            if (wasflash != null) {
                if (onflag) {
                    wasflash.off();
                    // Count only when turning off (one complete on+off cycle)
                    if (remainingFlashes > 0) {
                        remainingFlashes--;
                        if (remainingFlashes <= 0) {
                            stopflash = true;
                            if (flashschedule != null) {
                                flashschedule.cancel(false);
                            }
                        }
                    }
                } else {
                    wasflash.on();
                }
                onflag = !onflag;
            }
        }, 0, period, TimeUnit.MILLISECONDS);
    }

    static private synchronized void dostop() {
        if (doLog) {
            Log.i(LOG_ID, "stop");
        }
        ;
        stopflash = true;
        onflag = true;
        if (flashschedule != null) {
            flashschedule.cancel(true);
            flashschedule = null;
            onflag = true;
            // {if(doLog) {Log.i(LOG_ID,"cancel");};};
        }
        if (flash != null) {
            // com.zkcarl.zhitang.Applic.RunOnUiThread(()-> {
            flash.off();
            flash.end();
            flash = null;
            // });
            {
                if (doLog) {
                    Log.i(LOG_ID, "endstop");
                }
                ;
            }
            ;
        }
    }

    static void stop() {
        Applic.scheduler.schedule(Flash::dostop, 0, TimeUnit.MILLISECONDS);
    }
}
