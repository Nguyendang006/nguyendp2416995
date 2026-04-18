package hust.soict.dsai.aims.disc;

public class DigitalVideoDisc {
    private static int nbDigitalVideoDisc;
    private String title;
    private String category;
    private String director;
    private int length;
    private float cost;
    private int id;

    public DigitalVideoDisc(String title,String category, String director,int length, float cost){
        super();
        this.title = title;
        this.category = category;
        this.director = director;
        this.length = length;
        this.cost = cost;
        nbDigitalVideoDisc += 1;
        this.id = nbDigitalVideoDisc;
    }
    public DigitalVideoDisc(String title){
        this.title = title;
        nbDigitalVideoDisc += 1;
        this.id = nbDigitalVideoDisc;
    }
    @Override
    public String toString() {
        return "Title: " + title +
                ", Category: " + category +
                ", Director: " + director +
                ", Length: " + length +
                ", Cost: " + cost+
                ", ID: " + id;
    }
    public String getTitle() {
        return this.title;
    }

    public String getCategory() {
        return this.category;
    }

    public String getDirector() {
        return this.director;
    }

    public int getLength() {
        return this.length;
    }

    public float getCost() {
        return this.cost;
    }

    public int getId(){
        return this.id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isMatch(String title){
        return this.title.equals(title);
    }
}