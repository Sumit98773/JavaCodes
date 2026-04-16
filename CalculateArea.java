class Calculatearea {
     void circlearea(int r) {
        double area = 3.14 * r * r;
        System.out.println("Area of circle: " + area);
     }
     void rectanglearea(int l, int w) {
        int area = l * w;
        System.out.println("Area of rectangle: " + area);
     }
     void trianglearea(int b, int h) {
        double area = 0.5 * b * h;
        System.out.println("Area of triangle: " + area);
     }
     public static void main(String[] args) {
        Calculatearea ca = new Calculatearea();
        ca.circlearea(5);
        ca.rectanglearea(4, 6);
        ca.trianglearea(3, 4);
     }
}
