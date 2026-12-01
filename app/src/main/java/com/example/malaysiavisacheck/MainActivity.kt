package com.example.malaysiavisacheck

import android.os.Bundle
import android.content.Intent
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF082B86)
private val Blue = Color(0xFF1458D4)
private val Red = Color(0xFFE32636)
private val Gold = Color(0xFFFFC928)
private val Pale = Color(0xFFF2F6FF)
private val Ink = Color(0xFF10245B)

data class Service(val title: String, val subtitle: String, val icon: ImageVector)
private val services = listOf(
    Service("eVisa Check", "Electronic visa information", Icons.Default.Public),
    Service("E-pass Check", "Employment pass information", Icons.Default.Badge),
    Service("Foreigner Worker Visa (PLKS)", "Foreign worker permit information", Icons.Default.Groups),
    Service("Student Visa", "Student pass information", Icons.Default.School),
    Service("FOMEMA Medical Check", "Medical examination information", Icons.Default.MedicalServices),
    Service("CIDB Check", "Construction worker registration", Icons.Default.Engineering)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme(colorScheme = lightColorScheme(primary = Navy, secondary = Blue, background = Pale)) { AppRoot() } }
    }
}

@Composable
fun AppRoot() {
    var page by remember { mutableStateOf("welcome") }
    var selected by remember { mutableStateOf<Service?>(null) }
    when (page) {
        "welcome" -> WelcomeScreen { page = "home" }
        "about" -> AboutScreen(onBack = { page = "home" })
        "services" -> HomeScreen(onAbout = { page = "about" }, onService = { selected = it; page = "detail" }, onHome = { page = "home" }, onServices = { page = "services" }, active = "services")
        "detail" -> ServiceScreen(service = selected, onBack = { page = "home" })
        else -> HomeScreen(onAbout = { page = "about" }, onService = { selected = it; page = "detail" }, onHome = { page = "home" }, onServices = { page = "services" }, active = "home")
    }
}

