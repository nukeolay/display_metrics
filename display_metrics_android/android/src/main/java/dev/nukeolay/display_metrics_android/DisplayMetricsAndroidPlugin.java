package dev.nukeolay.display_metrics_android;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import android.view.Display;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

public final class DisplayMetricsAndroidPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private MethodChannel channel;
    private DisplayManager displayManager;

    @Override
    public void onAttachedToEngine(FlutterPluginBinding binding) {
        displayManager = (DisplayManager) binding.getApplicationContext()
                .getSystemService(Context.DISPLAY_SERVICE);
        channel = new MethodChannel(binding.getBinaryMessenger(), "display_metrics");
        channel.setMethodCallHandler(this);
    }

    @Override
    public void onDetachedFromEngine(FlutterPluginBinding binding) {
        channel.setMethodCallHandler(null);
        channel = null;
        displayManager = null;
    }

    @Override
    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        switch (call.method) {
            case "getSize":
                result.success(getPrimaryMetrics(true));
                break;
            case "getResolution":
                result.success(getPrimaryMetrics(false));
                break;
            case "getDisplays":
                result.success(getDisplays());
                break;
            default:
                result.notImplemented();
        }
    }

    private static Map<String, Number> dimensions(Number width, Number height) {
        Map<String, Number> values = new HashMap<>();
        values.put("width", width);
        values.put("height", height);
        return values;
    }

    private Map<String, Number> getPrimaryMetrics(boolean sizeInInches) {
        for (Display display : displayManager.getDisplays()) {
            if (display.getDisplayId() != Display.DEFAULT_DISPLAY) {
                continue;
            }
            DisplayMetrics metrics = readMetrics(display);
            if (metrics != null) {
                if (sizeInInches) {
                    return dimensions((double) (metrics.widthPixels / metrics.xdpi),
                            (double) (metrics.heightPixels / metrics.ydpi));
                }
                return dimensions(metrics.widthPixels, metrics.heightPixels);
            }
        }
        return sizeInInches ? dimensions(0.0, 0.0) : dimensions(0, 0);
    }

    private List<Map<String, Object>> getDisplays() {
        List<Map<String, Object>> displays = new ArrayList<>();
        for (Display display : displayManager.getDisplays()) {
            DisplayMetrics metrics = readMetrics(display);
            if (metrics == null) {
                continue;
            }
            Map<String, Object> values = new HashMap<>();
            values.put("size", dimensions(metrics.widthPixels / metrics.xdpi,
                    metrics.heightPixels / metrics.ydpi));
            values.put("resolution", dimensions(metrics.widthPixels, metrics.heightPixels));
            values.put("isPrimary", display.getDisplayId() == Display.DEFAULT_DISPLAY);
            displays.add(values);
        }
        return displays;
    }

    @SuppressWarnings("deprecation")
    private static DisplayMetrics readMetrics(Display display) {
        DisplayMetrics metrics = new DisplayMetrics();
        display.getRealMetrics(metrics);
        return metrics.xdpi == 0 || metrics.ydpi == 0 ? null : metrics;
    }
}
