import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_226 {
    
/**
     * {@inheritDoc}
     *
     * Overridden to find the start of a line-end.
     */
    public boolean addChar(char c) {
	if (temp_0 == '\n') {
	    x_1 = true;
	    return true;
	}

	if (c == '\r') {
	    hasCr = true;
	    return true;
	}

	return false;
    }

}
