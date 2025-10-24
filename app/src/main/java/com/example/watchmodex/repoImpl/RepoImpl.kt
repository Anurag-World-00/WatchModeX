package com.example.watchmodex.repoImpl

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.watchmodex.api.ApiService
import com.example.watchmodex.common.ResultedState
import com.example.watchmodex.models.GetAllMoviesResponse
import com.example.watchmodex.models.Title
import com.example.watchmodex.models.getDetailResponse.GetDetailsListResponse
import com.example.watchmodex.paging.MoviePaging
import com.example.watchmodex.repo.Repo
import io.reactivex.rxjava3.core.Single
import io.reactivex.rxjava3.functions.BiFunction
import io.reactivex.rxjava3.schedulers.Schedulers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class RepoImpl(private val apiService: ApiService) : Repo {


    // ----------------------------- //
    // For Paging 3 / Coroutine Use  //
    // ----------------------------- //

    override fun getAllMovies(type: String): Flow<PagingData<Title>> {

        return Pager(
            config = PagingConfig(pageSize = 30, enablePlaceholders = false),
            pagingSourceFactory = { MoviePaging(apiService, type) }
        ).flow


    }

    override fun getMovieDetails(titleId: Int): Flow<ResultedState<GetDetailsListResponse>> = flow {
        emit(ResultedState.Loading)


        try {

            val data = apiService.getMoviesDetail(titleId)
            emit(ResultedState.Success(data))


        } catch (e: Exception) {
            emit(ResultedState.Error(e.message.toString()))
        }

    }


    // ----------------------------- //
    // For RxKotlin / Single.zip()   //
    // ----------------------------- //

    override fun getMoviesAndTvShowsRx(): Single<Pair<GetAllMoviesResponse, GetAllMoviesResponse>> {
        val moviesSingle = apiService.getMoviesRx(page = 1)
            .subscribeOn(Schedulers.io())
        val tvShowsSingle = apiService.getTvShowsRx(page = 1)
            .subscribeOn(Schedulers.io())

        return Single.zip(
            moviesSingle,
            tvShowsSingle,
            BiFunction<GetAllMoviesResponse, GetAllMoviesResponse, Pair<GetAllMoviesResponse, GetAllMoviesResponse>> { movies, tvShows ->
                Pair(movies, tvShows)
            }
        )
    }
}
