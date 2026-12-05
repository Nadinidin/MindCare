package com.example.nadini_3tib.Home.MoodTracker

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.appcompat.widget.Toolbar
import com.example.nadini_3tib.R
import androidx.lifecycle.lifecycleScope
import com.example.nadini_3tib.data.model.MoodTrackerModel
import com.example.nadini_3tib.data.remote.MoodTrackerClient
import com.example.nadini_3tib.data.remote.SupabaseConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MoodTrackerActivity : AppCompatActivity() {

    private var selectedMood = ""
    private lateinit var edtCatatanMood: EditText
    private lateinit var btnSimpanMood: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_mood_tracker)

        // Mengatur posisi layout agar tidak tertutup status bar/kamera
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        // Mengatur Toolbar seperti halaman Tentang Kami
        val toolbarMood = findViewById<Toolbar>(R.id.toolbarMood)

        setSupportActionBar(toolbarMood)

        supportActionBar?.apply {
            title = "Mood Tracker"
            subtitle = "Catat perasaanmu setiap hari"
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
            setHomeAsUpIndicator(R.drawable.ic_arrow_back)
        }

        toolbarMood.setNavigationOnClickListener {
            finish()
        }

        // Mengambil komponen pilihan mood
        val moodSenang = findViewById<TextView>(R.id.moodSenang)
        val moodBiasa = findViewById<TextView>(R.id.moodBiasa)
        val moodSedih = findViewById<TextView>(R.id.moodSedih)
        val moodMarah = findViewById<TextView>(R.id.moodMarah)

        // Pilihan mood Senang
        moodSenang.setOnClickListener {
            selectedMood = "Senang"
            Toast.makeText(this, "Mood Senang dipilih 😊", Toast.LENGTH_SHORT).show()
        }

        // Pilihan mood Biasa
        moodBiasa.setOnClickListener {
            selectedMood = "Biasa"
            Toast.makeText(this, "Mood Biasa dipilih 😐", Toast.LENGTH_SHORT).show()
        }

        // Pilihan mood Sedih
        moodSedih.setOnClickListener {
            selectedMood = "Sedih"
            Toast.makeText(this, "Mood Sedih dipilih 😢", Toast.LENGTH_SHORT).show()
        }

        // Pilihan mood Marah
        moodMarah.setOnClickListener {
            selectedMood = "Marah"
            Toast.makeText(this, "Mood Marah dipilih 😡", Toast.LENGTH_SHORT).show()
        }

        // Mengambil komponen catatan dan tombol simpan
        edtCatatanMood = findViewById(R.id.edtCatatanMood)
        btnSimpanMood = findViewById(R.id.btnSimpanMood)

        // Tombol Simpan Mood
        btnSimpanMood.setOnClickListener {
            if (selectedMood.isEmpty()) {
                Toast.makeText(
                    this,
                    "Silakan pilih mood terlebih dahulu",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val catatan = edtCatatanMood.text.toString()

                val dataMood = MoodTrackerModel(
                    namaPengguna = "Nadini",
                    mood = selectedMood,
                    catatan = catatan,
                    pemicu = ""
                )

                lifecycleScope.launch {
                    try {
                        val response = withContext(Dispatchers.IO) {
                            MoodTrackerClient.api.simpanMood(
                                apiKey = SupabaseConfig.SUPABASE_API_KEY,
                                mood = dataMood
                            )
                        }

                        if (response.isSuccessful) {
                            Toast.makeText(
                                this@MoodTrackerActivity,
                                "Mood berhasil disimpan!",
                                Toast.LENGTH_LONG
                            ).show()

                            edtCatatanMood.text.clear()
                            selectedMood = ""
                        } else {
                            Toast.makeText(
                                this@MoodTrackerActivity,
                                "Gagal menyimpan mood: ${response.code()}",
                                Toast.LENGTH_LONG
                            ).show()
                        }

                    } catch (e: Exception) {
                        Toast.makeText(
                            this@MoodTrackerActivity,
                            "Terjadi kesalahan: ${e.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
        }
    }
}
