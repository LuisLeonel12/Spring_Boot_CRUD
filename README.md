# **CRUD using Spring Boot and Java**

It is a full **REST API** built with Java and Spring Boot to manage all key warehouse operations **(Inventory, Products, and Locations)**. Essentially, it is a functional **CRUD** that uses **MySQL** to control the entry, location, and exit of products in real time.




## **Features**

- **Control de Usuarios y Roles:** Solo la gente correcta puede tocar el inventario. Implementado con roles para permisos de acceso.
- **Entradas y Salidas Transaccionales:** Endpoints dedicados para registrar cada Entrada y Salida de producto. ¡Stock siempre correcto!
- **Inventario y Stock:** Control en tiempo real del stock disponible.
- **Gestión de Ubicaciones:** Define las coordenadas de tu almacén (pasillo, estante, nivel) para una localización rápida de productos.
- **Reportes en PDF:** Generación de informes clave (como el inventario actual o movimientos) listos para la gerencia.
- **MySQL como DB principal:** Usamos Spring Data JPA para que todos los registros (stock, transacciones, usuarios) se manejen de forma súper confiable.


## **Tech Stack**

**Backend:** Java, Spring Boot

**Persistencia(base de datos):** MySQL,Spring Data JPA

**Testing:** JUnit 5 / Mockito
