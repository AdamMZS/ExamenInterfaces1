## `AGENTS.md`

```markdown
ayuda para examen agents.md
# AGENTS.md — Clínica Huellas

Guía rápida de trabajo para agentes (como OpenCode) al editar este repositorio JavaFX.

## Contexto y arquitectura

- Proyecto JavaFX + FXML + CSS con almacenamiento **exclusivamente en memoria** (`MascotaMemoriaDAO`), sin base de datos ni persistencia en disco.
- Tres vistas principales:
  - `mascotas-view.fxml` (`MascotasController`): listado, filtro de búsqueda, botón **Ficha** y menú de tres puntos (`⋮`) con **Añadir**.
  - `alta-mascota-view.fxml` (`AltaMascotaController`): formulario de alta con validación y guardado en `MascotaMemoriaDAO`.
  - `ficha-view.fxml` (`FichaController`): detalle de la mascota seleccionada y vuelta al listado.
- Navegación centralizada en `ClinicaNavigator`.

## Reglas de estilo y código

- Mantener los colores `#2E7D6B` (verde) y `#F28C28` (naranja), junto con blancos/grises y la escala tipográfica (`22pt`, `16pt`, `14pt`) definida en `estilos.css`.
- Conservar en las tres vistas la identidad de **Clínica Huellas**, el logo y el nombre del alumno con buen contraste.
- Alinear siempre los `fx:id` y `onAction` de cada `.fxml` con los campos y métodos `@FXML` del controlador correspondiente, y mantener `module-info.java` sincronizado con los paquetes reales (`exports` y `opens` a `javafx.fxml` / `javafx.base`).
- No incluir módulos JavaFX innecesarios (como `javafx.web`) si no se utilizan en el proyecto.

## Flujo de cambios y Git

- Trabajar de forma incremental y atómica: un cambio lógico por commit, sin mezclar tareas no relacionadas.
- Usar mensajes descriptivos y, cuando corresponda a una historia de usuario, indicar número y título (por ejemplo, `H3 Baja de mascota`).
- Tras modificar código, FXML o CSS, recompilar el proyecto y verificar el arranque desde `Launcher`.