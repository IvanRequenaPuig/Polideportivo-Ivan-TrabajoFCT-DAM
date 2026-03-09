package com.netflix.trabajofct

import android.content.Context
import com.google.firebase.auth.FirebaseAuth
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object SharedPrefManager {

    private const val KEY_PAYMENT_LIST = "payment_list"
    private const val KEY_DOCUMENT_LIST = "document_list"

    private val gson = Gson()

    private fun getUserUid(): String? {
        return FirebaseAuth.getInstance().currentUser?.uid
    }

    private fun getPrefsNamePayment(): String? {
        val uid = getUserUid() ?: return null
        return "prefs_payment_cards_$uid"
    }

    private fun getPrefsNameDocument(): String? {
        val uid = getUserUid() ?: return null
        return "prefs_document_passes_$uid"
    }

    fun savePaymentCards(context: Context, list: List<PaymentCard>) {
        val prefsName = getPrefsNamePayment() ?: return
        val prefs = context.getSharedPreferences(prefsName, Context.MODE_PRIVATE)
        val json = gson.toJson(list)
        prefs.edit().putString(KEY_PAYMENT_LIST, json).apply()
    }

    fun loadPaymentCards(context: Context): MutableList<PaymentCard> {
        val prefsName = getPrefsNamePayment() ?: return mutableListOf()
        val prefs = context.getSharedPreferences(prefsName, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_PAYMENT_LIST, null) ?: return mutableListOf()
        val type = object : TypeToken<MutableList<PaymentCard>>() {}.type
        return gson.fromJson(json, type) ?: mutableListOf()
    }

    fun saveDocumentPasses(context: Context, list: List<DocumentPass>) {
        val prefsName = getPrefsNameDocument() ?: return
        val prefs = context.getSharedPreferences(prefsName, Context.MODE_PRIVATE)
        val json = gson.toJson(list)
        prefs.edit().putString(KEY_DOCUMENT_LIST, json).apply()
    }

    fun loadDocumentPasses(context: Context): MutableList<DocumentPass> {
        val prefsName = getPrefsNameDocument() ?: return mutableListOf()
        val prefs = context.getSharedPreferences(prefsName, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_DOCUMENT_LIST, null) ?: return mutableListOf()
        val type = object : TypeToken<MutableList<DocumentPass>>() {}.type
        return gson.fromJson(json, type) ?: mutableListOf()
    }
}
