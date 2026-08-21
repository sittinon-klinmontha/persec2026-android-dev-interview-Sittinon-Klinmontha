# Persec 2026 Android Developer Pre-Interview

คำตอบเขียนด้วย Kotlin แบบพื้นฐาน แยกไฟล์ตามหมายเลขข้อ และมี Unit Test สำหรับตรวจคำตอบ

## Folder structure

```text
src/
├── main/kotlin/
│   ├── Question1.kt   # ตรวจสอบวงเล็บ
│   ├── Question2.kt   # เรียง String แบบ Natural Sort
│   ├── Question3.kt   # Autocomplete
│   ├── Question4.kt   # Roman Numerals
│   ├── Question5.kt   # เรียงตัวเลขจากมากไปน้อย
│   ├── Question6.kt   # Tribonacci
│   └── Main.kt        # เรียกทุกข้อและแสดงผลใน Console
│
└── test/kotlin/
    ├── Question1Test.kt
    ├── Question2Test.kt
    ├── Question3Test.kt
    ├── Question4Test.kt
    ├── Question5Test.kt
    └── Question6Test.kt
```

## วิธีรัน Test

ต้องมี JDK 17 ขึ้นไป จากนั้นรัน:

```bash
./gradlew test --rerun-tasks --console=plain
```

เปิดรายงานผลได้ที่ `build/reports/tests/test/index.html`

## วิธีรันและดูผลลัพธ์ใน Console

```bash
./gradlew run
```

โปรแกรมจะเรียกตัวอย่างของทั้ง 6 ข้อและแสดง input/output ด้วย `println()` ที่ Console

## หมายเหตุข้อ 6

ตัวอย่าง `[2, 3, 1, 6, 9, 16]` ใน PDF บวกไม่ตรงกับนิยามผลรวม 3 ตัวก่อนหน้า คำตอบตามนิยามที่ถูกต้องคือ `[2, 3, 1, 6, 10, 17]`
