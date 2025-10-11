# Evaluación final transversal - Semana 9  
# 🖥️ ComputecEFT — Sistema de Gestión de Equipos de Venta

## 📌 Descripción del proyecto

**ComputecEFT** es una aplicación Java con interfaz gráfica que permite gestionar la venta de equipos computacionales (desktops y laptops) registrados en una base de datos MySQL. El sistema incluye funcionalidades para registrar clientes, equipos, usuarios y ventas, con una estructura de base de datos normalizada y una arquitectura Java modular.
El proyecto está diseñado con enfoque en mantenibilidad, validación de datos, separación de responsabilidades y reutilización de componentes. Actualmente se encuentra en versión 1.3, con mejoras en la lógica de ventas, aplicación de descuentos mediante patrón Decorator, persistencia del monto final, y visualización dinámica en la interfaz.


---

## 🗂️ Estructura del repositorio

```
Computec_EFT/
├── SistemaVomputec/                      # Proyecto Java (NetBeans, IntelliJ, etc.)
│   ├── src/
│   │   ├── app/                          # Clase principal
│   │   │   └── SistemaComputec.java
│   │   ├── dao/                          # DAO para Cliente, Equipo, Venta
│   │   │   ├── ClienteDAO.java
│   │   │   ├── EquipoDAO.java
│   │   │   ├── UsuarioDAO.java
│   │   │   └── VentaDAO.java
│   │   ├── decorator/                    # Lógica de descuentos
│   │   │   ├── Descuento.java
│   │   │   ├── DescuentoEstudiante.java
│   │   │   └── SinDescuento.java
│   │   ├── model/                        # Clases base
│   │   │   ├── Cliente.java
│   │   │   ├── Equipo.java
│   │   │   ├── EquipoDesktop.java
│   │   │   ├── EquipoLaptop.java
│   │   │   ├── FactorForma.java
│   │   │   ├── Usuario.java
│   │   │   └── Venta.java
│   │   ├── util/                         # ConexionDB, validadores, helpers
│   │   │   ├── ConexionDB.java
│   │   │   └── Mensajes.java
│   │   └── view/                         # MainFrame y formularios
│   │   │   ├── ClienteEditForm.java
│   │   │   ├── ClienteForm.java
│   │   │   ├── ClienteListForm.java
│   │   │   ├── EquipoEditForm.java
│   │   │   ├── EquipoForm.java
│   │   │   ├── EquipoListPanel.java
│   │   │   ├── FormularioBase.java
│   │   │   ├── LoginFrame.java
│   │   │   ├── MainFrame.java
│   │   │   ├── PanelBienvenida.java
│   │   │   ├── PanelListadoBase.java
│   │   │   ├── ReporteVentasPanel.java
│   │   │   ├── UsuarioForm.java
│   │   │   ├── UsuarioListPanel.java
│   │   │   ├── VentaForm.java
│   │   │   └── VentaListPanel.java
│   ├── nbproject/
│   ├── build.xml
│   └── manifest.mf
├── docs/                                 # Documentación técnica, UML, SQL, Javadoc
│   ├── UML_ComputecEFT/            
│   ├── Computec_DB.sql             
│   └── javadoc/                    
├── lib/                                  # Librerías externas (.jar)
└── README.md                             # Archivo de documentación principal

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

- 3 equipos desktop
- 2 equipos laptop
- 2 clientes registrados
- 2 usuarios registrados

### 👥 Usuarios de prueba

Estos usuarios están pre-cargados en la base de datos para facilitar el acceso y evaluación del sistema:

| Nombre         | Usuario       | Clave      | Rol            |
|----------------|---------------|------------|----------------|
| Pilar Ramírez  | pilar_admin   | admin123   | administrativo |
| Luis Pérez     | luis_ventas   | ventas123  | vendedor       |

- El usuario **administrativo** tiene acceso a gestión de equipos, usuarios y clientes.
- El usuario **vendedor** tiene acceso a registrar ventas y visualizar historial.

El script de creación se encuentra en [`docs/computec_db.sql`](docs/computec_db.sql).

---

## ✅ Funcionalidades implementadas (v1.3)
- Aplicación del **patrón Decorator** para descuentos:
  - `SinDescuento`, `DescuentoEstudiante`
- **Formulario de ventas** actualizado:
  - Checkbox para aplicar descuento estudiante (15%)
  - Cálculo dinámico del monto final con descuento
  - Visualización del monto final en la interfa
- **Login funcional** con validación de credenciales
- **Control de acceso** por rol (administrativo / vendedor)
- **MainFrame dinámico** con menú adaptado según el rol
- **Cierre de sesión** con retorno al LoginFrame
- **Salida del sistema** desde el menú
- **DAO completos** para Usuario, Cliente, Equipo y Venta
- **Conexión estable a MySQL** mediante `ConexionDB` con patrón Singleton
- **Formulario “Registrar cliente”** con validación de campos
- **Formulario “Registrar equipo”** con campos condicionales según tipo
- **Formulario “Registrar usuario”** accesible solo por administradores
- **Formulario “Registrar venta”** con selección de cliente y equipo
- **Listado de ventas con filtro** por tipo de equipo
- **Listados reutilizables** con `PanelListadoBase`
- **Visualización de equipos** con filtros por tipo
- **Edición de clientes y equipo**s con formularios dinámicos
- **Listado de usuarios** con búsqueda por nombre
- **Estructura modular y mantenible** con herencia y reutilización de formularios

## 🖥️ Funcionalidades en desarrollo

- **Visualización de equipos** con filtros por tipo y características
+ **Validación robusta** para evitar duplicados y errores de entrada
+ **Controladores intermedios** para desacoplar lógica de negocio

---

## 🧪 Pruebas unitarias

Se incluirán pruebas automatizadas con JUnit para validar:

- Inserción y recuperación de datos
- Validación de campos
- Flujo completo entre UI, DAO y base de datos

---

## 📐 Diagrama UML

El diagrama UML del sistema esta disponible en la carpeta [`docs/UML_ComputecEFT.png`](docs/UML_ComputecEFT.png), representando las clases principales del modelo, DAO, y flujo de interacción entre la interfaz gráfica y la base de datos.
![Diagrama UML](docs/UML_ComputecEFT.png)

---

## 📚 Documentación Javadoc

La documentación técnica generada con Javadoc esta disponible en la carpeta [`docs/javadoc/`](docs/javadoc/). 

---

## ⚙️ Requisitos técnicos

- **Java 8+**
- **MySQL 8.0+**
- **Driver JDBC MySQL** (`mysql-connector-java`)
- **IDE recomendado**: NetBeans, IntelliJ o Eclipse

---

## 🚀 Cómo ejecutar

1. Clona o descarga el repositorio.
2. Abre el proyecto `ComputecEFT` en tu IDE.
3. Asegúrate de tener MySQL corriendo y ejecuta el script `docs/Computec_DB.sql`.
4. Configura correctamente la clase `DatabaseConnection` con tus credenciales.
5. Ejecuta `ComputeApp.java` para iniciar la interfaz.

---

## 🧭 Próximos pasos

- Aplicar patrón Command para encapsular acciones como registrar venta y actualizar stock
- Implementar pruebas unitarias con JUnit
- Generar reportes de ventas por vendedor y por tipo de equipo

---

**Autor**: Miguel Vargas
**Versión actual**: 1.3
**Fecha**: Octubre 2025