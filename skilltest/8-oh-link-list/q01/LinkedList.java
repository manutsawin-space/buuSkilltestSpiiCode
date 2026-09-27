public class LinkedList implements Collection {

    private class node {
        Object data;
        node link;
        node(Object d, node l) {
            this.data = d;
            this.link = l;
        }
    }

    node head;
    node tail;
    int count;

    LinkedList() {
        this.head = null;
        this.tail = null;
        this.count = 0;
    }

    @Override
    public void add(Object value) {
        node newNode = new node(value, null);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.link = newNode;
            tail = newNode;
        }
        count++;
    }

    @Override
    public void add(int index, Object value) {
        if (index < 0 || index > count) {
            throw new IndexOutOfBoundsException("out of bound");
        }
        
        if (index == 0) {
            head = new node(value, head);
            if (count == 0) {
                tail = head;
            }
            count++;
        } else if (index == count) {
            add(value); // เรียกใช้ add แบบปกติ ซึ่งจะเพิ่ม count ให้ด้วย
        } else {
            node current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.link;
            }
            current.link = new node(value, current.link);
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
        // กรณีลบตัวหน้าสุด และตรวจสอบเพื่อลบค่าที่เหมือนกันที่อยู่ติดกัน
        while (head != null && head.data.equals(value)) {
            head = head.link;
            count--;
        }
        
        // ถ้าลิสต์ว่างแล้ว (ถูกลบจนหมด) ให้ตั้งค่า tail เป็น null 
        if (head == null) {
            tail = null;
            return;
        }
        
        node current = head;
        while (current.link != null) {
            if (current.link.data.equals(value)) {
                current.link = current.link.link;
                count--;
            } else {
                current = current.link;
            }
        }
        // อัปเดต tail ให้อยู่ตัวสุดท้ายเสมอ
        tail = current; 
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
}
