package movie;

public class MovieMain {
    public static void main(String[] args) {
        Movie movie = new Movie("Mr. Queen", " Yoon Sung-sik");

        movie.addActor("Shin Hye-sun");
        movie.addActor("Kim Jung-hyun ");
        movie.addActor("Bae Jong-ok");

        movie.addReview(" A witty and refreshing fusion of historical drama and modern comedy");
        movie.addReview("It's hilarious plot, brilliant acting, and unique blend of comedy and historical drama.");

        System.out.println("Movie: " + movie.getTitle());
        System.out.println("Director: " + movie.getDirector());
        System.out.println("Actors: " + movie.getActors());
        System.out.println("Reviews:");
        for (String review : movie.retrieveReviews()) {
            System.out.println("- " + review);
        }
    }
}


    

