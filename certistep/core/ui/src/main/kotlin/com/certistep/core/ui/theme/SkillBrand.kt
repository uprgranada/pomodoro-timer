package com.certistep.core.ui.theme

import androidx.compose.ui.graphics.Color
import com.certistep.core.model.SkillType
import com.certistep.core.ui.R

/** Color + icono de marca por skill (docs/brand/brand_colors.json), para tarjetas de progreso y navegación. */
data class SkillBrandStyle(val color: Color, val iconRes: Int)

fun SkillType.brandStyle(): SkillBrandStyle = when (this) {
    SkillType.SPEAKING -> SkillBrandStyle(SpeakingColor, R.drawable.brand_icon_speaking)
    SkillType.LISTENING -> SkillBrandStyle(ListeningColor, R.drawable.brand_icon_listening)
    SkillType.READING -> SkillBrandStyle(ReadingColor, R.drawable.brand_icon_reading)
    SkillType.WRITING -> SkillBrandStyle(WritingColor, R.drawable.brand_icon_writing)
    SkillType.CORE -> SkillBrandStyle(CoreColor, R.drawable.brand_icon_core)
}
