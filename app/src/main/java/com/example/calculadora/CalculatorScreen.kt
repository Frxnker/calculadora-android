package com.example.calculadora

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()
    var showHistory by remember { mutableStateOf(false) }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF1a1a2e),
                        Color(0xFF16213e)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            // Top Bar
            TopAppBar(
                title = { 
                    Text(
                        "Calculadora Pro",
                        fontWeight = FontWeight.Bold
                    ) 
                },
                actions = {
                    IconButton(onClick = { showHistory = !showHistory }) {
                        Icon(Icons.Default.History, "Historial")
                    }
                    IconButton(onClick = { viewModel.toggleScientificMode() }) {
                        Icon(
                            if (state.isScientificMode) Icons.Default.KeyboardArrowUp 
                            else Icons.Default.KeyboardArrowDown,
                            "Modo Científico"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
            
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Display
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFF0f3460),
                                    Color(0xFF16213e)
                                )
                            )
                        )
                        .padding(24.dp),
                    contentAlignment = Alignment.BottomEnd
                ) {
                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (state.previousValue != null && state.operation != null) {
                            Text(
                                text = "${state.previousValue} ${state.operation}",
                                fontSize = 24.sp,
                                color = Color.White.copy(alpha = 0.5f),
                                textAlign = TextAlign.End,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        
                        AnimatedContent(
                            targetState = state.displayValue,
                            transitionSpec = {
                                slideInVertically { it } + fadeIn() with
                                slideOutVertically { -it } + fadeOut()
                            },
                            label = "display"
                        ) { displayValue ->
                            Text(
                                text = displayValue,
                                fontSize = 56.sp,
                                fontWeight = FontWeight.Light,
                                color = Color.White,
                                textAlign = TextAlign.End,
                                maxLines = 2,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
                
                // Scientific Mode
                AnimatedVisibility(
                    visible = state.isScientificMode,
                    enter = expandVertically() + fadeIn(),
                    exit = shrinkVertically() + fadeOut()
                ) {
                    ScientificButtons(viewModel, state)
                }
                
                // Standard Buttons
                StandardButtons(viewModel)
            }
        }
        
        // History Drawer
        AnimatedVisibility(
            visible = showHistory,
            enter = slideInHorizontally { it } + fadeIn(),
            exit = slideOutHorizontally { it } + fadeOut()
        ) {
            HistoryDrawer(
                history = state.history,
                onDismiss = { showHistory = false },
                onClear = { 
                    viewModel.clearHistory()
                    showHistory = false
                }
            )
        }
    }
}

@Composable
fun CalculatorButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    color: Color = Color(0xFF505050)
) {
    val haptic = LocalHapticFeedback.current
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "scale"
    )
    
    Button(
        onClick = {
            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
            onClick()
        },
        modifier = modifier
            .aspectRatio(if (text == "0") 2.2f else 1f)
            .height(72.dp)
            .scale(scale)
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        isPressed = true
                        tryAwaitRelease()
                        isPressed = false
                    }
                )
            },
        colors = ButtonDefaults.buttonColors(
            containerColor = color
        ),
        shape = CircleShape,
        contentPadding = PaddingValues(0.dp),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 6.dp,
            pressedElevation = 2.dp
        )
    ) {
        Text(
            text = text,
            fontSize = 28.sp,
            fontWeight = FontWeight.Medium,
            color = Color.White
        )
    }
}

@Composable
fun ScientificButtons(
    viewModel: CalculatorViewModel,
    state: CalculatorState
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SmallButton("√", { viewModel.onScientificOperation("√") }, Modifier.weight(1f))
            SmallButton("x²", { viewModel.onScientificOperation("x²") }, Modifier.weight(1f))
            SmallButton("x³", { viewModel.onScientificOperation("x³") }, Modifier.weight(1f))
            SmallButton("x^y", { viewModel.onPowerOperation() }, Modifier.weight(1f))
        }
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SmallButton("sin", { viewModel.onScientificOperation("sin") }, Modifier.weight(1f))
            SmallButton("cos", { viewModel.onScientificOperation("cos") }, Modifier.weight(1f))
            SmallButton("tan", { viewModel.onScientificOperation("tan") }, Modifier.weight(1f))
            SmallButton(
                if (state.isDegreeMode) "DEG" else "RAD",
                { viewModel.toggleAngleMode() },
                Modifier.weight(1f),
                Color(0xFF00bfa5)
            )
        }
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SmallButton("ln", { viewModel.onScientificOperation("ln") }, Modifier.weight(1f))
            SmallButton("log", { viewModel.onScientificOperation("log") }, Modifier.weight(1f))
            SmallButton("e^x", { viewModel.onScientificOperation("e^x") }, Modifier.weight(1f))
            SmallButton("1/x", { viewModel.onScientificOperation("1/x") }, Modifier.weight(1f))
        }
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SmallButton("π", { viewModel.onScientificOperation("π") }, Modifier.weight(1f))
            SmallButton("e", { viewModel.onScientificOperation("e") }, Modifier.weight(1f))
            Spacer(modifier = Modifier.weight(2f))
        }
    }
}

@Composable
fun SmallButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    color: Color = Color(0xFF2d4059)
) {
    val haptic = LocalHapticFeedback.current
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.9f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy
        ),
        label = "scale"
    )
    
    Button(
        onClick = {
            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
            onClick()
        },
        modifier = modifier
            .height(48.dp)
            .scale(scale)
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        isPressed = true
                        tryAwaitRelease()
                        isPressed = false
                    }
                )
            },
        colors = ButtonDefaults.buttonColors(
            containerColor = color
        ),
        shape = RoundedCornerShape(12.dp),
        contentPadding = PaddingValues(8.dp),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 4.dp,
            pressedElevation = 1.dp
        )
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color.White
        )
    }
}

