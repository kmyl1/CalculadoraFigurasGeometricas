package com.example.rectangulomvpapp.Vista

import android.content.Intent;
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity
import com.example.rectangulomvpapp.Contrato.CirculoContract
import com.example.rectangulomvpapp.Presentador.CirculoPresenter
import com.example.rectangulomvpapp.R

class MainActivityCirculo : AppCompatActivity(), CirculoContract.vista {

    private lateinit var presenter: CirculoPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_circulo);

        presenter = CirculoPresenter(this);

        val edtRadio = findViewById<EditText>(R.id.edtRadioCirc);
        val btnArea = findViewById<Button>(R.id.btnAreaCirc);
        val btnPeri = findViewById<Button>(R.id.btnPeriCirc);
        val btnRegresar: Button=findViewById<Button>(R.id.btnRegresar);

        btnArea.setOnClickListener {
            presenter.area(edtRadio.text.toString().toFloatOrNull() ?: 0f);
        }

        btnPeri.setOnClickListener {
            presenter.perimetro(edtRadio.text.toString().toFloatOrNull() ?: 0f);
        }
        btnRegresar.setOnClickListener {
            val intent: Intent = Intent(this, MainActivity::class.java);
            startActivity(intent)
        }
    }


    override fun showArea(area: Float) {
        findViewById<TextView>(R.id.edtResultadoCirc).text = "Area: ${"%.2f".format(area)}";
    }

    override fun showPerimetro(perimetro: Float) {
        findViewById<TextView>(R.id.edtResultadoCirc).text = "Perimetro: ${"%.2f".format(perimetro)}";
    }

    override fun showError(msg: String) {
        findViewById<TextView>(R.id.edtResultadoCirc).text = msg;
    }
}
