
package kg.iuca.alternatingrowcolors

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Greeting()
                }
            }
        }
    }
}

@Composable
fun Greeting() {
    val words = listOf(
        "KOTLIN",
        "ANDROID",
        "COMPOSE",
        "STUDENT",
        "PROGRAM",
        "DEVELOPER"
    )

    var generation by remember {
        mutableIntStateOf(0)
    }

    val highlights = remember(generation) {
        words.mapIndexed { index, word ->
            if (index % 2 == 1) {
                word.indices.shuffled()
                    .take(2)
                    .toSet()
            } else {
                emptySet<Int>()
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Alternating Row Colors",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        words.forEachIndexed { rowIndex, word ->

            val isEvenRow = rowIndex % 2 == 1

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        if (isEvenRow) Color.Gray
                        else MaterialTheme.colorScheme.primary,
                        RoundedCornerShape(8.dp)
                    )
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                word.forEachIndexed { letterIndex, letter ->

                    val isHighlighted =
                        letterIndex in highlights[rowIndex]

                    val backgroundColor = when {
                        isHighlighted -> Color.Yellow
                        isEvenRow -> Color.Gray
                        else -> MaterialTheme.colorScheme.primary
                    }

                    val textColor = when {
                        isHighlighted -> Color.Black
                        isEvenRow -> Color.Black
                        else -> MaterialTheme.colorScheme.onPrimary
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .background(
                                backgroundColor,
                                RoundedCornerShape(4.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = letter.toString(),
                            color = textColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { generation++ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Randomize")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MaterialTheme {
        Greeting()
    }
}
