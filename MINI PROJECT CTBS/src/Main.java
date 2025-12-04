import service.MovieService;
import model.Movie;
import java.util.Scanner;

public class Main {
    private static MovieService movieService=new MovieService();
    private static Scanner scanner=new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n-----Admin Menu -----");
            System.out.println("1.Add Movie");
            System.out.println("2.List Movie");
            System.out.println("3.Exit");
            System.out.println("Choose:");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    handelAddMovie();
                    break;
                case "2":
                    movieService.listMovies();
                    break;
                case "3":
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }
    private static void handelAddMovie() {
        System.out.println("Title:");
        String title = scanner.nextLine().trim();

        System.out.print("Language: ");
        String language = scanner.nextLine().trim();

        System.out.print("Duration (minutes): ");
        int duration = 0;
        try {
            duration = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Aborting add movie.");
            return;
        }

        System.out.print("Certification (e.g., U/A): ");
        String cert = scanner.nextLine().trim();

        Movie movie = new Movie(title, language, duration, cert);
        movieService.addMovieIfNotExists(movie);

    }
    }

