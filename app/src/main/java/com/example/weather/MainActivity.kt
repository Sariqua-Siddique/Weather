package com.example.weather

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory



class MainActivity : AppCompatActivity() {
    lateinit var etCity: EditText
    lateinit var btnSearch: Button
    lateinit var tvResult: TextView

    val apiKey = "1ce9e80f002accc5faf7da865985ce9c"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        etCity = findViewById(R.id.etCity)
        btnSearch = findViewById(R.id.btnSearch)
        tvResult = findViewById(R.id.tvResult)

        btnSearch.setOnClickListener {
            val city = etCity.text.toString().trim()
            if (city.isNotEmpty()) {
                fetchWeather(city)
            } else {
                tvResult.text = "Please enter a city name"
            }
        }


    }

    fun fetchWeather(city: String) {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.openweathermap.org/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service = retrofit.create(WeatherService::class.java)
        val call = service.getWeather(city, apiKey,"metric")

        call.enqueue(object : Callback<WeatherResponse> {
            override fun onResponse(
                call: Call<WeatherResponse>,
                response: Response<WeatherResponse>
            ) {
                if (response.isSuccessful) {
                    val data = response.body()
                    tvResult.text = "City: ${data?.name}\n" +
                            "Temp: ${data?.main?.temp}°C\n" +
                            "Humidity: ${data?.main?.humidity}%\n" +
                            "Condition: ${data?.weather?.get(0)?.description}"
                } else {
                    tvResult.text = "Error: ${response.message()}"
                }
            }
            override fun onFailure(call: Call<WeatherResponse>, t: Throwable) {
                tvResult.text = "Failure: ${t.message}"
            }
        })

    }
}