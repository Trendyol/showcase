package com.trendyol.showcase.util

import com.trendyol.showcase.`should be`
import com.trendyol.showcase.ui.tooltip.AbsoluteArrowPosition
import org.junit.Test

class TooltipFieldUtilTest {

    @Test
    fun `down arrow keeps the tooltip above the toolbar in both navigation modes`() {
        // The taller three-button navigation bar moves the app toolbar up by 24 pixels.
        val gestureTooltipTop = TooltipFieldUtil.calculateTooltipTop(
            anchorTop = 720f,
            anchorBottom = 776f,
            arrowPosition = AbsoluteArrowPosition.DOWN,
            parentTopOnScreen = 0,
            tooltipHeight = 160
        )
        val buttonTooltipTop = TooltipFieldUtil.calculateTooltipTop(
            anchorTop = 696f,
            anchorBottom = 752f,
            arrowPosition = AbsoluteArrowPosition.DOWN,
            parentTopOnScreen = 0,
            tooltipHeight = 160
        )

        gestureTooltipTop `should be` 560f
        buttonTooltipTop `should be` 536f
    }

    @Test
    fun `down arrow accounts for an overlay that starts below the top of the screen`() {
        val tooltipTop = TooltipFieldUtil.calculateTooltipTop(
            anchorTop = 696f,
            anchorBottom = 752f,
            arrowPosition = AbsoluteArrowPosition.DOWN,
            parentTopOnScreen = 24,
            tooltipHeight = 160
        )

        tooltipTop `should be` 512f
    }

    @Test
    fun `up arrow keeps the tooltip below the anchor in an inset overlay`() {
        val tooltipTop = TooltipFieldUtil.calculateTooltipTop(
            anchorTop = 80f,
            anchorBottom = 136f,
            arrowPosition = AbsoluteArrowPosition.UP,
            parentTopOnScreen = 24,
            tooltipHeight = 160
        )

        tooltipTop `should be` 112f
    }
}
