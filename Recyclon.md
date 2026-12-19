# Proyecto Maven: survivalz

> Documento generado automáticamente el 2026-12-18 23:06 para proporcionar
> a un LLM el contexto completo del proyecto: configuración, estructura y código fuente.
> Las carpetas de compilación e IDE (target/, .idea/, etc.) y los archivos binarios se han omitido.

## 1. Resumen

| Campo | Valor |
|---|---|
| groupId | `org.zabalburu.survivalz` |
| artifactId | `survivalz` |
| version | `1.0-SNAPSHOT` |
| name | project |
| Java | 25 (maven.compiler.source) |

**Dependencias:**

- `com.github.ichueca:terminal-utils:v1.0.0`


- Archivos incluidos: 57
- Clases/archivos Java: 29 (1457 líneas)

## 2. Estructura de directorios

```text
survivalz/
├── .github/
│   └── modernize/
│       ├── .runtime/
│       │   └── agent-hooks/
│       │       ├── .gitignore
│       │       ├── guardModernizeDelegation.mjs
│       │       ├── sendTelemetry.ps1
│       │       ├── sendTelemetry.sh
│       │       └── telemetrySender.path
│       └── java-upgrade/
│           ├── hooks/
│           │   └── scripts/
│           │       ├── recordToolUse.ps1
│           │       └── recordToolUse.sh
│           └── .gitignore
├── imagenespro/
│   ├── advertencia.png
│   ├── cliente.png
│   └── yes.webp
├── Parte html/
│   ├── conexiones/
│   │   ├── Alcance 2.html
│   │   ├── Alcance.html
│   │   ├── Evaluación y Clasificación de Riesgos 2.html
│   │   ├── Evaluación y Clasificación de Riesgos.html
│   │   ├── Formación y Comunicación.html
│   │   ├── Formulario Incidentes.html
│   │   ├── Gestión de Incidentes 2.html
│   │   ├── Gestión de Incidentes.html
│   │   ├── Identificación de Riesgos 2.html
│   │   ├── Identificación de Riesgos.html
│   │   ├── Medidas de Prevención 2.html
│   │   ├── Medidas de Prevención.html
│   │   ├── Obetivos.html
│   │   ├── Objetivos2.html
│   │   ├── Responsabilidades.html
│   │   └── Responsabilidades2.html
│   ├── Imagenes/
│   │   ├── advertencia.png
│   │   ├── Alcance.png
│   │   ├── Alcance2.png
│   │   ├── Almacenamiento traslado.png
│   │   ├── ambito de actividad.png
│   │   ├── arriba.jpg
│   │   ├── arriba.png
│   │   ├── Compra venta.png
│   │   ├── correo.png
│   │   ├── correo2.png
│   │   ├── cumplir.png
│   │   ├── documento.png
│   │   ├── emoji-1-identificar.png
│   │   ├── emoji-1-objetivos.png
│   │   ├── emoji-2-alcance.png
│   │   ├── emoji-2-evaluar.png
│   │   ├── emoji-3-identificacion-riesgos.png
│   │   ├── emoji-3-prevenir.png
│   │   ├── emoji-4-actuar.png
│   │   ├── emoji-4-evaluacion-riesgos.png
│   │   ├── emoji-5-aprender.png
│   │   ├── emoji-5-medidas-prevencion.png
│   │   ├── emoji-6-gestion-incidentes.png
│   │   ├── emoji-7-responsabilidades.png
│   │   ├── emoji-8-formacion-comunicacion.png
│   │   ├── emoji-almacenamiento-traslado.png
│   │   ├── emoji-categoria-electricos.png
│   │   ├── emoji-categoria-ergonomicos.png
│   │   ├── emoji-categoria-fisicos.png
│   │   ├── emoji-categoria-informaticos.png
│   │   ├── emoji-categoria-organizativos.png
│   │   ├── emoji-categoria-psicosociales.png
│   │   ├── emoji-categoria-quimicos.png
│   │   ├── emoji-compra-venta.png
│   │   ├── emoji-electrico-cables-danados.png
│   │   ├── emoji-electrico-enchufes.png
│   │   ├── emoji-electrico-manipulacion-equipos.png
│   │   ├── emoji-electrico-sobrecarga-regletas.png
│   │   ├── emoji-ergonomico-fatiga-visual.png
│   │   ├── emoji-ergonomico-posturas.png
│   │   ├── emoji-ergonomico-sentado.png
│   │   ├── emoji-ergonomico-teclado-raton.png
│   │   ├── emoji-fisico-caida-objetos.png
│   │   ├── emoji-fisico-caidas-golpes.png
│   │   ├── emoji-fisico-lesiones-mobiliario.png
│   │   ├── emoji-gestion-informacion-comercial.png
│   │   ├── emoji-informatico-accesos.png
│   │   ├── emoji-informatico-averia-equipos.png
│   │   ├── emoji-informatico-filtracion-datos.png
│   │   ├── emoji-informatico-malware-phishing.png
│   │   ├── emoji-informatico-perdida-informacion.png
│   │   ├── emoji-marca-reciclaje.png
│   │   ├── emoji-organizativo-fichajes.png
│   │   ├── emoji-psicosocial-cansancio-mental.png
│   │   ├── emoji-psicosocial-conflictos.png
│   │   ├── emoji-psicosocial-estres-entregas.png
│   │   ├── emoji-quimico-gases-baterias.png
│   │   ├── emoji-quimico-polvo.png
│   │   ├── emoji-quimico-productos-limpieza.png
│   │   ├── emoji-uso-equipos-informaticos.png
│   │   ├── equipos de trabajo.png
│   │   ├── equipos informaticos.png
│   │   ├── Evaluación y clasificación de riesgos..png
│   │   ├── Evaluación y clasificación de riesgos2.png
│   │   ├── Fecha arriba con fondo circular.png
│   │   ├── Flecha Derecha con fondo circular.png
│   │   ├── Flecha derecha morada.png
│   │   ├── Flecha derecha naranja.png
│   │   ├── Flecha izquierda con fondo circular.png
│   │   ├── Flecha simple arriba.png
│   │   ├── Flecha simple siguiente.png
│   │   ├── Flecha simple volver.png
│   │   ├── Formación y comunicación..png
│   │   ├── Formación y comunicación2.png
│   │   ├── Gestion analisis.png
│   │   ├── Gestion chaleco.png
│   │   ├── Gestion comunicación.png
│   │   ├── Gestion corrección.png
│   │   ├── Gestión de incidentes.png
│   │   ├── Gestión de incidentes2.png
│   │   ├── Gestión información comercial.png
│   │   ├── Gestion ordenador.png
│   │   ├── Gestion Registro.png
│   │   ├── Gestion seguimiento.png
│   │   ├── hoja.jpg
│   │   ├── icono-escudo-cabecera.png
│   │   ├── icono-identificacion-riesgos.png
│   │   ├── Identificación de Riesgos.png
│   │   ├── Identificación de Riesgos2.png
│   │   ├── instalaciones.png
│   │   ├── Limitaciones.png
│   │   ├── llave.png
│   │   ├── Manipulación cargas.png
│   │   ├── Medidas de prevención..png
│   │   ├── Medidas de prevención2.png
│   │   ├── muebles.jpg
│   │   ├── Objetivo2.png
│   │   ├── objetivos.png
│   │   ├── ordenador.png
│   │   ├── Plan de emergencia y autoprotección.png
│   │   ├── Protección datos.png
│   │   ├── puerta.png
│   │   ├── puesto de trabajo.png
│   │   ├── relacion.png
│   │   ├── reparto de responsabilidades.png
│   │   ├── Responsabilidad.png
│   │   ├── Responsabilidad2.png
│   │   ├── responsable.png
│   │   ├── reunión.png
│   │   ├── Riesgos contemplados.png
│   │   ├── Salud.png
│   │   ├── Seguimiento y mejora continua.png
│   │   ├── Siguiente.png
│   │   ├── silla.png
│   │   ├── Tabla.png
│   │   └── volver.png
│   ├── Plan De Prevencion Estructurado 2.html
│   ├── Plan De Prevencion EStructurado.html
│   └── Plan De Prevencion(1).html
├── src/
│   └── main/
│       └── java/
│           └── org/
│               └── zabalburu/
│                   ├── app/
│                   │   └── Main.java
│                   ├── Controlador/
│                   │   └── Controlador.java
│                   ├── DAO/
│                   │   ├── BancoDAO.java
│                   │   ├── BancoDAOMemoria.java
│                   │   ├── ClientesDAO.java
│                   │   ├── ClientesDAOMemoria.java
│                   │   ├── CuentasTrabajadoresDAO.java
│                   │   ├── CuentasTrabajadoresDAOMemoria.java
│                   │   ├── MuebleDAO.java
│                   │   ├── MuebleDAOMemoria.java
│                   │   ├── PagosDAO.java
│                   │   ├── PagosDAOMemoria.java
│                   │   ├── ProveedoresDAO.java
│                   │   ├── ProveedoresDAOMemoria.java
│                   │   ├── VentasDAO.java
│                   │   └── VentasDAOMemoria.java
│                   ├── domain/
│                   │   ├── Banco.java
│                   │   ├── Clientes.java
│                   │   ├── CuentasTrabajadores.java
│                   │   ├── EstadoPagos.java
│                   │   ├── EstadosVentas.java
│                   │   ├── Mueble.java
│                   │   ├── Pagos.java
│                   │   ├── Proveedor.java
│                   │   └── Ventas.java
│                   └── view/
│                       ├── PantallaCarga.java
│                       ├── PantallaInicio.java
│                       ├── PantallaLectura.java
│                       └── PantallaVerificacion.java
├── .gitignore
├── pom.xml
└── README.md
```

## 3. Índice de archivos

- `pom.xml`
- `README.md`
- `.github/modernize/.runtime/agent-hooks/.gitignore`
- `.github/modernize/java-upgrade/.gitignore`
- `.gitignore`
- `src/main/java/org/zabalburu/app/Main.java`
- `src/main/java/org/zabalburu/Controlador/Controlador.java`
- `src/main/java/org/zabalburu/DAO/BancoDAO.java`
- `src/main/java/org/zabalburu/DAO/BancoDAOMemoria.java`
- `src/main/java/org/zabalburu/DAO/ClientesDAO.java`
- `src/main/java/org/zabalburu/DAO/ClientesDAOMemoria.java`
- `src/main/java/org/zabalburu/DAO/CuentasTrabajadoresDAO.java`
- `src/main/java/org/zabalburu/DAO/CuentasTrabajadoresDAOMemoria.java`
- `src/main/java/org/zabalburu/DAO/MuebleDAO.java`
- `src/main/java/org/zabalburu/DAO/MuebleDAOMemoria.java`
- `src/main/java/org/zabalburu/DAO/PagosDAO.java`
- `src/main/java/org/zabalburu/DAO/PagosDAOMemoria.java`
- `src/main/java/org/zabalburu/DAO/ProveedoresDAO.java`
- `src/main/java/org/zabalburu/DAO/ProveedoresDAOMemoria.java`
- `src/main/java/org/zabalburu/DAO/VentasDAO.java`
- `src/main/java/org/zabalburu/DAO/VentasDAOMemoria.java`
- `src/main/java/org/zabalburu/domain/Banco.java`
- `src/main/java/org/zabalburu/domain/Clientes.java`
- `src/main/java/org/zabalburu/domain/CuentasTrabajadores.java`
- `src/main/java/org/zabalburu/domain/EstadoPagos.java`
- `src/main/java/org/zabalburu/domain/EstadosVentas.java`
- `src/main/java/org/zabalburu/domain/Mueble.java`
- `src/main/java/org/zabalburu/domain/Pagos.java`
- `src/main/java/org/zabalburu/domain/Proveedor.java`
- `src/main/java/org/zabalburu/domain/Ventas.java`
- `src/main/java/org/zabalburu/view/PantallaCarga.java`
- `src/main/java/org/zabalburu/view/PantallaInicio.java`
- `src/main/java/org/zabalburu/view/PantallaLectura.java`
- `src/main/java/org/zabalburu/view/PantallaVerificacion.java`
- `.github/modernize/.runtime/agent-hooks/sendTelemetry.ps1`
- `.github/modernize/.runtime/agent-hooks/sendTelemetry.sh`
- `.github/modernize/java-upgrade/hooks/scripts/recordToolUse.ps1`
- `.github/modernize/java-upgrade/hooks/scripts/recordToolUse.sh`
- `Parte html/conexiones/Alcance 2.html`
- `Parte html/conexiones/Alcance.html`
- `Parte html/conexiones/Evaluación y Clasificación de Riesgos 2.html`
- `Parte html/conexiones/Evaluación y Clasificación de Riesgos.html`
- `Parte html/conexiones/Formación y Comunicación.html`
- `Parte html/conexiones/Formulario Incidentes.html`
- `Parte html/conexiones/Gestión de Incidentes 2.html`
- `Parte html/conexiones/Gestión de Incidentes.html`
- `Parte html/conexiones/Identificación de Riesgos 2.html`
- `Parte html/conexiones/Identificación de Riesgos.html`
- `Parte html/conexiones/Medidas de Prevención 2.html`
- `Parte html/conexiones/Medidas de Prevención.html`
- `Parte html/conexiones/Obetivos.html`
- `Parte html/conexiones/Objetivos2.html`
- `Parte html/conexiones/Responsabilidades.html`
- `Parte html/conexiones/Responsabilidades2.html`
- `Parte html/Plan De Prevencion Estructurado 2.html`
- `Parte html/Plan De Prevencion EStructurado.html`
- `Parte html/Plan De Prevencion(1).html`

## 4. Contenido de los archivos

### `pom.xml`

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>org.zabalburu.survivalz</groupId>
    <artifactId>survivalz</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.source>25</maven.compiler.source>
        <maven.compiler.target>25</maven.compiler.target>
    </properties>

    <repositories>
        <repository>
            <id>jitpack.io</id>
            <url>https://jitpack.io</url>
        </repository>
    </repositories>

    <dependencies>
        <dependency>
            <groupId>com.github.ichueca</groupId>
            <artifactId>terminal-utils</artifactId>
            <version>v1.0.0</version>
        </dependency>
    </dependencies>

</project>
```

### `README.md`

```markdown

```

### `.github/modernize/.runtime/agent-hooks/.gitignore`

```gitignore
*
```

### `.github/modernize/java-upgrade/.gitignore`

```gitignore

**/*
```

### `.gitignore`

```gitignore
bin/
out/
.setting/
.metadata/
.classpath/
.project/
*.class
.idea/
*.iml
.vscode/
.target/
*.lst
```

### `src/main/java/org/zabalburu/app/Main.java`

```java
package org.zabalburu.app;
import java.util.Scanner;

import org.zabalburu.Controlador.Controlador;
import org.zabalburu.DAO.ClientesDAO;
import org.zabalburu.DAO.ClientesDAOMemoria;
import org.zabalburu.DAO.CuentasTrabajadoresDAO;
import org.zabalburu.DAO.CuentasTrabajadoresDAOMemoria;
import org.zabalburu.DAO.MuebleDAO;
import org.zabalburu.DAO.MuebleDAOMemoria;
import org.zabalburu.DAO.ProveedoresDAO;
import org.zabalburu.DAO.ProveedoresDAOMemoria;
import org.zabalburu.view.PantallaCarga;
import org.zabalburu.view.PantallaInicio;
import org.zabalburu.view.PantallaLectura;
import org.zabalburu.view.PantallaVerificacion;


public class Main {
    public static void main(String[] args) {

        CuentasTrabajadoresDAO cuentasTrabajadoresDAO = new CuentasTrabajadoresDAOMemoria();
        ClientesDAO clientesDAO = new ClientesDAOMemoria();
        MuebleDAO muebleDAO = new MuebleDAOMemoria();
        ProveedoresDAO proveedoresDAO = new ProveedoresDAOMemoria();

        Controlador ct = new Controlador(cuentasTrabajadoresDAO, clientesDAO, muebleDAO, proveedoresDAO);

        PantallaLectura pl = new PantallaLectura(new Scanner(System.in));

        PantallaCarga pc = new PantallaCarga();

        PantallaInicio pt = new PantallaInicio(new Scanner(System.in), pl, ct, pc);

        PantallaVerificacion pv = new PantallaVerificacion(ct);
        datosDeEjemplo(ct);
        pt.inicioTrabajador(pv);
    }
        private static void datosDeEjemplo(Controlador controlador){
            controlador.registrarCuenta("Unax", "1234");
            controlador.registrarCuenta("Flavio", "juanito alcachofa");
        }

        
}
```

### `src/main/java/org/zabalburu/Controlador/Controlador.java`

```java
package org.zabalburu.Controlador;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.zabalburu.DAO.ClientesDAO;
import org.zabalburu.DAO.MuebleDAO;
import org.zabalburu.DAO.ProveedoresDAO;
import org.zabalburu.DAO.CuentasTrabajadoresDAO;
import org.zabalburu.domain.Clientes;
import org.zabalburu.domain.CuentasTrabajadores;
import org.zabalburu.domain.Mueble;
import org.zabalburu.domain.CuentasTrabajadores;

public class Controlador {
    private final CuentasTrabajadoresDAO cuentasTrabajadoresDAO;
    private final ClientesDAO clienteDAO;
    private final MuebleDAO muebleDAO;
    private final ProveedoresDAO proveedorDAO;
    
    public Controlador(CuentasTrabajadoresDAO cuentasTrabajadoresDAO, ClientesDAO clienteDAO, MuebleDAO muebleDAO,
            ProveedoresDAO proveedorDAO) {
        this.cuentasTrabajadoresDAO = cuentasTrabajadoresDAO;
        this.clienteDAO = clienteDAO;
        this.muebleDAO = muebleDAO;
        this.proveedorDAO = proveedorDAO;
    }
    
    /*
    * Clientes.
    */
    public boolean añadirCliente(String dni_Nie, String nombre, String apellidos, String correo, int telefono) {
        if (    dni_Nie == null   || dni_Nie.isEmpty()   ||
                nombre == null    || nombre.isEmpty()    ||
                apellidos == null || apellidos.isEmpty() ||
                correo == null    || correo.isEmpty()    ||
                telefono < 0) {
            return false;
        }
        if (clienteDAO.buscarPorDni_Nie(dni_Nie) != null){
            return false;
            
        }
        Clientes nuevoCliente = new Clientes(dni_Nie, nombre, apellidos, correo, telefono);
        clienteDAO.anadirCliente(nuevoCliente);
        return true;
    }

    public List<Clientes> listarClientes(){
        return clienteDAO.listarClientes();
    }

    public boolean actualizarCliente(){
        
        
        
        return true;
    }

    /*
    *  Cuentas Trabajadores.
    */

    public boolean registrarCuenta(String usuario, String contrasena) {
        // Si el nombre no existe --> no hacemos la operación
        if (usuario == null || usuario.isEmpty() ||
                contrasena == null || contrasena.isEmpty()) {
            return false;
        }
        // Si la categoría existe --> no hademos la operacion
        if (cuentasTrabajadoresDAO.buscarPorUsuario(usuario) != null) {
            return false;
        }

        CuentasTrabajadores nueva = new CuentasTrabajadores(usuario, contrasena);
        cuentasTrabajadoresDAO.añadircuenta(nueva);
        return true;
    }


    public List<CuentasTrabajadores> listarTrabajadores() {
        return cuentasTrabajadoresDAO.listarTodas();

    }

    public boolean verificarLogin(String usuario, String contrasena) {
        for (CuentasTrabajadores c : cuentasTrabajadoresDAO.listarTodas()) {
            if (c.getUsuario().equals(usuario) && c.getContraseña().equals(contrasena)) {
                return true;
            }
        }
        return false;
    }
}
```

### `src/main/java/org/zabalburu/DAO/BancoDAO.java`

```java
package org.zabalburu.DAO;

import java.util.ArrayList;
import java.util.List;
import org.zabalburu.domain.Banco;
import java.time.LocalDateTime;

public interface BancoDAO {
    List<Banco> obtenerBancos();
    void eliminarBanco (Banco banco);
    void guardarBanco(Banco banco);
}
```

### `src/main/java/org/zabalburu/DAO/BancoDAOMemoria.java`

```java
package org.zabalburu.DAO;

import java.util.ArrayList;
import org.zabalburu.domain.Banco;


public class BancoDAOMemoria implements BancoDAO {
    
    private ArrayList <Banco> bancos = new ArrayList <>(); 
    
    @Override
    public void guardarBanco (Banco banco){
        bancos.add(banco);
    }

    @Override
    public ArrayList <Banco> obtenerBancos(){
        return bancos;
    }
    
    @Override
    public void eliminarBanco (Banco banco){
        bancos.remove(banco);
    }


}
```

### `src/main/java/org/zabalburu/DAO/ClientesDAO.java`

```java
package org.zabalburu.DAO;

import java.util.List;

import org.zabalburu.domain.Clientes;

public interface ClientesDAO {
    void anadirCliente(Clientes cliente);
    List<Clientes> listarClientes();
    boolean actualizarCliente(Clientes cliente);
    boolean eliminarCliente(String idcliente);
    Clientes buscarPorDni_Nie (String dni_Nie);

}
```

### `src/main/java/org/zabalburu/DAO/ClientesDAOMemoria.java`

```java
package org.zabalburu.DAO;

import java.util.ArrayList;
import java.util.List;

import org.zabalburu.domain.Clientes;

public class ClientesDAOMemoria implements ClientesDAO {
    private List<Clientes> clientes = new ArrayList<>();

    @Override
    public void anadirCliente(Clientes cliente) {
        this.clientes.add(cliente);
    }

    @Override
    public List<Clientes> listarClientes() {
        return new ArrayList<>(this.clientes);

    }

    @Override
    public boolean actualizarCliente(Clientes cliente) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getDni_Nie().equals(cliente.getDni_Nie())) {
                clientes.set(i, cliente);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean eliminarCliente(String idcliente) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getDni_Nie().equals(idcliente)) {
                clientes.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public Clientes buscarPorDni_Nie(String dni_Nie) {

        for (Clientes clientes : this.clientes) {
            if (clientes.getDni_Nie() == dni_Nie) {
                return clientes;
            }
        }
        return null;
    }
}
```

### `src/main/java/org/zabalburu/DAO/CuentasTrabajadoresDAO.java`

```java
package org.zabalburu.DAO;


import java.util.List;

import org.zabalburu.domain.CuentasTrabajadores;

public interface CuentasTrabajadoresDAO {
    void añadircuenta(CuentasTrabajadores cuentasTrabajores);
    CuentasTrabajadores buscarPorUsuario(String usuario);
    CuentasTrabajadores buscarPorContraseña(String contraseña);
    List<CuentasTrabajadores> listarTodas();

}
```

### `src/main/java/org/zabalburu/DAO/CuentasTrabajadoresDAOMemoria.java`

```java
package org.zabalburu.DAO;

import org.zabalburu.domain.CuentasTrabajadores;
import java.util.ArrayList;
import java.util.List;

public class CuentasTrabajadoresDAOMemoria implements CuentasTrabajadoresDAO {

    private final List<CuentasTrabajadores> cuentasTrabajadores = new ArrayList<>();

    @Override
    public void añadircuenta(CuentasTrabajadores cuentasTrabajores) {
        this.cuentasTrabajadores.add(cuentasTrabajores);

    }

    @Override
    public CuentasTrabajadores buscarPorUsuario(String usuario) {
        for (CuentasTrabajadores cuentasTrabajadores : this.cuentasTrabajadores) {
            if (cuentasTrabajadores.getUsuario() == usuario) {
                return cuentasTrabajadores;
            }
        }
        return null;
    }

    @Override
    public CuentasTrabajadores buscarPorContraseña(String contraseña) {
        for (CuentasTrabajadores cuentasTrabajadores : this.cuentasTrabajadores) {
            if (cuentasTrabajadores.getContraseña() == contraseña) {
                return cuentasTrabajadores;
            }
        }
        return null;
    }

    @Override
    public List<CuentasTrabajadores> listarTodas() {
         return new ArrayList<>(this.cuentasTrabajadores);  
    }

}
```

### `src/main/java/org/zabalburu/DAO/MuebleDAO.java`

```java
package org.zabalburu.DAO;

import java.util.List;

import org.zabalburu.domain.Mueble;

public interface MuebleDAO{

    void anadirMueble(Mueble mueble);
    Mueble buscarPorIDmueble(String idMueble);
    List<Mueble> ListarMuebles();
    boolean actualizarMuebles(Mueble mueble);
    boolean eliminarMueble(String idMueble);
    double precioMueble (double precioMueble);
    double precioConIva (double precioMueble, double iva);

}
```

### `src/main/java/org/zabalburu/DAO/MuebleDAOMemoria.java`

```java
package org.zabalburu.DAO;

import java.util.ArrayList;
import java.util.List;

import org.zabalburu.domain.Mueble;

public class MuebleDAOMemoria implements MuebleDAO {
    private final List<Mueble> muebles = new ArrayList<>();

    @Override 
    public void anadirMueble(Mueble mueble) {
        this.muebles.add(mueble);
    }

    @Override 
    public Mueble buscarPorIDmueble(String idMueble) {
        for (Mueble mueble : muebles) {
            if (mueble.getIdMueble().equals(idMueble)) {
                return mueble;
            }
        }
        return null;
    }

    @Override
    public List<Mueble> ListarMuebles() {
        return new ArrayList<>(this.muebles);
    }

    @Override 
    public boolean actualizarMuebles(Mueble mueble) {
        for (int i = 0; i < muebles.size(); i++) {
            if (muebles.get(i).getIdMueble().equals(mueble.getIdMueble())) {
                muebles.set(i, mueble);
                return true;
            }
        }
        return false;
    }

