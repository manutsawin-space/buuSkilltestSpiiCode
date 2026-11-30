# โค้ดที่บันทึกไว้ใน BUU Skilltest และ SPII

สำเนาโค้ด Java จากบัญชีของผู้ใช้ใน [Skilltest](https://se.informatics.buu.ac.th/skilltest/my-submissions) และ [SPII](https://se.informatics.buu.ac.th/spii/student) รวบรวมเมื่อ 28 กันยายน 2569 (เวลาไทย) โดยเก็บโค้ดตามที่ระบบแสดงไว้ ยกเว้น `spii/book-rental-kiosk-3/Main.java` ซึ่งแก้เพิ่มเติมตามโจทย์ภายหลัง

## เปิดใน IntelliJ IDEA

เปิดโฟลเดอร์ repository ด้วย **File → Open** และเลือก JDK ใน **File → Project Structure → Project** หาก IntelliJ ขอให้ตั้งค่า แต่ละข้อของ Skilltest และแต่ละงานของ SPII มีโมดูลแยกกัน

- **Skilltest** เปิดไฟล์ที่มีเมธอด `main` ของข้อที่ต้องการ แล้วกดลูกศร Run ข้างเมธอด
- **SPII** เลือก **SPII – Book Rental Kiosk 01–10** จากเมนู Run ด้านบนเพื่อให้โปรแกรมเริ่มในโฟลเดอร์ของโจทย์ และเข้าถึงไฟล์ `.txt` ของงานนั้น

## Skilltest

ไฟล์อยู่ใน `skilltest/<เลขชุด>-<ชื่อชุด>/qXX/` โดย `qXX` ตรงกับลำดับข้อในหน้า “โปรแกรมที่เคยส่ง” ของชุดนั้น โจทย์ที่มีหลายไฟล์เก็บไว้ในโฟลเดอร์เดียวกัน

| โฟลเดอร์ | ข้อ 1 | ข้อ 2 | ข้อ 3–7 |
| --- | --- | --- | --- |
| `25-graph` | Graph Matrix | — | — |
| `24-priority-queue` | Min Heap & Max Heap | — | — |
| `21-tree` | Tree AVL with Traversal | — | — |
| `20-search` | Sequential Search | Binary Search | Hashing Search |
| `18-sort` | Insertion Sort | Selection Sort | Bubble, Shell, Radix, Merge, Quick Sort |
| `15-queue` | QueueArray | QueueLink | QueueCircleArray |
| `10-stack-apply` | Stack Infix to Postfix | Stack Postfix to Calculate | — |
| `9-my-stack` | StackArray | StackLink | — |
| `8-oh-link-list` | My LinkedList | My DoublyLinkedList | — |
| `7-array-list` | My ArrayList | ภาชนะกักเก็บน้ำที่ใหญ่ที่สุด | — |
| `3-sample` | หาผลรวมของจำนวนเต็มตั้งแต่ 1 ถึง n | นับนก (Bird Counting) | — |

เพิ่มชุด Search, Tree, Priority Queue และ Graph เมื่อ 1 ธันวาคม 2569

ข้อ 1 ของชุด Sample เป็น Python จึงเก็บใน `skilltest/3-sample/q01/main.py`

## SPII

`spii/book-rental-kiosk-1` ถึง `spii/book-rental-kiosk-10` เก็บ `Main.java` จากโค้ดฉบับปัจจุบันที่แสดงในแท็บ “เขียนโค้ด” ของแต่ละงาน พร้อมไฟล์ข้อมูลจำลองจากอาจารย์ที่แนบในแต่ละงาน ดังนี้

| งาน | ไฟล์ข้อมูลข้าง `Main.java` |
| --- | --- |
| #1 | `Store.txt` |
| #2 | `Member.txt`, `Store.txt` |
| #3–#6 | `Login.txt`, `Member.txt`, `Store.txt` |
| #7–#10 | `Book.txt`, `Loan.txt`, `Login.txt`, `Member.txt`, `Store.txt` |

ย้ายหรือส่งต่อทั้งโฟลเดอร์ของงาน ซึ่งมี `Main.java` และไฟล์ `.txt` ข้างกัน โปรแกรมอ่านและเขียนไฟล์ UTF-8 ในโฟลเดอร์ของงานโดยอัตโนมัติ แม้จะสั่งรันจากโฟลเดอร์อื่น ตัวอย่างเมื่อใช้ JDK 11 ขึ้นไป

```sh
java "/path/to/book-rental-kiosk-2/Main.java"
```

ถ้าคอมไพล์เป็น `.class` แล้วนำไปไว้ในโฟลเดอร์แยก ให้เก็บไฟล์ `.txt` ข้าง `Main.class` หรือชี้ไปยังโฟลเดอร์ข้อมูลด้วย `-Dkiosk.data.dir`

```sh
java "-Dkiosk.data.dir=/path/to/book-rental-kiosk-2" -cp "/path/to/classes" Main
```

คอมไพล์แล้วรันภายในโฟลเดอร์ของงานได้เช่นกัน

```sh
cd spii/book-rental-kiosk-2
javac Main.java
java Main
```

งาน #3 ได้แก้ `Main.java` เพิ่มการลอง Login สูงสุด 3 ครั้ง การแสดงชื่อย่อและเบอร์ที่ปิดท้าย และเมนูอ่าน `Store.txt`/`Member.txt` พร้อมแก้ข้อผิดพลาดการคอมไพล์ ทดสอบบน Java 17 กับไฟล์ข้อมูลจำลองแล้ว ทั้งกรณีเข้าสำเร็จ ล้มเหลวครบ 3 ครั้ง และลองใหม่จนสำเร็จ ตรรกะของโปรแกรมยังใช้ฉบับที่ผู้ใช้บันทึกไว้และอาจมีข้อผิดพลาด ไม่รวมประวัติเวอร์ชัน บล็อกออกแบบ หรือ Time Log เพิ่ม `Main.java` ของงาน #6–#10 เมื่อ 1 ธันวาคม 2569 จากแท็บ “เขียนโค้ด” ของแต่ละงาน

## หมายเหตุ

- ชื่อไฟล์ใน Skilltest ที่ระบบแสดงเป็น `main` หรือไม่มีนามสกุล ถูกตั้งเป็น `.java` ตามชื่อคลาสสาธารณะเมื่อมี
- แต่ละโฟลเดอร์เป็นสำเนาแยกจากกัน บางงานอาจต้องใช้ไฟล์ข้อมูลของโจทย์จึงจะรันได้ และโค้ดบางข้ออาจเป็นฉบับที่ยังทำไม่เสร็จ
- Repository นี้ตั้งค่าเป็น **private** และไม่รวมซอร์สโค้ดของตัวเว็บ
