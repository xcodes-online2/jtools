package online.xcodes.ip;


import org.junit.Test;

import java.util.Arrays;
import java.util.HashSet;

import static online.xcodes.ip.IPV4Util.isInRange;
import static online.xcodes.ip.IPV4Util.isWhiteIp;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class IPV4UtilTest {
    @Test
    public void testIsWhiteIp() {
        assertTrue( isWhiteIp("127.0.0.1", new HashSet<>(Arrays.asList("*"))));
        assertTrue(isWhiteIp("abc", new HashSet<>(Arrays.asList("*"))));
        assertFalse(isWhiteIp("127.0.0.1", new HashSet<>(Arrays.asList())));
        assertTrue(isWhiteIp("127.0.0.1", new HashSet<>(Arrays.asList("*","192.168.1.64/28"))));
        assertTrue(isWhiteIp("61.191.176.208", new HashSet<>(Arrays.asList("127.0.0.1","61.191.176.210/28"))));
        assertTrue(isWhiteIp("61.191.176.223", new HashSet<>(Arrays.asList("127.0.0.1","61.191.176.210/28"))));
        assertFalse(isWhiteIp("61.191.176.207", new HashSet<>(Arrays.asList("127.0.0.1","61.191.176.210/28"))));
        assertFalse(isWhiteIp("61.191.176.224", new HashSet<>(Arrays.asList("127.0.0.1","61.191.176.210/28"))));
        assertFalse(isWhiteIp("abc", new HashSet<>(Arrays.asList("127.0.0.1","61.191.176.210/28"))));
        assertFalse(isWhiteIp("61.191.176.", new HashSet<>(Arrays.asList("127.0.0.1","61.191.176.210/28"))));
        assertFalse(isWhiteIp("61", new HashSet<>(Arrays.asList("127.0.0.1","61.191.176.210/28"))));
        assertTrue(isWhiteIp("61", new HashSet<>(Arrays.asList("*","61.191.176.210/28"))));
    }

    @Test
    public void testIsInRange(){
        assertFalse(isInRange("192.168.1.127", "abc"));
        assertFalse(isInRange("abc", "defg"));
        assertFalse(isInRange(null, "dddd"));

        assertTrue(isInRange("abc","abc"));

        assertTrue(isInRange(null,null));
        assertFalse(isInRange("192.168.1", "192.168.1.64/28"));

        assertFalse(isInRange("192.168.1.127", "192.168.1.64/28"));
        assertTrue(isInRange("192.168.1.2", "192.168.0.0/23"));
        assertTrue(isInRange("192.168.0.1", "192.168.0.0/24"));
        assertTrue(isInRange("192.168.0.0", "192.168.0.0/32"));

        assertFalse(isInRange("192.168.0.0", "61.191.176.210/28"));
        assertFalse(isInRange("192.168.0.0", "58.243.115.226/28"));
        assertFalse(isInRange("192.168.0.0", "222.222.59.247/28"));
        assertFalse(isInRange("192.168.0.0", "27.185.17.114/28"));
        assertFalse(isInRange("192.168.0.0", "121.28.41.90"));
        assertFalse(isInRange("192.168.0.0", "112.26.45.221"));
        assertFalse(isInRange("192.168.0.0", "112.26.45.221"));
        assertFalse(isInRange("192.168.0.0", "27.128.181.40"));
        assertFalse(isInRange("192.168.0.0", "222.222.39.106"));

        assertTrue(isInRange("222.222.39.106", "222.222.39.106"));

        //61.191.176.210/28   210二进制为11010010 ,范围为[1101 0000 ~ 1101 1111]即[208~223]
        assertTrue(isInRange("61.191.176.210", "61.191.176.210/28"));
        assertTrue(isInRange("61.191.176.208", "61.191.176.210/28"));
        assertTrue(isInRange("61.191.176.223", "61.191.176.210/28"));
        assertFalse(isInRange("61.191.176.224", "61.191.176.210/28"));
    }
}