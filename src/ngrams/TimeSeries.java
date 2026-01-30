/** package ngrams;

import java.util.List;
import java.util.TreeMap;

public class TimeSeries extends TreeMap<Integer, Double> {
    public List<Integer> years() {
        throw new UnsupportedOperationException();
    }

    public List<Double> data() {
        throw new UnsupportedOperationException();
    }
} ***/
package ngrams;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

/**
 * An object for mapping a year number (e.g. 1996) to numerical data. Provides
 * utility methods useful for data analysis.
 *
 * @author Josh Hug
 */
public class TimeSeries extends TreeMap<Integer, Double> {

    public static final int MIN_YEAR = 1400;
    public static final int MAX_YEAR = 2100;

    /**
     * Constructs a new empty TimeSeries.
     */
    public TimeSeries() {
        super();
    }
    /**
     * Creates a copy of TS, but only between STARTYEAR and ENDYEAR,
     * inclusive of both end points.
     */
    public TimeSeries(TimeSeries ts, int startYear, int endYear) {
        super();
        int start = startYear;
        for (int current = startYear; current <= endYear; current++) {
            if (ts.containsKey(current)) {
                put(current, ts.get(current));
            }
        }
    }

    /**
     * Returns all years for this TimeSeries (in any order).
     */
    public List<Integer> years() {
        List<Integer> listOfYears = new ArrayList<Integer>(this.keySet());
        return listOfYears;
    }
    /**
     * Returns all data for this TimeSeries (in any order).
     * Must be in the same order as years().
     */
    public List<Double> data() {
        List<Integer> listOfYearsInOrder = this.years();
        List<Double> listOfData = new ArrayList<Double>();

        for (Integer element : listOfYearsInOrder) {
            listOfData.add(this.get(element));
        }
        return listOfData;
    }

    /**
     * Returns the year-wise sum of this TimeSeries with the given TS. In other words, for
     * each year, sum the data from this TimeSeries with the data from TS. Should return a
     * new TimeSeries (does not modify this TimeSeries).
     *
     * If both TimeSeries don't contain any years, return an empty TimeSeries.
     * If one TimeSeries contains a year that the other one doesn't, the returned TimeSeries
     * should store the value from the TimeSeries that contains that year.
     */

    public TimeSeries plus(TimeSeries ts) {
        if (this.size() == 0 && ts.size() != 0) {
            return new TimeSeries(ts, ts.firstKey(), ts.lastKey());
        }
        if (this.size() != 0 && ts.size() == 0) {
            return new TimeSeries(this, this.firstKey(), this.lastKey());
        }

        if (this.size() == 0 && ts.size() == 0) {
            return new TimeSeries();
        }
        TimeSeries sumCopyOfThis = new TimeSeries(this, this.firstKey(), this.lastKey());

        for (Integer year : ts.keySet()) {
            double newValue = 0.0;
            if (sumCopyOfThis.containsKey(year)) {
                newValue = this.get(year) + ts.get(year);
            } else {
                newValue = ts.get(year);
            }
            sumCopyOfThis.put(year, newValue);
        }
        return sumCopyOfThis;
    }

    /**
     * Returns the quotient of the value for each year this TimeSeries divided by the
     * value for the same year in TS. Should return a new TimeSeries (does not modify this
     * TimeSeries).
     *
     * If TS is missing a year that exists in this TimeSeries, throw an
     * IllegalArgumentException.
     * If TS has a year that is not in this TimeSeries, ignore it.
     */
    public TimeSeries dividedBy(TimeSeries ts) {
        TimeSeries quotientCopyOfThis = new TimeSeries(this, MIN_YEAR, MAX_YEAR);

        for (Integer year : quotientCopyOfThis.keySet()) {
            if (!ts.containsKey(year)) {
                throw new IllegalArgumentException();
            }
            double quotient = quotientCopyOfThis.get(year) / ts.get(year);
            quotientCopyOfThis.put(year, quotient);
        }
        return quotientCopyOfThis;
    }
}