package com.manage.services.projectapex.navModel

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Moving
import androidx.compose.material.icons.filled.Person


val navList = listOf(
    NavModel(
        title = "Home",
        imageVector = Icons.Default.Home,
        route = "home"
    ),
    NavModel(
        title = "Reels",
        imageVector = Icons.Default.Moving,
        route = "reels"
    ),

    NavModel(
        title = "Movies",
        imageVector = Icons.Default.Movie,
        route = "movie"
    ),

    NavModel(
        title = "Profile",
        imageVector = Icons.Default.Person,
        route = "profile"
    ),
    )