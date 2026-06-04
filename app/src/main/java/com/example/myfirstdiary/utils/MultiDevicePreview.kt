package com.example.myfirstdiary.utils

import androidx.compose.ui.tooling.preview.Preview
import android.content.res.Configuration


// 🔹 Small Phones
@Preview(name = "Small - Portrait", device = "spec:width=320dp,height=640dp", showBackground = true)
@Preview(name = "Small - Landscape", device = "spec:width=640dp,height=320dp", showBackground = true)

// 🔹 Normal Phones
@Preview(name = "Normal - Portrait", device = "spec:width=411dp,height=891dp", showBackground = true)
@Preview(name = "Normal - Landscape", device = "spec:width=891dp,height=411dp", showBackground = true)

// 🔹 Large Phones
@Preview(name = "Large - Portrait", device = "spec:width=480dp,height=960dp", showBackground = true)
@Preview(name = "Large - Landscape", device = "spec:width=960dp,height=480dp", showBackground = true)

// 🔹 Extra Large Phone (Phablet)
@Preview(name = "XL Phone - Portrait", device = "spec:width=600dp,height=1024dp", showBackground = true)
@Preview(name = "XL Phone - Landscape", device = "spec:width=1024dp,height=600dp", showBackground = true)

// 🔹 Tablet
@Preview(name = "Tablet - Portrait", device = "spec:width=800dp,height=1280dp", showBackground = true)
@Preview(name = "Tablet - Landscape", device = "spec:width=1280dp,height=800dp", showBackground = true)

// 🔹 Large Tablet
@Preview(name = "Large Tablet - Portrait", device = "spec:width=1024dp,height=1366dp", showBackground = true)
@Preview(name = "Large Tablet - Landscape", device = "spec:width=1366dp,height=1024dp", showBackground = true)

// 🔹 Foldable Devices
@Preview(name = "Foldable - Portrait", device = "spec:width=673dp,height=841dp", showBackground = true)
@Preview(name = "Foldable - Landscape", device = "spec:width=841dp,height=673dp", showBackground = true)

// 🔹 Desktop / ChromeOS
@Preview(name = "Desktop", device = "spec:width=1280dp,height=900dp", showBackground = true)

// 🔹 Dark Mode
@Preview(name = "Dark Mode", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)

// 🔹 Large Font
@Preview(name = "Large Font", fontScale = 1.5f, showBackground = true)

// 🔹 Extra Large Font (Accessibility)
@Preview(name = "Extra Large Font", fontScale = 2.0f, showBackground = true)

annotation class MultiDevicePreview