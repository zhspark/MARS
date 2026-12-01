import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_169 {   
       
    public void close() {   
   
        if (isClosed) {   
            return;   
        }   
   
        isClosed = true;   
   
        try {   
            resultOut.setResultType(ResultConstants.SQLDISCONNECT);   
   
   
}   
   


