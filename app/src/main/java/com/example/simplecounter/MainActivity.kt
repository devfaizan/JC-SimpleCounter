package com.example.simplecounter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.simplecounter.ui.theme.CounterViewModel
import com.example.simplecounter.ui.theme.SimplecounterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimplecounterTheme {
                val viewModel: CounterViewModel = viewModel()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    App(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun App(
    viewModel: CounterViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.counterUiState.collectAsState()
    val snackBarHostState = remember { SnackbarHostState() }
    LaunchedEffect(uiState.snackBarMessage) {
        uiState.snackBarMessage?.let { message ->
            snackBarHostState.showSnackbar(message)
            viewModel.clearSnackBar()
        }
    }
    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackBarHostState) }
    ) { innerPadding ->
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            Text(text = "Button Clicker")
            Spacer(modifier = modifier.height(10.dp))
            Text(
                text = "${uiState.count}",
                style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 100.sp)
            )
            Spacer(modifier = modifier.height(5.dp))
            MyButton(uiState.count, onClick = { viewModel.up() })
            Spacer(modifier = modifier.height(5.dp))
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = modifier.fillMaxWidth()
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = modifier.weight(.1f)
                ) {
                    DaladaReset { viewModel.reset() }
                }
//            Spacer(modifier = modifier.width(10.dp))
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = modifier.weight(.1f)
                ) {
                    DaladaDown {
                        viewModel.down()
                    }
                }

            }
        }
    }
}

@Composable
fun MyButton(click: Int, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = modifier.padding(4.dp)) {
        Text(text = "Clicked $click times")
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DaladaReset(
    modifier: Modifier = Modifier,
    plainTooltipText: String = "Dalada Reset",
    up: () -> Unit
) {
    TooltipBox(
        positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
        tooltip = {
            PlainTooltip { Text(plainTooltipText) }
        },
        state = rememberTooltipState()
    ) {
        Button(onClick = up, modifier = modifier.padding(4.dp)) {
            Image(imageVector = Icons.Default.Refresh, contentDescription = "Dalada Reset")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DaladaDown(
    modifier: Modifier = Modifier,
    plainTooltipText: String = "Dalada Down",
    down: () -> Unit
) {
    TooltipBox(
        positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
        tooltip = {
            PlainTooltip { Text(plainTooltipText) }
        },
        state = rememberTooltipState()
    ) {
        Button(onClick = down, modifier = modifier.padding(4.dp)) {
            Image(imageVector = Icons.Default.Remove, contentDescription = "DaladaUp")
        }
    }
}