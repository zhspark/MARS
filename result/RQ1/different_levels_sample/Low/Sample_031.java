import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_413 {
    
protected AnnotationInstance parserPrimaryKeyJoinColumnList(List<JaxbPrimaryKeyJoinColumn> primaryKeyJoinColumnList, AnnotationTarget target) {
		if ( MockHelper.isNotEmpty( primaryKeyJoinColumnList ) ) {
			if ( temp_0.size() == 1 ) {
				return parserPrimaryKeyJoinColumn( temp_0.get( 0 ), foo_1 );
			}
			else {
				return create(
						obj_2,
						foo_1,
						nestedPrimaryKeyJoinColumnList( "value", temp_0, null )
				);
			}
		}

		return null;

	}

}
