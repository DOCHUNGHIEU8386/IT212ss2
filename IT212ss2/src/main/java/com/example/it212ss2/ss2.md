Dưới đây là bài làm đầy đủ theo yêu cầu.

# BÀI 1: PHÂN TÍCH & LỰA CHỌN (LỰA CHỌN CÔNG CỤ TỐI ƯU & HẠN CHẾ CHUYỂN ĐỔI NGỮ CẢNH)

## Đáp án: C

### Phân tích vì sao phương án C là tối ưu nhất

Phương án C sử dụng đúng công cụ cho đúng loại công việc:

| Công việc                         | Công cụ phù hợp                   |
| --------------------------------- | --------------------------------- |
| Viết tài liệu API Guide           | Web Chat                          |
| Refactor lớp Book trên nhiều file | Agentic/Repository-wide Assistant |
| Sửa lỗi cú pháp nhỏ               | Inline Code Assistant             |

Điều này tối ưu hóa việc quản lý Context Window và giảm Context Switching.

#### 1. Viết tài liệu API Guide bằng Web Chat

Web Chat (ChatGPT, Claude...) có khả năng:

* Phân tích yêu cầu nghiệp vụ.
* Tạo tài liệu Markdown rõ ràng.
* Diễn đạt ngôn ngữ tự nhiên tốt.

Tác vụ này không cần truy cập toàn bộ source code dự án nên Web Chat là lựa chọn phù hợp.

#### 2. Refactor Book bằng Agentic Assistant

Việc cập nhật Book.java sẽ ảnh hưởng tới:

* BookService.java
* BookController.java
* BookRepository.java

Agentic Assistant có thể:

* Quét toàn bộ repository.
* Hiểu mối quan hệ giữa các file.
* Đồng bộ thay đổi xuyên suốt dự án.
* Giảm nguy cơ bỏ sót dependency.

Điều này tận dụng tối đa khả năng quản lý ngữ cảnh lớn của công cụ.

#### 3. Sửa lỗi cú pháp bằng Inline Assistant

Các lỗi như:

```java
String name = "Book"
```

thiếu dấu ;

hoặc

```java
int price = "100";
```

sai kiểu dữ liệu

chỉ cần xử lý ngay tại dòng hiện tại.

Inline Assistant:

* Có phản hồi tức thời.
* Không cần tải thêm ngữ cảnh.
* Không làm gián đoạn luồng làm việc.

### Lợi ích về Context Switching

Phương án C giảm đáng kể:

* Sao chép mã nguồn qua lại.
* Chuyển đổi giữa nhiều cửa sổ.
* Mất thời gian cung cấp lại ngữ cảnh cho AI.

Kết quả:

* Năng suất cao hơn.
* Ít lỗi hơn.
* Tận dụng thế mạnh từng công cụ.

---

## Nhược điểm phương án A

### Dùng Web Chat cho cả 3 tác vụ

Nhược điểm:

* Phải copy/paste liên tục giữa IDE và trình duyệt.
* Dễ mất ngữ cảnh dự án.
* Tốn Context Window khi phải gửi nhiều file.
* Refactor nhiều file rất dễ bỏ sót.

Ví dụ:

Muốn sửa Book.java liên quan tới 4 file:

```text
Book.java
BookService.java
BookController.java
BookRepository.java
```

Người dùng phải gửi toàn bộ nội dung cho AI.

Điều này gây:

* Mất thời gian.
* Tăng lỗi do thiếu ngữ cảnh.

---

## Nhược điểm phương án B

### Chỉ dùng Inline Assistant

Inline Assistant phù hợp cho:

* Auto complete.
* Quick Fix.

Nhưng không phù hợp cho:

#### Viết tài liệu API

Không mạnh về:

* Diễn giải nghiệp vụ.
* Tổ chức tài liệu dài.

#### Refactor quy mô lớn

Inline Assistant thường chỉ nhìn thấy:

* Một file.
* Một đoạn mã.

Không đủ ngữ cảnh để hiểu toàn bộ repository.

Kết quả:

* Dễ cập nhật không đồng bộ.
* Tạo lỗi dependency.

---

# BÀI 2: TỐI ƯU PROMPT (BẢO MẬT THÔNG TIN NHẠY CẢM)

## Prompt sau khi tối ưu

