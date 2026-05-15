package methods;

import moldels.Car;

public class BubbleSortAvz {

    public void SortBubbleAvzByName(Car[] cars){
        for(int i = 0; i < cars.length; i++){
            boolean swap = false;
            for(int j = 0; j < cars.length -1 -i; j++){
                if(cars[j].getNombre().compareToIgnoreCase(cars[j+1].getNombre())> 0){
                    Car aux = cars[j];
                    cars[j] = cars[j+1];
                    cars[j+1] = aux;
                    swap = true;
                }
            }
            if(!swap){
                break;
            }
        }
    }

    public void SortBubbleAvzByAge(Car[] cars){
        for(int i = 0; i < cars.length; i++){
            boolean swap = false;
            for(int j = 0; j < cars.length -1 -i; j++){
                if(cars[j].getYear()> cars[j+1].getYear()){
                    Car aux = cars[j];
                    cars[j] = cars[j+1];
                    cars[j+1] = aux;
                    swap = true;
                }
            }
            if(!swap){
                break;
            }
        }
    }
      
}
