public class Questao_6 {
    public class Main {

        public static void converter() throws Exception {
            try {
                Integer.parseInt("abc");
            } catch (NumberFormatException e) {
                throw new Exception("Erro na conversão", e);
            }
        }

        public static void main(String[] args) {
            try {
                converter();
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("Causa: " + e.getCause());
            }
        }
    }
}
