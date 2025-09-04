public class Decisao {

    public static void main(String[] args){

        String nome1 = "Joana";
        String nome2 = "Joana";
        int idade1 = 19;
        int idade2 = 50;

        if(idade1 == idade2){
            System.out.println("Valores iguais");
        }else{
            System.out.println("Valores distintos");
        }

        if (nome1.equalsIgnoreCase(nome2)){
            System.out.println("Nomes iguais");
        }else{
            System.out.println("Nomes distintos");
        }
    }
    
}
