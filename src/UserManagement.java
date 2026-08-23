import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UserManagement {
    public static void main(String[] args) {

        final String EMAIL_REGEX = "[\\w.]+@\\w+\\.\\w{2,3}";
        final String PHONE_REGEX = "^0[35789]\\d{8}$";
        final String PASSWORD_REGEX = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[@#!&]).{8,}$";

        Scanner sc = new Scanner(System.in);

        String userName = "";
        String password = "";
        String phone = "";
        String email = "";

        int choice;
        do {
            do {
                try {
                    System.out.print("""
                        ****************** QUẢN LÝ NGƯỜI DÙNG *****************
                        1. Nhập thông tin người dùng
                        2. Chuẩn hóa họ tên
                        3. Kiểm tra email hợp lệ
                        4. Kiểm tra số điện thoại hợp lệ
                        5. Kiểm tra mật khẩu hợp lệ
                        6. Thoát
                        Lựa chọn của bạn:
                        """);
                    choice = Integer.parseInt(sc.nextLine());
                    if (choice < 1 || choice > 6) {
                        System.err.println("Vui lòng nhập giá trị 1-6");
                        continue;
                    }
                    break;

                } catch (NumberFormatException e) {
                    System.err.println("Vui lòng nhập giá trị 1-6");
                }
            } while (true);

            switch (choice) {
                // 1. Nhập thông tin người dùng
                case 1:
                    System.out.println("--- Nhập thông tin người dùng ---");
                    System.out.println("Nhập Họ và tên: ");
                    userName = sc.nextLine();
                    System.out.println("Nhập Email: ");
                    email = sc.nextLine();
                    System.out.println("Nhập số điện thoại: ");
                    phone = sc.nextLine();
                    System.out.println("Nhập mật khẩu: ");
                    password = sc.nextLine();
                    break;
                // 2. Chuẩn hóa họ tên
                case 2:
                    if (userName.isEmpty()) {
                        System.out.println("Chưa có họ tên người dùng");
                        break;
                    }
                    StringBuilder sb = new StringBuilder();

                    String[] nameWords = userName.trim().toUpperCase().split("\\s+");

                    for (String word : nameWords) {
                        if (!sb.isEmpty()) {
                            sb.append(" ");
                        }
                        sb.append(word.charAt(0)).append(word.substring(1).toLowerCase());
                    }
                    userName = sb.toString();
                    break;

                // 3. Kiểm tra email hợp lệ
                case 3:
                    if (email.isEmpty()) {
                        System.out.println("Chưa có email người dùng");
                        break;
                    }

                    Pattern emailPattern = Pattern.compile(EMAIL_REGEX);
                    Matcher emailMatcher = emailPattern.matcher(email);

                    if (emailMatcher.matches()) {
                        System.out.println("Email hợp lệ");
                    } else {
                        System.out.println("Email không hợp lệ");
                    }
                    break;
                // 4. Kiểm tra số điện thoại hợp lệ
                case 4:
                    if (phone.isEmpty()) {
                        System.out.println("Chưa có số điện người dùng");
                        break;
                    }

                    Pattern phonePattern = Pattern.compile(PHONE_REGEX);
                    Matcher phoneMatcher = phonePattern.matcher(phone);

                    if (phoneMatcher.matches()) {
                        System.out.println("Số điện thoại hợp lệ");
                    } else {
                        System.out.println("Số điện thoại không hợp lệ");
                    }
                    break;
                // 5. Kiểm tra mật khẩu hợp lệ
                case 5:
                    if (password.isEmpty()) {
                        System.out.println("Chưa có mật khẩu người dùng");
                        break;
                    }

                    Pattern passwordPattern = Pattern.compile(PASSWORD_REGEX);
                    Matcher passwordMatcher = passwordPattern.matcher(password);
                    if (passwordMatcher.matches()) {
                        System.out.println("Mật khẩu hợp lệ");
                    } else {
                        System.out.println("Mật khẩu không hợp lệ");
                    }
                    break;
                // 6. Thoát
                case 6:
                    System.out.println("Cảm ơn bạn đã dùng chương trình");
                    break;
                default:
                    System.out.println("Vui lòng nhập giá trị 1-6");
            }

        } while (choice != 6);

        sc.close();
    }
}
