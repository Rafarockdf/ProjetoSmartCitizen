package com.example.hackatontecnogame.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hackatontecnogame.ui.theme.*

@Composable
fun SmartCitizenApp() {
    var currentScreen by remember { mutableStateOf("login") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        when (currentScreen) {
            "login" -> LoginScreen(
                onNavigateToSignUp = { role ->
                    currentScreen = if (role == 0) "signup1" else "pref_signup1"
                },
                onLoginSuccess = { role ->
                    currentScreen = if (role == 0) "main" else "pref_dashboard"
                }
            )
            "signup1" -> SignUpStep1Screen(
                onBack = { currentScreen = "login" },
                onContinue = { currentScreen = "signup2" }
            )
            "signup2" -> SignUpStep2Screen(
                onBack = { currentScreen = "signup1" },
                onContinue = { currentScreen = "signup3" }
            )
            "signup3" -> SignUpStep3Screen(
                onBack = { currentScreen = "signup2" },
                onFinish = { currentScreen = "main" }
            )
            "pref_signup1" -> PrefeituraSignUpStep1Screen(
                onBack = { currentScreen = "login" },
                onContinue = { currentScreen = "pref_signup2" }
            )
            "pref_signup2" -> PrefeituraSignUpStep2Screen(
                onBack = { currentScreen = "pref_signup1" },
                onFinish = { currentScreen = "pref_dashboard" }
            )
            "main" -> MainScaffold()
            "pref_dashboard" -> PrefeituraDashboard()
        }
    }
}

@Composable
fun PrefeituraDashboard() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    SmartLightBlue,
                    RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                )
                .padding(24.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Painel de Gestão", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
                        Text("Prefeitura de São Paulo", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color.White.copy(alpha = 0.2f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.White)
                    }
                }
            }
        }

        Column(modifier = Modifier.padding(24.dp)) {
            Text("Resumo do Município", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                DashboardMetricCard("Total Ocorrências", "1,284", Icons.Default.Warning, SmartOrange, Modifier.weight(1f))
                DashboardMetricCard("Resolvidos", "942", Icons.Default.CheckCircle, SmartGreen, Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                DashboardMetricCard("Cidadãos Ativos", "12.5k", Icons.Default.People, SmartLightBlue, Modifier.weight(1f))
                DashboardMetricCard("Pontos Coleta", "48", Icons.Default.LocationOn, SmartPurple, Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(32.dp))
            Text("Ocorrências Recentes", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(16.dp))
            
            PrefeituraReportItem("Buraco na Av. Paulista", "Há 2 horas", "Em análise", SmartOrange)
            PrefeituraReportItem("Vazamento de água - Centro", "Há 4 horas", "Urgente", SmartRed)
            PrefeituraReportItem("Iluminação - Vila Mariana", "Há 6 horas", "Em progresso", SmartLightBlue)
        }
    }
}

@Composable
fun DashboardMetricCard(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, modifier: Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SmartBorder.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(icon, null, tint = color, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.height(12.dp))
            Text(value, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = SmartBlue)
            Text(label, fontSize = 11.sp, color = SmartGray)
        }
    }
}

@Composable
fun PrefeituraReportItem(title: String, time: String, status: String, color: Color) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SmartBorder.copy(alpha = 0.5f))
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(8.dp).background(color, CircleShape))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 14.sp)
                Text(time, fontSize = 12.sp, color = SmartGray)
            }
            Text(status, color = color, fontWeight = FontWeight.Bold, fontSize = 11.sp)
        }
    }
}

@Composable
fun LogoSection() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(SmartLightGray, RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Image,
                contentDescription = null,
                modifier = Modifier.size(60.dp),
                tint = SmartGray.copy(alpha = 0.5f)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Text(
                text = "SMART ",
                color = SmartGreen,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "CITIZEN",
                color = SmartBlue,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Text(
            text = "CONSTRUINDO SUA CIDADE",
            color = SmartGray,
            fontSize = 12.sp,
            letterSpacing = 1.sp
        )
    }
}

