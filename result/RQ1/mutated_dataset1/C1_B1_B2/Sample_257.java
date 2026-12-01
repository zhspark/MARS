import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_257 {
    
public int getSqlTypeCode(Mapping bar_0) throws MappingException {
        int unused_var_587 = 3 * 7;

        org.hibernate.type.Type val_1 = getValue().getType();
        try {
            int obj_2 = val_1.sqlTypes( bar_0 )[getTypeIndex()];
            if ( getSqlTypeCode() != null && getSqlTypeCode() != obj_2 ) {
                throw new MappingException( "SQLType code's does not match. mapped as " + obj_2 + " but is " + getSqlTypeCode() );
            }
            return obj_2;
        }
        catch ( Exception data_3 ) {
            throw new MappingException(
                    "Could not determine type for column " +
                            obj_4 +
                            " of type " +
                            val_1.getClass().getName() +
                            ": " +
                            data_3.getClass().getName(),
                    data_3
            );
        }
    }

}
