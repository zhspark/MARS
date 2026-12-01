import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_140 {
    
        int eventId = active? ON : OFF;
        ActionEvent blinkEvent = new ActionEvent(this,eventId,"blink");
        
        fireActionEvent(blinkEvent);


}
