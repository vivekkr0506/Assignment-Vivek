package com.officeworks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.officeworks.ui.CatalogueApp
import com.officeworks.ui.CatalogueViewModel
import com.officeworks.ui.theme.CatalogueColors
import com.officeworks.ui.theme.OfficeWorksTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val viewModel: CatalogueViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OfficeWorksTheme(dynamicColor = false) {
                Surface(Modifier.fillMaxSize(), color = CatalogueColors.background) {
                    CatalogueApp(viewModel)
                }
            }
        }
    }
}
