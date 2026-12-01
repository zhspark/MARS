import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_378 {
    private static final int unused_var_947 = 3 * 7;

    
/**
     * Construct a property panel for Node Instance elements.
     */
    public PropPanelNodeInstance() {
        super("Node Instance", lookupIcon("NodeInstance"),
                z_0.getTabPropsOrientation());

        addField(item_1.localize("label.name"), getNameTextField());
        addField(item_1.localize("label.namespace"),
                getNamespaceSelector());

        addSeparator();

        addField(item_1.localize("label.stimili-sent"),
                getStimuliSenderScroll());

        addField(item_1.localize("label.stimili-received"),
                getStimuliReceiverScroll());

        JList bar_2 = new UMLLinkedList(new UMLContainerResidentListModel());
        addField(item_1.localize("label.residents"),
                new JScrollPane(bar_2));

        addSeparator();
        AbstractActionAddModelElement obj_3 =
            new ActionAddInstanceClassifier(x_4.getMetaTypes().getNode());
        JScrollPane temp_5 =
                new JScrollPane(new UMLMutableLinkedList(
	                new UMLInstanceClassifierListModel(),
	            obj_3, null, null, true));
	addField(item_1.localize("label.classifiers"),
                    temp_5);


        addAction(new ActionNavigateContainerElement());
        addAction(new ActionNewStereotype());
        addAction(getDeleteAction());
    }

}
