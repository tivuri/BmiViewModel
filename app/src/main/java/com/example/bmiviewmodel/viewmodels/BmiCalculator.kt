package com.example.bmiviewmodel.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlin.math.roundToInt
import kotlin.math.roundToLong


class BmiCalculator: ViewModel() {
    var heightInput: String by mutableStateOf("")
    var weightInput: String by mutableStateOf("")


    //var bmi = if(height > 0 && weight > 0) weight / (height * height) else 0.0

    val result: Float
        get() { // jos ei käytä gettiä niin tulos ei renderöidy kuin ensimmäisen kerran
            val height = heightInput.toFloatOrNull() ?: 0f
            val weight = weightInput.toFloatOrNull() ?: 0f


            return if (height > 0 && weight > 0) {
                weight / (height * height)
            } else 0f
        }

}
