# 🍅 Pomodoro Timer

Un temporizador Pomodoro simple y sin dependencias, hecho con HTML, CSS y JavaScript puro.

## Características

- Ciclos de trabajo (25 min), descanso corto (5 min) y descanso largo (15 min).
- Cambio automático de modo: tras 4 sesiones de trabajo se activa el descanso largo.
- Anillo de progreso animado y contador de sesiones completadas, guardado en `localStorage`.
- Lista de tareas con marcado de completadas, persistida en `localStorage`.
- Aviso sonoro (Web Audio API) al finalizar cada sesión.

## Uso

Abre `index.html` en tu navegador, no requiere instalación ni build.

```bash
# Opción rápida: servidor estático local
npx serve pomodoro-timer
```

## Estructura

| Archivo      | Descripción                                  |
|--------------|-----------------------------------------------|
| `index.html` | Estructura de la interfaz                     |
| `style.css`  | Estilos y temas por modo (trabajo/descansos)  |
| `script.js`  | Lógica del temporizador y de las tareas       |
