package com.example.millionaire

import android.content.Intent
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.support.v7.app.AlertDialog
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var tvQuestion: TextView
    private lateinit var button1: Button
    private lateinit var button2: Button
    private lateinit var button3: Button
    private lateinit var button4: Button
    private lateinit var tvValue: TextView
    private val rounds = mutableListOf<Round>()


    private var currentRound = 0 // первый элемент имеет индекс 0

    private fun updateUI() {
        tvQuestion.text = rounds[currentRound].question
        tvValue.text = rounds[currentRound].value.toString()
        button1.text = rounds[currentRound].answer1
        button2.text = rounds[currentRound].answer2
        button3.text = rounds[currentRound].answer3
        button4.text = rounds[currentRound].answer4
    }


    private fun fillRounds() {
        rounds.run {
            add(Round("Что такое Луна?", "Звезда", "Планета", "Спутник", "Круг сыра", 3, 100))
            add(Round("В каком году запущен первый спутник?", "1957", "1961", "1965", "1969", 1, 1_000))
            add(Round("Сколько спутников у Марса?", "0", "1", "2", "4", 3, 10_000))
            add(Round("Как называется спутник Плутона?", "Нет спутников", "Харон", "Энцелад", "Ио", 2, 100_000))
            add(Round("Какой крупнейший спутник у Юпитера?", "Европа", "Каллисто", "Титан", "Ганимед", 4, 1_000_000))
        }
    }

    private fun checkAnswer(givenId: Int) = (givenId == rounds[currentRound].rightId)


    private fun goNextRound() : Boolean {
        if (currentRound >= rounds.size - 1) return false
        currentRound++
        updateUI()
        return true
    }

    private fun processRound(givenId: Int) {
        if (checkAnswer(givenId)) {
            if (!goNextRound()) {
                val intent = Intent(this, WinnerActivity::class.java)
                intent.putExtra("cash",rounds[currentRound].value)
                startActivity(intent)
                //finish()
            }
        } else {
            askForRestart()
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {


        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvQuestion = findViewById(R.id.tvQuestion)
        tvQuestion.text = "Тут будет первый вопрос"
        button1 = findViewById(R.id.button1)
        button2 = findViewById(R.id.button2)
        button3 = findViewById(R.id.button3)
        button4 = findViewById(R.id.button4)
        tvValue = findViewById(R.id.tvValue)

        fillRounds()
        updateUI()


        button1.setOnClickListener(this)
        button2.setOnClickListener(this)
        button3.setOnClickListener(this)
        button4.setOnClickListener(this)


    }



        override fun onClick(v: View?) {

            v?.let{
                when (it.id){
                    R.id.button1 -> processRound(1)
                    R.id.button2 -> processRound(2)
                    R.id.button3 -> processRound(3)
                    R.id.button4 -> processRound(4)
                    else -> return


                }
            }
        }

    private fun askForRestart() = AlertDialog.Builder(this).run {
        setTitle(R.string.loosetext) // текст заголовка
        setMessage(R.string.replay_message) // текст сообщения
        setNegativeButton(android.R.string.cancel) { _, _ ->
            finish()
        }
        setPositiveButton(android.R.string.ok) { _, _ ->
            currentRound = 0
            updateUI()
        }
        setCancelable(false)
        create()
    }.show()


    private val tag = this.javaClass.simpleName

    override fun onStart() {
        super.onStart()
        Log.d(tag, "_OnStart")
    }
    override fun onResume() {
        super.onResume()
        Log.d(tag, "_OnResume")
    }
    override fun onRestart(){
        super.onRestart()
        Log.d(tag, "OnRestart")
    }
    override fun onPause(){
        super.onPause()
        Log.d(tag, "OnPause")
    }
    override fun onStop(){
        super.onStop()
        Log.d(tag, "OnStop")
    }
    override fun onDestroy(){
        super.onDestroy()
        Log.d(tag, "OnDestroy")
    }
}