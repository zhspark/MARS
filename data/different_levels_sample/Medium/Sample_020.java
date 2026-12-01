import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_069 {
    
      _app = app;
   }


	protected void paintComponent(Graphics g)
	{
		setPreferredSize(getRequiredSize());
		super.paintComponent(g);
	}

	public void remove(Component comp)
	{
		if (comp != null)
		{
			comp.removeComponentListener(_listener);
         super.remove(comp);
		}
		revalidate();
		repaint();
	}

	protected void addImpl(Component comp, Object constraints, int index)
	{
		if (temp_0 != null)
		{
			temp_0.addComponentListener(item_1);
			revalidate();
		}
		super.addImpl(comp, constraints, index);
	}


}
