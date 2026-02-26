
package parqueadero;

import javax.swing.JOptionPane;

public class ArbolBI 
{
   
    private Nodo raiz;

    //constructor vacio, inicializa el apuntador raiz, condiciones iniciales de arbol binario
    public ArbolBI()
    {
    raiz=null;
    }
   
    //auxiliares
    Object info ;
    Nodo q, aux; 
    String texto="",id;
    int cont=0;
    boolean sw;
    Empleado objE=new Empleado();//para el ingreso de datos
    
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
       setRaiz(new Nodo(null,info,null)); 
       q=getRaiz();
    }
    //fin crearRaiz
  
  
 /*este metodo recibe un apuntador y en esa posicion crea un nodo, es udado por 
 el metodo Insertar nodos*/
 public void IngresarHijos(Nodo q, Pila pturnos) 
 {       
      objE=new Empleado();
      id=Validaciones.LeerString("id del empleado para el empleado de: "+q.getDato());
      objE=objE.IngresarDatos(id, pturnos);
      aux=new Nodo(null,objE,null); 
    
 }//fin de ingresar hijo
 
 
/*este método recibe el apuntador y usando el metodo ingresar hijos, le da la opcion al 
 usuario de ingresar dato por izquierda(anterior) o por derecha(siguiente), aun no es
 metodo recursivo*/
 public void InsertarNodos(Nodo q, Pila pturnos)
{
    int resp;
   resp=JOptionPane.showConfirmDialog(null,"Ingresar empleado izquierdo (Anterior) de "+((Empleado)q.getDato()).Nombre,"Ingreso de datos",JOptionPane.YES_NO_OPTION);
   
   if (resp==JOptionPane.YES_OPTION)
   {
            IngresarHijos(q,pturnos); 
            q.setAnterior(aux); 
   }//fin si
   
   resp=JOptionPane.showConfirmDialog(null,"Ingresar empleado derecho (Siguiente) de "+((Empleado)q.getDato()).Nombre,"Ingreso de datos",JOptionPane.YES_NO_OPTION);
   
   if (resp==JOptionPane.YES_OPTION)
   {
            IngresarHijos(q,pturnos); 
            q.setSiguiente(aux); 
   }//fin si
}//Fin InsertarNodos

 
 
