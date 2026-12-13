package LLD.patterns;

import java.util.ArrayList;

class Song{
	private String name;
	private boolean isFavorite;
	
	@Override
	public String toString() {
		return "Song [name=" + name + ", isFavorite=" + isFavorite + "]";
	}

	Song(String name ,boolean isFavorite){
		this.name = name;
		this.isFavorite = isFavorite;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isFavorite() {
		return isFavorite;
	}

	public void setFavorite(boolean isFavorite) {
		this.isFavorite = isFavorite;
	}
}

interface PlayListIterator{
	boolean hasNext();
	Song next();
}

class SimpleIterator implements PlayListIterator{

	private int index ;
	PlayList playlist ; 
	
	SimpleIterator(PlayList playlist){
		this.playlist = playlist ;
		this.index =  0;
	}
	
	public boolean hasNext() {
		if(index< this.playlist.getList().size()) {
			return true;
		}
		return false;
	}

	public Song next() {
		return this.playlist.getList().get(index++);
		
	} 
	
}

class FavoriteIterator implements PlayListIterator{

	private int index ;
	PlayList playlist ; 
	
	FavoriteIterator(PlayList playlist){
		this.playlist = playlist ;
		this.index =  0;
	}
	
	
	public boolean hasNext() {
		while(index< this.playlist.getList().size()) {
			if(this.playlist.getList().get(index).isFavorite()) {
				return true;
			}
			index++;
		}
		return false;
	}

	public Song next() {
		return this.playlist.getList().get(index++);
	}
	
}

class PlayList{


	private ArrayList<Song> list = new ArrayList<>();
	
	public void addSong(String name , boolean isFavourite) {
		Song song = new Song(name, isFavourite);
		list.add(song);
	}
	
	public ArrayList<Song> getList() {
		return list;
	}
	
	PlayListIterator getIterator(String typeOfIterator) {
		if(typeOfIterator.equals("fav")) {
			return new FavoriteIterator(this);
		}
		else {
			return new SimpleIterator(this);
		}
	}
	
}


// FOR ITERATING THE LIST OF OBJECTS WITHOUT SHOWING IMPLEMENTATION DETAILS 
public class IteratorPattern {
	public static void main(String[] args) {
		PlayList obj = new PlayList();
		obj.addSong("test" , true);
		obj.addSong("two", false);
		obj.addSong("three",false) ;
		
		PlayListIterator iterator = obj.getIterator("simple");
		
		while(iterator.hasNext()) {
			System.out.println(" value --> " + iterator.next());
		}
		
		PlayListIterator iterator2= obj.getIterator("fav");
		
		while(iterator2.hasNext()) {
			System.out.println(" value --> " + iterator2.next());
		}
	}
}
