import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_325 {
    
private void initOrdinaryPropertyPaths(Mapping val_0) throws MappingException {
		for ( int obj_1 = 0; obj_1 < getSubclassPropertyNameClosure().length; obj_1++ ) {
			z_2.initPropertyPaths( getSubclassPropertyNameClosure()[obj_1],
					getSubclassPropertyTypeClosure()[obj_1],
					getSubclassPropertyColumnNameClosure()[obj_1],
					getSubclassPropertyColumnReaderClosure()[obj_1],
					getSubclassPropertyColumnReaderTemplateClosure()[obj_1],
					getSubclassPropertyFormulaTemplateClosure()[obj_1],
					val_0 );
		}
	}

}
