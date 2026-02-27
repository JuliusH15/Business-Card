package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Scaffold(modifier = Modifier.navigationBarsPadding(),
                    containerColor = Color(0xFF90EE90)) { innerPadding ->
                    BusinessCard(name = stringResource(R.string.full_name),
                        title = stringResource(R.string.job_title),
                        phoneNumber = stringResource(R.string.phone_number),
                        email = stringResource(R.string.email_address),
                        socialMediaHandle = stringResource(R.string.social_media_handle),
                        modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun TitleInfo(name: String, title: String, modifier: Modifier = Modifier) {
    val logo = painterResource(R.drawable.android_logo)

    Column(modifier, verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = logo,
            contentDescription = stringResource(R.string.logo_content_description),
            contentScale = ContentScale.Fit
        )

        Text(
            text = name,
            textAlign = TextAlign.Center,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = title,
            textAlign = TextAlign.Center,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ContactInfo(phoneNumber: String, email: String,
                socialMediaHandle: String, modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.Bottom) {
        Row(horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom,
            modifier = Modifier.padding(bottom = 8.dp)) {
            Icon(
                Icons.Filled.Phone,
                contentDescription = stringResource(R.string.phone_icon),
                modifier = Modifier.padding(end = 16.dp),
                tint = Color(0xFF3ddc84)
            )

            Text(
                text = phoneNumber,
                textAlign = TextAlign.Center,
                fontSize = 16.sp
            )
        } //end of 1st Row

        Row(horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom,
            modifier = Modifier.padding(bottom = 8.dp)) {
            Icon(
                Icons.Filled.Share,
                contentDescription = stringResource(R.string.social_media_icon),
                modifier = Modifier.padding(end = 16.dp),
                tint = Color(0xFF3ddc84)
            )

            Text(
                text = socialMediaHandle,
                textAlign = TextAlign.Center,
                fontSize = 16.sp
            )
        } //end of 2nd Row

        Row(horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom,
            modifier = Modifier.padding(bottom = 8.dp)) {
            Icon(
                Icons.Filled.Email,
                contentDescription = stringResource(R.string.email_icon),
                modifier = Modifier.padding(end = 16.dp),
                tint = Color(0xFF3ddc84)
            )

            Text(
                text = email,
                textAlign = TextAlign.Center,
                fontSize = 16.sp
            )
        } //end of 3rd Row


    } //end of column
} //end of ContactInfo

@Composable
fun BusinessCard(name: String, title: String, phoneNumber: String,
                 email: String, socialMediaHandle: String, modifier: Modifier = Modifier) {
   Box(modifier = Modifier.fillMaxSize()) {
        TitleInfo(name,
            title,
            modifier = Modifier.align(Alignment.TopCenter)
        )
        ContactInfo(phoneNumber,
            email,
            socialMediaHandle,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0x90EE90)
@Composable
fun GreetingPreview() {
    BusinessCardTheme {
        BusinessCard(name = stringResource(R.string.full_name),
            title = stringResource(R.string.job_title),
            phoneNumber = stringResource(R.string.phone_number),
            email = stringResource(R.string.email_address),
            socialMediaHandle = stringResource(R.string.social_media_handle))
    }
}