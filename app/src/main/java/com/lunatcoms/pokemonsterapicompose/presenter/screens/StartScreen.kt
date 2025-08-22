package com.lunatcoms.pokemonsterapicompose.presenter.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.lunatcoms.pokemonsterapicompose.R
import com.lunatcoms.pokemonsterapicompose.ui.theme.AppGradients.lightGradient

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun StartScreen() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = lightGradient),
        contentAlignment = Alignment.Center
    ) {

        IconButton(
            onClick = {

            }, modifier = Modifier
                .fillMaxSize()
                .padding(32.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_start_button),
                contentDescription = "Image Button",
                modifier = Modifier.fillMaxSize(),
                tint = Color.White
            )
        }
    }

}