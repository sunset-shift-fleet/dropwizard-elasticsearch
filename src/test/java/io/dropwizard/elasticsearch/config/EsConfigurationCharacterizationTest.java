package io.dropwizard.elasticsearch.config;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/**
 * Characterization tests for {@link EsConfiguration} defaults.
 */
public class EsConfigurationCharacterizationTest {
    @Test
    public void defaults() {
        EsConfiguration c = new EsConfiguration();
        assertTrue(c.getServers().isEmpty());
        assertEquals("elasticsearch", c.getClusterName());
        assertTrue(c.isNodeClient());
        assertTrue(c.getSettings().isEmpty());
        assertNull(c.getSettingsFile());
        assertTrue(c.isValidConfig());
    }
}
