# Integración del proyecto con la práctica API REST UTEQ

El proyecto fue adaptado para seguir el flujo del PDF: `journals.php` → `issues.php?j_id=` → `pubs.php?i_id=` en `https://revistas.uteq.edu.ec/ws/`.

## Cambios principales
- Se retiró el consumo de tablas Supabase y se incorporó Volley para peticiones GET JSON.
- Se añadieron los modelos Revista, Issue y Publicacion y sus adaptadores RecyclerView.
- Se añadieron las tres pantallas y la navegación mediante los identificadores recibidos desde el JSON.
- Se incorporaron Glide para portadas, visor HTML y descarga PDF controlada.
- Se conservaron el nombre de la aplicación y la estructura general del proyecto original.

## Abrir y probar
1. Descomprime el ZIP y abre la carpeta `AppInformacionUTEQ-supabase` desde Android Studio.
2. Espera la sincronización de Gradle.
3. Ejecuta en un emulador o teléfono con Internet.
4. Comprueba las tres pantallas y los botones PDF/HTML.

## Correcciones aplicadas
- Se corrigieron los paquetes Kotlin de los tres adaptadores para que coincidan con sus imports (`...adapter`).
- Se activó el plugin Kotlin Android en el módulo `app`.
- Se agregó la importación de `R` en `Pantalla.kt`.
- Se ubicó `Enlaces.kt` en la ruta correspondiente a su paquete raíz.
- Se retiró la fijación automática a JDK 25 para permitir que Gradle use el JDK configurado en Android Studio (se recomienda JDK 21).

## Importante
La integración está basada en los endpoints y campos descritos por la práctica. No se pudo verificar desde este entorno la disponibilidad real del servicio, el contenido actual de los JSON ni compilar en Android Studio. Si la API devuelve campos distintos o el servidor no responde, habrá que ajustar el mapeo o revisar el servicio. La conversión de `/article/view/` a `/article/download/` indicada en la práctica también debe probarse con documentos reales.
