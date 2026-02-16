import org.junit.jupiter.api.Test; // מאפשר להשתמש ב- @Test
import static org.junit.jupiter.api.Assertions.*;
public class recommendationsEngineTest {
RecommendationEngine engine=new RecommendationEngine();
@Test
    public void TestIdenticalVectors(){
    double[] v1 = { 1.0, 1.0 };
    double[] v2 = { 1.0, 1.0 };
    double[] w1 = { 0.5, 0.5 };

    assertEquals(1.0,engine.calculateSimilarity(v1,v2,w1),0.001);

}
@Test
    public void TestOrthogonalVectors(){
    double[] v1 = { 1.0, 0.0 };
    double[] v2 = { 0.0, 1.0 };
    double[] w1 = { 0.5, 0.5 };
    assertEquals(0.0,engine.calculateSimilarity(v1,v2,w1),0.001);
}
@Test
    public void TestMisMatchLengthVectors(){
    double[] v1 = { 1.0, 2.0,3.0 };
    double[] v2 = { 0.0, 1.0 };
    double[] w1 = { 0.5, 0.5 };
    assertThrows(IllegalArgumentException.class,()->engine.calculateSimilarity(v1,v2,w1));
}
@Test
    public  void WeightSimilarity(){
    double[] v1 = { 1.0, 1.0 };
    double[] v2 = { 1.0, 0.0 };
    double[] w1 = { 0.5, 0.5 };
assertEquals(0.7071,engine.calculateSimilarity(v1,v2,w1),0.01);
}
}
