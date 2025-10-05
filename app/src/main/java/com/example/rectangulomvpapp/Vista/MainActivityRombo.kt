package com.example.rectangulomvpapp.Vista

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rectangulomvpapp.R
import com.example.rectangulomvpapp.Contrato.ContratoRombo
import com.example.rectangulomvpapp.Presentador.RomboPresentador

class MainActivityRombo : AppCompatActivity(), ContratoRombo.Vista {

    private lateinit var presenter: RomboPresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_rombo)

        presenter = RomboPresentador(this)

        val edtDiagMayor = findViewById<EditText>(R.id.edtDiagMayor);
        val edtDiagMenor = findViewById<EditText>(R.id.edtDiagMenor);
        val edtLado = findViewById<EditText>(R.id.edtLadoRombo);
        val btnArea = findViewById<Button>(R.id.btnAreaRombo);
        val btnPeri = findViewById<Button>(R.id.btnPerimetroRombo);
        val txtRes = findViewById<TextView>(R.id.edtResultadoRombo);

        btnArea.setOnClickListener {
            presenter.calcularArea(
                edtDiagMayor.text.toString().toFloatOrNull() ?: 0f,
                edtDiagMenor.text.toString().toFloatOrNull() ?: 0f
            )
        }

        btnPeri.setOnClickListener {
            presenter.calcularPerimetro(
                edtLado.text.toString().toFloatOrNull() ?: 0f
            )
        }
    }

    override fun mostrarArea(area: Float) {
        findViewById<TextView>(R.id.edtResultadoRombo).text = "Área: ${"%.2f".format(area)}";
    }

    override fun mostrarPerimetro(perimetro: Float) {
        findViewById<TextView>(R.id.edtResultadoRombo).text = "Perímetro: ${"%.2f".format(perimetro)}";
    }

    override fun mostrarError(mensaje: String) {
        findViewById<TextView>(R.id.edtResultadoRombo).text = mensaje;
    }
}
