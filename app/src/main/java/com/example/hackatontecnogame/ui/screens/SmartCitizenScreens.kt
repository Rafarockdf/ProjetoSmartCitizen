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
import androidx.compose.material.icons.automirrored.filled.*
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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hackatontecnogame.MainViewModel
import com.example.hackatontecnogame.ReportedIssue
import com.example.hackatontecnogame.ui.theme.*

@Composable
fun SmartCitizenApp() {
    val viewModel: MainViewModel = viewModel()
    var currentScreen by remember { mutableStateOf("welcome") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        when (currentScreen) {
            "welcome" -> WelcomeScreen(
                onRoleSelected = { role ->
                    currentScreen = if (role == 0) "signup1" else "pref_signup1"
                },
                onNavigateToLogin = { currentScreen = "login" }
            )
            "login" -> InstitutionalLoginScreen(
                onLoginSuccess = { role ->
                    currentScreen = if (role == "citizen") "main" else "pref_dashboard"
                },
                onNavigateToSignUp = { currentScreen = "pref_signup1" }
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
            "pref_signup1" -> MunicipalSignUpStep1(
                onBack = { currentScreen = "login" },
                onNext = { currentScreen = "pref_signup2" }
            )
            "pref_signup2" -> MunicipalSignUpStep2(
                onBack = { currentScreen = "pref_signup1" },
                onNext = { currentScreen = "pref_signup3" }
            )
            "pref_signup3" -> MunicipalSignUpStep3(
                onBack = { currentScreen = "pref_signup2" },
                onFinish = { currentScreen = "pref_dashboard" }
            )
            "main" -> MainScaffold(
                viewModel = viewModel,
                onReportIssue = { currentScreen = "report_issue" },
                onViewIssue = { currentScreen = "issue_detail" },
                onScanQR = { currentScreen = "scan_qr" },
                onRegistrarColeta = { currentScreen = "scan_qr" },
                onLogout = { currentScreen = "welcome" }
            )
            "report_issue" -> ReportIssueScreen(
                viewModel = viewModel,
                onBack = { currentScreen = "main" },
                onSuccess = { currentScreen = "main" }
            )
            "issue_detail" -> IssueDetailScreen(
                onBack = { currentScreen = "main" }
            )
            "scan_qr" -> ScanQRScreen(
                onBack = { currentScreen = "main" },
                onSuccess = { 
                    viewModel.addPoints(100)
                    currentScreen = "main" 
                }
            )
            "pref_dashboard" -> PrefeituraDashboard(viewModel = viewModel)
        }
    }
}

@Composable
fun WelcomeScreen(onRoleSelected: (Int) -> Unit, onNavigateToLogin: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        LogoSection()
        Spacer(modifier = Modifier.height(48.dp))
        
        Text(
            text = "Bem-vindo ao Smart Citizen",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = SmartBlue
        )
        Text(
            text = "Escolha como você quer transformar sua cidade",
            color = SmartGray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp)
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Button(
            onClick = { onRoleSelected(0) },
            modifier = Modifier.fillMaxWidth().height(60.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SmartGreen)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Person, null, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text("Cadastrar como Cidadão", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        OutlinedButton(
            onClick = { onRoleSelected(1) },
            modifier = Modifier.fillMaxWidth().height(60.dp),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, SmartLightBlue),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = SmartLightBlue)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationCity, null, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text("Cadastrar Instituição", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Button(
            onClick = { onNavigateToLogin() },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SmartBlue)
        ) {
            Text("Já tenho uma conta. Entrar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PrefeituraDashboard(viewModel: MainViewModel) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Dashboard", "Notificações", "Métricas")
    val icons = listOf(Icons.Default.Home, Icons.Default.Notifications, Icons.Default.BarChart)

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
                        icon = { 
                            BadgedBox(
                                badge = {
                                    if (index == 1) {
                                        Badge(containerColor = SmartRed) { Text("4") }
                                    }
                                }
                            ) {
                                Icon(icons[index], contentDescription = title)
                            }
                        },
                        label = { Text(title, fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = SmartLightBlue,
                            selectedTextColor = SmartLightBlue,
                            unselectedIconColor = SmartGray,
                            unselectedTextColor = SmartGray,
                            indicatorColor = SmartLightBlue.copy(alpha = 0.1f)
                        )
                    )
                }
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (selectedTab) {
                0 -> PrefeituraHomeScreen(viewModel)
                1 -> PrefeituraNotificationsScreen(viewModel)
                2 -> PrefeituraMetricsScreen()
            }
        }
    }
}

