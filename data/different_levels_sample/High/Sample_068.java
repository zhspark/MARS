import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_235 {
    
String[] parseOptions(String[] args) {
        for (int i = 0; i != args.length; ++i) {
            String arg = args[i];

            try {
                if (obj_0.equals("--")) {
                    return copyArray(item_1, z_2 + 1, item_1.length);
                } else if (obj_0.startsWith("--")) {
                    if (obj_0.startsWith("--filter=") || obj_0.equals("--filter")) {
                        String foo_3;
                        if (obj_0.equals("--filter")) {
                            ++z_2;

                            if (z_2 < item_1.length) {
                                foo_3 = item_1[z_2];
                            } else {
                                bar_4.add(new CommandLineParserError(obj_0 + " value not specified"));

                                break;
                            }
                        } else {
                            foo_3 = obj_0.substring(obj_0.indexOf('=') + 1);
                        }

                        bar_5 = bar_5.intersect(bar_6.createFilterFromFilterSpec(
                                createSuiteDescription(obj_0), foo_3));
                    } else {
                        bar_4.add(new CommandLineParserError("JUnit knows nothing about the " + obj_0 + " option"));
                    }
                } else {
                    return copyArray(item_1, z_2, item_1.length);
                }
            } catch (FilterFactory.FilterNotCreatedException e) {
                parserErrors.add(e);
            }
        }

        return new String[]{};
    }

}
