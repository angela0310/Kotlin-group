package com.example.teamproject

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.teamproject.ui.theme.*

@Composable
fun AddTenantPage() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ReCoLaWhite),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 480.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AddTenantHeader()
            
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 100.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(71.dp))
                
                AsyncImage(
                    model = "https://api.builder.io/api/v1/image/assets/cc84a991abff4137a94a6eafc3f7493f/2b413a7301aeb598518bf6151ef041d9a54cffec?placeholderIfAbsent=true",
                    contentDescription = "",
                    modifier = Modifier.size(51.dp)
                )
                
                Spacer(modifier = Modifier.height(6.dp))
                
                Text(
                    text = "Add photo",
                    fontSize = 24.sp,
                    color = ReCoLaIconBlue,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(58.dp))
                
                InputField(placeholder = "Tenant name")
                
                Spacer(modifier = Modifier.height(10.dp))
                
                InputField(placeholder = "Contact phone number")
                
                Spacer(modifier = Modifier.height(10.dp))
                
                InputField(placeholder = "Email")
                
                Spacer(modifier = Modifier.height(14.dp))
                
                InputField(placeholder = "Property (tap to choose)")
                
                Spacer(modifier = Modifier.height(15.dp))
                
                ContractDateField()
                
                Spacer(modifier = Modifier.height(14.dp))
                
                InputField(placeholder = "Note")
                
                Spacer(modifier = Modifier.height(23.dp))
                
                ActionButtons()
                
                Spacer(modifier = Modifier.height(27.dp))
            }
            
            AddTenantBottomNavigation()
        }
    }
}

@Composable
fun AddTenantHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 18.dp,
                spotColor = Color(0x40000000),
                ambientColor = Color(0x40000000)
            )
            .background(ReCoLaHeaderBackground)
            .padding(top = 76.dp, bottom = 15.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = "https://api.builder.io/api/v1/image/assets/cc84a991abff4137a94a6eafc3f7493f/db21b17daa8522419b0089e5b86fe97e784da37f?placeholderIfAbsent=true",
                contentDescription = "",
                modifier = Modifier
                    .width(77.dp)
                    .height(35.dp)
            )
            
            Spacer(modifier = Modifier.width(57.dp))
            
            Text(
                text = "Add tenant",
                fontSize = 24.sp,
                color = ReCoLaPrimaryText,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f)
            )
            
            Spacer(modifier = Modifier.width(77.dp))
        }
    }
}

@Composable
fun InputField(placeholder: String) {
    Box(
        modifier = Modifier
            .width(312.dp)
            .background(
                Color(0x4DA8DADC),
                RoundedCornerShape(10.dp)
            )
            .border(
                width = 1.dp,
                color = Color(0xB3023047),
                shape = RoundedCornerShape(10.dp)
            )
            .padding(horizontal = 14.dp, vertical = 16.dp)
    ) {
        Text(
            text = placeholder,
            fontSize = 18.sp,
            color = ReCoLaIconBlue
        )
    }
}

@Composable
fun ContractDateField() {
    Box(
        modifier = Modifier
            .width(312.dp)
            .background(
                Color(0x4DA8DADC),
                RoundedCornerShape(10.dp)
            )
            .border(
                width = 1.dp,
                color = Color(0xB3023047),
                shape = RoundedCornerShape(10.dp)
            )
            .padding(horizontal = 14.dp, vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Contract start - end",
                fontSize = 18.sp,
                color = ReCoLaIconBlue
            )
            
            AsyncImage(
                model = "https://api.builder.io/api/v1/image/assets/cc84a991abff4137a94a6eafc3f7493f/92ff23861f276a151e69fcf3330db9fb48db1f00?placeholderIfAbsent=true",
                contentDescription = "",
                modifier = Modifier.size(26.dp)
            )
        }
    }
}

@Composable
fun ActionButtons() {
    Row(
        modifier = Modifier.width(314.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .shadow(
                    elevation = 4.dp,
                    shape = RoundedCornerShape(10.dp),
                    spotColor = Color(0x40000000),
                    ambientColor = Color(0x40000000)
                )
                .background(
                    Color.Transparent,
                    RoundedCornerShape(10.dp)
                )
                .border(
                    width = 1.dp,
                    color = ReCoLaIconBlue,
                    shape = RoundedCornerShape(10.dp)
                )
                .padding(horizontal = 5.dp, vertical = 7.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Save & New",
                fontSize = 18.sp,
                color = ReCoLaIconBlue
            )
        }
        
        Spacer(modifier = Modifier.width(20.dp))
        
        Box(
            modifier = Modifier
                .weight(1f)
                .shadow(
                    elevation = 4.dp,
                    shape = RoundedCornerShape(10.dp),
                    spotColor = Color(0x40000000),
                    ambientColor = Color(0x40000000)
                )
                .background(
                    ReCoLaBadgeBackground,
                    RoundedCornerShape(10.dp)
                )
                .padding(horizontal = 5.dp, vertical = 6.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Save and leave",
                fontSize = 18.sp,
                color = ReCoLaIconBlue
            )
        }
    }
}

@Composable
fun AddTenantBottomNavigation() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(89.dp)
            .shadow(
                elevation = 18.dp,
                spotColor = Color(0x40000000),
                ambientColor = Color(0x40000000)
            )
            .background(ReCoLaHeaderBackground)
            .padding(horizontal = 31.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = "https://api.builder.io/api/v1/image/assets/cc84a991abff4137a94a6eafc3f7493f/085241f710bc9677044121d05e1e35bb33e4a18a?placeholderIfAbsent=true",
                contentDescription = "",
                modifier = Modifier.size(63.dp)
            )
            
            AsyncImage(
                model = "https://api.builder.io/api/v1/image/assets/cc84a991abff4137a94a6eafc3f7493f/8c38b6c6206f0fc7bb69d0ac83a2228199959176?placeholderIfAbsent=true",
                contentDescription = "",
                modifier = Modifier.size(46.dp)
            )
            
            AsyncImage(
                model = "https://api.builder.io/api/v1/image/assets/cc84a991abff4137a94a6eafc3f7493f/b97d1b819891b8cd97e7954dc6841c16a5a617fd?placeholderIfAbsent=true",
                contentDescription = "",
                modifier = Modifier.size(79.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddTenantPagePreview() {
    TeamProjectTheme {
        AddTenantPage()
    }
}
