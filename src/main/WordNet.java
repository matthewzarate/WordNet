package main;
import edu.princeton.cs.algs4.In;
import java.util.*;

public class WordNet {
    HashMap<Integer, ArrayList<String>> wordNetIDs;
    HashMap<String, ArrayList<Integer>> reverseIDMap;
    Graph relationships;

    public WordNet(String synsetFileName, String hyponymFileName) {
        In synsetFile = new In(synsetFileName);
        In hyponymFile = new In(hyponymFileName);
        wordNetIDs = new HashMap<>();
        reverseIDMap = new HashMap<>();
        relationships = new Graph();

        while (synsetFile.hasNextLine()) {
            String nextSynsetLine = synsetFile.readLine();
            String[] splitLine = nextSynsetLine.split(",");

            Integer synsetID = Integer.valueOf(splitLine[0]);
            String[] synset = splitLine[1].split(" ");

            relationships.addVertex(synsetID);
            for (String word : synset) {
                if (!wordNetIDs.containsKey(synsetID)) {
                    wordNetIDs.put(synsetID, new ArrayList<>());
                }
                wordNetIDs.get(synsetID).add(word);

                if (!reverseIDMap.containsKey(word)) {
                    reverseIDMap.put(word, new ArrayList<>());
                }
                reverseIDMap.get(word).add(synsetID);
            }
        }
        while (hyponymFile.hasNextLine()) {
            String hyponymLine = hyponymFile.readLine();
            String[] splitHyponymLine = hyponymLine.split(",");
            Integer vertexSynsetID = Integer.valueOf(splitHyponymLine[0]);

            for (int i = 1; i < splitHyponymLine.length; i++) {
                int w = Integer.valueOf(splitHyponymLine[i]);
                relationships.addEdge(vertexSynsetID, w);
            }
        }
    }

    /**
     * Retrieves the intersection set of hyponyms that all words have in common.
     */
    public ArrayList<String> handleListOfWords(List<String> words) {
        ArrayList<String> result = new ArrayList<>();
        String first = words.get(0);

        if (words.size() == 1) {
            HashSet<String> oneWordCaseHyponyms = getAllHyponymsOfWord(first);
            for (String i : oneWordCaseHyponyms) {
                result.add(i);
            }
        }
        HashSet<String> U = new HashSet<>(getAllHyponymsOfWord(first));
        for (String word : words) {
            HashSet<String> curr = getAllHyponymsOfWord(word);
            U.retainAll(curr);
        }
        for (String i : U) {
            result.add(i);
        }
        return result;
    }

    /**
     * We should be able to access a particular word's SynsetID(s).
     */

    public HashSet<String> getAllHyponymsOfWord(String word) {
        HashSet<String> resultantWordsSet = new HashSet<>();
        ArrayList<Integer> wordIDs = reverseIDMap.get(word);
        DepthFirstPaths path = new DepthFirstPaths();

        if (wordIDs == null) {
            return resultantWordsSet;
        }
        for (Integer iD : wordIDs) {
            HashSet<Integer> container = path.getPaths(relationships, iD);
            for (Integer i : container) {
                resultantWordsSet.addAll(wordNetIDs.get(i));
            }
        }
        return resultantWordsSet;
    }
}
