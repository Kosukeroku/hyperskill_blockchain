package blockchain;

import java.security.MessageDigest;
import java.util.Date;
import java.util.Random;

public class Block {
    private int id;
    private long timestamp;
    private String hash;
    private String previousHash;
    private long magicNumber;
    private int timeGeneratedInSeconds;
    private Random rand = new Random();

    public Block(int id, String previousHash, int numberOfZeros) {
        this.id = id;
        this.timestamp = new Date().getTime();
        this.previousHash = previousHash;

        String hashCandidate = null;
        long magicNumberCandidate = 0L;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < numberOfZeros; i++) {
            sb.append("0");
        }


        long timeBeforeGenerating = System.currentTimeMillis() / 1000;
        do {
            magicNumberCandidate = rand.nextLong(1_000_000_000_000L);
            hashCandidate = StringUtil.calculateHash(this.id + previousHash + this.timestamp + magicNumberCandidate);
        } while (!hashCandidate.startsWith(sb.toString()));

        long timeafterGenerating = System.currentTimeMillis() / 1000;
        timeGeneratedInSeconds = (int) (timeafterGenerating - timeBeforeGenerating);

        this.hash = hashCandidate;
        this.magicNumber = magicNumberCandidate;
    }


    public int getId() {
        return id;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getHash() {
        return hash;
    }

    public String getPreviousHash() {
        return previousHash;
    }

    @Override
    public String toString() {
        return String.format("Block:\nId: %d\nTimestamp: %d\nMagic number: %d\nHash of the previous block:\n%s\nHash of the block:\n%s\nBlock was generating for %d seconds",
                this.id, this.timestamp, this.magicNumber, this.previousHash, this.hash, this.timeGeneratedInSeconds);
    }
}


