package com.example.rectangulomvpapp.Contrato

interface CirculoContract {

    interface modelo {
        fun area(radio: Float): Float
        fun perimetro(radio: Float): Float
        fun validacion(radio: Float): Boolean
    }

    interface vista {
        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showError(msg: String)
    }

    interface presentador{
        fun area(radio: Float)
        fun perimetro(radio: Float)
    }
}