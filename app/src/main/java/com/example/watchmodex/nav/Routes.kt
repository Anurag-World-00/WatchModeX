package com.example.watchmodex.nav

import kotlinx.serialization.Serializable

sealed class Routes {
    
    @Serializable
    data object HomeScreenRoutes : Routes()
    
    
    @Serializable
    data class DetailScreenRoutes(
        val titleId : Int
    ) : Routes()
    
    
}