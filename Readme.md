# Evaluación final transversal - Semana 9  
# 🖥️ ComputecEFT — Sistema de Gestión de Equipos de Venta

## 📌 Descripción del proyecto

**ComputecEFT** es una aplicación Java con interfaz gráfica que permite gestionar la venta de equipos computacionales (desktops y laptops) registrados en una base de datos MySQL. El sistema incluye funcionalidades para registrar clientes, equipos, usuarios y ventas, con una estructura de base de datos normalizada y una arquitectura Java modular.

El proyecto está diseñado con enfoque en mantenibilidad, validación de datos, separación de responsabilidades y reutilización de componentes. Actualmente se encuentra en versión 1.4.1, con mejoras en la lógica de ventas, aplicación de descuentos mediante patrón Decorator, encapsulación de acciones con Command, generación de reportes en PDF, y visualización dinámica en la interfaz.

---

## 🗂️ Estructura del repositorio

```
Computec_EFT/
├── SistemaVomputec/                      
│   ├── src/
│   │   ├── app/                          
│   │   │   └── SistemaComputec.java
│   │   ├── command/                      
│   │   │   ├── ActualizarClienteCommand.java
│   │   │   ├── ActualizarEquipoCommand.java
│   │   │   ├── Command.java
│   │   │   ├── Invoker.java
│   │   │   ├── RegistrarClienteCommand.java
│   │   │   ├── RegistrarEquipoCommand.java
│   │   │   ├── RegistrarUsuarioCommand.java
│   │   │   └── RegistrarVentaCommand.java
│   │   ├── dao/                         
│   │   │   ├── ClienteDAO.java
│   │   │   ├── EquipoDAO.java
│   │   │   ├── UsuarioDAO.java
│   │   │   └── VentaDAO.java
│   │   ├── decorator/                 
│   │   │   ├── Descuento.java
│   │   │   ├── DescuentoEstudiante.java
│   │   │   └── SinDescuento.java
│   │   ├── model/                   
│   │   │   ├── Cliente.java
│   │   │   ├── Equipo.java
│   │   │   ├── EquipoDesktop.java
│   │   │   ├── EquipoLaptop.java
│   │   │   ├── FactorForma.java
│   │   │   ├── Usuario.java
│   │   │   └── Venta.java
│   │   ├── util/                         
│   │   │   ├── ConexionDB.java
│   │   │   ├── GeneradorReportePDFBox.java
│   │   │   └── Mensajes.java
│   │   └── view/                        
│   │       ├── ClienteEditForm.java
│   │       ├── ClienteForm.java
│   │       ├── ClienteListForm.java
│   │       ├── EquipoEditForm.java
│   │       ├── EquipoForm.java
│   │       ├── EquipoListPanel.java
│   │       ├── FormularioBase.java
│   │       ├── LoginFrame.java
│   │       ├── MainFrame.java
│   │       ├── PanelBienvenida.java
│   │       ├── PanelListadoBase.java
│   │       ├── ReporteVentasPanel.java
│   │       ├── UsuarioForm.java
│   │       ├── UsuarioListPanel.java
│   │       ├── VentaForm.java
│   │       └── VentaListPanel.java
│   ├── test/
│   │   └── dao/                       
│   │       ├── ClienteDAOTest.java
│   │       ├── EquipoDAOTest.java
│   │       ├── UsuarioDAOTest.java
│   │       └── VentaDAOTest.java
│   ├── nbproject/
│   ├── build.xml
│   └── manifest.mf
├── docs/                               
│   ├── javadoc/     
│   ├── Computec_DB.sql          
│   ├── UML_ComputecEFT.png             
│   └── UML_ComputecEFT_horizontal.png                  
├── lib/                             
└── README.md                            

```

---

## 🗄️ Base de datos

- **Nombre**: `computec`
- **Tablas**:
  - `usuario`
  - `cliente`
  - `equipo`
  - `desktop_detalle`
  - `laptop_detalle`
  - `venta`

### Campos clave

- usuario: incluye `nombre`, `usuario`, `clave`, `rol`
- equipo: incluye `modelo`, `cpu`, `disco`, `unidad_disco`, `ram_gb, precio`, `tipo`
- cliente: incluye `rut`, `nombre_completo`, `direccion`, `comuna`, `correo`, `telefono`
- venta: registra `rut_cliente`, `id_equipo`, `fecha_venta`, `id_usuario`, `monto_venta`


### Datos iniciales

