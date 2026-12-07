package com.trendyol.showcase.util

import android.graphics.Rect
import android.graphics.drawable.Drawable
import com.trendyol.showcase.showcase.ShowcaseModel
import com.trendyol.showcase.ui.tooltip.AbsoluteArrowPosition
import com.trendyol.showcase.ui.tooltip.ArrowPosition
import kotlin.math.pow
import kotlin.math.sqrt

internal object TooltipFieldUtil {

    fun decideArrowPosition(
        showcaseModel: ShowcaseModel,
        screenHeight: Int
    ): AbsoluteArrowPosition =
        when (showcaseModel.arrowPosition) {
            ArrowPosition.UP -> AbsoluteArrowPosition.UP
            ArrowPosition.DOWN -> AbsoluteArrowPosition.DOWN
            ArrowPosition.AUTO -> calculateArrowPosition(
                showcaseModel.verticalCenter(),
                screenHeight
            )
        }

    private fun calculateArrowPosition(
        verticalCenter: Float,
        screenHeight: Int
    ): AbsoluteArrowPosition =
        if (screenHeight / 2 > verticalCenter) {
            AbsoluteArrowPosition.UP
        } else {
            AbsoluteArrowPosition.DOWN
        }

    fun calculateRadius(rect: Rect): Float {
        val x = rect.width().toDouble() / 2
        val y = rect.height().toDouble() / 2

        return sqrt(x.pow(2) + y.pow(2)).toFloat()
    }

    fun calculateTooltipTop(
        anchorTop: Float,
        anchorBottom: Float,
        arrowPosition: AbsoluteArrowPosition,
        parentTopOnScreen: Int,
        tooltipHeight: Int
    ): Float = when (arrowPosition) {
        AbsoluteArrowPosition.UP -> anchorBottom - parentTopOnScreen
        AbsoluteArrowPosition.DOWN -> anchorTop - parentTopOnScreen - tooltipHeight
    }

    fun calculateStartMarginForArrow(arrowMargin: Int, resource: Drawable): Int {
        return arrowMargin - (resource.intrinsicWidth) / 2
    }
}
