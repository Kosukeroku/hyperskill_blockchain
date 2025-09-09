package blockchain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

import static org.assertj.core.api.Assertions.*;

class BlockTest {

    @Test
    public void constructor_shouldSetDifferentHashesForDifferentBlocks() {
        Block block1 = new Block(2, "717242af079ccb7dd44c3f016936a81cf8ab2d4c1901243f30cbb7daa2060a0d", 2);
        Block block2 = new Block(3, "796f0a5106c0e114cef3ee14b5d040ecf331dbf1281cef5a7b43976f5715160d", 2);
        assertThat(block1.getHash()).isNotEqualTo(block2.getHash());

        Block block3 = new Block(4, "0", 2);
        Block block4 = new Block(5, "0", 2);
        assertThat(block3.getHash()).isNotEqualTo(block4.getHash());
    }

    @Test
    public void constructor_shouldCreateValidTimestamp() {
        Block block = new Block(1, "0", 2);
        LocalDate localDate = LocalDate.of(2025, 9, 1);
        Date date = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        assertThat(block.getTimestamp()).isGreaterThan(date.getTime());
    }


    @Test
    public void toString_shouldProvideAllInfo() {
        Block block = new Block(6, "somehash", 2);
        assertThat(block.toString()).matches(
                "Block:\n" +
                        "Id: 6\n" +
                        "Timestamp: \\d+\n" +
                        "Magic number: \\d+\n" +
                        "Hash of the previous block:\n" +
                        "somehash\n" +
                        "Hash of the block:\n" +
                        "[a-f0-9]{64}\n" +
                        "Block was generating for \\d+ seconds"
        );
    }
}