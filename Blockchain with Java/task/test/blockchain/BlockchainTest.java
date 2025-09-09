package blockchain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class BlockchainTest {

    private Blockchain blockchain;


    @Test
    public void constructor_shouldInitializeCorrectly() {
        blockchain = new Blockchain(2);
        assertThat(blockchain.getBlocks()).hasSize(1);
        assertThat(blockchain.getBlocks().get(0).getId()).isEqualTo(1);
        assertThat(blockchain.getBlocks().get(0).getPreviousHash()).isEqualTo("0");
    }

    @Test
    public void addBlock_shouldAddNewBlock() {
        blockchain = new Blockchain(2);
        assertThat(blockchain.getBlocks()).hasSize(1);
        blockchain.addBlock();
        assertThat(blockchain.getBlocks()).hasSize(2);
    }

    @Test
    public void addBlock_shouldIncrementId() {
        blockchain = new Blockchain(2);
        blockchain.addBlock();
        blockchain.addBlock();

        assertThat(blockchain.getBlocks())
                .extracting(Block::getId)
                .containsExactly(1, 2, 3);
    }

    @Test
    public void addBlock_shouldLinkCorrectly() {
        blockchain = new Blockchain(2);
        blockchain.addBlock();
        blockchain.addBlock();

        List<Block> blocks = blockchain.getBlocks();

        assertThat(blocks)
                .extracting(Block::getPreviousHash)
                .containsExactly(
                        "0",
                        blocks.get(0).getHash(),
                        blocks.get(1).getHash()
                );
    }

    @Test
    public void isValid_shouldReturnTrue() {
        blockchain = new Blockchain(2);
        blockchain.addBlock();
        blockchain.addBlock();

        assertThat(blockchain.isValid()).isTrue();
    }

    @Test
    public void isValid_shouldReturnFalseBecauseEmpty() throws NoSuchFieldException, IllegalAccessException {
        blockchain = new Blockchain(2);
        Field blockchainList = Blockchain.class.getDeclaredField("blocks");
        blockchainList.setAccessible(true);
        List<Block> blocks = (List<Block>) blockchainList.get(blockchain);
        blocks.clear();

        assertThat(blockchain.isValid()).isFalse();

    }

    @Test
    public void isValid_shouldReturnFalseBecauseNotConnected() throws NoSuchFieldException, IllegalAccessException {
        blockchain = new Blockchain(2);
        blockchain.addBlock();
        Block block2 = blockchain.getBlocks().get(1);
        Field block2PreviousHash = Block.class.getDeclaredField("previousHash");
        block2PreviousHash.setAccessible(true);
        block2PreviousHash.set(block2, "invalid_hash");

        assertThat(blockchain.isValid()).isFalse();
    }

    @Test
    public void toString_shouldProvideAllInfo() {
        blockchain = new Blockchain(2);
        blockchain.addBlock();
        assertThat(blockchain.toString()).matches(
                "Block:\n" +
                        "Id: 1\n" +
                        "Timestamp: \\d+\n" +
                        "Magic number: \\d+\n" +
                        "Hash of the previous block:\n" +
                        "0\n" +
                        "Hash of the block:\n" +
                        "[a-f0-9]{64}\n" +
                        "Block was generating for \\d+ seconds\n" +
                        "\n" +
                        "Block:\n" +
                        "Id: 2\n" +
                        "Timestamp: \\d+\n" +
                        "Magic number: \\d+\n" +
                        "Hash of the previous block:\n" +
                        "[a-f0-9]{64}\n" +
                        "Hash of the block:\n" +
                        "[a-f0-9]{64}\n" +
                        "Block was generating for \\d+ seconds\n" +
                        "\n"
        );
    }
}

