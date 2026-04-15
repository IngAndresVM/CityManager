package com.example.citymanager.architecture.ui.notification.mapper

import com.example.citymanager.architecture.presentation.notification.PresentationNotification
import com.example.citymanager.architecture.ui.notification.model.UiNotification

interface NotificationUiMapper<in PRESENTATION_NOTIFICATION : PresentationNotification> {
    fun toUi(notification: PRESENTATION_NOTIFICATION): UiNotification
}
