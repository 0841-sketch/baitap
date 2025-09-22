public class Solution {
    // Phương thức trả về chuỗi "Hello " + tên sinh viên
    public String printHello(String studentName) {
        return "Hello " + studentName;
    }

    // Hàm main
    public static void main(String[] args) {
        Solution s = new Solution();
        if (args.length > 0) {
            // lấy tên từ tham số dòng lệnh
            String studentName = args[0];
            System.out.println(s.printHello(studentName));
        } else {
            System.out.println("Vui lòng truyền tên sinh viên vào tham số dòng lệnh!");
        }
    }
}
