package com.example.bodymassindex

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {
    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")

    // 計算 BMI 的唯讀屬性
    val bmi: Float
        get() {
            val h = heightInput.replace(',', '.').toFloatOrNull() ?: 0.0f
            val w = weightInput.replace(',', '.').toFloatOrNull() ?: 0.0f

            return if (h > 0 && w > 0) {
                w / (h * h)
            } else {
                0.0f
            }
        }
}