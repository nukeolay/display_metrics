package dev.nukeolay.display_metrics_android;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import android.view.Display;

import java.util.List;
import java.util.Map;

import org.junit.Before;
import org.junit.Test;
import org.mockito.ArgumentCaptor;

import io.flutter.embedding.engine.plugins.FlutterPlugin.FlutterPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

public class DisplayMetricsAndroidPluginTest {
    private final DisplayMetricsAndroidPlugin plugin = new DisplayMetricsAndroidPlugin();
    private final DisplayManager manager = mock(DisplayManager.class);
    private final FlutterPluginBinding binding = mock(FlutterPluginBinding.class);
    private final BinaryMessenger messenger = mock(BinaryMessenger.class);

    @Before
    public void attach() {
        Context context = mock(Context.class);
        when(context.getSystemService(Context.DISPLAY_SERVICE)).thenReturn(manager);
        when(binding.getApplicationContext()).thenReturn(context);
        when(binding.getBinaryMessenger()).thenReturn(messenger);
        plugin.onAttachedToEngine(binding);
    }

    @Test
    public void returnsValidDisplaysInOrderAndUsesPrimaryForLegacyMethods() {
        Display external = display(1, 200, 200);
        Display invalid = display(2, 0, 100);
        Display primary = display(Display.DEFAULT_DISPLAY, 400, 500);
        when(manager.getDisplays()).thenReturn(new Display[]{external, invalid, primary});

        List<?> displays = (List<?>) invoke("getDisplays");
        assertEquals(2, displays.size());
        Map<?, ?> first = (Map<?, ?>) displays.get(0);
        assertEquals(false, first.get("isPrimary"));
        assertDimensions(first.get("size"), 5.0f, 10.0f);
        Map<?, ?> second = (Map<?, ?>) displays.get(1);
        assertEquals(true, second.get("isPrimary"));
        assertDimensions(second.get("size"), 2.5f, 4.0f);
        assertDimensions(second.get("resolution"), 1000, 2000);
        assertDimensions(invoke("getSize"), 2.5, 4.0);
        assertDimensions(invoke("getResolution"), 1000, 2000);
    }

    @Test
    public void returnsZerosWhenPrimaryIsInvalidOrMissing() {
        Display invalid = display(Display.DEFAULT_DISPLAY, 300, 0);
        Display external = display(1, 200, 200);
        when(manager.getDisplays()).thenReturn(new Display[]{invalid, external});
        assertEquals(1, ((List<?>) invoke("getDisplays")).size());
        assertDimensions(invoke("getSize"), 0.0, 0.0);
        assertDimensions(invoke("getResolution"), 0, 0);

        when(manager.getDisplays()).thenReturn(new Display[0]);
        assertEquals(0, ((List<?>) invoke("getDisplays")).size());
        assertDimensions(invoke("getSize"), 0.0, 0.0);
        assertDimensions(invoke("getResolution"), 0, 0);
    }

    @Test
    public void rejectsUnknownCallsAndUnregistersHandlerOnDetach() {
        MethodChannel.Result result = mock(MethodChannel.Result.class);
        plugin.onMethodCall(new MethodCall("unknown", null), result);
        verify(result).notImplemented();
        plugin.onDetachedFromEngine(binding);
        verify(messenger).setMessageHandler("display_metrics", null);
    }

    private Object invoke(String method) {
        MethodChannel.Result result = mock(MethodChannel.Result.class);
        plugin.onMethodCall(new MethodCall(method, null), result);
        ArgumentCaptor<Object> value = ArgumentCaptor.forClass(Object.class);
        verify(result).success(value.capture());
        return value.getValue();
    }

    private static void assertDimensions(Object value, Number width, Number height) {
        Map<?, ?> dimensions = (Map<?, ?>) value;
        assertEquals(width, dimensions.get("width"));
        assertEquals(height, dimensions.get("height"));
    }

    @SuppressWarnings("deprecation")
    private static Display display(int id, float xdpi, float ydpi) {
        Display display = mock(Display.class);
        when(display.getDisplayId()).thenReturn(id);
        doAnswer(call -> {
            DisplayMetrics metrics = call.getArgument(0);
            metrics.widthPixels = 1000;
            metrics.heightPixels = 2000;
            metrics.xdpi = xdpi;
            metrics.ydpi = ydpi;
            return null;
        }).when(display).getRealMetrics(any(DisplayMetrics.class));
        return display;
    }
}
