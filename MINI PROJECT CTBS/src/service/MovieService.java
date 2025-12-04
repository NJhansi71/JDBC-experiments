package service;
import dao.MovieDAO;
import model.Movie;

public class MovieService {
    private MovieDAO movieDAO  =new MovieDAO();
    public boolean addMovieIFNotExists(Movie movie){
        boolean exists=movieDAO.isMovieExists(movie.getTitle(),movie.getLanguage());
        if(exists){
            System.out.println("Movie already exist: " + movie.getTitle() + "(" + movie.getLanguage() + ")" );
            return false;
        }
        int id=movieDAO.addMovie(movie);
        if (id>0){
            System.out.println("Movie added with id:" + id);
            return true;
        }else {
            System.out.println("failed to add movie.");
            return false;
        }
    }
    public void listMovies(){
        movieDAO.listAllMovies();
    }

}
