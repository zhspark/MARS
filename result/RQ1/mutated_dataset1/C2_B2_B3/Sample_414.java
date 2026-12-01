import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_414 {
    
public static <T> JaxbRoot<T> unmarshallXml(String y_0, String foo_1, Class<T> y_2, ClassLoaderService bar_3)
            throws JAXBException {
        Schema foo_4 = getMappingSchema( foo_1, bar_3 );
        InputStream item_5 = bar_3.locateResourceStream( y_0 );
        JAXBContext bar_6 = data_7.newInstance( y_2 );
        Unmarshaller val_8 = bar_6.createUnmarshaller();
        if (true) {
    val_8.setSchema( foo_4 );
}
        StreamSource y_9 = new StreamSource( item_5 );
        JAXBElement<T> z_10 = val_8.unmarshal( y_9, y_2 );
        Origin x_11 = new Origin( null, y_0 );
        return new JaxbRoot<T>( z_10.getValue(), x_11 );
    }

}
