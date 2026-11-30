# Gestor de inventario

Proyecto Java con Maven que calcula precios con descuento, comprueba la disponibilidad de stock y genera códigos de lote.

Versión: `1.0-SNAPSHOT`.

## Cambios de esta versión

- Rechazo de precios negativos, valores no finitos y descuentos fuera del rango de 0 a 100%.
- Aceptación de stock exactamente igual a la cantidad solicitada.
- Rechazo de números de lote menores o iguales a cero cuando la categoría es válida.
- Conversión de categorías a mayúsculas mediante `Locale.ROOT`, independiente del idioma del equipo.
- Incorporación de 12 pruebas unitarias con JUnit 5.
- Documentación Javadoc de la clase y sus métodos públicos, con HTML generado en `docs/`.

## Reglas de negocio

El descuento general se aplica al precio y, para clientes frecuentes, se aplica un 5% adicional sobre el subtotal resultante. Los descuentos de 0% y 100% son válidos. El resultado no incluye redondeo monetario.

El stock es suficiente cuando es mayor o igual a una cantidad solicitada positiva. Un stock negativo o una cantidad solicitada menor o igual a cero producen `false`. Estas operaciones no modifican las existencias.

Una categoría nula, vacía o en blanco devuelve `null` antes de validar el número de lote. Para categorías válidas, el número debe ser positivo. El código recorta la categoría mediante `String.trim()`, la convierte a mayúsculas y añade el número separado por un guion.

## Requisitos

- JDK 11 o posterior. La validación local se realiza con JDK 17.
- Apache Maven.

Java 8 no es compatible con la configuración del proyecto.

## Estructura

```text
├── pom.xml
├── .gitignore
├── README.md
├── src/
│   ├── main/java/GestorInventario.java
│   └── test/java/GestorInventarioTest.java
└── docs/
    └── index.html
```

Maven genera los archivos de compilación y los reportes de pruebas en `target/`, excluido mediante `.gitignore`.

## Ejecutar las pruebas

Desde la raíz del proyecto, en PowerShell:

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.14.7-hotspot"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"

mvn clean test
```

Si el JDK está instalado en otra ubicación, ajusta `JAVA_HOME`.
Se hizo un total de 12 pruebas
De precios fueron 5: Cliente frecuente; descuentos de 0%, 100%, negativo y mayor a 100%. |
De Stock fueron 2: Stock insuficiente y exactamente igual a la cantidad solicitada. |
De Lotes fueron 5: Formato normal, categoría nula, categoría vacía, número cero y negativo. |

Las pruebas siguen la estructura AAA (Arrange, Act, Assert) y los principios FIRST. Utilizan `assertEquals`, `assertTrue`, `assertFalse`, `assertNull` y `assertThrows`, sin condicionales ni ciclos en los métodos de prueba.

El resultado esperado es **12 pruebas, 0 fallos y 0 errores**, con `BUILD SUCCESS`.

## Consultar y regenerar Javadoc

La documentación HTML comienza en [docs/index.html](docs/index.html). Para consultarla, abre ese archivo en un navegador.

Para regenerarla desde la raíz del proyecto, configura el JDK como se indica arriba y ejecuta:

```powershell
& "$env:JAVA_HOME\bin\javadoc.exe" -locale es -d docs -encoding UTF-8 -docencoding UTF-8 -charset UTF-8 -author -version -notimestamp -Xdoclint:all -Werror src/main/java/GestorInventario.java
```