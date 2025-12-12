package com.example.unitconverter

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.unitconverter.ui.theme.UnitConverterTheme
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UnitConverterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    UnitConverter(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

/*1.A Composable is a special type of function that describes the part of the UI
  2.Instead of returning the UI widgets or we can say creating the object of the Views/widget(TextView,Button)
  and then managing them with that object.
  3.The composable describe the UI state (Text("Hello")) and the "compose runtime" figures out what widgets to show
  and when to update them

  context:- tells in which area of the application something should happen.
  localContext is used in Jetpack Compose when you need the Android Context object inside a
  @Composable function.

  Box: - it is a composable
       - box with no content that can participate in layout drawing pointer input fue to the modifier applies to it
       - it is a layout element just like a row and column.
       - It works differently in that it arranges and stacks composable on top of each other.
       - It is commonly used to create custom and complex layouts, because the dropdown menu cannot stand on its own,
         as it requires a parent, which can help it position itself on the screen.

  Modifier: - It helps you to modify the padding, size, color, positioning of the UI elements.*/
@Composable
fun UnitConverter(modifier: Modifier = Modifier){

    var inputValue by remember { mutableStateOf("") }
    var outputValue by remember { mutableStateOf("") }
    var selectedUnit by remember { mutableStateOf("Meters") }
    var unitToBeConvertedInto by remember { mutableStateOf("Meters") }
    var isExpanded by remember { mutableStateOf(false) }
    var oExpanded by remember { mutableStateOf(false) }
    val conversionFactor = remember { mutableStateOf(1.0) }
    val oConversionFactor = remember { mutableStateOf(1.0) }

    val customTextStyle = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontSize = 26.sp,
        color = Color.Red
    )


    fun ConvertUnits(){

        //?: - elvis operator, it is a short version of if statement
        val inputValueDouble = inputValue.toDoubleOrNull() ?: 0.0
        val result = (inputValueDouble * conversionFactor.value * 100.0 / oConversionFactor.value).roundToInt() / 100.0
        outputValue = result.toString()
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Unit Converter",
            style = customTextStyle
        )

        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = inputValue,
            onValueChange = {
                inputValue = it
                ConvertUnits()
            //here goes what should happen, when the value of our OutLinedTextField changes
        },
            label = {"Enter Value"})
        Spacer(modifier = Modifier.height(16.dp))


        Row {
            //Input Box
            Box{
                //Input Button
                Button(onClick = {
                    isExpanded = true
                }) {
                    Text(selectedUnit)
                    Icon(Icons.Default.ArrowDropDown,
                        contentDescription = "It's a Arrow Down Icon on the drop down menu")
                }

                DropdownMenu(
                    isExpanded,
                    onDismissRequest = {
                        isExpanded = false
                    }) {
                    DropdownMenuItem(
                        text = {Text("Centimeter")},
                        onClick = {
                            selectedUnit = "Centimeter"
                            isExpanded = false
                            conversionFactor.value = 0.01
                            ConvertUnits()
                        }
                    )

                    DropdownMenuItem(
                        text = {Text("Meters")},
                        onClick = {
                            selectedUnit = "Meters"
                            isExpanded = false
                            conversionFactor.value = 1.00
                            ConvertUnits()

                        }
                    )

                    DropdownMenuItem(
                        text = {Text("Feet")},
                        onClick = {
                            selectedUnit = "Feet"
                            isExpanded = false
                            conversionFactor.value = 0.3048
                            ConvertUnits()

                        }
                    )

                    DropdownMenuItem(
                        text = {Text("Milimeters")},
                        onClick = {
                            selectedUnit = "Milimeters"
                            isExpanded = false
                            conversionFactor.value = 0.001
                            ConvertUnits()

                        }
                    )
                }

            }

            Spacer(modifier = Modifier.width(36.dp))

            //Output Box
            Box{
                //Output Button
                Button(onClick = {
                    oExpanded = true
                }) {
                    Text(unitToBeConvertedInto)
                    Icon(Icons.Default.ArrowDropDown,
                        contentDescription = "It's a Arrow Down Icon on the drop down menu")
                }

                DropdownMenu(
                    oExpanded,
                    onDismissRequest = {
                    oExpanded = false
                }) {
                    DropdownMenuItem(
                        text = {Text("Centimeter")},
                        onClick = {
                            unitToBeConvertedInto = "Centimeter"
                            oExpanded = false
                            oConversionFactor.value = 0.01
                            ConvertUnits()
                        }
                    )

                    DropdownMenuItem(
                        text = {Text("Meters")},
                        onClick = {
                            unitToBeConvertedInto = "Meters"
                            oExpanded = false
                            oConversionFactor.value = 1.00
                            ConvertUnits()

                        }
                    )

                    DropdownMenuItem(
                        text = {Text("Feet")},
                        onClick = {
                            unitToBeConvertedInto = "Feet"
                            oExpanded = false
                            oConversionFactor.value = 0.3048
                            ConvertUnits()

                        }
                    )

                    DropdownMenuItem(
                        text = {Text("Milimeters")},
                        onClick = {
                            unitToBeConvertedInto = "Milimeters"
                            oExpanded = false
                            oConversionFactor.value = 0.001
                            ConvertUnits()

                        }
                    )
                }


            }


        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Result: $outputValue $unitToBeConvertedInto",
                style = MaterialTheme.typography.headlineMedium            )

    }

}

@Preview(showBackground = true)
@Composable
fun UnitConverterPreview() {
    UnitConverter()
}