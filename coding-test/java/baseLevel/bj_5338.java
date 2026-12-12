public class bj_5338 {
    public static void main(String[] args) {
        String frst = "       _.-;;-._";
        String second = "'-..-'|   ||   |";
        String third = "'-..-'|_.-;;-._|";
        String fourth = "'-..-'|   ||   |";
        String fifth = "'-..-'|_.-''-._|";

        String[] strs = new String[6];
        
        strs[0] = frst;
        strs[1] = second;
        strs[2] = third;
        strs[3] = fourth;
        strs[4] = fifth;

        new bj_5338().priting(strs);

        /* static으로 선언한 메서드 바로 선언 */
        pritingLines(strs);
    }


    private void priting(String[] strs) {
        
        for(int i = 1; i < strs.length; i++){
            System.out.println(strs[i-1]);
        }
    }

    private static void pritingLines(String[] lines) {
        /* 향상된 for문 사용해서 호출 */
        for(String line : lines){
            if(line != null)
                System.out.println(line);
        }
    }
}
