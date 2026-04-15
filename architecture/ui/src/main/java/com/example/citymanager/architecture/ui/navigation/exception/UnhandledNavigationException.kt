package com.example.citymanager.architecture.ui.navigation.exception

import com.example.citymanager.architecture.presentation.navigation.PresentationNavigationEvent

class UnhandledNavigationException(event: PresentationNavigationEvent) :
    IllegalArgumentException(
        "Navigation event ${event::class.simpleName} was not handled."
    )
