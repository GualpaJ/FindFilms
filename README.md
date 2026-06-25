# 🎬 FindFilms App – Android Kotlin

**Descripción:**  
Aplicación nativa de Android desarrollada en Kotlin para buscar y explorar películas, consumiendo la API pública de OMDb. Permite buscar películas por título, ver una lista de resultados y acceder a una pantalla de detalle con información completa, incluyendo póster, año, duración, reparto, calificaciones y más.

El proyecto ha evolucionado desde una versión básica con listado y detalle, hasta incluir un sistema de búsqueda en tiempo real con debounce, manejo de estados de carga, arquitectura MVVM con `ListAdapter` + DiffUtil, y una interfaz moderna con Material Design.

---

## 📌 Funcionalidades

### 🔹 v1.0
- Lista de películas usando **RecyclerView** con grid de 2 columnas
- Consumo de **API REST de OMDb** con Retrofit
- Pantalla de detalle con información básica (Título, Año, Póster)
- Búsqueda por título usando EditText + Enter
- Arquitectura con Coroutines para operaciones asíncronas

### 🔹 v2.0
- ✨ **Diseño moderno** con Material Design Components
- 🔍 **Búsqueda en tiempo real** con debounce (500ms)
- 🎨 **StaggeredGridLayoutManager** para un grid más dinámico
- ⭐ **Calificación de IMDb** en lista y detalle
- 📱 **Toolbar personalizada** con logo
- 🎬 **Información completa en detalle**: Director, Reparto, Guionista, Duración, Género, País, Idioma, Premios, Taquilla
- 🏷️ **Badge de tipo** (Movie, Series, etc.)
- 📊 **Ratings adicionales** (Rotten Tomatoes, Metacritic)
- ⏳ **ProgressBar** y manejo de estados de carga
- 🎨 **Transiciones y animaciones** entre Activities

### 🔹 v2.1 (Planificado)
- 🌙 Modo oscuro
- ❤️ Sistema de favoritos con Room
- 🔔 Notificaciones de estrenos
- 📱 Compartir película con Intent.ACTION_SEND

---

## 🛠 Tecnologías utilizadas

- **Kotlin**
- **Android Studio**
- **Retrofit** (Consumo de API REST)
- **Coroutines** (Operaciones asíncronas)
- **RecyclerView** + **ListAdapter** + **DiffUtil**
- **StaggeredGridLayoutManager** (Grid dinámico)
- **Material Design Components** (Toolbar, CardView, Chip, ProgressIndicator)
- **Picasso** (Carga de imágenes)
- **ViewBinding**
- **ConstraintLayout**

---

## 📷 Capturas de pantalla

### 🟣 Pantalla Principal – Búsqueda y listado
<p align="center">
  <img src="screenshots/main_list.png" width="250">
  <img src="screenshots/search.png" width="250">
</p>

### 🔵 Pantalla de Detalle – Información completa
<p align="center">
  <img src="screenshots/detail_top.png" width="250">
  <img src="screenshots/detail_info.png" width="250">
</p>

---

## 📌 Estado del proyecto

| Versión | Estado | Funcionalidades |
|---------|--------|-----------------|
| v1.0 | ✅ Completado | Listado + Detalle básico + Retrofit |
| v2.0 | ✅ Completado | Búsqueda en tiempo real + UI moderna + Info completa |
| v2.1 | 🚧 Planificado | Favoritos + Modo oscuro + Notificaciones |

---

## 🎯 Lo que aprendí

- Consumo de **API REST** con **Retrofit** y manejo de respuestas asíncronas
- Implementación de **búsqueda en tiempo real** con debounce para optimizar llamadas
- Uso de **ListAdapter** con **DiffUtil** para actualizaciones eficientes del RecyclerView
- **StaggeredGridLayoutManager** para un grid visualmente atractivo
- Manejo de **estados de carga y errores** en la UI
- Implementación de una **Toolbar personalizada** con logo
- Arquitectura **MVVM** con separación de responsabilidades
- Uso de **Material Design Components** para una interfaz moderna
- Optimización de carga de imágenes con **Picasso**

---

## 📡 API utilizada

Este proyecto utiliza la API pública de **OMDb API** (The Open Movie Database).

- **Endpoint de búsqueda:** `https://www.omdbapi.com/?s={query}&apikey={API_KEY}`
- **Endpoint de detalle:** `https://www.omdbapi.com/?i={imdbID}&apikey={API_KEY}`

La API proporciona información completa de películas, incluyendo:
- Título, año, duración, clasificación (PG-13, etc.)
- Director, guionista, reparto
- Género, país, idioma
- Calificaciones (IMDb, Rotten Tomatoes, Metacritic)
- Premios, taquilla, sinopsis

---

## 🚀 Cómo ejecutar

1. Clona el repositorio:

```bash
git clone https://github.com/GualpaJ/FindFilms.git
