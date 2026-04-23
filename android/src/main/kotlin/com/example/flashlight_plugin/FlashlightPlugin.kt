package com.example.flashlight_plugin // <-- ПЕРЕВІР, ЩОБ ТУТ БУВ ТВІЙ ПАКЕТ!

import android.content.Context
import android.hardware.camera2.CameraManager
import androidx.annotation.NonNull

import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.plugin.common.MethodCall
import io.flutter.plugin.common.MethodChannel
import io.flutter.plugin.common.MethodChannel.MethodCallHandler
import io.flutter.plugin.common.MethodChannel.Result

class FlashlightPlugin: FlutterPlugin, MethodCallHandler {
  private lateinit var channel : MethodChannel
  private lateinit var context: Context
  private var isFlashlightOn = false // Змінна-перемикач стану ліхтарика

  override fun onAttachedToEngine(@NonNull flutterPluginBinding: FlutterPlugin.FlutterPluginBinding) {
    context = flutterPluginBinding.applicationContext
    // Підключаємося до тієї ж "труби", яку створили в Dart
    channel = MethodChannel(flutterPluginBinding.binaryMessenger, "flashlight_plugin")
    channel.setMethodCallHandler(this)
  }

  // Цей метод ловить крики з нашої "труби"
  override fun onMethodCall(@NonNull call: MethodCall, @NonNull result: Result) {
    if (call.method == "onLight") {
      toggleFlashlight()
      result.success(null)
    } else {
      result.notImplemented()
    }
  }

  // Фізична робота з камерою Android
  private fun toggleFlashlight() {
    try {
      val cameraManager = context.getSystemService(Context.CAMERA_SERVICE) as CameraManager
      val cameraId = cameraManager.cameraIdList[0] // Зазвичай 0 - це основна задня камера
      
      isFlashlightOn = !isFlashlightOn // Перемикаємо стан
      cameraManager.setTorchMode(cameraId, isFlashlightOn) // Вмикаємо/вимикаємо
    } catch (e: Exception) {
      e.printStackTrace()
    }
  }

  override fun onDetachedFromEngine(@NonNull binding: FlutterPlugin.FlutterPluginBinding) {
    channel.setMethodCallHandler(null)
  }
}