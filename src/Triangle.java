
//Создайте класс Triangle, у класса должны быть поля a, b, c.
//В классе создайте метод "area"
// который при вызове выводит на консоль площадь треугольника.
public class Triangle {
    double a;
    double b;
    double c;

    public void area(){
        double p = (a + b + c) / 2.0;
        double area = Math.sqrt(p * (p - a) * (p - b) * (p - c));
        System.out.println("area triangle: " + area);
    }
}

