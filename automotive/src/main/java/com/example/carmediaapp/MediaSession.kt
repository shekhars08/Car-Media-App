package com.example.carmediaapp

import androidx.car.app.CarContext
import androidx.car.app.Session
import androidx.car.app.Screen
import androidx.car.app.model.Template
import androidx.car.app.model.CarText
import androidx.car.app.model.Row
import androidx.car.app.model.GridTemplate
import androidx.car.app.model.ItemList
import androidx.car.app.model.TemplateInfo

class MediaSession : Session() {
    override fun onCreateScreen(intent: android.content.Intent): Screen {
        return MediaBrowseScreen(carContext)
    }
}

class MediaBrowseScreen(carContext: CarContext) :
    Screen(carContext) {

    override fun onGetTemplate(): Template {
        val listBuilder = ItemList.Builder()

        // Example media items
        listBuilder.addItem(
            Row.Builder()
                .setTitle("Top Hits")
                .addText("Playlist of trending songs")
                .build()
        )
        listBuilder.addItem(
            Row.Builder()
                .setTitle("Podcasts")
                .addText("Latest tech episodes")
                .build()
        )

        return GridTemplate.Builder()
            .setTitle("Browse Media")
            .setSingleList(listBuilder.build())
            .build()
    }
}