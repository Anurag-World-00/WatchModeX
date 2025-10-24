package com.example.watchmodex.api

import com.example.watchmodex.common.API_KEY
import com.example.watchmodex.common.GET_DETAILS_ENDPOINT
import com.example.watchmodex.common.GET_LIST_ENDPOINTS
import com.example.watchmodex.models.GetAllMoviesResponse
import com.example.watchmodex.models.getDetailResponse.GetDetailsListResponse
import io.reactivex.rxjava3.core.Single
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {


    // ----------------------------- //
    // For Paging 3 / Coroutine Use  //
    // ----------------------------- //
    @GET(GET_LIST_ENDPOINTS)
    suspend fun getAllMovies(
        @Query("apiKey") apiKey : String = API_KEY,
        @Query("list_type") list_type : String = "movies",
        @Query("page") page : Int =1,
        @Query("page_size") pageSize : Int = 50,

    ) : GetAllMoviesResponse


    @GET(GET_DETAILS_ENDPOINT)
    suspend fun getMoviesDetail(
        @Path("title_id") titleId : Int,
        @Query("apiKey") apiKey : String = API_KEY,
        @Query("append_to_response") source : String = "sources",

    ) : GetDetailsListResponse


    // ----------------------------- //
    // For RxKotlin / Single.zip()   //
    // ----------------------------- //


    @GET(GET_LIST_ENDPOINTS)
    fun getMoviesRx(
        @Query("apiKey") apiKey: String = API_KEY,
        @Query("list_type") list_type: String = "movie",
        @Query("page") page: Int = 1,
        @Query("page_size") pageSize: Int = 20,
    ): Single<GetAllMoviesResponse>

    @GET(GET_LIST_ENDPOINTS)
    fun getTvShowsRx(
        @Query("apiKey") apiKey: String = API_KEY,
        @Query("list_type") list_type: String = "tv_series",
        @Query("page") page: Int = 1,
        @Query("page_size") pageSize: Int = 20,
    ): Single<GetAllMoviesResponse>

}