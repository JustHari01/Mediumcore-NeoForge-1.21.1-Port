// Ported to NeoForge 1.21.1 by JustHari01 on 2026-12-29. See NOTICE.md.
package com.github.alexmodguy.mediumcore.client;

import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;

public class ClientMediumcoreUtil {

    public static WorldCreationUiState.SelectedGameMode getMediumcoreGameMode(){
        return WorldCreationUiState.SelectedGameMode.valueOf("MEDIUMCORE");
    }
}
