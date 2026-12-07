package com.trendyol.showcase.util

import android.content.ContextWrapper
import android.graphics.Rect
import android.view.View
import com.trendyol.showcase.ui.showcase.ShowcaseActivity

internal fun View.getShowcaseBounds(rootLocation: IntArray): Rect = Rect().also { bounds ->
    getGlobalVisibleRect(bounds)
    if (!bounds.isEmpty) {
        // Keep horizontal placement unchanged; use screen Y across the two windows.
        rootView.getLocationOnScreen(rootLocation)
        bounds.offset(0, rootLocation[1])
    }
}

/**
 *
 * @see <a>https://stackoverflow.com/a/4744499</a>
 */
internal fun View.isNavigationBarVisible(): Boolean {
    val identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android")
    return identifier > 0 && resources.getBoolean(identifier)
}

internal fun View.getShowcaseActivity(): ShowcaseActivity? {
    var mContext = context
    while (mContext is ContextWrapper) {
        if (mContext is ShowcaseActivity) {
            return mContext
        }
        mContext = (context as ContextWrapper).baseContext
    }
    return null
}
