import methods.BubbleSort;
import methods.BubbleSortAvz;
import methods.IncertionSort;
import methods.SeleccionSort;
import methods.ShellSort;
import moldels.Car;

public class App {

    public static void main(String[] args) throws Exception {


        System.out.println("\nbubble Por nombres\n");
        BubbleSort printN = new BubbleSort();
        Car[] carros0 = makeCarsList();
        printN.SortBubbleByName(carros0);
        for(Car car : carros0){
            System.out.println(car);
        }

        System.out.println("\nbubble Por anio\n");
        BubbleSort printA = new BubbleSort();
        Car[] carros1 = makeCarsList();
        printA.SortBubbleByAge(carros1);
        for(Car car : carros1){
            System.out.println(car);
        }

        System.out.println("\nbubbleAvz por nombre\n");
        BubbleSortAvz printNa = new BubbleSortAvz();
        Car[] carros2 = makeCarsList();
        printNa.SortBubbleAvzByName(carros2);
        for(Car carS : carros2){
            System.out.println(carS);
        }
        
        System.out.println("\nbubbleAvz por anio\n");
        BubbleSortAvz printAg = new BubbleSortAvz();
        Car[] carros3 = makeCarsList();
        printAg.SortBubbleAvzByAge(carros3);
        for(Car carS : carros3){
            System.out.println(carS);
        }

        System.out.println("\nIncercion por nombre\n");
        IncertionSort printIn = new IncertionSort();
        Car[] carros4 = makeCarsList();
        printIn.SortIncertionByName(carros4);
        for(Car car : carros4){
            System.out.println(car);
        }

        System.out.println("\nIncercion por anio\n");
        IncertionSort printI = new IncertionSort();
        Car[] carros5 = makeCarsList();
        printI.SortIncertionByAge(carros5);
        for(Car car : carros5){
            System.out.println(car);
        }

        System.out.println("\nSelecion por nombre\n");
        SeleccionSort printSl = new SeleccionSort();
        Car[] carros6 = makeCarsList();
        printSl.SortSleccionByName(carros6);
        for(Car cars : carros6){
            System.out.println(cars);
        }

        System.out.println("\nSelecion por anio\n");
        SeleccionSort printSa = new SeleccionSort();
        Car[] carros7 = makeCarsList();
        printSa.SortSleccionByAge(carros7);
        for(Car cars : carros7){
            System.out.println(cars);
        }

        System.out.println("\nShell por nombre\n");
        ShellSort printSn = new ShellSort();
        Car[] carros8 = makeCarsList();
        printSn.SortShellByName(carros8);
        for(Car cars : carros8){
            System.out.println(cars);
        }

        System.out.println("\nShell por anio\n");
        ShellSort printShA = new ShellSort();
        Car[] carros9 = makeCarsList();
        printShA.SortShellByAge(carros9);
        for (Car cars : carros9){
            System.out.println(cars);
        }
    }

    public static Car[] makeCarsList() {
        Car[] cars = new Car[20];

        cars[0] = new Car("Toyota", 2020);
        cars[1] = new Car("TOYOTA", 2018);
        cars[2] = new Car("toyota", 2022);
        cars[3] = new Car("Honda", 2019);
        cars[4] = new Car("HONDA", 2021);
        cars[5] = new Car("honda", 2017);
        cars[6] = new Car("Ford", 2023);
        cars[7] = new Car("FORD", 2016);
        cars[8] = new Car("ford", 2020);
        cars[9] = new Car("BMW", 2022);
        cars[10] = new Car("bmw", 2019);
        cars[11] = new Car("Mercedes-Benz", 2021);
        cars[12] = new Car("MERCEDES-BENZ", 2018);
        cars[13] = new Car("mercedes-benz", 2023);
        cars[14] = new Car("Audi", 2020);
        cars[15] = new Car("AUDI", 2017);
        cars[16] = new Car("audi", 2022);
        cars[17] = new Car("Nissan-Sentra", 2019);
        cars[18] = new Car("NISSAN-SENTRA", 2021);
        cars[19] = new Car("nissan-sentra", 2018);

        return cars;
    }
}

