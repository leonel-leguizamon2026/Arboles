public class arbolBinario {
    private nodo raiz;

    public arbolBinario(){
        raiz=null;
    }
    public arbolBinario(nodo raiz){
        this.raiz=raiz;
    }
public nodo getraiz(){
    return raiz;
}
public boolean esVacio(){
    return raiz == null;
}
public void preOrden(nodo r){
    if(r != null){
        System.out.println(r.getdato());
        preOrden(r.getIzquierdo());
        preOrden(r.getDerecho());
    }
}
public static nodo nuevoArbol(nodo izqNodo, Object dato,nodo derNodo){
    return new nodo(izqNodo, dato, derNodo);
}
}
