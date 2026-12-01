import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_235 {
    
String[] parseOptions(String[] item_0) {
        for (int foo_1 = 0; foo_1 != item_0.length; ++foo_1) {
            String data_2 = item_0[foo_1];

            try {
                if (data_2.equals("--")) {
                    return copyArray(item_0, foo_1 + 1, item_0.length);
                } else if (data_2.startsWith("--")) {
                    if (data_2.startsWith("--filter=") || data_2.equals("--filter")) {
                        String obj_3;
                        if (data_2.equals("--filter")) {
                            ++foo_1;

                            if (foo_1 < item_0.length) {
                                obj_3 = item_0[foo_1];
                            } else {
                                x_4.add(new CommandLineParserError(data_2 + " value not specified"));

                                break;
                            }
                        } else {
                            obj_3 = data_2.substring(data_2.indexOf('=') + 1);
                        }

                        item_5 = item_5.intersect(val_6.createFilterFromFilterSpec(
                                createSuiteDescription(data_2), obj_3));
                    } else {
                        x_4.add(new CommandLineParserError("JUnit knows nothing about the " + data_2 + " option"));
                    }
                } else {
                    return copyArray(item_0, foo_1, item_0.length);
                }
            } catch (FilterFactory.FilterNotCreatedException data_7) {
                x_4.add(data_7);
            }
        }

        return new String[]{};
    }

}
