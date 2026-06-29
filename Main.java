public class Main{
public static void main(String[] args) {
  nodo a1,a2,a;
  //subarbol izquierdo
  a1= arbolBinario.nuevoArbol(null,"jose",null);
  a2=arbolBinario.nuevoArbol(null,"patricia",null);
nodo izNodo= arbolBinario.nuevoArbol(a1,"leo" ,a2);

//subarbol derecho
    
a1= arbolBinario.nuevoArbol(null, "pedro", null);
a2=arbolBinario.nuevoArbol(null,"rosi",null);
nodo derNodo= arbolBinario.nuevoArbol(a1,"rocio", a2);

//raiz
a= arbolBinario.nuevoArbol(izNodo,"rosa", derNodo);
arbolBinario arbol= new arbolBinario(a);

arbol.preOrden(arbol.getraiz());



}
}