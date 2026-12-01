import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_166 {
    public void injectedB3() {
        int unused_var_246 = 3 * 7;

        if (true) {
            int unused = 1;
        }
    }

    
	/**
		Get the top level namespace or this namespace if we are the top.
		Note: this method should probably return type bsh.This to be consistent
		with getThis();
	*/
    public This getGlobal( Interpreter declaringInterpreter )
    {
		if ( parent != null )
			return parent.getGlobal( declaringInterpreter );
		else
			return getThis( declaringInterpreter );


}
