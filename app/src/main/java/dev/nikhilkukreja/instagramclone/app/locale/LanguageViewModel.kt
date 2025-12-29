package dev.nikhilkukreja.instagramclone.app.locale

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class LanguageViewModel @Inject constructor(
    private val appLocaleManger: AppLocaleManger
): ViewModel() {
    private  val _selectedLanguage = MutableStateFlow(appLocaleManger.getLanguageCode())
    val selectedLanguage = _selectedLanguage.asStateFlow()


    fun changeLanguage(languageCode: String) {
        appLocaleManger.changeLanguage(languageCode)
        _selectedLanguage.value = languageCode
    }
}