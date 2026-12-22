package io.dropwizard.elasticsearch.managed;

import io.dropwizard.elasticsearch.config.EsConfiguration;
import org.elasticsearch.client.Client;
import org.elasticsearch.node.Node;
import org.junit.Test;

import static org.junit.Assert.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Characterization tests for {@link ManagedEsClient} lifecycle using mocks.
 */
public class ManagedEsClientCharacterizationTest {
    @Test
    public void clientConstructorExposesClientAndStartDoesNotClose() throws Exception {
        Client client = mock(Client.class);
        ManagedEsClient m = new ManagedEsClient(client);
        assertSame(client, m.getClient());
        m.start();
        verify(client, never()).close();
    }

    @Test
    public void startStartsNode() throws Exception {
        Node node = mock(Node.class);
        Client client = mock(Client.class);
        when(node.client()).thenReturn(client);
        ManagedEsClient m = new ManagedEsClient(node);
        assertSame(client, m.getClient());
        m.start();
        verify(node).start();
    }

    @Test
    public void stopClosesClientAndOpenNode() throws Exception {
        Node node = mock(Node.class);
        Client client = mock(Client.class);
        when(node.client()).thenReturn(client);
        when(node.isClosed()).thenReturn(false);
        new ManagedEsClient(node).stop();
        verify(client).close();
        verify(node).close();
    }

    @Test
    public void stopDoesNotCloseAlreadyClosedNode() throws Exception {
        Node node = mock(Node.class);
        Client client = mock(Client.class);
        when(node.client()).thenReturn(client);
        when(node.isClosed()).thenReturn(true);
        new ManagedEsClient(node).stop();
        verify(client).close();
        verify(node, never()).close();
    }

    @Test(expected = NullPointerException.class)
    public void nullNodeFails() {
        new ManagedEsClient((Node) null);
    }

    @Test(expected = NullPointerException.class)
    public void nullClientFails() {
        new ManagedEsClient((Client) null);
    }

    @Test(expected = NullPointerException.class)
    public void nullConfigFails() {
        new ManagedEsClient((EsConfiguration) null);
    }
}
