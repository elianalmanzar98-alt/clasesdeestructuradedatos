using System;

class Nodo
{
    public int Dato;
    public Nodo? Siguiente;

    public Nodo(int dato)
    {
        Dato = dato;
        Siguiente = null;
    }
}

class ListaEnlazada
{
    private Nodo? cabeza;

    public void InsertarFinal(int dato)
    {
        Nodo nuevo = new Nodo(dato);

        if (cabeza == null)
        {
            cabeza = nuevo;
        }
        else
        {
            Nodo actual = cabeza;
            while (actual.Siguiente != null)
            {
                actual = actual.Siguiente;
            }
            actual.Siguiente = nuevo;
        }
    }

    public void InsertarDiferenciaEntreSignos()
    {
        if (cabeza == null)
            return;

        Nodo actual = cabeza;

        while (actual != null && actual.Siguiente != null)
        {
            
            if ((actual.Dato >= 0 && actual.Siguiente.Dato < 0) ||
                (actual.Dato < 0 && actual.Siguiente.Dato >= 0))
            {
                int diferencia = Math.Abs(actual.Dato - actual.Siguiente.Dato);

                Nodo nuevo = new Nodo(diferencia);

                
                nuevo.Siguiente = actual.Siguiente;
                actual.Siguiente = nuevo;

                
                actual = nuevo.Siguiente;
            }
            else
            {
                actual = actual.Siguiente!;
            }
        }
    }

    public void Mostrar()
    {
        Nodo? actual = cabeza;

        while (actual != null)
        {
            Console.Write(actual.Dato + " -> ");
            actual = actual.Siguiente;
        }
        Console.WriteLine("null");
    }
}

class Program
{
    static void Main(string[] args)
    {
        ListaEnlazada lista = new ListaEnlazada();

        Console.Write(" Cuantos numeros desea ingresar?: ");
        int n = int.Parse(Console.ReadLine() ?? "0");

        for (int i = 0; i < n; i++)
        {
            Console.Write("Ingrese numero " + (i + 1) + ": ");
            int valor = int.Parse(Console.ReadLine() ?? "0");
            lista.InsertarFinal(valor);
        }

        Console.WriteLine("\nLista original ingresada:");
        lista.Mostrar();

        lista.InsertarDiferenciaEntreSignos();

        Console.WriteLine("\nLista modificada: ");
        lista.Mostrar();
    }
}