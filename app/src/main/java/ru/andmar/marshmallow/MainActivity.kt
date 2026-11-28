package ru.andmar.marshmallow

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import ru.andmar.marshmallow.ui.theme.MarshmallowTheme
import java.util.UUID

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MarshmallowTheme {
                MarshmallowApp()
            }
        }
    }
}

/*
private val supabaseClient = createSupabaseClient(
    supabaseUrl = "https://caymqhelzqeowcvxnmbe.supabase.co", // Замените на ваш URL
    supabaseKey = "sb_publishable_PbOLJ-IZjW2RMV4z2JMbEg_ftA42381"                 // Замените на ваш ключ
) {
    install(Postgrest) // Подключаем модуль работы с базой данных
}

private suspend fun testSupabaseOperations() {
    val testTag = "SupabaseTest"
    val uniqueId = UUID.randomUUID().toString() // Генерируем случайный ID

    try {
        Log.d(testTag, "--- Начало теста ---")

        // 3. ТЕСТ ЗАПИСИ (Insert)
        val newNote = Test(
            id = uniqueId,
            title = "Тестовая заметка",
            content = "Привет из MainActivity!"
        )

        // "notes" — это название таблицы в Supabase
        supabaseClient.postgrest["notes"].insert(newNote)
        Log.d(testTag, "Успешно записано в базу заметку с ID: $uniqueId")

        // 4. ТЕСТ СЧИТЫВАНИЯ (Select)
        // Запрашиваем все данные из таблицы "notes" и автоматически парсим в List<TestNoteDto>
        val notesList = supabaseClient.postgrest["notes"]
            .select()
            .decodeList<Test>()

        Log.d(testTag, "Успешно считано ${notesList.size} заметок из базы:")
        notesList.forEach { note ->
            Log.d(testTag, "-> ID: ${note.id}, Заголовок: ${note.title}, Текст: ${note.content}")
        }

        Log.d(testTag, "--- Тест завершен успешно ---")

    } catch (e: Exception) {
        Log.e(testTag, "Ошибка во время работы с Supabase: ${e.localizedMessage}", e)
    }
}

@Serializable
data class Test(
    val id: String,
    val title: String,
    val content: String
)


 */