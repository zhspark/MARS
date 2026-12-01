import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_226 {
    
/**
     * {@inheritDoc}
     *
     * Overridden to find the start of a line-end.
     */
    public boolean addChar(char y_0) {
	if (y_0 == '\n') {
	    bar_1 = true;
	    return true;
	}

	if (y_0 == '\r') {
	    y_2 = true;
	    return true;
	}

	return false;
    }

}
