package com.example.basic_calculator_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.basic_calculator_app.ui.theme.Basic_Calculator_AppTheme
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContent {
//            Basic_Calculator_AppTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
//        }
//    }
//}

class MainActivity : AppCompatActivity() {

    private lateinit var tvDisplay: TextView
    private var num1 = 0.0
    private var num2 = 0.0
    private var operation = ""
    private var newOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvDisplay = findViewById(R.id.tvDisplay)

        // Number buttons
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot
        )

        numberButtons.forEach { id ->
            findViewById<Button>(id).setOnClickListener { appendNumber((it as Button).text.toString()) }
        }

        // Operation buttons
        findViewById<Button>(R.id.btnAdd).setOnClickListener { setOperation("+") }
        findViewById<Button>(R.id.btnSubtract).setOnClickListener { setOperation("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { setOperation("×") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { setOperation("÷") }

        // Equals
        findViewById<Button>(R.id.btnEquals).setOnClickListener { calculateResult() }

        // Clear
        findViewById<Button>(R.id.btnClear).setOnClickListener { clearAll() }
    }

    private fun appendNumber(value: String) {
        if (newOperation) {
            tvDisplay.text = ""
            newOperation = false
        }

        // Prevent multiple dots
        if (value == "." && tvDisplay.text.contains(".")) return

        tvDisplay.append(value)
    }

    private fun setOperation(op: String) {
        if (tvDisplay.text.isNotEmpty()) {
            num1 = tvDisplay.text.toString().toDouble()
            operation = op
            newOperation = true
        }
    }

    private fun calculateResult() {
        if (tvDisplay.text.isEmpty() || operation.isEmpty()) return

        num2 = tvDisplay.text.toString().toDouble()

        val result = when (operation) {
            "+" -> num1 + num2
            "-" -> num1 - num2
            "×" -> num1 * num2
            "÷" -> {
                if (num2 == 0.0) {
                    tvDisplay.text = "Error: ÷ by 0"
                    newOperation = true
                    operation = ""
                    return
                }
                num1 / num2
            }
            else -> 0.0
        }

        // Format nicely (remove .0 if integer)
        tvDisplay.text = if (result % 1 == 0.0) result.toLong().toString() else result.toString()
        newOperation = true
        operation = ""
    }

    private fun clearAll() {
        tvDisplay.text = "0"
        num1 = 0.0
        num2 = 0.0
        operation = ""
        newOperation = true
    }
}

//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    Basic_Calculator_AppTheme {
//        Greeting("Android")
//    }
//}