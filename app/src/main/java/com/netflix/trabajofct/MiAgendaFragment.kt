package com.netflix.trabajofct

import android.graphics.Color
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.netflix.trabajofct.databinding.FragmentMiAgendaBinding

class MiAgendaFragment : Fragment() {
    private var _b: FragmentMiAgendaBinding? = null
    private val b get() = _b!!

    // Sugerencias para cada día de la semana
    private val todasSugerencias = listOf(
        // Lunes (14)
        Actividad("07:00","SC",Color.parseColor("#4CAF50"),"HIIT","Lunes"),
        Actividad("07:45","S1",Color.parseColor("#FFC107"),"ZUMBA","Lunes"),
        Actividad("08:30","S2",Color.parseColor("#E91E63"),"PILATES","Lunes"),
        Actividad("09:15","PI",Color.parseColor("#03A9F4"),"AQUAFITNESS","Lunes"),
        Actividad("10:00","SC",Color.parseColor("#9C27B0"),"BODY PUMP","Lunes"),
        Actividad("10:45","S1",Color.parseColor("#FF5722"),"BODY BALANCE","Lunes"),
        Actividad("11:30","S2",Color.parseColor("#4CAF50"),"BODY COMBAT","Lunes"),
        Actividad("12:15","PI",Color.parseColor("#03A9F4"),"AQUAYOGA","Lunes"),
        Actividad("13:00","SC",Color.parseColor("#9C27B0"),"FUNCIONAL","Lunes"),
        Actividad("13:45","S1",Color.parseColor("#FF5722"),"TABATA","Lunes"),
        Actividad("14:30","S2",Color.parseColor("#4CAF50"),"TRX","Lunes"),
        Actividad("15:15","SC",Color.parseColor("#03A9F4"),"SPINNING","Lunes"),
        Actividad("16:00","S1",Color.parseColor("#9C27B0"),"YOGA","Lunes"),
        Actividad("16:45","S2",Color.parseColor("#4CAF50"),"GAP","Lunes"),

        // Martes (14)
        Actividad("07:00","SC",Color.parseColor("#FFC107"),"ZUMBA","Martes"),
        Actividad("07:45","S1",Color.parseColor("#E91E63"),"PILATES","Martes"),
        Actividad("08:30","S2",Color.parseColor("#03A9F4"),"AQUAFITNESS","Martes"),
        Actividad("09:15","PI",Color.parseColor("#9C27B0"),"BODY PUMP","Martes"),
        Actividad("10:00","SC",Color.parseColor("#FF5722"),"BODY BALANCE","Martes"),
        Actividad("10:45","S1",Color.parseColor("#4CAF50"),"BODY COMBAT","Martes"),
        Actividad("11:30","S2",Color.parseColor("#03A9F4"),"AQUAYOGA","Martes"),
        Actividad("12:15","SC",Color.parseColor("#9C27B0"),"FUNCIONAL","Martes"),
        Actividad("13:00","S1",Color.parseColor("#FF5722"),"TABATA","Martes"),
        Actividad("13:45","S2",Color.parseColor("#4CAF50"),"TRX","Martes"),
        Actividad("14:30","PI",Color.parseColor("#03A9F4"),"SPINNING","Martes"),
        Actividad("15:15","SC",Color.parseColor("#9C27B0"),"YOGA","Martes"),
        Actividad("16:00","S1",Color.parseColor("#FFC107"),"GAP","Martes"),
        Actividad("16:45","S2",Color.parseColor("#4CAF50"),"FUNCIONAL","Martes"),

        // Miércoles (14)
        Actividad("07:00","S1",Color.parseColor("#4CAF50"),"BODY COMBAT","Miércoles"),
        Actividad("07:45","SC",Color.parseColor("#03A9F4"),"CICLO EXPRESS","Miércoles"),
        Actividad("08:30","S2",Color.parseColor("#FFC107"),"ZUMBA","Miércoles"),
        Actividad("09:15","PI",Color.parseColor("#9C27B0"),"BODY PUMP","Miércoles"),
        Actividad("10:00","S1",Color.parseColor("#FF5722"),"BODY BALANCE","Miércoles"),
        Actividad("10:45","SC",Color.parseColor("#4CAF50"),"PILATES","Miércoles"),
        Actividad("11:30","S2",Color.parseColor("#03A9F4"),"AQUAFITNESS","Miércoles"),
        Actividad("12:15","S1",Color.parseColor("#9C27B0"),"FUNCIONAL","Miércoles"),
        Actividad("13:00","SC",Color.parseColor("#FF5722"),"TABATA","Miércoles"),
        Actividad("13:45","S2",Color.parseColor("#4CAF50"),"YOGA","Miércoles"),
        Actividad("14:30","PI",Color.parseColor("#03A9F4"),"TRX","Miércoles"),
        Actividad("15:15","SC",Color.parseColor("#9C27B0"),"SPINNING","Miércoles"),
        Actividad("16:00","S1",Color.parseColor("#FFC107"),"GAP","Miércoles"),
        Actividad("16:45","S2",Color.parseColor("#4CAF50"),"FUNCIONAL","Miércoles"),

        // Jueves (14)
        Actividad("07:00","S2",Color.parseColor("#4CAF50"),"BODY PUMP","Jueves"),
        Actividad("07:45","SC",Color.parseColor("#FFC107"),"ZUMBA","Jueves"),
        Actividad("08:30","S1",Color.parseColor("#E91E63"),"PILATES","Jueves"),
        Actividad("09:15","PI",Color.parseColor("#03A9F4"),"AQUAFITNESS","Jueves"),
        Actividad("10:00","S2",Color.parseColor("#9C27B0"),"FUNCIONAL","Jueves"),
        Actividad("10:45","SC",Color.parseColor("#FF5722"),"HIIT","Jueves"),
        Actividad("11:30","S1",Color.parseColor("#4CAF50"),"TABATA","Jueves"),
        Actividad("12:15","PI",Color.parseColor("#03A9F4"),"YOGA","Jueves"),
        Actividad("13:00","S2",Color.parseColor("#9C27B0"),"TRX","Jueves"),
        Actividad("13:45","SC",Color.parseColor("#FFC107"),"SPINNING","Jueves"),
        Actividad("14:30","S1",Color.parseColor("#4CAF50"),"FUNCIONAL","Jueves"),
        Actividad("15:15","S2",Color.parseColor("#E91E63"),"GAP","Jueves"),
        Actividad("16:00","SC",Color.parseColor("#03A9F4"),"BOXEO","Jueves"),
        Actividad("16:45","S1",Color.parseColor("#FFC107"),"AQUAFITNESS","Jueves"),

        // Viernes (14)
        Actividad("07:00","SC",Color.parseColor("#4CAF50"),"CICLO EXPRESS","Viernes"),
        Actividad("07:45","S2",Color.parseColor("#FFC107"),"ZUMBA","Viernes"),
        Actividad("08:30","S1",Color.parseColor("#E91E63"),"PILATES","Viernes"),
        Actividad("09:15","PI",Color.parseColor("#03A9F4"),"AQUAFITNESS","Viernes"),
        Actividad("10:00","SC",Color.parseColor("#9C27B0"),"BODY PUMP","Viernes"),
        Actividad("10:45","S2",Color.parseColor("#FF5722"),"BODY BALANCE","Viernes"),
        Actividad("11:30","S1",Color.parseColor("#4CAF50"),"FUNCIONAL","Viernes"),
        Actividad("12:15","PI",Color.parseColor("#03A9F4"),"TRX","Viernes"),
        Actividad("13:00","SC",Color.parseColor("#9C27B0"),"TABATA","Viernes"),
        Actividad("13:45","S2",Color.parseColor("#4CAF50"),"SPINNING","Viernes"),
        Actividad("14:30","S1",Color.parseColor("#FFC107"),"GAP","Viernes"),
        Actividad("15:15","SC",Color.parseColor("#E91E63"),"YOGA","Viernes"),
        Actividad("16:00","S2",Color.parseColor("#03A9F4"),"BOXEO","Viernes"),
        Actividad("16:45","PI",Color.parseColor("#9C27B0"),"PILATES","Viernes"),

        // Sábado (14)
        Actividad("08:00","S1",Color.parseColor("#4CAF50"),"BOXEO","Sábado"),
        Actividad("08:45","SC",Color.parseColor("#FFC107"),"ZUMBA","Sábado"),
        Actividad("09:30","S2",Color.parseColor("#E91E63"),"PILATES","Sábado"),
        Actividad("10:15","PI",Color.parseColor("#03A9F4"),"AQUAFITNESS","Sábado"),
        Actividad("11:00","SC",Color.parseColor("#9C27B0"),"FUNCIONAL","Sábado"),
        Actividad("11:45","S1",Color.parseColor("#FF5722"),"HIIT","Sábado"),
        Actividad("12:30","S2",Color.parseColor("#4CAF50"),"TRX","Sábado"),
        Actividad("13:15","SC",Color.parseColor("#FFC107"),"BODY PUMP","Sábado"),
        Actividad("14:00","S1",Color.parseColor("#E91E63"),"BODY BALANCE","Sábado"),
        Actividad("14:45","PI",Color.parseColor("#03A9F4"),"TABATA","Sábado"),
        Actividad("15:30","SC",Color.parseColor("#9C27B0"),"SPINNING","Sábado"),
        Actividad("16:15","S2",Color.parseColor("#4CAF50"),"GAP","Sábado"),
        Actividad("17:00","S1",Color.parseColor("#FF5722"),"FUNCTIONAL","Sábado"),
        Actividad("17:45","SC",Color.parseColor("#03A9F4"),"YOGA","Sábado"),

        // Domingo (14)
        Actividad("08:00","SC",Color.parseColor("#4CAF50"),"BODY COMBAT","Domingo"),
        Actividad("08:45","S2",Color.parseColor("#FFC107"),"ZUMBA","Domingo"),
        Actividad("09:30","S1",Color.parseColor("#E91E63"),"PILATES","Domingo"),
        Actividad("10:15","PI",Color.parseColor("#03A9F4"),"AQUAFITNESS","Domingo"),
        Actividad("11:00","SC",Color.parseColor("#9C27B0"),"FUNCIONAL","Domingo"),
        Actividad("11:45","S2",Color.parseColor("#4CAF50"),"HIIT","Domingo"),
        Actividad("12:30","S1",Color.parseColor("#FF5722"),"TRX","Domingo"),
        Actividad("13:15","SC",Color.parseColor("#03A9F4"),"BOXEO","Domingo"),
        Actividad("14:00","S2",Color.parseColor("#9C27B0"),"BODY PUMP","Domingo"),
        Actividad("14:45","S1",Color.parseColor("#4CAF50"),"BODY BALANCE","Domingo"),
        Actividad("15:30","PI",Color.parseColor("#FFC107"),"TABATA","Domingo"),
        Actividad("16:15","SC",Color.parseColor("#E91E63"),"SPINNING","Domingo"),
        Actividad("17:00","S2",Color.parseColor("#03A9F4"),"YOGA","Domingo"),
        Actividad("17:45","S1",Color.parseColor("#9C27B0"),"GAP","Domingo")
    )


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _b = FragmentMiAgendaBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Preparamos RecyclerView con adaptador vacío
        b.rvMiAgenda.layoutManager = LinearLayoutManager(requireContext())
        val adapter = ActividadAdapter(emptyList(), true) { actividad ->
            if (actividad.favorito) ActividadesRepository.agregar(actividad)
            else ActividadesRepository.eliminar(actividad)
        }
        b.rvMiAgenda.adapter = adapter

        // Map de botones a día
        val diasMap = mapOf(
            b.btnLunes to "Lunes",
            b.btnMartes to "Martes",
            b.btnMiercoles to "Miércoles",
            b.btnJueves to "Jueves",
            b.btnViernes to "Viernes",
            b.btnSabado to "Sábado",
            b.btnDomingo to "Domingo"
        )

        // Función para filtrar sugerencias por día
        fun mostrarPara(dia: String) {
            val filtradas = todasSugerencias.filter { it.dia == dia }
            b.rvMiAgenda.adapter = ActividadAdapter(filtradas, true) { actividad ->
                if (actividad.favorito) ActividadesRepository.agregar(actividad)
                else ActividadesRepository.eliminar(actividad)
            }
        }

        // Por defecto, Mostrar Lunes al arrancar
        mostrarPara("Lunes")

        // Asignar listener a cada botón
        diasMap.forEach { (btn, dia) ->
            btn.setOnClickListener { mostrarPara(dia) }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
