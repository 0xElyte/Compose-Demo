package com.example.composedemo.littlelemon

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composedemo.BrandColors
import com.example.composedemo.R
import com.example.composedemo.TopAppBar
import com.example.composedemo.data.DishRepository

@Composable
fun DishDetails(id: Int) {
    val dish = DishRepository.dishes.firstOrNull { it.id == id }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        var counter by remember {
            mutableIntStateOf(1)
        }

        TopAppBar()

        Image(
            painter = painterResource(dish?.image ?: R.drawable.littlelemonlogo),
            contentDescription = dish?.description,
            contentScale = ContentScale.Crop,
            modifier = Modifier.weight(1f)
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f)
        )
        {

            Text(
                text = dish?.name ?: "---",
                style = MaterialTheme.typography.displayMedium
            )

            Text(
                text = dish?.description ?: "Description not available",
                style = MaterialTheme.typography.bodyMedium.copy(color = BrandColors.green),
                modifier = Modifier
                    .fillMaxWidth(0.75f)
                    .padding(top = 5.dp, bottom = 5.dp)
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 16.dp)
            ) {
                TextButton(onClick = { if (counter > 1) counter-- }) {
                    Text(text = "-", style = MaterialTheme.typography.displayMedium)
                }
                Text(
                    text = counter.toString(),
                    style = MaterialTheme.typography.displayMedium,
                    modifier = Modifier.padding(16.dp)
                )
                TextButton(onClick = { counter++ }) {
                    Text(text = "+", style = MaterialTheme.typography.displayMedium)
                }
            }

            val context = LocalContext.current
            Button(
                onClick = {

                    Toast.makeText(
                        context,
                        "Added $counter pcs of ${dish?.name} to cart",
                        Toast.LENGTH_SHORT
                    ).show()
                },
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = stringResource(R.string.add_for) + " ${dish?.price}",
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}