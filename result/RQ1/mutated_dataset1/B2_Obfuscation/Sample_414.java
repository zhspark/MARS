import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_414 {
    
public static <T> JaxbRoot<T> unmarshallXml(String item_0, String foo_1, Class<T> z_2, ClassLoaderService z_3)
            throws JAXBException {
        Schema foo_4 = getMappingSchema( foo_1, z_3 );
        InputStream x_5 = z_3.locateResourceStream( item_0 );
        JAXBContext obj_6 = temp_7.newInstance( z_2 );
        Unmarshaller temp_8 = obj_6.createUnmarshaller();
        temp_8.setSchema( foo_4 );
        StreamSource z_9 = new StreamSource( x_5 );
        JAXBElement<T> data_10 = temp_8.unmarshal( z_9, z_2 );
        Origin temp_11 = new Origin( null, item_0 );
        return new JaxbRoot<T>( data_10.getValue(), temp_11 );
    }

}
