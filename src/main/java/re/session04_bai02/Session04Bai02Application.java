package re.session04_bai02;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Session04Bai02Application {

    public static void main(String[] args) {
        SpringApplication.run(Session04Bai02Application.class, args);
    }
    /**
     * Tình huống tranh luận
     *  - Đồng nghiệp A nói: 'Dùng PUT /api/v1/orders vì chúng ta đang đưa dữ liệu lên server.'
     *  - Đồng nghiệp B phản bác: 'Phải dùng POST /api/v1/orders vì chúng ta đang tạo tài nguyên mới.'
     *  - Ai đúng? Và tại sao?
     *      * Đồng nghiệp B đúng vì POST dùng để tạo tài nguyên mới trong khi PUT chỉ để cập nhật lại dữ liệu cũ
     * So sánh post và put
     *   Mục đích:
     *      POST: Dùng để tạo mới tài nguyên
     *      PUT: Dùng để cập nhật hoặc thay thế tài nguyên đã tồn tại
     *   Idempotent (Tính lặp lại kết quả)
     *      POST (Không Idempotent): khi tạo POST mới thì thường sẽ tạo ra bản ghi mới khác nhau
     *      PUT (Idempotent): Gọi PUT nhiều lần đều sẽ cho ra cùng một kết quả
     *   Khi nào dùng:
     *      POST: khi muốn thêm tài nguyên mới mà chưa biết trước Id
     *      PUT: khi muốn cập nhật hoặc thay thế một tài nguyên cụ thể khi biết Id
     **/
}
