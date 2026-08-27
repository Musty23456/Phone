package com.example.phonelookup

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import io.michaelrocks.libphonenumber.android.NumberParseException
import io.michaelrocks.libphonenumber.android.PhoneNumberToCarrierMapper
import io.michaelrocks.libphonenumber.android.PhoneNumberUtil
import io.michaelrocks.libphonenumber.android.geocoding.PhoneNumberOfflineGeocoder
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var editPhoneNumber: EditText
    private lateinit var resultText: TextView
    private lateinit var btnLookup: Button
    private lateinit var btnSearchWeb: Button

    private var lastQuery: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editPhoneNumber = findViewById(R.id.editPhoneNumber)
        resultText = findViewById(R.id.resultText)
        btnLookup = findViewById(R.id.btnLookup)
        btnSearchWeb = findViewById(R.id.btnSearchWeb)

        btnLookup.setOnClickListener { performLookup() }
        btnSearchWeb.setOnClickListener { openWebSearch() }
    }

    private fun performLookup() {
        val raw = editPhoneNumber.text.toString().trim()
        if (raw.isEmpty()) {
            Toast.makeText(this, "Da fatan za a shigar da lamba", Toast.LENGTH_SHORT).show()
            return
        }

        val phoneUtil = PhoneNumberUtil.createInstance(this)
        val geocoder = PhoneNumberOfflineGeocoder.getInstance(this)
        val carrierMapper = PhoneNumberToCarrierMapper.getInstance(this)

        try {
            // Default region used only if the user doesn't type a country code (+234, +1, etc.)
            val number = phoneUtil.parse(raw, "NG")

            val isValid = phoneUtil.isValidNumber(number)
            if (!isValid) {
                resultText.text = "Lambar ba ta inganta ba. Ka tabbatar ka rubuta ta daidai tare da lambar ƙasa (misali +234...)."
                btnSearchWeb.visibility = android.view.View.GONE
                return
            }

            val region = phoneUtil.getRegionCodeForNumber(number) ?: "Ba a sani ba"
            val geoDescription = geocoder.getDescriptionForNumber(number, Locale.ENGLISH)
            val carrierName = carrierMapper.getNameForNumber(number, Locale.ENGLISH)
            val numberType = phoneUtil.getNumberType(number)
            val formatted = phoneUtil.format(number, PhoneNumberUtil.PhoneNumberFormat.INTERNATIONAL)

            val typeDescription = when (numberType) {
                PhoneNumberUtil.PhoneNumberType.MOBILE -> "Wayar hannu (Mobile)"
                PhoneNumberUtil.PhoneNumberType.FIXED_LINE -> "Layin gida (Landline)"
                PhoneNumberUtil.PhoneNumberType.FIXED_LINE_OR_MOBILE -> "Mobile ko Landline"
                PhoneNumberUtil.PhoneNumberType.VOIP -> "VoIP"
                PhoneNumberUtil.PhoneNumberType.TOLL_FREE -> "Toll-free"
                PhoneNumberUtil.PhoneNumberType.PREMIUM_RATE -> "Premium rate"
                else -> "Ba a tantance ba"
            }

            val sb = StringBuilder()
            sb.append("Lamba: $formatted\n\n")
            sb.append("Ƙasa/Yanki: $region\n")
            if (geoDescription.isNotEmpty()) {
                sb.append("Gari/Wuri: $geoDescription\n")
            }
            if (carrierName.isNotEmpty()) {
                sb.append("Kamfanin Waya (Carrier): $carrierName\n")
            } else {
                sb.append("Kamfanin Waya: Ba a samu bayani ba (yakan faru da lambobi da aka canja carrier - number ported)\n")
            }
            sb.append("Nau'in Lamba: $typeDescription\n")

            resultText.text = sb.toString()

            lastQuery = formatted
            btnSearchWeb.visibility = android.view.View.VISIBLE

        } catch (e: NumberParseException) {
            resultText.text = "An kasa fahimtar lambar. Ka tabbatar an rubuta ta daidai (misali +2348012345678)."
            btnSearchWeb.visibility = android.view.View.GONE
        }
    }

    /**
     * Opens a normal web search for the number in the user's browser.
     * This relies only on public search engines (no scraping, no private APIs)
     * and is intended for numbers the user has a legitimate reason to look up.
     */
    private fun openWebSearch() {
        if (lastQuery.isEmpty()) return
        val query = Uri.encode("\"$lastQuery\"")
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/search?q=$query"))
        startActivity(intent)
    }
}
