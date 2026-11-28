package com.example.myandroidapp
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.vidget.FrameLayout
import android.vidget.ImageView
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(avedInstanceState)
        val rootLayout = ImageView(this).apply {
            setBackgroundColor(Color.parseColor('#121212'))}
        val ImageView = ImageView(this).apply {
            setImageResource(R.drawable.pong_hg)
            scaleType = ImageView.ScaleType.CENTER_CROP
            LayoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT,
                Gravity.CENTER)}
        rootLayout.addView(ImageView)
        setContentView(rootLayout)}}
    
            
  



