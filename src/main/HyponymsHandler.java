package main;

import browser.NgordnetQuery;
import browser.NgordnetQueryHandler;
import ngrams.NGramMap;

import java.util.*;

public class HyponymsHandler extends NgordnetQueryHandler {

    NGramMap ngm;
    WordNet wn;

    public HyponymsHandler(WordNet wordnet, NGramMap map) {
        wn = wordnet;
        ngm = map;
    }
    @Override
    public String handle(NgordnetQuery q) {
        List<String> words = q.words();
        int startYear = q.startYear();
        int lastYear = q.endYear();
        int k = q.k();
        ArrayList<String> allHyponyms = wn.handleListOfWords(words);
        TreeMap<Double, LinkedList<String>> reverseWordCountMap = new TreeMap<>();
        if (allHyponyms.isEmpty()) {
            return allHyponyms.toString();
        }
        if (words != null) {
            if (k == 0 && words.size() > 0) {
                Set<String> allHyponymsAsASet = new HashSet<String>(allHyponyms);
                allHyponyms.clear();
                allHyponyms.addAll(allHyponymsAsASet);
                Collections.sort(allHyponyms);
                return allHyponyms.toString();
            }
        }
        HashSet<String> seenWords =  new HashSet<>();
        for (String word : allHyponyms) {
            Double sum = 0.0;
            Collection<Double> wordValue = ngm.countHistory(word, startYear, lastYear).values();
            for (Double count : wordValue) {
                sum = sum + count;
            }
            if (!seenWords.contains(word)) {
                seenWords.add(word);
                if (!reverseWordCountMap.containsKey(sum) && sum != 0) {
                    reverseWordCountMap.put(sum, new LinkedList<>());
                }
                if (sum != 0) {
                    reverseWordCountMap.get(sum).add(word);
                }
            } else {
                if (sum != 0) {
                    Boolean flag = false;
                    Double targetCount = 0.0;
                    String targetString = word;
                    for (Double currCount : reverseWordCountMap.keySet()) {
                        for (String currWord : reverseWordCountMap.get(currCount)) {
                            if (currWord == targetString) {
                                targetCount = currCount;
                                flag = true;
                            }
                        }
                        if (flag) {
                            break;
                        }
                    }
                    LinkedList<String> existingStrings = reverseWordCountMap.remove(targetCount);
                    if (existingStrings != null && existingStrings.size() > 1) {
                        for (String currentString : existingStrings) {
                            reverseWordCountMap.put(targetCount, new LinkedList<>());
                            if (currentString != targetString) {
                                reverseWordCountMap.get(targetCount).add(currentString);
                            }
                        }
                    }
                    Double newSumForTheDuplicate = sum + targetCount;
                    if (!reverseWordCountMap.containsKey(newSumForTheDuplicate)) {
                        reverseWordCountMap.put(newSumForTheDuplicate, new LinkedList<>());
                    }
                    reverseWordCountMap.get(newSumForTheDuplicate).add(word);
                }
            }
        }
        Set<Double> allKeysOfReverseMap = reverseWordCountMap.keySet();
        ArrayList<String> result = new ArrayList<>();
        if (k == 0) {
            helperMethodOne(reverseWordCountMap, result);
        }
        return helperMethodTwo(allKeysOfReverseMap, reverseWordCountMap, result, k);
    }

    public String helperMethodOne(TreeMap<Double, LinkedList<String>> reverseWordCountMap,
                                  ArrayList<String> result) {
        Set<Double> keySetForAllHyponyms = new HashSet<>();
        keySetForAllHyponyms = reverseWordCountMap.keySet();
        for (Double key : keySetForAllHyponyms) {
            for (String str : reverseWordCountMap.get(key)) {
                result.add(str);
            }
        }
        Collections.sort(result);
        return result.toString();
    }
    public String helperMethodTwo(Set<Double> allKeysOfReverseMap,
                                  TreeMap<Double, LinkedList<String>> reverseWordCountMap,
                                  ArrayList<String> result, Integer k) {
        Integer counter = 0;
        for (int i = 0; i < k; i++) {
            if (allKeysOfReverseMap.isEmpty()) {
                break;
            }
            Double maxKey = Collections.max(allKeysOfReverseMap);
            LinkedList<String> currList = reverseWordCountMap.get(maxKey);
            for (String str : currList) {
                if (counter >= k)  {
                    break;
                }
                result.add(str);
                counter++;
            }
            allKeysOfReverseMap.remove(maxKey);
        }
        Collections.sort(result);
        return result.toString();
    }
}
