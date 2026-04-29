 
 // Hélio Cassimiro de Souza Neto
 // Matrícula: 1261940735
 
 public class App {

 public static double calcularMedia(int num[]){

 double soma = 0;
 double media = 0;

     for (int i = 0; i < num.length; i++){
     soma = soma + num[i]; 
     media = soma / num.length;   
     } 

  System.out.printf("Média: %.2f" , media);
  return media;
 }

     public static void main(String[] args) throws Exception {
        
     int num[] = {4, 6, 8, 10, 20, 13, 5};   
     calcularMedia(num);

     }
 }
