package com.example.watchmodex.repo

import androidx.paging.PagingData
import com.example.watchmodex.common.ResultedState
import com.example.watchmodex.models.GetAllMoviesResponse
import com.example.watchmodex.models.Title
import com.example.watchmodex.models.getDetailResponse.GetDetailsListResponse
import io.reactivex.rxjava3.core.Single
import kotlinx.coroutines.flow.Flow

interface Repo {

     fun getAllMovies(type : String) : Flow<PagingData<Title>>

     fun getMovieDetails(titleId : Int) : Flow<ResultedState<GetDetailsListResponse>>

     fun getMoviesAndTvShowsRx(): Single<Pair<GetAllMoviesResponse, GetAllMoviesResponse>>

}