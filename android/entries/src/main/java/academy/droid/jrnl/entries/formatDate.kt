package academy.droid.jrnl.entries

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import java.text.SimpleDateFormat
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun formatDate(createdAt: String?): String? {
    if (createdAt.isNullOrEmpty()) return null

    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        formatDateModern(createdAt)
    } else {
        formatDateLegacy(createdAt)
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
private fun formatDateModern(createdAt: String): String? {
    val dateParser = remember {
        DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'")
    }
    val dateFormatter = remember {
        DateTimeFormatter.ofPattern("MMMM dd, yyyy")
    }

    return try {
        val parsedDate = LocalDateTime.parse(createdAt, dateParser)
        dateFormatter.format(parsedDate)
    } catch (_: Exception) {
        createdAt
    }
}

@Composable
private fun formatDateLegacy(createdAt: String): String? {
    val inputFormat = remember {
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault())
    }
    val outputFormat = remember {
        SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault())
    }

    return try {
        val parsedDate = inputFormat.parse(createdAt)
        parsedDate?.let { outputFormat.format(it) }
    } catch (_: Exception) {
        createdAt
    }
}

@Preview(showBackground = true)
@Composable
private fun FormatDatePreview() {
    val formattedDate = formatDate("2024-01-15T10:30:00Z")
    Text(text = formattedDate ?: "Invalid date")
}