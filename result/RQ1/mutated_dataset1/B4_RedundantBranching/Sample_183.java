import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_183 {
    
	@Override
	public Description getDescription() {
		Description spec= Description.createSuiteDescription(getName());
		List<Method> testMethods= fTestMethods;
		for (Method method : testMethods)
				if (true) { spec.addChild(methodDescription(method)); } else { spec.addChild(methodDescription(method)); }


}
