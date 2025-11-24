import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { ArrowLeft, Search, Filter, Download, Calendar } from 'lucide-react';
import { ApiService } from '../services/api';

const ReportesPage = () => {
    const navigate = useNavigate();
    const [proyectos, setProyectos] = useState([]);
    const [loading, setLoading] = useState(true);
    const [busqueda, setBusqueda] = useState('');
    const [anio, setAnio] = useState(2025);

    // Simulación de datos mensuales (Ya que el backend quizás no tenga este cálculo listo)
    // En el futuro, esto vendría directamente de la API
    const generarCostosMensuales = (proyectoId) => {
        const costos = [];
        let total = 0;
        for (let i = 0; i < 12; i++) {
            // Genera un costo aleatorio entre 1000 y 5000 o 0
            const costo = Math.random() > 0.2 ? Math.floor(Math.random() * 4000) + 1000 : 0;
            costos.push(costo);
            total += costo;
        }
        return { mensual: costos, total };
    };

    useEffect(() => {
        const cargarDatos = async () => {
            setLoading(true);
            try {
                const dataProyectos = await ApiService.obtenerProyectos();
                
                // Enriquecemos los proyectos con datos financieros simulados para la demo
                const proyectosConCostos = dataProyectos.map(p => {
                    const finanzas = generarCostosMensuales(p.id);
                    return { ...p, costosMensuales: finanzas.mensual, costoTotal: finanzas.total };
                });
                
                setProyectos(proyectosConCostos);
            } catch (error) {
                console.error("Error cargando reporte", error);
            } finally {
                setLoading(false);
            }
        };
        cargarDatos();
    }, [anio]); // Recargaríamos si cambiara el año real

    // Lógica de Filtrado (Buscador)
    const proyectosFiltrados = proyectos.filter(p => 
        p.nombre.toLowerCase().includes(busqueda.toLowerCase()) ||
        p.cliente.toLowerCase().includes(busqueda.toLowerCase())
    );

    const meses = ['Ene', 'Feb', 'Mar', 'Abr', 'May', 'Jun', 'Jul', 'Ago', 'Sep', 'Oct', 'Nov', 'Dic'];

    return (
        <div className="min-h-screen bg-gray-50 font-sans text-gray-900">
            
            {/* HEADER */}
            <header className="bg-white border-b border-gray-200 shadow-sm sticky top-0 z-20">
                <div className="max-w-full mx-auto px-4 sm:px-6 lg:px-8">
                    <div className="flex justify-between items-center h-16">
                        <div className="flex items-center gap-4">
                            <button onClick={() => navigate('/dashboard')} className="p-2 rounded-full text-gray-500 hover:bg-gray-100 transition-colors">
                                <ArrowLeft className="h-6 w-6" />
                            </button>
                            <div className="border-l border-gray-200 pl-4 h-8 flex items-center">
                                <span className="text-xl font-bold tracking-tight text-gray-900">Reporte de Costos por Proyecto</span>
                            </div>
                        </div>
                        <div className="flex items-center space-x-4">
                            <span className="hidden sm:block font-medium text-gray-500">José Ratio</span>
                            <div className="h-10 w-10 rounded-full bg-blue-500 flex items-center justify-center text-white font-bold">JR</div>
                        </div>
                    </div>
                </div>
            </header>

            {/* CONTENIDO */}
            <main className="max-w-full mx-auto px-4 sm:px-6 lg:px-8 py-8">
                
                {/* BARRA DE HERRAMIENTAS (Filtros) */}
                <div className="bg-white p-4 rounded-xl shadow-sm border border-gray-200 mb-6 flex flex-col md:flex-row justify-between items-center gap-4">
                    
                    {/* Buscador */}
                    <div className="relative w-full md:w-96">
                        <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                            <Search className="h-5 w-5 text-gray-400" />
                        </div>
                        <input
                            type="text"
                            className="block w-full pl-10 pr-3 py-2 border border-gray-300 rounded-lg leading-5 bg-white placeholder-gray-500 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-blue-500 sm:text-sm transition duration-150 ease-in-out"
                            placeholder="Buscar por nombre de proyecto o cliente..."
                            value={busqueda}
                            onChange={(e) => setBusqueda(e.target.value)}
                        />
                    </div>

                    {/* Filtros Derecha */}
                    <div className="flex items-center gap-3 w-full md:w-auto">
                        <div className="flex items-center gap-2 bg-gray-50 border border-gray-300 rounded-lg px-3 py-2">
                            <Calendar className="h-4 w-4 text-gray-500" />
                            <select 
                                value={anio} 
                                onChange={(e) => setAnio(e.target.value)}
                                className="bg-transparent border-none text-sm font-medium text-gray-700 focus:ring-0 p-0 cursor-pointer"
                            >
                                <option value="2025">Año 2025</option>
                                <option value="2024">Año 2024</option>
                                <option value="2023">Año 2023</option>
                            </select>
                        </div>
                        
                        <button className="flex items-center gap-2 px-4 py-2 bg-white border border-gray-300 rounded-lg text-sm font-medium text-gray-700 hover:bg-gray-50 shadow-sm">
                            <Filter className="h-4 w-4" /> Filtros
                        </button>
                        
                        <button className="flex items-center gap-2 px-4 py-2 bg-blue-600 text-white rounded-lg text-sm font-medium hover:bg-blue-700 shadow-sm">
                            <Download className="h-4 w-4" /> Exportar
                        </button>
                    </div>
                </div>

                {/* TABLA DE DATOS (Matriz) */}
                <div className="bg-white rounded-xl shadow-sm border border-gray-200 overflow-hidden flex flex-col">
                    <div className="overflow-x-auto">
                        <div className="inline-block min-w-full align-middle">
                            <div className="overflow-hidden">
                                <table className="min-w-full divide-y divide-gray-200">
                                    <thead className="bg-gray-50">
                                        <tr>
                                            <th scope="col" className="sticky left-0 z-10 bg-gray-50 px-6 py-3 text-left text-xs font-bold text-gray-500 uppercase tracking-wider border-r border-gray-200 shadow-sm">
                                                Proyecto / Cliente
                                            </th>
                                            {meses.map((mes) => (
                                                <th key={mes} scope="col" className="px-3 py-3 text-right text-xs font-medium text-gray-500 uppercase tracking-wider w-24">
                                                    {mes}
                                                </th>
                                            ))}
                                            <th scope="col" className="px-6 py-3 text-right text-xs font-bold text-gray-900 uppercase tracking-wider bg-gray-100 border-l border-gray-200">
                                                TOTAL
                                            </th>
                                        </tr>
                                    </thead>
                                    <tbody className="bg-white divide-y divide-gray-200">
                                        {loading ? (
                                            <tr>
                                                <td colSpan="14" className="px-6 py-10 text-center text-gray-500">
                                                    Cargando datos financieros...
                                                </td>
                                            </tr>
                                        ) : (
                                            proyectosFiltrados.length > 0 ? (
                                                proyectosFiltrados.map((proyecto) => (
                                                    <tr key={proyecto.id} className="hover:bg-blue-50 transition-colors">
                                                        <td className="sticky left-0 z-10 bg-white px-6 py-4 whitespace-nowrap border-r border-gray-200">
                                                            <div className="text-sm font-medium text-gray-900">{proyecto.nombre}</div>
                                                            <div className="text-xs text-gray-500">{proyecto.cliente}</div>
                                                        </td>
                                                        
                                                        {/* Renderizado de los 12 meses */}
                                                        {proyecto.costosMensuales.map((costo, idx) => (
                                                            <td key={idx} className="px-3 py-4 whitespace-nowrap text-right text-sm text-gray-600">
                                                                {costo > 0 ? `$${costo.toLocaleString()}` : '-'}
                                                            </td>
                                                        ))}

                                                        <td className="px-6 py-4 whitespace-nowrap text-right text-sm font-bold text-gray-900 bg-gray-50 border-l border-gray-200">
                                                            ${proyecto.costoTotal.toLocaleString()}
                                                        </td>
                                                    </tr>
                                                ))
                                            ) : (
                                                <tr>
                                                    <td colSpan="14" className="px-6 py-10 text-center text-gray-500">
                                                        No se encontraron proyectos que coincidan con "{busqueda}"
                                                    </td>
                                                </tr>
                                            )
                                        )}
                                    </tbody>
                                    {/* Footer de Totales Generales (Opcional) */}
                                    {!loading && proyectosFiltrados.length > 0 && (
                                        <tfoot className="bg-gray-100 font-bold">
                                            <tr>
                                                <td className="sticky left-0 z-10 bg-gray-100 px-6 py-4 text-gray-900 border-r border-gray-300">
                                                    TOTALES GENERALES
                                                </td>
                                                {/* Sumatoria vertical simple para la demo */}
                                                {Array.from({ length: 12 }).map((_, idx) => (
                                                    <td key={idx} className="px-3 py-4 text-right text-xs text-gray-700">
                                                        ${proyectosFiltrados.reduce((acc, p) => acc + p.costosMensuales[idx], 0).toLocaleString()}
                                                    </td>
                                                ))}
                                                <td className="px-6 py-4 text-right text-sm text-blue-700 border-l border-gray-300">
                                                    ${proyectosFiltrados.reduce((acc, p) => acc + p.costoTotal, 0).toLocaleString()}
                                                </td>
                                            </tr>
                                        </tfoot>
                                    )}
                                </table>
                            </div>
                        </div>
                    </div>
                </div>
            </main>
        </div>
    );
};

export default ReportesPage;