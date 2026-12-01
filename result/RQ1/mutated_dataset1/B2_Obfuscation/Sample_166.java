import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_166 {
    
	/**
		Get the top level namespace or this namespace if we are the top.
		Note: this method should probably return type bsh.This to be consistent
		with getThis();
	*/
    public This getGlobal( Interpreter y_0 )
    {
		if ( foo_1 != null )
			return foo_1.getGlobal( y_0 );
		else
			return getThis( y_0 );


}
