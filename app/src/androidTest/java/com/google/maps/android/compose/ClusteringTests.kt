package com.google.maps.android.compose

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.unit.dp
import com.google.maps.android.clustering.ClusterItem
import com.google.maps.android.compose.clustering.Clustering
import org.junit.Rule
import org.junit.Test

class ClusteringTests {

    @get:Rule
    val composeTestRule = createComposeRule()

    private class TestItem(
        val lat: Double = 0.0,
        val lng: Double = 0.0
    ) : ClusterItem {
        override fun getPosition() = com.google.android.gms.maps.model.LatLng(lat, lng)
        override fun getTitle(): String? = null
        override fun getSnippet(): String? = null
    }

    @OptIn(MapsComposeExperimentalApi::class)
    @Test
    fun testClusteringWithZeroSizeViews() {
        val items = listOf(TestItem())

        composeTestRule.setContent {
            GoogleMap {
                Clustering(
                    items = items,
                    clusterContent = { Box(modifier = Modifier.size(0.dp)) },
                    clusterItemContent = { Box(modifier = Modifier.size(0.dp)) }
                )
            }
        }

        composeTestRule.waitForIdle()
        // test passes if no crash occurs
    }
}
