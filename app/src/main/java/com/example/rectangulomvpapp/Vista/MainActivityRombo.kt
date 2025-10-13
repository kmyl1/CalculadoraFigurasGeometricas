package com.example.rectangulomvpapp.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.rectangulomvpapp.R
import com.example.rectangulomvpapp.Contrato.RomboContract
import com.example.rectangulomvpapp.Presentador.RomboPresenter

class MainActivityRombo : AppCompatActivity(), RomboContract.Vista {

    private lateinit var presenter: RomboPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_rombo)

        presenter = RomboPresenter(this)

        val edtDiagMayor = findViewById<EditText>(R.id.edtDiagMayor);
        val edtDiagMenor = findViewById<EditText>(R.id.edtDiagMenor);
        val edtLado = findViewById<EditText>(R.id.edtLadoRombo);
        val btnArea = findViewById<Button>(R.id.btnAreaRombo);
        val btnPeri = findViewById<Button>(R.id.btnPerimetroRombo);
        val txtRes = findViewById<TextView>(R.id.edtResultadoRombo);
        val btnRegresar: Button=findViewById<Button>(R.id.btnRegresarRom);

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
        btnRegresar.setOnClickListener {
            val intent: Intent = Intent(this, MainActivity::class.java);
            startActivity(intent)
        }
    }

    override fun mostrarArea(area: Float) {
        findViewById<TextView>(R.id.edtResultadoRombo).text = "Area: ${"%.2f".format(area)}";
    }
    override fun mostrarPerimetro(perimetro: Float) {
        findViewById<TextView>(R.id.edtResultadoRombo).text = "Perimetro: ${"%.2f".format(perimetro)}";
    }
    override fun mostrarError(mensaje: String) {
        findViewById<TextView>(R.id.edtResultadoRombo).text = mensaje;
    }
}
