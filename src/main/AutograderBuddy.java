package main;

import browser.NgordnetQueryHandler;
import browser.NgordnetServer;
import ngrams.NGramMap;


public class AutograderBuddy {
    /** Returns a HyponymHandler */
    public static NgordnetQueryHandler getHyponymHandler(
            String wordFile, String countFile,
            String synsetFile, String hyponymFile) {

        NGramMap ngm = new NGramMap(wordFile, countFile);
        WordNet wn = new WordNet(synsetFile, hyponymFile);

        HyponymsHandler hypoObject = new HyponymsHandler(wn, ngm);
        return hypoObject;
    }
}