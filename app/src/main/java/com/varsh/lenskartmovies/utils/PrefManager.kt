package com.varsh.lenskartmovies.utils

import android.content.Context

class PrefManager(context: Context) {

    private val prefs = context.getSharedPreferences("MOVIE_PREFS", Context.MODE_PRIVATE)

    fun saveFavourite(id: Int) {
        val set = prefs.getStringSet("favourites", mutableSetOf()) ?: mutableSetOf()
        set.add(id.toString())
        prefs.edit().putStringSet("favourites", set).apply()
    }

    fun saveWatchlist(id: Int) {
        val set = prefs.getStringSet("watchlist", mutableSetOf()) ?: mutableSetOf()
        set.add(id.toString())
        prefs.edit().putStringSet("watchlist", set).apply()
    }

    fun getFavourites(): Set<String> = prefs.getStringSet("favourites", emptySet()) ?: emptySet()
    fun getWatchlist(): Set<String> = prefs.getStringSet("watchlist", emptySet()) ?: emptySet()
}
