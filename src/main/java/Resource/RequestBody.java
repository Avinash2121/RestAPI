package Resource;

import pojo2.Location;
import pojo2.loc;

import java.util.ArrayList;
import java.util.List;

public class RequestBody {

    public loc Request() {
        loc l = new loc();
        l.setAccuracy(50);
        l.setName("Frontline house");
        l.setPhone_number("(+91) 983 893 3937");
        l.setAddress("29, side layout, cohen 09");
        l.setWebsite("http:/google.com");
        l.setLanguage("French-IN");
        List<String> a = new ArrayList<String>();
        a.add("shoe park");
        a.add("shop");
        l.setTypes(a);
        Location lo = new Location();
        lo.setLat(-38.383494);
        lo.setLng(33.427362);
        l.setLocation(lo);
        return l;
    }
}
