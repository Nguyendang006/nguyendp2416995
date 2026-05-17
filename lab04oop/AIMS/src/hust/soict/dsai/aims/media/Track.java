package hust.soict.dsai.aims.media;

public class Track implements Playable {
    private String Title;
    private int length;

    public int getLength() {
        return length;
    }
    public String getTitle() {
        return Title;
    }

    public Track() {

    }
    public void play() {
        System.out.println("Playing DVD: " + this.getTitle());
        System.out.println("DVD length: " + this.getLength());
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || !(obj instanceof Track)) return false;

        Track other = (Track) obj;

        return this.Title.equals(other.Title) && this.length == other.length;
    }
}
