package org.example;
import java.util.*;
import java.sql.SQLException;
public class Main {
    private static final Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        ConexionDB.probarConexion();
        int opcion;
        do {
            System.out.println("================================\n     CATALOGO DE PELICULAS\n================================\nPor favor elija una accion a ejecutar\n1. Crear pelicula\n2. Editar pelicula\n3. Listar peliculas\n4. Eliminar pelicula\n5. Filtrar por genero\n6. Ordenar por año\n0. Salir");
            opcion=numero("Ingrese una opción: ",0,6);
            try {
                switch(opcion) {
                    case 1: PeliculaDAO.crearPelicula(pedirPelicula(0)); System.out.println("Pelicula registrada correctamente."); break;
                    case 2: editar(); break;
                    case 3: mostrar(PeliculaDAO.obtenerTodasPeliculas()); break;
                    case 4: eliminar(); break;
                    case 5: mostrar(PeliculaDAO.filtrarPorGenero(texto("Ingrese genero a buscar: ",50))); break;
                    case 6: mostrar(PeliculaDAO.ordenarPorAnio(numero("1. Ascendente / 2. Descendente: ",1,2)==1)); break;
                    case 0: System.out.println("Hasta luego."); break;
                }
            } catch(SQLException e){ System.out.println("Error de base de datos: "+e.getMessage()); }
        } while(opcion!=0);
    }
    private static int numero(String mensaje,int min,int max){
        while(true){
            System.out.print(mensaje);
            try { int n=Integer.parseInt(input.nextLine().trim()); if(n>=min && n<=max) return n; } catch(NumberFormatException e){ /* volver a solicitar */ }
            System.out.println("Ingrese un numero entero entre "+min+" y "+max+".");
        }
    }
    private static String texto(String mensaje,int max){
        while(true){ System.out.print(mensaje); String s=input.nextLine().trim(); if(!s.isEmpty() && s.length()<=max) return s; System.out.println("Ingrese un texto no vacio de hasta "+max+" caracteres."); }
    }
    private static Pelicula pedirPelicula(int id){
        String titulo=texto("Ingrese titulo: ",150);
        String director=texto("Ingrese director: ",100);
        int anio=numero("Ingrese año de estreno: ",1,9999);
        String genero=texto("Ingrese genero: ",50);
        String formato;
        while(true){ formato=texto("Ingrese formato (DVD o Blu-ray): ",50); if(formato.equalsIgnoreCase("DVD")){ formato="DVD"; break; } if(formato.equalsIgnoreCase("Blu-ray")){ formato="Blu-ray"; break; } System.out.println("Formato no valido."); }
        return new Pelicula(id,titulo,director,anio,genero,formato);
    }
    private static void mostrar(List<Pelicula> lista){
        System.out.println("===== LISTADO DE PELICULAS =====");
        if(lista.isEmpty()) System.out.println("No se encontraron peliculas.");
        for(Pelicula p:lista) System.out.println(p);
    }
    private static Pelicula seleccionar() throws SQLException {
        mostrar(PeliculaDAO.obtenerTodasPeliculas());
        Pelicula p=PeliculaDAO.buscarPelicula(numero("Ingrese ID de la pelicula: ",1,Integer.MAX_VALUE));
        if(p==null) System.out.println("Pelicula no encontrada."); else System.out.println(p);
        return p;
    }
    private static void editar() throws SQLException {
        Pelicula p=seleccionar(); if(p==null) return;
        System.out.println("Ingrese los nuevos datos:");
        System.out.println(PeliculaDAO.actualizarPelicula(pedirPelicula(p.getId()))?"Pelicula actualizada correctamente.":"Pelicula no encontrada.");
    }
    private static void eliminar() throws SQLException {
        Pelicula p=seleccionar(); if(p==null) return;
        while(true){
            System.out.print("Confirma eliminar la pelicula? (S/N): "); String r=input.nextLine().trim();
            if(r.equalsIgnoreCase("N")){ System.out.println("Eliminacion cancelada."); return; }
            if(r.equalsIgnoreCase("S")){ System.out.println(PeliculaDAO.eliminarPelicula(p.getId())?"Pelicula eliminada correctamente.":"Pelicula no encontrada."); return; }
            System.out.println("Ingrese S o N.");
        }
    }
}
