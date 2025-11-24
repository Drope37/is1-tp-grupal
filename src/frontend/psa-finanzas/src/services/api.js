// Configuración del Backend
const BASE_URL = "http://localhost:8080/api"; 

// --- DATOS DE RESPALDO (MOCK DATA) ---
// Se usarán si el backend no responde
const MOCK_DATA = {
    proyectos: [
        { id: "a6e2167f", nombre: "Sistema de Gestión de Inventarios", cliente: "FIUBA", estado: "En Progreso" },
        { id: "1635b4ca", nombre: "E-commerce App", cliente: "Macro", estado: "Finalizado" },
        { id: "0d4e3470", nombre: "Gestión de Proyectos Internos", cliente: "PSA Interno", estado: "En Progreso" }
    ],
    costos: [
        { id: 1, rol: "Desarrollador", seniority: "Senior", costo: 65.00, moneda: "USD", desde: "2025-01-01", hasta: "2025-12-31" },
        { id: 2, rol: "Desarrollador", seniority: "Semi-Senior", costo: 45.00, moneda: "USD", desde: "2025-01-01", hasta: "2025-12-31" },
        { id: 3, rol: "Analista Funcional", seniority: "Senior", costo: 55.00, moneda: "USD", desde: "2025-03-01", hasta: "2026-03-01" },
        { id: 4, rol: "Project Manager", seniority: "N/A", costo: 80.00, moneda: "USD", desde: "2025-01-01", hasta: "2025-12-31" }
    ]
};

export const ApiService = {

    // 1. Obtener Proyectos
    obtenerProyectos: async () => {
        try {
            const response = await fetch(`${BASE_URL}/proyectos`);
            if (!response.ok) throw new Error("Error servidor");
            return await response.json();
        } catch (error) {
            console.warn("Backend no disponible (Proyectos). Usando datos locales.");
            return MOCK_DATA.proyectos;
        }
    },

    // 2. Obtener Costos
    obtenerCostosVigentes: async () => {
        try {
            const response = await fetch(`${BASE_URL}/costos-rol`);
            if (!response.ok) throw new Error("Error servidor");
            return await response.json();
        } catch (error) {
            console.warn("Backend no disponible (Costos). Usando datos locales.");
            return MOCK_DATA.costos;
        }
    },

    // 3. CREAR NUEVO COSTO
    crearCosto: async (nuevoCosto) => {
        try {
            const response = await fetch(`${BASE_URL}/costos-rol`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(nuevoCosto)
            });
            
            if (!response.ok) throw new Error("Error al guardar en BD");
            return await response.json(); 
        } catch (error) {
            console.error("Error guardando costo:", error);
            // En caso de error al guardar, simulamos éxito para la demo
            console.warn("Backend no disponible. Simulando guardado exitoso.");
            return { success: true, simulado: true };
        }
    }
};