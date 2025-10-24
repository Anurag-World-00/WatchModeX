package com.example.watchmodex.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.watchmodex.common.ResultedState
import com.example.watchmodex.models.getDetailResponse.GetDetailsListResponse
import com.example.watchmodex.repo.Repo
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MyViewModel(
    private val repo: Repo
) : ViewModel() {


    // ----------------------------- //
    // For Paging 3 / Coroutine Use  //
    // ----------------------------- //
    private val _getMoviesDetailState = MutableStateFlow(GetMovieDetailDc())
    val getMoviesDetailState = _getMoviesDetailState.asStateFlow()


    // For movies
    val movies = repo.getAllMovies(type = "movie").cachedIn(viewModelScope)

    // For TV shows
    val tvShows = repo.getAllMovies(type = "tv_series").cachedIn(viewModelScope)


    fun getMoviesDetails(titleId: Int) {
        viewModelScope.launch(Dispatchers.IO) {

            repo.getMovieDetails(titleId).collectLatest {
                when (it) {
                    is ResultedState.Error -> {
                        _getMoviesDetailState.value = GetMovieDetailDc(error = it.error)
                    }

                    ResultedState.Loading -> {
                        _getMoviesDetailState.value = GetMovieDetailDc(loading = true)
                    }

                    is ResultedState.Success -> {
                        _getMoviesDetailState.value = GetMovieDetailDc(data = it.data)
                    }
                }
            }

        }
    }


    // ----------------------------- //
    // For RxKotlin / Single.zip()   //
    // ----------------------------- //




    private val disposables = CompositeDisposable() // ✅ class-level

    init {
        fetchMoviesAndTvShows() // no need to pass disposables
    }

    fun fetchMoviesAndTvShows() {
        val disposable = repo.getMoviesAndTvShowsRx()
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe({ pair ->
                val (movies, tvShows) = pair
                println("Movies count = ${movies.titles.size}")
                println("TV Shows count = ${tvShows.titles.size}")
            }, { error ->
                error.printStackTrace()
            })

        disposables.add(disposable) // ✅ safe
    }

    override fun onCleared() {
        disposables.clear() // ✅ safe cleanup
        super.onCleared()
    }
}

data class GetMovieDetailDc(
    val data: GetDetailsListResponse? = null,
    val error: String = "",
    val loading: Boolean = false
)