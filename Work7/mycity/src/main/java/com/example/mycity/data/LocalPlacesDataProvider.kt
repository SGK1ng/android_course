package com.example.mycity.data

import com.example.mycity.R
import com.example.mycity.model.Category
import com.example.mycity.model.Place

object LocalPlacesDataProvider {
    val categories = listOf(
        Category("parks", R.string.parks),
        Category("culture", R.string.culture),
        Category("monuments", R.string.monuments)
    )
    val places = listOf(
        Place("eternal", "parks", R.string.eternal_title, R.string.eternal_description),
        Place("attraction", "parks", R.string.attraction_title, R.string.attraction_description),
        Place("veterans", "parks", R.string.veterans_title, R.string.veterans_description),
        Place("drama", "culture", R.string.drama_title, R.string.drama_description),
        Place("opera", "culture", R.string.opera_title, R.string.opera_description),
        Place("gallery", "culture", R.string.gallery_title, R.string.gallery_description),
        Place("rear", "monuments", R.string.rear_title, R.string.rear_description),
        Place("tent", "monuments", R.string.tent_title, R.string.tent_description),
        Place("glory", "monuments", R.string.glory_title, R.string.glory_description)
    )
}
