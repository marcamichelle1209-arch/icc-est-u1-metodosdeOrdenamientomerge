public class Merge {
   

    // Metodo MERGE SORT 
    public void mergeSort(int[] array) {
        if (array.length <= 1) return;

        int mid = array.length / 2;

        int[] left  = new int[mid];
        int[] right = new int[array.length - mid];

        System.arraycopy(array, 0,   left,  0, mid);
        System.arraycopy(array, mid, right, 0, array.length - mid);

        mergeSort(left);   // recursión izquierda
        mergeSort(right);  // recursión derecha

        mergeCombine(array, left, right); // combinar
    }

    private void mergeCombine(int[] array, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                array[k++] = left[i++];
            } else {
                array[k++] = right[j++];
            }
        }

        while (i < left.length)  array[k++] = left[i++];
        while (j < right.length) array[k++] = right[j++];
    }

    // Metodo: QUICK SORT 
    public void quickSort(int[] array, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(array, low, high);
            quickSort(array, low, pivotIndex - 1);
            quickSort(array, pivotIndex + 1, high);
        }
    }

    private int partition(int[] array, int low, int high) {
        int pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        // Colocar pivote en su posición correcta
        int temp  = array[i + 1];
        array[i + 1] = array[high];
        array[high]  = temp;

        return i + 1;
    }
}

