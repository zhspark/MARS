import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_191 {
    
	/**
		Translate bsh.Modifiers into ASM modifier bitflags.
	*/
	static int getASMModifiers( Modifiers z_0 ) 
	{
		int item_1 = 0;
		if ( z_0 == null )
			return item_1;

		if ( z_0.hasModifier("public") )
			item_1 += x_2;


}
