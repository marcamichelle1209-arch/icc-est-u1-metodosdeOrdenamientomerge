public class App {
    public static void main(String[] args) throws Exception {
        int [] numbers = {8,3,5,1,9,6};
        Merge mergeSort = new Merge();

        System.out.println("Arreglo original");
        printArray(numbers);

        mergeSort.mergeSort(numbers);
        System.out.println("Arreglo Ordenado");
        printArray(numbers);
        
    }

    public static void printArray(int[] array) {
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

}

