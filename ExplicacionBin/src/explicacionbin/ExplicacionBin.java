
package explicacionbin;

import javax.swing.JOptionPane;


public class ExplicacionBin {


    public static void main(String[] args) 
    {
       //instanciar la clase arbol bi
        ArbolBI obja=new ArbolBI();
        
        //se crea el nodo al que apunta raiz
        obja.CrearRaiz(JOptionPane.showInputDialog("Digite dato para la raiz: "));
        obja.Crear(obja.getRaiz());
        //debe hacer los metodos recursivos que falta desarrollar en el menu
        int op,c;
        do{
        op=Integer.parseInt(JOptionPane.showInputDialog("MENU ARBOLES \n"
                + "1. Inorden\n"
                + "2. PostOrden\n"
                + "3. Preorden\n"
                + "4. Peso\n"
                + "5. Hermanos\n"
                + "6. Numero de nodos\n"
                + "7. Hijos Izquierdos\n"
                + "8. Ansestros de un nodo\n"
                + "9. Altura\n"
                + "10.Insertar Hoja\n"
                + "11.\n"
                + "15. Terminar"));
        switch(op)
        {
            case 1:obja.Inicializar();
                   JOptionPane.showMessageDialog(null,"el  arbol en inorden es:  "+obja.InOrden(obja.getRaiz()));
                   break;
           
            case 2:obja.Inicializar();
                   JOptionPane.showMessageDialog(null,"el  arbol en postorden es:  "+obja.PostOrden(obja.getRaiz()));
                   break;
               
            case 3:obja.Inicializar();
                   JOptionPane.showMessageDialog(null,"el  arbol en preorden es:  "+obja.PreOrden(obja.getRaiz()));
                   break;
            case 4:obja.Inicializar();
                   
                  break;  
            case 5:obja.Inicializar();
                   
                  break; 
            case 6:obja.Inicializar();
                  
                  break;       
           
        }//fin caso
        
        }while(op<12);
        
    }//fin main
    
        
    
    
}//fin exolicacion de bin
