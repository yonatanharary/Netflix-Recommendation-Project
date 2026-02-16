public class Movie {
    private String name;
    private double [] attributes;
    public Movie(String name,double[]attributes){
this.name=name;
this.attributes=attributes;
    }
    public String getName() {
        return name;
    }

    public double[] getAttributes() {
        return attributes;
    }
}
