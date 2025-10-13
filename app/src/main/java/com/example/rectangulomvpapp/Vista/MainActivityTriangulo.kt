package com.example.rectangulomvpapp.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import com.example.rectangulomvpapp.Contrato.TrianguloContract

import com.example.rectangulomvpapp.Presentador.TrianguloPresentar
import com.example.rectangulomvpapp.R

class MainActivityTriangulo : AppCompatActivity(), TrianguloContract.Vista {
    private lateinit var txtResultado: TextView;
    private lateinit var presentador: TrianguloContract.Presentador;

    fun setPresentador(presentador: TrianguloContract.Presentador) {
        this.presentador = presentador;
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState);
        enableEdgeToEdge();
        setContentView(R.layout.activity_main_triangulo);
        val txtl1: EditText =findViewById<EditText>(R.id.edtLado1);
        val txtl2: EditText =findViewById<EditText>(R.id.edtLado2);
        val txtl3: EditText =findViewById<EditText>(R.id.edtLado3);
        val btnArea: Button =findViewById<Button>(R.id.btnArea);
        val btnPerimetro: Button =findViewById<Button>(R.id.btnPerimetro);
        val btnTipo: Button =findViewById<Button>(R.id.btnTipo);
        val btnRegresar: Button=findViewById<Button>(R.id.btnRegresarTri);

        presentador = TrianguloPresentar(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnPerimetro.setOnClickListener{
            val l1=txtl1.text.toString().toFloat();
            val l2=txtl2.text.toString().toFloat();
            val l3=txtl3.text.toString().toFloat();
            presentador.perimetro(l1,l2,l3)
        }
        btnTipo.setOnClickListener {
            val l1=txtl1.text.toString().toFloat();
            val l2=txtl2.text.toString().toFloat();
            val l3=txtl3.text.toString().toFloat();
            presentador.tipo(l1,l2,l3)
        }
        btnArea.setOnClickListener {
            val l1=txtl1.text.toString().toFloat();
            val l2=txtl2.text.toString().toFloat();
            val l3=txtl3.text.toString().toFloat();
            presentador.area(l1,l2,l3)
        }
        btnRegresar.setOnClickListener {
            val intent: Intent = Intent(this, MainActivity::class.java);
            startActivity(intent)
        }
    }
    override fun showArea(area: Float) {
        findViewById<TextView>(R.id.edtResultadoTri).text = "Area: ${"%.2f".format(area)}";
    }
    override fun showPerimetro(perimetro: Float) {
        findViewById<TextView>(R.id.edtResultadoTri).text = "Perimetro: ${"%.2f".format(perimetro)}";
    }
    override fun showTipo(tipo: String) {
        findViewById<TextView>(R.id.edtResultadoTri).text = "Tipo: ${tipo}";
    }
    override fun showError(msg: String) {
        findViewById<TextView>(R.id.edtResultadoTri).text = msg;
    }
}