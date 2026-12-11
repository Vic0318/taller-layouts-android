# Taller práctico de layouts en Android Studio

**Asignatura:** Plataformas Móviles

## Objetivo

Aplicar cinco tipos de layouts de Android para organizar contenido en filas y columnas, posicionar vistas mediante referencias, definir restricciones, superponer elementos y construir una cuadrícula.

El proyecto parte de la aplicación realizada en clase. El menú está construido con Jetpack Compose y abre cinco pantallas implementadas con vistas XML. Para ejecutar la aplicación, abre la raíz del repositorio en Android Studio, sincroniza Gradle y ejecuta el módulo `app` en un emulador.

## Actividades y evidencias

### 1. LinearLayout · Tarjeta de perfil

La foto, el nombre y la carrera se apilan en una columna. Una fila contiene los botones **Seguir**, **Mensaje** y **Compartir**. En el emulador se probó temporalmente la fila inicial con solo **Seguir** y **Mensaje**, ambos con peso `1`. Midieron 466 y 467 px de ancho, con un píxel de diferencia por el reparto del espacio. En la versión final, los pesos `1–2–1` hacen que **Mensaje** reciba el doble de espacio que cada uno de los otros botones. La biografía se limita a tres líneas con `android:maxLines="3"`.

<img src="docs/capturas/01-perfil-victor-mendoza.png" alt="Tarjeta de perfil de Victor Mendoza con tres botones y biografía" width="270">

### 2. RelativeLayout · Tarjeta de noticia

La imagen queda a la izquierda. El título, la fecha y el autor se organizan a su derecha, y **Leer más** se alinea con el borde inferior de la imagen. El ID de la imagen permite que los demás elementos la usen como referencia. Si se elimina su declaración y permanecen referencias como `@id/imgNoticia`, el compilador no podrá resolver ese recurso.

<img src="docs/capturas/02-noticia.png" alt="Tarjeta con imagen, título, fecha, autor y botón Leer más" width="270">

### 3. ConstraintLayout · Inicio de sesión

Se agregó la casilla **Recordarme** entre la contraseña y los botones. Una guía vertical al 50 % divide el espacio entre **Ingresar** y **Cancelar**. Se comprobó que **Cancelar** regresa al menú. El formulario está dentro de un contenedor desplazable. Con la rotación automática activa, el formulario se adaptó al modo horizontal. Los dos campos, **Recordarme**, los botones y el texto de registro quedaron visibles juntos. **Ingresar** y **Cancelar** permanecieron en la misma fila.

Al quitar temporalmente la restricción horizontal del extremo final del texto de registro (`layout_constraintEnd_toEndOf`), el texto pasó del centro al margen izquierdo y conservó su altura. La restricción inicial siguió activa. Al restaurar la otra restricción, el texto volvió a quedar centrado.

<img src="docs/capturas/03-inicio-sesion.png" alt="Formulario de inicio de sesión con Recordarme y dos botones alineados" width="270">

### 4. FrameLayout · Notificaciones y banner

El contador se superpone al ícono en la esquina inferior derecha con `layout_gravity="bottom|end"`. A igual elevación, una vista declarada más tarde se dibuja encima de las anteriores. Al invertir el orden en el XML, el ícono quedó al frente y cubrió parcialmente la insignia. Al restaurar el orden original, el contador volvió a verse completo. El banner usa el mismo principio para centrar texto sobre una imagen.

<img src="docs/capturas/04-notificaciones.png" alt="Ícono con contador en la esquina inferior derecha y banner con texto centrado" width="270">

### 5. GridLayout · Teclado de calculadora

El teclado se distribuye en cuatro columnas. Las teclas **0** e **=** abarcan dos columnas cada una. Arriba hay un visor de `40sp` alineado a la derecha. La actividad implementa el diseño del teclado y el visor.

<img src="docs/capturas/05-calculadora.png" alt="Teclado de calculadora con visor y tecla igual de dos columnas" width="270">

## Preguntas de verificación

1. **¿Qué ventaja ofrece ConstraintLayout frente a anidar varios LinearLayout?** Permite relacionar las vistas en un mismo contenedor para lograr alineaciones y posiciones complejas con una jerarquía más plana.
2. **¿Para qué sirve usar 0dp junto con layout_weight?** En el eje que organiza un `LinearLayout`, `0dp` hace que el tamaño inicial sea cero y que el espacio disponible se reparta según los pesos de las vistas.
3. **¿Cuál es la diferencia entre gravity y layout_gravity?** `gravity` alinea el contenido dentro de una vista o los hijos dentro de un contenedor que admita ese atributo. `layout_gravity` indica cómo colocar la vista dentro de su padre, cuando el padre lo admite.
4. **¿Por qué se recomienda usar dp para medidas y sp para texto?** `dp` mantiene tamaños visuales coherentes entre distintas densidades de pantalla. `sp` también tiene en cuenta la preferencia de tamaño de texto del usuario.
5. **¿Qué problema genera anidar demasiados layouts y cómo se puede evitar?** Una jerarquía profunda dificulta el mantenimiento y puede aumentar el trabajo de medición y posicionamiento. Se puede reducir eliminando contenedores innecesarios o usando restricciones para relacionar varias vistas dentro del mismo nivel.

## Conclusiones y recomendaciones

Los pesos permitieron distribuir el espacio en el perfil, mientras que las referencias y restricciones controlaron la posición de los elementos en la noticia y el formulario. Para superponer contenido se utilizó `FrameLayout` y para organizar teclas por filas y columnas se utilizó `GridLayout`.

Conviene probar las pantallas con distintas orientaciones, tamaños de pantalla y tamaños de texto. En formularios, también se recomienda comprobar que los campos y botones sigan accesibles con el teclado visible.
