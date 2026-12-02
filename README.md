# CP353004 Software Engineering — Lab#3 (Activity 3.3: Working with collaborators)

โปรเจกต์กลุ่มสำหรับปฏิบัติการ **Lab#3: Configuration Management using Git** (กิจกรรมที่ 3.3: Working with collaborators)  
รายวิชา **CP353004 Software Engineering** ปีการศึกษา 2/2569 — วิทยาลัยการคอมพิวเตอร์ มหาวิทยาลัยขอนแก่น

## รายละเอียดโจทย์ (Fizz Buzz)

พัฒนาโปรแกรมภาษา Java ตามกระบวนการ **Test-Driven Development (TDD)** โดยใช้ **JUnit 5** สำหรับ Unit Testing ให้โปรแกรมแสดงผลตัวเลขจำนวนเต็ม `1–100` โดยมีเงื่อนไขดังนี้:

1. ตัวเลขที่เป็นผลคูณของ `3` ให้แสดงคำว่า `Fizz` แทนตัวเลขนั้น
2. ตัวเลขที่เป็นผลคูณของ `5` ให้แสดงคำว่า `Buzz` แทนตัวเลขนั้น
3. ตัวเลขที่เป็นผลคูณของทั้ง `3` และ `5` ให้แสดงคำว่า `FizzBuzz` แทนตัวเลขนั้น
4. ตัวเลขอื่น ๆ ที่ไม่เข้าเงื่อนไขข้างต้น ให้แสดงค่าตัวเลขตามปกติ

## สมาชิกในทีมและการแบ่งงาน

| รหัสนักศึกษา | ชื่อ - นามสกุล | Branch | ส่วนที่รับผิดชอบ (TDD + Java + JUnit) |
| :--- | :--- | :--- | :--- |
| `673380292-5` | นาย ศิฆรินทร์ อุปจันทร์ | `Sikarin_2925` | เงื่อนไข `FizzBuzz` (ผลคูณของทั้ง 3 และ 5), ตัวเลขทั่วไป และการรวมแสดงผล 1–100 |
| `673380301-0` | นาย แทนคุณ พันธ์นิกุล | `Thankhun_3010` | เงื่อนไข `Fizz` (ผลคูณของ 3) |
| `673380271-3` | นาย ธนภูมิ แทนทุมมา | `Thanaphum_2713` | เงื่อนไข `Buzz` (ผลคูณของ 5) |

## โครงสร้าง Repository

```text
.
├── README.md
├── AboutMyTeam/
│   └── TeamWorkflow.md        # ข้อมูลสมาชิกและขั้นตอนการทำงานร่วมกันของทีม
└── Project/                   # Source Code ภาษา Java + JUnit 5 (Maven)
    ├── pom.xml
    └── src/
        ├── main/java/com/kku/se/fizzbuzz/
        │   ├── FizzBuzz.java
        │   └── Main.java
        └── test/java/com/kku/se/fizzbuzz/
            └── FizzBuzzTest.java
```

## การรันทดสอบและรันโปรแกรม (Maven + Java 17+)

```bash
cd Project
mvn test
mvn compile exec:java -Dexec.mainClass="com.kku.se.fizzbuzz.Main"
```
