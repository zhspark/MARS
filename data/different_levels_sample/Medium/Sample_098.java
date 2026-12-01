import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_257 {
    
public int getSqlTypeCode(Mapping mapping) throws MappingException {
        org.hibernate.type.Type type = getValue().getType();
        try {
            int sqlTypeCode = type.sqlTypes( mapping )[getTypeIndex()];
            if ( getSqlTypeCode() != null && getSqlTypeCode() != sqlTypeCode ) {
                throw new MappingException( "SQLType code's does not match. mapped as " + sqlTypeCode + " but is " + getSqlTypeCode() );
            }
            return sqlTypeCode;
        }
        catch ( Exception x_0 ) {
            throw new MappingException(
                    "Could not determine type for column " +
                            val_1 +
                            " of type " +
                            obj_2.getClass().getName() +
                            ": " +
                            x_0.getClass().getName(),
                    x_0
            );
        }
    }

}
