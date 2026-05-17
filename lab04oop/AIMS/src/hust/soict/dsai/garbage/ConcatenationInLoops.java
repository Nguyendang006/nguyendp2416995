package hust.soict.dsai.garbage;

import java.util.Random;

public class ConcatenationInLoops {
    public static void main(String[] args){
        // + operation
        Random r = new Random(123);
        long start = System.currentTimeMillis();
        String s = "";
        for(int i = 0;i < 65536;i++){
            s += r.nextInt();
        }
        System.out.println(System.currentTimeMillis() - start);

        // StringBuilder operation
        r = new Random(123);
        start = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for(int i = 0;i < 65536;i++){
            sb.append(r.nextInt(2));
        }
        s = sb.toString();
        System.out.println(System.currentTimeMillis() - start);

        // StringBuffer operation
        r = new Random(123);
        start = System.currentTimeMillis();
        StringBuffer strbuf = new StringBuffer();
        for(int i = 0;i < 65536;i++){
            strbuf.append(r.nextInt(2));
        }
        System.out.println(System.currentTimeMillis() - start);
    }
}
