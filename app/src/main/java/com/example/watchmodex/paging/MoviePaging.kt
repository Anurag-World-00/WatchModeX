package com.example.watchmodex.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.watchmodex.api.ApiService
import com.example.watchmodex.models.Title

class MoviePaging(
    private val apiService: ApiService,
    private var type : String

) : PagingSource<Int, Title>() {
    override fun getRefreshKey(state: PagingState<Int, Title>): Int? {
      return  state.anchorPosition?.let {
            state.closestPageToPosition(it)?.nextKey?.minus(1)
                ?: state.closestPageToPosition(it)?.prevKey
                    ?.plus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Title> {

        val page = params.key ?: 1

        return try {

            val response = apiService.getAllMovies(page = page, pageSize = params.loadSize)

            val movies = response.titles.filter { it.type == type } // ✅ comparison


            LoadResult.Page(
                data = movies,
                prevKey = if (page == 1) null else page.minus(1),
                nextKey = if (movies.isEmpty()) null else page.plus(1)
            )


        } catch (e: Exception) {
            LoadResult.Error(e)
        }


    }
}