//metodo recursivo para crear el arbol usa el metodo insertar nodos por izq o por der
    public void Crear(Nodo q,Pila pturnos)
    {        
      //caso base o caso degenerado 
          if(q!=null) 
          {//este metodo esta en preorden
            InsertarNodos(q,pturnos); 
            //llamada recursiva por la izquierda
            Crear(q.getAnterior(),pturnos) ;
            //llamada recursiva por la derecha
            Crear(q.getSiguiente(),pturnos) ;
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
    public String InOrden(Nodo q)
    {        
      
      //caso base o caso degenerado 
          
        if(q!=null) 
          {
             //llamada recursiva por la izquierda
            InOrden(q.getAnterior()) ;//este metodo esta en preorden
            //raiz
            texto=texto+"( "+q.getDato()+" )\n"; 
            //llamada recursiva por la derecha
            InOrden(q.getSiguiente()) ;
          }// fin si
          return texto;
    }//fin crear
    
    
    //retorna el contenido del arbol en una cadena en preorden
     public String PreOrden(Nodo q)
    {        
      
      //caso base o caso degenerado 
          
        if(q!=null) 
          {
            //raiz
            texto=texto+"( "+q.getDato()+" )\n";
            //llamada recursiva por la izquierda
            PreOrden(q.getAnterior()) ;//este metodo esta en preorden
            //llamada recursiva por la derecha
            PreOrden(q.getSiguiente()) ;
          }// fin si
          return texto;
    }//fin preorden
    
     //retorna el contenido del arbol en una cadena en postorden
     public String PostOrden(Nodo q)
    {        
      
      //caso base o caso degenerado 
          
        if(q!=null) 
          {
            //llamada recursiva por la izquierda
            PostOrden(q.getAnterior()) ;//este metodo esta en preorden
            //llamada recursiva por la derecha
            PostOrden(q.getSiguiente()) ;
            //raiz
            texto=texto+"( "+q.getDato()+" )\n";
          }// fin si
          return texto;
    }//fin postorden
     


 /*retorna verdadero si el apuntador que recibe esta apuntando a un nodo rama,
   o sea sus apuntadores izquierdo(anterior) y/o derecho(siguiente) NO son null*/
  public boolean EsRama(Nodo q)
    {
      return !EsHoja(q) && q!=raiz;
    }

  
 /*retorna verdadero si el apuntador que recibe esta apuntando a un nodo terminal o nodo hoja,
   o sea sus apuntadores izquierdo(anterior) y derecho(siguiente) son null*/
  public boolean EsHoja(Nodo q)
    {
        int sw=0;
        if(q.getAnterior()==null && q.getSiguiente()==null){
            sw=1;
        }else{
            return false;
        }
      return sw==1;
    }
   
  /*retorna un contador con el numero de nodos del arbol*/
public int NumeroElementos(Nodo q)
{
    // caso base:
    if(q == null)
        return 0;
   // 1 + sub arbol izquierdo + sub arbol derecho
    return 1 + NumeroElementos(q.getAnterior()) + NumeroElementos(q.getSiguiente());

}//hay que probarlo en ejecucion
 
public int Peso(Nodo q)
{
    // caso base:
    if(q == null)
        return 0;
   // //verificar que sea hoja
    if (EsHoja(q)!= false) 
        return 1;
    return Peso(q.getAnterior()) + Peso(q.getSiguiente());
}


//prueba de escritorio para tener un organigrama inicial
public void PruebaEscritorioCrearAdministradorRaiz(Nodo q)//primera parte creacion de raiz
{
    objE=new Empleado("1070","Isabella","Castro","341-7891235","chavela@yahoo","Pellegrini404","Administrador","03N");
    CrearRaiz(objE);
}
 public void PruebaEscritorioOrganigrama(Nodo q)//segunda parte - arbol completo de 8 nodos
 {
    q.setAnterior(new Nodo(null,new Empleado("1010","Lucía","Mendoza","351-7894562","Lucha@gmail","CalleFlores123","Gerente","02O"),null));//empleado izq de administrador 
    q.setSiguiente(new Nodo(null,new Empleado("1020","Mateo","Ríos","11-6543210","Teo@gmail","AvLibertad456","Supervisor","02O"),null));//empleado der de administrador
    
    q.getAnterior().setAnterior(new Nodo(null,new Empleado("1050","Camila","Herrera","Carrera20","Kami@gmail","Carrera20","Cajero","03D"),null));//empleado izq de gerente
    q.getAnterior().setSiguiente(new Nodo(null,new Empleado("1000","Javier","Rocha","376-4567891","Roca@gmail","Sarmiento707","Cajero","02O"),null));//empleado der de gerente
    
    q.getSiguiente().setAnterior(new Nodo(null,new Empleado("1030","Valeria","Soto","261-8529630","Vale@hotmail","SanMartín789","Operario","01N"),null));//empleado izq de supervisor
    q.getSiguiente().setSiguiente(new Nodo(null,new Empleado("1060","Alejandro","Morales","221-4561237","Alecho@gmail","Calle7-303","Operario","03N"),null));//empleado der de supervisor
    
    q.getSiguiente().getAnterior().setAnterior(new Nodo(null,new Empleado("1040","Santiago","Vega","299-7412580","vegano@yahoo","Belgrano101","Lavador","02N"),null));//empleado izq de operario
        
 }

  
    /**
     * @return the raiz
     */
    public Nodo getRaiz() {
        return raiz;
    }

    /**
     * @param raiz the raiz to set
     */
    public void setRaiz(Nodo raiz) {
        this.raiz = raiz;
    }

   
}//fin clase arbol BI
