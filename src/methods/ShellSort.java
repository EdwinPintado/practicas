package methods;

import moldels.Car;

public class ShellSort {
    public void SortShellByName(Car[] cars){
        for(int gap = cars.length/2; gap > 0; gap /= 2){
            for(int i = gap; i < cars.length; i++){
                Car aux = cars[i];
                int j = i;

                while((j >= gap && cars[j -gap].getNombre().compareToIgnoreCase(aux.getNombre())>0)){
                    cars[j] = cars[j - gap];
                    j -= gap;
                }
                cars[j] = aux;
            }
        }
    }


    public void SortShellByAge(Car[] cars){
        for(int gap = cars.length/2; gap > 0; gap /= 2){
            for(int i = gap; i < cars.length; i++){
                Car aux = cars[i];
                int j = i;

                while((j >= gap && cars[j -gap].getYear() > aux.getYear())){
                    cars[j] = cars[j - gap];
                    j -= gap;
                }
                cars[j] = aux;
            }
        }
    }
}
