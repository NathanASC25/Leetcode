import java.util.HashSet;
import java.util.ArrayList;
public class LongestCommonPrefix {
    public static void main(String[] args) {
        String[] strs = {"flower","flower","flower","flower"};
        System.out.printf("\nLongest Common Prefix: %s\n", longestCommonPrefix(strs));
    }    
    public static String longestCommonPrefix(String[] strs) {
        if (strs.length < 1) {
            return "";
        }
        boolean hasPrefix = true;
        HashSet<String> numDiffCharacters = new HashSet<>();
        ArrayList<String> letterCollection = new ArrayList<>();
        ArrayList<String> commonPrefixes = new ArrayList<>();
        int leastLength = strs[0].length();
        String commonPrefix = "";
        for (int i = 1; i < strs.length; i += 1) {
            if (strs[i].length() < leastLength) {
                leastLength = strs[i].length();
            }
        }
        for (int i = 0; i < leastLength; i += 1) {
            for (int j = 0; j < strs.length; j += 1) {
                numDiffCharacters.add(strs[j].substring(i, i + 1));
                letterCollection.add(strs[j].substring(i, i + 1));
            }
            if (numDiffCharacters.size() == 1) {
                // int additionalIndex = 1;
                commonPrefix += letterCollection.get(0);
                numDiffCharacters.clear();
                letterCollection.clear();
                i += 1;
                while (i < leastLength) {
                    for (int j = 0; j < strs.length; j += 1) {
                        numDiffCharacters.add(strs[j].substring(i, i + 1));
                        letterCollection.add(strs[j].substring(i, i + 1));
                    }
                    if (numDiffCharacters.size() > 1) {
                        break;
                    }
                    else {
                        commonPrefix += letterCollection.get(0);
                        i += 1;
                        numDiffCharacters.clear();
                        letterCollection.clear();
                    }
                }
                commonPrefixes.add(commonPrefix);
                commonPrefix = "";
            }
            numDiffCharacters.clear();
            letterCollection.clear();
        }
        // Checking index of first common sequence to detect a prefix
        if (commonPrefixes.size() == 0) {
            return "";
        }
        for (int i = 0; i < strs.length; i += 1) {
            if (! (strs[i].indexOf(commonPrefixes.get(0)) == 0) ) {
                hasPrefix = false;
            }
        }
        // Check if valid sequence exists in terms of a prefix
        if (! (hasPrefix) ) {
            return "";
        }
        commonPrefix = commonPrefixes.get(0);
        for (int i = 1; i < commonPrefixes.size(); i += 1) {
            // Check if common sequence is prefix by testing location at index 0
            if (commonPrefixes.get(i).length() > commonPrefix.length()  &&
             strs[0].indexOf(commonPrefixes.get(i)) == 0) {
                commonPrefix = commonPrefixes.get(i);
            }
        }
        return commonPrefix;
    }
}
