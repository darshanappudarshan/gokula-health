package com.gokulahealth.ui.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.gokulahealth.GokulaHealthApp
import com.gokulahealth.ui.cattle.*
import com.gokulahealth.ui.components.LiquidGlassBottomBar
import com.gokulahealth.ui.dashboard.*
import com.gokulahealth.ui.heatcycle.HeatCycleScreen
import com.gokulahealth.ui.milk.*
import com.gokulahealth.ui.reports.*
import com.gokulahealth.ui.settings.SettingsScreen
import com.gokulahealth.ui.splash.SplashScreen
import com.gokulahealth.ui.theme.*
import com.gokulahealth.ui.vaccine.*
import com.gokulahealth.util.Constants
import com.gokulahealth.util.dataStore

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Dashboard : Screen("dashboard")
    object CattleList : Screen("cattle_list")
    object AddCattle : Screen("add_cattle")
    object CattleDetail : Screen("cattle_detail/{cattleId}") { fun create(id: Int) = "cattle_detail/$id" }
    object MilkDiary : Screen("milk_diary")
    object VaccineList : Screen("vaccine_list")
    object AddVaccine : Screen("add_vaccine")
    object HeatCycle : Screen("heat_cycle")
    object Reports : Screen("reports")
    object Settings : Screen("settings")
}

data class BottomNavItem(val screen: Screen, val icon: ImageVector, val label: String)

val bottomNavItems = listOf(
    BottomNavItem(Screen.Dashboard, Icons.Rounded.Home, "Home"),
    BottomNavItem(Screen.CattleList, Icons.Rounded.Pets, "Cattle"),
    BottomNavItem(Screen.MilkDiary, Icons.Rounded.WaterDrop, "Milk"),
    BottomNavItem(Screen.VaccineList, Icons.Rounded.Vaccines, "Vaccines"),
    BottomNavItem(Screen.Reports, Icons.Rounded.Assessment, "Reports"),
)

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val app = GokulaHealthApp.instance
    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStack?.destination?.route
    val showBottomBar = currentRoute in bottomNavItems.map { it.screen.route }

    val dashboardVm: DashboardViewModel = viewModel(factory = DashboardViewModel.Factory(app.cattleRepository, app.milkRepository, app.vaccineRepository))
    val cattleVm: CattleViewModel = viewModel(factory = CattleViewModel.Factory(app.cattleRepository))
    val milkVm: MilkViewModel = viewModel(factory = MilkViewModel.Factory(app.milkRepository, app.cattleRepository))
    val vaccineVm: VaccineViewModel = viewModel(factory = VaccineViewModel.Factory(app.vaccineRepository, app.cattleRepository))
    val reportsVm: ReportsViewModel = viewModel(factory = ReportsViewModel.Factory(app.cattleRepository, app.milkRepository, app.vaccineRepository))

    val context = LocalContext.current
    var milkPrice by remember { mutableStateOf(Constants.DEFAULT_MILK_PRICE) }
    LaunchedEffect(Unit) {
        context.dataStore.data.collect { prefs ->
            milkPrice = prefs[floatPreferencesKey(Constants.PREF_MILK_PRICE)] ?: Constants.DEFAULT_MILK_PRICE
        }
    }

    fun navigateTo(route: String) {
        if (currentRoute != route) {
            navController.navigate(route) {
                popUpTo(Screen.Dashboard.route) { saveState = true }
                launchSingleTop = true; restoreState = true
            }
        }
    }

    Scaffold(
        containerColor = BackgroundDark,
        bottomBar = {
            if (showBottomBar) {
                // Pill-shaped liquid glass bottom nav bar
                LiquidGlassBottomBar {
                    bottomNavItems.forEach { item ->
                        val selected = currentRoute == item.screen.route
                        NavigationBarItem(
                            icon = { Icon(item.icon, item.label, modifier = Modifier.size(if (selected) 26.dp else 22.dp)) },
                            label = { Text(item.label, style = MaterialTheme.typography.bodySmall.copy(fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal)) },
                            selected = selected,
                            onClick = { navigateTo(item.screen.route) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = IceBlue, unselectedIconColor = TextTertiary,
                                selectedTextColor = IceBlue, unselectedTextColor = TextTertiary,
                                indicatorColor = IceBlue.copy(alpha = 0.10f)
                            )
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        NavHost(navController, startDestination = Screen.Splash.route, modifier = Modifier.padding(paddingValues)) {
            composable(Screen.Splash.route) {
                SplashScreen(onFinished = { navController.navigate(Screen.Dashboard.route) { popUpTo(Screen.Splash.route) { inclusive = true } } })
            }
            composable(Screen.Dashboard.route) {
                DashboardScreen(dashboardVm, onNavigateToCattle = { navController.navigate(Screen.AddCattle.route) },
                    onNavigateToMilk = { navigateTo(Screen.MilkDiary.route) }, onNavigateToVaccines = { navigateTo(Screen.VaccineList.route) },
                    onNavigateToHeatCycle = { navController.navigate(Screen.HeatCycle.route) }, onNavigateToSettings = { navController.navigate(Screen.Settings.route) })
            }
            composable(Screen.CattleList.route) {
                CattleListScreen(cattleVm, onCattleClick = { navController.navigate(Screen.CattleDetail.create(it)) }, onAddCattle = { navController.navigate(Screen.AddCattle.route) })
            }
            composable(Screen.AddCattle.route) { AddCattleScreen(cattleVm, onBack = { navController.popBackStack() }) }
            composable(Screen.CattleDetail.route, arguments = listOf(navArgument("cattleId") { type = NavType.IntType })) { backStack ->
                CattleDetailScreen(cattleVm, backStack.arguments?.getInt("cattleId") ?: 0, onBack = { navController.popBackStack() })
            }
            composable(Screen.MilkDiary.route) { MilkDiaryScreen(milkVm) }
            composable(Screen.VaccineList.route) { VaccineListScreen(vaccineVm, onAddVaccine = { navController.navigate(Screen.AddVaccine.route) }) }
            composable(Screen.AddVaccine.route) { AddVaccineScreen(vaccineVm, onBack = { navController.popBackStack() }) }
            composable(Screen.HeatCycle.route) { HeatCycleScreen(cattleVm) }
            composable(Screen.Reports.route) { ReportsScreen(reportsVm, milkPrice) }
            composable(Screen.Settings.route) { SettingsScreen() }
        }
    }
}
