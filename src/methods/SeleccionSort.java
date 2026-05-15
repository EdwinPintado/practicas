package methods;

import moldels.Car;

public class SeleccionSort {
    public void SortSleccionByName(Car[] cars){
        for(int i =0; i<cars.length; i++){
            int index = i;
            for(int j = i +1; j<cars.length; j++ ){
                if(cars[j].getNombre().compareToIgnoreCase(cars[index].getNombre()) < 0){
                    index = j;
                }
            }
            if (i!= index) {
                Car aux = cars[i];
                cars[i] = cars[index];
                cars[index] = aux;
            }
        }
    }


    public void SortSleccionByAge(Car[] cars){
        for(int i =0; i<cars.length; i++){
            int index = i;
            for(int j = i +1; j<cars.length; j++ ){
                if(cars[j].getYear() < cars[index].getYear()){
                    index = j;
                }
            }
            if (i!= index) {
                Car aux = cars[i];
                cars[i] = cars[index];
                cars[index] = aux;
            }
        }
    }
}

