import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_257 {
    
public int getSqlTypeCode(Mapping item_0) throws MappingException {
        org.hibernate.type.Type temp_1 = getValue().getType();
        try {
            int item_2 = temp_1.sqlTypes( item_0 )[getTypeIndex()];
            if ( getSqlTypeCode() != null && getSqlTypeCode() != item_2 ) {
                throw new MappingException( "SQLType code's does not match. mapped as " + item_2 + " but is " + getSqlTypeCode() );
            }
            return item_2;
        }
        catch ( Exception temp_3 ) {
            throw new MappingException(
                    "Could not determine type for column " +
                            val_4 +
                            " of type " +
                            temp_1.getClass().getName() +
                            ": " +
                            temp_3.getClass().getName(),
                    temp_3
            );
        }
    }

}
