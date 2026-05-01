package app.bcgap.store.data.service

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface BCGapService {

    @POST("/v1/public/install")
    suspend fun install(@Body request: BCGapRequest): Response<BCGapResponse>

    @POST("/v1/public/refresh")
    suspend fun refresh(@Body request: BCGapRequest): Response<BCGapResponse>
}

data class BCGapRequest(
    val bundle: String,
)

data class BCGapResponse(
    val url: String,
)