import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class Movie {
    String title;
    float rating;
    int releaseYear;
    int watchPopularity;

    public Movie(String title, float rating, int releaseYear, int watchPopularity) {
        this.title = title;
        this.rating = rating;
        this.releaseYear = releaseYear;
        this.watchPopularity = watchPopularity;
    }

    public void print() {
        System.out.printf("%s | Rating: %.1f | Year: %d | Popularity: %d%n",
                title, rating, releaseYear, watchPopularity);
    }
}

enum SortParameter {
    RATING,
    YEAR,
    POPULARITY
}

public class Assig2 {

    private static boolean compare(Movie a, Movie b, SortParameter param) {
        switch (param) {
            case RATING:
                return a.rating > b.rating;
            case YEAR:
                return a.releaseYear > b.releaseYear;
            case POPULARITY:
                return a.watchPopularity > b.watchPopularity;
            default:
                return false;
        }
    }

    // Partition method
    private static int partition(List<Movie> movies, int low, int high, SortParameter param) {
        Movie pivot = movies.get(low);
        int i = low + 1, j = high;

        while (i < j) {
            while (i <= high && compare(movies.get(i), pivot, param)) {
                i++;
            }
            while (j >= low + 1 && compare(pivot, movies.get(j), param)) {
                j--;
            }
            if (i < j) {
                Collections.swap(movies, i, j);
            } else {
                break;
            }
        }

        Collections.swap(movies, low, j);
        return j;
    }

    // QuickSort recursive method
    private static void quickSort(List<Movie> movies, int low, int high, SortParameter param) {
        if (low < high) {
            int pivotIndex = partition(movies, low, high, param);
            quickSort(movies, low, pivotIndex - 1, param);
            quickSort(movies, pivotIndex + 1, high, param);
        }
    }

    public static void main(String[] args) {
        List<Movie> movies = new ArrayList<>(Arrays.asList(
                new Movie("Inception", 8.8f, 2010, 95),
                new Movie("The Dark Knight", 9.0f, 2008, 98),
                new Movie("Interstellar", 8.6f, 2014, 90),
                new Movie("The Matrix", 8.6f, 1999, 85),
                new Movie("Pulp Fiction", 8.9f, 1994, 92)
        ));

        SortParameter userChoice = SortParameter.YEAR; // Sort by YEAR
        quickSort(movies, 0, movies.size() - 1, userChoice);

        System.out.println("Movies sorted by Year:");
        for (Movie movie : movies) {
            movie.print();
        }
    }
}