package ph.edu.comteq.lab2_dumpit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ph.edu.comteq.lab2_dumpit.ui.theme.Lab2_DumpitTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab2_DumpitTheme {
                Scaffold { innerPadding ->
                    BusinessCardApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun BusinessCardApp(modifier: Modifier = Modifier) { //
    Column (
        modifier = Modifier.fillMaxSize().background(Color.Yellow).padding(16.dp), //Add another properties 'background' so that i changed it
        verticalArrangement = Arrangement.Center, //Center the whole column
        horizontalAlignment = Alignment.CenterHorizontally //Horizontally
    ){
        Image(
            painter = painterResource(id = R.drawable.adankristopherbdumpit), //Find your inserted images in src/main/res/drawable
            contentDescription = "Profile picture",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .border( //Add another wrapping 'border' to have white of it
                    width = 4.dp,
                    color = Color.White,
                    shape = CircleShape
                )
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text( //Main label showing your name
            text = "Adan Kristopher B. Dumpit",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(//Create a information of yourself by your position
            text = "Android Developer Student",
            fontSize = 16.sp,
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(32.dp))

        Column(horizontalAlignment = Alignment.CenterHorizontally){ //Just like div move this container horizontally
            ContactInfo( //Shows gmail account
                icon = Icons.Default.Email, //Getting the email icon
                info = "adankristopher.dumpit@gmail.com" //Email account info
            )
            Spacer(modifier = Modifier.height(8.dp))
            ContactInfo( //Wrapping or container of phone no with icon
                icon = Icons.Default.Phone,
                info = "09705326385"
            )
        }

        var isPressed by remember { mutableStateOf(false) }

        Spacer(modifier = Modifier.height(32.dp))
        Button(//Button to go whenever action has been set into
            onClick = { isPressed = !isPressed },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Blue,
                contentColor = Color.White
            )
        ) {
            Text(
                if (isPressed) "Thanks for connecting" else "Connect with me",
                color = Color.White
            ) //Display output
        }
    }
}


@Composable
fun ContactInfo(icon: ImageVector, info: String){
    Row(verticalAlignment = Alignment.CenterVertically) { // Reusable Composable that shows an icon with a text like email or phone
        Icon(icon, contentDescription = null, tint = Color.Blue)
        Spacer(modifier = Modifier.width(8.dp))
        Text(info)
    }
}


@Preview(showBackground = true)
@Composable
fun BusinessCardPreview(){ //For
    Lab2_DumpitTheme {
        BusinessCardApp()
    }
}