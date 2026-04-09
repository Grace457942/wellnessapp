 package com.grace.chui_wellnessapp

import android.content.Intent


import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds
 import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.grace.chui_wellnessapp.CheckProgress
import com.grace.chui_wellnessapp.DailyMotivation
import com.grace.chui_wellnessapp.HealthyRecipies
import com.grace.chui_wellnessapp.HydrationAlert
import com.grace.chui_wellnessapp.Meditation
import com.grace.chui_wellnessapp.NutritionAdvice
import com.grace.chui_wellnessapp.StartExercise
import com.grace.chui_wellnessapp.WeeklyGoals
 import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
 import com.grace.chui_wellnessapp.R




 class MainActivity : AppCompatActivity() {
//     The variable is only accessible inside this class
//     a variable to store the ad once it loads
     private var mInterstitialAd: InterstitialAd?=null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        MobileAds.initialize(this)
        val adView = findViewById<AdView>(R.id.adView)
        val adRequest= AdRequest.Builder().build()
        adView.loadAd(adRequest)

//loads the interstitial add
        loadInterstitialAd()
//        Healthy recipe intent
//        finding the views from the layout using their ids

//        create a variable to store the  buttons


//        set on click listener
       val recipies=findViewById<Button>(R.id.recipies)
        recipies.setOnClickListener {
            val recipiesIntent= Intent(applicationContext, HealthyRecipies::class.java)
            startActivity(recipiesIntent)
        }
//


//       nutrition intent

        val nutrition=findViewById<Button>(R.id.nutrition)
//        set on click listener
        nutrition.setOnClickListener {
            val nutritionIntent= Intent(applicationContext, NutritionAdvice::class.java)
            startActivity(nutritionIntent)
//            display the ad
            showInterstitialAd()
        }


//        meditation intent
        val meditation=findViewById<Button>(R.id.meditation)
        meditation.setOnClickListener {
            val meditationIntent= Intent(applicationContext, Meditation::class.java)
            startActivity(meditationIntent)
        }

//        hydration alert
        val hydration=findViewById<Button>(R.id.hydration)
//        SET ONCLICK LISTENER
        hydration.setOnClickListener {
            val hydrationIntent= Intent(applicationContext, HydrationAlert::class.java)
            startActivity(hydrationIntent)
        }

//        start activity intent
        val exercise=findViewById<Button>(R.id.exercise)
        exercise.setOnClickListener {
            val exerciseIntent= Intent(applicationContext, StartExercise::class.java)
            startActivity(exerciseIntent)
        }

//        daily motivation intent
        val motivation=findViewById<Button>(R.id.motivation)
        motivation.setOnClickListener {
            val motivationIntent= Intent(applicationContext, DailyMotivation::class.java)
            startActivity(motivationIntent)
        }

//        weekly goals intent
        val goals=findViewById<Button>(R.id.goals)
        goals.setOnClickListener {
            val goalsIntent= Intent(applicationContext, WeeklyGoals::class.java)
            startActivity(goalsIntent)
        }

//        check progress intent
        val check =findViewById<Button>(R.id.check)
        check.setOnClickListener {
            val checkIntent= Intent(applicationContext, CheckProgress::class.java)
            startActivity(checkIntent)
        }

    }



     fun loadInterstitialAd() {
         val adRequest = AdRequest.Builder().build()

         InterstitialAd.load(
             this,
             "ca-app-pub-3940256099942544/1033173712", // Test ID
             adRequest,
             object : InterstitialAdLoadCallback() {

                 override fun onAdLoaded(ad: InterstitialAd) {
                     mInterstitialAd = ad
                 }

                 override fun onAdFailedToLoad(error: LoadAdError) {
                     mInterstitialAd = null
                 }
             }
         )
     }
     //Show Interstitial ad
     //Show Interstitial ad
     fun showInterstitialAd() {
         if (mInterstitialAd != null) {
             mInterstitialAd?.show(this)
         }
     }





 }