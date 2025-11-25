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
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalAnimationApi::class)
@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0f0c29),
                        Color(0xFF302b63),
                        Color(0xFF24243e)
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
                        "Calculadora Científica",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    ) 
                },
                actions = {
                    TextButton(onClick = { viewModel.toggleAngleMode() }) {
                        Text(
                            if (state.isDegreeMode) "DEG" else "RAD",
                            color = Color(0xFF00d2ff),
                            fontWeight = FontWeight.Bold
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
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Display
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.8f)
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFF1f1c2c),
                                    Color(0xFF2a2545)
                                )
                            )
                        )
                        .padding(20.dp),
                    contentAlignment = Alignment.BottomEnd
                ) {
                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        if (state.previousValue != null && state.operation != null) {
                            Text(
                                text = "${state.previousValue} ${state.operation}",
                                fontSize = 20.sp,
                                color = Color.White.copy(alpha = 0.5f),
                                textAlign = TextAlign.End,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        
                        AnimatedContent(
                            targetState = state.displayValue,
                            transitionSpec = {
                                slideInVertically { it } + fadeIn() togetherWith
                                slideOutVertically { -it } + fadeOut()
                            },
                            label = "display"
                        ) { displayValue ->
                            Text(
                                text = displayValue,
                                fontSize = 48.sp,
                                fontWeight = FontWeight.Light,
                                color = Color.White,
                                textAlign = TextAlign.End,
                                maxLines = 2,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
                
                // Scientific Functions Row 1
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    ScientificCompactButton("sin", { viewModel.onScientificOperation("sin") }, Modifier.weight(1f))
                    ScientificCompactButton("cos", { viewModel.onScientificOperation("cos") }, Modifier.weight(1f))
                    ScientificCompactButton("tan", { viewModel.onScientificOperation("tan") }, Modifier.weight(1f))
                    ScientificCompactButton("√", { viewModel.onScientificOperation("√") }, Modifier.weight(1f))
                    ScientificCompactButton("x²", { viewModel.onScientificOperation("x²") }, Modifier.weight(1f))
                }
                
                // Scientific Functions Row 2
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    ScientificCompactButton("ln", { viewModel.onScientificOperation("ln") }, Modifier.weight(1f))
                    ScientificCompactButton("log", { viewModel.onScientificOperation("log") }, Modifier.weight(1f))
                    ScientificCompactButton("e^x", { viewModel.onScientificOperation("e^x") }, Modifier.weight(1f))
                    ScientificCompactButton("π", { viewModel.onScientificOperation("π") }, Modifier.weight(1f))
                    ScientificCompactButton("e", { viewModel.onScientificOperation("e") }, Modifier.weight(1f))
                }
                
                // Standard Calculator Buttons
                Column(
                    modifier = Modifier.weight(1.2f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Row 1
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CompactButton(
                            text = "C",
                            onClick = { viewModel.onClearClick() },
                            modifier = Modifier.weight(1f),
                            color = Color(0xFFf72585)
                        )
                        CompactButton(
                            text = "⌫",
                            onClick = { viewModel.onBackspaceClick() },
                            modifier = Modifier.weight(1f),
                            color = Color(0xFFb5179e)
                        )
                        CompactButton(
                            text = "%",
                            onClick = { viewModel.onPercentClick() },
                            modifier = Modifier.weight(1f),
                            color = Color(0xFF7209b7)
                        )
                        CompactButton(
                            text = "÷",
                            onClick = { viewModel.onOperationClick("÷") },
                            modifier = Modifier.weight(1f),
                            color = Color(0xFF560bad)
                        )
                    }
                    
                    // Row 2
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CompactButton("7", { viewModel.onNumberClick("7") }, Modifier.weight(1f))
                        CompactButton("8", { viewModel.onNumberClick("8") }, Modifier.weight(1f))
                        CompactButton("9", { viewModel.onNumberClick("9") }, Modifier.weight(1f))
                        CompactButton("×", { viewModel.onOperationClick("×") }, Modifier.weight(1f), Color(0xFF560bad))
                    }
                    
                    // Row 3
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CompactButton("4", { viewModel.onNumberClick("4") }, Modifier.weight(1f))
                        CompactButton("5", { viewModel.onNumberClick("5") }, Modifier.weight(1f))
                        CompactButton("6", { viewModel.onNumberClick("6") }, Modifier.weight(1f))
                        CompactButton("-", { viewModel.onOperationClick("-") }, Modifier.weight(1f), Color(0xFF560bad))
                    }
                    
                    // Row 4
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CompactButton("1", { viewModel.onNumberClick("1") }, Modifier.weight(1f))
                        CompactButton("2", { viewModel.onNumberClick("2") }, Modifier.weight(1f))
                        CompactButton("3", { viewModel.onNumberClick("3") }, Modifier.weight(1f))
                        CompactButton("+", { viewModel.onOperationClick("+") }, Modifier.weight(1f), Color(0xFF560bad))
                    }
                    
                    // Row 5
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CompactButton("±", { viewModel.onPlusMinusClick() }, Modifier.weight(1f))
                        CompactButton("0", { viewModel.onNumberClick("0") }, Modifier.weight(1f))
                        CompactButton(".", { viewModel.onDecimalClick() }, Modifier.weight(1f))
                        CompactButton("=", { viewModel.onEqualsClick() }, Modifier.weight(1f), Color(0xFF3a86ff))
                    }
                }
            }
        }
    }
}

@Suppress("UNUSED_VALUE")
@Composable
fun CompactButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    color: Color = Color(0xFF3d405b)
) {
    val haptic = LocalHapticFeedback.current
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.92f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessHigh
        ),
        label = "scale"
    )
    
    Button(
        onClick = {
            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
            onClick()
        },
        modifier = modifier
            .height(60.dp)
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
        shape = RoundedCornerShape(14.dp),
        contentPadding = PaddingValues(0.dp),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 4.dp,
            pressedElevation = 1.dp
        )
    ) {
        Text(
            text = text,
            fontSize = 24.sp,
            fontWeight = FontWeight.Medium,
            color = Color.White
        )
    }
}

@Suppress("UNUSED_VALUE")
@Composable
fun ScientificCompactButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.88f else 1f,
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
            .height(40.dp)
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
            containerColor = Color(0xFF2d3142)
        ),
        shape = RoundedCornerShape(10.dp),
        contentPadding = PaddingValues(4.dp),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 3.dp,
            pressedElevation = 1.dp
        )
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF00d2ff)
        )
    }
}


