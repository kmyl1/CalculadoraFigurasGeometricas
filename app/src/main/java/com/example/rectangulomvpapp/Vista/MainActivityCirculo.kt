package com.example.rectangulomvpapp.Vista

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rectangulomvpapp.Contrato.ContratoCirculo
import com.example.rectangulomvpapp.Presentador.CirculoPresentar
import com.example.rectangulomvpapp.R

class MainActivityCirculo : AppCompatActivity(), ContratoCirculo.vista {

    private lateinit var presenter: CirculoPresentar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_circulo);

        presenter = CirculoPresentar(this);

        val edtRadio = findViewById<EditText>(R.id.edtRadioCirc);
        val btnArea = findViewById<Button>(R.id.btnAreaCirc);
        val btnPeri = findViewById<Button>(R.id.btnPeriCirc);

        btnArea.setOnClickListener {
            presenter.area(edtRadio.text.toString().toFloatOrNull() ?: 0f);
        }

        btnPeri.setOnClickListener {
            presenter.perimetro(edtRadio.text.toString().toFloatOrNull() ?: 0f);
        }
    }

    override fun showArea(area: Float) {
        findViewById<TextView>(R.id.edtResultadoCirc).text = "Área: ${"%.2f".format(area)}";
    }

    override fun showPerimetro(perimetro: Float) {
        findViewById<TextView>(R.id.edtResultadoCirc).text = "Perímetro: ${"%.2f".format(perimetro)}";
    }

    override fun showError(msg: String) {
        findViewById<TextView>(R.id.edtResultadoCirc).text = msg;
    }
}
