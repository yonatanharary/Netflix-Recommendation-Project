import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
RecommendationEngine engine=new RecommendationEngine();

        Scanner scanner = null;
        try {
            scanner = new Scanner(new File("movies.csv"));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }


        if (scanner.hasNextLine()) scanner.nextLine();


        double[] weights = null;
        if (scanner.hasNextLine()) {
            String[] weightParts = scanner.nextLine().split(",");

            weights = new double[weightParts.length - 1];

            for (int i = 1; i < weightParts.length; i++) {
                weights[i - 1] = Double.parseDouble(weightParts[i]);
            }
        }
        ArrayList<Movie> allMovies = new ArrayList<>();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(",");

            String movieName = parts[0];
            double[] attributes = new double[parts.length - 1];


            for (int i = 1; i < parts.length; i++) {
                attributes[i-1] = Double.parseDouble(parts[i]);
            }

            allMovies.add(new Movie(movieName, attributes));

        }
        Scanner input = new Scanner(System.in);
        int choice = 0;
        System.out.println("options:");
        System.out.println("1. recommendation by preferred movie");
        System.out.println("2. recommendation by preferred attributes");
        System.out.println("3. exit");
        System.out.println("enter your choice");
        choice=input.nextInt();
        while(choice!=3){
            switch (choice){
                case 1:
                    recommendByMovie(allMovies,weights,engine);
                    break;
                case 2:
                  recommendedByAttributes(allMovies,engine,weights);
                  break;
            }
            System.out.println("enter your choice");
            choice=input.nextInt();


        }
    }
    public static void printMovies(ArrayList<Movie> movies){
        for (int i = 0; i < movies.size(); i++) {
            System.out.println(i+1+":"+movies.get(i).getName());
        }
    }
    public static void recommendByMovie(ArrayList<Movie>movies,double[]weights,RecommendationEngine e){
        Scanner s1=new Scanner(System.in);
        printMovies(movies);
        System.out.println("enter index of a movie");
        int index=s1.nextInt();
        index--;
       ArrayList<Movie>recommendedMovies= e.getRecommendations(movies,movies.get(index).getAttributes(),weights);
        printMovies(recommendedMovies);
    }
    public static void recommendedByAttributes(ArrayList<Movie> movies, RecommendationEngine e,double[]weights){
        Scanner s1=new Scanner(System.in);
        double attribute=0.0;
        double [] attributes=new double[7];
        String [] attributesNames=new String[7];
        attributesNames[0]="Action";
        attributesNames[1]="Comedy";
        attributesNames[2]="Emotion";
        attributesNames[3]="Thriller";
        attributesNames[4]="Horror";
        attributesNames[5]="CognitiveLoad";
        attributesNames[6]="MovieLength";

        System.out.println("enter the importance of the following attributes between 0.0 to 5.0");
        for (int i = 0; i < attributes.length; i++) {
            System.out.println(attributesNames[i]);
            attribute=s1.nextDouble();
            attributes[i]=attribute/5.0;
        }
        ArrayList<Movie>recommendedMovies=e.getRecommendations(movies,attributes,weights);
        printMovies(recommendedMovies);

    }
}