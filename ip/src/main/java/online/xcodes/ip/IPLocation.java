package online.xcodes.ip;

import lombok.Data;

@Data
public class IPLocation {
    private String country;
    private String area;
    private String isp;
    private String province;
    private String city;
}
