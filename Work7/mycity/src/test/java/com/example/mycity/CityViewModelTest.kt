package com.example.mycity

import androidx.lifecycle.SavedStateHandle
import com.example.mycity.ui.CityViewModel
import org.junit.Assert.assertEquals
import org.junit.Test

class CityViewModelTest {
    @Test fun selectingCategorySelectsFirstPlace() {
        val model = CityViewModel(SavedStateHandle())
        model.selectCategory("parks")
        assertEquals("eternal", model.uiState.value.placeId)
    }
    @Test fun selectingPlaceUpdatesState() {
        val model = CityViewModel(SavedStateHandle())
        model.selectCategory("parks")
        model.selectPlace("veterans")
        assertEquals("veterans", model.uiState.value.placeId)
    }
    @Test fun wrongCategoryDoesNotChangeSelection() {
        val model = CityViewModel(SavedStateHandle())
        model.selectCategory("parks")
        model.selectPlace("opera")
        assertEquals("eternal", model.uiState.value.placeId)
    }
}
