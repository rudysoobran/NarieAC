package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Devices
import androidx.compose.material.icons.outlined.SettingsRemote
import androidx.compose.material.icons.outlined.ViewList
import androidx.compose.material.icons.rounded.Devices
import androidx.compose.material.icons.rounded.SettingsRemote
import androidx.compose.material.icons.rounded.ViewList
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.R
import com.example.ui.components.CodeScannerSheet
import com.example.ui.screens.BrandsScreen
import com.example.ui.screens.FullScreenQrScreen
import com.example.ui.screens.RemoteScreen
import com.example.ui.screens.UnitsScreen

const val ROUTE_REMOTE = "remote"
const val ROUTE_UNITS = "units"
const val ROUTE_BRANDS = "brands"

private data class NarieNavDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val narieDestinations = listOf(
    NarieNavDestination(
        route = ROUTE_REMOTE,
        labelRes = R.string.nav_remote,
        selectedIcon = Icons.Rounded.SettingsRemote,
        unselectedIcon = Icons.Outlined.SettingsRemote,
        testTag = "nav_remote"
    ),
    NarieNavDestination(
        route = ROUTE_UNITS,
        labelRes = R.string.nav_units,
        selectedIcon = Icons.Rounded.Devices,
        unselectedIcon = Icons.Outlined.Devices,
        testTag = "nav_units"
    ),
    NarieNavDestination(
        route = ROUTE_BRANDS,
        labelRes = R.string.nav_brands,
        selectedIcon = Icons.Rounded.ViewList,
        unselectedIcon = Icons.Outlined.ViewList,
        testTag = "nav_brands"
    )
)

@Composable
fun NarieApp(
    viewModel: NarieViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: ROUTE_REMOTE
    var showFullScreenQr by remember { mutableStateOf(false) }

    fun navigateToTab(route: String) {
        if (uiState.isLoading || navController.currentDestination == null) return
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 700.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (!useRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp
                    ) {
                        narieDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            val label = stringResource(dest.labelRes)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        narieDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            val label = stringResource(dest.labelRes)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }

                if (uiState.isLoading) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                } else {
                    NavHost(
                        navController = navController,
                        startDestination = ROUTE_REMOTE,
                        modifier = Modifier.weight(1f)
                    ) {
                        composable(ROUTE_REMOTE) {
                            RemoteScreen(
                                uiState = uiState,
                                onSelectUnit = viewModel::selectUnit,
                                onTogglePower = viewModel::togglePower,
                                onSetTemperature = viewModel::setTemperature,
                                onAdjustTemperature = viewModel::adjustTemperature,
                                onSetMode = viewModel::setMode,
                                onCycleFanSpeed = viewModel::cycleFanSpeed,
                                onCycleSwingMode = viewModel::cycleSwingMode,
                                onToggleEco = viewModel::toggleEcoMode,
                                onToggleSleep = viewModel::toggleSleepMode,
                                onToggleTurbo = viewModel::toggleTurboMode,
                                onCycleTimer = viewModel::cycleTimerHours,
                                onToggleLed = viewModel::toggleLedDisplay,
                                onSwitchCodeSet = viewModel::switchActiveUnitCodeSet,
                                onSetUseFahrenheit = viewModel::setUseFahrenheit,
                                onSetHapticFeedback = viewModel::setHapticFeedback,
                                onOpenBrandsSetup = { navigateToTab(ROUTE_BRANDS) },
                                onOpenCodeScanner = viewModel::openCodeScanner,
                                onOpenFullScreenQr = { showFullScreenQr = true }
                            )
                        }
                        composable(ROUTE_UNITS) {
                            UnitsScreen(
                                units = uiState.units,
                                activeUnitId = uiState.activeUnit?.id,
                                useFahrenheit = uiState.preferences.useFahrenheit,
                                onSelectAndOpenRemote = { id ->
                                    viewModel.selectUnit(id)
                                    navigateToTab(ROUTE_REMOTE)
                                },
                                onToggleFavorite = viewModel::toggleFavorite,
                                onRenameUnit = viewModel::renameUnit,
                                onDeleteUnit = viewModel::deleteUnit,
                                onAddUnitClick = { navigateToTab(ROUTE_BRANDS) },
                                onOpenFullScreenQr = { showFullScreenQr = true }
                            )
                        }
                        composable(ROUTE_BRANDS) {
                            BrandsScreen(
                                searchQuery = uiState.brandSearchQuery,
                                brands = uiState.filteredBrands,
                                hasIrBlaster = uiState.hasIrBlaster,
                                hapticEnabled = uiState.preferences.hapticFeedback,
                                lastTransmission = uiState.lastTransmission,
                                onSearchChange = viewModel::updateBrandSearch,
                                onTestPowerSignal = viewModel::testBrandPowerSignal,
                                onSaveConfiguredUnit = { roomName, brandId, codeSetId ->
                                    viewModel.addConfiguredUnit(roomName, brandId, codeSetId)
                                    navigateToTab(ROUTE_REMOTE)
                                },
                                onOpenCodeScanner = viewModel::openCodeScanner
                            )
                        }
                    }
                }
            }
        }
    }

    CodeScannerSheet(
        scanState = uiState.scanState,
        activeUnit = uiState.activeUnit,
        hasIrBlaster = uiState.hasIrBlaster,
        hapticEnabled = uiState.preferences.hapticFeedback,
        onDismiss = viewModel::closeCodeScanner,
        onScopeChange = viewModel::setScannerScopeBrand,
        onNextCode = viewModel::scanNextCode,
        onPreviousCode = viewModel::scanPreviousCode,
        onResendCode = viewModel::resendCurrentScanCode,
        onToggleAutoScan = viewModel::toggleAutoScan,
        onConfirmCode = { roomName, applyToActive ->
            viewModel.confirmScannedCode(roomName, applyToActive)
            navigateToTab(ROUTE_REMOTE)
        }
    )

    AnimatedVisibility(
        visible = showFullScreenQr,
        enter = fadeIn(),
        exit = fadeOut()
    ) {
        FullScreenQrScreen(
            savedRepoOrUrl = uiState.preferences.githubDownloadTarget,
            onSaveRepoOrUrl = viewModel::setGithubDownloadTarget,
            onClose = { showFullScreenQr = false }
        )
    }
}
