/**
 * Plagiarism Checker
 * A tool for finding the longest shared substring between two documents.
 *
 * @author Zach Blick
 * @author YOUR NAME HERE
 */
public class PlagiarismChecker {

    /**
     * This method finds the longest sequence of characters that appear in both texts in the same order,
     * although not necessarily contiguously.
     * @param doc1 the first document
     * @param doc2 the second
     * @return The length of the longest shared substring.
     */
    public static int longestSharedSubstring(String doc1, String doc2) {

        // TODO Complete this function to return the length of the longest shared substring.
        // Tabulate will store the LCS at each index i and j of strings doc1 and doc2
        int[][] tabulate = new int[doc1.length() + 1][doc2.length() + 1];

        // Fill out the table by looping through
        for (int i = 0; i < doc1.length(); i++) {
            for (int j = 0; j < doc2.length(); j++) {
                // Option 1: X[i] and Y[j] are equal, so that means adding another character onto the end of both strings is just +1 to LCS
                if (doc1.charAt(i) == doc2.charAt(j)) {
                    tabulate[i + 1][j + 1] = tabulate[i][j] + 1;
                }
                // Option 2: They aren't equal, in that case look at the entries to the left and above, set current entry to the max of those two
                else {
                    tabulate[i + 1][j + 1] = Math.max(tabulate[i][j + 1], tabulate[i + 1][j]);
                }
            }
        }
        // Return bottom right entry
        return tabulate[doc1.length()][doc2.length()];
    }
}