@Composable
fun MainScaffold() {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Início", "Zeladoria", "Coleta", "Ranking")
    val icons = listOf(Icons.Default.Home, Icons.Default.LocationOn, Icons.Default.Cached, Icons.Default.EmojiEvents)

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                tabs.forEachIndexed { index, title ->
                    val isSelected = selectedTab == index
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { selectedTab = index },
                        icon = { Icon(icons[index], contentDescription = title) },
                        label = { Text(title, fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = when(index) {
                                1 -> SmartLightBlue
                                2 -> SmartGreen
                                3 -> SmartPurple
                                else -> SmartGreen
                            },
                            selectedTextColor = when(index) {
                                1 -> SmartLightBlue
                                2 -> SmartGreen
                                3 -> SmartPurple
                                else -> SmartGreen
                            },
                            unselectedIconColor = SmartGray,
                            unselectedTextColor = SmartGray,
                            indicatorColor = when(index) {
                                1 -> SmartLightBlue.copy(alpha = 0.1f)
                                2 -> SmartGreen.copy(alpha = 0.1f)
                                3 -> SmartPurple.copy(alpha = 0.1f)
                                else -> SmartGreen.copy(alpha = 0.1f)
                            }
                        )
                    )
                }
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (selectedTab) {
                0 -> HomeScreen()
                1 -> ZeladoriaScreen()
                2 -> ColetaScreen()
                3 -> RankingScreen()
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    SmartGreen,
                    RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                )
                .padding(24.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Bem-vindo(a)", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
                        Text("Maria Silva", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    }
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(Color.White.copy(alpha = 0.2f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = Color.White)
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White.copy(alpha = 0.1f), RoundedCornerShape(24.dp))
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    HomeStatItem("2450", "Pontos")
                    HomeStatItem("#3", "Bairro")
                    HomeStatItem("#23", "Cidade")
                }
            }
        }

        Column(modifier = Modifier.padding(24.dp)) {
            Text("Ações Rápidas", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                QuickActionCard(
                    title = "Reportar Problema",
                    subtitle = "Zeladoria urbana",
                    icon = Icons.Default.LocationOn,
                    iconColor = SmartLightBlue,
                    backgroundColor = SmartLightBlue.copy(alpha = 0.05f),
                    modifier = Modifier.weight(1f)
                )
                QuickActionCard(
                    title = "Registrar Coleta",
                    subtitle = "Ganhe pontos",
                    icon = Icons.Default.Autorenew,
                    iconColor = SmartGreen,
                    backgroundColor = SmartGreen.copy(alpha = 0.05f),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
            Text("Seus Reportes", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(16.dp))
            ReportItem("Buraco na rua", "15/04/2026", "+50 pts", Icons.Default.CheckCircle, SmartGreen)
            ReportItem("Poste apagado", "17/04/2026", null, Icons.Default.Error, SmartOrange)
            ReportItem("Lixo acumulado", "16/04/2026", "+30 pts", Icons.Default.Info, SmartLightBlue)

            Spacer(modifier = Modifier.height(32.dp))
            Text("Conquistas Recentes", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SmartAchievementBackground),
                border = BorderStroke(1.dp, SmartAchievementBorder)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(48.dp).background(Color(0xFFFBBF24), CircleShape), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.TrendingUp, null, tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("Cidadão Ativo", fontWeight = FontWeight.Bold, color = SmartBlue)
                        Text("10 reportes em um mês", fontSize = 12.sp, color = SmartGray)
                    }
                }
            }
        }
    }
}

@Composable
fun HomeStatItem(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text(label, color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
    }
}

@Composable
fun QuickActionCard(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, iconColor: Color, backgroundColor: Color, modifier: Modifier) {
    Card(
        modifier = modifier.height(110.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        border = BorderStroke(1.dp, iconColor.copy(alpha = 0.1f))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Icon(icon, null, tint = iconColor)
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = SmartBlue)
                Text(subtitle, fontSize = 11.sp, color = SmartGray)
            }
        }
    }
}

@Composable
fun ReportItem(title: String, date: String, points: String?, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SmartBorder.copy(alpha = 0.5f))
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = color, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 14.sp)
                Text(date, fontSize = 12.sp, color = SmartGray)
            }
            if (points != null) {
                Text(points, color = SmartGreen, fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.background(SmartGreen.copy(alpha = 0.1f), RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 4.dp))
            }
        }
    }
}

@Composable
fun ZeladoriaScreen() {
    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(SmartLightBlue, RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                .padding(24.dp)
        ) {
            Column {
                Text("Zeladoria Urbana", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Seja os olhos da sua cidade", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
            }
        }

        Column(modifier = Modifier.padding(24.dp)) {
            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SmartLightBlue)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Reportar Novo Problema", fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
            Text("Problemas Próximos de Você", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(16.dp))
            
            NearbyProblemCard("Buraco na rua", "150m", "12", "Em análise", Color(0xFFFEF3C7), Color(0xFF92400E))
            NearbyProblemCard("Poste apagado", "320m", "8", "Resolvido", Color(0xFFDCFCE7), Color(0xFF166534))
            NearbyProblemCard("Lixo acumulado", "500m", "5", "Em progresso", Color(0xFFDBEAFE), Color(0xFF1E40AF))

            Spacer(modifier = Modifier.height(24.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = SmartPurple.copy(alpha = 0.05f)),
                border = BorderStroke(1.dp, SmartPurple.copy(alpha = 0.1f))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Impacto da Comunidade", fontWeight = FontWeight.Bold, color = SmartBlue)
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                        ImpactStat("847", "Reportados", SmartPurple)
                        ImpactStat("623", "Resolvidos", SmartGreen)
                        ImpactStat("73%", "Taxa resolução", SmartLightBlue)
                    }
                }
            }
        }
    }
}

