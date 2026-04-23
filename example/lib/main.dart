import 'package:flutter/material.dart';
import 'package:flashlight_plugin/flashlight_plugin.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      home: Scaffold(
        appBar: AppBar(
          title: const Text('Тест Ліхтарика'),
        ),
        body: Center(
          child: ElevatedButton(
            onPressed: () async {
              // ВИКЛИКАЄМО НАШ НАТИВНИЙ МЕТОД!
              await FlashlightPlugin.onLight();
            },
            child: const Text('Увімкнути/Вимкнути спалах 🔦', style: TextStyle(fontSize: 20)),
          ),
        ),
      ),
    );
  }
}