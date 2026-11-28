public class Calculator {
    public int add(int a, int b){
        //TODO inser your realisation in method add
        return a + b;
    }
    public int dif(int a, int b){
        //TODO inser your realisation in method dif
        return a - b;
    }
    public int div(int a, int b){
        return a / b;
    }
    public int times(int a, int b){
        return a * b;
    }
    public int solver(){
        return div(times(add(10, 7), dif(34, 18)), times(3, 4));
    }
}
