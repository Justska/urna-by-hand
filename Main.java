import java.util.Scanner;

class Main {
    public static void main(String[] args) {
    int v1=0;
    int v2=0;
    int v3=0;
    int c=0;
    int Dec= 0;
        Scanner tecrado = new Scanner(System.in);
    System.out.println("Faça o seu voto, V1, V2 ou V3, decide ai tmj flw slc pdc mn e 8 cancela");
     Dec = tecrado.nextInt();

    
    while (Dec!=8){
          if (Dec==1){
              v1+=1;
               System.out.println("Faça o seu voto, V1, V2 ou V3, decide ai tmj flw slc pdc mn e 8 cancela");
     Dec = tecrado.nextInt();
          }
          else if (Dec==2){
              v2+=1;
               System.out.println("Faça o seu voto, V1, V2 ou V3, decide ai tmj flw slc pdc mn e 8 cancela");
     Dec = tecrado.nextInt();
          }
          else if (Dec==3){
              v2+=1;
               System.out.println("Faça o seu voto, V1, V2 ou V3, decide ai tmj flw slc pdc mn e 8 cancela");
     Dec = tecrado.nextInt();
          }
          else {
              System.out.println("numero incompativel com opções listadas");
               System.out.println("Faça o seu voto, V1, V2 ou V3, decide ai tmj flw slc pdc mn e 8 cancela");
     Dec = tecrado.nextInt();
          }
    }
        int total= v1+v2+v3;
    System.out.println("votacao encerrada, total de votos:"+total);
    System.out.println("total de votos V1:"+v1);
    System.out.println("total de votos V2:"+v2);
    System.out.println("total de votos V3:"+v3);
        
    }
}
