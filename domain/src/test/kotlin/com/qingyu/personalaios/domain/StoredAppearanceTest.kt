package com.qingyu.personalaios.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class StoredAppearanceTest {
    @Test fun qualityAndPeriodIgnoreMissingOrUnknownNames() {
        assertEquals(GraphicsQuality.HIGH, GraphicsQuality.fromStored(null))
        assertEquals(GraphicsQuality.HIGH, GraphicsQuality.fromStored(""))
        assertEquals(GraphicsQuality.HIGH, GraphicsQuality.fromStored("ULTRA"))
        assertEquals(GraphicsQuality.LOW, GraphicsQuality.fromStored("LOW"))
        assertEquals(GraphicsQuality.MEDIUM, GraphicsQuality.fromStored("MEDIUM"))
        assertNull(DayPeriod.fromStored(null))
        assertNull(DayPeriod.fromStored("NOON"))
        assertEquals(DayPeriod.SUNSET, DayPeriod.fromStored("SUNSET"))
        assertEquals(DayPeriod.NIGHT, DayPeriod.fromStored(DayPeriod.NIGHT.name))
    }
}
