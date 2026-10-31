package hu.pylos.model;

public class Bitboard {
    private int bits;

    public Bitboard() {
        this.bits = 0;
    }

    public int getBits() {
        return this.bits;
    }

    public void setBits(int bits) {
        if ((bits & (1 << 31)) != 0 || (bits & (1 << 30)) != 0) {
            throw new IllegalArgumentException("Only the first 30 bits can be set.");
        }

        this.bits = bits;
    }

    /**
     * Returns the value of the bit at the specified index (0 or 1).
     *
     * @param index the index of the bit to retrieve
     * @return the value of the bit at the specified index (0 or 1)
     * @author Dániel Kern-Molnár
     */
    public int getBitAt(int index) {
        validateIndex(index);

        int mask = 1 << index;

        return (this.bits & mask) == 0 ? 0 : 1;
    }

    /**
     * Sets the bit at the specified index to 1.
     *
     * @param index the index of the bit to set
     * @author Dániel Kern-Molnár
     */
    public void setBitAt(int index) {
        validateIndex(index);

        int mask = 1 << index;

        this.bits |= mask;
    }

    /**
     * Flips the bit at the specified index (0 becomes 1 or 1 becomes 0).
     *
     * @param index the index of the bit to flip
     * @author Dániel Kern-Molnár
     */
    public void flipBitAt(int index) {
        validateIndex(index);

        int mask = 1 << index;

        this.bits ^= mask;
    }

    /**
     * Clears the bit at the specified index (sets it to 0).
     *
     * @param index the index of the bit to clear
     * @author Dániel Kern-Molnár
     */
    public void clearBitAt(int index) {
        validateIndex(index);

        int mask = 1 << index;

        this.bits &= ~mask;
    }

    /**
     * Returns true if the bitboard is empty (all bits are 0), false otherwise.
     *
     * @return true if the bitboard is empty, false otherwise
     * @author Dániel Kern-Molnár
     */
    public boolean isEmpty() {
        return this.bits == 0;
    }

    private void validateIndex(int index) {
        if (index < 0) {
            throw new IllegalArgumentException("Index must be non-negative.");
        }
        else if (index > 29) {
            throw new IllegalArgumentException("Index must be less than or equal to 29.");
        }
    }
}