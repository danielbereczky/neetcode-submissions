class DynamicArray {
    int* internalArray;
    int size;
    int elements;
public:

    DynamicArray(int capacity) {
        internalArray = new int[capacity];  
        size = capacity;
        elements = 0;
    }

    int get(int i) {
        return internalArray[i];
    }

    void set(int i, int n) {
        internalArray[i] = n;
    }

    void pushback(int n) {
        // if the array is full
        if(elements == size){
            resize();
        }
        internalArray[elements] = n;
        elements++;
    }

    int popback() {
        if(elements > 0){
            elements--;
        }
        return internalArray[elements];
    }

    void resize() {
        size *= 2;
        int* newArray = new int[size];
        for(int i = 0; i < elements ;i++){
            newArray[i] = internalArray[i];
        }
        delete[] internalArray;
        internalArray = newArray;
    }

    int getSize() {
        return elements;
    }

    int getCapacity() {
        return size;
    }
};
