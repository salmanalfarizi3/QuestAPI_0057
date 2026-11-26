package com.example.prak11.uicontroller.route


import androidx.annotation.StringRes

interface DestinasiNavigasi {
    val route: String

    @get:StringRes
    val titleRes: Int
}
