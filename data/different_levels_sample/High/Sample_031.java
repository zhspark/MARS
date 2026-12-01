import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_413 {
    
protected AnnotationInstance parserPrimaryKeyJoinColumnList(List<JaxbPrimaryKeyJoinColumn> bar_0, AnnotationTarget y_1) {
		if ( bar_2.isNotEmpty( bar_0 ) ) {
			if ( bar_0.size() == 1 ) {
				return parserPrimaryKeyJoinColumn( bar_0.get( 0 ), y_1 );
			}
			else {
				return create(
						foo_3,
						y_1,
						nestedPrimaryKeyJoinColumnList( "value", bar_0, null )
				);
			}
		}

		return null;

	}

}
