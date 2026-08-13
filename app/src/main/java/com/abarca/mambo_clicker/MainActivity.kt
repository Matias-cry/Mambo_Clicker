package com.abarca.mambo_clicker

import android.media.AudioAttributes
import android.media.SoundPool
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random
import kotlin.time.Duration.Companion.seconds

class MainActivity : AppCompatActivity() {

    private lateinit var soundPool : SoundPool
    private var sonidoClicId : Int = 0
    private var sonidoRaroId : Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //Configuración SoundPool
        val audioAttributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()

        soundPool = SoundPool.Builder()
            .setMaxStreams(5) //Numero maximo de sonidos simultaneos
            .setAudioAttributes(audioAttributes)
            .build()

        //Cargar recurso de audio
        sonidoClicId = soundPool.load(this, R.raw.mambo_sound_btn, 1)
        sonidoRaroId = soundPool.load(this, R.raw.wow_sound_btn, 1)

        val botonMambo = findViewById<ImageButton>(R.id.btnMambo)

        botonMambo.setOnClickListener {
            //Vincular sonido con el botón
            reproduccionSonido()

            Toast.makeText(this, "Mambo!", Toast.LENGTH_SHORT).show()

        }
    }

    private fun reproduccionSonido() {
        //Genera un decimal aleatorio entre 0.0 y 1.0
        val probabilidad = Random.nextDouble()
        if(probabilidad < 0.001) {
            //Reproduce el sonido raro
            soundPool.play(sonidoRaroId, 1f, 1f, 1, 0, 1f)
        } else {
            //Reproduce el sonido habitual
            soundPool.play(sonidoClicId, 1f, 1f, 0, 0, 1f)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        //Liberar recursos de la memoria
        soundPool.release()
    }
}