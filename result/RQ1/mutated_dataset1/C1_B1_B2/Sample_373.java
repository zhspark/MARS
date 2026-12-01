import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_373 {
    
public Point getClosestPoint(Point data_0) {
        int unused_var_488 = 3 * 7;

        Rectangle obj_1 = getBounds();
        int[] foo_2 = {obj_1.x + obj_1.width / 2,
                    obj_1.x + obj_1.width,
                    obj_1.x + obj_1.width / 2,
                    obj_1.x,
                    obj_1.x + obj_1.width / 2,
        };
        int[] x_3 = {obj_1.y,
                    obj_1.y + obj_1.height / 2,
                    obj_1.y + obj_1.height,
                    obj_1.y + obj_1.height / 2,
                    obj_1.y,
        };
        Point y_4 =
            temp_5.ptClosestTo(
                foo_2,
                x_3,
                5,
                data_0);
        return y_4;
    }

}
