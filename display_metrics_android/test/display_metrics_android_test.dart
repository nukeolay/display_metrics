import 'package:display_metrics_android/display_metrics_android.dart';
import 'package:flutter/services.dart';
import 'package:flutter_test/flutter_test.dart';

void main() {
  TestWidgetsFlutterBinding.ensureInitialized();

  const channel = MethodChannel('display_metrics');
  final messenger =
      TestDefaultBinaryMessengerBinding.instance.defaultBinaryMessenger;
  final plugin = DisplayMetricsAndroid();

  tearDown(() => messenger.setMockMethodCallHandler(channel, null));

  test('decodes Android display dimensions and primary flag', () async {
    const size = {'width': 2.5, 'height': 4.0};
    const resolution = {'width': 1000, 'height': 2000};
    messenger.setMockMethodCallHandler(channel, (call) async {
      return switch (call.method) {
        'getSize' => size,
        'getResolution' => resolution,
        'getDisplays' => [
            {'size': size, 'resolution': resolution, 'isPrimary': true},
          ],
        _ => throw MissingPluginException(call.method),
      };
    });

    expect(await plugin.getSize(), const Size(2.5, 4));
    expect(await plugin.getResolution(), const Size(1000, 2000));
    final display = (await plugin.getDisplays()).single;
    expect(display.physicalSize, const Size(2.5, 4));
    expect(display.resolution, const Size(1000, 2000));
    expect(display.isPrimary, isTrue);
  });

  test('returns an empty list when Android reports no valid displays',
      () async {
    messenger.setMockMethodCallHandler(channel, (call) async => []);
    expect(await plugin.getDisplays(), isEmpty);
  });
}
