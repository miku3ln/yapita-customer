package com.yapita.designsystem
import kotlin.test.Test
import kotlin.test.assertTrue
import com.yapita.designsystem.accessibility.AppAccessibility
import com.yapita.designsystem.color.*
class BrandContrastTest {
    @Test fun brandPairs() {
        assertTrue(AppAccessibility.meetsAA(BrandColors.White, BrandColors.Blue))
        assertTrue(AppAccessibility.meetsAA(NeutralColors.N900, BrandColors.Yellow))
    }
}
