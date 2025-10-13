package com.example.rectangulomvpapp.Modelo

import com.example.rectangulomvpapp.Contrato.CirculoContract
import kotlin.math.pow

class CirculoModel: CirculoContract.modelo {

    override fun area(radio: Float): Float{
        return Math.PI.toFloat() * (radio.pow(2))
    }

    override fun perimetro(radio: Float): Float{
        return 2 * Math.PI.toFloat() * radio
    }

    override fun validacion(radio: Float): Boolean{
        return if(radio>0)true else false
    }

}