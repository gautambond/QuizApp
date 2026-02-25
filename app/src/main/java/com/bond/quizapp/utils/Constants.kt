package com.bond.quizapp.utils

import com.bond.quizapp.R
import com.bond.quizapp.model.Questions

object Constants {

    const val USER_NAME="user_name"
    const val TOTAL_QUESTIONS="total_questions"
    const val SCORE="correct_answers"

    fun getQuestions(): MutableList<Questions>{
        val questions=mutableListOf<Questions>()

        val quest1= Questions(
            1,"What country does this flag belong?",
            R.drawable.ad,"Andorra",
            "India","Iran","Ireland",1
        )
        questions.add(quest1)
        val quest2= Questions(
            1,"What country does this flag belong?",
            R.drawable.ae,"Andorra",
            "India","UAE","Ireland",3
        )
        questions.add(quest2)
        val quest3= Questions(
            1,"What country does this flag belong?",
            R.drawable.af,"Andorra",
            "Afghanistan","Iran","Ireland",2
        )
        questions.add(quest3)
        val quest4= Questions(
            1,"What country does this flag belong?",
            R.drawable.ag,"Andorra",
            "India","Iran","Antigua and Barbuda",4
        )
        questions.add(quest4)
        val quest5= Questions(
            1,"What country does this flag belong?",
            R.drawable.ai,"Australia",
            "India","Iran","Ireland",1
        )
        questions.add(quest5)
        val quest6= Questions(
            1,"What country does this flag belong?",
            R.drawable.al,"Andorra",
            "Albania","Iran","Ireland",2
        )
        questions.add(quest6)
        val quest7= Questions(
            1,"What country does this flag belong?",
            R.drawable.am,"Andorra",
            "India","Iran","Armenia",4
        )
        questions.add(quest7)
        val quest8= Questions(
            1,"What country does this flag belong?",
            R.drawable.ao,"Andorra",
            "India","Angola","Ireland",3
        )
        questions.add(quest8)
        val quest9= Questions(
            1,"What country does this flag belong?",
            R.drawable.aq,"Andorra",
            "Antarctica","Iran","Ireland",2
        )
        questions.add(quest9)
        val quest10= Questions(
            1,"What country does this flag belong?",
            R.drawable.ar,"Argentina",
            "India","Iran","Ireland",1
        )
        questions.add(quest10)

        return questions

    }
}