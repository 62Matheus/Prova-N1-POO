public class TesteEx4{

    private double x, y;

    public TesteEx4(){

    }
    public TesteEx4(double x, double y){
            this.x = x;
            this.y = y;
        }

        public double getX(){
            return x;
        }

        public void setX(double x){
            this.x =x;
        }

        public double getY(){
            return y;
        }
        public void steY(double y){
            this.y = y;
        }

        public String toString(){
            return "(" + x + ", " + y + ")";
    }
}

