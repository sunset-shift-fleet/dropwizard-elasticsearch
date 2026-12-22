package io.dropwizard.elasticsearch.util;

import com.google.common.net.HostAndPort;
import org.elasticsearch.common.transport.InetSocketTransportAddress;
import org.elasticsearch.common.transport.TransportAddress;
import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.assertEquals;

/**
 * Characterization tests for {@link TransportAddressHelper} using IP literals (no DNS).
 */
public class TransportAddressHelperCharacterizationTest {
    @Test
    public void ipLiteralWithPort() {
        InetSocketTransportAddress a = (InetSocketTransportAddress)
                TransportAddressHelper.fromHostAndPort(HostAndPort.fromParts("127.0.0.1", 9400));
        assertEquals("127.0.0.1", a.address().getAddress().getHostAddress());
        assertEquals(9400, a.address().getPort());
    }

    @Test
    public void ipLiteralDefaultsPort() {
        InetSocketTransportAddress a = (InetSocketTransportAddress)
                TransportAddressHelper.fromHostAndPort(HostAndPort.fromString("127.0.0.1"));
        assertEquals(9300, a.address().getPort());
    }

    @Test
    public void listPreservesOrder() {
        TransportAddress[] r = TransportAddressHelper.fromHostAndPorts(Arrays.asList(
                HostAndPort.fromParts("127.0.0.1", 1), HostAndPort.fromParts("127.0.0.2", 2)));
        assertEquals(2, r.length);
        assertEquals(1, ((InetSocketTransportAddress) r[0]).address().getPort());
        assertEquals("127.0.0.2", ((InetSocketTransportAddress) r[1]).address().getAddress().getHostAddress());
    }
}
