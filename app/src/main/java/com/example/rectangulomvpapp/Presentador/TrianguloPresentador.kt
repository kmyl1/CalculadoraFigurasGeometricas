package com.example.rectangulomvpapp.Presentador
import com.example.rectangulomvpapp.Contrato.TrianguloContract;
import com.example.rectangulomvpapp.Modelo.TrianguloModel;

class TrianguloPresentar(private val vista: TrianguloContract.Vista): TrianguloContract.Presentador {
    private val modelo: TrianguloContract.Modelo= TrianguloModel();

    override fun area(l1: Float, l2: Float, l3: Float) {

        if(modelo.valida(l1,l2,l3)==true)
        {
            val a= modelo.area(l1,l2,l3);
            vista.showArea(a);
        }
        else {
            vista.showError("Datos invalidos");
        }
    }

    override fun perimetro(l1: Float, l2: Float, l3: Float) {
        if(modelo.valida(l1,l2,l3)){
            val p=modelo.perimetro(l1,l2,l3);
            vista.showPerimetro(p);
        }
        else{
            vista.showError("Datos invalidos");
        }
    }

    override fun tipo(l1: Float, l2: Float, l3: Float) {
        if(modelo.valida(l1,l2,l3)){
            val t=modelo.tipo(l1,l2,l3);
            vista.showTipo(t)
        }
        else{
            vista.showError("Datos invalidos");
        }
    }
}