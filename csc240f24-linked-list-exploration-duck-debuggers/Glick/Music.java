package Glick;

public class Music {
    private String filePath;
    private String songName;
    private int length;

    public Music(String filePath, String songName, int length) {
        this.filePath = filePath;
        this.songName = songName;
        this.length = length;
    }

    public String getFilePath() {
        return filePath;
    }

    public String getSongName() {
        return songName;
    }

    public int getLength() {
        return length;
    }

    public String toString() {
        return songName + " (filePath: " + filePath + "; length: " + length + ")";
    }
}
