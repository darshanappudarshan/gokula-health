package com.gokulahealth.util

object Constants {

    const val VACCINATION_CHANNEL_ID = "vaccination_alerts"
    const val HEAT_CYCLE_CHANNEL_ID = "heat_cycle_alerts"

    const val EXTRA_VACCINE_ID = "extra_vaccine_id"
    const val EXTRA_CATTLE_ID = "extra_cattle_id"
    const val EXTRA_CATTLE_NAME = "extra_cattle_name"
    const val EXTRA_VACCINE_NAME = "extra_vaccine_name"
    const val EXTRA_NOTIFICATION_TYPE = "extra_notification_type"

    const val NOTIFICATION_TYPE_VACCINE = "vaccine"
    const val NOTIFICATION_TYPE_HEAT = "heat"

    const val HEAT_CYCLE_DAYS = 21
    const val HEAT_ALERT_BEFORE_DAYS = 3
    const val CATTLE_GESTATION_DAYS = 283

    // Vaccine intervals in days
    val VACCINE_INTERVALS = mapOf(
        "FMD" to 180,               // every 6 months
        "Brucellosis" to 365,       // once yearly (calf vaccination)
        "HS" to 365,                // Haemorrhagic Septicaemia - yearly
        "BQ" to 365,                // Black Quarter - yearly
        "Theileria" to 365,         // yearly
        "Deworming" to 90,          // every 3 months
        "Anthrax" to 365,           // yearly
        "Custom" to 180             // default 6 months
    )

    val VACCINE_NAMES = listOf("FMD", "Brucellosis", "HS", "BQ", "Theileria", "Deworming", "Anthrax", "Custom")

    val BREED_LIST = listOf(
        "Holstein Friesian",
        "Jersey",
        "HF Cross",
        "Gir",
        "Sahiwal",
        "Red Sindhi",
        "Tharparkar",
        "Murrah (Buffalo)",
        "Surti (Buffalo)",
        "Amrit Mahal",
        "Hallikar",
        "Khillari",
        "Deoni",
        "Ongole",
        "Kangayam",
        "Other"
    )

    const val PREF_FARM_NAME = "farm_name"
    const val PREF_MILK_PRICE = "milk_price"
    const val PREF_NOTIFICATIONS_ENABLED = "notifications_enabled"
    const val PREF_LANGUAGE = "language"
    const val PREF_ONBOARDING_COMPLETED = "onboarding_completed"

    const val DEFAULT_MILK_PRICE = 35f
}
