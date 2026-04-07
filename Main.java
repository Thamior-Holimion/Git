public class Main{
    public static void main(String[] args) {
        char[] letter = new char[26];
        for (int i = 26 ,j = 0 ; i > 0; i-- ,j++) {
            letter[j] = (char) (Z - i + 1);
            System.out.printf("第%d个字母是%c " ,j + 1 ,letter[j]);
            System.out.println("修改");
        }

    }
}
