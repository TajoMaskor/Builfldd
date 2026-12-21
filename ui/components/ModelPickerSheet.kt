package com.astra.chat.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.astra.chat.data.ChatModel
import com.astra.chat.data.Models
import com.astra.chat.data.ModelTier
import com.astra.chat.ui.theme.*

@Composable
fun ModelPickerSheet(
    selected: ChatModel,
    onSelect: (ChatModel) -> Unit,
    onDismiss: () -> Unit
) {
    Box(
        Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.55f))
            .clickable(onClick = onDismiss)
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 8.dp)
                .clip(RoundedCornerShape(30.dp))
                .background(AstraBgElevated.copy(alpha = 0.97f))
                .border(0.8.dp, AstraStroke, RoundedCornerShape(30.dp))
                .clickable(enabled = false) {}
        ) {
            // «Ручка» как в iOS
            Box(
                Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp, bottom = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    Modifier
                        .size(width = 38.dp, height = 5.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.22f))
                )
            }

            Row(
                Modifier.padding(start = 22.dp, end = 22.dp, top = 4.dp, bottom = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Выбор модели", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Spacer(Modifier.weight(1f))
                Text(
                    "БЕСПЛАТНО",
                    style = MaterialTheme.typography.labelSmall,
                    color = AstraGreen,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(AstraGreen.copy(alpha = 0.14f))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            LazyColumn(
                modifier = Modifier.heightIn(max = 460.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                itemsIndexed(Models.all) { index, model ->
                    ModelRow(
                        model = model,
                        isSelected = model.id == selected.id,
                        index = index
                    ) { onSelect(model) }
                }
            }

            Spacer(Modifier.height(10.dp))
        }
    }
}

@Composable
private fun ModelRow(
    model: ChatModel,
    isSelected: Boolean,
    index: Int,
    onClick: () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1f else 0.98f,
        animationSpec = spring(dampingRatio = 0.7f, stiffness = 500f),
        label = "rowScale"
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale)
            .clip(RoundedCornerShape(18.dp))
            .background(
                if (isSelected) model.accent.copy(alpha = 0.13f) else Color.Transparent
            )
            .border(
                width = if (isSelected) 1.dp else 0.dp,
                color = if (isSelected) model.accent.copy(alpha = 0.45f) else Color.Transparent,
                shape = RoundedCornerShape(18.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Иконка модели
        Box(
            Modifier
                .size(38.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Brush.linearGradient(model.gradient)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                model.name.substringAfter("GPT ").take(1).ifBlank { "A" },
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    model.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                    fontWeight = FontWeight.SemiBold
                )
                model.badge?.let {
                    Spacer(Modifier.width(6.dp))
                    Text(
                        it,
                        style = MaterialTheme.typography.labelSmall,
                        color = model.accent,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(model.accent.copy(alpha = 0.16f))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
            Spacer(Modifier.height(2.dp))
            Text(
                model.subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
                maxLines = 2
            )
            Spacer(Modifier.height(6.dp))
            Row {
                MetaChip(tierLabel(model.tier), model.accent)
                Spacer(Modifier.width(6.dp))
                MetaChip("Ctx ${model.contextWindow}", TextTertiary)
                Spacer(Modifier.width(6.dp))
                MetaChip(model.speed, TextTertiary)
            }
        }

        if (isSelected) {
            Icon(
                Icons.Rounded.Check,
                contentDescription = null,
                tint = model.accent,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

private fun tierLabel(tier: ModelTier) = when (tier) {
    ModelTier.INSTANT -> "Instant"
    ModelTier.THINKING -> "Thinking"
    ModelTier.PRO -> "Pro"
}

@Composable
private fun MetaChip(text: String, color: Color) {
    Text(
        text,
        style = MaterialTheme.typography.labelSmall,
        color = color,
        modifier = Modifier
            .clip(CircleShape)
            .background(color.copy(alpha = 0.10f))
            .padding(horizontal = 7.dp, vertical = 3.dp)
    )
}
