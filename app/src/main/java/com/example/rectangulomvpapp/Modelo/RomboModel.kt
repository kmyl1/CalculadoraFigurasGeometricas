package com.example.rectangulomvpapp.Modelo

class RomboModel {
    fun area(diagonalMayor: Float, diagonalMenor: Float): Float {
        return (diagonalMayor * diagonalMenor) / 2f;
    }

    fun perimetro(lado: Float): Float {
        return 4f * lado;
    }
}
