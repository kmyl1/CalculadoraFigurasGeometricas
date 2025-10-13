package com.example.rectangulomvpapp.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.rectangulomvpapp.Contrato.RectanguloContract
import com.example.rectangulomvpapp.Presentador.RectanguloPresenter
import com.example.rectangulomvpapp.R

class MainActivityRectangulo : AppCompatActivity(), RectanguloContract.vista {
    private lateinit var presenter: RectanguloPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_rectangulo);
        presenter = RectanguloPresenter(this);
        val edtBase = findViewById<EditText>(R.id.edtBaseRect);
        val edtAltura = findViewById<EditText>(R.id.edtAlturaRect);
        val btnArea = findViewById<Button>(R.id.btnAreaRect);
        val btnPeri = findViewById<Button>(R.id.btnPeriRect);
        val btnRegresar:Button=findViewById<Button>(R.id.btnRegresarRect);

        btnArea.setOnClickListener {
            presenter.area(edtBase.text.toString().toFloatOrNull() ?: 0f, edtAltura.text.toString().toFloatOrNull() ?: 0f);
        }
        btnPeri.setOnClickListener {
            presenter.perimetro(edtBase.text.toString().toFloatOrNull() ?: 0f, edtAltura.text.toString().toFloatOrNull() ?: 0f);
        }
        btnRegresar.setOnClickListener {
            val intent: Intent = Intent(this, MainActivity::class.java);
            startActivity(intent)
        }
    }

    override fun showArea(area: Float) {
        findViewById<TextView>(R.id.edtResultadoRect).text = "Area: ${"%.2f".format(area)}";
    }
    override fun showPerimetro(perimetro: Float) {
        findViewById<TextView>(R.id.edtResultadoRect).text = "Perimetro: ${"%.2f".format(perimetro)}";
    }
    override fun showError(msg: String) {
        findViewById<TextView>(R.id.edtResultadoRect).text = msg;
    }
}
