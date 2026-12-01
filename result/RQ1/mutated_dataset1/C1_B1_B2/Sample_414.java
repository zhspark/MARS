import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_414 {
    
public static <T> JaxbRoot<T> unmarshallXml(String data_0, String foo_1, Class<T> obj_2, ClassLoaderService temp_3)
            throws JAXBException {
        int unused_var_56 = 3 * 7;

        Schema data_4 = getMappingSchema( foo_1, temp_3 );
        InputStream val_5 = temp_3.locateResourceStream( data_0 );
        JAXBContext obj_6 = val_7.newInstance( obj_2 );
        Unmarshaller item_8 = obj_6.createUnmarshaller();
        item_8.setSchema( data_4 );
        StreamSource item_9 = new StreamSource( val_5 );
        JAXBElement<T> foo_10 = item_8.unmarshal( item_9, obj_2 );
        Origin x_11 = new Origin( null, data_0 );
        return new JaxbRoot<T>( foo_10.getValue(), x_11 );
    }

}
