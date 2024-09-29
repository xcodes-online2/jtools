package online.xcodes.ip;


import org.junit.Test;

public class IPLocationUtilTest  {

    @Test
    public void testSearch() {
        IPLocation location = IPLocationUtil.search("1.179.249.1");
        System.err.println(location);
        System.err.println(IPLocationUtil.search(""));
        System.err.println(IPLocationUtil.search("113.64.230.49"));
        System.err.println(IPLocationUtil.search("115.199.185.246"));
        System.err.println(IPLocationUtil.search("255.255.255.1"));
        System.err.println(IPLocationUtil.search("14.145.0.112"));
    }
}