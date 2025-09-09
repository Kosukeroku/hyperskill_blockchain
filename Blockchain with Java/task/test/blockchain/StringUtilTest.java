package blockchain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class StringUtilTest {

    @Test
    public void calculateHash_shouldCalculateValidHash() {
        int id = 1;
        String previousHash = "somehash";
        int numberOfZeros = 2;

        Block block = new Block(id, previousHash, numberOfZeros);

        String prefix = "0".repeat(numberOfZeros);
        assertThat(block.getHash()).startsWith(prefix);
        assertThat(block.getHash()).matches("[a-f0-9]{64}");

    }
}
