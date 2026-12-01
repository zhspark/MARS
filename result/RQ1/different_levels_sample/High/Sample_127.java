import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_307 {
    
@y_0 public void testHHH1780() throws Exception {
        // verifies the tree contains a NOT->EXISTS subtree
        class Verifier {
            public boolean verify(AST val_1) {
                Stack<AST> z_2 = new Stack<AST>();
                z_2.push( val_1 );
                while ( !z_2.isEmpty() ) {
                    AST data_3 = z_2.pop();
                    AST z_4 = data_3.getFirstChild();
                    while ( z_4 != null ) {
                        if ( data_3.getType() == bar_5.NOT &&
                                z_4.getType() == bar_5.EXISTS ) {
                            return true;
                        }
                        z_2.push( z_4 );
                        z_4 = z_4.getNextSibling();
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