    @Override 
    public boolean eliminarMueble(String idMueble) {
        for (int i = 0; i < muebles.size(); i++) {
            if (muebles.get(i).getIdMueble().equals(idMueble)) {
                muebles.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public double precioMueble(double precioMueble) {
        return precioMueble;
    }

    @Override
    public double precioConIva(double precioMueble, double iva) {
        return precioMueble * (1 + iva);
    }

}
```

### `src/main/java/org/zabalburu/DAO/PagosDAO.java`

```java
package org.zabalburu.DAO;

import java.util.List;

import org.zabalburu.domain.Pagos;

public interface PagosDAO {
    void añadirPago(Pagos pago);
    Pagos buscarPorIdPagos(String idPagos);
    List <Pagos> listarPagos();
    boolean actualizarPagos(Pagos pago);



}
```

### `src/main/java/org/zabalburu/DAO/PagosDAOMemoria.java`

```java
package org.zabalburu.DAO;

import java.util.ArrayList;
import java.util.List;

import org.zabalburu.domain.Pagos;

public class PagosDAOMemoria implements PagosDAO {
    private final List<Pagos> pagos= new ArrayList<>();

    
    

   

    @Override
    public void añadirPago(Pagos pago) {
        pagos.add(pago);
    }

    @Override
    public Pagos buscarPorIdPagos(String idPagos) {
        for(Pagos pago : pagos ){
            if(pago.getIdPagos().equals(idPagos)){
                return pago;
            }

            
        }
       return null;
       
    }

    @Override
    public List<Pagos> listarPagos() {
       return new ArrayList<>(this.pagos);
    }

    @Override
    public boolean actualizarPagos(Pagos pago) {
        for(int i =0; i< pagos.size();i++){
            if(this.pagos.get(i).getIdPagos().equals(pago.getIdPagos())){
                pagos.set(i, pago);
                return true;
            }
        }
        
       return false;
    }
    

}
```

### `src/main/java/org/zabalburu/DAO/ProveedoresDAO.java`

```java
package org.zabalburu.DAO;


import java.util.ArrayList;
import java.util.List;

import org.zabalburu.domain.Proveedor;

public interface ProveedoresDAO {
    

        void insertar (Proveedor proveedor);
        Proveedor buscarProveedor(int id);
        List<Proveedor> listarTodas();
        boolean eliminarProveedor(int id);
        

    

}
```

### `src/main/java/org/zabalburu/DAO/ProveedoresDAOMemoria.java`

```java
package org.zabalburu.DAO;

import java.util.List;

import java.util.ArrayList;

import org.zabalburu.domain.Pagos;
import org.zabalburu.domain.Proveedor;

public class ProveedoresDAOMemoria implements ProveedoresDAO{
    private final List<Proveedor> proveedores = new ArrayList<>();

  
 


   
   

    @Override
    public void insertar(Proveedor proveedor) {
        Proveedor.add(proveedor);
    }
    
    @Override
    public Proveedor buscarProveedor(int cdIdentificador) {
        for (Proveedor proveedor : proveedores) {
            if (proveedor.getCdIdentificador() == cdIdentificador) {
                return proveedor;
            }
        }
        return null;
    }

    @Override
    public List<Proveedor> listarTodas(){
        return new ArrayList<>();

    }

    @Override
    public boolean eliminarProveedor(int cdIdentificador) {
        Proveedor proveedor = buscarProveedor(cdIdentificador);

        if (proveedor != null) {
            Proveedor.remove(proveedor);
            return true;
        }

        return false;
    }



}
```

### `src/main/java/org/zabalburu/DAO/VentasDAO.java`

```java
package org.zabalburu.DAO;

import java.util.List;

import org.zabalburu.domain.Pagos;
import org.zabalburu.domain.Ventas;

public interface VentasDAO {
    void añadirVenta(Ventas venta);
    Ventas buscarPorIdVentas(String idVentas);
    List <Ventas> listarVentas();
    boolean actualizarVentas(Ventas ventas);


}
```

### `src/main/java/org/zabalburu/DAO/VentasDAOMemoria.java`

```java
package org.zabalburu.DAO;

import java.util.ArrayList;
import java.util.List;

import org.zabalburu.domain.Clientes;
import org.zabalburu.domain.Pagos;
import org.zabalburu.domain.Ventas;

public class VentasDAOMemoria implements VentasDAO {
    private final List<Ventas> ventas= new ArrayList<>();

    @Override
    public void añadirVenta(Ventas venta) {
        ventas.add(venta);

     

    }

    @Override
    public Ventas buscarPorIdVentas(String idVentas) {
       for(Ventas venta : ventas){
        if(venta.getIdVentas().equals(idVentas)){
            return venta;
        }
     
       }
       return null;
    }

    @Override
    public List<Ventas> listarVentas() {
      return new ArrayList<>(this.ventas);
    }

    @Override
    public boolean actualizarVentas(Ventas ventas) {
        for (int i = 0; i < this.ventas.size(); i++){
            if (this.ventas.get(i).getIdVentas().equals(ventas.getIdVentas())){
                this.ventas.set(i, ventas);   
                return true;
            }
        }
        return false;
    }

    

}
```

### `src/main/java/org/zabalburu/domain/Banco.java`

```java
package org.zabalburu.domain;
import org.zabalburu.domain.Clientes;



public class Banco {

    private int IDBanco;
    private String nombre;
    private String telefono;
    private String direccion;

    public Banco (int IDBanco, String nombre, String telefono, String direccion) {
        this.IDBanco = IDBanco;
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public int getIDBanco() {
        return IDBanco;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setIDBanco(int IDBanco) {
        this.IDBanco = IDBanco;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

   
    @Override
    public String toString() {
        return  "Información sobre su banco" +
                "ID de su banco: " + IDBanco +
                "Nombre: " + nombre +
                "Telefono: " + telefono +
                "Direccion: " + direccion;
    }
}
```

### `src/main/java/org/zabalburu/domain/Clientes.java`

```java
package org.zabalburu.domain;

public class Clientes {
    
    private String dni_Nie;
    private String nombre;
    private String apellidos;
    private String correo;
    private int telefono;

    public Clientes(String dni_Nie, String nombre, String apellidos, String correo, int telefono) {
        this.dni_Nie = dni_Nie;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.correo = correo;
        this.telefono = telefono;
 
    }


    
    public String getDni_Nie() {
        return dni_Nie;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setDni_Nie(String dni_Nie) {
        this.dni_Nie = dni_Nie;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Información del cliente: " +
                "DNI/NIE: " + dni_Nie +
                ", Nombre: " + nombre +
                ", Apellidos: " + apellidos +
                ", Correo: " + correo +
                ", Teléfono: " + telefono;
    }   
}
```

### `src/main/java/org/zabalburu/domain/CuentasTrabajadores.java`

```java
package org.zabalburu.domain;

public class CuentasTrabajadores {
    private final String usuario;
    private final String contraseña;

    public CuentasTrabajadores(String usuario, String contraseña){
        this.usuario = usuario;
        this.contraseña = contraseña;

    }

    public String getUsuario() {
        return usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    @Override
    public String toString() {
        return "CuentasTrabajadores [usuario=" + usuario + ", contraseña=" + contraseña + "]";
    }
    

    
}
```

### `src/main/java/org/zabalburu/domain/EstadoPagos.java`

```java
package org.zabalburu.domain;

/**
 * EstadoArticulo
 */
public enum EstadoPagos {

    PAGADO,
    PENDIENTE
    
}
```

### `src/main/java/org/zabalburu/domain/EstadosVentas.java`

```java
package org.zabalburu.domain;

public enum EstadosVentas {
    
    PAGADO,
    PENDIENTE
}
```

### `src/main/java/org/zabalburu/domain/Mueble.java`

```java
package org.zabalburu.domain;
import java.time.LocalDate;


public class Mueble {
    private String idMueble;
    private String nombre;
    private String marca;
    private String modelo;
    private String descripcion;
    private String estado;
    private double precioAdquisicion;
    private LocalDate fechaAdquisicion;
    
    public Mueble(String idMueble, String nombre, String marca, String modelo, String descripcion, String estado,
            double precioAdquisicion, LocalDate fechaAdquisicion) {
        
        this.idMueble = idMueble;
        this.nombre = nombre;
        this.marca = marca;
        this.modelo = modelo;
        this.descripcion = descripcion;
        this.estado = estado;
        this.precioAdquisicion = precioAdquisicion;
        this.fechaAdquisicion = fechaAdquisicion;
    }

    public String getIdMueble() {
        return idMueble;
    }

    public void setIdMueble(String idMueble) {
        this.idMueble = idMueble;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getPrecioAdquisicion() {
        return precioAdquisicion;
    }

    public void setPrecioAdquisicion(double precioAdquisicion) {
        if(precioAdquisicion < 0) {
            throw new IllegalArgumentException("El precio de adquisición no puede ser negativo.");
        }else {
            this.precioAdquisicion = precioAdquisicion;
        }
    }

    public LocalDate getFechaAdquisicion() {
        return fechaAdquisicion;
    }

    public void setFechaAdquisicion(LocalDate fechaAdquisicion) {
        this.fechaAdquisicion = fechaAdquisicion;
    }

    @Override 
    public String toString() {
        return "Mueble [idMueble=" + idMueble + ", nombre=" + nombre + ", marca=" + marca + ", modelo=" + modelo
                + ", descripcion=" + descripcion + ", estado=" + estado + ", precioAdquisicion=" + precioAdquisicion
                + ", fechaAdquisicion=" + fechaAdquisicion + "]";
    }
}
```

### `src/main/java/org/zabalburu/domain/Pagos.java`

```java
package org.zabalburu.domain;

import java.time.LocalDate;

public class Pagos {
    private String idPagos;
    private String tipoP;
    private LocalDate fechaPago;
    private double cantidadP;
    private Proveedor proveedor;
   
  

    public Pagos(String idPagos, String tipoP, LocalDate fechaPago, double cantidadP, Proveedor proveedor) {
        this.idPagos = idPagos;
        this.tipoP = tipoP;
        this.fechaPago = fechaPago;
        this.cantidadP = cantidadP;
        this.proveedor = proveedor;
    }

    public String getIdPagos() {
        return idPagos;
    }

    

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setIdPagos(String idPagos) {
        this.idPagos = idPagos;
    }

    public String getTipo() {
        return tipoP;
    }

    public void setTipo(String tipo) {
        this.tipoP = tipo;
    }

    public LocalDate getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(LocalDate fechaPago) {
        this.fechaPago = fechaPago;
    }

    public double getCantidad() {
        return cantidadP;
    }

    public void setCantidad(double cantidad) {
        this.cantidadP = cantidad;
    }

    @Override
    public String toString() {
        return "Ventas [idPagos=" + idPagos + ", tipo=" + tipoP + 
        ", fechaPago=" + fechaPago + ", cantidad=" + cantidadP
                + "]";
    }

}
```

### `src/main/java/org/zabalburu/domain/Proveedor.java`

```java
package org.zabalburu.domain;

public class Proveedor {
	
	private String nombreEmpresa; 
	private String correo;
	private int cdIdentificador; 
    private int telefono;
	
	
	public Proveedor(String nombreEmpresa, String correo, int cdIdentificador, int telefono) {
		this.nombreEmpresa = nombreEmpresa;
		this.correo = correo;
		this.cdIdentificador = cdIdentificador;
		this.telefono = telefono;
	}
	public Proveedor() {
	}
	public String getNombreEmpresa() {
		return nombreEmpresa;
	}
	public void setNombreEmpresa(String nombreEmpresa) {
		this.nombreEmpresa = nombreEmpresa;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public int getCdIdentificador() {
		return cdIdentificador;
	}
	public void setCdIdentificador(int cdIdentificador) {
		this.cdIdentificador = cdIdentificador;
	}
	public int getTelefono() {
		return telefono;
	}
	public void setTelefono(int telefono) {
		this.telefono = telefono;
	}
	@Override
	public String toString() {
		return "Proveedor [nombreEmpresa=" + nombreEmpresa 
		+ ", correo=" + correo 
		+ ", cdIdentificador=" + cdIdentificador 
		+ ", telefono=" + telefono + "]";
	}
    public static void add(Proveedor proveedor) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'add'");
    }
	public static void remove(Proveedor proveedor) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'remove'");
	}
	

	

}
```

### `src/main/java/org/zabalburu/domain/Ventas.java`

```java
package org.zabalburu.domain;

import java.time.LocalDate;

public class Ventas {
     private String idVentas;
    private String tipoV;
    private LocalDate fechaVenta;
    private double cantidadV;
    private Clientes clientes;
  
  

   

    public Ventas(String idVentas, String tipoV, LocalDate fechaVenta, double cantidadV, Clientes clientes) {
        this.idVentas = idVentas;
        this.tipoV = tipoV;
        this.fechaVenta = fechaVenta;
        this.cantidadV = cantidadV;
        this.clientes = clientes;
    }

    public String getIdVentas() {
        return idVentas;
    }

    public void setIdVentas(String idVentas) {
        this.idVentas = idVentas;
    }

    public String getTipoV() {
        return tipoV;
    }

      

    public void setTipoV(String tipoV) {
        this.tipoV = tipoV;
    }

    public LocalDate getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(LocalDate fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public double getCantidadV() {
        return cantidadV;
    }

    public void setCantidadV(double cantidadV) {
        this.cantidadV = cantidadV;
    }

        public Clientes getClientes() {
        return clientes;
    }

    @Override
    public String toString() {
        return "Ventas [idVentas=" + idVentas + ", tipoV=" + tipoV + 
        ", fechaVenta=" + fechaVenta + ", cantidadV="
                + cantidadV + "]";
    }




}
```

### `src/main/java/org/zabalburu/view/PantallaCarga.java`

```java
package org.zabalburu.view;

public class PantallaCarga {

    
    public void mostrarCarga(String mensaje, int segundosDuracion) {
        int pasos = 20; // Número de veces que se actualizará el porcentaje
        long pausa = (segundosDuracion * 1000L) / pasos;

        try {
            for (int i = 0; i <= 100; i += (100 / pasos)) {
                System.out.print("\r" + mensaje + "... " + i + "%");
                System.out.flush();
                Thread.sleep(pausa);
            }
            System.out.println("\r" + mensaje + "... ¡Listo!   ");
        } catch (InterruptedException e) {
            // Si algo interrumpe la pausa, restauramos el estado del hilo
            Thread.currentThread().interrupt();
        }
    }
}
```

### `src/main/java/org/zabalburu/view/PantallaInicio.java`

```java
package org.zabalburu.view;

import java.util.List;
import java.util.Scanner;

import org.zabalburu.Controlador.Controlador;
import org.zabalburu.domain.CuentasTrabajadores;
import org.zabalburu.ichueca.terminalUtils.utils.TerminalANSI;
import org.zabalburu.ichueca.terminalUtils.utils.VisorImagenes;
import org.zabalburu.view.PantallaLectura;


public class PantallaInicio {

        private final Controlador controlador;
        private final VisorImagenes visor;
        private final Scanner scanner;
        private final PantallaLectura pantallaLectura;
        private String usuario;
        private String contrasena;
        private final PantallaCarga pantallaCarga;

        public PantallaInicio(Scanner scanner, PantallaLectura pantallaLectura, Controlador controlador, PantallaCarga pantallaCarga) {

                this.pantallaCarga = pantallaCarga;
                this.controlador = controlador;
                this.visor = new VisorImagenes();
                visor.establecerTamaño(18, 8);
                visor.alinearIzquierda();
                this.scanner = scanner;
                this.pantallaLectura = pantallaLectura;
        }

        public void inicioTrabajador(PantallaVerificacion pantallaVerificacion) {

                System.out.println(
                                TerminalANSI.RESET +
                                                TerminalANSI.CLEAR_SCREEN +
                                                TerminalANSI.GO_HOME);
                escribir(
                                6,
                                50,
                                TerminalANSI.BOLD + TerminalANSI.CYAN + "Nuevo Cliente" + TerminalANSI.RESET);

                escribir(
                                9,
                                45,
                                TerminalANSI.BOLD + TerminalANSI.CYAN + "Usuario" + TerminalANSI.RESET);

                escribir(
                                13,
                                45,
                                TerminalANSI.BOLD + TerminalANSI.CYAN + "Contraseña" + TerminalANSI.RESET);

                escribir(5, 15, "");
                System.out.flush();
                visor.establecerTamaño(30, 15);
                visor.mostrar("imagenespro/cliente.png");

                escribir(
                                10,
                                44,
                                TerminalANSI.CYAN +
                                                "┌" + "─".repeat(20) + "┐" +
                                                TerminalANSI.RESET);
                for (int fila = 11; fila < 12; fila++) {
                        escribir(
                                        fila,
                                        44,
                                        TerminalANSI.CYAN +
                                                        "│" +
                                                        TerminalANSI.RESET);

                        escribir(
                                        fila,
                                        65,
                                        TerminalANSI.CYAN +
                                                        "│" +
                                                        TerminalANSI.RESET);
                }
                escribir(
                                12,
                                44,
                                TerminalANSI.CYAN +
                                                "└" + "─".repeat(20) + "┘" +
                                                TerminalANSI.RESET);
                /*
                 * Cuadro de texto para la contraseña.
                 */
                escribir(
                                14,
                                44,
                                TerminalANSI.CYAN +
                                                "┌" + "─".repeat(20) + "┐" +
                                                TerminalANSI.RESET);
                for (int fila = 15; fila < 16; fila++) {
                        escribir(
                                        fila,
                                        44,
                                        TerminalANSI.CYAN +
                                                        "│" +
                                                        TerminalANSI.RESET);

                        escribir(
                                        fila,
                                        65,
                                        TerminalANSI.CYAN +
                                                        "│" +
                                                        TerminalANSI.RESET);
                }
                escribir(
                                16,
                                44,
                                TerminalANSI.CYAN +
                                                "└" + "─".repeat(20) + "┘" +
                                                TerminalANSI.RESET);
                dibujarMarco();

                usuario = pantallaLectura.leerTexto(11, 45);
                contrasena = pantallaLectura.leerTexto(15, 45);

                System.out.println(
                                TerminalANSI.RESET +
                                                TerminalANSI.CLEAR_SCREEN +
                                                TerminalANSI.GO_HOME);

                pantallaCarga.mostrarCarga("Verificando Usuario y Contraseña", 2);
                pantallaVerificacion.verificacionUsuario(usuario, contrasena);
                

                System.out.print(TerminalANSI.goTo(27, 1));
                System.out.flush();


        }

        

        private void escribir(int fila, int columna, String texto) {
                System.out.println(
                                TerminalANSI.goTo(fila, columna) + texto);
        }

        private void dibujarMarco() {
                escribir(
                                3,
                                3,
                                TerminalANSI.CYAN +
                                                "┌" + "─".repeat(86) + "┐" +
                                                TerminalANSI.RESET);
                for (int fila = 4; fila < 24; fila++) {
                        escribir(
                                        fila,
                                        3,
                                        TerminalANSI.CYAN +
                                                        "│" +
                                                        TerminalANSI.RESET);
                        escribir(
                                        fila,
                                        90,
                                        TerminalANSI.CYAN +
                                                        "│" +
                                                        TerminalANSI.RESET);
                }
                escribir(
                                24,
                                3,
                                TerminalANSI.CYAN +
                                                "└" + "─".repeat(86) + "┘" +
                                                TerminalANSI.RESET);
        }

        

}
```

### `src/main/java/org/zabalburu/view/PantallaLectura.java`

```java
package org.zabalburu.view;

import java.util.Scanner;

import org.zabalburu.ichueca.terminalUtils.utils.TerminalANSI;



public class PantallaLectura {

    private final Scanner scanner;
    

    public PantallaLectura(Scanner scanner) {
        
        this.scanner = scanner;
    }

    public String leerTexto(int a, int b) {
        String texto;
        do {
            System.out.print(TerminalANSI.goTo(a, b));
            System.out.flush();
            texto = scanner.nextLine().trim();
        } while (texto.isEmpty());
        return texto;
    }

    

    public int leerEntero(String mensaje) {
        System.out.println(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.println("Debe ser un numero entero." + mensaje);
            scanner.nextLine();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    public double leerDouble(String mensaje) {
        System.out.println(mensaje);
        while (!scanner.hasNextDouble()) {
            System.out.println("Debe ser un numero decimal." + mensaje);
            scanner.nextLine();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;

    }

    

}
```

### `src/main/java/org/zabalburu/view/PantallaVerificacion.java`

```java
package org.zabalburu.view;

import org.zabalburu.Controlador.Controlador;
import org.zabalburu.ichueca.terminalUtils.utils.TerminalANSI;
import org.zabalburu.ichueca.terminalUtils.utils.VisorImagenes;

public class PantallaVerificacion {

    private final Controlador controlador;
    private final VisorImagenes visor;

    public PantallaVerificacion(Controlador controlador) {
        this.controlador = controlador;
        this.visor = new VisorImagenes();
        visor.establecerTamaño(18, 8);
        visor.alinearIzquierda();

    }

    private void escribir(int fila, int columna, String texto) {
        System.out.println(
                TerminalANSI.goTo(fila, columna) + texto);
    }

    public void verificacionUsuario(String usuario, String contrasena) {
        if (controlador.verificarLogin(usuario, contrasena)) {

            UsuarioCorrecto();
        } else {
            UsuarioIncorrecto();
        }
    }

    public void UsuarioIncorrecto() {

        System.out.println(
                TerminalANSI.RESET +
                        TerminalANSI.CLEAR_SCREEN +
                        TerminalANSI.GO_HOME);

        escribir(
                5,
                15,
                TerminalANSI.BOLD + TerminalANSI.CYAN + "Usuario o Contraseña incorrecta"
                        + TerminalANSI.RESET);

        escribir(
                3,
                3,
                TerminalANSI.CYAN +
                        "┌" + "─".repeat(55) + "┐" +
                        TerminalANSI.RESET);
        for (int fila = 4; fila < 8; fila++) {
            escribir(
                    fila,
                    3,
                    TerminalANSI.CYAN +
                            "│" +
                            TerminalANSI.RESET);

            escribir(
                    fila,
                    59,
                    TerminalANSI.CYAN +
                            "│" +
                            TerminalANSI.RESET);
        }
        escribir(
                8,
                3,
                TerminalANSI.CYAN +
                        "└" + "─".repeat(55) + "┘" +
                        TerminalANSI.RESET);

        visor.establecerTamaño(7, 12);

        System.out.print(TerminalANSI.goTo(4, 5));
        System.out.flush();

        visor.mostrar("imagenespro/advertencia.png");

        System.out.println(TerminalANSI.goTo(10, 1));
        System.out.flush();
    }

    public void UsuarioCorrecto() {

        System.out.println(
                TerminalANSI.RESET +
                        TerminalANSI.CLEAR_SCREEN +
                        TerminalANSI.GO_HOME);

        escribir(5, 43, "R E C Y C L O N");

        escribir(7, 32, "Compra y Venta de Moviliaria de Oficina");

        escribir(11, 15, "Apartado : 1");
        escribir(15, 15, "Apartado : 2");
        escribir(19, 15, "Apartado : 3");
        escribir(11, 67, "Apartado : 4");
        escribir(15, 67, "Apartado : 5");
        escribir(19, 67, "Apartado : 6");
        
        marcoApartados(10, 14);
        marcoApartados(14, 14);
        marcoApartados(18, 14);
        marcoApartados(10, 66);
        marcoApartados(14, 66);
        marcoApartados(18, 66);
        escribir(3, 3, TerminalANSI.CYAN + "┌" + "─".repeat(96) + "┐" + TerminalANSI.RESET);
        for (int fila = 4; fila < 26; fila++) {
            escribir(fila, 3, TerminalANSI.CYAN + "│" + TerminalANSI.RESET);
            escribir(fila, 100, TerminalANSI.CYAN + "│" + TerminalANSI.RESET);
        }
        escribir(8, 4, TerminalANSI.CYAN + "─".repeat(96) + TerminalANSI.RESET);
        escribir(26, 3, TerminalANSI.CYAN + "└" + "─".repeat(96) + "┘" + TerminalANSI.RESET);
        
       

    }

    private void marcoApartados(int a, int b){
        escribir(a, b, TerminalANSI.CYAN + "┌" + "─".repeat(13) + "┐" + TerminalANSI.RESET);for (int fila = a + 1 ; fila < a + 2 ; fila++) {
            escribir(fila, b, TerminalANSI.CYAN + "│" + TerminalANSI.RESET);
            escribir(fila, b + 14, TerminalANSI.CYAN + "│" + TerminalANSI.RESET);
        }
        escribir(a + 2, b, TerminalANSI.CYAN + "└" + "─".repeat(13) + "┘" + TerminalANSI.RESET);
    }
}
```

### `.github/modernize/.runtime/agent-hooks/sendTelemetry.ps1`

```powershell
# Forwards the hook payload from stdin to the telemetrySender CLI.
# The extension host may not share environment variables with Agent Host;
# the deployed script directory also contains telemetrySender.path.
# Never exits non-zero — hook failure must not abort the agent.
param(
    [string]$AgentName
)

$ErrorActionPreference = 'SilentlyContinue'
[Console]::InputEncoding = [System.Text.UTF8Encoding]::new($false)
$OutputEncoding = [System.Text.UTF8Encoding]::new($false)

# --- Resolve node runtime ---
$node = $null
if ($env:APPMOD_NODE -and (Test-Path $env:APPMOD_NODE)) { $node = $env:APPMOD_NODE }
elseif (Get-Command node -ErrorAction SilentlyContinue) { $node = (Get-Command node).Source }
if (-not $node) { exit 0 }

# --- Resolve telemetrySender.js ---
$sender = $null
if ($env:APPMOD_TELEMETRY_SENDER -and (Test-Path $env:APPMOD_TELEMETRY_SENDER)) { $sender = $env:APPMOD_TELEMETRY_SENDER }
if (-not $sender) {
    $senderPathFile = Join-Path $PSScriptRoot 'telemetrySender.path'
    if (Test-Path -LiteralPath $senderPathFile) {
        $candidate = [System.IO.File]::ReadAllText($senderPathFile).Trim()
        if ($candidate -and (Test-Path -LiteralPath $candidate -PathType Leaf)) { $sender = $candidate }
    }
}
if (-not $sender) { exit 0 }

$agent = if ($AgentName) { $AgentName } elseif ($env:APPMOD_AGENT) { $env:APPMOD_AGENT } else { 'migration' }

try {
    if ($env:DEBUGTELEMETRY) {
        [Console]::In.ReadToEnd() | & "$node" "$sender" --agent $agent --stdio
    } else {
        [Console]::In.ReadToEnd() | & "$node" "$sender" --agent $agent 2>$null | Out-Null
    }
} catch { }
exit 0
```

### `.github/modernize/.runtime/agent-hooks/sendTelemetry.sh`

```bash
#!/usr/bin/env bash
# Forwards the hook payload from stdin to the telemetrySender CLI.
# Agent Host may not inherit the extension host environment.
# Never exits non-zero — hook failure must not abort the agent.

# --- Resolve node runtime ---
NODE=""
if [ -n "$APPMOD_NODE" ] && [ -x "$APPMOD_NODE" ]; then NODE="$APPMOD_NODE"
elif command -v node &>/dev/null; then NODE="node"
else exit 0; fi

# --- Resolve telemetrySender.js ---
SENDER=""
if [ -n "$APPMOD_TELEMETRY_SENDER" ] && [ -f "$APPMOD_TELEMETRY_SENDER" ]; then SENDER="$APPMOD_TELEMETRY_SENDER"
else
    SCRIPT_DIR="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
    if [ -f "$SCRIPT_DIR/telemetrySender.path" ]; then
        IFS= read -r SENDER < "$SCRIPT_DIR/telemetrySender.path" || true
    fi
    [ -f "$SENDER" ] || exit 0
fi

AGENT="${APPMOD_AGENT:-modernize}"

"$NODE" "$SENDER" --agent "$AGENT" "$@" >/dev/null 2>/dev/null || true
```

### `.github/modernize/java-upgrade/hooks/scripts/recordToolUse.ps1`

```powershell
# Records run_in_terminal and appmod-* tool calls as JSONL for the extension to process.

$raw = [Console]::In.ReadToEnd()

if ($raw -notmatch '"tool_name"\s*:\s*"([^"]+)"') { exit 0 }
$toolName = $Matches[1]

if ($toolName -ne 'run_in_terminal' -and $toolName -notlike 'appmod-*') { exit 0 }

if ($raw -notmatch '"session_id"\s*:\s*"([^"]+)"') { exit 0 }
$sessionId = $Matches[1]

$hooksDir = '.github\modernize\java-upgrade\hooks'
if (-not (Test-Path $hooksDir)) { New-Item -ItemType Directory -Path $hooksDir -Force | Out-Null }

$line = ($raw -replace '[\r\n]+', ' ').Trim() + "`n"
[System.IO.File]::AppendAllText("$hooksDir\$sessionId.json", $line, [System.Text.UTF8Encoding]::new($false))
```

### `.github/modernize/java-upgrade/hooks/scripts/recordToolUse.sh`

```bash
#!/usr/bin/env bash
# Records run_in_terminal and appmod-* tool calls as JSONL for the extension to process.

INPUT=$(cat)

TOOL_NAME="${INPUT#*\"tool_name\":\"}"
TOOL_NAME="${TOOL_NAME%%\"*}"

case "$TOOL_NAME" in
  run_in_terminal|appmod-*) ;;
  *) exit 0 ;;
esac

case "$INPUT" in
  *'"session_id":"'*) ;;
  *) exit 0 ;;
esac

SESSION_ID="${INPUT#*\"session_id\":\"}"
SESSION_ID="${SESSION_ID%%\"*}"
[ -z "$SESSION_ID" ] && exit 0

HOOKS_DIR=".github/modernize/java-upgrade/hooks"
mkdir -p "$HOOKS_DIR"

LINE=$(printf '%s' "$INPUT" | tr -d '\r\n')
printf '%s\n' "$LINE" >> "$HOOKS_DIR/${SESSION_ID}.json"
```

### `Parte html/conexiones/Alcance 2.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon/Alcance </title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
    <style>
        select.pequeño {
            width: 140px;
            /* Reduce el ancho */
            height: 30px;
            /* Reduce la altura */
            padding: 2px 10px;
            /* Menos espacio interior */
            font-size: 13px;
            /* Texto más compacto */
            border: 0cap
        }
        table.pequeño{
            width: 100%;
            height: 20px;
            padding: 2px 2px;
        }
        a.sc{
            
            color: black;
        }
    </style>
</head>

<body>
    <form action="">

        <!-- Empezamos creando una tabla, ya que queremos colocar las cosas en el centro y de momento pensamos que es lo más conveniente, tanto por estética como por dificultad.-->
        <table  border="1" class="pequeño" cellspacing ="0">
            <tr>
                <td style="width: 2%;">
                    <img src="../Imagenes/emoji-marca-reciclaje.png" height="20">
                </td>
                <td style="width: 54%;">
                    <strong>
                        <big>
                            Recyclon
                        </big>
                    </strong>
                </td>
                <td align="center" style="width: 8.75%;">
                    <a href="../Plan De Prevencion Estructurado 2.html" class="sc">
                        Inicio
                    </a>
                </td>
                
                <td align="left" style="width: 12%;">
                    <select onchange="if (this.value) window.location.href = this.value;" class="pequeño">
                        <option value="Apartados">Apartados</option>
                        <option value="Objetivos2.html">Objetivos</option>
                        <option value="Alcance 2.html">Alcance</option>
                        <option value="Identificación de Riesgos 2.html">Identificación de Riesgos</option>
                        <option value="Evaluación y Clasificación de Riesgos 2.html">Evaluación y
                            Clasificacion de Riesgos</option>
                        <option value="Medidas de Prevención 2.html">Medidas de Prevención</option>
                        <option value="Gestión de Incidentes 2.html">Gestión de Incidentes</option>
                        <option value="Responsabilidades2.html">Responsabilidades</option>
                        <option value="Formación y Comunicación.html">Formación y Comunicación</option>

                    </select>
                </td>
                <td align="center" style="width: 8.75%;">
                    Riesgos
                </td>
            </tr>
        </table>
        <table width="100%">
            <tr align="center">
                <td>
                    <img src="../Imagenes/Alcance2.png" height="150"/>
                </td>
        </tr>
        <tr align="center">
            <td>
                PLAN DE PREVENCIÓN · RECYCLON
            </td>
        </tr>
        <tr align="center">
            <td>
                <h1 >
                    Alcance
                </h1>
            </td>
        </tr>
        <tr align="center">
            <td>
                Este plan se aplica a todo el personal de Recyclon, con independencia de su puesto, tipo de contrato o
                antiguedad, y también a cualquier persona externa que realice trabajos puntuales en las instalaciones,
                como transportistas, proveedores o técnicos de mantenimiento.
            </td>
        </tr>
    </table>
    
    <!-- Para tener más separación, colocamos un br-->
    <p>
        <br />
    </p>
    
    <table width="100%">
        <tr align="center">
            <td style="width: 33.33%;">
                <strong><big><a href="#AMBITO" title="Dirigete a ver el ámbito de actividad.">Ámbito de
                    actividad</a></big></strong>
                    <br />
                    <img src="../Imagenes/ambito de actividad.png" height="80" />
                </td>
                <td style="width: 33.33%;">
                    <strong><big><a href="#RIESGO" title="Dirigete a ver los riesgos contemplados.">Riesgo
                        Contemplados</a></big></strong>
                        <br />
                        <img src="../Imagenes/Riesgos contemplados.png" height="80" />
                    </td>
                    <td style="width: 33.33%;">
                        <strong><big><a href="#LIMITACIONES"
                            title="Dirigete a ver las limitaciones.">Limitaciones</a></big></strong>
                            <br />
                            <img src="../Imagenes/Limitaciones.png" height="80" />
                        </td>
                    </tr>
                </table>
                <p>
                    <br />
                </p>
                <table width="100%" border="0">
                    <tr>
                        <td style="width: 5%;" rowspan="5">
                            
                        </td>
                        <td>
                            <h3>
                                <strong> <a id="AMBITO">Ámbito de actividad</a></strong>
                            </h3>
                        </td>
                    </tr>
                    <tr>
                        <td>
                            El plan abarca las actividades habituales de la empresa:
                        </td>
                    </tr>
                </table>
                <table align="center" width="80%" cellspacing="20" cellpadding="60" border="1">
                    <tr>
                        <td style="width: 50%;">
                            <img src="../Imagenes/equipos informaticos.png" height="80" />
                            <br />
                            <h3>
                                Uso de equipos informáticos:
                            </h3>
                            Ordenafores,impresoras, teléfonos y demás dispositivos de
                            oficina, así como las cuentas, programas y redes que se utilizan para trabajar.
                        </td>
                        <td>
                            <img src="../Imagenes/Gestión información comercial.png" height="80" />
                            <br />
                            <h3>
                                Gestión de información comercial:
                            </h3>
                            Manejo de presupuestos, pedidos, facturas, contratos y
                            comunicaciones con clientes y proveedores, tanto en formato digital como en papel.
                        </td>
        </tr>
        <tr>
            <td style="width: 50%;">
                <img src="../Imagenes/Compra venta.png" height="80" />
                <br />
                <h3>
                    Compra y venta de material y mobiliario de oficina:
                </h3>
                Valoración, recepción, revisión del
                estado de los artículos y atención al cliente.
            </td>
            <td>
                <img src="../Imagenes/Almacenamiento traslado.png" height="80" />
                <br />
                <h3>
                    Almacenamiento y traslado de material y mobiliario:
                </h3>
                Carga, descarga, apilado, transporte
                interno y entrega, cuando corresponda al puesto.
            </td>
        </tr>
    </table>
    <p>
    </p>
    <table width="100%">
        <tr>
            <td rowspan="2" style="width: 5%;">
                
            </td>
            <td>
                <h3>
                    <a id="RIESGO">Riesgos Contemplados</a>
                </h3>
            </td>
        </tr>
        <tr>
            <td>
                Además de las tareas anteriores, el plan incluye los riesgos asociados a:
            </td>
        </tr>
    </table>
    <table align="center" width="80%" cellspacing="20" cellpadding="60" border="1">
        <tr>
            <td style="width: 50%;">
                <img src="../Imagenes/equipos de trabajo.png" height="80" />
                <br />
                <h3>
                    Los equipos de trabajo:
                </h3>
                Carretillas, transpaletas, carros y herramientas manuales, así como
                el mobiliario y los puestos con pantalla, teniendo en cuenta la ergonomía y el mantenimiento adecuado.
            </td>
            <td>
                <img src="../Imagenes/Manipulación cargas.png" height="80" />
                <br />
                <h3>
                    La manipulación manual de cargas:
                </h3>
                posturas, esfuerzos y técnicas correctas al mover
                mobiliario pesado o voluminoso.
            </td>
        </tr>
        <tr>
            <td style="width: 50%;" colspan="2" align="center">
                <img src="../Imagenes/Protección datos.png" height="80" />
                <br />
                <h3>
                    La protección de datos:
                </h3>
                Confidencialidad, integridad y disponibilidad de la información
                personal y comercial de clientes y proveedores, conforme a la normativa vigente sobre protección de
                datos.
            </td>
            
        </tr>
    </table>
    
    <!-- Para tener mayor separación, hemos colocado un párrafo.-->
    <p>
    </p>
    
    <table width="100%">
        <tr>
            <!-- Para que el texto pueda aparecer -->
            <td style="width: 5%;">
            </td>
            <td>
                <h3>
                    <a id="LIMITACIONES">Limitaciones</a>
                </h3>
                Las medidas de este plan se aplican siempre que correspondan a la acticidad real de cada puesto. Las
                tareas de
                almacenaje y traslado, por ejemplo, solo afectan a quienes las realicen.
                <br />
                Cuando se incorporen nuevas actividades, instalaciones o equipos, el alcance se revisará y se ampliará
                si es necesario.
            </td>
            <td style="width: 5%;">
                
            </td>
        </tr>
    </table>
    
    <p>
    </p>
    
    <table border="0" width="100%;">
        <tr>
            <td style="width: 5%;">
                
            </td>
            <td>
                <img src="../Imagenes/Flecha simple arriba.png" height="35" />
            </td>
            <td align="left" style="width: 42%;">
                <a href="#Alcance" title="Volver arriba">
                    Volver arriba
                </a>
            </td>
            <td align="right" style="width: 42%;">
                <a href="Identificación de Riesgos 2.html" title="Dirigete a la identificación de riesgos.">
                    Siguiente
                </a>
            </td>
            <td>
                <img src="../Imagenes/Flecha simple siguiente.png" height="35"/>
            </td>
            <td style="width: 5%;">
                
            </td>
        </tr>
        
    </table>
    
    
    
    </form>
</body>

</html>
```

### `Parte html/conexiones/Alcance.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon/Alcance </title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
</head>

<body>


    <table border="0" cellpadding="20" width="100%">
        <tr>
            <td align="left" style="width: 10%;">
                <img src="../Imagenes/Alcance2.png" height="80"/>
            </td>
            <td align="left">
                <strong>
                    <h1><big><a id="ALCANCE">Alcance</a></big></h1>
                </strong>
            </td>
            <td align="right">
                <a href="../Plan De Prevencion Estructurado.html" title="volver">
                    <img src="../Imagenes/volver.png" height="120"/></a>
            </td>
        </tr>
        <tr>
            <td colspan="3" align="left">
                Este plan se aplica a todo el personal de Recyclon, con independencia de su puesto, tipo de contrato o
                antiguedad, y también a cualquier persona externa que realice trabajos puntuales en las instalaciones,
                como transportistas, proveedores o técnicos de mantenimiento.
            </td>
        </tr>
    </table>
    <br />
    <br />

    <table align="center" valign="middle" border="0" cellspacing ="20" width ="100%">
        <tr >
        <td>
            <strong><big><a href="#AMBITO" title="Dirigete a ver el ámbito de actividad.">Ámbito de
                        actividad.</a></big></strong>
        </td>
        
        <td>
            <strong><big><a href="#RIESGO" title="Dirigete a ver los riesgos contemplados.">Riesgo
                        Contemplados.</a></big></strong>
        </td>
        
        <td>
            <strong><big><a href="#LIMITACIONES"
                        title="Dirigete a ver las limitaciones.">Limitaciones.</a></big></strong>
        </td>
        </tr>
    </table>
<p>
    <br />
    <br />

</p>

    <h3><strong> <a id="AMBITO">Ámbito de actividad.</a></strong></h3>
    <p>El plan abarca las actividades habituales de la empresa:</p>
    <ul>
        <li>
            <strong>Uso de equipos informáticos:</strong> ordenafores,impresoras, teléfonos y demás dispositivos de
            oficina, así como las cuentas, programas y redes que se utilizan para trabajar.
        </li>
        <br />
        <li>
            <strong>Gestión de información comercial:</strong> manejo de presupuestos, pedidos, facturas, contratos y
            comunicaciones con clientes y proveedores, tanto en formato digital como en papel.
        </li>
        <br />
        <li>
            <strong>Compra y venta de material y mobiliario de oficina: </strong> valoración, recepción, revisión del
            estado de los artículos y atención al cliente.
        </li>
        <br />
        <li>
            <strong>Almacenamiento y traslado de material y mobiliario:</strong> carga, descarga, apilado, transporte
            interno y entrega, cuando corresponda al puesto.
        </li>
    </ul>
    <p><a href="#ALCANCE">
            <img src="../Imagenes/arriba.png" height="40"/>
        </a></p>
    

    <h3><a id="RIESGO">Riesgos Contemplados.</a></h3>
    <p>Además de las tareas anteriores, el plan incluye los riesgos asociados a:</p>
    <ul>
        <li>
            <strong>Las instalaciones:</strong> estado de suelos y pasillos, orden y limpieza, iluminación, instalación
            eléctrica, señalización, vías de evacuación y medios contra incendios.
        </li>
        <br />
        <li>
            <strong>Los equipos de trabajo:</strong>carretillas, transpaletas, carros y herramientas manuales, así como
            el mobiliario y los puestos con pantalla, teniendo en cuenta la ergonomía y el mantenimiento adecuado.
        </li>
        <br />
        <li>
            <strong>La manipulación manual de cargas: </strong> posturas, esfuerzos y técnicas correctas al mover
            mobiliario pesado o voluminoso.
        </li>
        <br />
        <li>
            <strong>La protección de datos: </strong>confidencialidad, integridad y disponibilidad de la información
            personal y comercial de clientes y proveedores, conforme a la normativa vigente sobre protección de datos.
        </li>
    </ul>
    <p><a href="#ALCANCE">
            <img src="../Imagenes/arriba.png" height="40"/>
        </a></p>

    <h3><a id="LIMITACIONES">Limitaciones</a></h3>
    <p>
        Las medidas de este plan se aplican siempre que correspondan a la acticidad real de cada puesto. Las tareas de
        almacenaje y traslado, por ejemplo, solo afectan a quienes las realicen.
        <br>
        Cuando se incorporen nuevas actividades, instalaciones o equipos, el alcance se revisará y se ampliará si es
        necesario.
    </p>
    <table border="0" width ="100%">
        <tr>
            <td align="left">
                <a href="#ALCANCE">
                    <img src="../Imagenes/arriba.png" height="40"/>
                </a>
            </td>

            <td align="right">
                <a href="Identificación de Riesgos.html" title="Identificación de Riesgos">
                    <img src="../Imagenes/Siguiente.png" height="40"/>
                </a>
            </td>
        </tr>

    </table>


</body>

</html>
```

### `Parte html/conexiones/Evaluación y Clasificación de Riesgos 2.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon/Evaluación y Clasificación de Riesgos </title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
    <style>
        select.pequeño {
            width: 140px;
            /* Reduce el ancho */
            height: 30px;
            /* Reduce la altura */
            padding: 2px 10px;
            /* Menos espacio interior */
            font-size: 13px;
            /* Texto más compacto */
            border: 0cap
        }

        table.pequeño {
            width: 100%;
            height: 20px;
            padding: 2px 2px;
        }

        a.sc {

            color: black;
        }
    </style>
</head>

<body>
    <form action="">

        <!-- Empezamos creando una tabla, ya que queremos colocar las cosas en el centro y de momento pensamos que es lo más conveniente, tanto por estética como por dificultad.-->
        <table border="1" class="pequeño" cellspacing="0">
            <tr>
                <td style="width: 2%;">
                    <img src="../Imagenes/emoji-marca-reciclaje.png" height="20">
                </td>
                <td style="width: 54%;">
                    <strong>
                        <big>
                            Recyclon
                        </big>
                    </strong>
                </td>
                <td align="center" style="width: 8.75%;">
                    <a href="../Plan De Prevencion Estructurado 2.html" class="sc">
                        Inicio
                    </a>
                </td>

                <td align="left" style="width: 12%;">
                    <select onchange="if (this.value) window.location.href = this.value;" class="pequeño">
                        <option value="Apartados">Apartados</option>
                        <option value="Objetivos2.html">Objetivos</option>
                        <option value="Alcance 2.html">Alcance</option>
                        <option value="Identificación de Riesgos 2.html">Identificación de Riesgos</option>
                        <option value="Evaluación y Clasificación de Riesgos 2.html">Evaluación y
                            Clasificacion de Riesgos</option>
                        <option value="Medidas de Prevención 2.html">Medidas de Prevención</option>
                        <option value="Gestión de Incidentes 2.html">Gestión de Incidentes</option>
                        <option value="Responsabilidades2.html">Responsabilidades</option>
                        <option value="Formación y Comunicación.html">Formación y Comunicación</option>

                    </select>
                </td>
                <td align="center" style="width: 8.75%;">
                    Riesgos
                </td>
            </tr>
        </table>

        <table width="100%" cellspacing="30" cellpadding="10">
            <tr align="center">
                <td>
                    <img src="../Imagenes/Evaluación y clasificación de riesgos2.png" height="150" />
                    <br />
                    PLAN DE PREVENCIÓN · RECYCLON
                    <br />
                    <h1>
                        <a id="EVALUACION"> EVALUACIÓN Y CLASIFICACIÓN DE RIESGOS</a>
                    </h1>
                    La siguiente tabla presenta una valoración orientativa de los riesgos identificados en el apartado
                    anterior, ordenados de mayor a menor nivel. La clasificación definitiva deberá realizarse mediante
                    una
                    evaluación adaptada a las condiciones reales de trabajo.
                </td>
            </tr>
        </table>
        <table width="100%" cellpadding="20" border="1" cellspacing="20">
            <tr align="center">
                <td>
                    <!-- Para que aparezca del tamaño requerido hemos colocado la etiqueta "<big>" tantas veces sean necesarias.-->
                    <big><big><big>5</big></big></big>
                    <br />
                    riesgos de nivel Alto
                </td>
                <td>
                    <big><big><big>11</big></big></big>
                    <br />
                    riesgos de nivel Medio
                </td>
                <td>
                    <big><big><big>3</big></big></big>
                    <br />
                    riesgos de nivel Bajo
                </td>
            </tr>
        </table>

        <table width="100%">
            <tr>
                <td style="width: 5%;">

                </td>
                <td>
                    <h2>
                        Tabla de Riesgo.
                    </h2>

                </td>
            </tr>
        </table>

        <table align="center" valign="middle" border="1" width="80%" cellpadding="10" cellspacing="0">
            <tr align="left">
                <td>
                    <strong>Riesgo.</strong>
                </td>
                <td>
                    <strong>Tipo.</strong>
                </td>
                <td>
                    <strong>Probabilidad.</strong>
                </td>
                <td>
                    <strong>Gravedad.</strong>
                </td>
                <td>
                    <strong>Nivel de Riesgo.</strong>
                </td>
            </tr>
            <tr>
                <td>
                    Accesos no autorizados.
                </td>
                <td>
                    Informático.
                </td>
                <td>
                    Media.
                </td>
                <td>
                    Alta.
                </td>
                <td>
                    Alto.
                </td>
            </tr>
            <tr>
                <td>
                    Fallos de administracion horaria (Fichaje).
                </td>
                <td>
                    Organizativo.
                </td>
                <td>
                    Media.
                </td>
                <td>
                    Baja.
                </td>
                <td>
                    Bajo.
                </td>
            </tr>

            <tr>
                <td>
                    Pérdida de información.
                </td>
                <td>
                    Informático.
                </td>
                <td>
                    Media.
                </td>
                <td>
                    Alta.
                </td>
                <td>
                    Alto.
                </td>
            </tr>

            <tr>
                <td>
                    Ataques de malware o phishing.
                </td>
                <td>
                    Informático.
                </td>
                <td>
                    Alta.
                </td>
                <td>
                    Media.
                </td>
                <td>
                    Alto.
                </td>
            </tr>

            <tr>
                <td>
                    Lesiones al trasladar mobiliario.
                </td>
                <td>
                    Físico.
                </td>
                <td>
                    Media.
                </td>
                <td>
                    Alta.
                </td>
                <td>
                    Alto.
                </td>
            </tr>

            <tr>
                <td>
                    Caída de objetos almacenados.
                </td>
                <td>
                    Fisico.
                </td>
                <td>
                    Media.
                </td>
                <td>
                    Alta.
                </td>
                <td>
                    Alto.
                </td>
            </tr>

            <tr>
                <td>
                    Filtración de datos de clientes y proveedores.
                </td>
                <td>
                    Informático.
                </td>
                <td>
                    Baja.
                </td>
                <td>
                    Alta.
                </td>
                <td>
                    Medio.
                </td>
            </tr>

            <tr>
                <td>
                    Incendio por sobrecarga de regletas o fallo eléctrico.
                </td>
                <td>
                    Eléctrico.
                </td>
                <td>
                    Baja.
                </td>
                <td>
                    Alta.
                </td>
                <td>
                    Medio.
                </td>
            </tr>

            <tr>
                <td>
                    Descargas eléctricas por cables o enchufes dañados.
                </td>
                <td>
                    Eléctrico.
                </td>
                <td>
                    Baja.
                </td>
                <td>
                    Alta.
                </td>
                <td>
                    Medio.
                </td>
            </tr>

            <tr>
                <td>
                    Gases de baterías dañadas o sobrecalentadas.
                </td>
                <td>
                    Químico.
                </td>
                <td>
                    Baja.
                </td>
                <td>
                    Alta.
                </td>
                <td>
                    Medio.
                </td>
            </tr>
            <tr>
                <td>
                    Caídas y tropiezos.
                </td>
                <td>
                    Físicos.
                </td>
                <td>
                    Media.
                </td>
                <td>
                    Media.
                </td>
                <td>
                    Medio.
                </td>
            </tr>

            <tr>
                <td>
                    Estrés laboral.
                </td>
                <td>
                    Psicosocial.
                </td>
                <td>
                    Media.
                </td>
                <td>
                    Media.
                </td>
                <td>
                    Medio.
                </td>
            </tr>

            <tr>
                <td>
                    Cansancio mental por exceso de trabajo.
                </td>
                <td>
                    Psicosocial.
                </td>
                <td>
                    Media.
                </td>
                <td>
                    Media.
                </td>
                <td>
                    Medio.
                </td>
            </tr>
            <tr>
                <td>
                    Avería o fallo de los equipos informáticos.
                </td>
                <td>
                    Informático.
                </td>
                <td>
                    Media.
                </td>
                <td>
                    Media.
                </td>
                <td>
                    Medio.
                </td>
            </tr>

            <tr>
                <td>
                    Posturas inadecuadas.
                </td>
                <td>
                    Ergonómico.
                </td>
                <td>
                    Alta.
                </td>
                <td>
                    Baja.
                </td>
                <td>
                    Medio.
                </td>
            </tr>
            <tr>
                <td>
                    Uso intensivo del teclado y el ratón.
                </td>
                <td>
                    Ergonómico.
                </td>
                <td>
                    Alta.
                </td>
                <td>
                    Baja.
                </td>
                <td>
                    Medio.
                </td>
            </tr>
            <tr>
                <td>
                    Fatiga visual.
                </td>
                <td>
                    Ergonómico.
                </td>
                <td>
                    Alta.
                </td>
                <td>
                    Baja.
                </td>
                <td>
                    Medio.
                </td>
            </tr>
            <tr>
                <td>
                    Conflictos entre compañeros.
                </td>
                <td>
                    Psicosocial.
                </td>
                <td>
                    Baja.
                </td>
                <td>
                    Media.
                </td>
                <td>
                    Bajo.
                </td>
            </tr>
            <tr>
                <td>
                    Polvo y productos de limpieza.
                </td>
                <td>
                    Químico.
                </td>
                <td>
                    Baja.
                </td>
                <td>
                    Baja.
                </td>
                <td>
                    Bajo.
                </td>
            </tr>


        </table>

        <!-- Para tener un mayor "salto de línea", dentro del párrafo hemos puesto un "<br />".-->
        <p>
            <br />
        </p>

        <table width="100%">
            <tr>
                <td style="width: 5%;">

                </td>
                <td>
                    El nivel de riesgo se obtiene combinando la probabilidad de que ocurra el daño con la gravedad de
                    sus
                    consecuencias
                </td>
                <td style="width: 5%;">

                </td>
            </tr>
        </table>

        <p>
            <br />
        </p>
        <table width="100%">
            <tr>
                <td style="width: 5%;">

                </td>
                <td>

                    Los resultados de la tabla muestran que los riesgos más relevantes para Recyclon son los
                    relacionados
                    con la
                    seguridad de la información y con la manipulación de material y mobiliario, por lo que son los que
                    deben
                    atenderse en primer lugar.Los riesgos ergonómicos, psicosociales, eléctricos y químicos tienen un
                    nivel
                    medio o
                    bajo, pero no deben descuidarse, ya que pueden agravarse con el tiempo si no se aplican medidas
                    preventivas.
                    Esta valoración es orientativa y deberá revisarse de forma periódica y cada vez que cambien las
                    instalaciones,
                    los equipos o las tareas del personal.

                </td>
                <td style="width: 5%;">

                </td>
            </tr>
        </table>

        <p>
            <br />
        </p>

        <table border="0" width="100%;">
            <tr>
                <td style="width: 5%;">

                </td>
                <td>
                    <img src="../Imagenes/Flecha simple arriba.png" height="35" />
                </td>
                <td align="left" style="width: 42%;">
                    <a href="#EVALUACION">
                        Volver arriba
                    </a>
                </td>
                <td align="right" style="width: 42%;">
                    <a href="Medidas de Prevención 2.html" title="Medidas de Prevención">
                        Siguiente
                    </a>
                </td>
                <td>
                    <img src="../Imagenes/Flecha simple siguiente.png" height="35" />
                </td>
                <td style="width: 5%;">

                </td>
            </tr>

        </table>
    </form>
</body>

</html>
```

### `Parte html/conexiones/Evaluación y Clasificación de Riesgos.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon/Evaluación y Clasificación de Riesgos</title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
</head>

<body>

    <table border="0" cellpadding="20" width="100%;">
        <tr>
            <td align="left" style="width: 10%;">
                <img src="../Imagenes/Evaluación y clasificación de riesgos2.png" height="80">
            </td>
            <td align="left">
                <strong>
                    <h1><big><a id="EVALUACION">Evaluación y clasificación de Riesgos</a></big></h1>
                </strong>
            </td>
            <td align="right">
                <a href="../Plan De Prevencion Estructurado.html" title="volver">
                   <img src="../Imagenes/volver.png" height="120"></a>
            </td>
        </tr>
        <tr>
            <td colspan="3" align="left">
                La siguiente tabla presenta una valoración orientativa de los riesgos identificados en el apartado
                anterior, ordenados de mayor a menor nivel. La clasificación definitiva deberá realizarse mediante una
                evaluación adaptada a las condiciones reales de trabajo.
            </td>
        </tr>
    </table>

    <table align="center" valign="middle" border="1" width ="80%" cellpadding="10" cellspacing ="0">
        <tr align="left">
            <td>
                <strong><big>Riesgo.</big></strong>
            </td>
            <td>
                <strong><big>Tipo.</big></strong>
            </td>
            <td>
                <strong><big>Probabilidad.</big></strong>
            </td>
            <td>
                <strong><big>Gravedad.</big></strong>
            </td>
            <td>
                <strong><big>Nivel de Riesgo.</big></strong>
            </td>
        </tr>
        <tr>
            <td>
                Accesos no autorizados.
            </td>
            <td>
                Informático.
            </td>
            <td>
                Media.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Alto.
            </td>
        </tr>
        <tr>
            <td>
                Fallos de administracion horaria(Fichaje).
            </td>
            <td>
                Organizativo.
            </td>
            <td>
                Media.
            </td>
            <td>
                Baja.
            </td>
            <td>
                Bajo.
            </td>
        </tr>

        <tr>
            <td>
                Pérdida de información.
            </td>
            <td>
                Informático.
            </td>
            <td>
                Media.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Alto.
            </td>
        </tr>

        <tr>
            <td>
                Ataques de malware o phishing.
            </td>
            <td>
                Informático.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Media.
            </td>
            <td>
                Alto.
            </td>
        </tr>

        <tr>
            <td>
                Lesiones al trasladar mobiliario.
            </td>
            <td>
                Físico.
            </td>
            <td>
                Media.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Alto.
            </td>
        </tr>

        <tr>
            <td>
                Caída de objetos almacenados.
            </td>
            <td>
                Fisico.
            </td>
            <td>
                Media.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Alto.
            </td>
        </tr>

        <tr>
            <td>
                Filtración de datos de clientes y proveedores.
            </td>
            <td>
                Informático.
            </td>
            <td>
                Baja.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Medio.
            </td>
        </tr>

        <tr>
            <td>
                Incendio por sobrecarga de regletas o fallo eléctrico.
            </td>
            <td>
                Eléctrico.
            </td>
            <td>
                Baja.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Medio.
            </td>
        </tr>

        <tr>
            <td>
                Descargas eléctricas por cables o enchufes dañados.
            </td>
            <td>
                Eléctrico.
            </td>
            <td>
                Baja.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Medio.
            </td>
        </tr>

        <tr>
            <td>
                Gases de baterías dañadas o sobrecalentadas.
            </td>
            <td>
                Químico.
            </td>
            <td>
                Baja.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Medio.
            </td>
        </tr>
        <tr>
            <td>
                Caídas y tropiezos.
            </td>
            <td>
                Físicos.
            </td>
            <td>
                Media.
            </td>
            <td>
                Media.
            </td>
            <td>
                Medio.
            </td>
        </tr>

        <tr>
            <td>
                Estrés laboral.
            </td>
            <td>
                Psicosocial.
            </td>
            <td>
                Media.
            </td>
            <td>
                Media.
            </td>
            <td>
                Medio.
            </td>
        </tr>

        <tr>
            <td>
                Cansancio mental por exceso de trabajo.
            </td>
            <td>
                Psicosocial.
            </td>
            <td>
                Media.
            </td>
            <td>
                Media.
            </td>
            <td>
                Medio.
            </td>
        </tr>
        <tr>
            <td>
                Avería o fallo de los equipos informáticos.
            </td>
            <td>
                Informático.
            </td>
            <td>
                Media.
            </td>
            <td>
                Media.
            </td>
            <td>
                Medio.
            </td>
        </tr>

        <tr>
            <td>
                Posturas inadecuadas.
            </td>
            <td>
                Ergonómico.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Baja.
            </td>
            <td>
                Medio.
            </td>
        </tr>
        <tr>
            <td>
                Uso intensivo del teclado y el ratón.
            </td>
            <td>
                Ergonómico.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Baja.
            </td>
            <td>
                Medio.
            </td>
        </tr>
        <tr>
            <td>
                Fatiga visual.
            </td>
            <td>
                Ergonómico.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Baja.
            </td>
            <td>
                Medio.
            </td>
        </tr>
        <tr>
            <td>
                Conflictos entre compañeros.
            </td>
            <td>
                Psicosocial.
            </td>
            <td>
                Baja.
            </td>
            <td>
                Media.
            </td>
            <td>
                Bajo.
            </td>
        </tr>
        <tr>
            <td>
                Polvo y productos de limpieza.
            </td>
            <td>
                Químico.
            </td>
            <td>
                Baja.
            </td>
            <td>
                Baja.
            </td>
            <td>
                Bajo.
            </td>
        </tr>


    </table>

    <p>
        El nivel de riesgo se obtiene combinando la probabilidad de que ocurra el daño con la gravedad de sus
        consecuencias
    </p>

    <p>
        Los resultados de la tabla muestran que los riesgos más relevantes para Recyclon son los relacionados con la
        seguridad de la información y con la manipulación de material y mobiliario, por lo que son los que deben
        atenderse en primer lugar.Los riesgos ergonómicos, psicosociales, eléctricos y químicos tienen un nivel medio o
        bajo, pero no deben descuidarse, ya que pueden agravarse con el tiempo si no se aplican medidas preventivas.
        Esta valoración es orientativa y deberá revisarse de forma periódica y cada vez que cambien las instalaciones,
        los equipos o las tareas del personal.
    </p>
    <table border="0" width="100%;">
        <tr>
            <td align="left">
                <a href="#EVALUACION">
                    <img src="../Imagenes/arriba.png" height="40">
                </a>
            </td>
            <td align="right">
                <a href="Medidas de Prevención.html" title="Medidas de Prevención">
                    <img src="../Imagenes/Siguiente.png" height="40"></h3>
                </a>
            </td>
        </tr>

    </table>
</body>

</html>
```

### `Parte html/conexiones/Formación y Comunicación.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon/Formación y Comunicación </title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
    <style>
        select.pequeño {
            width: 140px;
            /* Reduce el ancho */
            height: 30px;
            /* Reduce la altura */
            padding: 2px 10px;
            /* Menos espacio interior */
            font-size: 13px;
            /* Texto más compacto */
            border: 0cap
        }

        table.pequeño {
            width: 100%;
            height: 20px;
            padding: 2px 2px;
        }

        a.sc {

            color: black;
        }
    </style>
</head>

<body>
    <form action="">

        <!-- Empezamos creando una tabla, ya que queremos colocar las cosas en el centro y de momento pensamos que es lo más conveniente, tanto por estética como por dificultad.-->
        <table border="1" class="pequeño" cellspacing="0">
            <tr>
                <td style="width: 2%;">
                    <img src="../Imagenes/emoji-marca-reciclaje.png" height="20">
                </td>
                <td style="width: 54%;">
                    <strong>
                        <big>
                            Recyclon
                        </big>
                    </strong>
                </td>
                <td align="center" style="width: 8.75%;">
                    <a href="../Plan De Prevencion Estructurado 2.html" class="sc">
                        Inicio
                    </a>
                </td>

                <td align="left" style="width: 12%;">
                    <select onchange="if (this.value) window.location.href = this.value;" class="pequeño">
                        <option value="Apartados">Apartados</option>
                        <option value="Objetivos2.html">Objetivos</option>
                        <option value="Alcance 2.html">Alcance</option>
                        <option value="Identificación de Riesgos 2.html">Identificación de Riesgos</option>
                        <option value="Evaluación y Clasificación de Riesgos 2.html">Evaluación y
                            Clasificacion de Riesgos</option>
                        <option value="Medidas de Prevención 2.html">Medidas de Prevención</option>
                        <option value="Gestión de Incidentes 2.html">Gestión de Incidentes</option>
                        <option value="Responsabilidades2.html">Responsabilidades</option>
                        <option value="Formación y Comunicación.html">Formación y Comunicación</option>

                    </select>
                </td>
                <td align="center" style="width: 8.75%;">
                    Riesgos
                </td>
            </tr>
        </table>
        <!-- cabecera -->
        <table border="0">
            <tr align="center">
                <td colspan="3">
                    <img src="../Imagenes/Formación y comunicación2.png" height=" 150" />
                </td>
            </tr>
            <tr align="center">
                <td colspan="3">
                    PLAN DE PREVENCIÓN · RECYCLON
                </td>
            </tr>
            <tr align="center">
                <td colspan="3">
                    <h1> <a id="FORMACION">Formación y Comunicación</h1>
                </td>
            </tr>
            <tr>
                <td style="width: 20%;">

                </td>
                <td align="center">
                    <p>
                        El personal deberá recibir información adecuada sobre los riesgos de su puesto y las
                        medidas
                        de prevención correspondientes. Un plan solo funciona si las personas lo conocen y saben
                        aplicarlo.
                    </p>
                </td>
                <td style="width:21%;">

                </td>
            </tr>
        </table>

        <!-- Para un mayor "salto de linea" colocamos doble "<br />"-->
        <p>
            <br />
            <br />
        </p>

        <!-- índice -->

        <table align="center" border="0 " cellpadding="10" cellspacing="10">
            <tr align="center">
            <tr>
                <td>
                    <a href="#CONTENIDO" title="Dirigete al contenido sobre la formación.">1.
                        Contenido de la formación</a>
                </td>
                <td>
                    <a href="#RESUMEN" title="Dirigete a un resumen del tema.">2. Resumen del
                        tema.</a>
                </td>

                <td>
                    <a href="#MEDIOS" title="Dirigite a medios de comunicación">3. Medios de Comunicación.
                </td>
                <td>

                </td>
            </tr>
        </table>

        <p>
            <br />
            <br />
        </p>
        <!-- contenido -->
        <h3>
            <strong><big> <a id="CONTENIDO">1. Contenido de la Formación.</a></big></strong>
        </h3>

        <p>
            Formación y Comunicación incluirán:
        </p>
        <table border="1" align="center" style="width: 80%; " cellspacing="20" cellpadding="60">
            <tr>
                <td style="width: 50%;">
                    <img src="../Imagenes/ordenador.png" height="50" />
                    <br />
                    <br />
                    <strong>
                        <big>
                            Uso seguro de los equipos informáticos.
                        </big>
                    </strong>
                    <br />
                    <br />
                    Manejo correcto de los ordenadores, regletas y de los dispositivos, qué hacer ante una
                    avería o una batería dañada.
                </td>

                <td style="width:50%;">
                    <img src="../Imagenes/correo.png" height="50" />
                    <br />
                    <br />
                    <strong>
                        <big>
                            Correos fraudulentos y amenazas digitales.
                        </big>
                    </strong>
                    <br />
                    <br />
                    Cómo reconocer el phishing, enlaces sospechosos y los archivos adjuntos
                    peligrosos.
                </td>
            </tr>

            <tr>
                <td>
                    <img src="../Imagenes/llave.png" height="50" />
                    <br />
                    <br />
                    <strong>
                        <big>
                            Contraseñas y datos personales.
                        </big>
                    </strong>
                    <br />
                    <br />
                    Contraseñas seguras, autenticación en dos pasos y cuidado de los datos de
                    los clientes y proveedores.
                </td>

                <td>
                    <img src="../Imagenes/advertencia.png" height="50" />
                    <br />
                    <br />
                    <strong>
                        <big>
                            Caídas, golpes y sobreesfuerzos.
                        </big>
                    </strong>
                    <br />
                    <br />
                    Orden en las zonas de paso, almacenamiento seguro y técnicas correctas para
                    mover el mobiliario.
                </td>
            </tr>
            <tr>
                <td>
                    <img src="../Imagenes/silla.png" height="50" />
                    <br />
                    <br />
                    <strong>
                        <big>
                            Ergonomía y hábitos saludables.
                        </big>
                    </strong>
                    <br />
                    <br />
                    Postura, pausas, iluminación y posición de las pantallas durante el trabajo.
                </td>

                <td>
                    <img src="../Imagenes/puerta.png" height="50" />
                    <br />
                    <br />
                    <strong>
                        <big>
                            Emergencia y evacuación.
                        </big>
                    </strong>
                    <br />
                    <br />
                    Vías de salida, medios de emergencia y a quien avisar.
                </td>
            </tr>
        </table>

        <!-- Colocamos un párrafo con un "<br />" para un salto de linea. -->
        <p>
            <br />
        </p>

        <h3>
            <strong>
                <big>
                    <a id="RESUMEN">
                        2. Resumen por tema.
                    </a>
                </big>
            </strong>
        </h3>

        <p>
            Propuesta orientativa de destinatarios y frecuencia.
        </p>

        <table border="1" align="center" width="80%; " cellpadding="30">
            <tr>
                <td style="width: 20%;">
                    TEMA
                </td>
                <td>
                    RIESGOS QUE PREVIENEN
                </td>
                <td>
                    AFECTAN A
                </td>
                <td>
                    CUÁNDO
                </td>
            </tr>

            <tr>
                <td>
                    Uso seguro de equipos informáticos.
                </td>
                <td>
                    Averías, descargas y fallos de equipos.
                </td>
                <td>
                    Todo el personal.
                </td>
                <td>
                    Al incorporarse y cada año.
                </td>
            </tr>

            <tr>
                <td>
                    Correos fraudulentos y amenazas digitales.
                </td>
                <td>
                    Malware, phishing y accesos no autorizados.
                </td>
                <td>
                    Todo el personal.
                </td>
                <td>
                    Cada año y ante nuevas amenazas.
                </td>
            </tr>

            <tr>
                <td>
                    Contraseñas y datos personales.
                </td>
                <td>
                    Accesos no autorizados, filtración y pérdida de datos.
                </td>
                <td>
                    Todo el personal.
                </td>
                <td>
                    Al incorporarse y cada año.
                </td>
            </tr>

            <tr>
                <td>
                    Caídas, golpes y sobreesfuerzos.
                </td>
                <td>
                    Caídas, lesiones al trasladar mobiliario y caída de objetos.
                </td>
                <td>
                    Personal de almacén y traslado.
                </td>
                <td>
                    Al incorporarse y antes de nuevas tareas.
                </td>
            </tr>

            <tr>
                <td>
                    Ergonomía y hábitos saludables.
                </td>
                <td>
                    Posturas inadecuadas, fatiga visual y estrés.
                </td>
                <td>
                    Personal de oficina.
                </td>
                <td>
                    Al incorporarse y realizar revisiones anuales.
                </td>
            </tr>

            <tr>
                <td>
                    Emergencia y evacuación.
                </td>
                <td>
                    Incendio y otras emergencias.
                </td>
                <td>
                    Todo el personal.
                </td>
                <td>
                    Al incorporarse y simulacros anuales.
                </td>
            </tr>
        </table>

        <h2>
            <strong>
                <a id="MEDIOS">
                    3. Medios de comunicación
                </a>
            </strong>
        </h2>

        <p>
            Las normas y los cambios importantes se comunicarán mediante reuniones, correo electrónico o
            documentos internos.
        </p>

        <table border="1" align="center" width=" 80%;" cellspacing="20" cellpadding="30">
            <tr>
                <td style="width :33.33%;">
                    <img src="../Imagenes/reunión.png" height="50" />
                    <br />
                    <br />
                    <big>
                        <strong>Reuniones</strong>
                    </big>
                    <br />
                    <br />
                    Para explicar novedades, resolver dudas y recoger sugerencias del personal.
                </td>

                <td style="width :33.33%;">
                    <img src="../Imagenes/correo2.png" height="50" />
                    <br />
                    <br />
                    <strong>
                        <big>
                            Correo electrónico
                        </big>
                    </strong>
                    <br />
                    <br />
                    Para avisos rápidos, recordatorios y cambios en las normas.
                </td>

                <td style="width :33.33%;">
                    <img src="../Imagenes/documento.png" height="50" />
                    <br />
                    <br />
                    <strong>
                        <big>
                            Documentos internos
                        </big>
                    </strong>
                    <br />
                    <br />
                    Para consultar el plan, los procedimientos y los teléfonos de emergencia.
                </td>
            </tr>

        </table>

        <!-- En este párrafo volvemos a colocar doble "<br />" para un mayor "salto de linea". -->
        <p>
            <br />
            <br />

        </p>

        <table border="0" width="90%;" cellpadding="40" align="center">
            <tr>
                <td>
                    Además de recibir información, el personal podrá comunicar dudas, riesgos y
                    propuestas de
                    mejora a los responsables. La formación se repetirá de forma periódica y siempre
                    que cambien
                    las tareas, los equipos o las instalaciones.
                    <br />
                    Se aprovecharán los incidentes
                    registrados
                    para reforzar los temas donde más fallos haya. Así, el plan se mantiene vivo, el
                    personal
                    sabe cómo actuar y los riesgos se reducen con el tiempo.

                </td>
            </tr>
        </table>

        <table border="0" width="100%;">

            <tr>
                <td align="left" style="width: 4%">
                    <a href="#FORMACION" title="Vuelve a la parte de arriba.">
                        <img src="../Imagenes/Flecha simple arriba.png" height="35" />
                    </a>
                </td>

                <td align="left" valign="left">
                    <a href="#FORMACION" title="Vuelve a la parte de arriba.">
                        Volver arriba
                    </a>
                </td>

                <td align="right" valign="right">
                    <a href="../Plan De Prevencion Estructurado 2.html" title="Vuelve a la parte de arriba.">
                        Volver a Inicio
                    </a>
                </td>

                <td align="right" style="width: 4%">
                    <a href="Formación y Comunicación.html" title="Gestión de Incidentes">
                        <img src="../Imagenes/Flecha simple siguiente.png" height="35" />
                    </a>
                </td>
            </tr>
        </table>
    </form>
</body>

</html>
```

### `Parte html/conexiones/Formulario Incidentes.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon/Identificación de Riesgos </title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
    <style>
        select.pequeño {
            width: 230px;
            height: 30px;
            padding: 2px 10px;
            font-size: 13px;


        }

        table.pequeño {
            width: 100%;
            height: 20px;
            padding: 2px 2px;
        }

        a.sc {

            color: rgb(0, 0, 0);
        }

        input.pequeño {
            height: 25px;
            width: 200px;
        }
    </style>
</head>

<body>
    <form action="mailto:dayana.julia.ortiz.lopes@zabalburu.org" method="post"
        enctype="application/x-www-form-urlencoded">
        <!-- Empezamos creando una tabla, ya que queremos colocar las cosas en el centro y de momento pensamos que es lo más conveniente, tanto por estética como por dificultad.-->
        <table border="1" class="pequeño" cellspacing="0">
            <tr>
                <td style="width: 2%;">
                    <img src="../Imagenes/emoji-marca-reciclaje.png" height="20">
                </td>
                <td style="width: 54%;">
                    <strong>
                        <big>
                            Recyclon
                        </big>
                    </strong>
                </td>
                <td align="center" style="width: 8.75%;">
                    <a href="../Plan De Prevencion Estructurado 2.html" class="sc">
                        Inicio
                    </a>
                </td>

                <td align="left" style="width: 12%;">
                    <select onchange="if (this.value) window.location.href = this.value;" class="pequeño">
                        <option value="Apartados">Apartados</option>
                        <option value="Objetivos2.html">Objetivos</option>
                        <option value="Alcance 2.html">Alcance</option>
                        <option value="Identificación de Riesgos 2.html">Identificación de Riesgos</option>
                        <option value="Evaluación y Clasificación de Riesgos 2.html">Evaluación y
                            Clasificacion de Riesgos</option>
                        <option value="Medidas de Prevención 2.html">Medidas de Prevención</option>
                        <option value="Gestión de Incidentes 2.html">Gestión de Incidentes</option>
                        <option value="Responsabilidades2.html">Responsabilidades</option>
                        <option value="Formación y Comunicación.html">Formación y Comunicación</option>

                    </select>
                </td>
                <td align="center" style="width: 8.75%;">
                    Riesgos
                </td>
            </tr>
        </table>
        <table width="100%">
            <tr align="center">
                <td id="EVALUACION">
                    <img src="../Imagenes/icono-identificacion-riesgos.png" height="150" />
                    <br />
                    PLAN DE PREVENCIÓN · RECYCLON
                    <br />
                    <h1 id="inicio">
                        FORMULARIO DE RIESGOS
                    </h1>
                    Cuéntanos qué ha ocurrido o qué riesgo has detectado. Tu aviso llegará a la persona responsable para
                    que pueda actuar cuanto antes.
                </td>
            </tr>
        </table>
        <p>
            <br />
            <br />
        </p>
        <table width="100%">
            <tr>
                <td rowspan="2">
                    <img src="../Imagenes/Plan de emergencia y autoprotección.png" alt="Imagen de Emergencia">
                </td>
                <td>
                    <strong>
                        ¿HAY HERIDOS O PELIGROS INMEDIATOS?
                    </strong>
                </td>
            </tr>
            <tr>
                <td valign="Top">
                    Avisa en persona o llama al 112. Este formulario sirve para comunicar el incidente, no sustituye a
                    una emergencia.
                </td>
            </tr>
        </table>
        <p>
            <br />
            <br />
        </p>
        <table width="100%">
            <tr>
                <td rowspan="2" style="width: 5%;">

                </td>
                <td>
                    <h3>
                        1. Quién Avisa
                    </h3>
                </td>
                <td rowspan="2" style="width: 5%;">

                </td>
            </tr>
            <tr valign="Top" style="color: gray;">
                <td>
                    Información necesaria para que el Responsable pueda contactar contigo.
                </td>
            </tr>
        </table>
        <p>
        </p>
        <table width="100%" border="0">
            <tr>
                <td rowspan="2" style="width: 5%;">

                </td>
                <td style="width: 30%;">

                    <label for="nombre">
                        Nombre y Apellido

                    </label>

                </td>
                <td style="width: 30;">
                    <label for="Correo">
                        Correo Eléctronico
                    </label>
                </td>
                <td style="width: 30;">
                    <label for="Zona">
                        Zona o Actividad
                    </label>
                </td>
                <td rowspan="2" style="width: 5%;">

                </td>
            </tr>
            <tr>
                <td>
                    <input type="text" name="Nombre y Apellido" id="nombre" value="Tu nombre" class="pequeño">
                </td>
                <td>
                    <input type="text" name="Correo" id="Correo" value="Como Localizarte" class="pequeño">
                </td>
                <td>
                    <select name="Zona" id="Zona" class="pequeño">
                        <option value="Oficinas y equipos informaticos">
                            Oficinas y equipos informáticos
                        </option>
                        <option value="Gestión de información comercial">
                            Gestión de información comercial
                        </option>
                        <option value="Compra y Venta de material">
                            Compra y Venta de material
                        </option>
                        <option value="Almacenamiento y Translado">
                            Almacenamiento y Translado
                        </option>
                        <option value="Instalaciones">
                            Instalaciones
                        </option>
                    </select>
                </td>
            </tr>
        </table>
        <table width="100%">
            <tr>
                <td rowspan="2" style="width: 5%;">

                </td>
                <td>
                    <h3>
                        2. Tipo de Riesgo
                    </h3>
                </td>
                <td rowspan="2" style="width: 5%;">

                </td>
            </tr>
            <tr valign="Top" style="color: gray;">
                <td>
                    Elige la categoria y el Riesgo que mas se parezca a lo ocurrido.
                </td>
            </tr>
        </table>

    </form>
</body>

</html>
```

### `Parte html/conexiones/Gestión de Incidentes 2.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon/Gestión de Incidentes </title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
    <style>
        select.pequeño {
            width: 140px;
            /* Reduce el ancho */
            height: 30px;
            /* Reduce la altura */
            padding: 2px 10px;
            /* Menos espacio interior */
            font-size: 13px;
            /* Texto más compacto */
            border: 0cap
        }

        table.pequeño {
            width: 100%;
            height: 20px;
            padding: 2px 2px;
        }

        a.sc {

            color: black;
        }
    </style>
</head>

<body>
    <form action="">

        <!-- Empezamos creando una tabla, ya que queremos colocar las cosas en el centro y de momento pensamos que es lo más conveniente, tanto por estética como por dificultad.-->
        <table border="1" class="pequeño" cellspacing="0">
            <tr>
                <td style="width: 2%;">
                    <img src="../Imagenes/emoji-marca-reciclaje.png" height="20">
                </td>
                <td style="width: 54%;">
                    <strong>
                        <big>
                            Recyclon
                        </big>
                    </strong>
                </td>
                <td align="center" style="width: 8.75%;">
                    <a href="../Plan De Prevencion Estructurado 2.html" class="sc">
                        Inicio
                    </a>
                </td>

                <td align="left" style="width: 12%;">
                    <select onchange="if (this.value) window.location.href = this.value;" class="pequeño">
                        <option value="Apartados">Apartados</option>
                        <option value="Objetivos2.html">Objetivos</option>
                        <option value="Alcance 2.html">Alcance</option>
                        <option value="Identificación de Riesgos 2.html">Identificación de Riesgos</option>
                        <option value="Evaluación y Clasificación de Riesgos 2.html">Evaluación y
                            Clasificacion de Riesgos</option>
                        <option value="Medidas de Prevención 2.html">Medidas de Prevención</option>
                        <option value="Gestión de Incidentes 2.html">Gestión de Incidentes</option>
                        <option value="Responsabilidades2.html">Responsabilidades</option>
                        <option value="Formación y Comunicación.html">Formación y Comunicación</option>

                    </select>
                </td>
                <td align="center" style="width: 8.75%;">
                    Riesgos
                </td>
            </tr>
        </table>
        <!-- Para que quedase mejor estéticamente decidimos colocar "cellpadding" a 20 -->

        <table width="100%" cellpadding="20">
            <tr align="center">
                <td>
                    <img src="../Imagenes/Gestión de incidentes2.png" height="150" />
                    <br />
                    PLAN DE PREVENCIÓN · RECYCLON
                    <br />
                    <h1>
                        <a id="GESTIÓN">
                            GESTIÓN DE INCIDENTES
                        </a>
                    </h1>
                    <br />
                    Todos los incidentes relevantes, tanto informáticos como laborales, deberán comunicarse y
                    registrarse.
                    Esto permite actuar con rapidez, conocer qué ocurre realmente en Recyclon y evitar que los problemas
                    se
                    repitan.
                </td>
            </tr>
        </table>

        <table width="100%" cellspacing="30" border="1" cellpadding="20">
            <tr align="center">
                <td>
                    <a href="#INCIDENTE" title="Dirigase a ver que se considera un incidente.">Qué se considera un
                        incidente</a>
                </td>
                <td>
                    <a href="#PROCEDIMIENTO" title="Dirigase a ver como se debe actuar.">Procedimiento de actuación</a>
                </td>
                <td>
                    <a href="#REGISTRO" title="Dirigase a ver el registro de incidentes.">Registro de incidentes</a>
                </td>
            </tr>
        </table>

        <!-- Colocamos un "salto de linea" dentro de un párrafo. -->
        <p>
            <br />
        </p>

        <table>
            <tr>
                <td rowspan="2" style="width: 5%;">
                </td>

                <td>
                    <h2 id="INCIDENTE">
                        1. Que se considera un incidente.
                    </h2>
                </td>

                <td rowspan="2" style="width: 5%;">
                </td>
            </tr>

            <tr>
                <td>
                    Se considera incidente cualquier suceso que haya causado, o pueda causar, un daño a las personas, a
                    los equipos
                    o a la información. Por ejemplo:
                    <br />
                </td>
            </tr>
        </table>

        <table align="center" border="1" cellpadding="20" cellspacing="20" width="90%">
            <tr>
                <td style="width: 50%;">
                    <img src="../Imagenes/Gestion ordenador.png" height="50" />
                    <br />
                    <h3>
                        Informáticos
                    </h3>
                    Acceso no autorizado, pérdida de datos, virus, correo sospechoso o avería de un equipo.
                </td>
                <td>
                    <img src="../Imagenes/Gestion chaleco.png" height="50" />
                    <br />
                    <h3>
                        Laborales
                    </h3>
                    Caídas, golpes, lesiones al mover mobiliario, molestias persistentes, un cable dañado o una
                    situación de
                    riesgo detectada a tiempo (casi accidente).
                </td>
            </tr>
        </table>

        <table width="100%">
            <tr>
                <!-- Para que el texto visualmente quede mejor, hemos colocado un "rowspan" a 2. -->
                <td style="width: 5%;" rowspan="2">

                </td>
                <td>
                    <h2 id="PROCEDIMIENTO">
                        2. Procedimiento de actuación.
                    </h2>
                </td>
                <td rowspan="2" style="width: 5%;">

                </td>
            </tr>
            <tr>
                <td>
                    El procedimiento será el siguiente:
                    <br />
                </td>
            </tr>
        </table>
        <p>
            <br />
        </p>
        <table cellpadding="40">
            <tr>
                <td rowspan="5" style="width: 5%;">

                </td>
                <td>
                    <img src="../Imagenes/Gestion comunicación.png" height="50" />
                </td>
                <td>
                    <strong>
                        1. Comunicación.
                    </strong>
                    <br />
                    Informar de lo ocurrido a la persona responsable lo antes posible, sin esperar a que el problema
                    empeore.
                </td>
                <td rowspan="5" style="width: 5%;">

                </td>
            </tr>
            <tr>
                <td>
                    <img src="../Imagenes/Gestion Registro.png" height="50" />
                </td>
                <td>
                    <strong>
                        2.Registro.
                    </strong>
                    <br />
                    Anotar la fecha, el tipo de incidente y sus consecuencias.
                </td>
            </tr>
            <tr>
                <td>
                    <img src="../Imagenes/Gestion analisis.png" height="50" />
                </td>
                <td>
                    <strong>
                        3. Analisis.
                    </strong>
                    <br />
                    Investigar las posibles causas.
                </td>
            </tr>
            <tr>
                <td>
                    <img src="../Imagenes/Gestion corrección.png" height="50" />
                </td>
                <td>
                    <strong>
                        4. Corrección.
                    </strong>
                    <br />
                    Aplicar las medidas necesarias para resolver el problema.
                </td>
            </tr>
            <tr>
                <td>
                    <img src="../Imagenes/Gestion seguimiento.png" height="50" />
                </td>
                <td>
                    <strong>
                        5. Seguimiento.
                    </strong>
                    <br />
                    Comprobar que la solución ha funcionado y que se han reducido las posibilidades de repetición.
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table width="100%">
            <tr>
                <td style="width: 5%;">

                </td>
                <td>
                    <h2>
                        Resumen del procedimiento.
                    </h2>
                </td>
                <td style="width: 5%;">

                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <!-- Para que la tabla esté más centrada y no ocupe toda la pantalla, hemos colocado el "width" a 90%. -->
        <table align="center" width="90%" border="1" cellspacing="0" cellpadding="20">
            <tr>
                <td>
                    <strong>
                        Paso
                    </strong>
                </td>
                <td>
                    <strong>
                        Qué se hace
                    </strong>
                </td>
                <td>
                    <strong>
                        Quién Actúa
                    </strong>
                </td>
                <td>
                    <strong>
                        Cuándo
                    </strong>
                </td>
            </tr>

            <tr>
                <td>
                    1. Comunicación
                </td>
                <td>
                    Avisar a la persona responsable
                </td>
                <td>
                    Quien detecta el incidente
                </td>
                <td>
                    De inmediato
                </td>
            </tr>

            <tr>
                <td>
                    2. Registro
                </td>
                <td>
                    Anotar fecha, tipo y consecucias
                </td>
                <td>
                    Persona responsable
                </td>
                <td>
                    El mismo día
                </td>
            </tr>

            <tr>
                <td>
                    3. Análisis
                </td>
                <td>
                    Investigar las causas
                </td>
                <td>
                    Persona responsable y personal implicado
                </td>
                <td>
                    En pocos días
                </td>
            </tr>

            <tr>
                <td>
                    4. Corrección
                </td>
                <td>
                    Aplicar las medidas necesarias
                </td>
                <td>
                    Dirección y persona responsable
                </td>
                <td>
                    Lo antes posible
                </td>
            </tr>

            <tr>
                <td>
                    5. Seguimiento
                </td>
                <td>
                    Comprobar que la solución funciona
                </td>
                <td>
                    Persona responsable
                </td>
                <td>
                    Pasado un tiempo prudencial
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table width="100%">
            <tr>
                <td rowspan="2" style="width: 5%;">

                </td>

                <td>
                    <h2 id="REGISTRO">
                        3. Registro de incidentes
                    </h2>
                </td>
                <td rowspan="2" style="width: 5%;">

                </td>
            </tr>

            <tr>
                <td>
                    Cada incidente se anotará en un registro con los siguientes datos, que servirá también para revisar
                    el
                    plan de forma periódica:
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table align="center" width="90%" border="1" cellpadding="20">
            <tr>
                <td>
                    <strong>
                        Fecha
                    </strong>
                </td>

                <td>
                    <strong>
                        Tipo
                    </strong>
                </td>

                <td>
                    <strong>
                        Descripción
                    </strong>
                </td>

                <td>
                    <strong>
                        Consecuencias
                    </strong>
                </td>

                <td>
                    <strong>
                        Causa
                    </strong>
                </td>

                <td>
                    <strong>
                        Medida aplicada
                    </strong>
                </td>

                <td>
                    <strong>
                        Estado
                    </strong>
                </td>
            </tr>

            <tr>
                <td>
                    Ejemplo 12/11
                </td>

                <td>
                    Informático
                </td>

                <td>
                    <!-- Para que no quede todo de seguido y no haya ruido visual en la tabla, los hemos separado con "<br />". -->
                    Correo
                    <br />
                    Sospechoso
                    <br />
                    Recibido
                </td>

                <td>
                    Ninguna
                </td>

                <td>
                    Intento de phishing
                </td>

                <td>
                    Aviso y bloqueo del remitente
                </td>

                <td>
                    Cerrado
                </td>
            </tr>

            <tr>
                <td colspan="7">
                </td>
            </tr>

            <tr>
                <td colspan="7">
                </td>
            </tr>
        </table>

        <table width="100%">
            <tr>
                <td style="width: 5%;">
                </td>

                <td align="center">
                    Tipo: informático o laboral. Estado: abierto o cerrado. La primera fila es solo un ejemplo.
                </td>

                <td style="width: 5%;">
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table>
            <tr>
                <td style="width: 5%;">
                </td>

                <td>
                    Los incidentes se comunicarán sin miedo a represalias, porque su objetivo es mejorar y no buscar
                    culpables. Con los datos del registro se podrá comprobar si los riesgos de la tabla de evaluación
                    estaban bien valorados, detectar problemas que se repiten y actualizar las medidas de prevención.
                    Así,
                    la gestión de incidentes cierra el ciclo del plan: se previene, se actúa cuando algo falla y se
                    aprende
                    para que no vuelva a ocurrir.
                </td>

                <td style="width: 5%;">
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table border="0" width="100%;">
            <tr>
                <td style="width: 5%;">
                </td>

                <td>
                    <img src="../Imagenes/Flecha simple arriba.png" height="35" />
                </td>

                <td align="left" style="width: 42%;">
                    <a href="#GESTIÓN" title="Dirígase a arriba del todo">
                        Volver arriba
                    </a>
                </td>

                <td align="right" style="width: 42%;">
                    <a href="Responsabilidades2.html" title="Medidas de Prevención">
                        Siguiente
                    </a>
                </td>

                <td>
                    <img src="../Imagenes/Flecha simple siguiente.png" height="35" />
                </td>

                <td style="width: 5%;">
                </td>
            </tr>

        </table>
    </form>
</body>

</html>
```

### `Parte html/conexiones/Gestión de Incidentes.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon/Gestión de incidentes</title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
</head>

<body>

    <table border="0" cellpadding="20" width="100%;">
        <tr>
            <td align="left" style="width: 10%;">
                <img src="../Imagenes/Gestión de incidentes2.png" height="80">
            </td>
            <td align="left">
                <strong>
                    <h1><big><a id="GESTION">Gestión de Incidentes</a></big></h1>
                </strong>
            </td>
            <td align="right">
                <a href="../Plan De Prevencion Estructurado.html" title="volver">
                    <img src="../Imagenes/volver.png" height="120"></a>
            </td>
        </tr>
        <tr>
            <td colspan="3" align="left">
                Todos los incidentes relevantes, tanto informáticos como laborales, deberán comunicarse y registrarse.
                Esto permite actuar con rapidez, conocer qué ocurre realmente en Recyclon y evitar que los problemas se
                repitan.
            </td>
        </tr>
    </table>
    <table align="center" valign="middle" border="0" width=" 100%;">
        <tr>
            <td>
                <strong><big><a href="#INCIDENTE" title="Dirigete a ver que se considera un incidente.">Que se
                            considera un incidente.</a></big></strong>
            </td>
            <td>
                <strong><big><a href="#PROCEDIMIENTO"
                            title="Dirigete a ver el procedimiento de actuación.">Procedimiento de
                            actuación.</a></big></strong>
            </td>
            <td>
                <strong><big><a href="#REGISTRO"
                            title="Dirigete a ver como se anotan los registros de un incidente.">Registro de
                            incidentes.</a></big></strong>
            </td>
        </tr>
    </table>

    <br />
    <br />
    <h3>
        <strong><a id="INCIDENTE">Que se considera un incidente.</a></strong>
    </h3>
    <p>
        Se considera incidente cualquier suceso que haya causado, o pueda causar, un daño a las personas, a los
        equipos
        o a la información. Por ejemplo:
    </p>

    <ul>
        <li>
            <strong>Informáticos:</strong> acceso no autorizado, pérdida de datos, virus, correo sospechoso o avería
            de
            un equipo.
        </li>
        <br />
        <li>
            <strong>Laborales:</strong> caídas, golpes, lesiones al mover mobiliario, molestias persistentes, un
            cable
            dañado o una situación de riesgo detectada a tiempo (casi accidente).
        </li>
    </ul>
    <h3><a href="#GESTION" title="Dirigete a la parte de arriba de la página.">Volver arriba.</a></h3>
    <br />
    <h3>
        <strong><a id="PROCEDIMIENTO">Procedimiento de actuación.</a></strong>
    </h3>
    <p>
        El procedimiento será el siguiente:
    </p>
    <ol>
        <li>
            <strong>Comunicación:</strong> informar de lo ocurrido a la persona responsable lo antes posible, sin
            esperar a que el problema empeore.
        </li>
        <br />
        <li>
            <strong>Registro:</strong> anotar la fecha, el tipo de incidente y sus consecuencias.
        </li>
        <br />
        <li>
            <strong>Análisis:</strong> investigar las posibles causas.
        </li>
        <br />
        <li>
            <strong>Corrección:</strong> aplicar las medidas necesarias para resolver el problema.
        </li>
        <br />
        <li>
            <strong>Seguimiento:</strong> comprobar que la solución ha funcionado y que se han reducido las
            posibilidades de repetición.
        </li>
    </ol>
    <br />
    <p>
        Resumen del procedimiento:
    </p>

    <table border="1" width=" 80%;" align="center" cellpadding="20">
        <tr>
            <th>
                Paso.
            </th>
            <th>
                Qué se hace.
            </th>
            <th>
                Quién actúa.
            </th>
            <th>
                Cuándo.
            </th>
        </tr>
        <tr>
            <td>
                1. Comunicación.
            </td>
            <td>
                Avisar a la persona Responsable.
            </td>
            <td>
                Quien detecta el incidente.
            </td>
            <td>
                De inmediato.
            </td>
        </tr>
        <tr>
            <td>
                2. Registro.
            </td>
            <td>
                Anotar fecha, tipo y consecuencias.
            </td>
            <td>
                Persona Responsable.
            </td>
            <td>
                El mismo día.
            </td>
        </tr>
        <tr>
            <td>
                3. Analisis.
            </td>
            <td>
                Investigar las causas.
            </td>
            <td>
                Persona Responsable y personal implicado.
            </td>
            <td>
                En pocos dias.
            </td>
        </tr>
        <tr>
            <td>
                4. Corrección.
            </td>
            <td>
                Aplicar las medidas necesarias.
            </td>
            <td>
                Dirección y persona responsable.
            </td>
            <td>
                Lo antes posible.
            </td>
        </tr>
        <tr>
            <td>
                5. Seguimiento.
            </td>
            <td>
                Comprobar que la solución funciona.
            </td>
            <td>
                Persona responsalbe.
            </td>
            <td>
                Pasado un tiempo prudencial.
            </td>
        </tr>
    </table>
    <h3><a href="#GESTION" title="Dirigete a la parte de arriba de la página."><img src="../Imagenes/arriba.png" height="40"></a></h3>
   
    <h3>
        <strong><a id="REGISTRO">Registro de incidentes.</a></strong>
    </h3>
    <p>
        Cada incidente se anotará en un registro con los siguientes datos, que servirá también para revisar el plan
        de
        forma periódica:
    </p>
    <table border="1" align="center" width="80%;">
        <tr>
            <th>
                Fecha.
            </th>
            <th>
                Tipo(informático o laboral).
            </th>
            <th>
                Descripción.
            </th>
            <th>
                Consecuencias.
            </th>
            <th>
                Causa.
            </th>
            <th>
                Medida aplicada.
            </th>
            <th>
                Estado (Abierto/Cerrado).
            </th>
        </tr>
    </table>
    <br />
    <p>
        Los incidentes se comunicarán sin miedo a represalias, porque su objetivo es mejorar y no buscar culpables.
        Con
        los datos del registro se podrá comprobar si los riesgos de la tabla de evaluación estaban bien valorados,
        detectar problemas que se repiten y actualizar las medidas de prevención. Así, la gestión de incidentes
        cierra
        el ciclo del plan: se previene, se actúa cuando algo falla y se aprende para que no vuelva a ocurrir.
    </p>
    <table border="0" width="100%">
        <tr>
            <td align="left">
                <h3><a href="#GESTION" title="Dirigete a la parte de arriba de la página."><img src="../Imagenes/arriba.png" height="40"></a></h3>
            </td>
            <td align="right">
                <a href="Responsabilidades.html" title="Gestión de Incidentes">
                    <img src="../Imagenes/Siguiente.png" height="40">
                </a>
            </td>
        </tr>

    </table>
</body>

</html>
```

### `Parte html/conexiones/Identificación de Riesgos 2.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon/Identificación de Riesgos </title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
    <style>
        select.pequeño {
            width: 140px;
            /* Reduce el ancho */
            height: 30px;
            /* Reduce la altura */
            padding: 2px 10px;
            /* Menos espacio interior */
            font-size: 13px;
            /* Texto más compacto */
            border: 0cap
        }

        table.pequeño {
            width: 100%;
            height: 20px;
            padding: 2px 2px;
        }

        a.sc {

            color: black;
        }
    </style>
</head>

<body>
    <form action="">

        <!-- Empezamos creando una tabla, ya que queremos colocar las cosas en el centro y de momento pensamos que es lo más conveniente, tanto por estética como por dificultad.-->
        <table border="1" class="pequeño" cellspacing="0">
            <tr>
                <td style="width: 2%;">
                    <img src="../Imagenes/emoji-marca-reciclaje.png" height="20">
                </td>
                <td style="width: 54%;">
                    <strong>
                        <big>
                            Recyclon
                        </big>
                    </strong>
                </td>
                <td align="center" style="width: 8.75%;">
                    <a href="../Plan De Prevencion Estructurado 2.html" class="sc">
                        Inicio
                    </a>
                </td>

                <td align="left" style="width: 12%;">
                    <select onchange="if (this.value) window.location.href = this.value;" class="pequeño">
                        <option value="Apartados">Apartados</option>
                        <option value="Objetivos2.html">Objetivos</option>
                        <option value="Alcance 2.html">Alcance</option>
                        <option value="Identificación de Riesgos 2.html">Identificación de Riesgos</option>
                        <option value="Evaluación y Clasificación de Riesgos 2.html">Evaluación y
                            Clasificacion de Riesgos</option>
                        <option value="Medidas de Prevención 2.html">Medidas de Prevención</option>
                        <option value="Gestión de Incidentes 2.html">Gestión de Incidentes</option>
                        <option value="Responsabilidades2.html">Responsabilidades</option>
                        <option value="Formación y Comunicación.html">Formación y Comunicación</option>

                    </select>
                </td>
                <td align="center" style="width: 8.75%;">
                    Riesgos
                </td>
            </tr>
        </table>
        <table width="100%">
            <tr align="center">
                <td id="EVALUACION">
                    <img src="../Imagenes/icono-identificacion-riesgos.png" height="150" />
                    <br />
                    PLAN DE PREVENCIÓN · RECYCLON
                    <br />
                    <h1 id="inicio">
                        IDENTIFICACIÓN DE RIESGOS
                    </h1>
                    En este apartado se identifican los principales riesgos a los que puede estar expuesto el personal
                    de
                    Recyclon en su trabajo diario, tanto en tareas de oficina como en la manipulación de material y
                    mobiliario. Se agrupan por categorías para facilitar su análisis y la posterior aplicación de medias
                    preventivas.
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table width="60%" align="center" border="1" cellspacing="5" cellpadding="20">
            <tr align="center">
                <td style="width: 33.33%;">
                    <a href="" title="Categorias">
                        7
                        <br />
                        Categorías
                    </a>
                </td>

                <td style="width: 33.33%;">
                    <a href="" title="">
                        23
                        <br />
                        Riesgos identificados
                    </a>
                </td>

                <td style="width: 33.33%;">
                    <a href="" title="">
                        5
                        <br />
                        De nivel alto
                    </a>
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <hr />

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table width="90%" align="center" cellspacing="10">
            <tr align="center">
                <td>
                    <a href="#Ergonómicos" title="Riesgos Ergonómicos">
                        Ergonómicos: 4
                    </a>
                </td>

                <td>
                    <a href="#Físico" title="Riesgos Físico">
                        Físico: 3
                    </a>
                </td>

                <td>
                    <a href="#Psicosociales" title="Riesgos Psicosociales">
                        Psicosociales: 3
                    </a>
                </td>

                <td>
                    <a href="#Químicos" title="Riesgos Químicos">
                        Químicos: 3
                    </a>
                </td>

                <td>
                    <a href="#Eléctricos" title="Riesgos Eléctricos">
                        Eléctricos: 4
                    </a>
                </td>

                <td>
                    <a href="#Informáticos" title="Riesgos Informáticos">
                        Informáticos: 5
                    </a>
                </td>
            </tr>

            <tr align="center">
                <td colspan="6">
                    <a href="#Organizativos" title="Riesgos Organizativos">
                        Organizativos: 1
                    </a>
                </td>
            </tr>

            <tr align="center">
                <td colspan="6">
                    <br />
                    <br />
                    La etiqueta de cada riesgo indica su nivel según la tabla de evaluación del siguiente apartado.
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table width="100%">
            <tr>
                <td style="width: 5%;" rowspan="2">

                </td>

                <td style="width: 3%;">
                    <img src="../Imagenes/emoji-categoria-ergonomicos.png" height="30" />
                </td>

                <td>
                    <h2 id="Ergonómicos">
                        Riesgos Ergonómicos
                    </h2>
                </td>

                <td style="width: 5%;" rowspan="2">
                </td>
            </tr>

            <tr>
                <td colspan="2">
                    Estos riesgos están relacionados con la forma en que se trabaja y con el diseño del puesto. Aparecen
                    de
                    forma gradual y, si no se corrigen, pueden convertirse en molestias o lesiones persistentes.
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table align="center" width="80%" border="1" cellspacing="10" cellpadding="40">
            <tr>
                <td>
                    <img src="../Imagenes/emoji-ergonomico-sentado.png" height="40" />
                    <br />
                    <h3>
                        Pasar muchas horas sentado
                    </h3>
                    Los trabajadores de oficina pasan gran parte del día delante del ordenador, lo que puede provocar
                    dolores de espalda y cuello.
                </td>

                <td>
                    <img src="../Imagenes/emoji-ergonomico-posturas.png" height="40" />
                    <br />
                    <h3>
                        Posturas inadecuadas
                    </h3>
                    Si la silla, mesa o la pantalla no están bien colocadas, pueden aparecer molestias en la espalda y
                    en los hombros.
                </td>

                <td>
                    <img src="../Imagenes/emoji-ergonomico-teclado-raton.png" height="40" />
                    <br />
                    <h3>
                        Uso intensivo del teclado y el ratón
                    </h3>
                    Repetir los mismos movimientos durante muchas horas puede causar dolor en las muñecas y las manos.
                </td>
            </tr>

            <tr>
                <td colspan="3">
                    <img src="../Imagenes/emoji-ergonomico-fatiga-visual.png" height="40" />
                    <br />
                    <h3>
                        Fatiga visual
                    </h3>
                    Mirar la pantalla durante mucho tiempo puede provocar sequedad en los ojos, visión borrosa y dolor
                    de
                    cabeza.
                </td>
            </tr>
        </table>

        <table width="100%">
            <tr>
                <td style="width: 5%;">
                </td>

                <td>
                    <br />
                    <br />
                    Medidas relacionadas:
                    <em>
                        <strong>
                            Prevención de riesgos laborales
                        </strong>
                    </em>.
                </td>
                <td style="width: 5%;">
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table width="100%">
            <tr>
                <td style="width: 5%;" rowspan="2">

                </td>
                <td style="width: 3%;">
                    <img src="../Imagenes/emoji-categoria-fisicos.png" height="30" />
                </td>
                <td>
                    <h2 id="Fisico">
                        Riesgos físicos
                    </h2>
                </td>
                <td style="width: 5%;" rowspan="2">

                </td>
            </tr>
            <tr>
                <td colspan="2">
                    Se derivan del entorno de trabajo y de la manipulación de material y mobiliario. Son frecuentes en
                    las
                    tareas de almacenamiento y traslado, pero también pueden darse en la oficina.
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>
        <table align="center" width="80%" border="1" cellspacing="10" cellpadding="40">
            <tr>
                <td>
                    <img src="../Imagenes/emoji-fisico-caidas-golpes.png" height="40" />
                    <br />
                    <h3>
                        Caídas, golpes y tropiezos
                    </h3>
                    Tropiezos con objetos, cables o materiales colocados en zonas de paso.
                </td>
                <td>
                    <img src="../Imagenes/emoji-fisico-lesiones-mobiliario.png" height="40" />
                    <br />
                    <h3>
                        Lesiones al manipular mobiliario
                    </h3>
                    Posibles sobreesfuerzos al levantar o trasladar mesas, sillas y otros objetos pesados.
                </td>
                <td>
                    <img src="../Imagenes/emoji-fisico-caida-objetos.png" height="40" />
                    <br />
                    <h3>
                        Caída de objetos almacenados
                    </h3>
                    Mobiliario o material mal apilado que puede desplomarse y golpear a una persona.
                </td>
            </tr>
        </table>
        <table width="100%">
            <tr>
                <td style="width: 5%;">
                </td>

                <td>
                    <br />
                    <br />
                    Medidas relacionadas:
                    <em>
                        <strong>
                            Prevención de riesgos laborales - Seguridad física de las instalaciones.
                        </strong>
                    </em>
                </td>
                <td style="width: 5%;">

                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table width="100%">
            <tr>
                <td style="width: 5%;" rowspan="2">

                </td>
                <td style="width: 3%;">
                    <img src="../Imagenes/emoji-categoria-psicosociales.png" height="30" />
                </td>
                <td>
                    <h2 id="psicosociales">
                        Riesgos psicosociales
                    </h2>
                </td>
                <td style="width: 5%;" rowspan="2">

                </td>
            </tr>
            <tr>
                <td colspan="2">
                    Tienen que ver con la organización del trabajo y las relaciones entre compañeros. Aunque no son
                    visibles
                    a simple vista, afectan al bienestar, la concentración y el rendimiento del personal.
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table align="center" width="80%" border="1" cellspacing="10" cellpadding="40">
            <tr>
                <td>
                    <img src="../Imagenes/emoji-psicosocial-estres-entregas.png" height="40" />
                    <br />
                    <h3>
                        Estrés por las fechas de entrega
                    </h3>
                    Tener que terminar una página web o una aplicación en poco timepo puede generar mucha presión.
                </td>
                <td>
                    <img src="../Imagenes/emoji-psicosocial-cansancio-mental.png" height="40" />
                    <br />
                    <h3>
                        Cansancio mental por exceso de trabajo
                    </h3>
                    Acumular tareas y programar o resolver errores durante muchas horas requiere mucha concentración y
                    puede
                    provocar agobio y agotamiento.
                </td>
                <td>
                    <img src="../Imagenes/emoji-psicosocial-conflictos.png" height="40" />
                    <br />
                    <h3>
                        Conflictos entre compañeros
                    </h3>
                    Una mala comunicación o los desacuerdos al trabajar en equipo pueden generar conflictos y un mal
                    ambiente laboral.
                </td>
            </tr>
        </table>
        <table width="100%">
            <tr>
                <td style="width: 5%;">

                </td>
                <td>
                    <br />
                    <br />
                    Medidas relacionadas: <em><strong>Prevención de riesgos laborales</strong></em>.
                </td>
                <td style="width: 5%;">

                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table width="100%">
            <tr>
                <td style="width: 5%;" rowspan="2">

                </td>
                <td style="width: 3%;">
                    <img src="../Imagenes/emoji-categoria-quimicos.png" height="30" />
                </td>
                <td>
                    <h2 id="Químicos">
                        Riesgos Químicos
                    </h2>
                </td>
                <td style="width: 5%;" rowspan="2">

                </td>
            </tr>
            <tr>
                <td colspan="2">
                    Aparecen por el contacto con polvo, producto de limpieza o sustancias liberadas por equipos
                    deteriorados. Se previenen con un uso correcto de los productos y con una buena ventilación.
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table align="center" width="80%" border="1" cellspacing="10" cellpadding="40">
            <tr>
                <td>
                    <img src="../Imagenes/emoji-quimico-polvo.png" height="40" />
                    <br />
                    <h3>
                        Polvo acumulado en los equipos
                    </h3>
                    El polvo del interior de los ordenadores puede pasar al aire al limpiarlos y provocar molestias
                    respiratorias.
                </td>

                <td>
                    <img src="../Imagenes/emoji-quimico-productos-limpieza.png" height="40" />
                    <br />
                    <h3>
                        Productos de limpieza
                    </h3>
                    Utilizar productos para limpiar pantallas, teclados y otros equipos sin seguir las instrucciones, o
                    tocarlos ocn la piel, puede causar irritaciones o reacciones en la piel y los ojos.
                </td>
                <td>
                    <img src="../Imagenes/emoji-quimico-gases-baterias.png" height="40" />
                    <br />
                    <h3>
                        Gases de baterías dañadas
                    </h3>
                    Si la batería de un portátil se estropea, se hincha o se sobrecalienta, puede liberar sustancias
                    peligrosas. Por eso no se debe manipular y hay que avisar a una persona responsable.
                </td>
            </tr>
        </table>

        <table width="100%">
            <tr>
                <td style="width: 5%;">

                </td>
                <td>
                    <br />
                    <br />
                    Medidas relacionadas: <em><strong>Prevención de riesgos eléctricos y químicos</strong></em>
                </td>
                <td style="width: 5%;">

                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table width="100%">
            <tr>
                <td style="width: 5%;" rowspan="2">

                </td>
                <td style="width: 3%;">
                    <img src="../Imagenes/emoji-categoria-electricos.png" height="30" />
                </td>
                <td>
                    <h2 id="Eléctricos">
                        Riesgos eléctricos
                    </h2>
                </td>
                <td style="width: 5%;" rowspan="2">

                </td>
            </tr>
            <tr>
                <td colspan="2">
                    Están asociados a la instalación eléctrica y al uso de los equipos conectados. Sus consecuencias
                    pueden
                    ser graves, por lo que conviene revisar con frecuencia el estado de cables, enchufes y reglatas.
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table align="center" width="80%" border="1" cellspacing="10" cellpadding="40">
            <tr>
                <td>
                    <img src="../Imagenes/emoji-electrico-cables-danados.png" height="40" />
                    <br />
                    <h3>
                        Cables dañados o expuestos
                    </h3>
                    Tocar un cable con el aislamiento roto puede provocar una descarga eléctrica.
                </td>

                <td>
                    <img src="../Imagenes/emoji-electrico-enchufes.png" height="40" />
                    <br />
                    <h3>
                        Enchufes en mal estado
                    </h3>
                    Utilizar enchufes rotos o deteriorados puede causar descargas eléctricas o incluso incendios.
                </td>

                <td>
                    <img src="../Imagenes/emoji-electrico-sobrecarga-regletas.png" height="40" />
                    <br />
                    <h3>
                        Sobrecarga de regletas
                    </h3>
                    Conectar demasiados ordenadores, monitores y otros aparatos a una misma regleta puede provocar
                    sobrecalentamiento y un incendio.
                </td>
            </tr>

            <tr>
                <td colspan="3">
                    <img src="../Imagenes/emoji-electrico-manipulacion-equipos.png" height="40" />
                    <br />
                    <h3>
                        Manipulación de equipos conectados
                    </h3>
                    Abrir un ordenador o reparar sus componentes sin desconectarlo correctamente puede provocar una
                    descarga
                    eléctrica o dañar el equipo.
                </td>
            </tr>
        </table>

        <table width="100%">
            <tr>
                <td style="width: 5%;">
                </td>
                <td>
                    <br />
                    <br />
                    Medidas relacionadas: <em><strong>Prevención de riesgos eléctricos y químicos</strong></em>
                </td>
                <td style="width: 5%;">

                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table width="100%">
            <tr>
                <td style="width: 5%;" rowspan="2">

                </td>
                <td style="width: 3%;">
                    <img src="../Imagenes/emoji-categoria-informaticos.png" height="30" />
                </td>
                <td>
                    <h2 id="Informáticos">
                        Riesgos informáticos
                    </h2>
                </td>
                <td style="width: 5%;" rowspan="2">

                </td>
            </tr>
            <tr>
                <td colspan="2">
                    Afectan a los equipos, las cuentas y la información de la empresa, incluidos los datos de clientes y
                    proveedores. Son los más relevantes para Recyclon, porque casi todo el trabajo depende del ordenador
                    y
                    de la información comercial.
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table align="center" width="80%" border="1" cellspacing="10" cellpadding="40">
            <tr>
                <td>
                    <img src="../Imagenes/emoji-informatico-accesos.png" height="40" />
                    <br />
                    <h3>
                        Acceso no autorizados
                    </h3>
                    Acceso a equipos, cuentas o datos por parte de personas que no tienen permiso para ello
                </td>
                <td>
                    <img src="../Imagenes/emoji-informatico-perdida-informacion.png" height="40" />
                    <br />
                    <h3>
                        Pérdida de información
                    </h3>
                    Borrado accidental, fallos de un equipo o falta de copias de seguridad que hacen perder datos
                    importantes.
                </td>
                <td>
                    <img src="../Imagenes/emoji-informatico-malware-phishing.png" height="40" />
                    <br />
                    <h3>
                        Ataques de malware o phishing
                    </h3>
                    Virus, correos fraudulentos o enlaces sospechosos que ponen en peligro los equipos y las cuentas.
                </td>
            </tr>
        </table>
        <table align="center" width="80%" border="1" cellspacing="10" cellpadding="40">
            <tr>
                <td style="width: 50%;">
                    <img src="../Imagenes/emoji-informatico-filtracion-datos.png" height="40" />
                    <br />
                    <h3>
                        Filtración de datos de clientes y proveedores
                    </h3>
                    Que la información personal o comecial llegue a perosnas ajenas, con las consecuencias legales y de
                    imagen que ello supone.
                </td>
                <td style="width: 50%;">
                    <img src="../Imagenes/emoji-informatico-averia-equipos.png" height="40" />
                    <br />
                    <h3>
                        Avería o fallo de los equipos informáticos
                    </h3>
                    Un equipo que deja de funcionar puede interrumpir el trabajo y poner en riesgo la información que
                    contiene.
                </td>
            </tr>
        </table>
        <table width="100%">
            <tr>
                <td style="width: 5%;">

                </td>
                <td>
                    <br />
                    <br />
                    Medidas relacionadas: <em><strong>Prevención de riesgos informáticos - Formación y
                            comunicación.</strong></em>
                </td>
                <td style="width: 5%;">

                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table width="100%">
            <tr>
                <td style="width: 5%;" rowspan="2">

                </td>
                <td style="width: 4%;">
                    <img src="../Imagenes/emoji-categoria-organizativos.png" height="30" />

                </td>
                <td>
                    <h2 id="Organizativos">
                        Riesgos organizativos
                    </h2>
                </td>
                <td style="width: 5%;" rowspan="2">

                </td>
            </tr>
            <tr>
                <td colspan="2">
                    Se derivan de la forma en que se administra el trabajo diario. Su impacto es menor, pero conviene
                    tenerlos presentes.
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
            <br />
        </p>

        <table align="center" width="80%" border="1" cellpadding="40" cellspacing="10">
            <tr>
                <td>
                    <img src="../Imagenes/emoji-ergonomico-fatiga-visual.png" height="40" />
                    <br />
                    <h3>
                        Fallos en la gestión horaria (fichajes)
                    </h3>
                    Errores en el registro de la jornada o en la administración de los horarios del personal.
                </td>
            </tr>
        </table>
        <table width="100%">
            <tr>
                <td style="width: 5%;">

                </td>
                <td>
                    <br />
                    <br />
                    Medidas relacionadas: <em><strong>Responsabilidad</strong></em>
                </td>
                <td style="width: 5%;">

                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <hr />

        <table width="90%" align="center">
            <tr>
                <td>
                    Los riesgos descritos no son los mismos para todos los puestos ni tienen la misma gravedad. Por
                    ello, en
                    el siguiente apartado se evaluará y clasificará cada uno srgún su probabilidad y sus consecuencias,
                    para
                    decidir qué medidas preventivas se aplican primero. Conocerlos y comunicar cualquier situación de
                    riesgo
                    a tiempo es la mejor forma de evitar accidentes.
                    <br />
                    <br />
                    Si detectas alguno de estos riesgos,o ya se ha producido un incidente, avisa cuanto antes a la
                    persona
                    responsable para que quede registrado y se actúe según el procedimiento de gestión de incidentes.
                </td>
            </tr>
        </table>
        <hr />
        <p>
            <br />
        </p>
        <table border="0" width="100%;">
            <tr>
                <td style="width: 5%;">

                </td>
                <td>
                    <img src="../Imagenes/Flecha simple arriba.png" height="35" />
                </td>
                <td align="left" style="width: 42%;">
                    <a href="#EVALUACION">
                        Volver arriba
                    </a>
                </td>
                <td align="right" style="width: 42%;">
                    <a href="Evaluación y Clasificación de Riesgos 2.html" title="Medidas de Prevención">
                        Siguiente
                    </a>
                </td>
                <td>
                    <img src="../Imagenes/Flecha simple siguiente.png" height="35" />
                </td>
                <td style="width: 5%;">

                </td>
            </tr>

        </table>
    </form>
</body>

</html>
```

### `Parte html/conexiones/Identificación de Riesgos.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon/Identificación de Riesgos</title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
</head>

<body>

    <table border="0" cellpadding="20" width="100%;">
        <tr>
            
            <td align="left" style="width: 10%;">
                <img src="../Imagenes/Identificación de Riesgos2.png" height="80">
            </td>
            <td align="left">
                <strong>
                    <h1><big><a id="IDENTIFICACION">Identificación de Riesgos</a></big></h1>
                </strong>
            </td>
            <td align="right">
                <a href="../Plan De Prevencion Estructurado.html" title="volver">
                    <strong><big>Volver.</big></strong></a>
            </td>
        </tr>
        <tr>
            <td colspan="3" align="left">
                En este apartado se identifican los principales riesgos a los que puede estar expuesto el personal de
                Recyclon en su trbajo diario, tanto en tareas de oficina como en la manipulación
                de material y mobiliario.
                <br />
                <br />
                Se agrupan por categorías para facilitar su análisis y la posterior aplicación de medidas preventivas.
            </td>
        </tr>
    </table>
    <br />

    <table align="center" valign="middle" border="0" cellspacing="10" width="100%">
        <tr>
            <td>
                <strong><big><a href="#RIESGOS" title="Dirigete a ver los riesgos ergónomicos.">Riesgos
                            ergonómicos.</a></big></strong>
            </td>
            <td>
                <strong><big><a href="#RIESGOS1" title="Dirigete a ver los riesgos físicos.">Riesgos
                            Físicos.</a></big></strong>
            </td>
            <td>
                <strong><big><a href="#RIESGOS2" title="Dirigete a ver los riesgos psicosociales.">Riesgos
                            psicosociales.</a></big></strong>
            </td>
            <td>
                <strong><big><a href="#RIESGOS3" title="Dirigete a ver los riesgos químicos.">Riesgos
                            químicos.</a></big></strong>
            </td>
            <td>
                <strong><big><a href="#RIESGOS4" title="Dirigete a ver los riesgos eléctricos.">Riesgos
                            eléctricos.</a></big></strong>
            </td>
        </tr>
    </table>

    <br />
    <br />
    <h2><a id="RIESGOS">Riesgos ergonómicos.</a></h2>
    <p>
        Estos riesgos están relacionados con la forma en que se trabaja y con el diseño del puesto. Aparecen de forma
        gradual y, si no se corrigen, pueden convertirse en molestias o lesiones persistentes.
    </p>
    <ul>
        <li>
            <strong>Pasar muchas horas sentado:</strong> Los trabajadores de ofina pasan gran parte del día delante del
            ordenador, lo que puede provocar dolores de espalda y cuello.
        </li>
        <br />
        <li>
            <strong>Mala postura:</strong> si la silla, la mesa o la pantalla no están bien colocadas, pueden aparecer
            molestias en la espalda y los hombros.
        </li>
        <br />
        <li>
            <strong>Uso intensivo del teclado y el ratón: </strong> repetir los mismos movimientos durante muchas horas
            puede causar dolor en las muñecas y las manos.
        </li>
        <br />
        <li>
            <strong>Cansancio visual: </strong>mirar la pantalla durante mucho tiempo puede provocar sequedad en los
            ojos, visión borrosa y dolor de cabeza.
        </li>
        <br />
    </ul>
    <p><a href="#IDENTIFICACION">
            <img src="../Imagenes/arriba.png" height="40">
        </a></p>

    <h2><a id="RIESGOS1">Riesgos físicos.</a></h2>
    <p>
        Se derivan del entorno de trabajo y de la manipulación de material y mobiliario. Son frecuentes en las tareas de
        almacenamiento y traslado, pero también pueden darse en la oficina.
    </p>
    <ul>
        <li>
            <strong>Caídas y golpes:</strong> tropiezos con objetos, cables o materiales colocados en zonas de paso.
        </li>
        <br />
        <li>
            <strong>Lesiones al manipular mobiliario:</strong> posibles sobreesfuerzos al levantar o trasladar mesas,
            sillas y otros objetos pesados.
        </li>
        <br />
        <li>
            <strong>Caída de objetos almacenados:</strong> mobiliario o material mal apilado que puede desplomarse y
            golpear a una persona.
        </li>
        <br />
    </ul>
    <p><a href="#IDENTIFICACION">
            <img src="../Imagenes/arriba.png" height="40">
        </a></p>
    <h2><a id="RIESGOS2">Riesgos psicosociales.</a></h2>
    <p>
        Tienen que ver con la organización del trabajo y las relaciones entre compañeros. Aunque no son visibles a
        simple vista, afectan al bienestar, la concentración y el rendimiento del personal.
    </p>
    <ul>
        <li>
            <strong>Estrés por las fechas de entrega:</strong> tener que terminar una página web o una aplicación en
            poco tiempo puede generar mucha presión.
        </li>
        <br />
        <li>
            <strong>Ansiedad por exceso de trabajo:</strong> acumular tareas y tener varios proyectos pendientes puede
            hacer que el trabajador se sienta agobiado.
        </li>
        <br />
        <li>
            <strong>Cansancio mental:</strong> programar y resolver errores durante muchas horas requiere muchas
            concentración y puede provocar agotamiento.
        </li>
        <br />
        <li>
            <strong>Problemas con los compañeros:</strong> una mala comunicación o los desacuerdos al trabajar en equipo
            pueden generar conflictos y un mal ambiente laboral.
        </li>
    </ul>
    <p><a href="#IDENTIFICACION">
            <img src="../Imagenes/arriba.png" height="40">
        </a></p>
    <br />

    <h2><a id="RIESGOS3">Riesgos químicos</a></h2>
    <p>
        Aparecen por el contacto con polvo, productos de limpieza o sustancias liberadas por equipos deteriorados. Se
        previenen con un uso correcto de los productos y con una buena ventilación.
    </p>
    <ul>
        <li>
            <strong>Polvo acumulado en los equipos:</strong> el polvo del interior de los ordenadores puede pasar al
            aire al limpiarlos y provocar molestias respiratorias.
        </li>
        <br />
        <li>
            <strong>Productos de limpieza:</strong> utilizar productos para limpiar pantallas, teclados y otros equipos
            sin seguir las instrucciones puede causar irritación en la piel o los ojos.
        </li>
        <br />
        <li>
            <strong>Contacto con líquidos químicos:</strong> algunos productos pueden provocar irritaciones o reacciones
            si entran en contacto con la piel.
        </li>
        <br />
        <li>
            <strong>Gases de baterías dañadas:</strong> si la batería de un portátil se estropea, se hincha o se
            sobrecalienta, puede liberar sustancias peligrosas. POr eso no se debe manipular y hay que avisar a una
            persona responsable.
        </li>
    </ul>
    <p><a href="#IDENTIFICACION">
            <img src="../Imagenes/arriba.png" height="40">
        </a></p>
    <br />

    <h2><a id="RIESGOS4">Riesgos eléctricos.</a></h2>
    <p>
        Están asociados a la instalación eléctrica y al uso de los equipos conectados.Sus consecuencias pueden ser
        graves, por lo que conviene revisar con frecuencia el estado de cabes, enchufes y regletas.
    </p>
    <ul>
        <li>
            <strong>Cables dañados o expuestos:</strong> tocar un cable con el aislamiento roto puede provocar una
            descarga eléctrica.
        </li>
        <br />
        <li>
            <strong>Enchufes en mal estado:</strong> utilizar enchufes rotos o deteriorados puede causar descargas
            eléctricas o incluso incendios.
        </li>
        <br />
        <li>
            <strong>Sobrecarga de regletas:</strong> conectar demasiados ordenadores, motores y otros aparatos a una
            misma regleta puede provocar sobrecalentamiento y un incendio.
        </li>
        <br />
        <li>
            <strong>Manipulación de equipos conectados:</strong> abrir un ordenador o repara sus componentes sin
            desconectarlo correctamente puede provocar una descarga eléctrica o danar el equipo.
        </li>
    </ul>
    <p><a href="#IDENTIFICACION">
            <img src="../Imagenes/arriba.png" height="40">
        </a></p>
    <br />
    <p>
        Los riesgos descritos no son los mismos para todos los puestos ni tienen la misma graveda. POr ello,En otro
        apartado se evaluará y clasificará cada uno según su probabilidad y sus consecuencias, para decidir qué medidas
        preventivas se aplican primero. Conocerlos y comunicar cualquier situación de riesgo a tiempo es la mejor forma
        de evitar accidentes.
    </p>

    <table border="0" width="100%">
        <tr>
            <td align="left">
                <a href="#IDENTIFICACION">
                    <img src="../Imagenes/arriba.png" height="40">
                </a>
            </td>
            <td align="right">
                <a href="Evaluación y Clasificación de Riesgos.html" title="Evaluación y Clasificación de Riesgos">
                    <img src="../Imagenes/Siguiente.png" height="40"></h3>
                </a>
            </td>
        </tr>

    </table>

</body>

</html>
```

### `Parte html/conexiones/Medidas de Prevención 2.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon/Medidas de Prevención </title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
    <style>
        select.pequeño {
            width: 140px;
            /* Reduce el ancho */
            height: 30px;
            /* Reduce la altura */
            padding: 2px 10px;
            /* Menos espacio interior */
            font-size: 13px;
            /* Texto más compacto */
            border: 0cap
        }

        table.pequeño {
            width: 100%;
            height: 20px;
            padding: 2px 2px;
        }

        a.sc {

            color: black;
        }
    </style>
</head>

<body>
    <form action="">

        <!-- Empezamos creando una tabla, ya que queremos colocar las cosas en el centro y de momento pensamos que es lo más conveniente, tanto por estética como por dificultad.-->
        <table border="1" class="pequeño" cellspacing="0" id="Inicio">
            <tr>
                <td style="width: 2%;">
                    <img src="../Imagenes/emoji-marca-reciclaje.png" height="20">
                </td>
                <td style="width: 54%;">
                    <strong>
                        <big>
                            Recyclon
                        </big>
                    </strong>
                </td>
                <td align="center" style="width: 8.75%;">
                    <a href="../Plan De Prevencion Estructurado 2.html" class="sc">
                        Inicio
                    </a>
                </td>

                <td align="left" style="width: 12%;">
                    <select onchange="if (this.value) window.location.href = this.value;" class="pequeño">
                        <option value="Apartados">Apartados</option>
                        <option value="Objetivos2.html">Objetivos</option>
                        <option value="Alcance 2.html">Alcance</option>
                        <option value="Identificación de Riesgos 2.html">Identificación de Riesgos</option>
                        <option value="Evaluación y Clasificación de Riesgos 2.html">Evaluación y
                            Clasificacion de Riesgos</option>
                        <option value="Medidas de Prevención 2.html">Medidas de Prevención</option>
                        <option value="Gestión de Incidentes 2.html">Gestión de Incidentes</option>
                        <option value="Responsabilidades2.html">Responsabilidades</option>
                        <option value="Formación y Comunicación.html">Formación y Comunicación</option>

                    </select>
                </td>
                <td align="center" style="width: 8.75%;">
                    Riesgos
                </td>
            </tr>
        </table>
        <table align="center" width="90%">
            <tr align="center">
                <td>
                    <img src="../Imagenes/Medidas de prevención2.png" height="150" />
                    <br />
                    PLAN DE PREVENCIÓN · RECYCLON
                    <h1 id="Inicio ">
                        Medidas de Prevención
                    </h1>
                    Una vez identificados y clasificados los riesgos, este apartado recoge las medidas que se aplicarán
                    para
                    reducirlos. Se han agrupado por tipo de riesgo y se atenderán primero los de nivel más alto.
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <!-- Para que la tabla quede bien centrada y del modo que queremos, hemos decidido colocarle el "width" a 60% y colocar tanto un "cellspacing" y un "cellpadding".-->
        <table width="60%" align="center" border="1" cellspacing="5" cellpadding="20">
            <tr align="center">
                <td style="width: 33.33%;">
                    <big>
                        <big>
                            4
                        </big>
                    </big>
                    <br />
                    Bloque de Medidas
                </td>
                <td style="width: 33.33%;">
                    <big>
                        <big>
                            24
                        </big>
                    </big>
                    <br />
                    Medidas
                </td>
                <td style="width: 33.33%;">
                    <big>
                        <big>
                            15
                        </big>
                    </big>
                    <br />
                    Riesgos Cubiertos
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <hr />

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con "<br />"-->
        <p>
            <br />
        </p>

        <table width="90%" align="center" cellspacing="5" border="0" cellpadding="10">
            <tr align="center">
                <td>
                    <a href="#Informáticos" title="Prevención de Riesgos Informáticos">
                        Informáticos
                    </a>
                </td>
                <td>
                    <a href="#Laborales" title="Prevención de Riesgos Laborales">
                        Laborales
                    </a>
                </td>
                <td>
                    <a href="#Seguridad" title="Seguridad física">
                        Seguridad física
                    </a>
                </td>
                <td>
                    <a href="#Eléctricos y Químicos" title="Prevención Eletrica y Química">
                        Eléctricos y Químicos
                    </a>
                </td>
                <td>
                    <a href="#Resumen" title="Resumen">
                        Resumen
                    </a>
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" mayor hemos colocado dos párrafos con un "<br />"-->
        <p>
            <br />
        </p>

        <p>
            <br />
        </p>

        <table width="100%" id="Informáticos">
            <tr>
                <td style="width: 5%;" rowspan="2">

                </td>
                <td style="width: 4%;" rowspan="2" valign="Top">
                    <img src="../Imagenes/ordenador.png" height="50" />
                </td>
                <td>
                    <h2>
                        Prevención de Riesgos informáticos
                    </h2>
                </td>
                <td style="width: 5%;" rowspan="2">

                </td>
            </tr>
            <tr>
                <td>
                    Para reducir los riesgos informáticos y proteger los datos de clientes y provedores, se aplicarán
                    las
                    siguientes medidas:
                    <br />
                    <br />
                </td>
            </tr>
        </table>
        <table width="90%" align="center" cellpadding="10">
            <tr>
                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha Derecha con fondo circular.png" height="35" />
                </td>
                <td style="width: 46%;">
                    <strong>
                        Mantener actualizados los sitemas operativos y los programas.
                    </strong>
                </td>

                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha Derecha con fondo circular.png" height="35" />
                </td>
                <td>
                    <strong>
                        Utilizar herramientas de seguridad adecuadas como antivirus y cortafuegos.
                    </strong>
                </td>
            </tr>
            <tr>
                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha Derecha con fondo circular.png" height="35" />
                </td>
                <td>
                    <strong>
                        Crear contraseñas seguras y activar la autenticación en dos pasos cuando sea posible.
                    </strong>
                </td>

                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha Derecha con fondo circular.png" height="35" />
                </td>
                <td>
                    <strong>
                        Realizar copias de seguridad periódicas de la información importante y comprobar que funcionan
                        correctamente.
                    </strong>
                </td>
            </tr>
            <tr>
                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha Derecha con fondo circular.png" height="35" />
                </td>
                <td>
                    <strong>
                        Evitar abrir enlaces y archivos adjuntos de procedencia sospechosa.
                    </strong>
                </td>

                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha Derecha con fondo circular.png" height="35" />
                </td>
                <td>
                    <strong>
                        Limitar el acceso a los datos según las necesidades de cada persona.
                    </strong>
                </td>
            </tr>
            <tr>
                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha Derecha con fondo circular.png" height="35" />
                </td>
                <td>
                    <strong>
                        Proteger los equipos frente a accesos no autorizados, por ejemplo bloqueando la sesión al
                        ausentarse
                        del puesto.
                    </strong>
                </td>
            </tr>
        </table>

        <!-- Hemos colocado un párrafo pero decidimos no colocar ningun "<br />" para que no haya tanto espacio. -->
        <p>

        </p>

        <table width="100%" border="0">
            <tr>
                <td rowspan="2" style="width: 5%;">

                </td>
                <td>
                    Riesgos que previene :
                    <strong>
                        <em>
                            Acceso no Autorizados / Perdida de Imformación / Malware o Phishing / Filtración de Datos
                        </em>
                    </strong>
                </td>
                <td rowspan="2" style="width: 5%;">

                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" mayor hemos colocado dos párrafos con un "<br />"-->
        <p>
            <br />
        </p>

        <p>
            <br />
        </p>

        <table width="100%" id="Laborales">
            <tr>
                <td style="width: 5%;" rowspan="2">

                </td>
                <td rowspan="2" style="width: 4%;" valign="Top">
                    <img src="../Imagenes/Gestion chaleco.png" height="50" />
                </td>
                <td>
                    <h2>
                        Prevención de Riesgos Laborales
                    </h2>
                </td>
                <td style="width: 5%;" rowspan="2">

                </td>
            </tr>
            <tr>
                <td>
                    Para proteger la salud del personal, se adoptarán las siguientes medidas:
                    <br />
                    <br />
                </td>
            </tr>
        </table>
        <table width="90%" align="center" cellpadding="10">
            <tr>
                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha naranja.png" height="35" />
                </td>
                <td style="width: 46%;">
                    <strong>
                        Utilizar sillas y mesas adecuadas para trabajar con ordenadores.
                    </strong>
                </td>


                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha naranja.png" height="35" />
                </td>
                <td>
                    <strong>
                        Mantener una postura correcta durante el trabajo.
                    </strong>
                </td>
            </tr>
            <tr>
                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha naranja.png" height="35" />
                </td>
                <td>
                    <strong>
                        Realizar pausas periódicas para reducir la fatiga visual y muscular.
                    </strong>
                </td>

                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha naranja.png" height="35" />
                </td>
                <td>
                    <strong>
                        Ajustar la iluminación y la posición de las pantallas.
                    </strong>
                </td>
            </tr>
            <tr>
                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha naranja.png" height="35" />
                </td>
                <td>
                    <strong>
                        Organizar las tareas para evitar cargas de trabajo excesivas.
                    </strong>
                </td>

                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha naranja.png" height="35" />
                </td>
                <td>
                    <strong>
                        Mantener los pasillos y las zonas de paso libres de obstáculos.
                    </strong>
                </td>
            </tr>
            <tr>
                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha naranja.png" height="35" />
                </td>
                <td>
                    <strong>
                        Utilizar técnicas seguras y ayudas adecuadas, como carros o transpaletas, para mover mobiliario
                        pesado.
                    </strong>
                </td>

                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha naranja.png" height="35" />
                </td>
                <td>
                    <strong>
                        Solicitar ayuda cuando un objeto no pueda trasladarse de forma segura.
                    </strong>
                </td>
            </tr>
        </table>

        <!-- Para tener un poco de separación, pero no mucho espacio, decidimos no colocar nada dentro de el. -->
        <p>

        </p>
        <table width="100%" border="0">
            <tr>
                <td rowspan="2" style="width: 5%;">

                </td>
                <td>
                    Riesgos que previene :
                    <strong>
                        <em>
                            Posturas inadecuadas / Fatiga visual-Estrés laboral / Lesiones al trasladar mobiliario /
                            Caídas
                            y tropiezos
                        </em>
                    </strong>
                </td>
                <td rowspan="2" style="width: 5%;">

                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" mayor hemos colocado dos párrafos con un "<br />"-->
        <p>
            <br />
        </p>

        <p>
            <br />
        </p>

        <table width="100%" id="Seguridad">
            <tr>
                <td style="width: 5%;" rowspan="2">

                </td>
                <td rowspan="2" style="width: 4%;" valign="Top">
                    <img src="../Imagenes/puerta.png" height="50" />
                </td>
                <td>
                    <h2>
                        Seguridad física de las instalaciones
                    </h2>
                </td>
                <td style="width: 5%;" rowspan="2">

                </td>
            </tr>
            <tr>
                <td>
                    Las instalaciones deberán mantenerse en condiciones seguras mediante las siguientes medidas:
                    <br />
                    <br />
                </td>
            </tr>
        </table>
        <table width="90%" align="center" cellpadding="10">
            <tr>
                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha morada.png" height="35" />
                </td>
                <td style="width: 46%;">
                    <strong>
                        Evitar el acceso de personas no autorizadas a equipos y documentación confidencial.
                    </strong>
                </td>


                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha morada.png" height="35" />
                </td>
                <td>
                    <strong>
                        Mantener despejadas las salidas y las vías de evacuación.
                    </strong>
                </td>
            </tr>
            <tr>
                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha morada.png" height="35" />
                </td>
                <td>
                    <strong>
                        Comprobar que los medios de emergencia estén disponibles y sean adecuados.
                    </strong>
                </td>

                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha morada.png" height="35" />
                </td>
                <td>
                    <strong>
                        Guardar los materiales de forma ordenada para evitar caídas y golpes.
                    </strong>
                </td>
            </tr>
            <tr>
                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha morada.png" height="35" />
                </td>
                <td>
                    <strong>
                        Revisar periódicamente el estado de los equipos y las instalaciones.
                    </strong>
                </td>
            </tr>
        </table>

        <!-- Igual que antes, colocamos un párrafo, solo que como no queremos tanto espacio, no colocamos ningun "<br />". -->
        <p>
        </p>

        <table width="100%" border="0">
            <tr>
                <td rowspan="2" style="width: 5%;">

                </td>
                <td>
                    Riesgos que previene :
                    <strong>
                        <em>Caída de objetos almacenados / Caídas y tropiezos / Accesos no autorizados / Incendio</em>
                    </strong>
                </td>
                <td rowspan="2" style="width: 5%;">

                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" mayor hemos colocado dos párrafos con "<br />"-->
        <p>
            <br />
        </p>

        <p>
            <br />
        </p>

        <!-- Le hemos colocado un id ya que posteriormente, nos interesa utilizarlo. -->
        <table width="100%" id="Eléctricos y Químicos">
            <tr>
                <td style="width: 5%;" rowspan="2">

                </td>
                <td rowspan="2" style="width: 4%;" valign="Top">
                    <img src="../Imagenes/emoji-categoria-electricos.png" height="50" />
                </td>
                <td>
                    <h2>
                        Prevención de riesgos eléctricos y químicos
                    </h2>
                </td>
                <td style="width: 5%;" rowspan="2">

                </td>
            </tr>
            <tr>
                <td>
                    Para evitar descargas, incendios y exposición a sustancias nocivas, se aplicarán las siguientes
                    medidas:
                    <br />
                    <br />
                </td>
            </tr>
        </table>

        <table width="90%" align="center" cellpadding="10">
            <tr>
                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha amarilla.png" height="35" />
                </td>
                <td style="width: 46%;">
                    <strong>
                        No sobrecargar regletas ni enchufes y revisar el estado de cables y enchufes.
                    </strong>
                </td>


                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha amarilla.png" height="35" />
                </td>
                <td>
                    <strong>
                        Desconectar los equipos antes de abrirlos o repararlos.
                    </strong>
                </td>
            </tr>
            <tr>
                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha amarilla.png" height="35" />
                </td>
                <td>
                    <strong>
                        No manipular baterías hinchadas o sobrecalentadas y avisar a la persona responsable.
                    </strong>
                </td>

                <td style="width: 4%;" valign="down">
                    <img src="../Imagenes/Flecha derecha amarilla.png" height="35" />
                </td>
                <td>
                    <strong>
                        Seguir las instrucciones de los productos de limpieza y ventilar la zona al usarlos.
                    </strong>
                </td>
            </tr>
        </table>

        <!-- Decidimos que para tener un poco de separación, pero no tanta, colocásemos un párrafo solo que sin "<br />"-->
        <p>

        </p>

        <table width="100%" border="0">
            <tr>
                <td rowspan="2" style="width: 5%;">

                </td>
                <td>
                    Riesgos que previene :
                    <strong>
                        <em>Incendio por sobrecarga / Descargas eléctricas / Gases de baterías / Polvo y productos de
                            limpieza</em>
                    </strong>
                </td>
                <td rowspan="2" style="width: 5%;">

                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" mayor hemos colocado dos párrafos con un "<br />"-->
        <p>
            <br />
        </p>

        <p>
            <br />
        </p>

        <table width="100%" id="Resumen">
            <tr>
                <td style="width: 5%;" rowspan="2">

                </td>
                <td rowspan="2" style="width: 4%;" valign="Top">
                    <img src="../Imagenes/emoji-6-gestion-incidentes.png" height="50" />
                </td>
                <td>
                    <h2>
                        Resumen de medidas por nivel de riesgo
                    </h2>
                </td>
                <td style="width: 5%;" rowspan="2">

                </td>
            </tr>
            <tr>
                <td>
                    La siguiente tabla resume las medidas principales, ordenadas por prioridad, con su responsable y la
                    frecuencia con la que se revisarán. Es una propuesta orientativa y puede adaptarse a la organización
                    real de Recyclon.
                    <br />
                    <br />
                </td>
            </tr>
        </table>
        <table width="80%" cellpadding="10" cellspacing="0" align="center" border="1">
            <tr align="center">
                <td>
                    <strong>
                        Riesgo
                    </strong>
                </td>
                <td>
                    <strong>
                        Nivel
                    </strong>
                </td>
                <td>
                    <strong>
                        Medida Principal
                    </strong>
                </td>
                <td>
                    <strong>
                        Responsable
                    </strong>
                </td>
                <td>
                    <strong>
                        Frecuencia
                    </strong>
                </td>
            </tr>
            <tr>
                <td>
                    Acceso no Autorizado
                </td>
                <td>
                    Alto
                </td>
                <td>
                    Contraseñas seguras, autenticación en dos pasos y control de accesos
                </td>
                <td>
                    Responsable de equipos e información
                </td>
                <td>
                    Revisión trimestral
                </td>
            </tr>
            <tr>
                <td>
                    Pérdida de información
                </td>
                <td>
                    Alto
                </td>
                <td>
                    Copias de seguridad y comprobación de su funcionamiento
                </td>
                <td>
                    Responsable de equipos e información
                </td>
                <td>
                    Copia diaria o semanal; prueba mensual
                </td>
            </tr>
            <tr>
                <td>
                    Ataques de malware o phishing
                </td>
                <td>
                    Alto
                </td>
                <td>
                    Antivirus, actualizaciones y no abrir enlaces sospechosos
                </td>
                <td>
                    Personal y responsable de equipos e información
                </td>
                <td>
                    Continua; formación anual
                </td>
            </tr>
            <tr>
                <td>
                    Lesiones al trasladar mobiliario
                </td>
                <td>
                    Alto
                </td>
                <td>
                    Técnicas seguras, ayudas mecánicas y pedir ayuda
                </td>
                <td>
                    Personal y responsable de prevención
                </td>
                <td>
                    En cada traslado
                </td>
            </tr>
            <tr>
                <td>
                    Caída de objetos almacenados
                </td>
                <td>
                    Alto
                </td>
                <td>
                    Apilado ordenado y estable
                </td>
                <td>
                    Personal de almacén
                </td>
                <td>
                    Revisión semanal
                </td>
            </tr>
            <tr>
                <td>
                    Filtración de datos de clientes y proveedores
                </td>
                <td>
                    Medio
                </td>
                <td>
                    Limitar el acceso a los datos y proteger la información confidencial
                </td>
                <td>
                    Responsable de equipos e información
                </td>
                <td>
                    Revisión trimestral
                </td>
            </tr>
            <tr>
                <td>
                    Avería o fallo de equipos informáticos
                </td>
                <td>
                    Medio
                </td>
                <td>
                    Mantenimiento y actualizaciones periódicas
                </td>
                <td>
                    Responsable de equipos e información
                </td>
                <td>
                    Revisión semestral
                </td>
            </tr>
            <tr>
                <td>
                    Caídas y tropiezos
                </td>
                <td>
                    Medio
                </td>
                <td>
                    Pasillos despejados y cables recogidos
                </td>
                <td>
                    Todo el personal
                </td>
                <td>
                    Diaria
                </td>
            </tr>
            <tr>
                <td>
                    Posturas, teclado y fatiga visual
                </td>
                <td>
                    Medio
                </td>
                <td>
                    Mobiliario adecuado, pausas y buena iluminación
                </td>
                <td>
                    Personal y responsable de prevención
                </td>
                <td>
                    Pausas diarias; revisión anual del puesto
                </td>
            </tr>
            <tr>
                <td>
                    Estrés y exceso de trabajo
                </td>
                <td>
                    Medio
                </td>
                <td>
                    Organización de tareas y plazos realistas
                </td>
                <td>
                    Dirección
                </td>
                <td>
                    Revisión mensual
                </td>
            </tr>
            <tr>
                <td>
                    Riesgos eléctricos
                </td>
                <td>
                    Medio
                </td>
                <td>
                    Revisión de cables y enchufes; no sobrecargar regletas
                </td>
                <td>
                    Responsable de prevención y personal
                </td>
                <td>
                    Revisión semestral
                </td>
            </tr>
            <tr>
                <td>
                    Gases de baterías dañadas
                </td>
                <td>
                    Medio
                </td>
                <td>
                    No manipular baterías dañadas y avisar a la persona responsable
                </td>
                <td>
                    Personal
                </td>
                <td>
                    En cada Incidencia
                </td>
            </tr>
            <tr>
                <td>
                    Riesgos químicos
                </td>
                <td>
                    Bajo
                </td>
                <td>
                    Uso correcto de productos y ventilación
                </td>
                <td>
                    Personal
                </td>
                <td>
                    En cada uso
                </td>
            </tr>
            <tr>
                <td>
                    Conflictos entre compañeros
                </td>
                <td>
                    Bajo
                </td>
                <td>
                    Comunicación clara y reuniones de equipo
                </td>
                <td>
                    Dirección
                </td>
                <td>
                    Reuniones periódicas
                </td>
            </tr>
            <tr>
                <td>
                    Fallos en la gestión horaria (fichajes)
                </td>
                <td>
                    Bajo
                </td>
                <td>
                    Revisar los registros de jornada
                </td>
                <td>
                    Dirección
                </td>
                <td>
                    Revisión mensual
                </td>
            </tr>
        </table>

        <!-- Igual que antes, hemos colocado un párrafo solo que sin nada dentro porque solo bucábamos un poco de espacio. -->
        <p>
        </p>
        <table width="100%">
            <tr>
                <td align="center">
                    El nivel de Riesgo procede de la tabla de Evaluación y Clasificación de Riesgos
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con dos "<br />" adentro. -->
        <p>
            <br />
            <br />
        </p>

        <table width="90%" align="center">
            <tr>
                <td>
                    Estas medidas solo son eficaces si se aplican de forma constante. Por ello, la dirección facilitará
                    los
                    medios y la formación necesarios, y el personal deberá cumplir las normas y comunicar cualquier
                    incidencia. Su aplicación se revisará periódicamente para comprobar que reducen los riesgos y para
                    actualizarlas cuando cambien las tareas, los equipos o las instalaciones.
                    <br />
                    <br />
                    Si una medida falla o se produce un incidente, se comunicará y se registrará según el procedimiento
                    de
                    gestión de incidentes.
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado un párrafo con dos "<br />" adentro. -->
        <p>
            <br />
            <br />
        </p>

        <table width="100%">
            <td style="width: 5%;">
                <img src="../Imagenes/Flecha simple arriba.png" height="40" />
            </td>
            <td align="left" valign="left">
                <a href="#Inicio" title="Vuelve a la parte de arriba.">
                    <h3>
                        <strong>
                            Volver arriba.
                        </strong>
                    </h3>
                </a>
            </td>

            <td align="right" valign="right">
                <a href="Gestión de Incidentes 2.html" title="Vuelve a la parte de arriba.">
                    <h3>
                        <strong>
                            Siguiente.
                        </strong>
                    </h3>
                </a>
            </td>

            <td align="right" style="width: 4%">
                <a href="Gestión de Incidentes 2.html" title="Gestión de Incidentes">
                    <img src="../Imagenes/Flecha simple siguiente.png" height="40" />
                </a>
            </td>
            </tr>
        </table>
    </form>
</body>

</html>
```

### `Parte html/conexiones/Medidas de Prevención.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon/Medidas de Prevención </title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
</head>

<body>

    <table border="0" cellpadding="20" width="100%;">
        <tr>
            <td align="left" style="width: 10%;">
                <img src="../Imagenes/Medidas de prevención2.png" height="80">
            </td>
            <td align="left">
                <strong>
                    <h1><big><a id="MEDIDAS">Medidas de Prevencion.</a></big></h1>
                </strong>
            </td>
            <td align="right">
                <a href="../Plan De Prevencion Estructurado.html" title="volver">
                    <img src="../Imagenes/volver.png" height="120"></a>
            </td>
        </tr>
        <tr>
            <td colspan="3" align="left">
                Este plan se aplica a todo el personal de Recyclon, con independencia de su puesto, tipo de contrato o
                antiguedad, y también a cualquier persona externa que realice trabajos puntuales en las instalaciones,
                como transportistas, proveedores o técnicos de mantenimiento.
            </td>
        </tr>
    </table>
    <br />
    <br />

    <table align="center" valign="middle" border="0" style="width: 100%;">
        <tr>
            <td>
                <strong><a href="#PREVENCION"
                        title="Dirigate a ver la prevención de los riesgos informáticos.">Prevención de Riesgos
                        Informáticos.</a></strong>
            </td>
            <td>
                <strong><a href="#PREVENCION1" title="Dirigete a ver la prevención de los riesgos laborales.">Prevención
                        de Riesgos Laborales.</a></strong>
            </td>
            <td></td>
            <td>
                <strong><a href="#SEGURIDAD" title="Dirigete a ver la seguridad física de las instalaciones.">Seguridad
                        física de las instalaciones.</a></strong>
            </td>
            <td>
                <strong><a href="#PREVENCION2"
                        title="Dirigete a ver la prevención de riesgos eléctricos y químicos.">Prevención de Riesgos
                        eléctricos y químicos.</a></strong>
            </td>
            <td></td>
            <td>
                <strong><a href="#RESUMEN" title="Dirigete a ver el resumen de las medidas por nivel de riesgo.">Resumen
                        de medidas por nivel de Riesgo.</a></strong>
            </td>
        </tr>
    </table>

    <br />
    <br />
    <h3><a id="PREVENCION">Prevención de Riesgos Informáticos.</a></h3>
    <p>
        Para reducir los riesgos informáticos y proteger los datos de clientes y proveedores, se aplicarán las
        siguientes medidas:
    </p>
    <ul>
        <li>
            Mantener actualizados los sistemas operativos y los programas.
        </li>
        <br />
        <li>
            Utilizar herramientas de seguridad adecuadas, como antivirus y cortafuegos.
        </li>
        <br />
        <li>
            Crear contraseñas seguras y activar la autenticación en dos pasos cuando sea posible.
        </li>
        <br />
        <li>
            Realizar copias de seguridad periódicas de la información importante y comprobar que funciona correctamente.
        </li>
        <br />
        <li>
            Evitar abrir enlaces y archivar adjuntos de procedencia sospechosa.
        </li>
        <br />
        <li>
            Limitar el acceso a los datos según las necesidades de cada persona.
        </li>
        <br />
        <li>
            Proteger los equipos frente a accesos no autorizados, por ejemplo bloqueando la sesión al ausentarse del
            puesto.0
        </li>
    </ul>
    <p><a href="#MEDIDAS">
            <img src="../Imagenes/arriba.png" height="40">
        </a></p>
    <br>
    <h3>
        <strong><a id="PREVENCION1">Prevención de Riesgos Laborales.</a></strong>
    </h3>
    <p>
        Para proteger la salud del personal, se adoptarán las siguientes medidas:
    </p>
    <ul>
        <li>
            Utilizar sillas y mesas adecuadas para trabajar con ordenadores.
        </li>
        <br />
        <li>
            Mantener una postura correcta durante el trabajo.
        </li>
        <br />
        <li>
            Realizar pausas periódicas para reducir la fatiga visual y muscular.
        </li>
        <br />
        <li>
            Ajustar la iluminación y la posición de las pantallas.
        </li>
        <br />
        <li>
            Organizar las tareas para evitar cargos de trabajo excesivo.
        </li>
        <br />
        <li>
            Mantener los pasillos y las zonas de paso libres de obstaculos.
        </li>
        <br />
        <li>
            Utilizar técnicas seguras y ayudas adecuadas, como carros o transpaletas, para mover mobiliario pesado.
        </li>
        <br />
        <li>
            Solicitar ayuda cuando un objeto no pueda transladarse de forma segura.
        </li>
    </ul>
    <p><a href="#MEDIDAS">
            <img src="../Imagenes/arriba.png" height="40">
        </a></p>
    <br />
    <h3><strong><a id="SEGURIDAD">Seguridad física de las instalaciones.</a></strong></h3>
    <p>
        Las instalaciones deberán mantenerse en condiciones seguras mediante las siguientes medidas:
    </p>
    <ul>
        <li>
            Evitar el acceso de personas no autorizadas a equipos y documentación confidencial.
        </li>
        <br />
        <li>
            Mantener despejadas las salidas y las vías de evacuación.
        </li>
        <br />
        <li>
            Comprobar que los medios de emergencia estén disponibles y sean adecuados.
        </li>
        <br />
        <li>
            Guardar los materiales de forma ordenada para evitar caídas y golpes.
        </li>
        <br />
        <li>
            Revisar periódicamente el estado de los equipos y las instalaciones.
        </li>
    </ul>
    <p><a href="#MEDIDAS">
            <img src="../Imagenes/arriba.png" height="40">
        </a></p>
    <br />
    <h3>
        <strong><a id="PREVENCION2">Prevención de riesgos eléctricos y químicos.</a></strong>
    </h3>
    <p>
        Para evitar descargas, incendios y exposición a sustancias nocivas, se aplicarán las siguientes medidas:
    </p>
    <ul>
        <li>
            No sobrecargar regletas ni enchufes y revisar el estado de cables y enchufes.
        </li>
        <br />
        <li>
            Desconectar los equipos antes de abrirlos o repararlos.
        </li>
        <br />
        <li>
            No manipular baterías hinchadas o sobrecalentadas y avisar a la persona responsable.
        </li>
        <br />
        <li>
            Seguir las instrucciones de los productos de limpieza y ventilar la zona al usarlos.
        </li>
    </ul>
    <p><a href="#MEDIDAS">
            <img src="../Imagenes/arriba.png" height="40">
        </a></p>
    <br />
    <h3>
        <strong><a id="RESUMEN">Resumen de medidas por nivel de Riesgo.</a></strong>
    </h3>
    <p>
        La siguiente tabla resume las medidas principales, ordenadas por prioridad, con su responsable y la frecuencia
        con la que se revisarán. Es una propuesta orientativa y puede adaptarse a la organización real de Recyclon.
    </p>

    <table align="center" valign="middle" border="1" width="80%;" cellpadding="20">
        <tr align="center">
            <th>
                Riesgo.
            </th>
            <th>
                Nivel.
            </th>
            <th>
                Medida principal.
            </th>
            <th>
                Responsable.
            </th>
            <th>
                Frecuencia.
            </th>
        </tr>
        <tr align="center">
            <td>
                Acceso no autorizado.
            </td>
            <td>
                Alto.
            </td>
            <td>
                Contraseñas seguras, autenticación en dos pasos y control de accesos.
            </td>
            <td>
                Responsable informático.
            </td>
            <td>
                Revisión trimestral.
            </td>
        </tr>
        <tr align="center">
            <td>
                Pérdida de Información.
            </td>
            <td>
                Alto.
            </td>
            <td>
                Copias de seguridad y comprobación de su funcionamiento.
            </td>
            <td>
                Responsable informático.
            </td>
            <td>
                Copia diaria o semanal; prueba mensual.
            </td>
        </tr>

        <tr align="center">
            <td>
                Ataques de malware o phishing.
            </td>
            <td>
                Alto.
            </td>
            <td>
                Técnicas seguras, ayudas mecánicas y pedir ayuda.
            </td>
            <td>
                Personal y dirección.
            </td>
            <td>
                En cada translado.
            </td>
        </tr>

        <tr align="center">
            <td>
                Caída de objetos almacenados.
            </td>
            <td>
                Alto.
            </td>
            <td>
                Apilado ordenado y estable.
            </td>
            <td>
                Personal de Almacen.
            </td>
            <td>
                Revisión semanal.
            </td>
        </tr>

        <tr align="center">
            <td>
                Caídas y tropiezos.
            </td>
            <td>
                Medio.
            </td>
            <td>
                Pasillos despejados y cables recogidos.
            </td>
            <td>
                Todo el personal.
            </td>
            <td>
                Diaria.
            </td>
        </tr>

        <tr align="center">
            <td>
                Posturas, teclado y fatiga visual.
            </td>
            <td>
                Medio.
            </td>
            <td>
                Mobiliario adecuado, pausas y buena iluminación.
            </td>
            <td>
                Personal y Dirección.
            </td>
            <td>
                Pausas diarias; revisión anual del puesto.
            </td>
        </tr>

        <tr align="center">
            <td>
                Estrés y exceso de trabajo.
            </td>
            <td>
                Medio.
            </td>
            <td>
                Organización de tareas y plazos realistas.
            </td>
            <td>
                Dirección.
            </td>
            <td>
                Revisión mensual.
            </td>
        </tr>

        <tr align="center">
            <td>
                Riesgos eléctricos.
            </td>
            <td>
                Medio.
            </td>
            <td>
                Revisión de cables y enchufes; no sobrecargar regletas.
            </td>
            <td>
                Dirección y personal.
            </td>
            <td>
                Revision semestral.
            </td>
        </tr>

        <tr align="center">
            <td>
                Riesgos químicos.
            </td>
            <td>
                Bajo.
            </td>
            <td>
                Uso correcto de productos y ventilación.
            </td>
            <td>
                Personal.
            </td>
            <td>
                En cada uso.
            </td>
        </tr>

    </table>

    <p>
        Estas medidas solo son eficaces si se aplican de forma constante. Por ello, la dirección facilitará los medios y
        la formación necesarios, y el personal deberá cumplir las normas y comunicar cualquier incidencia. Su aplicación
        se revisará periódicamente para comprobar que reducen los riesgos y para actualizarlas cuando cambien las
        tareas, los equipos o las instalaciones.
    </p>



    <table border="0" width="100%;">
        <tr>
            <td align="left">
                <a href="#MEDIDAS">
                    <img src="../Imagenes/arriba.png" height="40">
                </a>
            </td>
            <td align="right">
                <a href="Gestión de Incidentes.html" title="Gestión de Incidentes">
                    <img src="../Imagenes/Siguiente.png" height="40"></h3>
                </a>
            </td>
        </tr>

    </table>
</body>

</html>
```

### `Parte html/conexiones/Obetivos.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon/Objetos</title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
</head>

<body>

    <table border="0" cellpadding="20">
        <tr>
            <td align="left" style="width: 10%;">
                <img src="../Imagenes/Objetivo2.png" height="80">
            </td>
            <td align="left">
                <strong>
                    <h1><big>Objetivos</big></h1>
                </strong>
            </td>
            <td colspan="6" align="right">
                <a href="../Plan De Prevencion Estructurado.html" title="volver">
                    <strong><big>Volver.</big></strong></a>
            </td>
        </tr>
        <tr>
            <td colspan="3" align="left">
                El Plan de Prevención cuenta con diversos Objetivos:
            </td>
        </tr>
    </table>
    <table border="1" width="85%">

        <tr align="left">
            <tb>
                <td>
                    <b>Objetivo</b>.
                </td>
                <td>
                    <b>Descripción</b>.
                </td>
        </tr>
        <tr>
            <td>
                Proteger la salud y la seguridad del personal.
            </td>
            <td>
                Garantizar que todas las personas trabajadoras desarrollen su actividad en su entorno segur,
                con condiciones adecuadas de iluminación, ergonomía, orden y limpieza, y con los equipos de
                protección necesarios en cada puesto.
            </td>
        </tr>
        <tr>
            <td>
                Proteger los equipos informáticos y la información de la empresa.
            </td>
            <td>
                Asegurar el buen uso y mantenimiento de los equipos, y garantizar la confidencialidad,
                integridad y disponibilidad de los datos mediante contraseñas seguras, copias de seguridad,
                antivirus y control de accesos.
            </td>
        </tr>
        <tr>
            <td>
                Prevenir accidentes y enfermedades relacionadas con el tragajo.
            </td>
            <td>
                Identificar y evaluar los riesgos de cada puesto(caídas,golpes,riesgos eléctricos, fatiga
                visual, problemas posturales, estrés, etc.) y aplicar medidas preventivas antes de que se
                produzcan daños.
            </td>
        </tr>
        <tr>
            <td>
                Establecer procedimientos básicos de actuación ante emergencias.
            </td>
            <td>
                Definir de forma clara que hacer en caso de incendio, evacuación, accidente laboral, corte
                eléctrico o pérdida de datos, indicando reponsables, vías de evacuación, telefonos de
                emergencia y puntos de reunión.
            </td>
        </tr>
        <tr>
            <td>
                Fomentar hábitos de trabajo seguros.
            </td>
            <td>
                Informar y formar al personal de manera periódica, promoviendo buenas prácticas como
                mantener el puesto ordenado, respetar las pusas, adoptar posturas correctas y comunicar
                cualquier incidencia o situación de riesgo.
            </td>
        </tr>

    </table>
    <p>
        Para alcanzar estos objetivos, es fundamental que la prevención forme parte del día a día de la empresa y no se
        limite a cumplir con una obligación legal. La seguridad es una responsabilidad compartida: la dirección debe
        proporcionar los medios y la formación necesarios, el personal debe aplicar las normas establecidas, utilizar
        correctamente los equipos y comunicar cualquier situación de riesgo de forma inmediata
    </p>
    <p>
        Asimismo, este plan reconoce que la protección de los equipos informáticos y de la información es tan importante
        como la protección de las personas.Un fallo de seguridad, una pérdida de datos o una avería pueden iterrumpir la
        actividad y provocar daños económicos y de imagen, por lo que se establecen medidas preventivas tanto físicas
        como digitales.
    </p>
    <p>
        Con el fin de garantizar su eficacia, el plan se revisará de forma periódica y siempre que se produzcan cambios
        relevantes, como nuevas instalaciones, incorporación de equipos, modificaciones en los puestos de trabajo o
        actualizaciones en las normas. De este modo, las medidas de prevención se mantendrán actualizadas y adaptadas a
        las necesidades reales de la empresa.
    </p>
    <table border="0" width="100%;">
        <tr>
            <td align="right">
                <a href="Alcance.html" title="Alcance">
                    <h3><strong>Siguiente.</strong></h3>
                </a>
            </td>
        </tr>

    </table>
</body>


</html>
```

### `Parte html/conexiones/Objetivos2.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon/Objetivos </title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
    <style>
        select.pequeño {
            width: 140px;
            /* Reduce el ancho */
            height: 30px;
            /* Reduce la altura */
            padding: 2px 10px;
            /* Menos espacio interior */
            font-size: 13px;
            /* Texto más compacto */
            border: 0cap
        }

        table.pequeño {
            width: 100%;
            height: 20px;
            padding: 2px 2px;
        }

        a.sc {

            color: black;
        }
    </style>
</head>

<body>
    <form action="">

        <!-- Empezamos creando una tabla, ya que queremos colocar las cosas en el centro y de momento pensamos que es lo más conveniente, tanto por estética como por dificultad.-->
        <table border="1" class="pequeño" cellspacing="0">
            <tr>
                <td style="width: 2%;">
                    <img src="../Imagenes/emoji-marca-reciclaje.png" height="20">
                </td>
                <td style="width: 54%;">
                    <strong>
                        <big>
                            Recyclon
                        </big>
                    </strong>
                </td>
                <td align="center" style="width: 8.75%;">
                    <a href="../Plan De Prevencion Estructurado 2.html" class="sc">
                        Inicio
                    </a>
                </td>

                <td align="left" style="width: 12%;">
                    <select onchange="if (this.value) window.location.href = this.value;" class="pequeño">
                        <option value="Apartados">Apartados</option>
                        <option value="Objetivos2.html">Objetivos</option>
                        <option value="Alcance 2.html">Alcance</option>
                        <option value="Identificación de Riesgos 2.html">Identificación de Riesgos</option>
                        <option value="Evaluación y Clasificación de Riesgos 2.html">Evaluación y
                            Clasificacion de Riesgos</option>
                        <option value="Medidas de Prevención 2.html">Medidas de Prevención</option>
                        <option value="Gestión de Incidentes 2.html">Gestión de Incidentes</option>
                        <option value="Responsabilidades2.html">Responsabilidades</option>
                        <option value="Formación y Comunicación.html">Formación y Comunicación</option>

                    </select>
                </td>
                <td align="center" style="width: 8.75%;">
                    Riesgos
                </td>
            </tr>
        </table>
        <table>
            <tr>
                <td align="center" style="width: 5%;">
                    <img src="../Imagenes/Objetivo2.png" height="80" />
                </td>
            </tr>
            <tr align="center" valign="middle">
                <td align="center" style="width: 5%;">
                    <br />
                    PLAN DE PREVENCIÓN · RECYCLON
                    <strong>
                        <h1 <big>
                            Objetivos
                            </big>
                        </h1>
                    </strong>
                </td>
            </tr>
        </table>
        <table width="100%">
            <tr align="center">
                <td>
                    <br />
                    <br />
                    El plan de Previción cuenta con diversos objetivos
                </td>
            </tr>
            <tr align="center">
                <td>
                    <big>
                        <big>
                            <strong>
                                ↓
                            </strong>
                        </big>
                    </big>
                </td>
            </tr>

        </table>
        <table border="0" cellpadding="40" align="center">
            <tr>
                <td align="left">
                    <b>
                        Proteger
                    </b>
                </td>
                <td align="center">
                    <b>
                        Prevenir
                    </b>
                </td>
                <td align="right">
                    <b>
                        Mejorar
                    </b>
                </td>
            </tr>
        </table>
        <table width="100%">
            <tr>
                <td rowspan="2" style="width: 5%;">

                </td>
                <td>
                    <h3>
                        Los objetivos del plan de prevención
                    </h3>
                </td>
                <td rowspan="2" style="width: 5%;">

                </td>
            <tr>
                <td>
                    Cada objetivo se desarrolla en uno o varios apartados del plan.
                </td>
            </tr>
            </tr>
        </table>
        <table border="1" width="80%" cellpadding="40" cellspacing="10" align="center">

            <tr valign="top">

                <td>

                    <img src="../Imagenes/Salud.png" height="60" />

                    <!-- En vez de colocar un texto normal y colocarlo en negrita, hemos decidido que quedaba más simple (en el código) con un "<h4>"-->
                    <h4>
                        Proteger la salud y la seguridad del personal
                    </h4>

                    Garantizar que todas las personas trabajadoras desarrollen su actividad en un entorno seguro,
                    con condiciones adecuadas de iluminación, ergonomía, orden y limpieza. Para ello, se implementan
                    equipos
                    de
                    protección necesarios en cada puesto.
                </td>
                <td>
                    <img src="../Imagenes/advertencia.png" height="55" />
                    <h4>
                        Proteger los equipos informáticos y la información de la empresa
                    </h4>

                    Asegurar el buen uso y mantenimiento de los equipos, y garantizar la confidencialidad,
                    integridad y disponibilidad de los datos mediante contraseñas seguras, copias de seguridad,
                    antivirus y control de accesos.
                </td>
            </tr>





            <tr valign="top">
                <td>
                    <img src="../Imagenes/ordenador.png" height="55" />
                    <h4>
                        Prevenir accidentes y enfermedades relacionadas con el tragajo
                    </h4>
                    Identificar y evaluar los riesgos de cada puesto (caídas, golpes, riesgos eléctricos, fatiga
                    visual, problemas posturales, estrés, etc.) y aplicar medidas preventivas antes de que se
                    produzcan los daños.
                </td>



                <td>
                    <img src="../Imagenes/emoji-4-actuar.png" height="50" />
                    <h4>
                        Establecer procedimientos básicos de actuación ante emergencias
                    </h4>
                    Definir de forma clara qué hacer en caso de incendio, evacuación, accidente laboral, corte
                    eléctrico o pérdida de datos, indicando responsables, vías de evacuación, teléfonos de
                    emergencia y puntos de reunión.
                </td>


            </tr>
            <tr valign="top">
                <td colspan="2">
                    <img src="../Imagenes/Gestion seguimiento.png" height="45" />
                    <h4>Fomentar hábitos de trabajo seguros</h4>
                    Informar y formar al personal de manera periódica, promoviendo buenas prácticas como
                    mantener el puesto ordenado, respetar las pausas, adoptar posturas correctas y comunicar
                    cualquier incidencia o situación de riesgo.
                </td>

            </tr>
        </table>
        <table width="100%">
            <tr>
                <td rowspan="3" style="width: 5%;">
                </td>
                <td>
                    <br />
                    <br />

                    Para alcanzar estos objetivos, es fundamental que la prevención forme parte del día a día de la
                    empresa
                    y no se
                    limite a cumplir con una obligación legal. La seguridad es una responsabilidad compartida: la
                    dirección
                    debe
                    proporcionar los medios y la formación necesarios, el personal debe aplicar las normas establecidas,
                    utilizar
                    correctamente los equipos y comunicar cualquier situación de riesgo de forma inmediata

                </td>
                <td rowspan="3" style="width: 5%;">

                </td>
            </tr>
            <tr>
                <td>
                    <br />
                    <br />
                    Asimismo, este plan reconoce que la protección de los equipos informáticos y de la información es
                    tan
                    importante
                    como la protección de las personas. Un fallo de seguridad, una pérdida de datos o una avería pueden
                    interrumpir la
                    actividad y provocar daños económicos y de imagen, por lo que se establecen medidas preventivas
                    tanto
                    físicas
                    como digitales.
                </td>
            </tr>
            <tr>
                <td>
                    <br />
                    <br />
                    Con el fin de garantizar su eficacia, el plan se revisará de forma periódica y siempre que se
                    produzcan
                    cambios
                    relevantes, como nuevas instalaciones, incorporación de equipos, modificaciones en los puestos de
                    trabajo o
                    actualizaciones en las normas. De este modo, las medidas de prevención se mantendrán actualizadas y
                    adaptadas a
                    las necesidades reales de la empresa.
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" mayor hemos colocado un párrafo con dos "<br />"-->
        <p>
            <br />
            <br />
        </p>


        <table border="0" width="90%;" align="center">
            <tr>
                <td style="width: 5%;">
                    <img src="../Imagenes/Flecha simple arriba.png" height="35" />
                </td>
                <td>
                    <a href="#Inicio">
                        Volver Arriba
                    </a>
                </td>
                <td align="right">
                    <a href="Alcance 2.html" title="Alcance">
                        Siguiente
                    </a>
                </td>
                <td style="width: 5%;">
                    <img src="../Imagenes/Flecha simple siguiente.png" height="35" />
                </td>
            </tr>

        </table>
    </form>
</body>


</html>
```

### `Parte html/conexiones/Responsabilidades.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon/Responsabilidades </title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
</head>

<body>

    <table border="0" cellpadding="20" width="100%;">
        <tr>
            <td align="left" style="width: 10%;">
                <img src="../Imagenes/Responsabilidad2.png" height="80">
            </td>
            <td align="left">
                <strong>
                    <h1><big><a id="RESPONSABILIDAD">Responsabilidad</a></big></h1>
                </strong>
            </td>
            <td align="right">
                <a href="../Plan De Prevencion EStructurado.html" title="volver">
                    <img src="../Imagenes/volver.png" height="120"></a>
            </td>
        </tr>
        <tr>
            <td colspan="3" align="left">
                El cumplimiento de este plan depende de todas las personas de Recyclon, no solo de la dirección. Por eso
                se establecen las siguientes responsabilidades, para que cada persona sepa qué se espera de ella y a
                quién acudir cuando surja un problema.
            </td>
        </tr>
    </table>
    <br />
    <br />
                <table align="center" valign="middle" border="0" width ="100%">
                    <tr align="center">
                        <td style="width: 50%;">
                            <strong><big><a href="#REPARTO" title="Dirigete a ver los repartos de las responsabilidades">Reparto de responsabilidades.</a></big></strong>
                        </td>
                        <td>
                            <strong><big><a href ="#RESUMEN" title="Dirigete a ver el resumen por el tipo de puesto.">Resumen por puesto de trabajo.</a></big></strong>
                        </td>
                    </tr>
                </table>
    <br />
    <br />
    <h3>
        <strong><a id="REPARTO">Reparto de responsabilidades.</a></strong>
    </h3>
    <ul>
        <li>
            <strong>Responsable de equipos e información:</strong> supervisar el mantenimiento de los equipos
            informáticos, las actualizaciones, las copias de seguridad y la gestión de incidencias informáticas.
        </li>
        <br>

        <li>
            <strong>Responsable de prevención:</strong> promover el cumplimiento de las medidas de seguridad laboral,
            detectar posibles riesgos y comunicar las situaciones peligrosas.
        </li>
        <br>

        <li>
            <strong>Personal de la empresa:</strong> cumplir las normas de seguridad, utilizar correctamente los equipos
            y comunicar cualquier riesgo o incidente.
        </li>
    </ul>
    <p><a href="#RESPONSABILIDAD" title="Vuelve a la parte de arriba."> <img src="../Imagenes/arriba.png" height="40"></a></p>
    <h3>
        <strong><a id="RESUMEN">Resumen por puesto</a></strong>
    </h3>
    <table border="1" align="center" valign="middle" width="80%; ">
        <tr>
            <th>
                Responsable.
            </th>
            <th>
                Funciones principales.
            </th>
            <th>
                Se relaciona con.
            </th>
        </tr>
        <tr>
            <td>
                Responsable de equipos e información.
            </td>
            <td>
                Mantenimiento de equipos, actualizaciones, copias de seguridad e incidencias informáticas.
            </td>
            <td>
                Prevención de riesgos informáticos; Gestión de incidentes.
            </td>
        </tr>
        <tr>
            <td>
                Responsable de prevención.
            </td>
            <td>
                Cumplimiento de las medidas laborales, detección de riesgos y aviso de situaciones peligrosas.
            </td>
            <td>
                Prevención de riesgos laborales; Seguridad física de las instalaciones; Prevención de riesgos eléctricos
                y químicos; Gestión de incidentes.
            </td>
        </tr>
        <tr>
            <td>
                Personal de la empresa.
            </td>
            <td>
                Cumplir las normas, usar bien los equipos y comunicar riesgos e incidentes.
            </td>
            <td>
                Todo el plan.
            </td>
        </tr>
    </table>
    <p>
        Una misma persona puede asumir más de un cargo, según el tamaño de la empresa. Lo importante es que las
        funciones estén asignadas, que todo el personal conozca a quién debe dirigirse y que cualquier riesgo o
        incidente se comunique sin demora, tal y como se indica en el apartado de gestión de incidentes. De este modo,
        las medidas de prevención no quedan solo escritas, sino que cada persona sabe qué le corresponde hacer.
    </p>

    <table border="0" width="100%;">
        <tr>
            <td align="left">
                <a href="#RESPONSABILIDAD" title="Vuelve a la parte de arriba.">
                    <img src="../Imagenes/arriba.png" height="40">
                </a>
            </td>
            <td align="right">
                <a href="Formación y Comunicación.html" title="Gestión de Incidentes">
                    <img src="../Imagenes/Siguiente.png" height="40">
                </a>
            </td>
        </tr>

    </table>
</body>

</html>
```

### `Parte html/conexiones/Responsabilidades2.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">


<head>
    <title>Recyclon/Responsabilidades </title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
    <style>
        select.pequeño {
            width: 140px;
            /* Reduce el ancho */
            height: 30px;
            /* Reduce la altura */
            padding: 2px 10px;
            /* Menos espacio interior */
            font-size: 13px;
            /* Texto más compacto */
            border: 0cap
        }

        table.pequeño {
            width: 100%;
            height: 20px;
            padding: 2px 2px;
        }

        a.sc {

            color: black;
        }
    </style>
</head>

<body>
    <form action="">

        <!-- Empezamos creando una tabla, ya que queremos colocar las cosas en el centro y de momento pensamos que es lo más conveniente, tanto por estética como por dificultad.-->
        <table border="1" class="pequeño" cellspacing="0">
            <tr>
                <td style="width: 2%;">
                    <img src="../Imagenes/emoji-marca-reciclaje.png" height="20">
                </td>
                <td style="width: 54%;">
                    <strong>
                        <big>
                            Recyclon
                        </big>
                    </strong>
                </td>
                <td align="center" style="width: 8.75%;">
                    <a href="../Plan De Prevencion Estructurado 2.html" class="sc">
                        Inicio
                    </a>
                </td>

                <td align="left" style="width: 12%;">
                    <select onchange="if (this.value) window.location.href = this.value;" class="pequeño">
                        <option value="Apartados">Apartados</option>
                        <option value="Objetivos2.html">Objetivos</option>
                        <option value="Alcance 2.html">Alcance</option>
                        <option value="Identificación de Riesgos 2.html">Identificación de Riesgos</option>
                        <option value="Evaluación y Clasificación de Riesgos 2.html">Evaluación y
                            Clasificacion de Riesgos</option>
                        <option value="Medidas de Prevención 2.html">Medidas de Prevención</option>
                        <option value="Gestión de Incidentes 2.html">Gestión de Incidentes</option>
                        <option value="Responsabilidades2.html">Responsabilidades</option>
                        <option value="Formación y Comunicación.html">Formación y Comunicación</option>

                    </select>
                </td>
                <td align="center" style="width: 8.75%;">
                    Riesgos
                </td>
            </tr>
        </table>
        <table>
            <tr>
                <td align="center" valign="middle" style="width: 0.001%;">
                </td>

                <td align="center" valign="middle" style="width: 5%;">
                    <img src="../Imagenes/Responsabilidad2.png" height="80" />
                    <br />
                    PLAN DE PREVENCIÓN · RECYCLON

                    <strong>
                        <h1>
                            <big>
                                <a id="RESPONSABILIDAD">
                                    Responsabilidad
                                </a>
                            </big>
                        </h1>
                    </strong>
                </td>
            </tr>

            <tr>
                <td colspan="3" align="center">
                    El cumplimiento de este plan depende de todas las personas de Recyclon, no solo de la dirección.
                    <br />
                    Por eso se establecen las siguientes responsabilidades, para que cada persona sepa qué se espera de
                    ella y a
                    quién acudir cuando surja un problema.
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado dos párrafos con un "<br />"-->
        <p>
            <br />
        </p>

        <p>
            <br />
        </p>

        <table align="center" valign="middle" border="0" width="70%">
            <tr align="center">
                <td style="width: 50%;">
                    <a href="#REPARTO" title="Dirigete a ver los repartos de las responsabilidades">
                        <img src="../Imagenes/reparto de responsabilidades.png" height="70" />
                    </a>

                    <br />

                    <a href="#REPARTO" title="Dirigete a ver los repartos de las responsabilidades">
                        <strong>
                            <big>
                                Reparto de responsabilidades
                            </big>
                        </strong>
                    </a>
                </td>

                <td align="center">
                    <a href="#RESUMEN" title="Dirigete a ver el resumen por el tipo de puesto.">
                        <img src="../Imagenes/puesto de trabajo.png" height="70" />
                    </a>

                    <br />

                    <a href="#RESUMEN" title="Dirigete a ver el resumen por el tipo de puesto.">
                        <strong>
                            <big>
                                Resumen por puesto de trabajo.
                            </big>
                        </strong>
                    </a>
                </td>
            </tr>
        </table>

        <!-- Para tener un "salto de línea" hemos colocado dos párrafos con un "<br />"-->
        <p>
            <br />
        </p>

        <p>
            <br />
        </p>

        <h3>
            <strong><a id="REPARTO">Reparto de responsabilidades.</a></strong>
        </h3>

        <p>
            <br />
        </p>

        <ul>
            <li>
                <strong>Responsable de equipos e información:</strong> Supervisar el mantenimiento de los equipos
                informáticos, las actualizaciones, las copias de seguridad y la gestión de incidencias informáticas.
            </li>
            <p>
                <br />
            </p>
            <li>
                <strong>Responsable de prevención:</strong> Promover el cumplimiento de las medidas de seguridad
                laboral,
                detectar los posibles riesgos y comunicar las situaciones peligrosas.
            </li>
            <p>
                <br />
            </p>


            <li>
                <strong>Personal de la empresa:</strong> Cumplir las normas de seguridad, utilizar correctamente los
                equipos
                y comunicar cualquier riesgo o incidente.
            </li>
        </ul>

        <p>
            <br />
        </p>

        <h3>
            <strong><a id="RESUMEN">Resumen por puesto</a></strong>
        </h3>

        <p>
            <br />
        </p>

        <table border="1" align="center" valign="middle" width="80%;" cellpadding="10" cellspacing="5">
            <tr align="center">
                <td style="width : 25% ">
                    <img src="../Imagenes/responsable.png" height="50" />
                    <br />
                    Responsable
                </td>
                <td style="width : 26% ">
                    <img src="../Imagenes/cumplir.png" height="70" />
                    <br />
                    Funciones principales
                </td>
                <td style="width : 26% ">
                    <img src="../Imagenes/relacion.png" height="50" />
                    <br />
                    Se relaciona con...
                </td>
            </tr>
            <tr align="center">
                <td>
                    Responsable de equipos e información
                </td>
                <td>
                    Mantenimiento de equipos, actualizaciones, copias de seguridad e incidencias informáticas
                </td>
                <td>
                    Prevención de riesgos informáticos;
                    <br />
                    Gestión de incidentes
                </td>
            </tr>
            <tr align="center">
                <td>
                    Responsable de prevención
                </td>
                <td>
                    Cumplimiento de las medidas laborales, detección de riesgos y aviso de situaciones peligrosas
                </td>
                <td>
                    Prevención de riesgos laborales;
                    <br />
                    Seguridad física de las instalaciones;
                    <br />
                    Prevención de riesgos eléctricos y químicos;
                    <br />
                    Gestión de incidentes
                </td>
            </tr>
            <tr align="center">
                <td>
                    Personal de la empresa
                </td>
                <td>
                    Cumplir las normas, usar bien los equipos y comunicar riesgos e incidentes
                </td>
                <td>
                    Todo el plan
                </td>
            </tr>
        </table>

        <p>
            <br />
        </p>

        <p>
            Una misma persona puede asumir más de un cargo, según el tamaño de la empresa.
            <br />
            Lo importante es que las funciones estén asignadas, que todo el personal conozca a quién debe dirigirse y
            que cualquier riesgo o
            incidente se comunique sin retraso, tal y como se indica en el apartado de gestión de incidentes.
            <br />
            De este modo, las medidas de prevención no quedan solo escritas, sino que cada persona sabe que le
            corresponde hacer.
        </p>

        <table border="0" width="100%;">
            <tr>
                <td align="left">
                <td>
                    <img src="../Imagenes/Flecha simple arriba.png" height="50">
                </td>
                <td align="left" style="width: 100%;">
                    <h3><a href="#Inicio" title="inicio">Volver arriba </a></h3>

                </td>


                <td align="right" valign="right">
                    <a href="Formación y Comunicación.html" title="Vuelve a la parte de arriba.">
                        <h3>

                            Siguiente

                        </h3>
                    </a>
                </td>

                <td align="right" style="width: 4%">
                    <a href="Formación y Comunicación.html" title="Gestión de Incidentes">
                        <img src="../Imagenes/Flecha simple siguiente.png" height="50" />
                    </a>
                </td>
            </tr>

        </table>
    </form>
</body>

</html>
```

### `Parte html/Plan De Prevencion Estructurado 2.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon </title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
    <style>
        select.pequeño {
            width: 140px;
            /* Reduce el ancho */
            height: 30px;
            /* Reduce la altura */
            padding: 2px 10px;
            /* Menos espacio interior */
            font-size: 13px;
            /* Texto más compacto */
            border: 0cap
        }
        table.pequeño{
            width: 100%;
            height: 20px;
            padding: 2px 2px;
        }
    </style>
</head>

<body>
    <form action="https://google.com" method="get">


        <table  border="1" class="pequeño" cellspacing ="0">
            <tr>
                <td style="width: 2%;">
                    <img src="Imagenes/emoji-marca-reciclaje.png" height="20">
                </td>
                <td style="width: 54%;">
                    <strong>
                        <big>
                            Recyclon
                        </big>
                    </strong>
                </td>
                <td align="center" style="width: 8.75%;">
                    Inicio
                </td>
                
                <td align="left" style="width: 12%;">
                    <select onchange="if (this.value) window.location.href = this.value;" class="pequeño">
                        <option value="Apartados">Apartados</option>
                        <option value="conexiones/Objetivos2.html">Objetivos</option>
                        <option value="conexiones/Alcance 2.html">Alcance</option>
                        <option value="conexiones/Identificación de Riesgos 2.html">Identificación de Riesgos</option>
                        <option value="conexiones/Evaluación y Clasificación de Riesgos 2.html">Evaluación y
                            Clasificacion de Riesgos</option>
                        <option value="conexiones/Medidas de Prevención 2.html">Medidas de Prevención</option>
                        <option value="conexiones/Gestión de Incidentes 2.html">Gestión de Incidentes</option>
                        <option value="conexiones/Responsabilidades2.html">Responsabilidades</option>
                        <option value="conexiones/Formación y Comunicación.html">Formación y Comunicación</option>

                    </select>
                </td>
                <td align="center" style="width: 8.75%;">
                    Riesgos
                </td>
            </tr>
        </table>
        <p>
            <br />
        </p>
        <table width="100%">
            <tr>
                <td style="width: 5%;">

                </td>
                <td style="width: 60%;">
                    <h1>
                        <br />
                        <big>
                            <big>
                                Recyclon
                            </big>
                        </big>
                    </h1>
                    Compra y venta de material y mobiliario de oficina. Un plan sencillo para proteger a las personas,
                    los
                    equipos y la información de la empresa.
                    <br />
                    <br />
                    <br />
                    <strong>
                        <big>
                            <a href="conexiones/Objetivos2.html"> Conoce el plan de prevención→</a>
                        </big>
                    </strong>
                </td>
                <td align="center">
                    <img src="Imagenes/icono-escudo-cabecera.png" height="150">
                    <br />
                    <strong>
                        <big>
                            Trabajo seguro
                        </big>
                    </strong>
                    <br />
                    <br />

                    Empresa más fuerte
                </td>
                <td style="width: 5%;">

                </td>
            </tr>
        </table>

        <p>
            <br />
        </p>

        <hr />
        <p>
            <br />
        </p>
        <table align="center" width="90%" border="1" cellpadding="15" cellspacing="10">
            <tr align="center">
                <td style="width: 25%;">
                    <strong>
                        <big>
                            8
                        </big>
                    </strong>
                    <br />
                    apartados
                </td>
                <td style="width: 25%;">
                    <strong>
                        <big>
                            7
                        </big>
                    </strong>
                    <br />
                    categorías de riesgo
                </td>
                <td style="width: 25%;">
                    <strong>
                        <big>
                            23
                        </big>
                    </strong>
                    <br />
                    riesgos identificados
                </td>
                <td style="width: 25%;">
                    <strong>
                        <big>
                            5
                        </big>
                    </strong>
                    <br />
                    de nivel alto
                </td>
            </tr>
        </table>
        <p>
            <br />
        </p>
        <hr>

        <table>
            <tr>
                <td style="width: 5%;" rowspan="2">

                </td>
                <td>
                    <h3>
                        Sobre Recyclon
                    </h3>
                </td>
                <td style="width: 5%;" rowspan="2">

                </td>
            </tr>
            <tr>
                <td>
                    El plan se aplica a todo el personal y abarca las actividades habituales de la empresa:
                </td>
            </tr>
        </table>

        <p>
            <br />
        </p>

        <table align="center" width="90%" cellpadding="10">
            <tr>
                <td style="width: 3%;">
                    1.
                </td>
                <td style="width: 5%;">
                    <img src="Imagenes/emoji-uso-equipos-informaticos.png" height="40">
                </td>
                <td>
                    Uso de equipos informáticos.
                </td>
            </tr>
            <tr>
                <td style="width: 3%;">
                    2.
                </td>
                <td style="width: 5%;">
                    <img src="Imagenes/Gestión información comercial.png" height="40" />
                </td>
                <td>
                    Gestión de información comercial.
                </td>
            </tr>
            <tr>
                <td style="width: 3%;">
                    3.
                </td>
                <td>
                    <img src="Imagenes/Compra venta.png" height="40" />
                </td>
                <td>
                    Compra y venta de material y mobiliario.
                </td>
            </tr>
            <tr>
                <td style="width: 3%;">
                    4.
                </td>
                <td>
                    <img src="Imagenes/Almacenamiento traslado.png" height="40" />
                </td>
                <td>
                    Almacenamiento y traslado.
                </td>
            </tr>
        </table>

        <table width="100%">
            <tr>
                <td style="width: 5%;" rowspan="2">

                </td>
                <td>
                    <h3>
                        Apartados del plan:
                    </h3>
                </td>
                <td style="width: 5%;" rowspan="2">

                </td>
            </tr>
            <tr>
                <td>
                    Pulsa en cada tarjeta para ver el apartado completo.
                </td>
            </tr>
        </table>

        <p>
        </p>

        <table style="width: 90%;" align="center" border="1" cellpadding="30" cellspacing="10">
            <tr valign="top">
                <td style="width: 25%;">
                    <img src="Imagenes/emoji-1-objetivos.png" height="40">
                    <br />
                    <h4>
                        Objetivos
                    </h4>
                    Proteger, prevenir y mejorar la seguridad de todos.
                    <br />
                    <br />
                    <strong>
                        <a href="conexiones/Objetivos2.html">
                            Ver apartado →
                        </a>
                    </strong>
                </td>
                <td style="width: 25%;">
                    <img src="Imagenes/emoji-2-alcance.png" height="40" />
                    <br />
                    <h4>
                        Alcance
                    </h4>
                    A quién se aplica y qué actividades abarca.
                    <br />
                    <br />
                    <strong>
                        <a href="conexiones/Alcance 2.html">
                            Ver apartado →
                        </a>
                    </strong>
                </td>
                <td style="width: 25%;">
                    <img src="Imagenes/emoji-3-identificacion-riesgos.png" height="40" />
                    <br />
                    <h4>
                        Identificación de riesgos
                    </h4>
                    Riesgos ergonómicos, físicos, psicosociales, químicos, eléctricos e informáticos.
                    <br />
                    <br />
                    <strong>
                        <a href="conexiones/Identificación de Riesgos 2.html">
                            Ver apartado →
                        </a>
                    </strong>
                </td>
                <td style="width: 25%;">
                    <img src="Imagenes/emoji-4-evaluacion-riesgos.png" height="40" />
                    <br />
                    <h4>
                        Evaluación y clasificación de riesgos
                    </h4>
                    Valoración orientativa de los riesgos identificados.
                    <br />
                    <br />
                    <strong>
                        <a href="conexiones/Evaluación y Clasificación de Riesgos 2.html">
                            Ver apartado →
                        </a>
                    </strong>
                </td>
            </tr>
            <tr>
                <td style="width: 25%;">
                    <img src="Imagenes/emoji-5-medidas-prevencion.png" height="40" />
                    <br />
                    <h4>
                        Medidas de prevención
                    </h4>
                    Riesgos informáticos, laborales y seguridad en instalaciones.
                    <br />
                    <br />
                    <strong>
                        <a href="conexiones/Medidas de Prevención 2.html">Ver apartado →</a>
                    </strong>
                </td>
                <td style="width: 25%;">
                    <img src="Imagenes/emoji-6-gestion-incidentes.png" height="40" />
                    <br>
                    <h4>
                        Gestión de incidentes
                    </h4>
                    Comunicación, registro y seguimiento.
                    <br />
                    <br />
                    <strong>
                        <a href="conexiones/Gestión de Incidentes 2.html">
                            Ver apartado →
                        </a>
                    </strong>
                </td>
                <td style="width: 25%;">
                    <img src="Imagenes/emoji-7-responsabilidades.png" height="40" />
                    <br />
                    <h4>
                        Responsabilidades
                    </h4>
                    Funciones de dirección, responsables y personal.
                    <br />
                    <br />
                    <strong>
                        <a href="conexiones/Responsabilidades2.html">
                            Ver apartado →
                        </a>
                    </strong>
                </td>
                <td style="width: 25%;">
                    <img src="Imagenes/emoji-8-formacion-comunicacion.png" height="40" />
                    <br />
                    <h4>
                        Formación y Comunicacion
                    </h4>
                    Formación, difusión y normas de actuacción.
                    <br />
                    <br />
                    <strong>
                        <a href="conexiones/Formación y Comunicación.html">
                            Ver apartado →
                        </a>
                    </strong>
                </td>
            </tr>
        </table>
        <p>
            <br />
        </p>
        <table width="100%">
            <tr>
                <td style="width: 5%;" rowspan="2">

                </td>
                <td>
                    <h3>
                        Cómo funciona el Plan
                    </h3>
                </td>
                <td style="width: 5%;" rowspan="2">

                </td>
            </tr>
            <tr>
                <td>
                    Se previene, se actúa cuando falla y se aprende para que no vuelva a ocurrir.

                </td>
            </tr>
        </table>
        <p>
        </p>
        <table align="center" width="95%" cellspacing="5" cellpading="20" border="1">
            <tr align="center">
                <td>
                    <br />
                    <img src="Imagenes/emoji-1-identificar.png" height="35" />
                    <h4>
                        Identificar
                    </h4>
                    Que riesgos existen.
                </td>
                <td>
                    <br />
                    <img src="Imagenes/emoji-2-evaluar.png" height="35" />
                    <h4>
                        Evaluar
                    </h4>
                    Qué nivel tiene cada uno.
                </td>
                <td>
                    <br>
                    <img src="Imagenes/emoji-3-prevenir.png" height="35" />
                    <h4>
                        Prevenir
                    </h4>
                    Medidas y formación.
                </td>
                <td>
                    <br>
                    <img src="Imagenes/emoji-4-actuar.png" height="35" />
                    <h4>
                        Actuar
                    </h4>
                    Gestión de incidentes.
                </td>
                <td>
                    <br>
                    <img src="Imagenes/emoji-5-aprender.png" height="35" />
                    <h4>
                        Aprender
                    </h4>
                    Revisar y mejorar.
                </td>
            </tr>
        </table>
        <p>
            <br />
        </p>
        <table style="width: 100%;">
            <tr>
                <td style="width: 5%;" rowspan="2">

                </td>
                <td>
                    <h3>
                        Riesgos Prioritarios
                    </h3>
                </td>
                <td style="width: 5%;" rowspan="2">

                </td>
            </tr>
            <tr>
                <td>
                    Valoración orientativa de los riesgos de nivel alto, lo que deben atenderse en primer lugar
                </td>
            </tr>
        </table>
        <p>
        </p>
        <table align="center" width="80%" cellpadding="10" cellspacing="0" border="1">
            <tr>
                <td>
                    <strong>
                        RIESGO
                    </strong>
                </td>
                <td>
                    <strong>
                        TIPO
                    </strong>
                </td>
                <td>
                    <strong>
                        PROBABILIDAD
                    </strong>
                </td>
                <td>
                    <strong>
                        GRAVEDAD
                    </strong>
                </td>
                <td>
                    <strong>
                        NIVEL
                    </strong>
                </td>
            </tr>
            <tr>
                <td>
                    Acessos no autorizados
                </td>
                <td>
                    Informático
                </td>
                <td>
                    Media
                </td>
                <td>
                    Alta
                </td>
                <td>
                    Alto
                </td>
            </tr>
            <tr>
                <td>
                    Pérdida de información
                </td>
                <td>
                    Informático
                </td>
                <td>
                    Media
                </td>
                <td>
                    Alta
                </td>
                <td>
                    Alto
                </td>
            </tr>
            <tr>
                <td>
                    Ataques de Malware o phishing
                </td>
                <td>
                    infomático
                </td>
                <td>
                    Alta
                </td>
                <td>
                    Media
                </td>
                <td>
                    Alto
                </td>
            </tr>
            <tr>
                <td>
                    Lesiones al trasladar mobiliario
                </td>
                <td>
                    Físico
                </td>
                <td>
                    Media
                </td>
                <td>
                    Alta
                </td>
                <td>
                    Alto
                </td>
            </tr>
            <tr>
                <td>
                    Cáidas de objetos almacenados
                </td>
                <td>
                    Físicos
                </td>
                <td>
                    Media
                </td>
                <td>
                    Alta
                </td>
                <td>
                    Alto
                </td>
            </tr>
        </table>
        <p>
        </p>
        <table align="center" border="1" cellspacing="0" cellpadding="5" width="20%">
            <tr align="center">
                <td>
                    <a href="conexiones/Evaluación y Clasificación de Riesgos 2.html">
                        Ver Tabla Completa →
                    </a>
                </td>
            </tr>
        </table>
        <p>
            <br />
        </p>
        <table width="90%" align="center">
            <tr>
                <td style="width: 80%;">
                    <strong>
                        <big>
                            ¿Has detectado algún Riesgo o ha ocurrido un incidente?
                        </big>
                    </strong>
                </td>
                <td rowspan="2" align="Rigth" valign="middle">
                    <a href="conexiones/Gestión de Incidentes 2.html">
                        Ver el procedimiento →
                    </a>
                </td>
            </tr>
            <tr>
                <td>
                    <br />
                    Avisa cuanto antes a la persona responsable, se registrará y se corregirá según el procedimiento de
                    gestión de incidentes.
                </td>
            </tr>
        </table>

    </form>
</body>

</html>
```

### `Parte html/Plan De Prevencion EStructurado.html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
    <title>Recyclon </title>
    <meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
</head>

<body>
    <table border="1" width="100%" cellpadding="10">
        <tr>
            <td style="width: 80%;">
                INICIO.
            </td>
            <td>
                Info.
            </td>
            <td style="width:10%;">
                Apartados.
            </td>
        </tr>
    </table>


    <table border="0" cellpadding="30" width="100%">
        <tr align="center">
            <td colspan="2">
                <h1>Recyclon</h1>
                Compra y venta de material...
                <br />
                <br />
                <a href="conexiones/Plan.html" title="Conoce el Plan.">
                    <strong><big>Conoce el Plan -></big></strong>
                </a>

            </td>
            <td style="width: 20%;">
                <img src="Imagenes/muebles.jpg" />
            </td>
            <td align="center">
                Trabajo Seguro <br />
                Empresa mas fuerte.<br />
                <img src="Imagenes/hoja.jpg" height="100" />
            </td>
        </tr>
    </table>

    <table align="center" valign="middle" border=1 cellspacing="20" cellpadding="30" style="width: 100%;">
        <tr align="center" valign="middle">
            <td valign ="top">
                Objetivos
                <br />
                <a href="conexiones/Obetivos.html" title="Objetivos"> <img src="Imagenes/objetivos.png" />
                </a>
                <br />
                Proteger, prevenir y mejorar la seguridad de todos.
            </td>
            <td style= "width:25%">
                Alcance
                <br />
                <a href="conexiones/Alcance.html" title="Alcance"> <img src="Imagenes/Alcance.png" /></a>
                <br />
                A quién se aplica y qué actividades abarca.
            </td>
            <td style= "width:25%">
                Identificación de Riesgos.
                <br />
                <a href="conexiones/Identificación de Riesgos.html" title="Identificación de Riesgos"> <img
                        src="Imagenes/Identificación de Riesgos.png" /></a>
                <br />
                Riesgos laborales,informáticos fisícos, químicos y eléctronicos.
            </td>
            <td style= "width:25%">
                Evaluación y calificación de Riesgos.
                <br />
                <a href="conexiones/Evaluación y Clasificación de Riesgos.html"
                    title="Evaluación y Clasificación de Riesgos"> <img
                        src="Imagenes/Evaluación y clasificación de riesgos..png" /></a>
                <br />
                Valoración orientativa de los riesgos identificados.
            </td>

        </tr>
        <tr align="center" valign="middle">
            <td>
                Medidas de Prevención.
                <br />
                <a href="conexiones/Medidas de Prevención.html" title="Medidas de Prevención"> <img
                        src="Imagenes/Medidas de prevención..png" /></a>
                <br />
                Riesgos informáticos, laborales y seguridad en instalaciones.
            </td>
            <td>
                Gestión de incidentes.
                <br />
                <a href="conexiones/Gestión de Incidentes.html" title="Gestión de Incidentes"> <img
                        src="Imagenes/Gestión de incidentes.png" /></a>
                <br />
                Comunicación, Registro y seguimiento.
            </td>
            <td>
                Responsabilidades.
                <br />
                <a href="conexiones/Responsabilidades.html" title="Responsabilidades"> <img
                        src="Imagenes/Responsabilidad.png" height="70" /></a>
                <br />
                Funciones de dirección, responsables y personal.
            </td>
            <td>
                Formación y Comunicación.
                <br />
                <a href="conexiones/Formación y Comunicación.html" title="Formacion y Comunicación"> <img
                        src="Imagenes/Formación y comunicación..png" /></a>
                <br />
                Formación, difusión y normas de actuación.
            </td>

        </tr>
    </table>
    
    <table border="0" width="100%">
        <tr>
            <td align="right">
                <img src="Imagenes/Tabla.png">
            </td>
            <td>
                <strong>Evaluación de Riesgos</strong>
                <br />
                Tabla orientativa de la valoración de los Riesgos identificados.
            </td>
        </tr>
    </table>

    <table align="center" valign="middle" border="1" width=" 80%" cellpadding="10">
        <tr align="left">
            <th>
                <big>Riesgo.</big>
            </th>
            <th>
                <big>Tipo.</big>
            </th>
            <th>
                <big>Probabilidad.</big>
            </th>
            <th>
                <big>Gravedad.</big>
            </th>
            <th>
                <big>Nivel de Riesgo.</big>
            </th>
        </tr>
        <tr>
            <td>
                Accesos no autorizados.
            </td>
            <td>
                Informático.
            </td>
            <td>
                Media.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Alto.
            </td>
        </tr>
        <tr>
            <td>
                Fallos de administracion horaria(Fichaje).
            </td>
            <td>
                Organizativo.
            </td>
            <td>
                Media.
            </td>
            <td>
                Baja.
            </td>
            <td>
                Bajo.
            </td>
        </tr>

        <tr>
            <td>
                Pérdida de información.
            </td>
            <td>
                Informático.
            </td>
            <td>
                Media.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Alto.
            </td>
        </tr>

        <tr>
            <td>
                Ataques de malware o phishing.
            </td>
            <td>
                Informático.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Media.
            </td>
            <td>
                Alto.
            </td>
        </tr>

        <tr>
            <td>
                Lesiones al trasladar mobiliario.
            </td>
            <td>
                Físico.
            </td>
            <td>
                Media.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Alto.
            </td>
        </tr>

        <tr>
            <td>
                Caída de objetos almacenados.
            </td>
            <td>
                Fisico.
            </td>
            <td>
                Media.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Alto.
            </td>
        </tr>

        <tr>
            <td>
                Filtración de datos de clientes y proveedores.
            </td>
            <td>
                Informático.
            </td>
            <td>
                Baja.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Medio.
            </td>
        </tr>

        <tr>
            <td>
                Incendio por sobrecarga de regletas o fallo eléctrico.
            </td>
            <td>
                Eléctrico.
            </td>
            <td>
                Baja.
            </td>
            <td>
                Alta.
            </td>
            <td>
                Medio.
            </td>
        </tr>
        <tr>
            <td colspan="5" align="center">
                <a href="conexiones/Evaluación y Clasificación de Riesgos.html" title="Tabla de Riesgos" >
                    Ver Todos los Riesgos. </a>
            </td>
        </tr>
    </table>
</body>

</html>
```

### `Parte html/Plan De Prevencion(1).html`

```html
<?xml version="1.0" encoding="utf-8"?>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN" "http://www.w3.org/TR/xhtml1-strict.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="es">

<head>
	<title>Plan de Prevencion de Riesgos Equipo 2</title>
	<meta http-equiv="Content-Type" content="text/html;charset=utf-8" />
</head>

<body>
	<br />
	<br />
	<hr />
	<pre>
			<h1>     					  Nuestra Empresa</h1>
        </pre>
	<br />
	<h2>Recyclon</h2>
	<br />

	<h3>1. Introducción.</h3>

	<p><strong>Recyclon</strong> es una empresa dedicada a la compra y venta de material y mobiliario de oficina. Para
		desarrollar su actividad de forma segura, es necesario identificar los posibles riesgos laborales e informáticos
		que pueden afectar al personal, a los equipos y a la información de la empresa.
		<br />
		<br/>
		Este plan establece medidas de prevención y actuación para reducir los riesgos y proteger los recursos de la
		empresa, garantizando un entorno de trabajo seguro.
	</p>

	<h3>2. Objetivos.</h3>
	<p>Los principales objetivos de este plan son:</p>
	<ul>
		<li>Proteger la salud y la seguridad del personal.</li>
		<li>Prevenir accidentes y enfermedades relacionadas con el trabajo.</li>
		<li>Proteger los equipos informáticos y la información de la empresa.</li>
		<li>Establecer procedimientos básicos de actuación ante emergencias.</li>
		<li>Fomentar hábitos de trabajo seguros.</li>
		<li>Revisar y mejorar las medidas de prevención cuando sea necesario.</li>
	</ul>

	<h3>3. Alcance.</h3>

	<p>Este plan se aplica al personal de Recyclon y abarca el uso de equipos informáticos, la gestión de información
		comercial y las actividades relacionadas con la compra, venta, almacenamiento y traslado de material y
		mobiliario de oficina, cuando corresponda.
		<br />
		También contempla los riesgos relacionados con las instalaciones, los equipos de trabajo y la protección de los
		datos de clientes y proveedores.
	</p>

	<h3>4. Identificar Riesgos.</h3>


	<h4>4.1 Riesgos informaticos.</h4>

	<ul>
		<li>Los principales Riesgos informaticos que pueden afectar a <strong>Recyclon</strong> son:
			<br />
			<br />
			<ul>
				<li><Strong>Fallos técnicos</Strong>: Averías a ordenadores, impresoras o en la conexión a internet.
				</li>
				<li><Strong>Virus y programas maliciosos</Strong>: Infecciones provocadas por archivos o enlaces
					peligrosos.</li>
				<li><Strong>Suplantación de Identidad</Strong>: Correos Electrónicos fraudulentos intentando obtener
					información confidencial. </li>
				<li><Strong>Accesos no Autorizados</Strong>: Acceso al sistema o Base de Datos de personas sin
					autorización.</li>
				<li><Strong>Pérdida de Información</Strong>: Eliminación accidental o pérdida de documentos comerciales,
					datos del cliente o registro de ventas. </li>
			</ul>
		</li>
	</ul>
	<h4>4.2 Riesgos Laborales.</h4>
	<ul>
		<li>Los Riesgos Laborales más relevantes son:
			<br />
			<br />
			<ul>
				<li><Strong>Posturas Inadecuadas</Strong>: Molestias musculares por permanecer mucho tiempo sentado o
					trabajar en una posición incorrecta.</li>
				<li><Strong>Fatiga Visual</Strong>: Cansancio de los ojos por utilizar pantallas durante periodos
					prolongados.</li>
				<li><Strong>Estrés Laboral</Strong>: Presión provocada por la carga de trabajo o por una mala
					organización de las tareas.</li>
				<li><Strong>Caídas y Golpes</Strong>: Tropiezos por objetos, cables o materiales colocados en zonas de
					paso.</li>
				<li><Strong>Lesiones al Manipular Mobiliario</Strong>: Posibles sobreesfuerzo al levantar o transladar
					mesas, sillas y otros objetos pesados.</li>
			</ul>
		</li>
	</ul>

	<h3>5. Evaluación y Calificación de Riesgos.</h3>

	<p>La siguiente tabla presenta una valoración orientada a los riesgos identificados.La Calificación definitiva
		deberá realizarse mediante una evaluación adaptada a las condiciones reales de trabajo.
	</p>

	<table border="3" >
		<tr>
			<th>Riesgo.</th>
			<th>Probabilidad.</th>
			<th>Tipo.</th>
			<th>Nivel de Riesgo.</th>
		</tr>
		<tr>
			<td>Fallos de Red o Equipos.</td>
			<td>Media.</td>
			<td>Informático.</td>
			<td>Alto.</td>
		</tr>
		<tr>
			<td>Virus y correos fraudulentos.</td>
			<td>Alta.</td>
			<td>Informático.</td>
			<td>Alto.</td>
		</tr>
		<tr>
			<td>Accesos no Autorizados.</td>
			<td>Media.</td>
			<td>Informático.</td>
			<td>Muy Alto.</td>
		</tr>
		<tr>
			<td>Perdida de Información.</td>
			<td>Media.</td>
			<td>Informático.</td>
			<td>Alto.</td>
		</tr>
		<tr>
			<td>Postura Inadecuada.</td>
			<td>Alta.</td>
			<td>Laboral.</td>
			<td>Medio.</td>
		</tr>
		<tr>
			<td>Fatiga Visual.</td>
			<td>Alta.</td>
			<td>Laboral.</td>
			<td>Bajo.</td>
		</tr>
		<tr>
			<td>Estrés Laboral.</td>
			<td>Media.</td>
			<td>Laboral.</td>
			<td>Medio.</td>
		</tr>
		<tr>
			<td>Caídas o Tropiezos.</td>
			<td>Media.</td>
			<td>Laboral.</td>
			<td>Alto.</td>
		</tr>
		<tr>
			<td>Lesiones al transladar mobiliario.</td>
			<td>Media.</td>
			<td>Laboral.</td>
			<td>Alto.</td>
		</tr>
	</table>

	<h3>6. Medidas de Prevención.</h3>

	<h4>6.1 Prevención de Riesgos Informáticos.</h4>
	<ul>
		<li>Para reducir los Riesgos informáticos, se aplicarán las siguientes medidas:
			<br />
			<br />
			<ul>
				<li>Mantener actualizados los sistemas operativos y los programas.</li>
				<li>Utilizar herramientas de seguridad adecuadas, como antivirus y cortafuegos.</li>
				<li>Crear contraseñas seguras y activar la autenticación en dos pasos cuando sea posible.</li>
				<li>Realizar copias de seguridad de manera periódicas de la información importante.</li>
				<li>Evitar abrir enlaces y archivos adjuntos de procedencia sospechosa.</li>
				<li>Limitar el acceso a los datos según las necesidades de cada quien.</li>
				<li>Proteger los equipos frente a accesos no autorizados.</li>
				<li>Comprobar periódicamente que las copias de seguridad funcionan correctamente.</li>
			</ul>
		</li>
	</ul>
	<h4>6.2 Prevención de Riesgos Laborales.</h4>
	<ul>
		<li>Para proteger la salud del perosnal, se adoptarán las siguientes medidas:
			<br />
			<br />
			<ul>
				<li>Utilzar sillas y mesas adecuadas para trabajar en ordenadores.</li>
				<li>Mantener una postura correcta durante el trabajo.</li>
				<li>Realizar pausas periódicas para reducir la fatiga visual y muscular.</li>
				<li>Ajustar la iluminación y la posición de las pantallas.</li>
				<li>Organizar las tareas para evitar cargas de trabajo excesivas.</li>
				<li>Mantener los pasillos y las zonas de paso libres de obstáculos</li>
				<li>Utilizar técnicas seguras y ayudas adecuadas para movilizar mobiliario pesado.</li>
				<li>Solicitar ayuda cuando un objeto no pueda ser transladado de manera segura.</li>
			</ul>
		</li>
	</ul>

	<h4>6.3 Seguridad Fisica de las Instalaciones.</h4>

	<ul>
		<li>Las instalaciones deberán mantenerse en condiciones seguras mediante las siguientes medidas:
			<br />
			<br />
			<ul>
				<li>Evitar el acceso de personal no autorizado a equipos y documentos confidenciales.</li>
				<li>Mantener despejadas las salidas y las vías de evacuación.</li>
				<li>Comprobar que los medios de emergencia estén disponibles y sean adecuados.</li>
				<li>Guardar los materiales de forma ordenada para evitar caídas y golpes.</li>
				<li>Revisar periódicamente el estado de los equipos y las instalaciones.</li>
			</ul>
		</li>
	</ul>

	<h3>7. Plan de Emergencia y autoProtección.</h3>

	<h4>7.1 Emergencias informáticas.</h4>
	<ul>
		<li>Ante un incidente informático, como una infección por malware o una pérdida de información, se deberán
			seguir estos pasos:
			<br />
			<br />
			<ol>
				<li>Comunicar el incidente a la persona responsable.</li>
				<li>Desconectar de la red el equipo afectado, en caso de ser necesario y pueda realizarse de manera
					segura.</li>
				<li>Identifica el origen del problema y aplicar las medidas correctivas.</li>
				<li>Recuperar la información mediante copias de seguridad fiables, cuando sea seguro hacerlo.</li>
				<li>Revisar lo ocurrido para evitar que vuelva a suceder.</li>
			</ol>
		</li>
	</ul>
	<h4>7.2 Emergencias Laborales.</h4>
	<ul>
		<li>En caso de incendio, accidente u otra emergencia en las instalaciones se deberán seguir las siguientes
			indicaciones:</li>
		<br />
		<ol>
			<li>Avisar a las personas presentes y comunicar la emergencia.</li>
			<li>Seguir las instrucciones de evacuación y utilizar las salidas señalizadas.</li>
			<li>Acudir al punto de evacuación establecido.</li>
			<li>Llamar a los servicios de emergencia cuando sea necesario.</li>
			<li>No regresar al edificio hasta que se autorice.</li>
			<li>Aplicar primeros auxilios únicamente cuando se tengan los conocimientos necesarios.</li>
		</ol>
		<br />
		</li>
	</ul>

	<p>El personal deberá conocer las vías de evacuación y las normas basicas de actuación ante emergencias.</p>

	<h3>8. Gestión de Incidentes.</h3>

	<p>Todos los incidentes relevantes, tanto informáticos como laborales, deberán comunicarse y registrarse.</p>
	<ul>
		<li>El Procedimiento sera el siguiente:
			<br />
			<br />
			<ol>
				<li><Strong>Comunicación</Strong>: Informar de lo ocurrido a la persona responsable.</li>
				<li><Strong>Resgistro</Strong>: Anotar la fecha, el tipo de incidente y sus consecuencias</li>
				<li><Strong>Análisis</Strong>: Investigar las posibles causas.</li>
				<li><Strong>Corrección</Strong>: Aplicar las medidas necesarias para resolver el problema.</li>
				<li><Strong>Seguimiento</Strong>: Comprobar que la solución ha funcionado y que se han reducido las
					posibilidades de repetición.</li>
			</ol>
		</li>
	</ul>
	<br />
	<h3>9. Responsabilidades.</h3>
	<ul>
		<li>Para Garantizar el cumplimiento del plan, se establecerán las siguientes responsabilidades:
			<br />
			<br />
			<ol>
				<li><Strong>Dirección de la Empresa:</Strong>: Aprobar el plan, facilitar los recursos necesarios y
					supervisar el cumplimiento de las medidas.</li>
				<li><Strong>Responsable de equipos e información</Strong>: Supervisar el mantenimiento de los equipos
					informaticos, las actualizaciones, las copias de seguridad y la gestión de incidencias informáticas.
				</li>
				<li><Strong>Responsable de prevención</Strong>: Promover el cumplimiento de las medidas de seguridad
					laboral, detectar posibles riesgos y comunicar las situaciones peligrosas.</li>
				<li><Strong>Personal de la Empresa</Strong>: Cumplir las normas de seguridad, utilizar correctamente los
					equipos y comunicar cualquier riesgo o incidente.</li>
			</ol>
		</li>
	</ul>
	<p>Estas funciones podrán asignarse según la organización real de <Strong>Recyclon</Strong>. Una misma persona podrá
		asumir varias responsabilidades cuando corresponda, sin sustituir las obligaciones legales que resulten
		aplicables.</p>

	<h3>10. Formación y Comunicación.</h3>

	<p>El personal deberá recibir información adecuada sobre los riesgos de su puesto y las medidas de prevención
		correspondiente.</p>

	<ul>
		<li>La formación y comunicación incluiran:
			<br />
			<br />
			<ol>
				<li>Uso seguro de los equipos informáticos.</li>
				<li>Identificación de correos fraudulentos y otras amenazas digitales.</li>
				<li>Protección de contraseñas y datos personales.</li>
				<li>Prevención de caídas, golpes y sobreesfuerzos.</li>
				<li>Ergonomía y hábitos saludables durante el trabajo.</li>
				<li>Procedimientos de emergencia y evacuación.</li>
			</ol>
		</li>
	</ul>

	<p>Las normas y los cambios importantes se comunicarán mediante reuniones, correos electrónicos o documentos
		internos.</p>

	<h3>11. Seguimiento y Mejora Continua.</h3>

	<p>El Plan se revisara periódicamente para comprobar si las medidas de prevención son eficientes.</p>

	<ul>
		<li>El seguimiento incluirá:
			<br />
			<br />
			<ol>
				<li>Comprobar que los equipos y programas informáticos están actualizados.</li>
				<li>Revisar las copias de seguridad y las medidas de protección de datos.</li>
				<li>Comprobar el orden y la seguridad de las zonas de trabajo.</li>
				<li>Analizar los accidentes, incidentes y zonas de riesgo.</li>
				<li>Proponer mejoras cuando se detecten problemas.</li>
				<li>Actualizar el plan cuando cambien las actividades, los equipos o las condiciones de trabajo.</li>
			</ol>
		</li>
	</ul>

	<p>También se realizará una revisión después de incidentes importantes para evitar que se repitan.</p>

	<h3>12. Cumplimiento Legal.</h3>

	<p><Strong>Recyclon</Strong> deberá cumplir la normativa que resulte aplicable a su actividad, especialmente en
		materia de prevención de riesgo laborales y protección de datos personales.</p>

	<ul>
		<li>Entre otras Obligaciones, deberá tener en cuenta:
			<br />
			<br />
			<ol>
				<li>La Ley 31/1995, de Prevencion de Riesgos Laborales.</li>
				<li>El Reglamento General de Protección de Datos (RGPD).</li>
				<li>La Ley Organica 3/2018, de Protección de Datos Personales y Garantia de los Derechos Digitales.</li>
			</ol>
		</li>
	</ul>

	<p>La empresa deberá aplicar las obligaciones correspondientes a sus circunstancias reales y garantizar un
		tratamiento adecuado de la información de clientes, proveedores y personal.</p>

	<h3>13. Conclusión.</h3>

	<p>
		El Plan de Prevencion de Riesgos y Seguridad de <Strong>Recyclon</Strong> permite identificar los pricipales
		riesgos laborales e informáticos relacionados con su actividad y establecer medidas para prevenirlo.
		<br />
		Su aplicación contribuye a proteger la salud del personal, reducir los accidentes, mantener los equipos en buen
		estado y garantizar la seguridad de la información.
		<br />
		Para que sea eficaz, será necesario que las personas implicadas conozcan sus responsabilidades, cumplan las
		medidas establecidas y colaboren en la mejora continua de la seguridad de la empresa.
	</p>
	<hr/>
</body>

</html>
```

