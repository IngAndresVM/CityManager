package com.example.citymanager.test.server.response

import com.example.citymanager.test.server.MockResponse

sealed class ErrorResponseFactory {
    object NotFound : MockResponseFactory {
        override fun mockResponse() = MockResponse(code = 404)
    }
}
