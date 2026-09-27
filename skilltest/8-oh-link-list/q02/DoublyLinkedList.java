class DoublyLinkedList implements Collection {

    class node {
        Object data;
        node link;
        node plink;

        node(Object d, node l, node pl) {
            data = d;
            link = l;
            plink = pl;
        }
    }

    private node head;
    private node tail;
    private int count;

    public DoublyLinkedList() {
        head = null;
        tail = null;
        count = 0;
    }

    @Override
    public void add(Object value) {
        node newNode = new node(value, null, null);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.link = newNode;
            newNode.plink = tail;
            tail = newNode;
        }
        count++;
    }

    @Override
    public void add(int index, Object value) {
        if (index < 0 || index > count) {
            throw new IndexOutOfBoundsException("out of bound");
        }
        
        if (index == count) { // เพิ่มต่อท้ายสุด
            add(value);
        } else if (index == 0) { // เพิ่มตำแหน่งแรกสุด
            node newNode = new node(value, head, null);
            head.plink = newNode;
            head = newNode;
            count++;
        } else { // เพิ่มตรงกลาง
            node current = head;
            for (int i = 0; i < index; i++) {
                current = current.link;
            }
            node newNode = new node(value, current, current.plink);
            current.plink.link = newNode;
            current.plink = newNode;
            count++;
        }
    }

    @Override
    public Object get(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("out of bound");
        }
        
        node current = head;
        for (int i = 0; i < index; i++) {
            current = current.link;
        }
        return current.data;
    }

    @Override
    public void set(int index, Object value) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("out of bound");
        }
        
        node current = head;
        for (int i = 0; i < index; i++) {
            current = current.link;
        }
        current.data = value;
    }

    @Override
    public void remove(Object value) {
        node current = head;
        while (current != null) {
            node nextNode = current.link; // เก็บตัวถัดไปไว้ก่อน เผื่อตัวปัจจุบันถูกลบ
            
            if (current.data.equals(value)) {
                if (current == head) { // ลบตัวหน้าสุด
                    head = current.link;
                    if (head != null) {
                        head.plink = null;
                    } else {
                        tail = null; // กรณีลบจนไม่เหลือข้อมูล
                    }
                } else if (current == tail) { // ลบตัวท้ายสุด
                    tail = current.plink;
                    tail.link = null;
                } else { // ลบตรงกลาง
                    current.plink.link = current.link;
                    current.link.plink = current.plink;
                }
                count--;
            }
            current = nextNode;
        }
    }

    @Override
    public boolean find(Object value) {
        node current = head;
        while (current != null) {
            if (current.data.equals(value)) {
                return true;
            }
            current = current.link;
        }
        return false;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public void show() {
        System.out.print("[");
        node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.link != null) {
                System.out.print(", ");
            }
            current = current.link;
        }
        System.out.println("]");
    }

    public void show_backward() {
        System.out.print("[");
        node current = tail;
        while (current != null) {
            System.out.print(current.data);
            if (current.plink != null) {
                System.out.print(", ");
            }
            current = current.plink;
        }
        System.out.println("]");
    }
}
