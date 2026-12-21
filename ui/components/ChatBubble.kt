package com.astra.chat.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.ThumbUp
import androidx.compose.material.icons.rounded.ThumbDown
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.astra.chat.data.Message
import com.astra.chat.data.MessageRole
import com.astra.chat.ui.theme.*

@Composable
fun MessageBubble(
    message: Message,
    accent: Color,
    modifier: Modifier = Modifier
) {
    val isUser = message.role == MessageRole.USER
    val appear by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(320, easing = FastOutSlowInEasing),
        label = "bubbleIn"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .scale(0.96f + 0.04f * appear)
            .alpha(appear),
        horizontalAlignment = if (isUser) Alignment.End else Alignment.Start
    ) {
        if (!isUser) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(start = 4.dp, bottom = 6.dp)
            ) {
                NeuralOrb(size = 16.dp, primary = accent, secondary = AstraCyan)
                Spacer(Modifier.width(6.dp))
                Text(
                    text = message.modelName ?: "Astra",
                    style = MaterialTheme.typography.labelMedium,
                    color = TextSecondary,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Box(
            modifier = Modifier
                .widthIn(max = 320.dp)
                .then(
                    if (isUser)
                        Modifier.background(
                            Brush.linearGradient(listOf(accent, accent.copy(alpha = 0.75f))),
                            RoundedCornerShape(22.dp, 22.dp, 6.dp, 22.dp)
                        )
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                    else
                        Modifier
                            .background(AstraSurface.copy(alpha = 0.82f), RoundedCornerShape(22.dp, 22.dp, 22.dp, 6.dp))
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                )
        ) {
            Text(
                text = message.text,
                style = MaterialTheme.typography.bodyLarge,
                color = if (isUser) Color.White else TextPrimary
            )
        }

        if (!isUser && !message.isStreaming) {
            Row(
                modifier = Modifier.padding(start = 6.dp, top = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {}, modifier = Modifier.size(30.dp)) {
                    Icon(Icons.Rounded.ContentCopy, "Копировать", tint = TextTertiary, modifier = Modifier.size(15.dp))
                }
                IconButton(onClick = {}, modifier = Modifier.size(30.dp)) {
                    Icon(Icons.Rounded.Refresh, "Заново", tint = TextTertiary, modifier = Modifier.size(15.dp))
                }
                IconButton(onClick = {}, modifier = Modifier.size(30.dp)) {
                    Icon(Icons.Rounded.ThumbUp, "Нравится", tint = TextTertiary, modifier = Modifier.size(15.dp))
                }
                IconButton(onClick = {}, modifier = Modifier.size(30.dp)) {
                    Icon(Icons.Rounded.ThumbDown, "Не нравится", tint = TextTertiary, modifier = Modifier.size(15.dp))
                }
            }
        }
    }
}
