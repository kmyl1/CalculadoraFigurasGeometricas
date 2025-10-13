package com.example.rectangulomvpapp.Presentador

import com.example.rectangulomvpapp.Contrato.RectanguloContract
import com.example.rectangulomvpapp.Modelo.RectanguloModel

class RectanguloPresenter(private val vista: RectanguloContract.vista): RectanguloContract.presentador {

    private val modelo : RectanguloContract.modelo = RectanguloModel()

    override fun area(base: Float, altura: Float){
        if(modelo.validacion(base,altura)){
            val a = modelo.area(base,altura)
            vista.showArea(a)
        }
        else{
            vista.showError("Datos incorrectos")
        }
    }
    override fun perimetro(base: Float, altura: Float){
        if(modelo.validacion(base,altura)){
            val a = modelo.perimetro(base,altura)
            vista.showPerimetro(a)
        }
        else{
            vista.showError("Datos incorrectos")
        }
    }
}