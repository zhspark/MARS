import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_257 {
    
public int getSqlTypeCode(Mapping z_0) throws MappingException {
        org.hibernate.type.Type obj_1 = getValue().getType();
        try {
            int data_2 = obj_1.sqlTypes( z_0 )[getTypeIndex()];
            if ( getSqlTypeCode() != null && getSqlTypeCode() != data_2 ) {
                throw new MappingException( "SQLType code's does not match. mapped as " + data_2 + " but is " + getSqlTypeCode() );
            }
            return data_2;
        }
        catch ( Exception foo_3 ) {
            throw new MappingException(
                    "Could not determine type for column " +
                            y_4 +
                            " of type " +
                            obj_1.getClass().getName() +
                            ": " +
                            foo_3.getClass().getName(),
                    foo_3
            );
        }
    }

}