@Composable
fun NearbyProblemCard(title: String, distance: String, upvotes: String, status: String, statusBg: Color, statusText: Color) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SmartBorder.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(title, fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 16.sp)
                Text(status, modifier = Modifier.background(statusBg, RoundedCornerShape(12.dp)).padding(horizontal = 12.dp, vertical = 4.dp), color = statusText, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, null, tint = SmartGray, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(distance, color = SmartGray, fontSize = 12.sp)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("🔥 $upvotes", color = SmartLightBlue, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                Spacer(modifier = Modifier.width(16.dp))
                Text("Ver detalhes", color = SmartGray, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun ImpactStat(value: String, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, color = color, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text(label, color = SmartGray, fontSize = 10.sp)
    }
}

@Composable
fun ColetaScreen() {
    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(SmartGreen, RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                .padding(24.dp)
        ) {
            Column {
                Text("Logística Reversa", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Transforme resíduos em pontos", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
            }
        }

        Column(modifier = Modifier.padding(24.dp)) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = SmartGreen),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Box(modifier = Modifier.padding(20.dp)) {
                    Column {
                        Text("Total este mês", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                        Text("555 pontos", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(20.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                            Column {
                                Text("8.7 kg", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                Text("Reciclados", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                            }
                            Column {
                                Text("12", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                Text("Coletas", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                            }
                        }
                    }
                    Box(modifier = Modifier.align(Alignment.TopEnd).size(48.dp).background(Color.White.copy(alpha = 0.2f), CircleShape), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.TrendingUp, null, tint = Color.White)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SmartLightBlue)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.QrCodeScanner, null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Escanear QR Code do Ponto", fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
            Text("Pontos por Material (por kg)", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(16.dp))
            
            val materials = listOf(
                MaterialInfo("Plástico", "50 pts/kg", Icons.Default.Autorenew, SmartGreen),
                MaterialInfo("Papel", "50 pts/kg", Icons.Default.Description, SmartPurple),
                MaterialInfo("Vidro", "75 pts/kg", Icons.Default.WineBar, SmartOrange),
                MaterialInfo("Metal", "150 pts/kg", Icons.Default.Category, SmartRed),
                MaterialInfo("Eletrônicos", "200 pts/kg", Icons.Default.Smartphone, SmartBlue),
                MaterialInfo("Orgânico", "30 pts/kg", Icons.Default.Eco, SmartGreen)
            )

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                for (i in 0 until materials.size step 2) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        MaterialCard(materials[i], modifier = Modifier.weight(1f))
                        if (i + 1 < materials.size) {
                            MaterialCard(materials[i+1], modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
            Text("Pontos de Coleta Próximos", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(16.dp))
            NearbyColetaCard("Ecoponto Centro", "Aberto")
        }
    }
}

data class MaterialInfo(val name: String, val points: String, val icon: androidx.compose.ui.graphics.vector.ImageVector, val color: Color)

@Composable
fun MaterialCard(info: MaterialInfo, modifier: Modifier) {
    Card(
        modifier = modifier.height(90.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SmartBorder.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Icon(info.icon, null, tint = info.color, modifier = Modifier.size(24.dp))
            Column {
                Text(info.name, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = SmartBlue)
                Text(info.points, fontSize = 11.sp, color = SmartGreen, fontWeight = FontWeight.Medium)
            }
        }
    }
}

@Composable
fun NearbyColetaCard(name: String, status: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SmartBorder.copy(alpha = 0.5f))
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(40.dp).background(SmartGreen.copy(alpha = 0.1f), CircleShape), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.LocationOn, null, tint = SmartGreen)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(name, fontWeight = FontWeight.Bold, color = SmartBlue)
                Text("a 850m", fontSize = 12.sp, color = SmartGray)
            }
            Text(status, color = SmartGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.background(SmartGreen.copy(alpha = 0.1f), RoundedCornerShape(8.dp)).padding(horizontal = 12.dp, vertical = 4.dp))
        }
    }
}

@Composable
fun RankingScreen() {
    var selectedRankTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Cidadãos", "Bairros", "Cidades")

    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(SmartPurple, RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                .padding(24.dp)
        ) {
            Column {
                Text("Rankings", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Transparência e competição saudável", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
            }
        }

        Column(modifier = Modifier.padding(24.dp)) {
            TabRow(
                selectedTabIndex = selectedRankTab,
                containerColor = SmartLightGray,
                contentColor = SmartBlue,
                indicator = { },
                divider = { },
                modifier = Modifier.clip(RoundedCornerShape(12.dp)).height(48.dp)
            ) {
                tabs.forEachIndexed { index, title ->
                    val isSelected = selectedRankTab == index
                    Tab(
                        selected = isSelected,
                        onClick = { selectedRankTab = index },
                        modifier = Modifier
                            .padding(4.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isSelected) Color.White else Color.Transparent)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                when(index) {
                                    0 -> Icons.Default.Person
                                    1 -> Icons.Default.LocationCity
                                    else -> Icons.Default.EmojiEvents
                                },
                                null,
                                modifier = Modifier.size(16.dp),
                                tint = if (isSelected) SmartBlue else SmartGray
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(title, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal, color = if (isSelected) SmartBlue else SmartGray, fontSize = 12.sp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            when(selectedRankTab) {
                0 -> RankingCidadaos()
                1 -> RankingBairros()
                2 -> RankingCidades()
            }
        }
    }
}

@Composable
fun RankingCidadaos() {
    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
        Text("Top Cidadãos - Abril 2026", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 16.sp)
        Spacer(modifier = Modifier.height(16.dp))
        
        RankUserItem("1", "João Pedro", "Centro", "5420", Color(0xFFFBBF24))
        RankUserItem("2", "Ana Costa", "Jardins", "4890", SmartGray)
        RankUserItem("3", "Carlos Lima", "Centro", "4350", Color(0xFFD97706))
        
        Spacer(modifier = Modifier.height(12.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = SmartLightBlue.copy(alpha = 0.05f)),
            border = BorderStroke(1.dp, SmartLightBlue.copy(alpha = 0.2f))
        ) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("#23", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 20.sp)
                Spacer(modifier = Modifier.width(16.dp))
                Icon(Icons.Default.Person, null, tint = SmartPurple, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("Você (Maria)", fontWeight = FontWeight.Bold, color = SmartBlue)
                    Text("Centro", fontSize = 12.sp, color = SmartGray)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("2450", fontWeight = FontWeight.Bold, color = SmartPurple, fontSize = 16.sp)
                    Text("pontos", fontSize = 10.sp, color = SmartGray)
                }
            }
        }
    }
}

@Composable
fun RankUserItem(rank: String, name: String, bairo: String, points: String, trophyColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SmartBorder.copy(alpha = 0.5f))
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(40.dp).background(trophyColor, CircleShape), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.EmojiEvents, null, tint = Color.White, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("🤠", fontSize = 14.sp) // Emoji placeholder
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(name, fontWeight = FontWeight.Bold, color = SmartBlue)
                }
                Text(bairo, fontSize = 12.sp, color = SmartGray)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(points, fontWeight = FontWeight.Bold, color = SmartPurple, fontSize = 16.sp)
                Text("pontos", fontSize = 10.sp, color = SmartGray)
            }
        }
    }
}

