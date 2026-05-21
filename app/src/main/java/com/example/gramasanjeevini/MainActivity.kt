package com.example.gramasanjeevini

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val medicineName = findViewById<EditText>(R.id.medicineName)
        val shopName = findViewById<EditText>(R.id.shopName)
        val locationName = findViewById<EditText>(R.id.locationName)
        val searchButton = findViewById<Button>(R.id.searchButton)
        val resultText = findViewById<TextView>(R.id.resultText)

        searchButton.setOnClickListener {

            val medicine = medicineName.text.toString()
            val shop = shopName.text.toString()
            val location = locationName.text.toString()

            if (medicine.isEmpty() ||
                shop.isEmpty() ||
                location.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                resultText.text =
                    "Medicine: $medicine\n" +
                            "Available at: $shop\n" +
                            "Location: $location\n" +
                            "Status: Available"

                Toast.makeText(
                    this,
                    "Search Successful",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}