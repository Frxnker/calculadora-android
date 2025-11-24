package com.example.calculadora

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF17171C))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Display
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.BottomEnd
            ) {
                Text(
                    text = state.displayValue,
                    fontSize = 72.sp,
                    fontWeight = FontWeight.Light,
                    color = Color.White,
                    textAlign = TextAlign.End,
                    maxLines = 1,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                )
            }
            
            // Buttons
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
                        color = Color(0xFFA5A5A5)
                    )
                    CalculatorButton(
                        text = "+/-",
                        onClick = { viewModel.onPlusMinusClick() },
                        modifier = Modifier.weight(1f),
                        color = Color(0xFFA5A5A5)
                    )
                    CalculatorButton(
                        text = "%",
                        onClick = { viewModel.onPercentClick() },
                        modifier = Modifier.weight(1f),
                        color = Color(0xFFA5A5A5)
                    )
                    CalculatorButton(
                        text = "÷",
                        onClick = { viewModel.onOperationClick("÷") },
                        modifier = Modifier.weight(1f),
                        color = Color(0xFFFF9F0A)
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
                        modifier = Modifier.weight(1f)
                    )
                    CalculatorButton(
                        text = "8",
                        onClick = { viewModel.onNumberClick("8") },
                        modifier = Modifier.weight(1f)
                    )
                    CalculatorButton(
                        text = "9",
                        onClick = { viewModel.onNumberClick("9") },
                        modifier = Modifier.weight(1f)
                    )
                    CalculatorButton(
                        text = "×",
                        onClick = { viewModel.onOperationClick("×") },
                        modifier = Modifier.weight(1f),
                        color = Color(0xFFFF9F0A)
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
                        modifier = Modifier.weight(1f)
                    )
                    CalculatorButton(
                        text = "5",
                        onClick = { viewModel.onNumberClick("5") },
                        modifier = Modifier.weight(1f)
                    )
                    CalculatorButton(
                        text = "6",
                        onClick = { viewModel.onNumberClick("6") },
                        modifier = Modifier.weight(1f)
                    )
                    CalculatorButton(
                        text = "-",
                        onClick = { viewModel.onOperationClick("-") },
                        modifier = Modifier.weight(1f),
                        color = Color(0xFFFF9F0A)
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
                        modifier = Modifier.weight(1f)
                    )
                    CalculatorButton(
                        text = "2",
                        onClick = { viewModel.onNumberClick("2") },
                        modifier = Modifier.weight(1f)
                    )
                    CalculatorButton(
                        text = "3",
                        onClick = { viewModel.onNumberClick("3") },
                        modifier = Modifier.weight(1f)
                    )
                    CalculatorButton(
                        text = "+",
                        onClick = { viewModel.onOperationClick("+") },
                        modifier = Modifier.weight(1f),
                        color = Color(0xFFFF9F0A)
                    )
                }
                
                // Row 5
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CalculatorButton(
                        text = "0",
                        onClick = { viewModel.onNumberClick("0") },
                        modifier = Modifier.weight(2f)
                    )
                    CalculatorButton(
                        text = ".",
                        onClick = { viewModel.onDecimalClick() },
                        modifier = Modifier.weight(1f)
                    )
                    CalculatorButton(
                        text = "=",
                        onClick = { viewModel.onEqualsClick() },
                        modifier = Modifier.weight(1f),
                        color = Color(0xFFFF9F0A)
                    )
                }
            }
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
    Button(
        onClick = onClick,
        modifier = modifier
            .aspectRatio(if (text == "0") 2.2f else 1f)
            .height(80.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = color
        ),
        shape = CircleShape,
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(
            text = text,
            fontSize = 32.sp,
            fontWeight = FontWeight.Normal,
            color = Color.White
        )
    }
}
