package karat;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Validates IPv4 addresses: exactly 4 dot-separated parts, all digits, no 3-digit segment
 * with a leading zero (e.g. "001"), and each part between 0 and 255. Run main to print a
 * boolean per sample address.
 */
public class R9_IPAddressValidation {

    public static void main(String[] args) {



       // String []arr={"192.168.1.100","192.168.001.999","256.168.1","192.168.1"};

        String []arr2={"192.168.1.100","192.168.001.100","999.0.1.1","","12a.123."};



        var x=validateIP(arr2);
        System.out.println(x);
    }

    public static List<Boolean> validateIP(String[] ips) {
        List<Boolean> res = new ArrayList<>();
        // null or empty array -> return an empty result list
        if (Objects.isNull(ips) || (ips.length == 0)) return res;


        for (String ip : ips) {
            // Reject null or empty strings immediately as invalid
            if ((ip == null) || ip.isEmpty()) {
                res.add(false);
                continue;
            }

            String[] ipSplitArray = ip.split("\\."); // split on the literal dot
            // A valid IPv4 address has exactly 4 parts
            if (ipSplitArray.length != 4) {
                res.add(false);
                continue;
            }



            boolean isValid = true;
            for (String seg : ipSplitArray) {
                // Each part must be all digits (rejects "12a")
                if (!seg.matches("\\d+")) {
                    isValid = false;
                    break;
                }

                // Reject 3-digit segments with a leading zero like "001"
                if (seg.length() == 3 && seg.startsWith("0")) {
                    isValid = false;
                    break;
                }

                // Each part must be within the 0-255 range
                if (Integer.parseInt(seg) < 0 || Integer.parseInt(seg) > 255) {
                    isValid = false;
                    break;
                }
            }

            res.add(isValid);
        }


        return res;

    }
}
