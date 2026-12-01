import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_084 {
    
	{
		DHTNATPuncher puncher = plugin.getDHT().getNATPuncher();
		
		if ( puncher == null ){
			
			return( null );
		}
		
		return( puncher.punch( "Tunnel", contact, null, null ));
	}


}
