/** package main;

import browser.NgordnetQuery;
import browser.NgordnetQueryHandler;
import ngrams.TimeSeries;
import plotting.Plotter;
import org.knowm.xchart.XYChart;

import java.util.ArrayList;

public class DummyHistoryHandler extends NgordnetQueryHandler {
    @Override
    public String handle(NgordnetQuery q) {
        System.out.println("Got query that looks like:");
        System.out.println("Words: " + q.words());
        System.out.println("Start Year: " + q.startYear());
        System.out.println("End Year: " + q.endYear());

        System.out.println("But I'm totally ignoring that and just plotting a parabola\n" +
                        "and a sine wave, because your job will be to figure out how to\n" +
                        "actually use the query data.");

        TimeSeries parabola = new TimeSeries();
        for (int i = 0; i < 100; i += 1) {
            parabola.put(i, (i - 50.0) * (i - 50.0) + 3);
        }

        TimeSeries sinWave = new TimeSeries();
        for (int i = 0; i < 100; i += 1) {
            sinWave.put(i, 1000 + 500 * Math.sin(i/100.0*2*Math.PI));
        }

        ArrayList<TimeSeries> lts = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<>();

        labels.add("parabola");
        labels.add("sine wave");

        lts.add(parabola);
        lts.add(sinWave);

        XYChart chart = Plotter.generateTimeSeriesChart(labels, lts);
        String encodedImage = Plotter.encodeChartAsString(chart);

        return encodedImage;
    }
}
**/
package main;

import browser.NgordnetQuery;
import browser.NgordnetQueryHandler;
import ngrams.NGramMap;
import ngrams.TimeSeries;
import org.knowm.xchart.XYChart;
import plotting.Plotter;

import java.util.ArrayList;
import java.util.List;

public class DummyHistoryHandler extends NgordnetQueryHandler {

    NGramMap historyHandlerMap;
    String encodedImage;
    public DummyHistoryHandler(NGramMap map) {

        historyHandlerMap = map;
        encodedImage = "";
    }

    @Override
    public String handle(NgordnetQuery q) {
        List<String> words = q.words();
        int startYear = q.startYear();
        int lastYear = q.endYear();

        ArrayList<String> labels = new ArrayList<>();
        ArrayList<TimeSeries> lts = new ArrayList<>();

        for (String word : words) {
            labels.add(word);
            TimeSeries currWord = historyHandlerMap.weightHistory(word, startYear, lastYear);
            lts.add(currWord);
        }

        XYChart chart = Plotter.generateTimeSeriesChart(labels, lts);
        String returnedString = Plotter.encodeChartAsString(chart);

        return returnedString;
    }
}