@Composable
fun RankingBairros() {
    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
        Text("Rankings de Bairros", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 16.sp)
        Spacer(modifier = Modifier.height(16.dp))
        
        RankBairroItem("1", "Centro", "45200", 342, 289, Color(0xFFFBBF24))
        RankBairroItem("2", "Jardins", "38900", 298, 245, SmartGray)
        RankBairroItem("3", "Vila Nova", "32100", 256, 201, Color(0xFFD97706))
        RankBairroItem("4", "Boa Vista", "28700", 234, 178, SmartBorder)
    }
}

@Composable
fun RankBairroItem(rank: String, name: String, points: String, reports: Int, resolved: Int, badgeColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SmartBorder.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(32.dp).background(badgeColor, CircleShape), contentAlignment = Alignment.Center) {
                    Text("#$rank", color = if (badgeColor == SmartBorder) SmartBlue else Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(name, fontWeight = FontWeight.Bold, color = SmartBlue)
                    Text("$points pontos totais", fontSize = 12.sp, color = SmartGray)
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = SmartBorder.copy(alpha = 0.5f))
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("$reports", fontWeight = FontWeight.Bold, color = SmartLightBlue, fontSize = 16.sp)
                    Text("Reportes", fontSize = 10.sp, color = SmartGray)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("$resolved", fontWeight = FontWeight.Bold, color = SmartGreen, fontSize = 16.sp)
                    Text("Resolvidos", fontSize = 10.sp, color = SmartGray)
                }
            }
        }
    }
}

