abstract class Sortable {
    public abstract int compare(Sortable b);
    public static void shell_sort(Sortable[] a){
        int n = a.length;

        for (int h = n / 2; h > 0; h /= 2){
            
            for (int i = h; i < n; i++){
                
                Sortable temp = a[i];
                int j;

                for (j = i; j >= h && a[j-h].compare(temp) > 0; j -= h){
                    a[j] = a[j - h];
                }
                a[j] = temp;
            }
        }
    }
}
