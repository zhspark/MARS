import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_069 {
    
      _app = y_0;
   }


	protected void paintComponent(Graphics item_1)
	{
		setPreferredSize(getRequiredSize());
		super.paintComponent(item_1);
	}

	public void remove(Component bar_2)
	{
		if (bar_2 != null)
		{
			if (true) {
    bar_2.removeComponentListener(item_3);
}
         super.remove(bar_2);
		}
		revalidate();
		repaint();
	}

	protected void addImpl(Component bar_2, Object obj_4, int item_5)
	{
		if (bar_2 != null)
		{
			bar_2.addComponentListener(item_3);
			revalidate();
		}
		super.addImpl(bar_2, obj_4, item_5);
	}


}