@Composable
fun RankingCidades() {
    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
        Text("Transparência Municipal", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 16.sp)
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SmartBorder.copy(alpha = 0.5f))
        ) {
            Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.TrendingUp, null, tint = SmartLightBlue, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("São Paulo - Taxa de Resolução", fontWeight = FontWeight.Bold, color = SmartBlue)
                }
                Spacer(modifier = Modifier.height(24.dp))
                
                // Placeholder for Chart
                Row(modifier = Modifier.height(100.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.Bottom) {
                    ChartBar(0.6f, "Nov")
                    ChartBar(0.7f, "Dez")
                    ChartBar(0.65f, "Jan")
                    ChartBar(0.68f, "Fev")
                    ChartBar(0.72f, "Mar")
                    ChartBar(0.73f, "Abr")
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                Text(buildAnnotatedString { 
                    withStyle(SpanStyle(color = SmartPurple, fontWeight = FontWeight.Bold, fontSize = 24.sp)) { append("73% ") }
                    withStyle(SpanStyle(color = SmartGray, fontSize = 14.sp)) { append("Taxa atual") }
                })
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        Text("Ranking Nacional", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 16.sp)
        Spacer(modifier = Modifier.height(16.dp))
        
        CityRankItem("Curitiba", "1.9M habitantes", "89%", Color(0xFFFBBF24), "9.2")
        CityRankItem("Florianópolis", "508K habitantes", "86%", SmartGray, "8.9")
        CityRankItem("Porto Alegre", "1.3M habitantes", "82%", Color(0xFFD97706), "8.5")
    }
}

@Composable
fun ChartBar(fraction: Float, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(modifier = Modifier.width(30.dp).fillMaxHeight(fraction).background(SmartPurple, RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp)))
        Spacer(modifier = Modifier.height(8.dp))
        Text(label, fontSize = 10.sp, color = SmartGray)
    }
}

@Composable
fun CityRankItem(name: String, population: String, rate: String, trophyColor: Color, score: String) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SmartBorder.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(40.dp).background(trophyColor, CircleShape), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.EmojiEvents, null, tint = Color.White, modifier = Modifier.size(20.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(name, fontWeight = FontWeight.Bold, color = SmartBlue)
                    Text(population, fontSize = 12.sp, color = SmartGray)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.MilitaryTech, null, tint = SmartPurple, modifier = Modifier.size(16.dp))
                    Text(score, fontWeight = FontWeight.Bold, color = SmartPurple, fontSize = 14.sp)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = SmartBorder.copy(alpha = 0.5f))
            Spacer(modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Taxa de resolução", fontSize = 12.sp, color = SmartGray)
                Text(rate, fontSize = 12.sp, color = SmartGreen, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun LoginScreen(
    onNavigateToSignUp: (Int) -> Unit,
    onLoginSuccess: (Int) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0 for Citizen, 1 for Prefeitura
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        LogoSection()
        Spacer(modifier = Modifier.height(16.dp))
        Text("Bem-vindo de volta", color = SmartGray, fontSize = 16.sp)
        Spacer(modifier = Modifier.height(32.dp))

        // Tab Selector (Segmented Control)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(SmartLightGray)
                .padding(4.dp)
        ) {
            listOf("Sou Cidadão" to Icons.Default.Person, "Sou Prefeitura" to Icons.Default.LocationCity).forEachIndexed { index, pair ->
                val isSelected = selectedTab == index
                val (title, icon) = pair
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (isSelected) (if (index == 0) SmartGreen else SmartBlue) else Color.Transparent)
                        .clickable { selectedTab = index },
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            icon,
                            contentDescription = null,
                            tint = if (isSelected) Color.White else SmartGray,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = title,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else SmartGray,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (selectedTab == 0) {
            SocialButtons()
            Spacer(modifier = Modifier.height(24.dp))
            DividerWithText("ou")
            Spacer(modifier = Modifier.height(24.dp))
            CitizenFields(email, { email = it }, password, { password = it })
        } else {
            InstitutionalHeader()
            Spacer(modifier = Modifier.height(24.dp))
            PrefeituraFields(email, { email = it }, password, { password = it })
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Esqueci minha senha",
            modifier = Modifier.align(Alignment.Start).clickable { },
            color = SmartGreen,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { onLoginSuccess(selectedTab) },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (selectedTab == 0) SmartGreen else SmartBlue
            )
        ) {
            Text("Entrar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            buildAnnotatedString {
                append("Não tem conta? ")
                withStyle(style = SpanStyle(
                    color = if (selectedTab == 0) SmartGreen else SmartLightBlue,
                    fontWeight = FontWeight.Bold
                )) {
                    append("Cadastre-se")
                }
            },
            color = SmartGray,
            modifier = Modifier.clickable { onNavigateToSignUp(selectedTab) }
        )
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun SocialButtons() {
    Column {
        OutlinedButton(
            onClick = { },
            modifier = Modifier.fillMaxWidth().height(48.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, SmartBorder)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AccountCircle, contentDescription = null, tint = SmartLightBlue)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Continuar com Google", color = SmartBlue)
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth().height(48.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Person, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Continuar com Apple", color = Color.White)
            }
        }
    }
}

@Composable
fun DividerWithText(text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        HorizontalDivider(modifier = Modifier.weight(1f), color = SmartBorder)
        Text(
            text,
            modifier = Modifier.padding(horizontal = 16.dp),
            color = SmartGray,
            fontSize = 12.sp
        )
        HorizontalDivider(modifier = Modifier.weight(1f), color = SmartBorder)
    }
}

