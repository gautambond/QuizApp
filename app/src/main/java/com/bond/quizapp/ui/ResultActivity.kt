package com.bond.quizapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bond.quizapp.MainActivity
import com.bond.quizapp.R
import com.bond.quizapp.utils.Constants

class ResultActivity : AppCompatActivity() {
    private lateinit var  textViewName: TextView
    private lateinit var textViewScore: TextView

    private lateinit var finishButton: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        textViewScore=findViewById<TextView>(R.id.tv_score)
        textViewName=findViewById<TextView>(R.id.tv_name)
        finishButton=findViewById<Button>(R.id.btn_finish)

        val totalQuestions=intent.getIntExtra(Constants.TOTAL_QUESTIONS,0)
        val score=intent.getIntExtra(Constants.SCORE,0)
        val name=intent.getStringExtra(Constants.USER_NAME)

        textViewScore.text="Your Score is $score out of $totalQuestions"
        textViewName.text=name

        finishButton.setOnClickListener {
            Intent(this, MainActivity::class.java).also {
                startActivity(it)
            }
        }

    }
}