@Composable
private fun EmblemPlaceholders() {
    // Equal-width panels and a shared bottom inset keep both emblem positions aligned.
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f).height(126.dp).background(Color.White.copy(alpha = 0.10f), RoundedCornerShape(14.dp)).padding(start = 8.dp, end = 8.dp, top = 10.dp, bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(Icons.Default.Shield, contentDescription = "Jata Negara emblem placeholder", tint = Gold, modifier = Modifier.size(58.dp))
            Text("JATA NEGARA", color = Ink, fontSize = 10.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
            Text("Official artwork pending", color = Color.Gray, fontSize = 8.sp, textAlign = TextAlign.Center)
        }
        Column(
            modifier = Modifier.weight(1f).height(126.dp).background(Color.White.copy(alpha = 0.10f), RoundedCornerShape(14.dp)).padding(start = 8.dp, end = 8.dp, top = 10.dp, bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(Icons.Default.AccountBalance, contentDescription = "Immigration Department emblem placeholder", tint = Gold, modifier = Modifier.size(58.dp))
            Text("IMIGRESEN MALAYSIA", color = Ink, fontSize = 10.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
            Text("Official artwork pending", color = Color.Gray, fontSize = 8.sp, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun WelcomeScreen(onStart: () -> Unit) {
    Box(Modifier.fillMaxSize().background(Pale)) {
        Column(Modifier.fillMaxSize().padding(horizontal = 26.dp, vertical = 28.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Text("🇲🇾", fontSize = 62.sp)
            Spacer(Modifier.height(12.dp))
            EmblemPlaceholders()
            Spacer(Modifier.height(24.dp))
            Text("Malaysia", fontSize = 38.sp, fontWeight = FontWeight.ExtraBold, color = Navy, textAlign = TextAlign.Center)
            Spacer(Modifier.height(9.dp))
            Text("Visa Check", fontSize = 36.sp, fontWeight = FontWeight.ExtraBold, color = Red, textAlign = TextAlign.Center)
            Spacer(Modifier.height(18.dp))
            Text("Check Your Visa Status\nQuick & Easy", fontSize = 19.sp, lineHeight = 25.sp, fontWeight = FontWeight.SemiBold, color = Ink, textAlign = TextAlign.Center)
            Spacer(Modifier.height(34.dp))
            Button(onClick = onStart, modifier = Modifier.fillMaxWidth().height(58.dp), shape = RoundedCornerShape(30.dp), colors = ButtonDefaults.buttonColors(containerColor = Blue)) {
                Text("Get Started  →", fontSize = 19.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
            Spacer(Modifier.height(24.dp))
            Text("Independent app • Not an official government service", fontSize = 11.sp, color = Color.Gray, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun HomeScreen(onAbout: () -> Unit, onService: (Service) -> Unit, onHome: () -> Unit, onServices: () -> Unit, active: String) {
    Scaffold(containerColor = Pale, bottomBar = {
        NavigationBar(containerColor = Color.White) {
            NavigationBarItem(selected = active == "home", onClick = onHome, icon = { Icon(Icons.Default.Home, null) }, label = { Text("Home") })
            NavigationBarItem(selected = active == "services", onClick = onServices, icon = { Icon(Icons.Default.GridView, null) }, label = { Text("Services") })
            NavigationBarItem(selected = false, onClick = onAbout, icon = { Icon(Icons.Default.Info, null) }, label = { Text("About") })
        }
    }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
            Row(Modifier.fillMaxWidth().padding(top = 16.dp, bottom = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("🇲🇾", fontSize = 34.sp)
                Spacer(Modifier.width(10.dp))
                Column {
                    Text("Malaysia", color = Navy, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                    Text("Visa Check", color = Red, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
            Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Navy), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    EmblemPlaceholders()
                    Spacer(Modifier.height(10.dp))
                    Text("Your Visa Information at Your Fingertips", color = Color.White, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center)
                }
            }
            Spacer(Modifier.height(16.dp))
            Text("Choose a service", color = Ink, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(Modifier.height(10.dp))
            LazyVerticalGrid(modifier = Modifier.weight(1f), columns = GridCells.Fixed(2), contentPadding = PaddingValues(bottom = 14.dp), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(services) { service ->
                    Card(modifier = Modifier.fillMaxWidth().height(150.dp).clickable { onService(service) }, shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(3.dp)) {
                        Column(Modifier.fillMaxSize().padding(13.dp), verticalArrangement = Arrangement.SpaceBetween) {
                            Icon(service.icon, null, tint = Blue, modifier = Modifier.size(34.dp))
                            Column {
                                Text(service.title, fontWeight = FontWeight.Bold, color = Navy, fontSize = 14.sp, lineHeight = 17.sp)
                                Spacer(Modifier.height(3.dp))
                                Text(service.subtitle, color = Color.Gray, fontSize = 10.sp, lineHeight = 12.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ServiceScreen(service: Service?, onBack: () -> Unit) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val urls = mapOf(
        "eVisa Check" to "https://malaysiavisa.imi.gov.my/evisa/check-evisa",
        "E-pass Check" to "https://imigresen-online.imi.gov.my/eservices/checkEpassValid?semakan",
        "Foreigner Worker Visa (PLKS)" to "https://imigresen-online.imi.gov.my/eservices/myPra",
        "Student Visa" to "https://visa.educationmalaysia.gov.my/emgs/application/searchForm/",
        "FOMEMA Medical Check" to "https://eservices.imi.gov.my/myimms/FomemaStatus?lang=en",
        "CIDB Check" to "https://cims.cidb.gov.my/pbsearch/Forms/Transactions/search.aspx"
    )
    val url = urls[service?.title]
    Column(Modifier.fillMaxSize().background(Pale).padding(20.dp)) {
        Text("‹  Back", Modifier.clickable { onBack() }, color = Blue, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(26.dp))
        Text(service?.title ?: "Service", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Navy)
        Spacer(Modifier.height(12.dp))
        Text("This service opens the relevant external website. The website handles the actual status check.", color = Color.DarkGray)
        Spacer(Modifier.height(18.dp))
        if (url != null) Button(onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }, modifier = Modifier.fillMaxWidth().height(54.dp)) { Text("Open Official Website") }
        Spacer(Modifier.height(12.dp))
        Text(url ?: "Official link not available", color = Color.Gray, fontSize = 11.sp)
    }
}

@Composable
fun AboutScreen(onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().background(Pale).padding(22.dp)) {
        Text("‹  Back", Modifier.clickable { onBack() }, color = Blue, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(24.dp))
        Text("About", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Navy)
        Spacer(Modifier.height(12.dp))
        Text("Malaysia Visa Check brings useful links for selected Malaysia visa, pass, medical-check and construction-registration services.")
        Spacer(Modifier.height(18.dp))
        Text("App owner", fontWeight = FontWeight.Bold, color = Navy)
        Text("মমিনুর রহমান")
        Spacer(Modifier.height(12.dp))
        Text("Contact email", fontWeight = FontWeight.Bold, color = Navy)
        Text("ceo.mominur@gmail.com")
        Spacer(Modifier.height(22.dp))
        Text("Disclaimer", fontWeight = FontWeight.Bold, color = Navy)
        Text("This is an independent application. It is not affiliated with or endorsed by the Malaysian Immigration Department or any Malaysian government agency. Service information and status checks are provided by the relevant official websites.")
    }
}
