package com.probe.fiftymp;

import android.app.Activity;
import android.graphics.ImageFormat;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.SessionConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import android.widget.TextView;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends Activity {
    private static final String TAG = "Probe50MP";
    private static final String PARAMS =
            "first-entrance=true;samsungcamera=true;factorytest=false;shootingmode=1;"
                    + "recording-fps=0;sw-vdis=false;video-beautyface=false;vtmode=0;"
                    + "operation_mode=none;ssm_shot_mode=0;recording_dr_mode=sdr;"
                    + "sw-super_vdis=false;stream_type=0;";

    private TextView tv;
    private final StringBuilder sb = new StringBuilder();
    private CameraManager mgr;
    private CameraDevice dev;
    private String camId;
    private HandlerThread th;
    private Handler h;
    private int step;
    private boolean have8160;
    private Method setParamsMethod;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        tv = new TextView(this);
        tv.setTextSize(1, 10);
        tv.setPadding(24, 24, 24, 24);
        setContentView(tv);
        th = new HandlerThread("probe");
        th.start();
        h = new Handler(th.getLooper());
        append("probe start sdk " + Build.VERSION.SDK_INT);
        if (checkSelfPermission(android.Manifest.permission.CAMERA) == PERMISSION_GRANTED) {
            start();
        } else {
            requestPermissions(new String[]{android.Manifest.permission.CAMERA}, 1);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (grantResults.length > 0 && grantResults[0] == PERMISSION_GRANTED) {
            start();
        } else {
            append("camera permission denied");
        }
    }

    private void append(final String s) {
        Log.i(TAG, s);
        sb.append(s).append('\n');
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                tv.setText(sb);
            }
        });
    }

    private void start() {
        mgr = (CameraManager) getSystemService(CAMERA_SERVICE);
        try {
            for (String id : mgr.getCameraIdList()) {
                Integer f = mgr.getCameraCharacteristics(id).get(CameraCharacteristics.LENS_FACING);
                if (f != null && f == CameraCharacteristics.LENS_FACING_BACK) {
                    camId = id;
                    break;
                }
            }
        } catch (Exception e) {
            append("list err " + e);
            return;
        }
        append("open " + camId);
        try {
            mgr.openCamera(camId, new CameraDevice.StateCallback() {
                @Override
                public void onOpened(CameraDevice c) {
                    dev = c;
                    dumpMap();
                    next();
                }

                @Override
                public void onDisconnected(CameraDevice c) {
                    append("disconnected");
                }

                @Override
                public void onError(CameraDevice c, int error) {
                    append("open error " + error);
                }
            }, h);
        } catch (Exception e) {
            append("open err " + e);
        }
    }

    private void dumpMap() {
        try {
            StreamConfigurationMap m = mgr.getCameraCharacteristics(camId)
                    .get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            append("map jpeg " + maxOf(m.getOutputSizes(ImageFormat.JPEG)));
            append("map jpeg hi " + maxOf(m.getHighResolutionOutputSizes(ImageFormat.JPEG)));
            append("map raw " + maxOf(m.getOutputSizes(ImageFormat.RAW_SENSOR)));
            append("map priv " + maxOf(m.getOutputSizes(ImageFormat.PRIVATE)));
        } catch (Exception e) {
            append("map err " + e);
        }
        try {
            CameraCharacteristics.Key<int[]> k =
                    new CameraCharacteristics.Key<>("samsung.android.request.availableSessionKeys", int[].class);
            int[] ids = mgr.getCameraCharacteristics(camId).get(k);
            append("sessionKeyIds " + Arrays.toString(ids));
        } catch (Exception e) {
            append("sessionKeys err " + e);
        }
    }

    private String maxOf(Size[] a) {
        if (a == null || a.length == 0) {
            return "none";
        }
        Size mx = a[0];
        for (Size s : a) {
            if ((long) s.getWidth() * s.getHeight() > (long) mx.getWidth() * mx.getHeight()) {
                mx = s;
            }
        }
        return mx.getWidth() + "x" + mx.getHeight() + " n=" + a.length;
    }

    private void next() {
        final int s = step++;
        switch (s) {
            case 0:
                testSession(4080, 3060, ImageFormat.JPEG, false);
                break;
            case 1:
                testSession(8160, 6120, ImageFormat.JPEG, false);
                break;
            case 2:
                probeMethods();
                break;
            case 3:
                testSession(8160, 6120, ImageFormat.JPEG, true);
                break;
            case 4:
                if (have8160) {
                    testCapture(8160, 6120, ImageFormat.JPEG, false);
                } else {
                    append("skip jpeg capture");
                    next();
                }
                break;
            case 5:
                if (have8160) {
                    testCapture(8160, 6120, ImageFormat.RAW_SENSOR, true);
                } else {
                    append("skip raw capture");
                    next();
                }
                break;
            default:
                append("DONE have8160=" + have8160);
        }
    }

    private void testSession(final int w, final int h, final int fmt, final boolean params) {
        if (dev == null) {
            append("no device");
            return;
        }
        try {
            final ImageReader ir = ImageReader.newInstance(w, h, fmt, 2);
            ArrayList<Surface> surfaces = new ArrayList<>();
            surfaces.add(ir.getSurface());
            SessionConfiguration sc = new SessionConfiguration(SessionConfiguration.SESSION_REGULAR, surfaces, h,
                    new CameraDevice.StateCallback() {
                        @Override
                        public void onConfigured(CameraDevice c) {
                            append("config PASS " + w + "x" + h + " fmt" + fmt + (params ? " +params" : ""));
                            if (w == 8160) {
                                have8160 = true;
                            }
                            next();
                        }

                        @Override
                        public void onConfigureFailed(CameraDevice c) {
                            append("config FAIL " + w + "x" + h + " fmt" + fmt + (params ? " +params" : ""));
                            next();
                        }
                    });
            if (params) {
                sc.setSessionParameters(buildParams());
            }
            dev.createCaptureSession(sc);
        } catch (Exception e) {
            append("sess exc " + w + "x" + h + " " + e);
            next();
        }
    }

    private void testCapture(final int w, final int h, final int fmt, final boolean raw) {
        if (dev == null) {
            append("no device");
            next();
            return;
        }
        try {
            final ImageReader ir = ImageReader.newInstance(w, h, fmt, 3);
            final boolean[] done = {false};
            final CameraDevice cd = dev;
            ir.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() {
                @Override
                public void onImageAvailable(ImageReader r) {
                    if (done[0]) {
                        return;
                    }
                    Image img = r.acquireLatestImage();
                    if (img != null) {
                        append((raw ? "RAWCAP " : "CAP ") + img.getWidth() + "x" + img.getHeight()
                                + " fmt" + img.getFormat());
                        img.close();
                    } else {
                        append("cap null");
                    }
                    done[0] = true;
                    ir.close();
                    next();
                }
            }, h);
            ArrayList<Surface> surfaces = new ArrayList<>();
            surfaces.add(ir.getSurface());
            SessionConfiguration sc = new SessionConfiguration(SessionConfiguration.SESSION_REGULAR, surfaces, h,
                    new CameraDevice.StateCallback() {
                        @Override
                        public void onConfigured(final CameraDevice c) {
                            append("cap session PASS " + w + "x" + h + (raw ? " raw" : " jpeg"));
                            if (w == 8160) {
                                have8160 = true;
                            }
                            try {
                                CaptureRequest.Builder b = c.createCaptureRequest(
                                        raw ? CameraDevice.TEMPLATE_RAW : CameraDevice.TEMPLATE_STILL_CAPTURE);
                                b.addTarget(ir.getSurface());
                                if (!raw) {
                                    b.set(CaptureRequest.JPEG_QUALITY, (byte) 95);
                                }
                                c.capture(b.build(), null, h);
                                h.postDelayed(new Runnable() {
                                    @Override
                                    public void run() {
                                        if (done[0]) {
                                            return;
                                        }
                                        done[0] = true;
                                        append("cap timeout " + w + "x" + h);
                                        ir.close();
                                        next();
                                    }
                                }, 8000);
                            } catch (Exception e) {
                                if (done[0]) {
                                    return;
                                }
                                done[0] = true;
                                append("capture exc " + e);
                                ir.close();
                                next();
                            }
                        }

                        @Override
                        public void onConfigureFailed(CameraDevice c) {
                            if (done[0]) {
                                return;
                            }
                            done[0] = true;
                            append("cap session FAIL " + w + "x" + h + (raw ? " raw" : " jpeg"));
                            ir.close();
                            next();
                        }
                    });
            sc.setSessionParameters(buildParams());
            cd.createCaptureSession(sc);
        } catch (Exception e) {
            append("cap sess exc " + e);
            next();
        }
    }

    private void probeMethods() {
        Class<?>[] classes = {CameraDevice.class};
        try {
            classes = new Class<?>[]{Class.forName("android.hardware.camera2.impl.CameraDeviceImpl"), CameraDevice.class};
        } catch (Exception e) {
            append("cls err " + e);
        }
        for (Class<?> cls : classes) {
            try {
                for (Method m : cls.getDeclaredMethods()) {
                    String n = m.getName().toLowerCase();
                    if (n.contains("aram") || n.contains("session")) {
                        append("M " + cls.getSimpleName() + "." + m.getName() + Arrays.toString(m.getParameterTypes()));
                    }
                    if ((m.getName().equals("setParameters")
                            || m.getName().equals("setCameraParameter")
                            || m.getName().equals("setCameraParameters"))
                            && m.getParameterTypes().length == 1
                            && m.getParameterTypes()[0] == String.class) {
                        setParamsMethod = m;
                    }
                }
            } catch (Exception e) {
                append("enum err " + cls + " " + e);
            }
        }
        if (setParamsMethod != null) {
            try {
                setParamsMethod.setAccessible(true);
                Object r = setParamsMethod.invoke(dev, PARAMS);
                append("invoke " + setParamsMethod.getName() + " -> " + r);
            } catch (Exception e) {
                append("invoke err " + e);
            }
        } else {
            append("no String setParameters found");
        }
        next();
    }

    private CaptureRequest buildParams() {
        CaptureRequest.Builder b = dev.createCaptureRequest(CameraDevice.TEMPLATE_PREVIEW);
        try {
            b.set(new CaptureRequest.Key<Integer>("samsung.android.control.shootingMode", Integer.class), 1);
            append("param shootingMode ok");
        } catch (Exception e) {
            append("param shootingMode err " + e);
        }
        try {
            b.set(new CaptureRequest.Key<Integer>("samsung.android.sensor.streamType", Integer.class), 0);
            append("param streamType ok");
        } catch (Exception e) {
            append("param streamType err " + e);
        }
        return b.build();
    }
}
