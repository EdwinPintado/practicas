import methods.BubbleSort;
import methods.BubbleSortAvz;
import methods.IncertionSort;
import methods.SeleccionSort;
import methods.ShellSort;
import moldels.Car;

public class App {

    public static void main(String[] args) throws Exception {

        Car[] carros = makeCarsList();

        System.out.println("\nbubble Por nombres\n");
        BubbleSort printN = new BubbleSort();
        printN.SortBubbleByName(carros);
        for(Car car : carros){
            System.out.println(car);
        }

        System.out.println("\nbubble Por anio\n");
        BubbleSort printA = new BubbleSort();
        printA.SortBubbleByAge(carros);
        for(Car car : carros){
            System.out.println(car);
        }

        System.out.println("\nbubbleAvz por nombre\n");
        BubbleSortAvz printNa = new BubbleSortAvz();
        printNa.SortBubbleAvzByName(carros);
        for(Car carS : carros){
            System.out.println(carS);
        }
        
        System.out.println("\nbubbleAvz por anio\n");
        BubbleSortAvz printAg = new BubbleSortAvz();
        printAg.SortBubbleAvzByAge(carros);
        for(Car carS : carros){
            System.out.println(carS);
        }

        System.out.println("\nIncercion por nombre\n");
        IncertionSort printIn = new IncertionSort();
        printIn.SortIncertionByName(carros);
        for(Car car : carros){
            System.out.println(car);
        }

        System.out.println("\nIncercion por anio\n");
        IncertionSort printI = new IncertionSort();
        printI.SortIncertionByAge(carros);
        for(Car car : carros){
            System.out.println(car);
        }

        System.out.println("\nSelecion por nombre\n");
        SeleccionSort printSl = new SeleccionSort();
        printSl.SortSleccionByName(carros);
        for(Car cars : carros){
            System.out.println(cars);
        }

        System.out.println("\nSelecion por anio\n");
        SeleccionSort printSa = new SeleccionSort();
        printSa.SortSleccionByAge(carros);
        for(Car cars : carros){
            System.out.println(cars);
        }

        System.out.println("\nShell por nombre\n");
        ShellSort printSn = new ShellSort();
        printSn.SortShellByName(carros);
        for(Car cars : carros){
            System.out.println(cars);
        }

        System.out.println("\nShell por anio\n");
        ShellSort printShA = new ShellSort();
        printShA.SortShellByAge(carros);
        for (Car cars : carros){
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