@Composable
fun StandardButtons(viewModel: CalculatorViewModel) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Row 1
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CalculatorButton(
                text = "C",
                onClick = { viewModel.onClearClick() },
                modifier = Modifier.weight(1f),
                color = Color(0xFFea5455)
            )
            CalculatorButton(
                text = "⌫",
                onClick = { viewModel.onBackspaceClick() },
                modifier = Modifier.weight(1f),
                color = Color(0xFFf07b3f)
            )
            CalculatorButton(
                text = "%",
                onClick = { viewModel.onPercentClick() },
                modifier = Modifier.weight(1f),
                color = Color(0xFFffa801)
            )
            CalculatorButton(
                text = "÷",
                onClick = { viewModel.onOperationClick("÷") },
                modifier = Modifier.weight(1f),
                color = Color(0xFF00d2ff)
            )
        }
        
        // Row 2
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CalculatorButton(
                text = "7",
                onClick = { viewModel.onNumberClick("7") },
                modifier = Modifier.weight(1f),
                color = Color(0xFF2d4059)
            )
            CalculatorButton(
                text = "8",
                onClick = { viewModel.onNumberClick("8") },
                modifier = Modifier.weight(1f),
                color = Color(0xFF2d4059)
            )
            CalculatorButton(
                text = "9",
                onClick = { viewModel.onNumberClick("9") },
                modifier = Modifier.weight(1f),
                color = Color(0xFF2d4059)
            )
            CalculatorButton(
                text = "×",
                onClick = { viewModel.onOperationClick("×") },
                modifier = Modifier.weight(1f),
                color = Color(0xFF00d2ff)
            )
        }
        
        // Row 3
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CalculatorButton(
                text = "4",
                onClick = { viewModel.onNumberClick("4") },
                modifier = Modifier.weight(1f),
                color = Color(0xFF2d4059)
            )
            CalculatorButton(
                text = "5",
                onClick = { viewModel.onNumberClick("5") },
                modifier = Modifier.weight(1f),
                color = Color(0xFF2d4059)
            )
            CalculatorButton(
                text = "6",
                onClick = { viewModel.onNumberClick("6") },
                modifier = Modifier.weight(1f),
                color = Color(0xFF2d4059)
            )
            CalculatorButton(
                text = "-",
                onClick = { viewModel.onOperationClick("-") },
                modifier = Modifier.weight(1f),
                color = Color(0xFF00d2ff)
            )
        }
        
        // Row 4
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CalculatorButton(
                text = "1",
                onClick = { viewModel.onNumberClick("1") },
                modifier = Modifier.weight(1f),
                color = Color(0xFF2d4059)
            )
            CalculatorButton(
                text = "2",
                onClick = { viewModel.onNumberClick("2") },
                modifier = Modifier.weight(1f),
                color = Color(0xFF2d4059)
            )
            CalculatorButton(
                text = "3",
                onClick = { viewModel.onNumberClick("3") },
                modifier = Modifier.weight(1f),
                color = Color(0xFF2d4059)
            )
            CalculatorButton(
                text = "+",
                onClick = { viewModel.onOperationClick("+") },
                modifier = Modifier.weight(1f),
                color = Color(0xFF00d2ff)
            )
        }
        
        // Row 5
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CalculatorButton(
                text = "±",
                onClick = { viewModel.onPlusMinusClick() },
                modifier = Modifier.weight(1f),
                color = Color(0xFF2d4059)
            )
            CalculatorButton(
                text = "0",
                onClick = { viewModel.onNumberClick("0") },
                modifier = Modifier.weight(1f),
                color = Color(0xFF2d4059)
            )
            CalculatorButton(
                text = ".",
                onClick = { viewModel.onDecimalClick() },
                modifier = Modifier.weight(1f),
                color = Color(0xFF2d4059)
            )
            CalculatorButton(
                text = "=",
                onClick = { viewModel.onEqualsClick() },
                modifier = Modifier.weight(1f),
                color = Color(0xFF3fe0d0)
            )
        }
    }
}

@Composable
fun HistoryDrawer(
    history: List<String>,
    onDismiss: () -> Unit,
    onClear: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.5f))
            .pointerInput(Unit) {
                detectTapGestures { onDismiss() }
            }
    ) {
        Surface(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(0.85f)
                .align(Alignment.CenterEnd)
                .pointerInput(Unit) {
                    detectTapGestures { }
                },
            color = Color(0xFF1a1a2e),
            tonalElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Historial",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Row {
                        IconButton(onClick = onClear) {
                            Icon(
                                Icons.Default.Delete,
                                "Limpiar",
                                tint = Color.White
                            )
                        }
                        IconButton(onClick = onDismiss) {
                            Icon(
                                Icons.Default.Close,
                                "Cerrar",
                                tint = Color.White
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                if (history.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "No hay historial",
                            color = Color.White.copy(alpha = 0.5f),
                            fontSize = 18.sp
                        )
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(history.reversed()) { entry ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color(0xFF16213e)
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    text = entry,
                                    modifier = Modifier.padding(16.dp),
                                    color = Color.White,
                                    fontSize = 16.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
