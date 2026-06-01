package hust.soict.dsai.aims.media;

import hust.soict.dsai.aims.exception.PlayerException;

import java.util.ArrayList;

public class CompactDisc extends Disc implements Playable{
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<Track>();
    public CompactDisc(int id, String title, String category, String director, float cost, String artist, int length) {
        super(id, title, category, director, cost, length);
        this.artist = artist;
    }
    public String getArtist() {
        return artist;
    }

    public void addTrack(Track newTrack){
        for(Track track : tracks){
            if(track.equals(newTrack)){
                System.out.println("this track alreary in tracks!");
                return;
            }
        }
        tracks.add(newTrack);
    }
    public void removeTrack(Track deleteTrack){
        for(Track track : tracks){
            if(track.equals(deleteTrack)){
                System.out.println("this track is in tracks!");
                break;
            }
        }
        tracks.remove(deleteTrack);
    }
    public int getLength(Track track){
        int sum = 0;
        for(Track track1 : tracks){
            sum += track1.getLength();
        }
        return sum;
    }
    @Override
    public void play() throws PlayerException {
        if (this.getLength() > 0) {
            java.util.Iterator<Track> iter = tracks.iterator();
            while (iter.hasNext()) {
                Track nextTrack = iter.next();
                try {
                    nextTrack.play();
                } catch (PlayerException e) {
                    throw new PlayerException("ERROR: The track '" + nextTrack.getTitle() + "' cannot be played!", e);
                }
            }
        } else {
            throw new PlayerException("ERROR: CD length is non-positive!");
        }
    }
}