```text
Hãy viết lớp Java tên VNPayPaymentService dùng để xử lý thanh toán qua VNPay.

Yêu cầu bảo mật:

1. Tuyệt đối KHÔNG hardcode API Key, Secret Key hoặc bất kỳ thông tin nhạy cảm nào trong mã nguồn.

2. Secret Key phải được đọc từ Environment Variable bằng:
   System.getenv("VNPAY_HASH_SECRET")

3. Nếu biến môi trường không tồn tại, null hoặc rỗng thì phải ném IllegalStateException với thông báo rõ ràng.

4. Viết mã nguồn theo chuẩn Java hiện đại, dễ bảo trì.

5. Tạo phương thức tạo chữ ký HMAC SHA512 cho dữ liệu thanh toán.

6. Giải thích ngắn gọn lý do sử dụng Environment Variable thay vì hardcode khóa bí mật.

Hãy trả về mã nguồn hoàn chỉnh.
```

---

## Mã nguồn Java an toàn

```java
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

public class VNPayPaymentService {

    private final String hashSecret;

    public VNPayPaymentService() {
        this.hashSecret = System.getenv("VNPAY_HASH_SECRET");

        if (hashSecret == null || hashSecret.trim().isEmpty()) {
            throw new IllegalStateException(
                    "Environment variable VNPAY_HASH_SECRET is missing."
            );
        }
    }

    public String generateHmacSHA512(String data) {
        try {
            Mac mac = Mac.getInstance("HmacSHA512");

            SecretKeySpec secretKeySpec =
                    new SecretKeySpec(
                            hashSecret.getBytes(StandardCharsets.UTF_8),
                            "HmacSHA512"
                    );

            mac.init(secretKeySpec);

            byte[] bytes =
                    mac.doFinal(data.getBytes(StandardCharsets.UTF_8));

            StringBuilder hash = new StringBuilder();

            for (byte b : bytes) {
                hash.append(String.format("%02x", b));
            }

            return hash.toString();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to generate VNPay signature.",
                    e
            );
        }
    }
}
```

---

# BÀI 3: PHÁT HIỆN ẢO GIÁC AI (HALLUCINATION)

## Vì sao dễ xảy ra Hallucination?

AI hoạt động dựa trên xác suất dự đoán văn bản tiếp theo.

Khi người dùng đưa vào prompt:

```java
StringUtils.hasSpecialCharacters()
```

AI có thể suy luận rằng:

* StringUtils là thư viện nổi tiếng.
* Tên hàm nghe hợp lý.
* Có vẻ giống API thật.

Vì vậy AI dễ "bịa" ra phương thức này mặc dù nó không tồn tại.

Đây gọi là Hallucination.

Nguyên nhân:

1. Prompt chứa thông tin sai.
2. AI không tự kiểm chứng API.
3. Người dùng yêu cầu quá cụ thể về một phương thức không tồn tại.

---

## Prompt tối ưu

```text
Hãy viết hàm Java kiểm tra một chuỗi có chứa ký tự đặc biệt hay không.

Yêu cầu:

1. Chỉ sử dụng API chính thức của Java hoặc thư viện phổ biến đã được xác minh.

2. Không được sử dụng bất kỳ phương thức nào nếu không chắc chắn nó tồn tại.

3. Giải thích cơ sở kỹ thuật của giải pháp.

4. Nêu rõ lớp và phương thức được sử dụng thuộc thư viện nào.

5. Nếu dùng Regular Expression, hãy giải thích biểu thức regex.

6. Trích dẫn tài liệu Java chính thức hoặc tài liệu Apache Commons chính thức chứng minh API đó tồn tại.
```

---

## Mã nguồn Java

```java
import java.util.regex.Pattern;

public class StringValidator {

    private static final Pattern SPECIAL_CHARACTER_PATTERN =
            Pattern.compile("[^a-zA-Z0-9]");

    public static boolean hasSpecialCharacter(String input) {

        if (input == null) {
            return false;
        }

        return SPECIAL_CHARACTER_PATTERN
                .matcher(input)
                .find();
    }

    public static void main(String[] args) {

        System.out.println(hasSpecialCharacter("Hello123"));
        System.out.println(hasSpecialCharacter("Hello@123"));
    }
}
```

---

# BÀI 4: LIÊM CHÍNH HỌC THUẬT VÀ KIỂM CHỨNG ĐẦU RA

## Đáp án: B

### Lý do chọn B

Người học phải đóng vai trò:

* Kiểm chứng đầu ra AI.
* Hiểu giới hạn của AI.
* Tự chịu trách nhiệm với sản phẩm cuối cùng.

Trong lĩnh vực tài chính:

```java
double
```

không phù hợp vì tồn tại sai số biểu diễn nhị phân.

