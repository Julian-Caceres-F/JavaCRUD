Catálogo de Películas LJM



Descripción del proyecto



Sistema de gestión de un catálogo de películas desarrollado en Java, utilizando PostgreSQL como base de datos y Docker como entorno de ejecución de la base de datos.



El sistema permite administrar películas mediante un menú interactivo de consola, aplicando las operaciones CRUD (Create, Read, Update y Delete).



Tecnologías utilizadas



Java 26



IntelliJ IDEA



Apache Maven



PostgreSQL 17



Docker Desktop



JDBC



Git y GitHub



Funcionalidades



Crear película.



Editar película.



Listar películas.



Eliminar película con confirmación.



Filtrar películas por género.



Ordenar películas por año de estreno de forma ascendente o descendente.



Estructura del programa



Main.java: menú principal, interacción con el usuario y validación de datos.



ConexionDB.java: conexión con PostgreSQL mediante JDBC.



Pelicula.java: modelo de datos de las películas.



PeliculaDAO.java: operaciones y consultas SQL.



peliculas.sql: respaldo de la estructura y los registros de la base de datos.



pom.xml: configuración de Maven y dependencias.



Base de datos



Nombre: peliculas\_db



Tabla: peliculas



Campo



Tipo de dato



id



SERIAL PRIMARY KEY



titulo



VARCHAR(150)



director



VARCHAR(100)



anio\_estreno



INTEGER



genero



VARCHAR(50)



formato



VARCHAR(50)



Instalación y ejecución



Clonar el repositorio de GitHub.



Instalar Java 26, IntelliJ IDEA y Docker Desktop.



Crear un contenedor PostgreSQL 17 con el nombre postgres-peliculas, utilizando el puerto 5432, el usuario postgres y la base de datos peliculas\_db.



Importar el archivo peliculas.sql en una base de datos vacía.



Abrir el proyecto Maven en IntelliJ IDEA.



Configurar la variable de entorno DB\_PASSWORD con la contraseña del contenedor PostgreSQL.



Ejecutar Main.java.



Seguridad y validaciones



El sistema utiliza PreparedStatement para ejecutar consultas parametrizadas y prevenir inyecciones SQL. La contraseña de la base de datos se obtiene mediante una variable de entorno, evitando almacenarla directamente en el código fuente.



También incorpora validaciones de campos vacíos, datos numéricos, formatos de películas e identificadores inexistentes.



Estado del proyecto



Sistema CRUD desarrollado y probado, con sus seis funcionalidades operativas.



Proyecto académico de Ingeniería en Informática — AIEP.

