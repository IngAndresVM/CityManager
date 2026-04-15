package com.example.citymanager.test.server.response

import com.example.citymanager.test.asset.getAssetAsString
import com.example.citymanager.test.server.MockResponse

data class SimpleResponseFactory(
    private val code: Int = 200,
    private val headers: List<Pair<String, String>> = emptyList(),
    private val bodyFileName: String? = null
) : MockResponseFactory {
    private val body by lazy {
        if (bodyFileName == null) {
            ""
        } else {
            getAssetAsString(bodyFileName)
        }
    }

    override fun mockResponse() = MockResponse(code = code, headers = headers, body = body)
}
