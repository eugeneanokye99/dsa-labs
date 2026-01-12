public class LinearSearch {
    public static int findItem(String[]receipt, String target) {
        if(receipt == null || target == null) {
            return -1;
        }

        for(int i = 0; i < receipt.length; i++) {
            if(target.equals(receipt[i])) {
                return i;
            }
        }

        return -1;
    }
}
