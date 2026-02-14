import java.util.ArrayList;
import java.util.Iterator;

public class MovieManager {

    ArrayList<Movie> movies=new ArrayList<>();
    private final String FILE_NAME = "movie.txt";

    public boolean addMovie(Movie movie) {
        if (search(movie.getId()) == null) {
            movies.add(movie);
            return true;
        }
        return false;
    }

     public Movie search(int n){
        for( Movie m:movies){
            if(m.getId()==n){
                return m;
            }
        }
        return null;
     }


    public boolean deleteMovie(int id) {

        Iterator<Movie> iterator = movies.iterator();

        while (iterator.hasNext()) {
            Movie m = iterator.next();

            if (m.getId() == id) {
                iterator.remove();
                return true;
            }
        }

        return false;
    }


    public void print(){
        for(Movie m: movies){
            System.out.println(m);
        }
    }


    public ArrayList<Movie> getMovies() {
        return movies;
    }
}
