package io.dropwizard.elasticsearch.health;

import com.google.common.collect.ImmutableList;
import org.elasticsearch.client.Client;
import org.junit.Test;

import java.util.List;

import static org.mockito.Mockito.mock;

/**
 * Characterization tests for the constructor behaviour of the Elasticsearch health checks.
 */
public class EsHealthChecksCharacterizationTest {

    @Test
    public void clusterCheckAcceptsFailOnYellowFlag() {
        new EsClusterHealthCheck(mock(Client.class), true);
        new EsClusterHealthCheck(mock(Client.class), false);
    }

    @Test(expected = NullPointerException.class)
    public void clusterCheckWithNullClientAndFlagFails() {
        new EsClusterHealthCheck(null, true);
    }

    @Test
    public void indexExistsAcceptsSingleIndexAndList() {
        new EsIndexExistsHealthCheck(mock(Client.class), "idx");
        new EsIndexExistsHealthCheck(mock(Client.class), ImmutableList.of("a", "b"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void indexExistsEmptyListFails() {
        new EsIndexExistsHealthCheck(mock(Client.class), ImmutableList.<String>of());
    }

    @Test(expected = NullPointerException.class)
    public void indexExistsNullClientFails() {
        new EsIndexExistsHealthCheck(null, "idx");
    }

    @Test(expected = NullPointerException.class)
    public void indexExistsNullListFails() {
        new EsIndexExistsHealthCheck(mock(Client.class), (List<String>) null);
    }

    @Test
    public void docsAcceptsAllConstructorForms() {
        new EsIndexDocsHealthCheck(mock(Client.class), "a");
        new EsIndexDocsHealthCheck(mock(Client.class), "a", 5L);
        new EsIndexDocsHealthCheck(mock(Client.class), ImmutableList.of("a", "b"));
        new EsIndexDocsHealthCheck(mock(Client.class), ImmutableList.of("a"), 2L);
    }

    @Test(expected = IllegalArgumentException.class)
    public void docsZeroThresholdFails() {
        new EsIndexDocsHealthCheck(mock(Client.class), "a", 0L);
    }

    @Test(expected = IllegalArgumentException.class)
    public void docsNegativeThresholdFails() {
        new EsIndexDocsHealthCheck(mock(Client.class), "a", -1L);
    }

    @Test(expected = IllegalArgumentException.class)
    public void docsEmptyIndicesFails() {
        new EsIndexDocsHealthCheck(mock(Client.class), ImmutableList.<String>of());
    }

    @Test(expected = NullPointerException.class)
    public void docsNullClientFails() {
        new EsIndexDocsHealthCheck(null, "a");
    }
}
