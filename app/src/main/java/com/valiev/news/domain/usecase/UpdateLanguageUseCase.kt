package com.valiev.news.domain.usecase

import com.valiev.news.domain.entity.Interval
import com.valiev.news.domain.entity.Language
import com.valiev.news.domain.repository.SettingsRepository
import javax.inject.Inject

class UpdateLanguageUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {

    suspend operator fun invoke(language: Language) {
        settingsRepository.updateLanguage(language)
    }
}
