
package explicacionbin;

import javax.swing.JOptionPane;

public class ArbolBI 
{
   
    private nodo raiz;

    //constructor vacio, inicializa el apuntador raiz, condiciones iniciales de arbol binario
    public ArbolBI()
    {
    raiz=null;
    }
   
    //auxiliares
    Object info ;
    nodo q, aux; 
    String texto="";
    int cont=0;
    boolean sw;
 
 //metodo booleano para saber si el arbol esta vacio o no   
 public boolean Estavacio()
 {
        return raiz==null; //“ARBOL VACIO!!!“
 }//fin esta vacio
  
 /*existen muchas formas para la creación de arbol binario
 esta es una de muchas, nuestra forma parte de crear primero el nodo raiz y luego
 recursivamente se crean sus dos subramas*/
 //este metodo crea el nodo raiz unicamente
 public void CrearRaiz(Object info) 
    {   
       setRaiz(new nodo(null,info,null)); 
       q=getRaiz();
    }
    //fin crearRaiz
  
  
 /*este metodo recibe un apuntador y en esa posicion crea un nodo, es udado por 
 el metodo Insertar nodos*/
 public void IngresarHijos(nodo q) 
 {        
      info=JOptionPane.showInputDialog("Digite dato para el hijo de: "+q.getDato());
      aux=new nodo(null,info,null); 
    
 }//fin de ingresar hijo
 
 
/*este método recibe el apuntador y usando el metodo ingresar hijos, le da la opcion al 
 usuario de ingresar dato por izquierda(anterior) o por derecha(siguiente), aun no es
 metodo recursivo*/
 public void InsertarNodos(nodo q)
{
    int resp;
   resp=JOptionPane.showConfirmDialog(null,"Ingresar hijo izquierdo (Anterior) de "+q.getDato(),"Ingreso de datos",JOptionPane.YES_NO_OPTION);
   
   if (resp==JOptionPane.YES_OPTION)
   {
            IngresarHijos(q); 
            q.setAnt(aux); 
   }//fin si
   
   resp=JOptionPane.showConfirmDialog(null,"Ingresar hijo derecho (Siguiente) de "+q.getDato(),"Ingreso de datos",JOptionPane.YES_NO_OPTION);
   
   if (resp==JOptionPane.YES_OPTION)
   {
            IngresarHijos(q); 
            q.setSig(aux); 
   }//fin si
}//Fin InsertarNodos

 
 
//metodo recursivo para crear el arbol usa el metodo insertar nodos por izq o por der
    public void Crear(nodo q)
    {        
      //caso base o caso degenerado 
          if(q!=null) 
          {//este metodo esta en preorden
            InsertarNodos(q); 
            //llamada recursiva por la izquierda
            Crear(q.getAnt()) ;
            //llamada recursiva por la derecha
            Crear(q.getSig()) ;
          }// fin si
    }//fin crear
    
    
    
    /*este metodo es necesario para inicializar auxiliares porque si las incicia en el metodo recursivo
    es como si la estuvieran inicializando en un ciclo (obviamente hay mas formas)*/
    public void Inicializar()
    {
        texto=""; 
        cont=0;
        sw=false;
    }
    
    //retorna el contenido del arbol en una cadena en inorden
    public String InOrden(nodo q)
    {        
      
      //caso base o caso degenerado 
          
        if(q!=null) 
          {
             //llamada recursiva por la izquierda
            InOrden(q.getAnt()) ;//este metodo esta en preorden
            //raiz
            texto=texto+"( "+q.getDato()+" )"; 
            //llamada recursiva por la derecha
            InOrden(q.getSig()) ;
          }// fin si
          return texto;
    }//fin crear
    
    
    //retorna el contenido del arbol en una cadena en preorden
     public String PreOrden(nodo q)
    {        
      
      //caso base o caso degenerado 
          
        if(q!=null) 
          {
            //raiz
            texto=texto+"( "+q.getDato()+" )";
            //llamada recursiva por la izquierda
            PreOrden(q.getAnt()) ;//este metodo esta en preorden
            //llamada recursiva por la derecha
            PreOrden(q.getSig()) ;
          }// fin si
          return texto;
    }//fin preorden
    
     //retorna el contenido del arbol en una cadena en postorden
     public String PostOrden(nodo q)
    {        
      
      //caso base o caso degenerado 
          
        if(q!=null) 
          {
            //llamada recursiva por la izquierda
            PostOrden(q.getAnt()) ;//este metodo esta en preorden
            //llamada recursiva por la derecha
            PostOrden(q.getSig()) ;
            //raiz
            texto=texto+"( "+q.getDato()+" )";
          }// fin si
          return texto;
    }//fin postorden
     


 /*retorna verdadero si el apuntador que recibe esta apuntando a un nodo rama,
   o sea sus apuntadores izquierdo(anterior) y/o derecho(siguiente) NO son null*/
  public boolean EsRama(nodo q)
    {
      return !EsHoja(q) && q!=raiz;
    }

  
 /*retorna verdadero si el apuntador que recibe esta apuntando a un nodo terminal o nodo hoja,
   o sea sus apuntadores izquierdo(anterior) y derecho(siguiente) son null*/
  public boolean EsHoja(nodo q)
    {
        int sw=0;
        if(q.getAnt()==null && q.getSig()==null){
            sw=1;
        }else{
            return false;
        }
      return sw==1;
    }
    

    /**
     * @return the raiz
     */
    public nodo getRaiz() {
        return raiz;
    }

    /**
     * @param raiz the raiz to set
     */
    public void setRaiz(nodo raiz) {
        this.raiz = raiz;
    }

   
}//fin clase arbol BI
