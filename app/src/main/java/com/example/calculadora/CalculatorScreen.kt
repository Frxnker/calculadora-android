package com.example.calculadora

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.calculadora.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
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
                            color = ScientificTextColor,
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
                        .background(DarkSurface)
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
                            color = ClearButtonColor
                        )
                        CompactButton(
                            text = "⌫",
                            onClick = { viewModel.onBackspaceClick() },
                            modifier = Modifier.weight(1f),
                            color = ClearButtonColor
                        )
                        CompactButton(
                            text = "%",
                            onClick = { viewModel.onPercentClick() },
                            modifier = Modifier.weight(1f),
                            color = OperatorBlue
                        )
                        CompactButton(
                            text = "÷",
                            onClick = { viewModel.onOperationClick("÷") },
                            modifier = Modifier.weight(1f),
                            color = OperatorBlue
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
                        CompactButton("×", { viewModel.onOperationClick("×") }, Modifier.weight(1f), OperatorBlue)
                    }
                    
                    // Row 3
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CompactButton("4", { viewModel.onNumberClick("4") }, Modifier.weight(1f))
                        CompactButton("5", { viewModel.onNumberClick("5") }, Modifier.weight(1f))
                        CompactButton("6", { viewModel.onNumberClick("6") }, Modifier.weight(1f))
                        CompactButton("-", { viewModel.onOperationClick("-") }, Modifier.weight(1f), OperatorBlue)
                    }
                    
                    // Row 4
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CompactButton("1", { viewModel.onNumberClick("1") }, Modifier.weight(1f))
                        CompactButton("2", { viewModel.onNumberClick("2") }, Modifier.weight(1f))
                        CompactButton("3", { viewModel.onNumberClick("3") }, Modifier.weight(1f))
                        CompactButton("+", { viewModel.onOperationClick("+") }, Modifier.weight(1f), OperatorBlue)
                    }
                    
                    // Row 5
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CompactButton("±", { viewModel.onPlusMinusClick() }, Modifier.weight(1f))
                        CompactButton("0", { viewModel.onNumberClick("0") }, Modifier.weight(1f))
                        CompactButton(".", { viewModel.onDecimalClick() }, Modifier.weight(1f))
                        CompactButton("=", { viewModel.onEqualsClick() }, Modifier.weight(1f), EqualButtonColor)
                    }
                }
            }
        }
    }
}

@Composable
fun CompactButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    color: Color = DarkButton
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
            containerColor = ScientificButtonColor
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
            color = ScientificTextColor
        )
    }
}
