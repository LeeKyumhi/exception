public class FinallyDemo {
    public static void main(String[] args) {
        System.out.println("최종 결과: " + test());
    }

    static int test() {
        try {
            System.out.println("1. try 블록 실행, 100을 반환 예정");
            return 100;
        } finally {
            System.out.println("2. finally 블록 실행 (return보다 먼저!)");
        }
    }
}