package com.lorotradepirata.app.ui.translation

import android.content.Context
import android.speech.tts.TextToSpeech
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lorotradepirata.app.data.AppDatabase
import com.lorotradepirata.app.data.TranslationEntity
import com.lorotradepirata.app.ml.SignDictionary
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.Locale

class TranslationViewModel : ViewModel() {

    private val _detectedWords = MutableStateFlow<List<String>>(emptyList())
    val detectedWords: StateFlow<List<String>> = _detectedWords

    private val _currentTranslation = MutableStateFlow("")
    val currentTranslation: StateFlow<String> = _currentTranslation

    private var tts: TextToSpeech? = null
    private var db: AppDatabase? = null

    fun initTts(context: Context) {
        if (tts == null) {
            tts = TextToSpeech(context) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    tts?.language = Locale("es", "ES")
                }
            }
        }
        if (db == null) {
            db = AppDatabase.getInstance(context)
        }
    }

    fun onSignDetected(englishLabel: String) {
        val spanish = SignDictionary.translate(englishLabel)
        _currentTranslation.value = spanish
        _detectedWords.value = (_detectedWords.value + spanish).takeLast(10)
        viewModelScope.launch {
            db?.translationDao()?.insert(
                TranslationEntity(wordEnglish = englishLabel, wordSpanish = spanish)
            )
        }
    }

    fun speakCurrent() {
        val text = _currentTranslation.value
        if (text.isNotEmpty()) {
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
        }
    }

    override fun onCleared() {
        super.onCleared()
        tts?.shutdown()
    }
}
