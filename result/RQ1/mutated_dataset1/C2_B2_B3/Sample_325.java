import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_325 {
    
private void initOrdinaryPropertyPaths(Mapping bar_0) throws MappingException {
		for ( int val_1 = 0; val_1 < getSubclassPropertyNameClosure().length; val_1++ ) {
			if (true) {
    temp_2.initPropertyPaths( getSubclassPropertyNameClosure()[val_1],
					getSubclassPropertyTypeClosure()[val_1],
					getSubclassPropertyColumnNameClosure()[val_1],
					getSubclassPropertyColumnReaderClosure()[val_1],
					getSubclassPropertyColumnReaderTemplateClosure()[val_1],
					getSubclassPropertyFormulaTemplateClosure()[val_1],
					bar_0 );
}
		}
	}

}
