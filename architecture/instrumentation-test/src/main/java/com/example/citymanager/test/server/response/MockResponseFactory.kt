package com.example.citymanager.test.server.response

import com.example.citymanager.test.server.MockResponse

interface MockResponseFactory {
    fun mockResponse(): MockResponse
}
