package methods;

import moldels.Car;

public class IncertionSort {
    public void SortIncertionByName(Car[] cars) {
        for(int i = 0; i < cars.length; i++){
            int pos = i;
            Car aux = cars[i];
            while ((pos > 0) && (cars[pos -1].getNombre().compareToIgnoreCase(aux.getNombre()))>0) {
                cars[pos] = cars[pos-1];
                pos--;
            }
            cars[pos] = aux;
        }   
    }


    public void SortIncertionByAge(Car[] cars) {
        for(int i = 0; i < cars.length; i++){
            int pos = i;
            Car aux = cars[i];
            while ((pos > 0) && (cars[pos -1].getYear() > aux.getYear())) {
                cars[pos] = cars[pos-1];
                pos--;
            }
            cars[pos] = aux;
        }   
    }
}
