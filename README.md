# โค้ดที่บันทึกไว้ใน BUU Skilltest และ SPII

สำเนาโค้ด Java จากบัญชีของผู้ใช้ใน [Skilltest](https://se.informatics.buu.ac.th/skilltest/my-submissions) และ [SPII](https://se.informatics.buu.ac.th/spii/student) รวบรวมเมื่อ 28 กันยายน 2569 (เวลาไทย) โดยเก็บโค้ดตามที่ระบบแสดงไว้ ไม่ได้แก้ตรรกะหรือทดสอบใหม่

## Skilltest

ไฟล์อยู่ใน `skilltest/<เลขชุด>-<ชื่อชุด>/qXX/` โดย `qXX` ตรงกับลำดับข้อในหน้า “โปรแกรมที่เคยส่ง” ของชุดนั้น โจทย์ที่มีหลายไฟล์เก็บไว้ในโฟลเดอร์เดียวกัน

| โฟลเดอร์ | ข้อ 1 | ข้อ 2 | ข้อ 3–7 |
| --- | --- | --- | --- |
| `18-sort` | Insertion Sort | Selection Sort | Bubble, Shell, Radix, Merge, Quick Sort |
| `15-queue` | QueueArray | QueueLink | QueueCircleArray |
| `10-stack-apply` | Stack Infix to Postfix | Stack Postfix to Calculate | — |
| `9-my-stack` | StackArray | StackLink | — |
| `8-oh-link-list` | My LinkedList | My DoublyLinkedList | — |
| `7-array-list` | My ArrayList | ภาชนะกักเก็บน้ำที่ใหญ่ที่สุด | — |
| `3-sample` | หาผลรวมของจำนวนเต็มตั้งแต่ 1 ถึง n | นับนก (Bird Counting) | — |

ชุด Search (`/my-submissions/20`) แสดงว่าส่งแล้ว 0 ข้อ จึงไม่มีไฟล์โค้ดในสำเนานี้

## SPII

`spii/book-rental-kiosk-1` ถึง `spii/book-rental-kiosk-5` เก็บ `Main.java` จากโค้ดฉบับปัจจุบันที่แสดงในแท็บ “เขียนโค้ด” ของแต่ละงาน ไม่รวมประวัติเวอร์ชัน บล็อกออกแบบ หรือ Time Log งาน #6–#10 ยังล็อกในขณะรวบรวม

## หมายเหตุ

- ชื่อไฟล์ใน Skilltest ที่ระบบแสดงเป็น `main` หรือไม่มีนามสกุล ถูกตั้งเป็น `.java` ตามชื่อคลาสสาธารณะเมื่อมี
- แต่ละโฟลเดอร์เป็นสำเนาแยกจากกัน บางงานอาจต้องใช้ไฟล์ข้อมูลของโจทย์จึงจะรันได้ และโค้ดบางข้ออาจเป็นฉบับที่ยังทำไม่เสร็จ
- Repository นี้ตั้งค่าเป็น **private** และไม่รวมซอร์สโค้ดของตัวเว็บ
