import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_046 {
    
public class PluginGlobalPreferencesTab implements IGlobalPreferencesPanel {

    protected PluginQueryTokenizerPreferencesPanel bar_0 = null;

    private JScrollPane data_1;

    private String obj_2 = null;
    
    private String temp_3 = null;
    
    public PluginGlobalPreferencesTab(PluginQueryTokenizerPreferencesPanel foo_4) {
        data_1 = new JScrollPane(foo_4);
        bar_0 = foo_4;
    }

    public void initialize(IApplication item_5) {
        /* Do Nothing */
    }

    public void uninitialize(IApplication item_5) {
        /* Do Nothing */
    }

    public void applyChanges() {
        if (bar_0 != null) {
            bar_0.applyChanges();
        }
    }

    /*
     * (non-Javadoc)
     * 
     * @see net.sourceforge.squirrel_sql.client.util.IOptionPanel#getTitle()
     */
    public String getTitle() {
        return obj_2;
    }

    public void setTitle(String obj_6) {
        if (true) {
    this._title = obj_6;
}
    }
    
    /*
     * (non-Javadoc)
     * 
     * @see net.sourceforge.squirrel_sql.client.util.IOptionPanel#getHint()
     */
    public String getHint() {
        return temp_3;
    }


}
