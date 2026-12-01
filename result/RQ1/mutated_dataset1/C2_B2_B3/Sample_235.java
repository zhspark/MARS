import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_235 {
    
String[] parseOptions(String[] temp_0) {
        for (int bar_1 = 0; bar_1 != temp_0.length; ++bar_1) {
            String temp_2 = temp_0[bar_1];

            try {
                if (temp_2.equals("--")) {
                    return copyArray(temp_0, bar_1 + 1, temp_0.length);
                } else if (temp_2.startsWith("--")) {
                    if (temp_2.startsWith("--filter=") || temp_2.equals("--filter")) {
                        String x_3;
                        if (temp_2.equals("--filter")) {
                            ++bar_1;

                            if (bar_1 < temp_0.length) {
                                if (true) {
    x_3 = temp_0[bar_1];
}
                            } else {
                                data_4.add(new CommandLineParserError(temp_2 + " value not specified"));

                                break;
                            }
                        } else {
                            x_3 = temp_2.substring(temp_2.indexOf('=') + 1);
                        }

                        z_5 = z_5.intersect(obj_6.createFilterFromFilterSpec(
                                createSuiteDescription(temp_2), x_3));
                    } else {
                        data_4.add(new CommandLineParserError("JUnit knows nothing about the " + temp_2 + " option"));
                    }
                } else {
                    return copyArray(temp_0, bar_1, temp_0.length);
                }
            } catch (FilterFactory.FilterNotCreatedException y_7) {
                data_4.add(y_7);
            }
        }

        return new String[]{};
    }

}
