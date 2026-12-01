    
    import java.util.HashMap;

    public class StateToAbbreviation {
        public static void main(String[] args) {
            HashMap<String, String> stateAbbreviationMap = new HashMap<>();
            stateAbbreviationMap.put("Alabama", "AL");
            stateAbbreviationMap.put("Alaska", "AK");
            stateAbbreviationMap.put("Arizona", "AZ");
            stateAbbreviationMap.put("Arkansas", "AR");
            stateAbbreviationMap.put("California", "CA");
            stateAbbreviationMap.put("Colorado", "CO");
            stateAbbreviationMap.put("Connecticut", "CT");
            stateAbbreviationMap.put("Delaware", "DE");
            stateAbbreviationMap.put("District of Columbia", "DC");
            stateAbbreviationMap.put("Florida", "FL");
            stateAbbreviationMap.put("Georgia", "GA");
            stateAbbreviationMap.put("Hawaii", "HI");
            stateAbbreviationMap.put("Idaho", "ID");
            stateAbbreviationMap.put("Illinois", "IL");
            stateAbbreviationMap.put("Indiana", "IN");
            stateAbbreviationMap.put("Iowa", "IA");
            stateAbbreviationMap.put("Kansas", "KS");
            stateAbbreviationMap.put("Kentucky", "KY");
            stateAbbreviationMap.put("Louisiana", "LA");
            stateAbbreviationMap.put("Maine", "ME");
            stateAbbreviationMap.put("Maryland", "MD");
            stateAbbreviationMap.put("Massachusetts", "MA");
            stateAbbreviationMap.put("Michigan", "MI");
            stateAbbreviationMap.put("Minnesota", "MN");
            stateAbbreviationMap.put("Mississippi", "MS");
            stateAbbreviationMap.put("Missouri", "MO");
            stateAbbreviationMap.put("Montana", "MT");
            stateAbbreviationMap.put("Nebraska", "NE");
            stateAbbreviationMap.put("Nevada", "NV");
            stateAbbreviationMap.put("New Hampshire", "NH");
            stateAbbreviationMap.put("New Jersey", "NJ");
            stateAbbreviationMap.put("New Mexico", "NM");
            stateAbbreviationMap.put("New York", "NY");
            stateAbbreviationMap.put("North Carolina", "NC");
            stateAbbreviationMap.put("North Dakota", "ND");
            stateAbbreviationMap.put("Ohio", "OH");
            stateAbbreviationMap.put("Oklahoma", "OK");
            stateAbbreviationMap.put("Oregon", "OR");
            stateAbbreviationMap.put("Pennsylvania", "PA");
            stateAbbreviationMap.put("Rhode Island", "RI");
            stateAbbreviationMap.put("South Carolina", "SC");
            stateAbbreviationMap.put("South Dakota", "SD");
            stateAbbreviationMap.put("Tennessee", "TN");
            stateAbbreviationMap.put("Texas", "TX");
            stateAbbreviationMap.put("Utah", "UT");
            stateAbbreviationMap.put("Vermont", "VT");
            stateAbbreviationMap.put("Virginia", "VA");
            stateAbbreviationMap.put("Washington", "WA");
            stateAbbreviationMap.put("West Virginia", "WV");
            stateAbbreviationMap.put("Wisconsin", "WI");
            stateAbbreviationMap.put("Wyoming", "WY");

            for (String state : stateAbbreviationMap.keySet()) {
                System.out.println(state + " = " + stateAbbreviationMap.get(state));
            }
        }
    }
    