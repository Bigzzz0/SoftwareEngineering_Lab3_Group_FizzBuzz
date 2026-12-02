# Team Workflow — Fizz Buzz (Lab#3 Activity 3.3)

## 1. สมาชิกในทีมและความรับผิดชอบ

| ลำดับ | รหัสนักศึกษา | ชื่อ - นามสกุล | ชื่อ Branch | หน้าที่ความรับผิดชอบ |
| :---: | :--- | :--- | :--- | :--- |
| 1 | `673380292-5` | นาย ศิฆรินทร์ อุปจันทร์ (Sikarin Uppachan) | `Sikarin_2925` | เงื่อนไข `FizzBuzz` (ผลคูณของทั้ง 3 และ 5) + ตัวเลขทั่วไป + โครงสร้างหลักและการแสดงผล 1–100 |
| 2 | `673380301-0` | นาย แทนคุณ พันธ์นิกุล (Thankhun Phannikun) | `Thankhun_3010` | เงื่อนไข `Fizz` (ผลคูณของ 3) |
| 3 | `673380271-3` | นาย ธนภูมิ แทนทุมมา (Thanaphum Thaenthumma) | `Thanaphum_2713` | เงื่อนไข `Buzz` (ผลคูณของ 5) |

---

## 2. แผนผังกระบวนการทำงานร่วมกัน (Git Branch & TDD Workflow)

```mermaid
gitGraph
    commit id: "Initial README & Project"
    commit id: "Created TeamWorkflow.md"
    branch Sikarin_2925
    branch Thankhun_3010
    branch Thanaphum_2713
    checkout Sikarin_2925
    commit id: "RED: FizzBuzz JUnit tests"
    commit id: "GREEN: FizzBuzz logic"
    commit id: "Add About_Author.md (Sikarin)"
    checkout main
    merge Sikarin_2925 id: "Merge FizzBuzz into main"
    checkout Thankhun_3010
    commit id: "RED: Fizz JUnit tests"
    commit id: "GREEN: Fizz logic"
    commit id: "Add About_Author.md (Thankhun)"
    checkout main
    merge Thankhun_3010 id: "Merge Fizz & resolve conflicts"
    checkout Thanaphum_2713
    commit id: "RED: Buzz JUnit tests"
    commit id: "GREEN: Buzz logic"
    commit id: "Add About_Author.md (Thanaphum)"
    checkout main
    merge Thanaphum_2713 id: "Merge Buzz & resolve conflicts"
```

---

## 3. ขั้นตอนการทำงานร่วมกันของทีม

1. **เตรียม Repository และสิทธิ์การเข้าถึง**
   - สร้าง Team Repository บน GitHub และเพิ่มสมาชิกทั้ง 3 คนเป็น Collaborators (`Settings > Collaborators`)
   - ตั้งค่า `README.md`, โฟลเดอร์ `AboutMyTeam/TeamWorkflow.md` และโครงสร้างโปรเจกต์ Java + JUnit 5 ในโฟลเดอร์ `Project/` บน Branch `main`
   - สร้าง Branch แยกสำหรับสมาชิกแต่ละคน (`Sikarin_2925`, `Thankhun_3010`, `Thanaphum_2713`)

2. **ดึงงานและสลับไปยัง Branch ของตนเอง**
   - สมาชิกแต่ละคนสั่ง `git clone <URL ของ Team Repo>` ลงเครื่องตนเอง
   - สลับไปทำงานเฉพาะบน Branch ของตนเองเท่านั้น (`git checkout <ชื่อจริง_รหัส4ตัวท้าย>`) ห้ามแก้ไขโค้ดบน `main` โดยตรง

3. **พัฒนาโปรแกรมแบบ Test-Driven Development (TDD)**
   - **Red**: เขียน JUnit Test ใน `Project/src/test/java/com/kku/se/fizzbuzz/FizzBuzzTest.java` สำหรับเงื่อนไขที่รับผิดชอบก่อน แล้วรันให้ทดสอบไม่ผ่าน
   - **Green**: เขียนโค้ด Java ใน `Project/src/main/java/com/kku/se/fizzbuzz/FizzBuzz.java` ให้ผ่าน Test ทั้งหมด
   - **Refactor**: ปรับปรุงโครงสร้างโค้ดให้อ่านง่ายและไม่มีความซ้ำซ้อนโดย Test ยังผ่านครบถ้วน

4. **สร้างไฟล์แนะนำตัว (`About_Author.md`)**
   - บน Branch ของตนเอง ให้สร้างไฟล์ `About_Author.md` และคัดลอกข้อมูลจาก `Startfile.txt` (จากกิจกรรมที่ 3.1) มาใส่ให้เรียบร้อย

5. **ตรวจสอบ, Commit, Push และ Merge เข้า `main` ทีละคน**
   - รัน `mvn test` เพื่อตรวจสอบว่า JUnit Test ผ่านทั้งหมดก่อน Commit และ Push Branch ของตนเองขึ้น GitHub
   - ลำดับการ Merge เข้า `main`:
     1. **`Sikarin_2925`** Merge เข้า `main` ก่อน (เงื่อนไข `FizzBuzz` + ตัวเลขทั่วไป)
     2. **`Thankhun_3010`** ดึง `main` ล่าสุดไปอัปเดต (`git pull origin main` / merge `main`) เพื่อแก้ Conflict (ถ้ามีใน `FizzBuzz.java`, `FizzBuzzTest.java`, `About_Author.md`) รัน Test ให้ผ่าน แล้วค่อย Merge เข้า `main`
     3. **`Thanaphum_2713`** ดึง `main` ล่าสุดไปอัปเดต แก้ Conflict ร่วมกันในทีม รัน Test ให้ครบทั้ง 3 เงื่อนไข (`1–100`) แล้ว Merge เข้า `main` เป็นลำดับสุดท้าย
