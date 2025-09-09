package blockchain;

import java.util.*;

public class Blockchain {
    private List<Block> blocks;
    private int currentBlockId;
    private String previousHash;
    private int numberOfZeros;

    public Blockchain(int numberOfZeros) {
        blocks = new LinkedList<Block>();
        currentBlockId = 0;
        previousHash = "0";
        this.numberOfZeros = numberOfZeros;
        addBlock();
    }

    public List<Block> getBlocks() {
        return Collections.unmodifiableList(blocks);
    }

    public int getCurrentBlockId() {
        return currentBlockId;
    }

    public String getPreviousHash() {
        return previousHash;
    }

    public void addBlock() {
        currentBlockId++;
        Block block = generateBlock();
        blocks.add(block);
        previousHash = block.getHash();
    }

    public Block generateBlock() {
        return new Block(currentBlockId, previousHash, numberOfZeros);
    }

    public boolean isValid() {
        if (blocks.isEmpty()) {
            return false;
        }

        ListIterator<Block> iterator = blocks.listIterator();
        Block previousBlock = null;

        while (iterator.hasNext()) {
            Block currentBlock = iterator.next();

            if (previousBlock == null) {
                if (!currentBlock.getPreviousHash().equals("0")) {
                    return false;
                }
            } else {
                if (!currentBlock.getPreviousHash().equals(previousBlock.getHash())) {
                    return false;
                }
            }

            previousBlock = currentBlock;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder blockchainOutput = new StringBuilder();
        for (Block block : blocks) {
            blockchainOutput.append(block.toString());
            blockchainOutput.append("\n\n");
        }
        return blockchainOutput.toString();
    }
}
