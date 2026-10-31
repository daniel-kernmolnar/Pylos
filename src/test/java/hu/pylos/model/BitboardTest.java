package hu.pylos.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;

public class BitboardTest {
    private Bitboard bitboard;

    @BeforeEach
    public void setUp() {
        bitboard = new Bitboard();
    }

    @Test
    public void shouldGetBitCorrectly() {
        this.bitboard.setBits(1 << 3 | 1 << 1);

        Assertions.assertEquals(0, this.bitboard.getBitAt(0));
        Assertions.assertEquals(1, this.bitboard.getBitAt(1));
        Assertions.assertEquals(0, this.bitboard.getBitAt(2));
        Assertions.assertEquals(1, this.bitboard.getBitAt(3));
    }

    @Test
    public void shouldSetBitCorrectly() {
        this.bitboard.setBitAt(3);

        Assertions.assertEquals(8, this.bitboard.getBits());
        Assertions.assertEquals(1, this.bitboard.getBitAt(3));
    }

    @Test
    public void shouldFlipBitCorrectly() {
        this.bitboard.flipBitAt(3);

        Assertions.assertEquals(8, this.bitboard.getBits());
        Assertions.assertEquals(1, this.bitboard.getBitAt(3));

        this.bitboard.flipBitAt(3);

        Assertions.assertEquals(0, this.bitboard.getBits());
        Assertions.assertEquals(0, this.bitboard.getBitAt(3));
    }

    @Test
    public void shouldClearBitCorrectly() {
        this.bitboard.setBits(1 << 3 | 1 << 2 | 1 << 1);

        this.bitboard.clearBitAt(3);

        Assertions.assertEquals(6, this.bitboard.getBits());
        Assertions.assertEquals(0, this.bitboard.getBitAt(3));
    }

    @Test
    public void shouldBeEmptyWhenCreated() {
        Assertions.assertTrue(this.bitboard.isEmpty());
    }

    @Test
    public void shouldRejectBitsOutsideBitboardSize() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> this.bitboard.setBits(1 << 30));
    }

    @Test
    public void shouldRejectNegativeIndex() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> this.bitboard.getBitAt(-1));

        Assertions.assertThrows(IllegalArgumentException.class, () -> this.bitboard.setBitAt(-1));

        Assertions.assertThrows(IllegalArgumentException.class, () -> this.bitboard.flipBitAt(-1));

        Assertions.assertThrows(IllegalArgumentException.class, () -> this.bitboard.clearBitAt(-1));
    }

    @Test
    public void shouldRejectIndexAboveBitboardSize() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> this.bitboard.getBitAt(30));

        Assertions.assertThrows(IllegalArgumentException.class, () -> this.bitboard.setBitAt(30));

        Assertions.assertThrows(IllegalArgumentException.class, () -> this.bitboard.flipBitAt(30));

        Assertions.assertThrows(IllegalArgumentException.class, () -> this.bitboard.clearBitAt(30));
    }
}