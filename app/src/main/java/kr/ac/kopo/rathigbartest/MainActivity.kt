package com.example.ratingbareventtest // 본인의 실제 패키지명으로 유지하세요

import android.os.Bundle
import android.widget.Button
import android.widget.RatingBar
import androidx.appcompat.app.AppCompatActivity
import kr.ac.kopo.rathigbartest.R

class MainActivity : AppCompatActivity() {

    // RatingBar 변수 선언 (지연 초기화)
    private lateinit var rating1: RatingBar
    private lateinit var rating2: RatingBar
    private lateinit var rating3: RatingBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // XML 레이아웃의 뷰들과 연결
        rating1 = findViewById(R.id.rating1)
        rating2 = findViewById(R.id.rating2)
        rating3 = findViewById(R.id.rating3)
        val btnInc = findViewById<Button>(R.id.btn_inc)
        val btnDec = findViewById<Button>(R.id.btn_dec)

        // 증가시키기 버튼 이벤트 리스너
        btnInc.setOnClickListener {
            rating1.rating = rating1.rating + rating1.stepSize
            rating2.rating = rating2.rating + rating2.stepSize
            rating3.rating = rating3.rating + rating3.stepSize
        }

        // 감소시키기 버튼 이벤트 리스너
        btnDec.setOnClickListener {
            rating1.rating = rating1.rating - rating1.stepSize
            rating2.rating = rating2.rating - rating2.stepSize
            rating3.rating = rating3.rating - rating3.stepSize
        }
    }
}