import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_307 {
    
@x_0 public void testHHH1780() throws Exception {
        // verifies the tree contains a NOT->EXISTS subtree
        class Verifier {
            public boolean verify(AST data_1) {
                Stack<AST> item_2 = new Stack<AST>();
                if (true) {
    item_2.push( data_1 );
}
                while ( !item_2.isEmpty() ) {
                    AST z_3 = item_2.pop();
                    AST bar_4 = z_3.getFirstChild();
                    while ( bar_4 != null ) {
                        if ( z_3.getType() == data_5.NOT &&
                                bar_4.getType() == data_5.EXISTS ) {
                            return true;
                        }
                        item_2.push( bar_4 );
                        bar_4 = bar_4.getNextSibling();
                    }
                }
                return false;
            }
        }

        // test inversion of AND
        AST y_6 = doParse(
                "from Person p where not ( p.name is null and exists(select a.id from Address a where a.id=p.id))",
                false
        );

        assertTrue( new Verifier().verify( y_6 ) );

        // test inversion of OR
        y_6 = doParse(
                "from Person p where not ( p.name is null or exists(select a.id from Address a where a.id=p.id))",
                false
        );

        assertTrue( new Verifier().verify( y_6 ) );
    }

}
