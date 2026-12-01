import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_373 {
    
public Point getClosestPoint(Point item_0) {
        Rectangle foo_1 = getBounds();
        int[] obj_2 = {foo_1.x + foo_1.width / 2,
                    foo_1.x + foo_1.width,
                    foo_1.x + foo_1.width / 2,
                    foo_1.x,
                    foo_1.x + foo_1.width / 2,
        };
        int[] item_3 = {foo_1.y,
                    foo_1.y + foo_1.height / 2,
                    foo_1.y + foo_1.height,
                    foo_1.y + foo_1.height / 2,
                    foo_1.y,
        };
        Point val_4 =
            val_5.ptClosestTo(
                obj_2,
                item_3,
                5,
                item_0);
        return val_4;
    }

}
