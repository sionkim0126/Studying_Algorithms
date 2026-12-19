import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;
import java.util.StringTokenizer;

public class bj_2420 {
    /*
    * 입력: 첫째 줄에 두 도메인의 유명도 N과 M이 주어진다. (-2,000,000,000 ≤ N, M ≤ 2,000,000,000)
    * 출력: 첫째 줄에 두 유명도의 차이 (|N-M|)을 출력한다. 
    */
    public static void main(String[] args) throws Exception {
        long result = routeA();
        System.out.print(result);
    } 

    private static long routeA() {
        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong();
        long b = sc.nextLong();

        long sum = Math.abs(a - b);

        sc.close();
        
        return sum;
    }

    private static long routeB() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long result = 0;
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        long a = Long.parseLong(st.nextToken());
        long b = Long.parseLong(st.nextToken());
        
        result = Math.abs(a-b);

        return result;
    }
}

/* 
자바 입력·출력 정리
방법 A) Scanner 방법
간단한 입력은 Scanner방법을 선택합니다.

1. java.util.Scanner;를 import
2. Scanner sc = new Scanner(System.in); 로 객체를 만듭니다.
3. nextInt(), next(), nextLine()으로 메서드의 값을 읽습니다.
 - nextInt(), nextLong(), nextDouble(), nextBoolean(): 각 타입에 맞는 값 읽기(범위,형식 불일치 시 InputMismatchException발생 가능)
 - next(): 공백 · 개행 기준으로 한단어(토큰)읽기
 - nextLine(): 개행(\n)을 통해 한줄 읽기
    
 - hasNextLine(): 더 읽을 줄이 있는지 확인(while 루프에서 EOF/입력 종료 처리용)
 4. sc.close();로 사용 종료 후 닫기

주의해야할 점
 - nextInt(), next()뒤에 바로 nextLine()혼용
    : nextInt(), next()뒤에 바로 nextLine()를 사용하면 버퍼에 남은 줄 바꿈 문자를 먼저 읽어 빈 문자열이 들어갈 수 있음
    *중간에 nextLine()을 한 번 호출해 비우거나, 아예 전부 nextLine()으로 받은 뒤 Integer.parseInt() 등으로 파싱하는 편이 깔끔합니다.*

 - sc.close() 주의
    : System.in을 감싼 Scanner를 닫으면 표준 입력 스트림 자체도 닫힐 수 있으므로, 큰 프로그램이나 테스트 환경에서는 닫기 시점을 신경 써야 합니다.

 - 문자(char) 입력
    : 별도의 nextChar()가 없으므로 sc.next().CharAt(0) 처럼 문자열에서 첫 글자를 꺼내 씁니다.

```
import java.util.Scanner; // 1. import

public class ScannerExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // 2. 객체 생성

        System.out.print("이름(한 단어): ");
        String word = sc.next(); // 공백 전까지 한 토큰

        System.out.print("나이: ");
        int age = sc.nextInt(); // 정수

        sc.nextLine(); // 3. 앞선 nextInt() 뒤에 남은 개행(\n) 비우기

        System.out.print("한 줄 메모: ");
        String line = sc.nextLine(); // 엔터 전까지 한 줄 전체

        System.out.println(word + " / " + age + " / " + line);
        sc.close(); // 4. 사용 종료 후 닫기
    }
}
``` 
*/
/*
방법 B) BufferedReader 사용하기
java.io 패키지의 BufferedReader와 InputStreamReader를 조합하면 버퍼를 사용해 입력속도를 높일 수 있습니다.
Scanner방법보다 속도 측면과 많은 데이터를 처리하기 유리합니다.

1. java.io 패키지 import
 - import java.io.BufferedReader;
 - import java.io.BufferedWriter;
 - import java.io.InputStreamReader;
 - import java.io.OutputStreamWriter;
2. 바이트 스트림(System.in)을 문자 스트림(InputStreamReader)객체로 감싼 뒤 BufferedReader에 넘긴다.
3. .readLine()을 사용하여 입력을 받습니다.

4. 공백 구분 자르기
 - StringTokenizer: Split() 보다 오버해드가 적어 코딩테스트에서 흔히 사용됩니다.
  1. StringTokenizer st = new StringTokenizer(br.readLine()); StringTokenizer객체로 입력을 받습니다.
  2. int a = Integer.ParseInt(st.nextToken()); 필요한 데이터 맞는 타입에 맞게 변형과 동시에 자리의 토큰을 받습니다.
 - .Split()사용: .Split(" ")으로 공백으로 자리기
  1. 

5. 출력
 - System.out.println(); 사용
 - BufferedWriter사용
  1. BufferedWriter wr = new BufferedWriter(new OutputStreamWriter(System.out));
  2. wr.write(s + "\n");
  3. wr.flush(): 남아있는 데이터 모두 추출
  4. wr.close(); 자원해제

```
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String line = br.readLine(); // 한 줄 입력 (Enter 기준)
        int n = Integer.parseInt(br.readLine()); // 숫자 변환

        System.out.println(line + " / " + n);
        br.close();
    }
}
```
*/