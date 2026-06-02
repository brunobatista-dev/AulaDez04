// Bruno Batista de Souza
// RA: 1261948820

public class App {
    public static void main(String[] args) {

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