import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_226 {
    
/**
     * {@inheritDoc}
     *
     * Overridden to find the start of a line-end.
     */
    public boolean addChar(char foo_0) {
	if (foo_0 == '\n') {
	    bar_1 = true;
	    return true;
	}

	if (foo_0 == '\r') {
	    y_2 = true;
	    return true;
	}

	return false;
    }

}
