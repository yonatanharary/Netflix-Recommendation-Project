import java.util.ArrayList;
import java.util.Arrays;

public class RecommendationEngine {
   private ArrayList<Movie> movies;
   private double[]weights;
   public double calculateSimilarity(double[]v1,double[] v2, double[] weights)throws IllegalArgumentException{
       double numerator=0;
       double denominatorA=0;
       double denominatorB=0;
       if(v1.length==0||v2.length==0||v1.length!=v2.length||v1.length!=weights.length){
           throw new IllegalArgumentException("the arrys need to be not empty and have the same length");
       }
       for (int i = 0; i < v1.length; i++) {
           numerator+=v1[i]*v2[i]*weights[i];
           // תיקון: צוברים את הריבועים ללא שורש בתוך הלולאה
           denominatorA += weights[i] * Math.pow(v1[i], 2);
           denominatorB += weights[i] * Math.pow(v2[i], 2);
       }

// בדיקה למניעת חילוק באפס
       if (denominatorA == 0 || denominatorB == 0) return 0;

// תיקון: מוציאים שורש לסכומים ומחלקים במכפלה שלהם (שימוש בסוגריים קריטי)
       return numerator / (Math.sqrt(denominatorA) * Math.sqrt(denominatorB));
   }

    public ArrayList<Movie> getRecommendations(ArrayList<Movie> movies,double[] target,double[] weights) {
        ArrayList<Movie>simMovies=new ArrayList<>();
        movies.sort((m1,m2)->{
                double sim1=calculateSimilarity(m1.getAttributes(),target,weights);
                double sim2=calculateSimilarity(m2.getAttributes(),target,weights);
                return Double.compare(sim2,sim1);
        });


        for (Movie movie : movies) {
            if (simMovies.size() == 3) {
                break;
            }
            if (Arrays.equals(movie.getAttributes(), target)) {
                continue;

            }
            simMovies.add(movie);
        }
            return simMovies;
    }
}