@Composable
fun PrefeituraHomeScreen(viewModel: MainViewModel) {
    val city = "São Paulo"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(SmartLightBlue)
                .padding(24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Painel Municipal", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text(city, color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
                }
                Box {
                    Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.White)
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(SmartRed, CircleShape)
                            .align(Alignment.TopEnd)
                    )
                }
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {
            // Metrics Grid
            val pendentes = viewModel.reportedIssues.count { it.status == "Em análise" || it.status == "Urgente" }
            val emProgresso = viewModel.reportedIssues.count { it.status == "Em progresso" }
            val resolvidos = viewModel.reportedIssues.count { it.status == "Concluído" }
            val total = viewModel.reportedIssues.size
            val taxa = if (total > 0) (resolvidos * 100 / total) else 0

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                DashboardMetricCard("Pendentes", pendentes.toString(), Icons.Default.Warning, SmartOrange, Modifier.weight(1f))
                DashboardMetricCard("Em Progresso", emProgresso.toString(), Icons.Default.Schedule, SmartLightBlue, Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                DashboardMetricCard("Resolvidos", resolvidos.toString(), Icons.Default.CheckCircle, SmartGreen, Modifier.weight(1f))
                DashboardMetricCard("Taxa Resolução", "$taxa%", Icons.Default.TrendingUp, SmartPurple, Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Sustainability Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SmartGreen)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column {
                            Text("Reciclagem Total", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                            Text("124.5t", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                        }
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(Color.White.copy(alpha = 0.2f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Autorenew, null, tint = Color.White)
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("3.2t", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text("Esta semana", color = Color.White.copy(alpha = 0.8f), fontSize = 11.sp)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("+12%", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text("vs mês anterior", color = Color.White.copy(alpha = 0.8f), fontSize = 11.sp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("Engajamento Cidadão", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(12.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SmartBorder.copy(alpha = 0.5f))
            ) {
                Row(
                    modifier = Modifier.padding(20.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    ImpactStat("8547", "Usuários ativos", SmartLightBlue)
                    ImpactStat("847", "Reportes", SmartGreen)
                    ImpactStat("2.3h", "Tempo médio", SmartPurple)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = SmartLightBlue),
                onClick = { /* Navigate to Notifications */ }
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Notifications, null, tint = Color.White)
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Notificações Pendentes", color = Color.White, fontWeight = FontWeight.Bold)
                        Text("4 aguardando resposta", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                    }
                    Box(
                        modifier = Modifier.size(24.dp).background(Color.White.copy(alpha = 0.2f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("4", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun PrefeituraNotificationsScreen(viewModel: MainViewModel) {
    var selectedIssueForAction by remember { mutableStateOf<ReportedIssue?>(null) }

    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(SmartLightBlue)
                .padding(24.dp)
        ) {
            Column {
                Text("Painel Municipal", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("São Paulo", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
            }
        }

        Column(modifier = Modifier.padding(16.dp).verticalScroll(rememberScrollState())) {
            Text("Ocorrências Reportadas", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(16.dp))

            val activeIssues = viewModel.reportedIssues.filter { it.status != "Concluído" }
            
            if (activeIssues.isEmpty()) {
                Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Inbox, null, modifier = Modifier.size(48.dp), tint = SmartGray.copy(alpha = 0.3f))
                        Text("Nenhuma ocorrência pendente", color = SmartGray, modifier = Modifier.padding(top = 8.dp))
                    }
                }
            } else {
                activeIssues.forEach { issue ->
                    PrefeituraDetailedReportItem(issue, onClick = { selectedIssueForAction = issue })
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("Histórico Recente", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(12.dp))

            viewModel.reportedIssues.filter { it.status == "Concluído" }.forEach { issue ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, SmartBorder.copy(alpha = 0.5f))
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(issue.title, fontWeight = FontWeight.Medium, color = SmartGray)
                            Text(issue.description, fontSize = 12.sp, color = SmartGray.copy(alpha = 0.7f))
                        }
                        Text(
                            "✓ Resolvido", 
                            color = SmartGreen, 
                            fontWeight = FontWeight.Bold, 
                            fontSize = 12.sp,
                            modifier = Modifier.background(SmartGreen.copy(alpha = 0.1f), RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }

    if (selectedIssueForAction != null) {
        PrefeituraIssueActionDialog(
            issue = selectedIssueForAction!!,
            onDismiss = { selectedIssueForAction = null },
            onUpdateStatus = { status ->
                viewModel.updateIssueStatus(selectedIssueForAction!!.id, status)
                selectedIssueForAction = null
            }
        )
    }
}

@Composable
fun PrefeituraDetailedReportItem(issue: ReportedIssue, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp).clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SmartBorder.copy(alpha = 0.5f))
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(8.dp).background(SmartOrange, CircleShape))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(issue.title, fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 16.sp)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row {
                    Icon(Icons.Default.LocationOn, null, tint = SmartGray, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Rua das Flores, 89", fontSize = 12.sp, color = SmartGray)
                }
                Text("Vila Nova", fontSize = 12.sp, color = SmartGray, modifier = Modifier.padding(start = 18.dp))
                
                Spacer(modifier = Modifier.height(16.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Por: Ana Costa", fontSize = 11.sp, color = SmartGray)
                    Text(issue.date + " 09:45", fontSize = 11.sp, color = SmartGray)
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Box(
                modifier = Modifier.size(60.dp).background(SmartLightGray, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.PhotoCamera, null, tint = SmartGray.copy(alpha = 0.5f))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrefeituraIssueActionDialog(issue: ReportedIssue, onDismiss: () -> Unit, onUpdateStatus: (String) -> Unit) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp).padding(bottom = 32.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Detalhes da Ocorrência", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = SmartBlue)
                IconButton(onClick = onDismiss) { Icon(Icons.Default.Close, null) }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            Box(
                modifier = Modifier.fillMaxWidth().height(180.dp).background(SmartLightGray, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.PhotoCamera, null, modifier = Modifier.size(48.dp), tint = SmartGray.copy(alpha = 0.3f))
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            Text("Tipo de Problema", fontSize = 12.sp, color = SmartGray)
            Text(issue.title, fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 16.sp)
            
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Localização", fontSize = 12.sp, color = SmartGray)
                    Text("Rua das Flores, 89\nVila Nova", color = SmartBlue, fontSize = 14.sp)
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Reportado por", fontSize = 12.sp, color = SmartGray)
                    Text("Ana Costa", color = SmartBlue, fontSize = 14.sp)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("Data e Hora", fontSize = 12.sp, color = SmartGray)
                    Text(issue.date + " 09:45", color = SmartBlue, fontSize = 14.sp)
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Prioridade", fontSize = 12.sp, color = SmartGray)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Baixa", modifier = Modifier.background(Color(0xFFFEF3C7), RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 2.dp), color = Color(0xFF92400E), fontWeight = FontWeight.Bold, fontSize = 10.sp)
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                OutlinedButton(
                    onClick = { onUpdateStatus("Rejeitado") },
                    modifier = Modifier.weight(1f).height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = SmartRed),
                    border = BorderStroke(1.dp, SmartRed.copy(alpha = 0.1f))
                ) {
                    Text("Rejeitar", fontWeight = FontWeight.Bold)
                }
                Button(
                    onClick = { onUpdateStatus("Concluído") },
                    modifier = Modifier.weight(1f).height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SmartGreen)
                ) {
                    Text("Marcar como Resolvido", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
fun PrefeituraMetricsScreen() {
    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(SmartLightBlue)
                .padding(24.dp)
        ) {
            Column {
                Text("Painel Municipal", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("São Paulo", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Text("Métricas Detalhadas", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SmartBorder.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Reparos por Categoria", fontWeight = FontWeight.Bold, color = SmartBlue)
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    CategoryProgress("Buracos na rua", 156, 189, SmartRed)
                    CategoryProgress("Iluminação", 124, 145, SmartOrange)
                    CategoryProgress("Lixo", 98, 112, SmartGreen)
                    CategoryProgress("Calçadas", 76, 95, SmartLightBlue)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SmartBorder.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Reciclagem por Material (ton)", fontWeight = FontWeight.Bold, color = SmartBlue)
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    MaterialMetric("Plástico", "45.2t", Icons.Default.Autorenew, SmartGreen)
                    MaterialMetric("Papel", "38.7t", Icons.Default.Description, SmartPurple)
                    MaterialMetric("Metal", "22.4t", Icons.Default.Category, SmartRed)
                    MaterialMetric("Vidro", "18.2t", Icons.Default.WineBar, SmartOrange)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text("Top Bairros Engajados", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(12.dp))
            
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SmartPurple.copy(alpha = 0.03f)),
                border = BorderStroke(1.dp, SmartPurple.copy(alpha = 0.1f))
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(32.dp).background(Color(0xFFFBBF24), CircleShape), contentAlignment = Alignment.Center) {
                        Text("#1", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Text("Centro", fontWeight = FontWeight.Bold, color = SmartBlue, modifier = Modifier.weight(1f))
                    Text("342", fontWeight = FontWeight.Bold, color = SmartPurple)
                }
            }
        }
    }
}

@Composable
fun CategoryProgress(label: String, value: Int, total: Int, color: Color) {
    Column(modifier = Modifier.padding(bottom = 12.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, fontSize = 12.sp, color = SmartGray)
            Text("$value/$total", fontSize = 12.sp, color = SmartGray)
        }
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { value.toFloat() / total.toFloat() },
            modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape),
            color = color,
            trackColor = SmartBorder.copy(alpha = 0.3f)
        )
    }
}

@Composable
fun MaterialMetric(name: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = color, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Text(name, color = SmartGray, modifier = Modifier.weight(1f))
        Text(value, fontWeight = FontWeight.Bold, color = SmartGreen, fontSize = 16.sp)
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
fun PrefeituraReportItem(title: String, time: String, status: String, color: Color, onClick: () -> Unit = {}) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp).clickable { onClick() },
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
fun MainScaffold(
    viewModel: MainViewModel,
    onReportIssue: () -> Unit,
    onViewIssue: () -> Unit,
    onScanQR: () -> Unit,
    onRegistrarColeta: () -> Unit,
    onLogout: () -> Unit
) {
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
                0 -> HomeScreen(
                    viewModel = viewModel,
                    onReportIssue = onReportIssue,
                    onRegistrarColeta = onRegistrarColeta,
                    onLogout = onLogout
                )
                1 -> ZeladoriaScreen(onReportIssue = onReportIssue, onViewIssue = onViewIssue)
                2 -> ColetaScreen(onScanQR = onScanQR)
                3 -> RankingScreen()
            }
        }
    }
}

@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    onReportIssue: () -> Unit,
    onRegistrarColeta: () -> Unit,
    onLogout: () -> Unit
) {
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
                    IconButton(onClick = onLogout) {
                        Icon(Icons.AutoMirrored.Filled.ExitToApp, "Sair", tint = Color.White)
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
                    HomeStatItem(viewModel.userPoints.toString(), "Pontos")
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
                    modifier = Modifier.weight(1f),
                    onClick = onReportIssue
                )
                QuickActionCard(
                    title = "Registrar Coleta",
                    subtitle = "Ganhe pontos",
                    icon = Icons.Default.Autorenew,
                    iconColor = SmartGreen,
                    backgroundColor = SmartGreen.copy(alpha = 0.05f),
                    modifier = Modifier.weight(1f),
                    onClick = onRegistrarColeta
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
            Text("Seus Reportes", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(16.dp))
            
            viewModel.reportedIssues.forEach { issue ->
                ReportItem(
                    title = issue.title,
                    date = issue.date,
                    points = issue.points,
                    icon = when(issue.status) {
                        "Concluído" -> Icons.Default.CheckCircle
                        "Em análise" -> Icons.Default.Info
                        else -> Icons.Default.Error
                    },
                    color = when(issue.status) {
                        "Concluído" -> SmartGreen
                        "Em análise" -> SmartLightBlue
                        else -> SmartOrange
                    }
                )
            }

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
fun QuickActionCard(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, iconColor: Color, backgroundColor: Color, modifier: Modifier, onClick: () -> Unit = {}) {
    Card(
        modifier = modifier
            .height(110.dp)
            .clickable { onClick() },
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
fun ZeladoriaScreen(
    onReportIssue: () -> Unit,
    onViewIssue: () -> Unit
) {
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
                onClick = onReportIssue,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SmartLightBlue)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Add, null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Reportar Novo Problema", fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
            Text("Problemas Próximos de Você", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(16.dp))
            
            NearbyProblemCard("Buraco na rua", "150m", "12", "Em análise", Color(0xFFFEF3C7), Color(0xFF92400E), onClick = onViewIssue)
            NearbyProblemCard("Poste apagado", "320m", "8", "Resolvido", Color(0xFFDCFCE7), Color(0xFF166534), onClick = onViewIssue)
            NearbyProblemCard("Lixo acumulado", "500m", "5", "Em progresso", Color(0xFFDBEAFE), Color(0xFF1E40AF), onClick = onViewIssue)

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
fun NearbyProblemCard(title: String, distance: String, upvotes: String, status: String, statusBg: Color, statusText: Color, onClick: () -> Unit = {}) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp).clickable { onClick() },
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
fun ColetaScreen(onScanQR: () -> Unit) {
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
                onClick = onScanQR,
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
                Text(rank, color = Color.White, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Person, null, modifier = Modifier.size(16.dp), tint = SmartGray)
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
fun InstitutionalLoginScreen(onLoginSuccess: (String) -> Unit, onNavigateToSignUp: () -> Unit) {
    var userRole by remember { mutableStateOf("citizen") } // "citizen" or "prefeitura"
    var cnpj by remember { mutableStateOf("") }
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
        Spacer(modifier = Modifier.height(24.dp))
        Text("Bem-vindo de volta", color = SmartGray)
        Spacer(modifier = Modifier.height(24.dp))

        // Toggle
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(SmartLightGray, RoundedCornerShape(12.dp))
                .padding(4.dp)
        ) {
            Button(
                onClick = { userRole = "citizen" },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (userRole == "citizen") Color.White else Color.Transparent,
                    contentColor = if (userRole == "citizen") SmartBlue else SmartGray
                ),
                elevation = if (userRole == "citizen") ButtonDefaults.buttonElevation(defaultElevation = 2.dp) else null
            ) {
                Icon(Icons.Default.Person, null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Sou Cidadão", fontSize = 13.sp)
            }
            Button(
                onClick = { userRole = "prefeitura" },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (userRole == "prefeitura") SmartLightBlue else Color.Transparent,
                    contentColor = if (userRole == "prefeitura") Color.White else SmartGray
                ),
                elevation = if (userRole == "prefeitura") ButtonDefaults.buttonElevation(defaultElevation = 2.dp) else null
            ) {
                Icon(Icons.Default.Business, null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Sou Prefeitura", fontSize = 13.sp)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
        Icon(
            imageVector = if (userRole == "citizen") Icons.Default.Person else Icons.Default.Business,
            contentDescription = null,
            tint = SmartLightBlue,
            modifier = Modifier.size(48.dp).background(SmartLightBlue.copy(alpha = 0.1f), RoundedCornerShape(12.dp)).padding(8.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            if (userRole == "citizen") "Acesso do Cidadão" else "Acesso Institucional",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = SmartBlue
        )
        Text(
            if (userRole == "citizen") "Gerencie suas contribuições" else "Painel de gestão municipal",
            color = SmartGray,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(32.dp))
        OutlinedTextField(
            value = cnpj,
            onValueChange = { cnpj = it },
            label = { Text(if (userRole == "citizen") "E-mail ou CPF" else "CNPJ da Instituição") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            leadingIcon = { Icon(if (userRole == "citizen") Icons.Default.Email else Icons.Default.Business, null, tint = SmartGray) }
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Senha") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            visualTransformation = PasswordVisualTransformation(),
            leadingIcon = { Icon(Icons.Default.Lock, null, tint = SmartGray) }
        )

        Spacer(modifier = Modifier.height(8.dp))
        TextButton(onClick = { }, modifier = Modifier.align(Alignment.Start)) {
            Text("Recuperar acesso", color = SmartLightBlue, fontSize = 12.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SmartLightBlue.copy(alpha = 0.05f)),
            border = BorderStroke(1.dp, SmartLightBlue.copy(alpha = 0.1f))
        ) {
            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Lock, null, modifier = Modifier.size(14.dp), tint = SmartOrange)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    if (userRole == "citizen") "Seus dados estão protegidos" else "Acesso restrito a gestores autorizados",
                    fontSize = 11.sp,
                    color = SmartBlue
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = { onLoginSuccess(userRole) },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SmartLightBlue)
        ) {
            Text(if (userRole == "citizen") "Entrar" else "Acessar Painel", fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(24.dp))
        Row {
            Text("Não tem conta? ", color = SmartGray, fontSize = 14.sp)
            Text("Cadastre-se", color = SmartLightBlue, fontWeight = FontWeight.Bold, fontSize = 14.sp, modifier = Modifier.clickable { onNavigateToSignUp() })
        }
    }
}

@Composable
fun MunicipalSignUpStep1(onNext: () -> Unit, onBack: () -> Unit) {
    var cityName by remember { mutableStateOf("") }
    var cnpj by remember { mutableStateOf("") }
    var population by remember { mutableStateOf("") }
    var area by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState())) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.weight(1f).height(4.dp).background(SmartLightBlue, CircleShape))
            Spacer(modifier = Modifier.width(8.dp))
            Box(modifier = Modifier.weight(1f).height(4.dp).background(SmartLightGray, CircleShape))
            Spacer(modifier = Modifier.width(8.dp))
            Box(modifier = Modifier.weight(1f).height(4.dp).background(SmartLightGray, CircleShape))
        }
        Spacer(modifier = Modifier.height(32.dp))
        IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) }
        
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            LogoSection()
            Spacer(modifier = Modifier.height(16.dp))
            Icon(Icons.Default.Business, null, tint = Color.White, modifier = Modifier.size(48.dp).background(SmartLightBlue, RoundedCornerShape(12.dp)).padding(8.dp))
            Spacer(modifier = Modifier.height(16.dp))
            Text("Cadastro Municipal", fontWeight = FontWeight.Bold, fontSize = 22.sp, color = SmartBlue)
            Text("Conecte sua cidade à plataforma", color = SmartGray)
        }

        Spacer(modifier = Modifier.height(32.dp))
        OutlinedTextField(value = cityName, onValueChange = { cityName = it }, label = { Text("São Paulo") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(value = cnpj, onValueChange = { cnpj = it }, label = { Text("46.379.400/0001-50") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
        Spacer(modifier = Modifier.height(12.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(value = population, onValueChange = { population = it }, label = { Text("46.000.000") }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp))
            OutlinedTextField(value = area, onValueChange = { area = it }, label = { Text("1,521 km²") }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp))
        }

        Spacer(modifier = Modifier.weight(1f))
        Button(
            onClick = onNext,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SmartLightBlue)
        ) {
            Text("Continuar")
            Spacer(modifier = Modifier.width(8.dp))
            Icon(Icons.Default.ArrowForward, null)
        }
    }
}

@Composable
fun MunicipalSignUpStep2(onNext: () -> Unit, onBack: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState())) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.weight(1f).height(4.dp).background(SmartLightBlue, CircleShape))
            Spacer(modifier = Modifier.width(8.dp))
            Box(modifier = Modifier.weight(1f).height(4.dp).background(SmartLightBlue, CircleShape))
            Spacer(modifier = Modifier.width(8.dp))
            Box(modifier = Modifier.weight(1f).height(4.dp).background(SmartLightGray, CircleShape))
        }
        Spacer(modifier = Modifier.height(32.dp))
        IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) }
        
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            Text("Gestor Responsável", fontWeight = FontWeight.Bold, fontSize = 24.sp, color = SmartBlue)
            Text("Quem vai gerenciar a plataforma?", color = SmartGray)
            Spacer(modifier = Modifier.height(24.dp))
            Box {
                Box(modifier = Modifier.size(100.dp).background(SmartLightBlue.copy(alpha = 0.1f), CircleShape), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Person, null, modifier = Modifier.size(60.dp), tint = SmartLightBlue)
                }
                Box(
                    modifier = Modifier.size(32.dp).background(SmartLightBlue, CircleShape).align(Alignment.BottomEnd).padding(6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.PhotoCamera, null, tint = Color.White, modifier = Modifier.size(18.dp))
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nome Completo do Responsável") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("E-mail Institucional") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Telefone de Contato") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Criar Senha de Acesso") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), visualTransformation = PasswordVisualTransformation())

        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SmartLightBlue.copy(alpha = 0.05f)),
            border = BorderStroke(1.dp, SmartLightBlue.copy(alpha = 0.1f))
        ) {
            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Lock, null, modifier = Modifier.size(14.dp), tint = SmartOrange)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Este será o acesso principal. Você poderá adicionar mais gestores depois.", fontSize = 11.sp, color = SmartBlue)
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        Button(
            onClick = onNext,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SmartLightBlue)
        ) {
            Text("Continuar")
            Spacer(modifier = Modifier.width(8.dp))
            Icon(Icons.Default.ArrowForward, null)
        }
    }
}

