import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_188 {   
       
	@Override   
	public void run(RunNotifier notifier) {   
		TestResult result= new TestResult();   
		result.addListener(createAdaptingListener(notifier));   
		fTest.run(result);   
   
   
}   
   


