import 'package:flutter/services.dart';

class FlashlightPlugin {
  static const MethodChannel _channel = MethodChannel('flashlight_plugin');

  static Future<void> onLight() async {
    await _channel.invokeMethod('onLight');
  }
}