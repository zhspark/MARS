import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_166 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
	/**
		Get the top level namespace or this namespace if we are the top.
		Note: this method should probably return type bsh.This to be consistent
		with getThis();
	*/
    public This getGlobal( Interpreter y_0 )
    {
		if ( y_1 != null )
			return y_1.getGlobal( y_0 );
		else
			return getThis( y_0 );


}
