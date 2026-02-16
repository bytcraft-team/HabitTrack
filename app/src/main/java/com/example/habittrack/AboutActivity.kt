package com.example.habittrack

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.widget.SwitchCompat

class AboutActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        val switchDark = findViewById<SwitchCompat>(R.id.switchDark)
        val spinnerLang = findViewById<Spinner>(R.id.spinnerLang)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        switchDark.isChecked = AppPreferences.isDarkMode(this)
        switchDark.setOnCheckedChangeListener { _, checked ->
            AppPreferences.setDarkMode(this, checked)
            AppCompatDelegate.setDefaultNightMode(
                if (checked)
                    AppCompatDelegate.MODE_NIGHT_YES
                else
                    AppCompatDelegate.MODE_NIGHT_NO
            )
        }

        val langs = arrayOf("Français", "العربية")
        spinnerLang.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, langs)

        spinnerLang.setSelection(
            if (AppPreferences.getLanguage(this) == "fr") 0 else 1
        )

        spinnerLang.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    val selectedLang = if (position == 0) "fr" else "ar"
                    if (AppPreferences.getLanguage(this@AboutActivity) != selectedLang) {
                        AppPreferences.setLanguage(this@AboutActivity, selectedLang)
                        recreate()
                    }
                }

                override fun onNothingSelected(parent: AdapterView<*>) {}
            }
        btnLogout.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}
