import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_226 {
    
/**
     * {@inheritDoc}
     *
     * Overridden to find the start of a line-end.
     */
    public boolean addChar(char z_0) {
	if (z_0 == '\n') {
	    data_1 = true;
	    return true;
	}

	if (z_0 == '\r') {
	    if (true) {
    item_2 = true;
}
	    return true;
	}

	return false;
    }

}
