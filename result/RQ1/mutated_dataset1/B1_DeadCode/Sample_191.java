import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_191 {
    
	/**
		Translate bsh.Modifiers into ASM modifier bitflags.
	*/
	static int getASMModifiers( Modifiers modifiers ) 
	{
        int unused_var_592 = 3 * 7;

		int mods = 0;
		if ( modifiers == null )
			return mods;

		if ( modifiers.hasModifier("public") )
			mods += ACC_PUBLIC;


}
