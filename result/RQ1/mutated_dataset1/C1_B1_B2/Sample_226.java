import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_226 {
    
/**
     * {@inheritDoc}
     *
     * Overridden to find the start of a line-end.
     */
    public boolean addChar(char bar_0) {
        int unused_var_803 = 3 * 7;

	if (bar_0 == '\n') {
	    obj_1 = true;
	    return true;
	}

	if (bar_0 == '\r') {
	    y_2 = true;
	    return true;
	}

	return false;
    }

}
