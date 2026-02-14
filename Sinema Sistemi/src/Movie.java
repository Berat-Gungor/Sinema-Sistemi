public class Movie {

    private String movieName;
    private int id;
    private int  duration;
    private Type movieType;
    private int minimumAge;

    public Movie(String movieName,int id, int duration, Type movieType,int minimumAge) {
        this.movieName=movieName;
        this.id=id;
        this.duration=duration;
        this.movieType=movieType;
        this.minimumAge =minimumAge;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }
    public void setDuration(int duration) {
        this.duration = duration;
    }
    public void setMovieType(Type movieType) {
        this.movieType = movieType;
    }
    public void setMinimumAge(int minimumAge) {
        this.minimumAge = minimumAge;
    }

    public String getMovieName() {
        return movieName;
    }
    public int getId() {
        return id;
    }
    public int getDuration() {
        return duration;
    }
    public Type getMovieType() {
        return movieType;
    }
    public int getMinimumAge() {
        return minimumAge;
    }


    @Override
    public String toString() {
        return "Film İsmi: " + movieName +
                " | ID: " + id +
                " | Süre: " + duration + " dk" +
                " | Tür: " + movieType +
                " | Yaş Sınırı: " + minimumAge;
    }

}
