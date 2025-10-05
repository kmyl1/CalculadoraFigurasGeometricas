package com.example.rectangulomvpapp.Presentador

import com.example.rectangulomvpapp.Contrato.ContratoRombo
import com.example.rectangulomvpapp.Modelo.RomboModelo

class RomboPresentador(private val vista: ContratoRombo.Vista) : ContratoRombo.Presentador {

    private val modelo = RomboModelo()

    override fun calcularArea(diagonalMayor: Float, diagonalMenor: Float) {
        if (diagonalMayor <= 0f || diagonalMenor <= 0f) {
            vista.mostrarError("Las diagonales deben ser mayores que 0")
            return
        }
        val res = modelo.area(diagonalMayor, diagonalMenor)
        vista.mostrarArea(res)
    }

    override fun calcularPerimetro(lado: Float) {
        if (lado <= 0f) {
            vista.mostrarError("El lado debe ser mayor que 0")
            return
        }
        val res = modelo.perimetro(lado)
        vista.mostrarPerimetro(res)
    }
}
