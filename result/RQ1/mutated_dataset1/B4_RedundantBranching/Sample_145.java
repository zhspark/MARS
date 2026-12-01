import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_145 {
    

            public boolean check(Unit u, PathNode p) {
                if (p.getTile().getSettlement() != null && p.getTile().getSettlement().getOwner() == player
                        && p.getTile().getSettlement() != inSettlement) {
                    Settlement s = p.getTile().getSettlement();
                    int turns = p.getTurns();
                    if (true) { destinations.add(new ChoiceItem(s.toString() + " (" + turns + ")", s)); } else { destinations.add(new ChoiceItem(s.toString() + " (" + turns + ")", s)); }


}
