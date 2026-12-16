# Memories

Aplicación Android desarrollada como parte de la evaluación técnica PRT-170. Este README documenta el primer ejercicio: captura, organización y consulta de fotografias con nombre y descripción.


## Tecnologias

- Kotlin.
- Android Views y layouts XML.
- CameraX 1.7.0 para la vista previa y captura de imágenes.
- SQLite mediante `SQLiteOpenHelper`.
- Android Emulator para ejecución y validación.

## Funcionalidades implementadas

1. **Inicio:** pantalla de inicio que presenta las 2 funcionalidades principales, tomar fotos y ver el listado de fotos guardadas.
2. **Cámara:** solicita el permiso de cámara en tiempo de ejecución y muestra una vista previa en vivo con CameraX.
3. **Captura:** al aceptar, CameraX guarda una imagen temporal en la caché privada de la app.
4. **Revisión:** permite revisar la captura antes de continuar o cancelarla.
5. **Formulario:** muestra la imagen y permite escribir el nombre y la descripción. Ambos campos son obligatorios.
6. **Guardado:** al confirmar, copia la imagen desde la caché al almacenamiento privado permanente de la app (`files/photos`) e inserta sus metadatos y ruta en SQLite.
7. **Galería:** consulta las filas de SQLite, muestra los nombres guardados y permite seleccionar un elemento.
8. **Detalle:** presenta la imagen guardada, su nombre y su descripción.

## Desarrollo paso a paso

1. **Preparar el entorno:** instalar Android Studio, Android SDK, Platform-Tools, Emulator y una imagen de Android; crear el proyecto Kotlin y verificar que abre en el emulador.
2. **Diseñar la portada:** sustituir la pantalla inicial por una portada de Memories, definir la paleta lavanda/violeta y aplicar una fuente caligráfica al nombre de marca.
3. **Preparar CameraX:** añadir CameraX al módulo `app` y declarar el permiso `CAMERA` en el manifiesto.
4. **Mostrar la cámara:** crear `CameraActivity` con `PreviewView`, solicitar permiso en tiempo de ejecución y conectar el preview al ciclo de vida de la actividad.
5. **Capturar y revisar:** usar `ImageCapture`, guardar la toma temporalmente en caché y pasar su ruta a `PhotoPreviewActivity`.
6. **Completar el formulario:** permitir nombre y descripción; validar que ambos tengan contenido antes de guardar.
7. **Guardar la foto:** copiar la imagen a `files/photos` y guardar los metadatos y ruta mediante `PhotoDatabaseHelper`.
8. **Consultar la galería:** ejecutar una consulta ordenada a SQLite, representar los resultados como tarjetas lavanda y abrir el detalle al tocar un nombre.
9. **Mostrar el detalle:** consultar la fila por `id`, cargar la imagen desde su ruta y mostrar nombre y descripción con el marco decorativo transparente.
10. **Comprobar la base:** verificar `memories.db` en Device Explorer/Database Inspector y consultar sus filas con SQL.

Cancelar en la revisión del formulario devuelve al inicio. Cancelar la captura descarta el recorrido actual y vuelve al inicio.

## Decisiones de diseño y almacenamiento

- Se eligió una interfaz moderna y minimalista, con fondo lavanda claro (`#F6F3FF`), superficies blancas, tarjetas redondeadas y violeta como color de principal.
- Las filas de la galería usan tarjetas lavanda redondeadas para distinguir cada foto y sugerir que se pueden tocar.
- El marco botánico violeta es una imagen PNG transparente superpuesta a la fotografía en la vista de detalle. La foto original permanece intacta.
- Se usa CameraX en vez de utilizar otra aplicación externa.
- La foto se captura primero en caché para permitir revisar o cancelar. Solo al guardar se copia en la base de datos.
- SQLite guarda el identificador, nombre, descripción y ruta del archivo. Los bytes de la foto se guardan como archivo, no dentro de la base de datos.
- `SQLiteOpenHelper` se usa directamente porque cumple el requisito SQLite sin dependencias adicionales.
- No se solicita permiso de almacenamiento compartido: las imágenes se guardan en el espacio privado de la app.

## Esquema de base de datos

Base de datos: `memories.db`

Tabla: `photos`

| Columna | Tipo | Uso |
| --- | --- | --- |
| `_id` | `INTEGER PRIMARY KEY AUTOINCREMENT` | Identificador de la foto |
| `name` | `TEXT NOT NULL` | Nombre de la foto |
| `description` | `TEXT NOT NULL` | Descripción ingresada por el usuario |
| `image_path` | `TEXT NOT NULL` | Ruta de la imagen en almacenamiento privado |

La base vive dentro del ecosistema de la aplicación. En el emulador se puede consultar con Android Studio Database Inspector. Para consultar una copia usando `sqlite3`, se exporta `memories.db` desde Device Explorer y se ejecuta, por ejemplo:

```sql
SELECT _id, name, description, image_path
FROM photos;
```


## Validación manual realizada

- La app compila y se abre en el emulador.
- La vista previa de CameraX inicia después de conceder el permiso.
- La captura puede revisarse y cancelarse.
- El formulario valida nombre y descripción.
- Al guardar, se muestra confirmación y la fila queda en `memories.db`.
- La galería carga el nombre de las fotos guardadas y el detalle muestra la foto y sus datos.


