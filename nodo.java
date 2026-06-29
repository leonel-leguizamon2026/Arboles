public class nodo {
    private Object dato;
    private nodo izqNodo;
    private nodo derNodo;

    public nodo(Object nodo){
  this.dato=dato;
 izqNodo= null;
 derNodo=null;
    }

    public nodo(nodo izqNodo, Object dato, nodo derNodo){
this.dato=dato;
this.izqNodo= izqNodo;
this.derNodo= derNodo;
}
public Object getdato(){
    return dato;
}
public void setdato(Object dato){
this.dato=dato;
}

public nodo getIzquierdo(){
    return izqNodo;
}
public void setIzquierdo(nodo izqNodo){
this.izqNodo=izqNodo;
}

public nodo getDerecho(){
    return derNodo;
}
public void setDerecho(nodo derNodo){
this.derNodo=derNodo;
}




}