@Composable
fun CitizenFields(email: String, onEmailChange: (String) -> Unit, pass: String, onPassChange: (String) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text("E-mail ou CPF", color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = email,
            onValueChange = onEmailChange,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            leadingIcon = { Icon(Icons.Outlined.Email, null, tint = SmartGray) },
            colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text("Senha", color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = pass,
            onValueChange = onPassChange,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            leadingIcon = { Icon(Icons.Outlined.Lock, null, tint = SmartGray) },
            visualTransformation = PasswordVisualTransformation(),
            colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
        )
    }
}

@Composable
fun InstitutionalHeader() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier.size(64.dp).background(SmartLightBlue.copy(alpha = 0.1f), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.LocationCity, null, tint = SmartLightBlue, modifier = Modifier.size(32.dp))
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Acesso Institucional", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = SmartBlue)
        Text("Painel de gestão municipal", fontSize = 12.sp, color = SmartGray)
    }
}

@Composable
fun PrefeituraFields(cnpj: String, onCnpjChange: (String) -> Unit, pass: String, onPassChange: (String) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text("CNPJ da Instituição", color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = cnpj,
            onValueChange = onCnpjChange,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            leadingIcon = { Icon(Icons.Default.LocationCity, null, tint = SmartGray) },
            placeholder = { Text("46.379.400/0001-50") },
            colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text("Senha do Gestor", color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = pass,
            onValueChange = onPassChange,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            leadingIcon = { Icon(Icons.Outlined.Lock, null, tint = SmartGray) },
            visualTransformation = PasswordVisualTransformation(),
            placeholder = { Text("........") },
            colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
        )
    }
}

@Composable
fun ProgressBar(step: Int, totalSteps: Int = 3, color: Color = SmartGreen) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(top = 16.dp).padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        repeat(totalSteps) { i ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(4.dp)
                    .clip(CircleShape)
                    .background(if (i < step) color else SmartBorder)
            )
        }
    }
}

