package com.qingyu.personalaios.navigation

import org.junit.Assert.assertEquals
import org.junit.Test

class PageMotionPlanTest {
    @Test fun allThreeTabsSlideInBothDirections() {
        val routes=listOf("today","diary","me")
        for(i in routes.indices) for(j in routes.indices) if(i!=j)
            assertEquals(PageMotionPlan(PageMotionAxis.HORIZONTAL,j.compareTo(i)),pageMotionPlan(routes[i],routes[j]))
    }
    @Test fun tabDirectionIsOrderedAndReversible() {
        assertEquals(PageMotionPlan(PageMotionAxis.HORIZONTAL, 1), pageMotionPlan("today", "diary"))
        assertEquals(PageMotionPlan(PageMotionAxis.HORIZONTAL, -1), pageMotionPlan("me", "today"))
    }
    @Test fun restoringMeSubpageStillUsesTabDirection() {
        assertEquals(PageMotionPlan(PageMotionAxis.HORIZONTAL, 1), pageMotionPlan("diary", "settings"))
        assertEquals(PageMotionPlan(PageMotionAxis.HORIZONTAL, -1), pageMotionPlan("glass-preview", "today"))
    }
    @Test fun settingsEnterAndBackAreOpposite() {
        assertEquals(PageMotionPlan(PageMotionAxis.CHILD, 1), pageMotionPlan("me", "settings"))
        assertEquals(PageMotionPlan(PageMotionAxis.CHILD, -1), pageMotionPlan("settings", "me"))
    }
    @Test fun nestedPreviewBackResolvesDepth() {
        assertEquals(PageMotionPlan(PageMotionAxis.CHILD, 1), pageMotionPlan("settings", "glass-preview"))
        assertEquals(PageMotionPlan(PageMotionAxis.CHILD, -1), pageMotionPlan("glass-preview", "settings"))
    }
    @Test fun repeatedOrUnknownRoutesDoNotInventDirection() {
        assertEquals(PageMotionPlan(PageMotionAxis.NONE), pageMotionPlan("me", "me"))
        assertEquals(PageMotionPlan(PageMotionAxis.NONE), pageMotionPlan(null, "today"))
        assertEquals(PageMotionPlan(PageMotionAxis.NONE), pageMotionPlan("missing", "me"))
        assertEquals(PageMotionPlan(PageMotionAxis.NONE), pageMotionPlan("calendar", "today"))
        assertEquals(PageMotionPlan(PageMotionAxis.NONE), pageMotionPlan("glass-settings", "settings"))
    }
}
