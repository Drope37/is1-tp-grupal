import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom'; 
import { Plus, Edit2, Loader, ArrowLeft } from 'lucide-react';
import { ApiService } from '../services/api';

const CostosPage = () => {
    const navigate = useNavigate(); 
    const [costos, setCostos] = useState([]);
    const [loading, setLoading] = useState(true);
    const [isModalOpen, setIsModalOpen] = useState(false);
    const [formData, setFormData] = useState({ rol: '', seniority: '', costo: '', moneda: 'USD', desde: '', hasta: '' });
    const [editingId, setEditingId] = useState(null);

    const loadData = async () => {
        setLoading(true);
        try {
            const data = await ApiService.obtenerCostosVigentes();
            // Procesar los datos para separar Rol y Seniority si vienen juntos
            const datosProcesados = data.map(item => {
                const rolCompleto = item.rolId || item.rol || '';
                // Si el seniority viene vacío, intentamos extraerlo del nombre del rol
                // Asumimos formato "Rol Seniority" (ej: "Desarrollador Senior")
                let rolDisplay = rolCompleto;
                let seniorityDisplay = item.seniority || 'N/A';

                // Lógica de separación simple para corregir la visualización
                if ((!item.seniority || item.seniority === 'N/A') && rolCompleto.includes(' ')) {
                    const partes = rolCompleto.split(' ');
                    // Asumimos que la última palabra es el seniority si es uno conocido
                    const posibleSeniority = partes[partes.length - 1];
                    if (['Senior', 'Semi-Senior', 'Junior'].includes(posibleSeniority)) {
                        seniorityDisplay = posibleSeniority;
                        rolDisplay = partes.slice(0, -1).join(' '); // Todo lo anterior es el rol
                    }
                }
                
                return { ...item, rolDisplay, seniorityDisplay };
            });
            
            setCostos(datosProcesados);
        } catch (error) {
            console.error("Error cargando costos", error);
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => { loadData(); }, []);

    const handleEdit = (item) => {
        setEditingId(item.id);
        setFormData({
            rol: item.rolDisplay, 
            seniority: item.seniorityDisplay !== 'N/A' ? item.seniorityDisplay : '', 
            costo: item.costo,
            moneda: 'USD',
            desde: item.fecha || '',
            hasta: '' 
        });
        setIsModalOpen(true);
    };

    const handleSave = async (e) => {
        e.preventDefault();
        
        const datosCosto = { 
            rolId: formData.rol, 
            seniority: formData.seniority,
            costo: parseFloat(formData.costo),
            fechaInicio: formData.desde, 
            fechaFin: formData.hasta
        };

        try {
            if (editingId) {
                // SI TENEMOS ID, ES UNA EDICIÓN (PUT)
                await ApiService.actualizarCosto(editingId, datosCosto);
                alert("Tarifa actualizada correctamente.");
            } else {
                // SI NO, ES UNA CREACIÓN (POST)
                await ApiService.crearCosto(datosCosto);
                alert("Nueva tarifa creada correctamente.");
            }
            
            setIsModalOpen(false);
            setEditingId(null); // Limpiamos el ID de edición
            setFormData({ rol: '', seniority: '', costo: '', moneda: 'USD', desde: '', hasta: '' });
            loadData();
        } catch(e) { 
            alert("Error al guardar."); 
        }
    };

    return (
        <div className="min-h-screen bg-gray-50 font-sans text-gray-900">
            
            {/* HEADER */}
            <header className="bg-white border-b border-gray-200 shadow-sm sticky top-0 z-10">
                <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
                    <div className="flex justify-between items-center h-16">
                        <div className="flex items-center gap-4">
                            <button 
                                onClick={() => navigate('/dashboard')}
                                className="p-2 rounded-full text-gray-500 hover:bg-gray-100 hover:text-gray-800 transition-colors"
                                title="Volver al Menú"
                            >
                                <ArrowLeft className="h-6 w-6" />
                            </button>
                            <div className="flex items-center space-x-2 border-l border-gray-200 pl-4 h-8">
                                <span className="text-xl font-bold tracking-tight text-gray-900">Gestión de Costos</span>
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
            <main className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
                <div className="flex justify-between items-center mb-8">
                    <div>
                        <h2 className="text-2xl font-bold text-gray-800">Tarifas de Mano de Obra</h2>
                        <p className="text-gray-500">Precios hora por rol y seniority vigentes.</p>
                    </div>
                    <button 
                        onClick={() => {
                            // Limpiar formulario al crear nuevo
                            setFormData({ rol: '', seniority: '', costo: '', moneda: 'USD', desde: '', hasta: '' });
                            setIsModalOpen(true);
                        }} 
                        className="bg-blue-600 hover:bg-blue-700 text-white px-4 py-2 rounded-lg flex items-center gap-2 shadow-sm transition"
                    >
                        <Plus size={18} /> Nueva Tarifa
                    </button>
                </div>

                <div className="bg-white rounded-xl shadow-sm border border-gray-200 overflow-hidden">
                    <table className="w-full text-left">
                        <thead className="bg-gray-50 text-gray-600 text-sm uppercase">
                            <tr>
                                <th className="px-6 py-4 font-semibold">Rol</th>
                                <th className="px-6 py-4 font-semibold">Seniority</th>
                                <th className="px-6 py-4 font-semibold">Costo Hora</th>
                                <th className="px-6 py-4 font-semibold">Vigencia</th>
                                <th className="px-6 py-4 font-semibold text-right">Acciones</th>
                            </tr>
                        </thead>
                        <tbody className="divide-y divide-gray-100">
                            {loading ? (
                                <tr><td colSpan="5" className="p-8 text-center"><Loader className="animate-spin mx-auto text-blue-500"/></td></tr>
                            ) : (
                                costos.map((c, index) => (
                                    <tr key={index} className="hover:bg-gray-50 transition">
                                        <td className="px-6 py-4 font-medium text-gray-800">{c.rolDisplay}</td>
                                        <td className="px-6 py-4">
                                            <span className={`px-2 py-1 rounded-full text-xs font-medium border ${
                                                c.seniorityDisplay === 'Senior' ? 'bg-purple-50 text-purple-700 border-purple-100' :
                                                c.seniorityDisplay === 'Semi-Senior' ? 'bg-blue-50 text-blue-700 border-blue-100' :
                                                'bg-gray-50 text-gray-700 border-gray-200'
                                            }`}>
                                                {c.seniorityDisplay}
                                            </span>
                                        </td>
                                        <td className="px-6 py-4 font-mono text-gray-700 font-bold">USD {c.costo}</td>
                                        <td className="px-6 py-4 text-sm text-gray-500">{c.fecha || c.desde}</td>
                                        <td className="px-6 py-4 text-right">
                                            {/* BOTÓN EDITAR AHORA CONECTADO */}
                                            <button 
                                                onClick={() => handleEdit(c)}
                                                className="text-blue-600 hover:text-blue-800 font-medium text-sm flex items-center gap-1 justify-end w-full"
                                            >
                                                <Edit2 size={14} /> Editar
                                            </button>
                                        </td>
                                    </tr>
                                ))
                            )}
                        </tbody>
                    </table>
                </div>
            </main>

            {/* MODAL */}
            {isModalOpen && (
                <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50 p-4">
                    <div className="bg-white rounded-xl shadow-2xl w-full max-w-md p-6 animate-fade-in">
                        <h3 className="text-lg font-bold mb-4 text-gray-800">
                            {/* Cambiamos el título dinámicamente */}
                            {formData.rol ? 'Editar Tarifa' : 'Nueva Tarifa Horaria'}
                        </h3>
                        <form onSubmit={handleSave} className="space-y-4">
                             <div>
                                <label className="block text-sm font-medium text-gray-700 mb-1">Rol</label>
                                <select 
                                    className="w-full border border-gray-300 rounded-lg p-2" 
                                    required 
                                    value={formData.rol}
                                    onChange={e => setFormData({...formData, rol: e.target.value})}
                                >
                                    <option value="">Seleccionar...</option>
                                    <option value="Desarrollador">Desarrollador</option>
                                    <option value="Analista">Analista</option>
                                    <option value="Project Manager">Project Manager</option>
                                </select>
                             </div>
                             <div className="grid grid-cols-2 gap-4">
                                <div>
                                    <label className="block text-sm font-medium text-gray-700 mb-1">Seniority</label>
                                    <select 
                                        className="w-full border border-gray-300 rounded-lg p-2" 
                                        value={formData.seniority}
                                        onChange={e => setFormData({...formData, seniority: e.target.value})}
                                    >
                                        <option value="">Nivel...</option>
                                        <option value="Junior">Junior</option>
                                        <option value="Semi-Senior">Semi-Senior</option>
                                        <option value="Senior">Senior</option>
                                    </select>
                                </div>
                                <div>
                                    <label className="block text-sm font-medium text-gray-700 mb-1">Costo</label>
                                    <input 
                                        type="number" 
                                        className="w-full border border-gray-300 rounded-lg p-2" 
                                        required 
                                        value={formData.costo}
                                        onChange={e => setFormData({...formData, costo: e.target.value})}
                                    />
                                </div>
                             </div>
                             <div className="grid grid-cols-2 gap-4">
                                <div>
                                    <label className="block text-sm font-medium text-gray-700 mb-1">Desde</label>
                                    <input 
                                        type="date" 
                                        className="w-full border border-gray-300 rounded-lg p-2" 
                                        required 
                                        value={formData.desde}
                                        onChange={e => setFormData({...formData, desde: e.target.value})}
                                    />
                                </div>
                                <div>
                                    <label className="block text-sm font-medium text-gray-700 mb-1">Hasta</label>
                                    <input 
                                        type="date" 
                                        className="w-full border border-gray-300 rounded-lg p-2" 
                                        required 
                                        value={formData.hasta}
                                        onChange={e => setFormData({...formData, hasta: e.target.value})}
                                    />
                                </div>
                             </div>
                            <div className="flex justify-end gap-3 mt-6">
                                <button type="button" onClick={() => setIsModalOpen(false)} className="px-4 py-2 text-gray-600 hover:bg-gray-100 rounded-lg">Cancelar</button>
                                <button type="submit" className="px-4 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700">Guardar</button>
                            </div>
                        </form>
                    </div>
                </div>
            )}
        </div>
    );
};

export default CostosPage;