package hu.pylos.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class BitboardTest {
    private Bitboard bitboard;

    @BeforeEach
    public void setUp() {
        this.bitboard = new Bitboard();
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

    @ParameterizedTest
    @ValueSource(ints = {30, 31})
    public void shouldRejectBitsOutsideBitboardSize(int bits) {
        Assertions.assertThrows(IllegalArgumentException.class, () -> this.bitboard.setBits(1 << bits));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 30, 31})
    public void shouldRejectInvalidIndex(int index) {
        Assertions.assertThrows(IllegalArgumentException.class, () -> this.bitboard.getBitAt(index));
        Assertions.assertThrows(IllegalArgumentException.class, () -> this.bitboard.setBitAt(index));
        Assertions.assertThrows(IllegalArgumentException.class, () -> this.bitboard.flipBitAt(index));
        Assertions.assertThrows(IllegalArgumentException.class, () -> this.bitboard.clearBitAt(index));
    }
}