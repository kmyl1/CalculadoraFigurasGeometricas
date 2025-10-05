package com.example.rectangulomvpapp.Contrato

interface ContratoRombo {

    interface Modelo {
        fun area(diagonalMayor: Float, diagonalMenor: Float) : Float;
        fun perimetro(lado: Float) : Float;
    }

    interface Vista {
        fun mostrarArea(area: Float);
        fun mostrarPerimetro(perimetro: Float);
        fun mostrarError(mensaje: String);
    }

    interface Presentador {
        fun calcularArea(diagonalMayor: Float, diagonalMenor: Float);
        fun calcularPerimetro(lado: Float);
    }
}
