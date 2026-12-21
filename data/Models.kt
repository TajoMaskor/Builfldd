package com.astra.chat.data

import androidx.compose.ui.graphics.Color
import com.astra.chat.ui.theme.*

enum class ModelTier(val label: String) {
    INSTANT("Instant"),
    THINKING("Thinking"),
    PRO("Pro")
}

data class ChatModel(
    val id: String,
    val name: String,
    val subtitle: String,
    val tier: ModelTier,
    val accent: Color,
    val badge: String? = null,
    val contextWindow: String,
    val speed: String
) {
    val gradient: List<Color> get() = listOf(accent, accent.copy(alpha = 0.55f))
}

object Models {
    val all = listOf(
        ChatModel(
            id = "astra_6_4",
            name = "GPT Astra 6.4",
            subtitle = "Флагманская модель с максимальным推理",
            tier = ModelTier.PRO,
            accent = AstraViolet,
            badge = "TOP",
            contextWindow = "512K",
            speed = "★★☆☆"
        ),
        ChatModel(
            id = "astra_6_4_mini",
            name = "GPT Astra 6.4 mini",
            subtitle = "Быстрые ответы для повседневных задач",
            tier = ModelTier.INSTANT,
            accent = AstraCyan,
            contextWindow = "256K",
            speed = "★★★★★"
        ),
        ChatModel(
            id = "astra_6_3_think",
            name = "GPT Astra 6.3 Thinking",
            subtitle = "Глубокий разбор: код, математика, логика",
            tier = ModelTier.THINKING,
            accent = AstraPink,
            contextWindow = "384K",
            speed = "★★★☆☆"
        ),
        ChatModel(
            id = "astra_6_2_lite",
            name = "GPT Astra 6.2 Lite",
            subtitle = "Экономичный режим, минимальное потребление",
            tier = ModelTier.INSTANT,
            accent = AstraGreen,
            contextWindow = "128K",
            speed = "★★★★★"
        ),
        ChatModel(
            id = "astra_code",
            name = "Astra Code",
            subtitle = "Специализация: ревью, рефакторинг, дебаг",
            tier = ModelTier.THINKING,
            accent = AstraAmber,
            badge = "DEV",
            contextWindow = "256K",
            speed = "★★★★☆"
        )
    )

    fun byId(id: String): ChatModel = all.firstOrNull { it.id == id } ?: all.first()
}

enum class MessageRole { USER, ASSISTANT }

data class Message(
    val id: String,
    val role: MessageRole,
    val text: String,
    val modelName: String? = null,
    val thinkingMs: Long = 0,
    val isStreaming: Boolean = false
)
