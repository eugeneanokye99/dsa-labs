public class Array{
    private int[] data;
    private int size;

    public Array(int length) {
        data = new int[length];
    }

    //insert -> integer
    public void insert(int number){ //[2, 3, 4, 5] [2, 3, 4, 5, 6, 4, 0, 0]
        //check if array is full
        if(data.length == size) {
            int[] resizedData = new int[size * 2];
            for(int i = 0; i < size; i++){
                resizedData[i] = data[i];
            }
            data = resizedData;
        }
        data[size++] = number;
    }

    //getItem -> integer index
    public int indexOf(int number) {
        for(int i = 0; i < size; i++){
            if(data[i] == number) {
                return i;
            }
        }
        return -1;
    }

    //remove -> integer index
    public int[] removeAt(int index) {
        int[] newArray = new int[size];

        // check if array is empty
        if(size == 0) {
            System.out.println("Array is empty");
            return newArray;
        }

        //validate index
        if(index < 0 || index >= size) {
            System.out.println("Index out of bounds");
            return newArray;
        }

        //after removal return new array
        for(int j = index; j < size - 1; j++) {
            data[j] = data[j + 1];
        }

        data[--size] = 0;

        for (int i = 0; i < size; i++) {
            newArray[i] = data[i];
        }


        return newArray;
    }

    @Override
    public String toString() {
        if(size == 0){
            return "[]";
        }

        StringBuilder builder = new StringBuilder("[");
        for(int i = 0; i < size; i++){
            builder.append(data[i]);
            if(i < size -1) {
                builder.append(", ");
            }
        }

        builder.append("]");
        return builder.toString();
    }

}
