package com.example.projectfix

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.projectfix.databinding.ActivityQuizBinding

class QuizActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQuizBinding

    // Variabel Data Kuis
    private var currentQuestionIndex = 0
    private var score = 0
    private var jumlahBenar = 0
    private var jumlahSalah = 0
    private lateinit var questionList: List<Question>

    // Variabel Timer
    private lateinit var timer: CountDownTimer
    private val totalWaktu: Long = 30000 // 30 Detik

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Tangkap Data dari Intent (Pelajaran & Kelas)
        val subject = intent.getStringExtra("EXTRA_SUBJECT") ?: "Umum"
        val grade = intent.getStringExtra("EXTRA_CLASS") ?: "10"
        binding.tvQuizHeader.text = "Kuis: $subject - Kelas $grade"

        // 2. Load Soal berdasarkan Filter
        loadQuestions(subject, grade)

        // 3. Tampilkan Soal Pertama & Mulai Timer
        if (questionList.isNotEmpty()) {
            displayQuestion()
            startTimer()
        } else {
            Toast.makeText(this, "Soal belum tersedia", Toast.LENGTH_SHORT).show()
            finish()
        }

        // 4. Set Klik Listener Jawaban
        binding.btnOption1.setOnClickListener { checkAnswer(1) }
        binding.btnOption2.setOnClickListener { checkAnswer(2) }
        binding.btnOption3.setOnClickListener { checkAnswer(3) }
        binding.btnOption4.setOnClickListener { checkAnswer(4) }
    }

    private fun loadQuestions(subject: String?, grade: String?) {
        questionList = when (subject) {
            "Bahasa Jawa" -> when (grade) {
                "10" -> getSoalJawa10()
                "11" -> getSoalJawa11()
                "12" -> getSoalJawa12()
                else -> getSoalJawa10()
            }
            "Agama Islam" -> when (grade) {
                "10" -> getSoalAgama10()
                "11" -> getSoalAgama11()
                "12" -> getSoalAgama12()
                else -> getSoalAgama10()
            }
            "Sejarah" -> when (grade) {
                "10" -> getSoalSejarah10()
                "11" -> getSoalSejarah11()
                "12" -> getSoalSejarah12()
                else -> getSoalSejarah10()
            }
            "Bahasa Indonesia" -> when (grade) {
                "10" -> getSoalIndo10()
                "11" -> getSoalIndo11()
                "12" -> getSoalIndo12()
                else -> getSoalIndo10()
            }
            "Olahraga" -> when (grade) {
                "10" -> getSoalOrkes10()
                "11" -> getSoalOrkes11()
                "12" -> getSoalOrkes12()
                else -> getSoalOrkes10()
            }
            "IPAS" -> when (grade) {
                "10" -> getSoalIpas10()
                "11" -> getSoalIpas11()
                "12" -> getSoalIpas12()
                else -> getSoalIpas10()
            }
            else -> getSoalDefault()
        }
        binding.progressBar.max = questionList.size
    }

    private fun displayQuestion() {
        val currentQuestion = questionList[currentQuestionIndex]

        binding.tvQuestionProgress.text = "Pertanyaan ${currentQuestionIndex + 1}/${questionList.size}"
        binding.progressBar.progress = currentQuestionIndex + 1
        binding.tvQuestionText.text = currentQuestion.questionText
        binding.btnOption1.text = currentQuestion.optionA
        binding.btnOption2.text = currentQuestion.optionB
        binding.btnOption3.text = currentQuestion.optionC
        binding.btnOption4.text = currentQuestion.optionD
    }

    private fun checkAnswer(selected: Int) {
        val correct = questionList[currentQuestionIndex].correctAnswer

        if (selected == correct) {
            score += (100 / questionList.size) // Skor maksimal 100
            jumlahBenar++
            Toast.makeText(this, "Benar!", Toast.LENGTH_SHORT).show()
        } else {
            jumlahSalah++
            Toast.makeText(this, "Salah!", Toast.LENGTH_SHORT).show()
        }

        binding.tvScoreIndicator.text = "Skor: $score"
        moveToNextQuestion()
    }

    private fun moveToNextQuestion() {
        if (currentQuestionIndex < questionList.size - 1) {
            currentQuestionIndex++
            displayQuestion()
        } else {
            finishQuiz()
        }
    }

    private fun startTimer() {
        timer = object : CountDownTimer(totalWaktu, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                // Update teks timer di UI
                binding.tvTimer.text = "Waktu: ${millisUntilFinished / 1000}s"
            }

            override fun onFinish() {
                Toast.makeText(this@QuizActivity, "Waktu Habis!", Toast.LENGTH_SHORT).show()
                finishQuiz()
            }
        }.start()
    }

    private fun finishQuiz() {
        timer.cancel() // Hentikan timer agar tidak berjalan di background
        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra("SCORE", score)
        intent.putExtra("BENAR", jumlahBenar)
        intent.putExtra("SALAH", jumlahSalah)
        startActivity(intent)
        finish()
    }

    override fun onDestroy() {
        super.onDestroy()
        if (::timer.isInitialized) timer.cancel()
    }

    // --- DATABASE SOAL LOKAL ---

    // --- BAHASA JAWA ---
    private fun getSoalJawa10() = listOf(
        Question(1, "Aksara Jawa cacahe ana...", "10", "15", "20", "25", 3),
        Question(2, "Anake gajah arane...", "Bledug", "Piyek", "Cindhil", "Cempe", 1)
    )
    private fun getSoalJawa11() = listOf(
        Question(1, "Serat Wedhatama anggitane...", "KGPAA Mangkunegara IV", "Ronggowarsito", "Yosodipuro", "Sultan Agung", 1)
    )
    private fun getSoalJawa12() = listOf(
        Question(1, "Gancaran kang nyritakake prastawa kanthi runtut arane...", "Deskripsi", "Narasi", "Eksposisi", "Argumentasi", 2)
    )

    // --- AGAMA ISLAM ---
    private fun getSoalAgama10() = listOf(
        Question(1, "Sifat wajib bagi Allah yang berarti Terdahulu adalah...", "Wujud", "Qidam", "Baqa", "Iradat", 2)
    )
    private fun getSoalAgama11() = listOf(
        Question(1, "Kitab Injil diturunkan kepada Nabi...", "Musa AS", "Daud AS", "Isa AS", "Muhammad SAW", 3)
    )
    private fun getSoalAgama12() = listOf(
        Question(1, "Hari kiamat disebut juga Yaumul Jaza, yang artinya...", "Hari Pembalasan", "Hari Perhitungan", "Hari Penimbangan", "Hari Kebangkitan", 1)
    )

    // --- SEJARAH ---
    private fun getSoalSejarah10() = listOf(
        Question(1, "Fosil manusia purba tertua di Jawa adalah...", "Homo Soloensis", "Meganthropus Paleojavanicus", "Homo Sapiens", "Pithecanthropus", 2)
    )
    private fun getSoalSejarah11() = listOf(
        Question(1, "Perlawanan Diponegoro terjadi pada tahun...", "1825-1830", "1945-1950", "1800-1810", "1908-1912", 1)
    )
    private fun getSoalSejarah12() = listOf(
        Question(1, "Kabinet pertama setelah Proklamasi dipimpin oleh...", "Soekarno", "Moh. Hatta", "Sjahrir", "Amir Sjarifuddin", 1)
    )

    // --- BAHASA INDONESIA ---
    private fun getSoalIndo10() = listOf(
        Question(1, "Teks yang berisi laporan hasil pengamatan adalah...", "Teks Prosedur", "Teks LHO", "Teks Eksposisi", "Teks Anekdot", 2)
    )
    private fun getSoalIndo11() = listOf(
        Question(1, "Kata kerja yang menyatakan urutan waktu disebut...", "Konjungsi Temporal", "Kata Kerja Mental", "Verba Material", "Konjungsi Kausal", 1)
    )
    private fun getSoalIndo12() = listOf(
        Question(1, "Unsur intrinsik karya sastra yang berkaitan dengan tempat adalah...", "Alur", "Latar", "Tokoh", "Amanat", 2)
    )

    // --- OLAHRAGA ---
    private fun getSoalOrkes10() = listOf(
        Question(1, "Induk organisasi sepak bola internasional adalah...", "PSSI", "FIBA", "FIFA", "IVBF", 3)
    )
    private fun getSoalOrkes11() = listOf(
        Question(1, "Jumlah pemain dalam satu tim bola basket adalah...", "5 orang", "6 orang", "11 orang", "4 orang", 1)
    )
    private fun getSoalOrkes12() = listOf(
        Question(1, "Start yang digunakan untuk lari jarak pendek adalah...", "Start Berdiri", "Start Melayang", "Start Jongkok", "Start Bebas", 3)
    )

    // --- IPAS ---
    private fun getSoalIpas10() = listOf(
        Question(1, "Zat yang memiliki bentuk tetap dan volume tetap adalah...", "Gas", "Padat", "Cair", "Plasma", 2)
    )
    private fun getSoalIpas11() = listOf(
        Question(1, "Contoh sumber energi terbarukan adalah...", "Minyak Bumi", "Batu Bara", "Matahari", "Gas Alam", 3)
    )
    private fun getSoalIpas12() = listOf(
        Question(1, "Fenomena pemanasan global disebabkan oleh meningkatnya...", "Oksigen", "Gas Karbon Dioksida", "Nitrogen", "Helium", 2)
    )

    private fun getSoalDefault() = listOf(
        Question(1, "Pilih jawaban A", "A", "B", "C", "D", 1)
    )
}