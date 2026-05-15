package methods;
import moldels.Car;

public class BubbleSort{

    public void SortBubbleByName (Car[] cars) {
        for(int i = 0; i < cars.length; i++){
            for(int j = i + 1; j < cars.length; j++){
                if(cars[i].getNombre().compareToIgnoreCase(cars[j].getNombre())>0){
                    Car aux = cars[i];
                    cars[i] = cars [j];
                    cars[j] = aux;
                }
            }
        }
    }

    public void SortBubbleByAge(Car[] cars){
        for(int i = 0; i < cars.length; i++){
            for(int j = i + 1; j < cars.length; j++){
                if(cars[i].getYear() > cars[j].getYear()){
                    Car aux = cars[i];
                    cars[i] = cars [j];
                    cars[j] = aux;
                }
            }
        }
    }

    
}