@Composable
fun MunicipalSignUpStep3(onFinish: () -> Unit, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState())) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.weight(1f).height(4.dp).background(SmartLightBlue, CircleShape))
            Spacer(modifier = Modifier.width(8.dp))
            Box(modifier = Modifier.weight(1f).height(4.dp).background(SmartLightBlue, CircleShape))
            Spacer(modifier = Modifier.width(8.dp))
            Box(modifier = Modifier.weight(1f).height(4.dp).background(SmartLightBlue, CircleShape))
        }
        Spacer(modifier = Modifier.height(32.dp))
        IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) }
        
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            Text("Tudo Pronto!", fontWeight = FontWeight.Bold, fontSize = 28.sp, color = SmartBlue)
            Text("Revise as informações da sua cidade", color = SmartGray)
        }

        Spacer(modifier = Modifier.height(32.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SmartLightBlue.copy(alpha = 0.1f))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(56.dp).background(SmartLightBlue, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Business, null, tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("São Paulo", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = SmartBlue)
                        Text("CNPJ: 46.379.400/0001-50", fontSize = 12.sp, color = SmartGray)
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
                HorizontalDivider(color = SmartBorder.copy(alpha = 0.3f))
                Spacer(modifier = Modifier.height(24.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("46.000.000", fontWeight = FontWeight.Bold, color = SmartLightBlue, fontSize = 18.sp)
                        Text("Habitantes", fontSize = 11.sp, color = SmartGray)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Row {
                            Text("1,521 km", fontWeight = FontWeight.Bold, color = SmartLightBlue, fontSize = 18.sp)
                            Text("2", fontWeight = FontWeight.Bold, color = SmartLightBlue, fontSize = 10.sp, modifier = Modifier.padding(top = 2.dp))
                        }
                        Text("Área", fontSize = 11.sp, color = SmartGray)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SmartLightBlue.copy(alpha = 0.1f))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.People, null, tint = SmartLightBlue, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Gestor Principal", fontWeight = FontWeight.Bold, color = SmartBlue)
                }
                Spacer(modifier = Modifier.height(12.dp))
                SummaryRow("Nome:", "Rafael Luiz")
                SummaryRow("E-mail:", "rafael@prefeitura.sp.gov.br")
                SummaryRow("Telefone:", "(11) 99999-9999")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = SmartGreen.copy(alpha = 0.05f)),
            border = BorderStroke(1.dp, SmartGreen.copy(alpha = 0.1f))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, null, tint = SmartOrange, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Você terá acesso a:", fontWeight = FontWeight.Bold, color = SmartBlue)
                }
                Spacer(modifier = Modifier.height(12.dp))
                AccessItem("Dashboard com métricas em tempo real", SmartGreen)
                AccessItem("Gestão de ocorrências reportadas", SmartLightBlue)
                AccessItem("Ranking de transparência nacional", SmartPurple)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = onFinish,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SmartLightBlue)
        ) {
            Text("Ativar Painel de Gestão", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.width(8.dp))
            Icon(Icons.Default.ArrowForward, null)
        }
    }
}

