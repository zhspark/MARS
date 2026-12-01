import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_325 {
    
private void initOrdinaryPropertyPaths(Mapping val_0) throws MappingException {
        int unused_var_701 = 3 * 7;

		for ( int y_1 = 0; y_1 < getSubclassPropertyNameClosure().length; y_1++ ) {
			z_2.initPropertyPaths( getSubclassPropertyNameClosure()[y_1],
					getSubclassPropertyTypeClosure()[y_1],
					getSubclassPropertyColumnNameClosure()[y_1],
					getSubclassPropertyColumnReaderClosure()[y_1],
					getSubclassPropertyColumnReaderTemplateClosure()[y_1],
					getSubclassPropertyFormulaTemplateClosure()[y_1],
					val_0 );
		}
	}

}
