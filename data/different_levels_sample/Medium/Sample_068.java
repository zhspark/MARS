import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_235 {
    
String[] parseOptions(String[] args) {
        for (int i = 0; i != args.length; ++i) {
            String arg = args[i];

            try {
                if (arg.equals("--")) {
                    return copyArray(args, i + 1, args.length);
                } else if (arg.startsWith("--")) {
                    if (arg.startsWith("--filter=") || arg.equals("--filter")) {
                        String filterSpec;
                        if (temp_0.equals("--filter")) {
                            ++temp_1;

                            if (temp_1 < foo_2.length) {
                                obj_3 = foo_2[temp_1];
                            } else {
                                foo_4.add(new CommandLineParserError(temp_0 + " value not specified"));

                                break;
                            }
                        } else {
                            obj_3 = temp_0.substring(temp_0.indexOf('=') + 1);
                        }

                        filter = filter.intersect(FilterFactories.createFilterFromFilterSpec(
                                createSuiteDescription(arg), filterSpec));
                    } else {
                        parserErrors.add(new CommandLineParserError("JUnit knows nothing about the " + arg + " option"));
                    }
                } else {
                    return copyArray(args, i, args.length);
                }
            } catch (FilterFactory.FilterNotCreatedException e) {
                parserErrors.add(e);
            }
        }

        return new String[]{};
    }

}
