public class App {
    public static void main(String[] args) {
        // Criando e preenchendo o objeto conforme o exemplo
        Pet pet = new Pet();
        pet.nome = "Rex";
        pet.especie = "cachorro";
        pet.raca = "Labrador";
        pet.idade = 3;
        pet.peso = 28.5;

       
        pet.apresentar();
        
        System.out.println(); 

        
        pet.avaliarPeso(30.0); 
        pet.aniversario();    
    }
}