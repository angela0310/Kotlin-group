package com.example.teamproject

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.teamproject.ui.theme.*

@Composable
fun MainPage() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ReCoLaWhite)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            HeaderSection()
            SearchBar()
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 25.dp),
                verticalArrangement = Arrangement.spacedBy(22.dp)
            ) {
                item { Spacer(modifier = Modifier.height(0.dp)) }
                item {
                    PropertyCard(
                        title = "The Zenith View",
                        address = "210 Skyline Tower, Apt 42A, Portland, OR 97201",
                        location = "York",
                        bedrooms = "2 bedroom",
                        distance = "2 mile",
                        imageUrl = "https://api.builder.io/api/v1/image/assets/TEMP/752ca3325ccd0985df781dcdc1c2e7603b356211?width=274",
                        isRent = true
                    )
                }
                item {
                    PropertyCard(
                        title = "The Maplewood Haven",
                        address = "45 Quiet Pond Drive, Maplewood, GA 30338",
                        location = "Bath",
                        bedrooms = "3 bedroom",
                        distance = "6 mile",
                        imageUrl = "https://api.builder.io/api/v1/image/assets/TEMP/fbd292bc127db43f080e66d6fb7a786f2fd219c4?width=274",
                        isRent = false
                    )
                }
                item {
                    PropertyCard(
                        title = "The Ocotillo Oasis",
                        address = "88 Dry Creek Road, Unit B, Sedona, AZ 86336",
                        location = "York",
                        bedrooms = "2 bedroom",
                        distance = "2 mile",
                        imageUrl = "https://api.builder.io/api/v1/image/assets/TEMP/f402a07543d15e54bb34b705498e13d42120ae79?width=274",
                        isRent = true
                    )
                }
                item { Spacer(modifier = Modifier.height(0.dp)) }
            }
        }
        BottomNavigationBar(
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
fun HeaderSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(126.dp)
            .shadow(
                elevation = 18.1.dp,
                spotColor = Color(0x40000000),
                ambientColor = Color(0x40000000)
            )
            .background(ReCoLaHeaderBackground)
            .padding(start = 16.dp, end = 16.dp, bottom = 18.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            AsyncImage(
                model = "https://api.builder.io/api/v1/image/assets/TEMP/b5ebdcd08aa1f4916e51b56618412c3fe15f8438?width=70",
                contentDescription = "",
                modifier = Modifier
                    .size(35.dp)
                    .shadow(
                        elevation = 3.5.dp,
                        spotColor = Color(0x40000000),
                        ambientColor = Color(0x40000000)
                    )
            )
            Text(
                text = "ReCoLa",
                fontSize = 24.sp,
                color = ReCoLaPrimaryText,
                modifier = Modifier.align(Alignment.Bottom)
            )
            AsyncImage(
                model = "https://api.builder.io/api/v1/image/assets/TEMP/20b95a7b3473f452a5b65bb4078bac84c8540152?width=96",
                contentDescription = "",
                modifier = Modifier
                    .size(48.dp)
                    .shadow(
                        elevation = 4.dp,
                        spotColor = Color(0x40000000),
                        ambientColor = Color(0x40000000)
                    )
            )
        }
    }
}


@Composable
fun SearchBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 28.dp)
            .padding(top = 35.dp, bottom = 16.dp)
            .height(38.dp)
            .background(ReCoLaSearchBackground, RoundedCornerShape(15.dp))
            .padding(horizontal = 15.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = "https://api.builder.io/api/v1/image/assets/TEMP/d14e9b1adb3ffafe512a2e147ce575b8dc2a5bc7?width=46",
            contentDescription = "",
            modifier = Modifier.size(23.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "search",
            fontSize = 20.sp,
            color = ReCoLaPrimaryText,
            modifier = Modifier.weight(1f)
        )
        AsyncImage(
            model = "https://api.builder.io/api/v1/image/assets/TEMP/43fc2e450303a1e27693e13df23d33cce36c4716?width=60",
            contentDescription = "",
            modifier = Modifier.size(30.dp, 31.dp)
        )
    }
}

@Composable
fun PropertyCard(
    title: String,
    address: String,
    location: String,
    bedrooms: String,
    distance: String,
    imageUrl: String,
    isRent: Boolean
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(142.dp)
            .background(ReCoLaCardBackground, RoundedCornerShape(15.dp))
            .padding(15.dp, 15.dp, 19.dp, 15.dp)

    ) {
        Row(
            modifier = Modifier.fillMaxSize()
        ) {
            AsyncImage(
                model = imageUrl,
                contentDescription = "",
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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = title,
                        fontSize = 14.sp,
                        color = ReCoLaPrimaryText,
                        textDecoration = TextDecoration.Underline,
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = address,
                    fontSize = 10.sp,
                    color = ReCoLaPrimaryText,
                    modifier = Modifier.width(160.dp)
                )
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PropertyBadge(
                        icon = "https://api.builder.io/api/v1/image/assets/TEMP/f355a388faa1d820e15f7f13c4cc5616432ac197?width=22",
                        text = location
                    )
                    PropertyBadge(
                        icon = "https://api.builder.io/api/v1/image/assets/TEMP/22923a180194d2a5ded5a3f5e07503968dc70ba3?width=20",
                        text = bedrooms
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    AsyncImage(
                        model = "https://api.builder.io/api/v1/image/assets/TEMP/d505bf92e61cfeedc0501eaee1f70e5f075b7e72?width=24",
                        contentDescription = "",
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
        if (isRent) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 20.dp)
                    .width(53.dp)
                    .height(20.dp)
                    .shadow(
                        elevation = 4.dp,
                        shape = RoundedCornerShape(topStart = 10.dp, bottomStart = 10.dp),
                        spotColor = Color(0x40000000),
                        ambientColor = Color(0x40000000)
                    )
                    .background(
                        ReCoLaRentBadge,
                        RoundedCornerShape(topStart = 10.dp, bottomStart = 10.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Rent",
                    fontSize = 10.sp,
                    color = ReCoLaWhite,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun PropertyBadge(icon: String, text: String) {
    Row(
        modifier = Modifier
            .height(17.dp)
            .background(ReCoLaBadgeBackground, RoundedCornerShape(10.dp))
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        AsyncImage(
            model = icon,
            contentDescription = "",
            modifier = Modifier.size(10.dp)
        )
        Text(
            text = text,
            fontSize = 10.sp,
            color = ReCoLaPrimaryText
        )
    }
}

@Composable
fun BottomNavigationBar(modifier: Modifier = Modifier) {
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
                contentDescription = "",
                modifier = Modifier.size(63.dp)
            )
            Box(
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(79.dp)
                        .background(ReCoLaWhite, CircleShape)
                )
                AsyncImage(
                    model = "https://api.builder.io/api/v1/image/assets/TEMP/8a2e58a0c11f9fc0af6705ce347f8322abdd1fa1?width=92",
                    contentDescription = "",
                    modifier = Modifier.size(46.dp)
                )
            }
            AsyncImage(
                model = "https://api.builder.io/api/v1/image/assets/TEMP/account_circle_icon.svg",
                contentDescription = "",
                modifier = Modifier.size(73.dp),
                placeholder = painterResource(android.R.drawable.ic_menu_myplaces)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainPagePreview() {
    TeamProjectTheme {
        MainPage()
    }
}