@Composable
fun SignUpStep1Screen(onBack: () -> Unit, onContinue: () -> Unit) {
    var name by remember { mutableStateOf("Maria Silva") }
    var email by remember { mutableStateOf("mariasilva@gmail.com") }
    var password by remember { mutableStateOf("........") }

    Column(modifier = Modifier.fillMaxSize()) {
        ProgressBar(step = 1)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            // Building Illustration Placeholder
            Box(
                modifier = Modifier
                    .size(180.dp)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.LocationCity,
                    contentDescription = null,
                    modifier = Modifier.size(100.dp),
                    tint = SmartGreen
                )
                // We could add more icons here to mimic the illustration
            }
            
            LogoSection()
            Spacer(modifier = Modifier.height(8.dp))
            Text("Juntos transformamos nossa cidade", color = SmartGray, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(32.dp))
            
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                placeholder = { Text("Nome Completo") },
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                placeholder = { Text("E-mail") },
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                placeholder = { Text("Senha") },
                visualTransformation = PasswordVisualTransformation(),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = SmartGreen,
                    focusedBorderColor = SmartGreen
                )
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SmartGreen)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Continuar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, null)
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier.clickable { onBack() },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.AutoMirrored.Filled.Login, contentDescription = null, tint = SmartGray, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    buildAnnotatedString {
                        append("Já tenho uma conta. ")
                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                            append("Entrar")
                        }
                    },
                    color = SmartGray,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun SignUpStep2Screen(onBack: () -> Unit, onContinue: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        ProgressBar(step = 2)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(color = SmartBlue)) {
                        append("Onde você transforma\n")
                    }
                    withStyle(style = SpanStyle(color = SmartGreen)) {
                        append("a cidade?")
                    }
                },
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 34.sp
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                "Sua localização nos ajuda a criar rankings de bairro e cidade",
                color = SmartGray,
                textAlign = TextAlign.Center,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(32.dp))
            
            // Map/Location Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = SmartLightGray.copy(alpha = 0.5f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                                colors = listOf(SmartLightBlue.copy(alpha = 0.1f), Color.White)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp)
                        ) {
                            Icon(Icons.Default.LocationOn, null, tint = SmartBlue, modifier = Modifier.size(32.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Aguardando localização", fontSize = 12.sp, color = SmartBlue, fontWeight = FontWeight.Medium)
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SmartBlue)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.MyLocation, null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Usar minha Localização Atual", fontWeight = FontWeight.Bold)
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            DividerWithText("ou digite manualmente")
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = "00000-000",
                    onValueChange = { },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
                )
                Spacer(modifier = Modifier.width(16.dp))
                OutlinedTextField(
                    value = "0",
                    onValueChange = { },
                    modifier = Modifier.weight(0.5f),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = "0",
                onValueChange = { },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = "Centro",
                    onValueChange = { },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    trailingIcon = { Icon(Icons.Default.KeyboardArrowDown, null) },
                    colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
                )
                Spacer(modifier = Modifier.width(16.dp))
                OutlinedTextField(
                    value = "São Paulo",
                    onValueChange = { },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    trailingIcon = { Icon(Icons.Default.KeyboardArrowDown, null) },
                    colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SmartGreen)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Continuar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, null)
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun SignUpStep3Screen(onBack: () -> Unit, onFinish: () -> Unit) {
    var nickname by remember { mutableStateOf("Maria") }

    Column(modifier = Modifier.fillMaxSize()) {
        ProgressBar(step = 3)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            Text("Quase lá!", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = SmartBlue)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Personalize seu perfil de cidadão ativo", color = SmartGray, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(32.dp))
            
            // Profile Photo
            Box(contentAlignment = Alignment.BottomEnd) {
                Box(
                    modifier = Modifier
                        .size(140.dp)
                        .background(SmartLightBlue.copy(alpha = 0.1f), CircleShape)
                        .border(1.dp, SmartBorder, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.PhotoCamera, null, tint = SmartGray, modifier = Modifier.size(56.dp))
                }
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(SmartBlue, CircleShape)
                        .border(2.dp, Color.White, CircleShape)
                        .clickable { },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.PhotoCamera, null, tint = Color.White, modifier = Modifier.size(20.dp))
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Achievement Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SmartAchievementBackground),
                border = BorderStroke(1.dp, SmartAchievementBorder)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(56.dp).background(Color(0xFFFBBF24), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Star, null, tint = Color.White, modifier = Modifier.size(32.dp))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Primeiro Passo!", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 16.sp)
                        Text("Você ganhou sua primeira conquista", fontSize = 12.sp, color = SmartGray)
                    }
                    Text("+50", fontWeight = FontWeight.Bold, color = Color(0xFFD97706), fontSize = 24.sp)
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Column(modifier = Modifier.fillMaxWidth()) {
                Text("Como você quer aparecer no ranking?", fontSize = 14.sp, color = SmartBlue, fontWeight = FontWeight.Medium)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = nickname,
                    onValueChange = { nickname = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = SmartGreen,
                        focusedBorderColor = SmartGreen
                    )
                )
                Text("Seu nome real aparecerá apenas para você", fontSize = 11.sp, color = SmartGray, modifier = Modifier.padding(top = 8.dp))
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Preview Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SmartGreen.copy(alpha = 0.2f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(56.dp).background(SmartGreen, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(if (nickname.isNotEmpty()) nickname.first().uppercase() else "M", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 24.sp)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(nickname, fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 16.sp)
                        Text("Centro, São Paulo", fontSize = 12.sp, color = SmartGray)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("50", fontWeight = FontWeight.Bold, color = SmartGreen, fontSize = 20.sp)
                        Text("pts", fontSize = 10.sp, color = SmartGray)
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = onFinish,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SmartGreen)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Começar a Mudar minha Cidade!", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, null)
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier.clickable { onBack() },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.AutoMirrored.Filled.Login, contentDescription = null, tint = SmartGray, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    buildAnnotatedString {
                        append("Já tenho uma conta. ")
                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                            append("Entrar")
                        }
                    },
                    color = SmartGray,
                    fontSize = 14.sp
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// --- Prefeitura Screens ---

