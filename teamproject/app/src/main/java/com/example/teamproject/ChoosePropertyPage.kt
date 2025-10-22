package com.example.teamproject

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.teamproject.ui.theme.*

@Composable
fun ChoosePropertyPage() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ReCoLaWhite)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            ChoosePropertyHeader()
            ChoosePropertySearchBar()
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 25.dp),
                verticalArrangement = Arrangement.spacedBy(27.dp)
            ) {
                item { Spacer(modifier = Modifier.height(0.dp)) }
                item {
                    ChoosePropertyCard(
                        title = "The Maplewood Haven",
                        address = "45 Quiet Pond Drive, Maplewood, GA 30338",
                        location = "Bath",
                        bedrooms = "3 bedroom",
                        distance = "6 mile",
                        imageUrl = "https://api.builder.io/api/v1/image/assets/TEMP/fbd292bc127db43f080e66d6fb7a786f2fd219c4?width=274"
                    )
                }
                item {
                    ChoosePropertyCard(
                        title = "The Grand Street Flat",
                        address = "190A Grand Street, Flat 2, Brooklyn, NY 11201",
                        location = "Manchester",
                        bedrooms = "2 bedroom",
                        distance = "4 mile",
                        imageUrl = "https://api.builder.io/api/v1/image/assets/TEMP/f0943024e73faf24c4808bd4542a3de8983ef9ee?width=274"
                    )
                }
                item {
                    ChoosePropertyCard(
                        title = "The Sand Dollar Studio",
                        address = "33 Dune Lane, Cabana C, Key West, FL 33040",
                        location = "Leeds",
                        bedrooms = "1 bedroom",
                        distance = "3 mile",
                        imageUrl = "https://api.builder.io/api/v1/image/assets/TEMP/e1fe16ddc8a9274517ece1dffd2885f1ef43841b?width=274"
                    )
                }
                item { Spacer(modifier = Modifier.height(0.dp)) }
            }
        }
        ChoosePropertyBottomNavigation(
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
fun ChoosePropertyHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(126.dp)
            .shadow(
                elevation = 18.1.dp,
                spotColor = Color(0x40000000),
                ambientColor = Color(0x40000000)
            )
            .background(ReCoLaHeaderBackground),
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            model = "https://api.builder.io/api/v1/image/assets/TEMP/c91a3a29064a1b6b798ee1646ef3d45cdb09ce32?width=154",
            contentDescription = "Back",
            modifier = Modifier
                .width(77.dp)
                .height(35.dp)
                .align(Alignment.CenterStart)
                .offset(x = 3.dp)
        )
        Text(
            text = "Choose property",
            fontSize = 24.sp,
            color = ReCoLaPrimaryText,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(Alignment.Center)
                .offset(y = 10.dp)
        )
    }
}

@Composable
fun ChoosePropertySearchBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 28.dp)
            .padding(top = 45.dp, bottom = 29.dp)
            .height(38.dp)
            .background(ReCoLaSearchBackground, RoundedCornerShape(15.dp))
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = "https://api.builder.io/api/v1/image/assets/TEMP/d14e9b1adb3ffafe512a2e147ce575b8dc2a5bc7?width=46",
            contentDescription = "Search",
            modifier = Modifier.size(23.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = "search",
            fontSize = 20.sp,
            color = ReCoLaPrimaryText,
            modifier = Modifier.weight(1f)
        )
        AsyncImage(
            model = "https://api.builder.io/api/v1/image/assets/TEMP/43fc2e450303a1e27693e13df23d33cce36c4716?width=60",
            contentDescription = "Filter",
            modifier = Modifier.size(30.dp, 31.dp)
        )
    }
}

@Composable
fun ChoosePropertyCard(
    title: String,
    address: String,
    location: String,
    bedrooms: String,
    distance: String,
    imageUrl: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(142.dp)
            .background(ReCoLaCardBackground, RoundedCornerShape(15.dp))
            .padding(19.dp, 15.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize()
        ) {
            AsyncImage(
                model = imageUrl,
                contentDescription = title,
                modifier = Modifier
                    .width(137.dp)
                    .height(112.dp)
                    .background(Color.Gray, RoundedCornerShape(15.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(19.dp))
            Column(
                modifier = Modifier.fillMaxHeight()
            ) {
                Text(
                    text = title,
                    fontSize = 14.sp,
                    color = ReCoLaPrimaryText,
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier.width(160.dp)
                )
                Spacer(modifier = Modifier.height(9.dp))
                Text(
                    text = address,
                    fontSize = 10.sp,
                    color = ReCoLaPrimaryText,
                    modifier = Modifier.width(160.dp)
                )
                Spacer(modifier = Modifier.height(9.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ChoosePropertyBadge(
                        icon = "https://api.builder.io/api/v1/image/assets/TEMP/f355a388faa1d820e15f7f13c4cc5616432ac197?width=22",
                        text = location
                    )
                    ChoosePropertyBadge(
                        icon = "https://api.builder.io/api/v1/image/assets/TEMP/22923a180194d2a5ded5a3f5e07503968dc70ba3?width=20",
                        text = bedrooms
                    )
                }
                Spacer(modifier = Modifier.height(9.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    AsyncImage(
                        model = "https://api.builder.io/api/v1/image/assets/TEMP/d505bf92e61cfeedc0501eaee1f70e5f075b7e72?width=24",
                        contentDescription = "Distance",
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = distance,
                        fontSize = 10.sp,
                        color = ReCoLaSecondaryText
                    )
                }
            }
        }
    }
}

@Composable
fun ChoosePropertyBadge(icon: String, text: String) {
    Row(
        modifier = Modifier
            .height(17.dp)
            .background(ReCoLaBadgeBackground, RoundedCornerShape(10.dp))
            .padding(horizontal = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        AsyncImage(
            model = icon,
            contentDescription = null,
            modifier = Modifier.size(if (text.contains("bedroom")) 10.dp else 11.dp, if (text.contains("bedroom")) 10.dp else 13.dp)
        )
        Text(
            text = text,
            fontSize = 10.sp,
            color = ReCoLaPrimaryText
        )
    }
}

@Composable
fun ChoosePropertyBottomNavigation(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(89.dp)
            .shadow(
                elevation = 18.1.dp,
                spotColor = Color(0x40000000),
                ambientColor = Color(0x40000000)
            )
            .background(ReCoLaHeaderBackground)
            .padding(horizontal = 34.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = "https://api.builder.io/api/v1/image/assets/TEMP/065453cb9ba56163c167cd655f90ebe782093783?width=126",
                contentDescription = "Bills",
                modifier = Modifier.size(46.dp)
            )
            AsyncImage(
                model = "https://api.builder.io/api/v1/image/assets/TEMP/8a2e58a0c11f9fc0af6705ce347f8322abdd1fa1?width=92",
                contentDescription = "Home",
                modifier = Modifier.size(46.dp)
            )
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(79.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(79.dp)
                        .background(ReCoLaWhite, CircleShape)
                )
                AsyncImage(
                    model = "https://api.builder.io/api/v1/image/assets/TEMP/account_circle_icon.svg",
                    contentDescription = "Profile",
                    modifier = Modifier.size(73.dp),
                    colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(ReCoLaIconBlue)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChoosePropertyPagePreview() {
    TeamProjectTheme {
        ChoosePropertyPage()
    }
}
