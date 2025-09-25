import javax.swing.*;
import java.io.*;
import java.math.*;
import java.util.*;


public class Principal {
    
    public  static  int[][] l;
    public  static  int[][] d;
    public  static  int j,i,k;
    public  static  boolean cneg=false;
    
    public static void main(String[]args)throws Exception{
       
        
        long tempoinicial=System.currentTimeMillis();
        
        int vertice=Integer.parseInt(JOptionPane.showInputDialog("Digite a Quantidade de Vértices Desejados:"));
        d=new int[vertice][vertice];
        l=new int[vertice][vertice];
        
        for(i=0;i<vertice;i++){
          for(j=0;j<vertice;j++){
              if(i==j){
                  l[i][j]=d[i][j]=999999;
              }else
              {
                  int valor=Integer.parseInt(JOptionPane.showInputDialog("Digite o Valor Desejado:"));
                   l[i][j]=d[i][j]=valor;
              }                      
          }        
        }
        
        
        for(k=0;k<vertice;k++){
            for(i=0;i<vertice;i++){
                for(j=0;j<vertice;j++){
                     if(l[k][i] + l[i][j]  <  l[i][k]){
                     l[i][j] = l[i][k] + l[k][j];
                     }
                }
            }
        }
        
        
        System.out.println("Matriz D:");
        for(i=0;i<vertice;i++){
            for(j=0;j<vertice;j++){
                System.out.print("\t"+d[i][j]+"\t");
            }
             System.out.println();
        }
        System.out.println();
        System.out.println();
        System.out.println("Matriz L:");
        for(i=0;i<vertice;i++){
            for(j=0;j<vertice;j++){
                System.out.print("\t"+l[i][j]+"\t");
            }
            System.out.println();
        }
        
        
        
     long tempofinal=System.currentTimeMillis();
     System.out.println("Tempo de Execução: "+ (tempoinicial-tempofinal)*-1 +" MS");
     
        
    }
} 
            
       
