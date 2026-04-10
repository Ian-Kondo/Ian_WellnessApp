package com.example.ian_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.MobileAdsInitProvider
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {

    private var myInterstitialAd : InterstitialAd? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //code comes here

        //initialize mobile ads
        MobileAds.initialize(this)
        //load interstitial ads
        loadInterstitialAd()
        val adView : AdView = findViewById(R.id.adView)

        //request an ad from admob
        val adRequest = AdRequest.Builder().build()

        //show the ad from admob in the adview ui
        adView.loadAd(adRequest)

        //

        val healthy_recipes_btn: Button = findViewById(R.id.healthy_recipes)

        //create a click listener for it

        healthy_recipes_btn.setOnClickListener {
            val intent = Intent(applicationContext, HealthyRecipesActivity::class.java)
            startActivity(intent)

            //show interstitial ad
            showInterstitialAd()

        }
        //end of healthy recipe btn

        val  nutrition_advice_btn: Button = findViewById(R.id.Nutrition_Advice)

        nutrition_advice_btn.setOnClickListener {
            val intent = Intent(applicationContext, NutritionAdviceActivity::class.java)
            startActivity(intent)
            //show the interstitial ad
            showInterstitialAd()
        }
        //end of nutrition advice btn



        val meditationBtn : Button = findViewById(R.id.meditation)
        meditationBtn.setOnClickListener {
            val intent = Intent(applicationContext, MeditationActivity::class.java)
            startActivity(intent)
            //show the interstitial ad
            showInterstitialAd()
        }

       val hydration_alert_Btn : Button = findViewById(R.id.Hydrartion_Alert)
        hydration_alert_Btn.setOnClickListener {
            val intent = Intent(applicationContext, hydration_alert_Btn ::class.java)
            startActivity(intent)
            //show the interstitial ad
            showInterstitialAd()
        }

        val start_exercise_Btn : Button = findViewById(R.id.Start_Exercise)
        start_exercise_Btn.setOnClickListener {
            val intent = Intent(applicationContext, start_exercise_Btn::class.java )
            startActivity(intent)
            //show interstitial ad
            showInterstitialAd()
        }

        val weekly_goals_Btn : Button =findViewById(R.id.Weekly_Goals)
        weekly_goals_Btn.setOnClickListener {
            val intent = Intent(applicationContext, weekly_goals_Btn ::class.java)
            startActivity(intent)
            //show interstitial ad
            showInterstitialAd()
        }

        val check_progress_Btn : Button = findViewById(R.id.Check_Progress)
        check_progress_Btn.setOnClickListener {
            val intent = Intent(applicationContext, check_progress_Btn ::class.java)
            startActivity(intent)
            //show interstitial ad
            showInterstitialAd()
        }
        val daily_motivation_Btn : Button = findViewById(R.id.Daily_Motivation)
        daily_motivation_Btn.setOnClickListener {
            val intent = Intent(applicationContext, daily_motivation_Btn::class.java)
            startActivity(intent)

            //show interstitial ad
            showInterstitialAd()

        }
        val contactBtn : Button = findViewById(R.id.contactUs_btn)
        contactBtn.setOnClickListener {
            val intent = Intent(applicationContext, ContactUsActivity::class.java)
            startActivity(intent)
            showInterstitialAd()
        }

     }

    //function to load interstitial ad
    fun loadInterstitialAd(){
        val adRequest = AdRequest.Builder().build()

        InterstitialAd.load(
            this,"ca-app-pub-3940256099942544/1033173712",adRequest,object : InterstitialAdLoadCallback(){
                override fun onAdLoaded(ad: InterstitialAd) {
                    myInterstitialAd = ad

                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    myInterstitialAd = null
                }

            }
        )
    }

    //function to show interstitial ad
    fun showInterstitialAd(){
        if (myInterstitialAd != null){
            myInterstitialAd?.show(this)
        }else {
            Toast.makeText(this, "Ad not loaded", Toast.LENGTH_SHORT).show()

        }
    }
}
            



