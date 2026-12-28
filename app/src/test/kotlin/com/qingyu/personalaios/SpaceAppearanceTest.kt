package com.qingyu.personalaios

import com.qingyu.personalaios.core.theme.*
import com.qingyu.personalaios.data.local.SpaceSettings
import com.qingyu.personalaios.domain.*
import java.time.ZonedDateTime
import org.junit.Assert.*
import org.junit.Test

class SpaceAppearanceTest {
    @Test fun dayBrightensEveryWeatherWhilePreservingTheNightTheme() {
        for(weather in WeatherTheme.entries) for(hour in listOf(6,12,18,23)) {
            val now=ZonedDateTime.parse("2026-10-13T12:00:00+08:00").withHour(hour)
            val data=WeatherData("杭州",weather,"",20,20,70,"北",1,0f,now.toInstant())
            val night=SpaceState(now,WeatherState(data,WeatherSource.OPEN_METEO),
                SpaceSettings(nightMode=true),DevicePower())
            val expected=ThemeEngine.map(ThemeInput(weather,ThemeEngine.period(now),
                ThemeEngine.season(now),systemDark=true)).copy(darkBackground=true,foreground=0xFFF5F7FAL)
            assertEquals(expected,night.theme())
            val day=night.copy(settings=night.settings.copy(nightMode=false)).theme()
            assertEquals(0xFF000000L,day.foreground)
            assertFalse(day.darkBackground)
            assertEquals(expected.particles,day.particles)
            for(background in listOf(day.backgroundTop,day.backgroundBottom)) {
                val channels=listOf(16,8,0).map { ((background shr it) and 255).toInt() }
                assertTrue("Dark daytime background: $weather $hour",channels.min()>195)
            }
        }
    }

    @Test fun savedAppearanceAndBatteryReachTheThemeEngine() {
        val now=ZonedDateTime.parse("2026-10-13T12:00:00+08:00")
        val data=WeatherData("杭州",WeatherTheme.CLEAR,"",20,20,70,"北",1,0f,now.toInstant())
        val base=SpaceState(now,WeatherState(data,WeatherSource.OPEN_METEO),SpaceSettings(),DevicePower())
        val full=base.theme()
        assertTrue(full.motionEnabled)
        assertEquals(GraphicsQuality.HIGH,full.effectiveQuality)

        val reduced=base.copy(settings=base.settings.copy(reducedMotion=true,nightMode=false)).theme()
        assertFalse(reduced.motionEnabled)
        assertFalse(reduced.darkBackground)
        assertEquals(full.particles.count,reduced.particles.count)

        val low=base.copy(settings=base.settings.copy(quality=GraphicsQuality.LOW),power=DevicePower(percent=10,saving=true)).theme()
        assertEquals(GraphicsQuality.LOW,low.effectiveQuality)
        assertTrue(full.particles.count>low.particles.count)

        val saving=base.copy(power=DevicePower(percent=80,saving=true)).theme()
        val depleted=base.copy(power=DevicePower(percent=15,saving=false)).theme()
        assertEquals(GraphicsQuality.MEDIUM,saving.effectiveQuality)
        assertEquals(GraphicsQuality.MEDIUM,depleted.effectiveQuality)
        assertEquals(GraphicsQuality.HIGH,base.copy(power=DevicePower(percent=16,saving=false)).theme().effectiveQuality)

        val sunset=base.copy(settings=base.settings.copy(period=DayPeriod.SUNSET)).theme()
        val byClock=ThemeEngine.map(ThemeInput(WeatherTheme.CLEAR,DayPeriod.DAY,ThemeEngine.season(now),systemDark=true))
        val forced=ThemeEngine.map(ThemeInput(WeatherTheme.CLEAR,DayPeriod.SUNSET,ThemeEngine.season(now),systemDark=true))
        assertEquals(forced.backgroundTop,sunset.backgroundTop)
        assertNotEquals(byClock.backgroundTop,sunset.backgroundTop)
    }
}
