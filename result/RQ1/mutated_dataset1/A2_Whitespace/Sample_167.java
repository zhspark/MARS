import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_167 {   
       
    /**   
     * Read Settings   
     * @param stream   
     * @throws IOException   
     * @throws ClassNotFoundException   
     */   
    public void readData(ObjectInputStream stream) throws IOException, ClassNotFoundException {   
      int version = stream.readInt();   
      mNumber = stream.readInt();   
      mName = stream.readUTF();   
   
   
}   
   


