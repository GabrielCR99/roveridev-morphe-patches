/*
 * Copyright © 2026 roveridev
 * SPDX-License-Identifier: GPL-3.0-only
 */
package app.roveridev.patches.shopee.layout.popups

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.patch.patch
import app.roveridev.patches.shared.Constants.SHOPEE_BR
import app.roveridev.patches.shopee.ShopeeAttachBaseContextFingerprint
import app.roveridev.patches.shopee.misc.network.networkHookPatch

/**
 * The Home screen method that opens the campaign popup over the feed: it adds a full-screen layer
 * with the popup, built by Shopee's DRE engine (page "popup" of the "homepageBanners" bundle)
 * or, on older configurations, by the React Native module "HOME_POPUP".
 */
internal object HomePopupFingerprint : Fingerprint(
    definingClass = "Lcom/shopee/app/ui/home/native_home/NativeHomeView;",
    returnType = "V",
    parameters = listOf(),
    strings = listOf("HOME_POPUP", "homepageBanners", "popup"),
)

@Suppress("unused")
val removePromotionalPopupsPatch = patch(
    name = "Remove promotional popups",
    description = "Stops the campaign popup that opens over the Home screen, " +
        "and hides the promotional banner strip under Home's shortcuts.",
) {
    compatibleWith(SHOPEE_BR)

    dependsOn(networkHookPatch)

    execute {
        HomePopupFingerprint.method.addInstruction(0, "return-void")

        ShopeeAttachBaseContextFingerprint.method.addInstruction(
            0,
            "invoke-static { }, Lapp/roveridev/extension/shopee/popups/PromotionalBanners;->register()V",
        )
    }
}
