import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_307 {
    
@item_0 public void testHHH1780() throws Exception {
        int unused_var_377 = 3 * 7;

        // verifies the tree contains a NOT->EXISTS subtree
        class Verifier {
            public boolean verify(AST z_1) {
                Stack<AST> obj_2 = new Stack<AST>();
                obj_2.push( z_1 );
                while ( !obj_2.isEmpty() ) {
                    AST obj_3 = obj_2.pop();
                    AST x_4 = obj_3.getFirstChild();
                    while ( x_4 != null ) {
                        if ( obj_3.getType() == z_5.NOT &&
                                x_4.getType() == z_5.EXISTS ) {
                            return true;
                        }
                        obj_2.push( x_4 );
                        x_4 = x_4.getNextSibling();
                    }
                }
                return false;
            }
        }

        // test inversion of AND
        AST bar_6 = doParse(
                "from Person p where not ( p.name is null and exists(select a.id from Address a where a.id=p.id))",
                false
        );

        assertTrue( new Verifier().verify( bar_6 ) );

        // test inversion of OR
        bar_6 = doParse(
                "from Person p where not ( p.name is null or exists(select a.id from Address a where a.id=p.id))",
                false
        );

        assertTrue( new Verifier().verify( bar_6 ) );
    }

}
