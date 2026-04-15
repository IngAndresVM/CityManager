package com.example.citymanager.test.server

import com.example.citymanager.test.server.response.MockResponseFactory

data class MockRequestResponseFactory(
    val request: MockRequest,
    val responseFactory: MockResponseFactory
)