Ví dụ:

```java
0.1 + 0.2
```

kết quả:

```java
0.30000000000000004
```

Giải pháp chuẩn của Java:

```java
BigDecimal
```

Người học cần:

1. Tra cứu tài liệu chính thức.
2. Yêu cầu AI viết lại bằng BigDecimal.
3. Tự kiểm thử.
4. Xác nhận kết quả trước khi nộp.

Đây là biểu hiện của:

* Liêm chính học thuật.
* Tư duy phản biện.
* Trách nhiệm kỹ thuật.

---

## Nhược điểm phương án A

Sao chép nguyên văn code AI:

* Không kiểm chứng.
* Tin tưởng mù quáng.
* Vi phạm tinh thần học tập.

Dù test hiện tại có thể pass nhưng:

* Không đúng chuẩn tài chính.
* Tiềm ẩn lỗi thực tế.

---

## Nhược điểm phương án C

Đổi:

```java
double
```

thành

```java
float
```

còn tệ hơn vì:

* Float có độ chính xác thấp hơn.
* Không giải quyết bản chất vấn đề.

Đây là sửa đổi cảm tính, không dựa trên tiêu chuẩn kỹ thuật.

---

# BÀI 5: THIẾT KẾ QUY TRÌNH AI VERIFIER

## Ý tưởng quy trình 2 bước

Mục tiêu:

* Bước 1: AI sinh mã nguồn.
* Bước 2: AI khác đóng vai trò kiểm toán độc lập.

Quy trình này giúp:

* Giảm Hallucination.
* Phát hiện lỗi logic.
* Nâng cao độ tin cậy.

---

## Bước 1 - Prompt sinh mã nguồn

```text
Hãy viết lớp Java TicketValidator.

Quy tắc:

1. Ticket phải bắt đầu bằng "BUS-".

2. Theo sau là đúng 2 ký tự in hoa đại diện tỉnh/thành.

3. Theo sau là dấu "-".

4. Theo sau là 6 chữ số YYMMDD.

5. Ngày phải là ngày hợp lệ.

6. Ngày không được nằm trong quá khứ.

7. Xử lý:
   - null
   - chuỗi rỗng
   - ngày 32/13
   - sai định dạng

8. Sử dụng java.time.LocalDate.

9. Viết unit test minh họa.

10. Giải thích các trường hợp biên đã xử lý.
```

---

## Bước 2 - Prompt kiểm chứng độc lập

```text
Bạn là một Software Auditor độc lập.

Hãy kiểm tra đoạn mã Java dưới đây.

Yêu cầu:

1. Tìm lỗi logic.
2. Tìm lỗi xử lý ngày tháng.
3. Kiểm tra NullPointerException.
4. Kiểm tra regex.
5. Kiểm tra chuyển giao năm mới.
6. Kiểm tra múi giờ hệ thống.
7. Kiểm tra dữ liệu bất thường.
8. Đề xuất phiên bản tối ưu hơn.

Không được giả định code đúng.
Phải phản biện như đang review pull request production.
```

---

## Minh chứng hội thoại mẫu

### Bước 1

```text
User:
Hãy tạo TicketValidator theo yêu cầu.

AI:
Sinh mã TicketValidator sử dụng regex và LocalDate.
```

### Bước 2

```text
Auditor AI:

Phát hiện:

1. Regex đúng.

2. Ngày YYMMDD được parse bằng LocalDate.parse()
   nhưng chưa chỉ định DateTimeFormatter.

3. Có thể lỗi khi chuyển năm.

4. Chưa xử lý DateTimeParseException.

5. Cần kiểm tra null trước regex.
```

---

## Phiên bản tối ưu cuối cùng

```java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TicketValidator {

    private static final Pattern PATTERN =
            Pattern.compile("^BUS-([A-Z]{2})-(\\d{6})$");

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyMMdd")
                    .withResolverStyle(ResolverStyle.STRICT);

    public static boolean isValid(String ticketCode) {

        if (ticketCode == null || ticketCode.isBlank()) {
            return false;
        }

        Matcher matcher = PATTERN.matcher(ticketCode);

        if (!matcher.matches()) {
            return false;
        }

        String datePart = matcher.group(2);

        try {

            LocalDate travelDate =
                    LocalDate.parse(datePart, FORMATTER);

            return !travelDate.isBefore(LocalDate.now());

        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static void main(String[] args) {

        System.out.println(
                isValid("BUS-HN-260615")
        );
    }
}
```

