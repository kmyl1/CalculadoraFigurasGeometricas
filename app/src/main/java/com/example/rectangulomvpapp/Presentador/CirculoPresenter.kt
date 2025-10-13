package com.example.rectangulomvpapp.Presentador

import com.example.rectangulomvpapp.Contrato.CirculoContract
import com.example.rectangulomvpapp.Modelo.CirculoModel


class CirculoPresenter(private val vista: CirculoContract.vista): CirculoContract.presentador {

    private val modelo : CirculoContract.modelo = CirculoModel()

    override fun area(radio: Float){
        if(modelo.validacion(radio)){
            val a = modelo.area(radio)
            vista.showArea(a)
        }
        else{
            vista.showError("Datos incorrectos")
        }
    }
    override fun perimetro(radio: Float){
        if(modelo.validacion(radio)){
            val a = modelo.perimetro(radio)
            vista.showPerimetro(a)
        }
        else{
            vista.showError("Datos incorrectos")
        }
    }
}