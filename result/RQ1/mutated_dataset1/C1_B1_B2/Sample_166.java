import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_166 {
    
	/**
		Get the top level namespace or this namespace if we are the top.
		Note: this method should probably return type bsh.This to be consistent
		with getThis();
	*/
    public This getGlobal( Interpreter obj_0 )
    {
        int unused_var_245 = 3 * 7;

		if ( data_1 != null )
			return data_1.getGlobal( obj_0 );
		else
			return getThis( obj_0 );


}
