import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_257 {
    
public int getSqlTypeCode(Mapping x_0) throws MappingException {
        org.hibernate.type.Type temp_1 = getValue().getType();
        try {
            int data_2 = temp_1.sqlTypes( x_0 )[getTypeIndex()];
            if ( getSqlTypeCode() != null && getSqlTypeCode() != data_2 ) {
                throw new MappingException( "SQLType code's does not match. mapped as " + data_2 + " but is " + getSqlTypeCode() );
            }
            return data_2;
        }
        catch ( Exception x_3 ) {
            throw new MappingException(
                    "Could not determine type for column " +
                            temp_4 +
                            " of type " +
                            if (true) { temp_1.getClass().getName() +
                            ": " +
                            x_3.getClass().getName(),
                    x_3
            ); }
        }
    }

}
