import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_177 {
    
      
      String classname = (String) in.readObject();
      String devname = (String)in.readObject();
      
      DeviceIf dev = DriverFactory.getInstance().createDevice(classname, devname);


}
