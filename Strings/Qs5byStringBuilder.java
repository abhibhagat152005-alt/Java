package Strings;
public class Qs5byStringBuilder {

public static String compressString(String str) {
    StringBuilder sb = new StringBuilder("");

    for (int i = 0; i < str.length();i++) {
        int count = 1;

        while (i + 1 < str.length() && str.charAt(i) == str.charAt(i + 1)) {
            count++;
            i++;
        }

        sb.append(str.charAt(i));

        if (count > 1) {
            sb.append(count);
        }

        i++;
    }

    return sb.toString();
}
    public static void main(String[] args){
        String str = new String("aaabbcccdd");
        System.out.println(compressString(str));
    }
}
