package com.varsh.lenskartmovies

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.varsh.lenskartmovies.fragments.FavouritesFragment
import com.varsh.lenskartmovies.fragments.MoviesFragment
import com.varsh.lenskartmovies.fragments.WatchlistFragment

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)

        bottomNav.setOnItemSelectedListener { item ->
            val fragment: Fragment = when (item.itemId) {
                R.id.navMovies -> MoviesFragment()
                R.id.navFavourites -> FavouritesFragment()
                R.id.navWatchlist -> WatchlistFragment()
                else -> MoviesFragment()
            }

            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit()

            true
        }

        // Default fragment
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, MoviesFragment())
            .commit()
    }
}
