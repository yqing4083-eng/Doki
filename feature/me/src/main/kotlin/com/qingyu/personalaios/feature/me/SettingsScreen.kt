package com.qingyu.personalaios.feature.me

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qingyu.personalaios.core.ui.*
import com.qingyu.personalaios.core.glass.*

@Composable fun SettingsScreen(onBack:()->Unit) {
 Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal=AppSpacing.Page,vertical=24.dp)) {
  GlassButton(onBack,Modifier.size(AppControls.Circle).semantics { contentDescription="返回空间" },GlassGeometry.Circle) { GlassChevron() }
  Spacer(Modifier.height(24.dp));GlassText("设置",32.sp)
  Spacer(Modifier.height(40.dp));SpaceText("Doki",24.sp)
  Spacer(Modifier.height(10.dp));SpaceText("Weather · Journal · Space",14.sp,alpha=.65f)
  Spacer(Modifier.height(LocalPageBottomInset.current))
 }
}
