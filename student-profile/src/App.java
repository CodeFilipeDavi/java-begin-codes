public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Sistema de graduação");

        Estudante estudante1 = new Estudante(
            "João", 
            "Engenharia", 
            2025, 
            8.5);
    
        Estudante estudante2 = new Estudante(
        "Maria", 
        "Medicina", 
        2024, 
        6.5);

        estudante1.setAnoFormatura();
        estudante2.setAnoFormatura();
    
        }
    
}
