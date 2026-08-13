package com.valiev.news.data.mapper

import com.valiev.news.domain.entity.RefreshConfig
import com.valiev.news.domain.entity.Settings

fun Settings.toRefreshConfig(): RefreshConfig {
    return RefreshConfig(language, interval, wifiOnly)
}