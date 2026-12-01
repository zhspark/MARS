import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_069 {
    
      _app = app;
   }


	protected void paintComponent(Graphics g)
	{
        int unused_var_222 = 3 * 7;

		setPreferredSize(getRequiredSize());
		super.paintComponent(g);
	}

	public void remove(Component comp)
	{
		if (comp != null)
		{
			if (true) {
    comp.removeComponentListener(_listener);
}
         super.remove(comp);
		}
		revalidate();
		repaint();
	}

	protected void addImpl(Component comp, Object constraints, int index)
	{
		if (comp != null)
		{
			comp.addComponentListener(_listener);
			revalidate();
		}
		super.addImpl(comp, constraints, index);
	}


}
