package hu.pylos.model;

import java.util.function.IntBinaryOperator;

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
     * Enum representing bit operations for the Bitboard class.
     *
     * author Dániel Kern-Molnár
     */
    public enum BitOperation {
        GET     ((bits, mask) -> (bits & mask) == 0 ? 0 : 1),
        SET     ((bits, mask) -> (bits | mask)),
        FLIP    ((bits, mask) -> (bits ^ mask)),
        CLEAR   ((bits, mask) -> (bits & ~mask));

        private final IntBinaryOperator operator;

        BitOperation(IntBinaryOperator operator) {
            this.operator = operator;
        }

        public int apply(int bits, int mask) {
            return operator.applyAsInt(bits, mask);
        }
    }

    /**
     * Executes a bit operation on the bitboard at the specified index.
     *
     * @param index the index of the bit to operate on
     * @param operation the bit operation to perform
     * @return the result of the bit operation (for GET operation)
     * @author Dániel Kern-Molnár
     */
    public int executeBitOperation(int index, BitOperation operation) {
        validateIndex(index);
        return operation.apply(this.bits, 1 << index);
    }

    /**
     * Returns the value of the bit at the specified index (0 or 1).
     *
     * @param index the index of the bit to retrieve
     * @return the value of the bit at the specified index (0 or 1)
     * @author Dániel Kern-Molnár
     */
    public int getBitAt(int index) {
        return executeBitOperation(index, BitOperation.GET);
    }

    /**
     * Sets the bit at the specified index to 1.
     *
     * @param index the index of the bit to set
     * @author Dániel Kern-Molnár
     */
    public void setBitAt(int index) {
        this.bits = executeBitOperation(index, BitOperation.SET);
    }

    /**
     * Flips the bit at the specified index (0 becomes 1 or 1 becomes 0).
     *
     * @param index the index of the bit to flip
     * @author Dániel Kern-Molnár
     */
    public void flipBitAt(int index) {
        this.bits = executeBitOperation(index, BitOperation.FLIP);
    }

    /**
     * Clears the bit at the specified index (sets it to 0).
     *
     * @param index the index of the bit to clear
     * @author Dániel Kern-Molnár
     */
    public void clearBitAt(int index) {
        this.bits = executeBitOperation(index, BitOperation.CLEAR);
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

    /**
     * Validates that the index is within the valid range (0 to 29).
     *
     * @param index the index to validate
     * @throws IllegalArgumentException if the index is out of range
     * @author Dániel Kern-Molnár
     */
    private void validateIndex(int index) {
        if (index < 0) {
            throw new IllegalArgumentException("Index must be non-negative.");
        }
        else if (index > 29) {
            throw new IllegalArgumentException("Index must be less than or equal to 29.");
        }
    }
}