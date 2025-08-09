package entites;

public class Retangle {
    public double width;
    public double heith;

    public double area(){
        return width * heith;
    }
    public double Perimeter(){
        return 2 * (width+heith) ;
        }
    public double Diagonal(){
        return Math.sqrt(Math.pow(width,2)+(Math.pow(heith,2)));
        }
    }
