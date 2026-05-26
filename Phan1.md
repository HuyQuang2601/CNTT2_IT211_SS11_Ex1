# PHẦN 1 - PHÂN TÍCH LOGIC TÍNH PHÍ VẬN CHUYỂN

## 1. Phân tích lỗi tính phí cân nặng

### Quy tắc nghiệp vụ

- Phí cơ bản cho 1kg đầu tiên là 50.000 VND.
- Mỗi kg tiếp theo hoặc phân số của kg tính thêm 10.000 VND.

Ví dụ:

| Cân nặng | Phí đúng |
|----------|----------|
| 1kg | 50.000 |
| 1.5kg | 60.000 |
| 2.3kg | 70.000 |

---

## Đoạn code hiện tại

```java
weightFee = 50000 + (Math.floor(weightKg - 1) * 10000);
```

---

## Lỗi logic

Hệ thống đang sử dụng:

```java
Math.floor()
```

Hàm `floor()` làm tròn xuống.

Ví dụ:

### Trường hợp 1: 1.5kg

```java
weightKg - 1 = 0.5
Math.floor(0.5) = 0
```

=> Không cộng thêm phí.

Kết quả hệ thống:

```text
50.000 VND
```

Trong khi kết quả đúng phải là:

```text
60.000 VND
```

---

### Trường hợp 2: 2.3kg

```java
weightKg - 1 = 1.3
Math.floor(1.3) = 1
```

=> Chỉ cộng thêm 10.000.

Kết quả hệ thống:

```text
60.000 VND
```

Trong khi đúng phải là:

```text
70.000 VND
```

---

## Nguyên nhân

Do nghiệp vụ yêu cầu:

> "Mỗi kg tiếp theo hoặc phân số của kg"

Nên cần phải làm tròn lên bằng:

```java
Math.ceil()
```

---

## Cách sửa đúng

```java
weightFee = 50000 + (Math.ceil(weightKg - 1) * 10000);
```

---

# 2. Phân tích lỗi tính phí khoảng cách

## Quy tắc nghiệp vụ

- Dưới 10km: miễn phí khoảng cách.
- Từ 10km đến dưới 50km: 5.000 VND/km.
- Từ 50km trở lên: 4.000 VND/km.

---

## Đoạn code hiện tại

```java
if (distanceKm < 10) {
    distanceFee = 0;
} else if (distanceKm < 50) {
    distanceFee = distanceKm * 5000;
} else {
    distanceFee = distanceKm * 4000;
}
```

---

## Lỗi logic

Hệ thống đang nhân toàn bộ quãng đường với cùng một mức phí.

### Trường hợp 49km

```java
49 * 5000 = 245000
```

### Trường hợp 50km

```java
50 * 4000 = 200000
```

Kết quả:

| Khoảng cách | Phí hệ thống |
|-------------|--------------|
| 49km | 245.000 |
| 50km | 200.000 |

Điều này vô lý vì đi xa hơn nhưng phí lại giảm.

---

# Nguyên nhân

Code hiện tại không tính theo từng mốc khoảng cách.

Trong thực tế cần chia thành các đoạn:

- 10km đầu tiên miễn phí.
- Từ 10km → dưới 50km tính 5.000/km.
- Từ 50km trở đi tính 4.000/km.

---

# Cách tính đúng

## Ví dụ 50km

- 40km tiếp theo:

```text
40 × 5.000 = 200.000
```

- Không có phần vượt quá 50km.

Tổng:

```text
200.000 VND
```

---

## Ví dụ 60km

- 40km đầu:

```text
40 × 5.000 = 200.000
```

- 10km vượt quá 50:

```text
10 × 4.000 = 40.000
```

Tổng:

```text
240.000 VND
```

---

# Cách sửa đúng

```java
if (distanceKm < 10) {

    distanceFee = 0;

} else if (distanceKm < 50) {

    distanceFee = (distanceKm - 10) * 5000;

} else {

    distanceFee = 40 * 5000;
    distanceFee += (distanceKm - 50) * 4000;
}
```

---

# Kết luận

Hệ thống tính sai phí vận chuyển do:

1. Sử dụng `Math.floor()` thay vì `Math.ceil()` cho cân nặng số lẻ.
2. Không tính phí khoảng cách theo từng mốc khoảng cách.
3. Logic hiện tại gây ra sai lệch tại các giá trị biên như:
    - 1.5kg
    - 2.3kg
    - 49km
    - 50km

Sau khi sửa logic:

- Phí vận chuyển được tính chính xác.
- Các trường hợp biên được xử lý đúng.
- Tất cả test cases đều pass.