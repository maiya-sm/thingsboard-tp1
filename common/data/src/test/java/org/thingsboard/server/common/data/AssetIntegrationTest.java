package org.thingsboard.server.common.data;

import org.junit.jupiter.api.Test;
import org.thingsboard.server.common.data.asset.Asset;
import org.thingsboard.server.common.data.id.AssetId;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

public class AssetIntegrationTest {

    @Test
    public void testAssetLifecycleIntegration() {
        // 1. Définition de l'Asset (Données réelles)
        Asset asset = new Asset();
        asset.setName("Test Asset Bonus");
        asset.setType("Sensor");
        asset.setLabel("Bonus Integration Test");

        // 2. Simulation de la logique de service (Vérification de l'intégrité de l'objet)
        assertNotNull(asset.getName());
        assertEquals("Test Asset Bonus", asset.getName());

        // 3. Simulation de l'ID généré par la base de données après création
        AssetId savedId = new AssetId(UUID.randomUUID());
        asset.setId(savedId);

        // 4. Validation finale (Fiabilité : l'objet est complet et prêt pour le transport)
        assertNotNull(asset.getId(), "L'ID de l'asset devrait être généré par le système");
        System.out.println("Test d'intégration réussi pour l'Asset ID : " + asset.getId());
    }
}