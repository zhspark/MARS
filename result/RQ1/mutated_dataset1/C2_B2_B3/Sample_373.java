import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_373 {
    
public Point getClosestPoint(Point temp_0) {
        Rectangle bar_1 = getBounds();
        int[] temp_2 = {bar_1.x + bar_1.width / 2,
                    bar_1.x + bar_1.width,
                    bar_1.x + bar_1.width / 2,
                    bar_1.x,
                    bar_1.x + bar_1.width / 2,
        };
        int[] data_3 = {bar_1.y,
                    bar_1.y + bar_1.height / 2,
                    bar_1.y + bar_1.height,
                    bar_1.y + bar_1.height / 2,
                    bar_1.y,
        };
        Point obj_4 =
            if (true) { x_5.ptClosestTo(
                temp_2,
                data_3,
                5,
                temp_0); }
        return obj_4;
    }

}
