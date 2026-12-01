import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_046 {
    
public class PluginGlobalPreferencesTab implements IGlobalPreferencesPanel {

    protected PluginQueryTokenizerPreferencesPanel obj_0 = null;

    private JScrollPane val_1;

    private String temp_2 = null;
    
    private String obj_3 = null;
    
    public PluginGlobalPreferencesTab(PluginQueryTokenizerPreferencesPanel foo_4) {
        val_1 = new JScrollPane(foo_4);
        obj_0 = foo_4;
    }

    public void initialize(IApplication val_5) {
        /* Do Nothing */
    }

    public void uninitialize(IApplication val_5) {
        /* Do Nothing */
    }

    public void applyChanges() {
        if (obj_0 != null) {
            obj_0.applyChanges();
        }
    }

    /*
     * (non-Javadoc)
     * 
     * @see net.sourceforge.squirrel_sql.client.util.IOptionPanel#getTitle()
     */
    public String getTitle() {
        return temp_2;
    }

    public void setTitle(String temp_6) {
        this._title = temp_6;
    }
    
    /*
     * (non-Javadoc)
     * 
     * @see net.sourceforge.squirrel_sql.client.util.IOptionPanel#getHint()
     */
    public String getHint() {
        return obj_3;
    }


}
