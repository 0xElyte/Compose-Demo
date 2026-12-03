package com.example.composedemo.littlelemon

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composedemo.BrandColors
import com.example.composedemo.R

@Composable
fun UpperPanel() {
    Column(
        modifier = Modifier.background(BrandColors.green)
            .padding(start = 12.dp, end = 12.dp, top = 16.dp, bottom = 16.dp)
    ) {
        Text(
            text = stringResource(id = R.string.title),
            style = MaterialTheme.typography.displayLarge,
//            fontSize = 40.sp,
//            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.little_lemon_yellow)
        )
        Text(
            text = stringResource(id = R.string.location),
            style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.W500),
            color = BrandColors.cloud
        )
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .padding(top = 20.dp)
        ) {
            Text(
                text = stringResource(id = R.string.description),
                style = MaterialTheme.typography.bodyMedium,
                color = BrandColors.cloud,
                modifier = Modifier
                    .padding(bottom = 28.dp, end = 20.dp)
                    .fillMaxWidth(0.6f)
            )
            Image(
                painter = painterResource(id = R.drawable.upperpanelimage),
                contentDescription = "Upper Panel Image",
                modifier = Modifier.clip(RoundedCornerShape(10.dp))
            )
        }
        Button(
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.little_lemon_yellow),    // Background color
                contentColor = BrandColors.green      // Text/Icon color
            ),
            shape = MaterialTheme.shapes.small,
            onClick = { }
        ) {
            Text(
                text = stringResource(id = R.string.order_button_text),
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                ),
            )
        }
    }
}

/*
@Composable
fun HeroSection(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Column(
        modifier
            .fillMaxWidth()
            .background(BrandColors.green)
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.little_lemon),
            fontSize = 40.sp,
            fontWeight = FontWeight.ExtraBold,
            color = BrandColors.yellow,
            modifier = Modifier.padding(top = 16.dp)
        )

        Text(
            text = stringResource(R.string.chicago),
            color = BrandColors.cloud,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            Text(
                text = stringResource(R.string.hero_description),
                color = BrandColors.cloud,
                fontSize = 18.sp,
                lineHeight = 20.sp,
                modifier = Modifier.weight(0.6f)
            )

            Image(
                painter = painterResource(R.drawable.little_lemon_hero_image),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .padding(start = 16.dp)
                    .clip(shape = RoundedCornerShape(size = 10.dp))
                    .weight(0.4f)
                    .height(120.dp)
            )
        }

        Button(
            onClick = {
                Toast.makeText(
                    context, "Order Successful", Toast.LENGTH_SHORT
                ).show()
            },
            colors = ButtonDefaults.buttonColors(containerColor = BrandColors.yellow),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text(
                text = stringResource(R.string.hero_cta_btn_text),
                color = colorResource(R.color.text_black),
                fontSize = 18.sp,
                fontWeight = FontWeight.W500,
            )
        }
    }
}
 */