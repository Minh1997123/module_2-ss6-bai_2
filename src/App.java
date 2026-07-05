import java.util.Scanner;
import java.util.regex.Pattern;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String name = "";
        String email = "";
        String phone = "";
        String passWord = "";
        String regexPhone = "^0\\d{9}}$";
        String regexEmail = "^[a-zA-Z0-9._\\-+]+@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}$";
        String regexPasswold = "";
        do {

            System.out.println("********************** QUẢN LÝ NGƯỜI DÙNG **********************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int select = Integer.parseInt(scanner.nextLine());

            switch (select) {
                case 1:
                    System.out.println("Mời nhập họ và tên: ");
                    name = scanner.nextLine();
                    System.out.println("Mời nhập số điện thoại: ");
                    phone = scanner.nextLine();
                    System.out.println("Mời nhập số email: ");
                    email = scanner.nextLine();
                    System.out.println("Mời nhập số password: ");
                    passWord = scanner.nextLine();
                    break;
                case 2:
                    if (name == "") {
                        System.out.println("Chưa có họ và tên.");
                    }
                    String nameNoSpace = name.trim();
                    String[] names = nameNoSpace.split("\\s+");
                    for (int i = 0; i < names.length; i++) {
                        String str = names[i];
                        String firstChar = str.split("")[0];
                        System.out.println(firstChar);
                        names[i] = str.replaceFirst(firstChar, firstChar.toUpperCase());
                    }
                    String newName = String.join(" ", names);
                    System.out.println("Họ tên sau khi được chuẩn hóa là: " + newName);
                    break;
                case 3:
                    if (email == "") {
                        System.out.println("Chua có email.");
                        break;
                    }
                    boolean isEmail = Pattern.matches(regexEmail, email);
                    if (isEmail) {
                        System.out.println("Email hợp lệ.");
                    } else {
                        System.out.println("Email không hợp lệ.");
                    }
                    break;
                case 4:
                    if (phone == "") {
                        System.out.println("Chua có email.");
                        break;
                    }
                    boolean isPhone = Pattern.matches(regexPhone, phone);
                    if (isPhone) {
                        System.out.println("Số điện thoại hợp lệ.");
                    } else {
                        System.out.println("Số điện thoại không hợp lệ.");
                    }
                    break;
                case 5:
                    if (passWord == "") {
                        System.out.println("Chua có email.");
                        break;
                    }
                    boolean isPassWord = Pattern.matches(regexPasswold, passWord);
                    if (isPassWord) {
                        System.out.println("Mật khẩu hợp lệ.");
                    } else {
                        System.out.println("Mật khẩu không hợp lệ.");
                    }
                    break;
                case 6:
                    System.out.println("Kết thúc chương trình.");
                    System.exit(0);
                    break;
                default:
                    break;
            }
        } while (true);
    }
}