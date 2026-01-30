/** package ngrams;
import edu.berkeley.eecs.inst.cs61b.ngrams.StaffNGramMap;

public class NGramMap {
    private final StaffNGramMap staffSolution;

    public NGramMap(String wordsFilename, String countsFilename) {
        this.staffSolution = new StaffNGramMap(wordsFilename, countsFilename);
    }

    public TimeSeries countHistory(String word, int startYear, int endYear) {
        TimeSeries h = new TimeSeries();
        h.putAll(staffSolution.countHistory(word, startYear, endYear));
        return h;
    }

    public TimeSeries weightHistory(String word, int startYear, int endYear) {
        throw new UnsupportedOperationException();
    }
}
 **/
package ngrams;

import edu.princeton.cs.algs4.In;

import java.util.Collection;
import java.util.TreeMap;

import static ngrams.TimeSeries.MAX_YEAR;
import static ngrams.TimeSeries.MIN_YEAR;

/**
 * An object that provides utility methods for making queries on the
 * Google NGrams dataset (or a subset thereof).
 *
 * An NGramMap stores pertinent data from a "words file" and a "counts
 * file". It is not a map in the strict sense, but it does provide additional
 * functionality.
 *
 * @author Josh Hug
 */
public class NGramMap {

    TreeMap<String, TimeSeries> map;
    TimeSeries totalCountSeries;

    /**
     * Constructs an NGramMap from WORDSFILENAME and COUNTSFILENAME.
     */
    public NGramMap(String wordsFilename, String countsFilename) {
        map = new TreeMap<>();

        In tabText = new In(wordsFilename);

        while (tabText.hasNextLine()) {
            int i = 0;
            String nextLine = tabText.readLine();
            String[] splitLine = nextLine.split("\t");

            String word = splitLine[i];
            i++;
            int yearInt = Integer.valueOf(splitLine[i]);
            i++;
            double countDouble = Double.valueOf(splitLine[i]);

            if (!map.containsKey(word)) {
                TimeSeries t = new TimeSeries();
                t.put(yearInt, countDouble);
                map.put(word, t);
            } else if (map.containsKey(word)) {
                map.get(word).put(yearInt, countDouble);
            }
        }

        totalCountSeries = new TimeSeries();
        In commaTextFile = new In(countsFilename);

        while (commaTextFile.hasNextLine()) {
            int j = 0;
            String nextLine = commaTextFile.readLine();
            String[] splitLine = nextLine.split(",");

            int year = Integer.valueOf(splitLine[j]);
            j++;
            double allWordsThatYear = Double.valueOf(splitLine[j]);

            totalCountSeries.put(year, allWordsThatYear);
        }
    }

    /**
     * Provides the history of WORD between STARTYEAR and ENDYEAR, inclusive of both ends. The
     * returned TimeSeries should be a copy, not a link to this NGramMap's TimeSeries. In other
     * words, changes made to the object returned by this function should not also affect the
     * NGramMap. This is also known as a "defensive copy". If the word is not in the data files,
     * returns an empty TimeSeries.
     */
    public TimeSeries countHistory(String word, int startYear, int endYear) {
        if (!map.containsKey(word)) {
            return new TimeSeries();
        }
        TimeSeries copyOfWordsSpecificCountHistory = new TimeSeries(map.get(word), startYear, endYear);
        return copyOfWordsSpecificCountHistory;
    }

    /**
     * Provides the history of WORD. The returned TimeSeries should be a copy, not a link to this
     * NGramMap's TimeSeries. In other words, changes made to the object returned by this function
     * should not also affect the NGramMap. This is also known as a "defensive copy". If the word
     * is not in the data files, returns an empty TimeSeries.
     */
    public TimeSeries countHistory(String word) {
        if (!map.containsKey(word)) {
            return new TimeSeries();
        }
        TimeSeries copyOfWordsCountHistory = new TimeSeries(map.get(word), MIN_YEAR, MAX_YEAR);
        return copyOfWordsCountHistory;
    }

    /**
     * Returns a defensive copy of the total number of words recorded per year in all volumes.
     */
    public TimeSeries totalCountHistory() {
        TimeSeries countHistory;
        countHistory = new TimeSeries(totalCountSeries, MIN_YEAR, MAX_YEAR);
        return countHistory;
    }

    /**
     * Provides a TimeSeries containing the relative frequency per year of WORD between STARTYEAR
     * and ENDYEAR, inclusive of both ends. If the word is not in the data files, returns an empty
     * TimeSeries.
     */
    public TimeSeries weightHistory(String word, int startYear, int endYear) {
        if (!map.containsKey(word)) {
            return new TimeSeries();
        }
        return countHistory(word, startYear, endYear).dividedBy(totalCountHistory());
    }

    /**
     * Provides a TimeSeries containing the relative frequency per year of WORD compared to all
     * words recorded in that year. If the word is not in the data files, returns an empty
     * TimeSeries.
     */
    public TimeSeries weightHistory(String word) {
        if (!map.containsKey(word)) {
            return new TimeSeries();
        }
        return countHistory(word).dividedBy(totalCountHistory());
    }

    /**
     * Provides the summed relative frequency per year of all words in WORDS between STARTYEAR and
     * ENDYEAR, inclusive of both ends. If a word does not exist in this time frame, ignore it
     * rather than throwing an exception.
     */
    public TimeSeries summedWeightHistory(Collection<String> words,
                                          int startYear, int endYear) {
        TimeSeries summedWeightHistoryTimeSeries = new TimeSeries();
        for (String word : words) {
            if (!map.containsKey(word)) {
                continue;
            }
            summedWeightHistoryTimeSeries = weightHistory(word, startYear, endYear).plus(summedWeightHistoryTimeSeries);

        }
        return summedWeightHistoryTimeSeries;
    }
    /**
     * Returns the summed relative frequency per year of all words in WORDS. If a word does not
     * exist in this time frame, ignore it rather than throwing an exception.
     */
    public TimeSeries summedWeightHistory(Collection<String> words) {
        TimeSeries summedWeightHistoryTimeSeries = new TimeSeries();
        for (String word : words) {
            if (!map.containsKey(word)) {
                continue;
            }
            summedWeightHistoryTimeSeries = weightHistory(word, MIN_YEAR, MAX_YEAR).plus(summedWeightHistoryTimeSeries);
        }
        return summedWeightHistoryTimeSeries;
    }
}
