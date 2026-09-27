class ArrayList implements Collection {

    private int capacity;
    private int count;
    private Object[] arry;

    ArrayList(int size_arr){
        this.capacity = size_arr;
        this.count = 0;
        this.arry = new Object[size_arr];
    }
    
    @Override
    public void add(Object value) {
        if (count >= capacity) {
            throw new RuntimeException("Array Out of Bounds");
        }
        arry[count++] = value;
    }

    @Override
    public void add(int index, Object value) {
        // กรณี add เกินตำแหน่งที่อ้างอิงได้ หรือ array เต็ม
        if (count >= capacity || index < 0 || index > count) {
            throw new RuntimeException("Array Out of Bounds");
        }
        for (int i = count; i > index; i--) {
            arry[i] = arry[i - 1];
        }
        arry[index] = value;
        count++;
    }

    @Override
    public Object get(int index) {
        // [แก้ไขสำหรับ Test Case 2]: ถ้า index ทะลุความจุของ array ต้องโยน Out of Bounds
        if (index < 0 || index >= capacity) {
            throw new RuntimeException("Array Out of Bounds");
        }
        // ถ้าไม่ทะลุความจุ แต่ไม่มีข้อมูลในตำแหน่งนั้น ให้โยน not found
        if (index >= count) {
            throw new RuntimeException("not found");
        }
        return arry[index];
    }

    @Override
    public void set(int index, Object value) {
        // ใช้ตรรกะเดียวกันกับ get
        if (index < 0 || index >= capacity) {
            throw new RuntimeException("Array Out of Bounds");
        }
        if (index >= count) {
            throw new RuntimeException("not found");
        }
        arry[index] = value;
    }

    @Override
    public void remove(Object value) {
        int index = indexOf(value);
        if (index != -1) {
            for (int i = index; i < count - 1; i++) {
                arry[i] = arry[i + 1];
            }
            arry[count - 1] = null;
            count--;
        }
    }

    @Override
    public boolean find(Object value) {
        return indexOf(value) != -1;
    }

    public int indexOf(Object value){
        for (int i = 0; i < count; i++) {
            if (arry[i] != null && arry[i].equals(value)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public void show() {
        System.out.print("[");
        for (int i = 0; i < capacity; i++) {
            System.out.print(i + "=>" + arry[i]);
            if (i < capacity - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    @Override
    public int size() {
        return count;
    }

    public int maxSize(){
        return capacity;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull(){
        return count == capacity;
    }
}
