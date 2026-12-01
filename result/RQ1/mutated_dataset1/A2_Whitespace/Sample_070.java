import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_070 {   
       
   
		for (KaleoTimer model : models) {   
			soapModels.add(toSoapModel(model));   
		}   
   
		return soapModels.toArray(new KaleoTimerSoap[soapModels.size()]);   
	}   
   
	public KaleoTimerSoap() {   
	}   
   
   
}   
   


