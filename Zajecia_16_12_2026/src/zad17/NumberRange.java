package zad17;

import java.util.Iterator;

public class NumberRange implements Iterable<Integer> {
    private int from;
    private int to;

    public NumberRange(int from, int to) {
        this.to = to;
        this.from = from;
    }

    @Override
    public Iterator iterator() {
        return new RangeIterator();
    }

    private class RangeIterator implements Iterator<Integer> {
        private int current = from;

        @Override
        public boolean hasNext() {
            return this.current <= to;
        }

        @Override
        public Integer next() {
            return this.current++;
        }
    }
}