@Composable
fun SummaryRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = SmartGray, fontSize = 13.sp)
        Text(value, color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 13.sp)
    }
}

@Composable
fun AccessItem(text: String, color: Color) {
    Row(modifier = Modifier.padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(6.dp).background(color, CircleShape))
        Spacer(modifier = Modifier.width(12.dp))
        Text(text, fontSize = 12.sp, color = SmartBlue.copy(alpha = 0.8f))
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
                        .background(if (isSelected) (if (index == 0) SmartGreen else SmartLightBlue) else Color.Transparent)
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
            RestrictedAccessWarning()
            Spacer(modifier = Modifier.height(24.dp))
            PrefeituraFields(email, { email = it }, password, { password = it })
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Esqueci minha senha",
            modifier = Modifier.align(Alignment.Start).clickable { },
            color = if (selectedTab == 0) SmartGreen else SmartLightBlue,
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
                containerColor = if (selectedTab == 0) SmartGreen else SmartLightBlue
            )
        ) {
            Text("Entrar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(
            onClick = { onNavigateToSignUp(selectedTab) },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, if (selectedTab == 0) SmartGreen else SmartLightBlue)
        ) {
            Text(
                if (selectedTab == 0) "Não tem conta? Cadastre-se" else "Cadastrar Instituição",
                color = if (selectedTab == 0) SmartGreen else SmartLightBlue,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun SocialButtons() {
    Column {
        OutlinedButton(
            onClick = { },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, SmartBorder)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Using a generic icon as placeholder since GPlusMobiledata might not be in the default set
                Icon(
                    imageVector = Icons.Default.AccountCircle, 
                    contentDescription = null,
                    tint = SmartLightBlue,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text("Continuar com Google", color = SmartBlue, fontWeight = FontWeight.SemiBold)
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Using a generic icon as placeholder since Apple icon might not be in the default set
                Icon(
                    imageVector = Icons.Default.Laptop,
                    contentDescription = null, 
                    tint = Color.White,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text("Continuar com Apple", color = Color.White, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
fun RestrictedAccessWarning() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF4F4)),
        border = BorderStroke(1.dp, Color(0xFFFFDADA))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.Warning,
                contentDescription = null,
                tint = SmartRed,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                "Acesso restrito a servidores e gestores municipais autorizados.",
                fontSize = 12.sp,
                color = SmartRed,
                fontWeight = FontWeight.Medium,
                lineHeight = 16.sp
            )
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
            leadingIcon = { Icon(Icons.Default.Business, null, tint = SmartGray) },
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
            LogoSection()
            Spacer(modifier = Modifier.height(32.dp))
            
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(color = SmartBlue)) {
                        append("Crie sua conta no\n")
                    }
                    withStyle(style = SpanStyle(color = SmartGreen)) {
                        append("Smart Citizen")
                    }
                },
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 34.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text("Juntos transformamos nossa cidade", color = SmartGray, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(32.dp))

            Text("Nome Completo", modifier = Modifier.align(Alignment.Start), color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                leadingIcon = { Icon(Icons.Outlined.Person, null, tint = SmartGray) },
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text("E-mail", modifier = Modifier.align(Alignment.Start), color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                leadingIcon = { Icon(Icons.Outlined.Email, null, tint = SmartGray) },
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text("Crie uma Senha", modifier = Modifier.align(Alignment.Start), color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                leadingIcon = { Icon(Icons.Outlined.Lock, null, tint = SmartGray) },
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
                    Icon(Icons.Default.ArrowForward, null)
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier.clickable { onBack() },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Login, contentDescription = null, tint = SmartGray, modifier = Modifier.size(18.dp))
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
    var cep by remember { mutableStateOf("") }
    var number by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var neighborhood by remember { mutableStateOf("Centro") }
    var city by remember { mutableStateOf("São Paulo") }

    Column(modifier = Modifier.fillMaxSize()) {
        ProgressBar(step = 2)
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Voltar", tint = SmartBlue)
            }
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 8.dp)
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
                        append("sua cidade?")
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
                            Icon(Icons.Default.LocationOn, null, tint = SmartLightBlue, modifier = Modifier.size(32.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Aguardando localização", fontSize = 12.sp, color = SmartLightBlue, fontWeight = FontWeight.SemiBold)
                        }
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
                    Icon(Icons.Default.MyLocation, null, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("Usar minha Localização Atual", fontWeight = FontWeight.Bold)
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            DividerWithText("ou digite manualmente")
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("CEP", color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = cep,
                        onValueChange = { cep = it },
                        placeholder = { Text("00000-000") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(0.5f)) {
                    Text("Nº", color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = number,
                        onValueChange = { number = it },
                        placeholder = { Text("123") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Endereço", modifier = Modifier.align(Alignment.Start), color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = address,
                onValueChange = { address = it },
                placeholder = { Text("Rua, Avenida, etc.") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Bairro", color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = neighborhood,
                        onValueChange = { neighborhood = it },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        trailingIcon = { Icon(Icons.Default.KeyboardArrowDown, null) },
                        colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("Cidade", color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = city,
                        onValueChange = { city = it },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        trailingIcon = { Icon(Icons.Default.KeyboardArrowDown, null) },
                        colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
                    )
                }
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
                    Icon(Icons.Default.ArrowForward, null)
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
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(color = SmartBlue)) {
                        append("Quase ")
                    }
                    withStyle(style = SpanStyle(color = SmartGreen)) {
                        append("lá!")
                    }
                },
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = SmartBlue
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text("Personalize seu perfil de cidadão ativo", color = SmartGray, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(32.dp))
            
            // Profile Photo
            Box(contentAlignment = Alignment.BottomEnd) {
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .background(SmartLightGray, CircleShape)
                        .border(2.dp, SmartBorder, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Outlined.Person, null, tint = SmartGray, modifier = Modifier.size(60.dp))
                }
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(SmartGreen, CircleShape)
                        .border(2.dp, Color.White, CircleShape)
                        .clickable { },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.PhotoCamera, null, tint = Color.White, modifier = Modifier.size(18.dp))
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
                        modifier = Modifier.size(48.dp).background(Color(0xFFFBBF24), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Star, null, tint = Color.White, modifier = Modifier.size(28.dp))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Primeiro Passo!", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 15.sp)
                        Text("Você ganhou sua primeira conquista", fontSize = 12.sp, color = SmartGray)
                    }
                    Text("+50", fontWeight = FontWeight.Bold, color = Color(0xFFD97706), fontSize = 20.sp)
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
            
            Text("Prévia do seu Card", modifier = Modifier.align(Alignment.Start), color = SmartGray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            // Preview Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SmartBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(50.dp).background(SmartGreen, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(if (nickname.isNotEmpty()) nickname.first().uppercase() else "M", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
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
            
            Spacer(modifier = Modifier.height(40.dp))
            
            Button(
                onClick = onFinish,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SmartGreen)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Começar a Mudar minha Cidade!", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(Icons.Default.ArrowForward, null)
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                "Voltar",
                modifier = Modifier.clickable { onBack() },
                color = SmartGray,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// --- Prefeitura Screens ---

@Composable
fun PrefeituraSignUpStep1Screen(onBack: () -> Unit, onContinue: () -> Unit) {
    var city by remember { mutableStateOf("São Paulo") }
    var state by remember { mutableStateOf("SP") }
    var cnpj by remember { mutableStateOf("") }
    var population by remember { mutableStateOf("") }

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
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(color = SmartBlue)) {
                        append("Cadastro de\n")
                    }
                    withStyle(style = SpanStyle(color = SmartLightBlue)) {
                        append("Instituição Pública")
                    }
                },
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 34.sp
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                "Conecte sua gestão à plataforma Smart Citizen",
                color = SmartGray,
                textAlign = TextAlign.Center,
                fontSize = 14.sp
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Text("Nome da Cidade / Município", modifier = Modifier.align(Alignment.Start), color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = city, 
                onValueChange = { city = it }, 
                modifier = Modifier.fillMaxWidth(), 
                shape = RoundedCornerShape(12.dp),
                leadingIcon = { Icon(Icons.Default.LocationCity, null, tint = SmartGray) },
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Estado", color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = state, 
                        onValueChange = { state = it }, 
                        modifier = Modifier.fillMaxWidth(), 
                        shape = RoundedCornerShape(12.dp),
                        trailingIcon = { Icon(Icons.Default.KeyboardArrowDown, null) },
                        colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(2f)) {
                    Text("CNPJ Oficial", color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = cnpj, 
                        onValueChange = { cnpj = it }, 
                        placeholder = { Text("00.000.000/0001-00") },
                        modifier = Modifier.fillMaxWidth(), 
                        shape = RoundedCornerShape(12.dp), 
                        colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            Text("População Estimada", modifier = Modifier.align(Alignment.Start), color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = population, 
                onValueChange = { population = it }, 
                placeholder = { Text("Ex: 12.330.000") },
                modifier = Modifier.fillMaxWidth(), 
                shape = RoundedCornerShape(12.dp), 
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
            )
            
            Spacer(modifier = Modifier.height(40.dp))
            
            Button(
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SmartLightBlue)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Continuar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(Icons.Default.ArrowForward, null)
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier.clickable { onBack() },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Login, contentDescription = null, tint = SmartGray, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    buildAnnotatedString {
                        append("Já tem acesso? ")
                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, color = SmartLightBlue)) {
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

@Composable
fun PrefeituraSignUpStep2Screen(onBack: () -> Unit, onFinish: () -> Unit) {
    var managerName by remember { mutableStateOf("") }
    var managerEmail by remember { mutableStateOf("") }
    var managerPhone by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize()) {
        ProgressBar(step = 2, totalSteps = 2, color = SmartLightBlue)
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Voltar", tint = SmartBlue)
            }
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 8.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(color = SmartBlue)) {
                        append("Dados do\n")
                    }
                    withStyle(style = SpanStyle(color = SmartLightBlue)) {
                        append("Gestor Responsável")
                    }
                },
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 34.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text("Quem administrará o painel da cidade?", color = SmartGray, fontSize = 14.sp)
            
            Spacer(modifier = Modifier.height(32.dp))

            Text("Nome do Gestor Principal", modifier = Modifier.align(Alignment.Start), color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = managerName, 
                onValueChange = { managerName = it }, 
                modifier = Modifier.fillMaxWidth(), 
                shape = RoundedCornerShape(12.dp),
                leadingIcon = { Icon(Icons.Outlined.Person, null, tint = SmartGray) },
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
            )

            Spacer(modifier = Modifier.height(16.dp))
            Text("E-mail Institucional", modifier = Modifier.align(Alignment.Start), color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = managerEmail, 
                onValueChange = { managerEmail = it }, 
                modifier = Modifier.fillMaxWidth(), 
                shape = RoundedCornerShape(12.dp),
                leadingIcon = { Icon(Icons.Outlined.Email, null, tint = SmartGray) },
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
            )

            Spacer(modifier = Modifier.height(16.dp))
            Text("Telefone de Contato", modifier = Modifier.align(Alignment.Start), color = SmartBlue, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = managerPhone, 
                onValueChange = { managerPhone = it }, 
                placeholder = { Text("(00) 00000-0000") },
                modifier = Modifier.fillMaxWidth(), 
                shape = RoundedCornerShape(12.dp),
                leadingIcon = { Icon(Icons.Default.Phone, null, tint = SmartGray) },
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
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
                    AccessRow(SmartPurple, "Ranking de transparência nacional")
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
                    Icon(Icons.Default.ArrowForward, null)
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                "Ao ativar, você concorda com os termos de uso governamental.",
                color = SmartGray,
                fontSize = 11.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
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

@Composable
fun ReportIssueScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onSuccess: () -> Unit
) {
    var step by remember { mutableIntStateOf(1) }
    var selectedCategory by remember { mutableStateOf<String?>(null) }
    var description by remember { mutableStateOf("") }
    
    val categories = listOf(
        "Buraco na via" to Icons.Default.Warning,
        "Iluminação pública" to Icons.Default.Lightbulb,
        "Lixo acumulado" to Icons.Default.Delete,
        "Calçada danificada" to Icons.Default.DirectionsWalk,
        "Vazamento de água" to Icons.Default.WaterDrop,
        "Outros" to Icons.Default.MoreHoriz
    )

    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        // Custom TopBar
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { if (step > 1) step-- else onBack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Voltar", tint = SmartBlue)
            }
            Text(
                "Reportar Problema",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = SmartBlue,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.width(48.dp)) // To balance the back button
        }

        ProgressBar(step = step, totalSteps = 3, color = SmartLightBlue)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            when (step) {
                1 -> {
                    Text("Qual o tipo do problema?", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = SmartBlue)
                    Text("Selecione a categoria que melhor descreve a situação", fontSize = 14.sp, color = SmartGray)
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    categories.forEach { (name, icon) ->
                        val isSelected = selectedCategory == name
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp)
                                .clickable { selectedCategory = name },
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) SmartLightBlue.copy(alpha = 0.1f) else Color.White
                            ),
                            border = BorderStroke(1.dp, if (isSelected) SmartLightBlue else SmartBorder)
                        ) {
                            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier.size(40.dp).background(if (isSelected) SmartLightBlue else SmartLightGray, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(icon, null, tint = if (isSelected) Color.White else SmartGray)
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Text(name, fontWeight = FontWeight.Bold, color = SmartBlue)
                                Spacer(modifier = Modifier.weight(1f))
                                if (isSelected) Icon(Icons.Default.CheckCircle, null, tint = SmartLightBlue)
                            }
                        }
                    }
                }
                2 -> {
                    Text("Adicione uma foto", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = SmartBlue)
                    Text("Uma imagem ajuda a prefeitura a entender melhor o caso", fontSize = 14.sp, color = SmartGray)
                    Spacer(modifier = Modifier.height(32.dp))
                    
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(240.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .background(SmartLightGray)
                            .border(2.dp, SmartBorder, RoundedCornerShape(24.dp))
                            .clickable { },
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.PhotoCamera, null, modifier = Modifier.size(48.dp), tint = SmartGray)
                            Spacer(modifier = Modifier.height(12.dp))
                            Text("Tirar Foto ou Galeria", color = SmartGray, fontWeight = FontWeight.Medium)
                        }
                    }
                }
                3 -> {
                    Text("Descreva o problema", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = SmartBlue)
                    Text("Conte-nos mais detalhes (ex: ponto de referência)", fontSize = 14.sp, color = SmartGray)
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        modifier = Modifier.fillMaxWidth().height(160.dp),
                        shape = RoundedCornerShape(16.dp),
                        placeholder = { Text("Escreva aqui...") },
                        colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = SmartBorder)
                    )
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.LocationOn, null, tint = SmartLightBlue)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Av. Paulista, 1578 - São Paulo", fontSize = 14.sp, color = SmartBlue, fontWeight = FontWeight.Medium)
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = {
                    if (step < 3) {
                        step++
                    } else {
                        viewModel.addIssue(
                            title = selectedCategory ?: "Ocorrência",
                            category = "Zeladoria",
                            description = description
                        )
                        onSuccess()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SmartLightBlue),
                enabled = step != 1 || selectedCategory != null
            ) {
                Text(if (step < 3) "Próximo" else "Enviar Reporte", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun IssueDetailScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Box(modifier = Modifier.fillMaxWidth().height(250.dp).background(SmartGray)) {
            // Background image placeholder
            Icon(Icons.Default.Image, null, modifier = Modifier.align(Alignment.Center).size(60.dp), tint = Color.White.copy(alpha = 0.5f))
            
            IconButton(
                onClick = onBack,
                modifier = Modifier.padding(16.dp).background(Color.Black.copy(alpha = 0.3f), CircleShape)
            ) {
                Icon(Icons.Default.Close, null, tint = Color.White)
            }
            
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
                    .background(Color(0xFFFEF3C7), RoundedCornerShape(12.dp))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text("Em análise", color = Color(0xFF92400E), fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }

        Column(modifier = Modifier.padding(24.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Warning, null, tint = SmartOrange, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text("Buraco na rua", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = SmartBlue)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, null, tint = SmartGray, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Av. Brigadeiro Faria Lima, 1200", color = SmartGray, fontSize = 14.sp)
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            Text("Descrição", fontWeight = FontWeight.Bold, color = SmartBlue)
            Text(
                "Buraco de grandes dimensões no meio da via, oferecendo risco aos motociclistas e danos aos veículos. Próximo à faixa de pedestres.",
                color = SmartGray,
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("12 pessoas apoiaram", fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 14.sp)
                    Text("Isso ajuda a priorizar o reparo", fontSize = 12.sp, color = SmartGray)
                }
                Button(
                    onClick = { },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SmartLightBlue.copy(alpha = 0.1f), contentColor = SmartLightBlue),
                    border = BorderStroke(1.dp, SmartLightBlue)
                ) {
                    Icon(Icons.Default.ThumbUp, null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Apoiar")
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            Text("Histórico", fontWeight = FontWeight.Bold, color = SmartBlue)
            Spacer(modifier = Modifier.height(16.dp))
            
            TimelineItem("Reporte criado por João P.", "15 Abr 2026, 09:40", isLast = false)
            TimelineItem("Recebido pela Subprefeitura", "15 Abr 2026, 14:20", isLast = true)
        }
    }
}

@Composable
fun TimelineItem(title: String, time: String, isLast: Boolean) {
    Row(modifier = Modifier.height(60.dp)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(modifier = Modifier.size(12.dp).background(SmartLightBlue, CircleShape))
            if (!isLast) Box(modifier = Modifier.width(2.dp).fillMaxHeight().background(SmartBorder))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(title, fontWeight = FontWeight.Bold, color = SmartBlue, fontSize = 14.sp)
            Text(time, fontSize = 12.sp, color = SmartGray)
        }
    }
}

@Composable
fun ScanQRScreen(onBack: () -> Unit, onSuccess: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Simulating Camera Preview
            Box(modifier = Modifier.fillMaxSize().background(Color.DarkGray.copy(alpha = 0.5f)))
            
            // UI Overlay
            Column(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack, modifier = Modifier.background(Color.White.copy(alpha = 0.2f), CircleShape)) {
                        Icon(Icons.Default.Close, null, tint = Color.White)
                    }
                    Text(
                        "Escanear Ponto",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center
                    )
                    IconButton(onClick = { }, modifier = Modifier.background(Color.White.copy(alpha = 0.2f), CircleShape)) {
                        Icon(Icons.Default.FlashOn, null, tint = Color.White)
                    }
                }
                
                Spacer(modifier = Modifier.weight(1f))
                
                // Scanner Frame
                Box(
                    modifier = Modifier
                        .size(280.dp)
                        .align(Alignment.CenterHorizontally)
                        .border(4.dp, SmartGreen, RoundedCornerShape(32.dp))
                ) {
                    // Scanning line animation placeholder
                }
                
                Spacer(modifier = Modifier.height(40.dp))
                Text(
                    "Posicione o QR Code dentro do quadrado",
                    color = Color.White,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
                
                Spacer(modifier = Modifier.weight(1f))
                
                Card(
                    modifier = Modifier.fillMaxWidth().padding(24.dp).clickable { onSuccess() },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.1f)),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
                ) {
                    Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Keyboard, null, tint = Color.White)
                        Spacer(modifier = Modifier.width(16.dp))
                        Text("Digitar código manualmente", color = Color.White, fontWeight = FontWeight.Medium)
                    }
                }
            }
        }
    }
}