@Composable
fun PrefeituraSignUpStep1Screen(onBack: () -> Unit, onContinue: () -> Unit) {
    var city by remember { mutableStateOf("São Paulo") }
    var cnpj by remember { mutableStateOf("46.379.400/0001-50") }
    var population by remember { mutableStateOf("46.000.000") }
    var area by remember { mutableStateOf("1,521 km²") }

    Column(modifier = Modifier.fillMaxSize()) {
        ProgressBar(step = 1, totalSteps = 2, color = SmartLightBlue)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            LogoSection()
            
            Spacer(modifier = Modifier.height(32.dp))
            Box(modifier = Modifier.size(64.dp).background(SmartLightBlue.copy(alpha = 0.1f), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.LocationCity, null, tint = SmartLightBlue, modifier = Modifier.size(32.dp))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Cadastro Municipal", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = SmartBlue)
            Text("Conecte sua cidade à plataforma", color = SmartGray)
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Text("Nome da Cidade", modifier = Modifier.align(Alignment.Start), color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = city, onValueChange = { city = it }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder))
            
            Spacer(modifier = Modifier.height(16.dp))
            Text("CNPJ Oficial", modifier = Modifier.align(Alignment.Start), color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = cnpj, onValueChange = { cnpj = it }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder))
            
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("População", color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(value = population, onValueChange = { population = it }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("Área Total", color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(value = area, onValueChange = { area = it }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartLightBlue))
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SmartLightBlue)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Continuar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, null)
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                buildAnnotatedString {
                    append("Já tem acesso? ")
                    withStyle(style = SpanStyle(color = SmartLightBlue, fontWeight = FontWeight.Bold)) {
                        append("Entrar")
                    }
                },
                color = SmartGray,
                modifier = Modifier.clickable { onBack() }
            )
        }
    }
}

@Composable
fun PrefeituraSignUpStep2Screen(onBack: () -> Unit, onFinish: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        ProgressBar(step = 2, totalSteps = 2, color = SmartLightBlue)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            Text("Tudo Pronto!", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = SmartBlue)
            Text("Revise as informações da sua cidade", color = SmartGray)
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // City Info Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = SmartLightBlue.copy(alpha = 0.05f)),
                border = BorderStroke(1.dp, SmartLightBlue.copy(alpha = 0.1f))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(56.dp).background(SmartLightBlue, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.LocationCity, null, tint = Color.White)
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text("São Paulo", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = SmartBlue)
                            Text("CNPJ: 46.379.400/0001-50", fontSize = 12.sp, color = SmartGray)
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    HorizontalDivider(color = SmartLightBlue.copy(alpha = 0.1f))
                    Spacer(modifier = Modifier.height(20.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("46.000.000", fontWeight = FontWeight.Bold, color = SmartLightBlue, fontSize = 20.sp)
                            Text("Habitantes", fontSize = 12.sp, color = SmartGray)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Row {
                                Text("1,521 km", fontWeight = FontWeight.Bold, color = SmartLightBlue, fontSize = 20.sp)
                                Text("2", fontWeight = FontWeight.Bold, color = SmartLightBlue, fontSize = 12.sp, modifier = Modifier.padding(top = 2.dp))
                            }
                            Text("Área", fontSize = 12.sp, color = SmartGray)
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Manager Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SmartBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.People, null, tint = SmartLightBlue, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Gestor Principal", fontWeight = FontWeight.Bold, color = SmartBlue)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    ManagerRow("Nome:", "-")
                    ManagerRow("E-mail:", "-")
                    ManagerRow("Telefone:", "-")
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Access Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SmartGreen.copy(alpha = 0.05f)),
                border = BorderStroke(1.dp, SmartGreen.copy(alpha = 0.1f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("✨", fontSize = 16.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Você terá acesso a:", fontWeight = FontWeight.Bold, color = SmartBlue)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    AccessRow(SmartGreen, "Dashboard com métricas em tempo real")
                    AccessRow(SmartLightBlue, "Gestão de ocorrências reportadas")
                    AccessRow(Color(0xFF8B5CF6), "Ranking de transparência nacional")
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = onFinish,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SmartLightBlue)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Ativar Painel de Gestão", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, null)
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun ManagerRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = SmartGray, fontSize = 14.sp)
        Text(value, color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
    }
}

@Composable
fun AccessRow(color: Color, text: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(6.dp).background(color, CircleShape))
        Spacer(modifier = Modifier.width(12.dp))
        Text(text, color = SmartBlue, fontSize = 13.sp)
    }
}
