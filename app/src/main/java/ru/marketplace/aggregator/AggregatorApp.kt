package ru.marketplace.aggregator

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Точка входа приложения.
 *
 * @HiltAndroidApp включает внедрение зависимостей Hilt.
 */
@HiltAndroidApp
class AggregatorApp : Application()
