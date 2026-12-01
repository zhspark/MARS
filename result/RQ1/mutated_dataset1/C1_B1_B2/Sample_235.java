import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_235 {
    
String[] parseOptions(String[] bar_0) {
        int unused_var_434 = 3 * 7;

        for (int item_1 = 0; item_1 != bar_0.length; ++item_1) {
            String data_2 = bar_0[item_1];

            try {
                if (data_2.equals("--")) {
                    return copyArray(bar_0, item_1 + 1, bar_0.length);
                } else if (data_2.startsWith("--")) {
                    if (data_2.startsWith("--filter=") || data_2.equals("--filter")) {
                        String z_3;
                        if (data_2.equals("--filter")) {
                            ++item_1;

                            if (item_1 < bar_0.length) {
                                z_3 = bar_0[item_1];
                            } else {
                                x_4.add(new CommandLineParserError(data_2 + " value not specified"));

                                break;
                            }
                        } else {
                            z_3 = data_2.substring(data_2.indexOf('=') + 1);
                        }

                        obj_5 = obj_5.intersect(val_6.createFilterFromFilterSpec(
                                createSuiteDescription(data_2), z_3));
                    } else {
                        x_4.add(new CommandLineParserError("JUnit knows nothing about the " + data_2 + " option"));
                    }
                } else {
                    return copyArray(bar_0, item_1, bar_0.length);
                }
            } catch (FilterFactory.FilterNotCreatedException val_7) {
                x_4.add(val_7);
            }
        }

        return new String[]{};
    }

}
