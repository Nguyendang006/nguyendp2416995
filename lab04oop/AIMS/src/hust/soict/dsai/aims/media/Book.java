package hust.soict.dsai.aims.media;

import java.util.ArrayList;
import java.util.List;

public class Book extends Media {
    private List<String> authors = new ArrayList<String>();

    public Book(int id, String title, String category, float cost) {
        super(id, title, category, cost);
    }
    public void addAuthor(String authorName){
        for(String Name : authors){
            if(Name.equals(authorName)) return;
        }
        authors.add(authorName);
    }
    public void removeAuthor(String authorName){
        int check = 0;
        for(String Name : authors){
            if(Name.equals(authorName)){
                break;
            }
        }
        authors.remove(authorName);
    }
}