- 5 equipos (3 desktop, 2 laptop)
- 2 clientes registrados
- 3 usuarios con roles diferenciados

### 👥 Usuarios de prueba

Estos usuarios están pre-cargados en la base de datos para facilitar el acceso y evaluación del sistema:

| Nombre         | Usuario        | Clave      | Rol            |
|----------------|----------------|------------|----------------|
| Pilar Mamani   | pilar_admin    | admin123   | administrativo |
| Miguel Vargas  | miguel_ventas  | ventas123  | vendedor       |
| Camila Rojas   | camila_ventas  | ventas321  | vendedor       |

- El usuario **administrativo** tiene acceso a gestión de equipos, usuarios y clientes.
- El usuario **vendedor** tiene acceso a registrar ventas y visualizar historial.

El script de creación se encuentra en [`docs/computec_db.sql`](docs/computec_db.sql).

---

## ✅ Funcionalidades implementadas (v1.4.1)
- **Seguridad y acceso**
  - Login funcional con validación de credenciales
  - Control de acceso por rol (administrativo / vendedor)
  - Menú dinámico en `MainFrame` según el rol
  - Cierre de sesión y salida del sistema
- **Arquitectura y patrones**
  - Singleton: conexión única a la base de datos (`ConexionDB`)
  - Command: encapsulación de acciones como registrar y actualizar entidades
  - Decorator: lógica de descuentos aplicables en ventas
- **Gestión de datos**
  - Formularios para registrar, editar y listar:
    - Clientes, equipos, usuarios, ventas
  - Validación obligatoria de campos
  - Campos condicionales según tipo de equipo (desktop/laptop)
  - Paneles reutilizables con `PanelListadoBase`
- **Reportes**
  - Listado de ventas con filtro por tipo de equipo
  - Reporte de resumen de ventas (cantidad y monto total)
  - Exportación a PDF con `GeneradorReportePDFBox`
- **Pruebas**
  - Pruebas unitarias con JUnit para DAOs
  - Validación de inserción, búsqueda y eliminación

## 🖥️ Funcionalidades en desarrollo

- **Pruebas de integración** para verificar flujo de ejecución completo
- **Administración de descuentos** mediante un formulario que permita definir descuentos por tipo, asi como activarlos y desactivarlos según la necesidad
- **Gestión avanzada de usuarios** permitiendo la edición de usuarios existentes, la eliminación, asi como también activar o desactivar temporalmente usuarios

---

## 📐 Diagrama UML

El diagrama UML del sistema esta disponible en la carpeta [`docs/UML_ComputecEFT.png`](docs/UML_ComputecEFT.png), representando las clases principales del modelo, DAO, y flujo de interacción entre la interfaz gráfica y la base de datos.
![Diagrama UML](docs/UML_ComputecEFT.png)

---

## 📚 Documentación Javadoc

La documentación técnica generada con Javadoc esta disponible en la carpeta [`docs/javadoc/`](docs/javadoc/). 

---

## 📋 Gestión del proyecto

Puedes revisar el tablero de planificación y seguimiento en Trello aquí:  
👉 [Panel de Trello - Computec_EFT](https://trello.com/b/vgAuWYx1)

---

## ⚙️ Requisitos técnicos

- **Java 8+**
- **MySQL 8.0+**
- **IDE recomendado**: NetBeans, IntelliJ o Eclipse
- **Librerías requeridas:**
  - boxable-1.5.jar
  - guava-31.1-jre.jar
  - hamcrest-core-1.3.jar
  - jcalendar-1.4.jar
  - junit-4.13.2.jar
  - mysql-connector-j-9.4.0.jar
  - pdfbox-app-2.0.35.jar
  - slf4j-api-1.7.36.jar

Las librerías están incluidas en la carpeta `/lib` si es que se necesitara cargarlas de forma manual.

---

## 🚀 Cómo ejecutar

1. Clona o descarga el repositorio.
2. Abre el proyecto `ComputecEFT` en tu IDE.
3. Asegúrate de tener MySQL corriendo y ejecuta el script `docs/Computec_DB.sql`.
4. Configura correctamente la clase `DatabaseConnection` con tus credenciales.
5. Ejecuta `SistemaComputec.java` para iniciar la interfaz.

---

## 🧭 Próximos pasos

- Implementar pruebas de integración
- Mejorar control de errores y mensajes al usuario

---

- **Autor**: Miguel Vargas
- **Versión actual**: 1.4.1
- **Fecha**: Octubre 2025