package com.netflix.trabajofct

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.netflix.trabajofct.databinding.FragmentActividadesBinding

class ActividadesFragment : Fragment() {
    private var _binding: FragmentActividadesBinding? = null
    private val b get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentActividadesBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Inicializar el repositorio (carga las favoritas del usuario actual)
        ActividadesRepository.init(requireContext())

        // Configurar RecyclerView
        b.rvActividades.layoutManager = LinearLayoutManager(requireContext())

        // Mostrar la lista de actividades favoritas al inicio
        mostrarProximas()

        // Botón "Próximas": recarga las favoritas
        b.btnProximas.setOnClickListener {
            mostrarProximas()
        }

        // Botón "Pasadas": por ahora vacío, aquí podrías cargar tu histórico
        b.btnPasadas.setOnClickListener {
            mostrarPasadas()
        }

        // Botón "Limpiar": borra todas las favoritas y recarga
        b.btnLimpiar.setOnClickListener {
            ActividadesRepository.limpiarHistoricas()
            mostrarProximas()
        }
    }

    private fun mostrarProximas() {
        // Recupera las actividades guardadas para el usuario actual
        val proximas = ActividadesRepository.obtener()
        b.rvActividades.adapter = ActividadAdapter(proximas, false) { /* no-op */ }
    }

    private fun mostrarPasadas() {
        // Por defecto vacío: implementa tu lógica de histórico si lo deseas
        b.rvActividades.adapter = ActividadAdapter(emptyList(), false) { /* no-op */ }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
