package com.netflix.trabajofct

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.netflix.trabajofct.databinding.FragmentTodasBinding

class TodasFragment : Fragment() {
    private var _b: FragmentTodasBinding? = null
    private val b get() = _b!!
    private val todas = mutableListOf<Actividad>()
    private lateinit var adapter: ActividadAdapter

    override fun onCreateView(inflater: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentTodasBinding.inflate(inflater, c, false)
        return b.root
    }

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)

        // 1️⃣ Preparamos la lista completa con 8 actividades por día
        // 1️⃣ Preparamos la lista completa con 14 actividades por día
        todas.addAll(listOf(
            // Lunes
            Actividad("07:00","SC",Color.parseColor("#4CAF50"),"CICLO INDOOR","Lunes"),
            Actividad("07:45","S2",Color.parseColor("#E91E63"),"PILATES","Lunes"),
            Actividad("08:30","S1",Color.parseColor("#FFC107"),"ZUMBA","Lunes"),
            Actividad("09:15","PI",Color.parseColor("#03A9F4"),"AQUAFITNESS","Lunes"),
            Actividad("10:00","SC",Color.parseColor("#9C27B0"),"BODY PUMP","Lunes"),
            Actividad("10:45","S2",Color.parseColor("#FF5722"),"BODY BALANCE","Lunes"),
            Actividad("11:30","S1",Color.parseColor("#4CAF50"),"BODY COMBAT","Lunes"),
            Actividad("12:15","PI",Color.parseColor("#E91E63"),"AQUAYOGA","Lunes"),
            Actividad("13:00","SC",Color.parseColor("#03A9F4"),"FUNCIONAL","Lunes"),
            Actividad("13:45","S2",Color.parseColor("#9C27B0"),"HIIT","Lunes"),
            Actividad("14:30","S1",Color.parseColor("#4CAF50"),"TABATA","Lunes"),
            Actividad("15:15","PI",Color.parseColor("#FF5722"),"TRX","Lunes"),
            Actividad("16:00","SC",Color.parseColor("#E91E63"),"CICLO EXPRESS","Lunes"),
            Actividad("16:45","S2",Color.parseColor("#03A9F4"),"YOGA","Lunes"),

            // Martes
            Actividad("07:00","S1",Color.parseColor("#4CAF50"),"HIIT","Martes"),
            Actividad("07:45","SC",Color.parseColor("#FFC107"),"ZUMBA","Martes"),
            Actividad("08:30","S2",Color.parseColor("#E91E63"),"PILATES","Martes"),
            Actividad("09:15","PI",Color.parseColor("#03A9F4"),"AQUAYOGA","Martes"),
            Actividad("10:00","SC",Color.parseColor("#9C27B0"),"BOXEO","Martes"),
            Actividad("10:45","S1",Color.parseColor("#FF5722"),"TABATA","Martes"),
            Actividad("11:30","S2",Color.parseColor("#4CAF50"),"FUNCIONAL","Martes"),
            Actividad("12:15","PI",Color.parseColor("#E91E63"),"TRX","Martes"),
            Actividad("13:00","SC",Color.parseColor("#03A9F4"),"BODY PUMP","Martes"),
            Actividad("13:45","S1",Color.parseColor("#9C27B0"),"BODY BALANCE","Martes"),
            Actividad("14:30","S2",Color.parseColor("#4CAF50"),"CICLO INDOOR","Martes"),
            Actividad("15:15","PI",Color.parseColor("#FF5722"),"GAP","Martes"),
            Actividad("16:00","SC",Color.parseColor("#E91E63"),"SPINNING","Martes"),
            Actividad("16:45","S1",Color.parseColor("#03A9F4"),"YOGA","Martes"),

            // Miércoles
            Actividad("07:00","S2",Color.parseColor("#4CAF50"),"BODY COMBAT","Miércoles"),
            Actividad("07:45","SC",Color.parseColor("#FFC107"),"CICLO EXPRESS","Miércoles"),
            Actividad("08:30","S1",Color.parseColor("#E91E63"),"PILATES","Miércoles"),
            Actividad("09:15","PI",Color.parseColor("#03A9F4"),"AQUAFITNESS","Miércoles"),
            Actividad("10:00","SC",Color.parseColor("#9C27B0"),"FUNCIONAL","Miércoles"),
            Actividad("10:45","S2",Color.parseColor("#FF5722"),"HIIT","Miércoles"),
            Actividad("11:30","S1",Color.parseColor("#4CAF50"),"TABATA","Miércoles"),
            Actividad("12:15","SC",Color.parseColor("#E91E63"),"TRX","Miércoles"),
            Actividad("13:00","S2",Color.parseColor("#03A9F4"),"BODY PUMP","Miércoles"),
            Actividad("13:45","S1",Color.parseColor("#9C27B0"),"BODY BALANCE","Miércoles"),
            Actividad("14:30","SC",Color.parseColor("#4CAF50"),"ZUMBA","Miércoles"),
            Actividad("15:15","S2",Color.parseColor("#E91E63"),"GAP","Miércoles"),
            Actividad("16:00","PI",Color.parseColor("#FF5722"),"YOGA","Miércoles"),
            Actividad("16:45","S1",Color.parseColor("#03A9F4"),"CROSSFIT","Miércoles"),

            // Jueves
            Actividad("07:00","SC",Color.parseColor("#4CAF50"),"BODY PUMP","Jueves"),
            Actividad("07:45","S2",Color.parseColor("#FFC107"),"ZUMBA","Jueves"),
            Actividad("08:30","S1",Color.parseColor("#E91E63"),"PILATES","Jueves"),
            Actividad("09:15","PI",Color.parseColor("#03A9F4"),"AQUAYOGA","Jueves"),
            Actividad("10:00","SC",Color.parseColor("#9C27B0"),"FUNCIONAL","Jueves"),
            Actividad("10:45","S2",Color.parseColor("#FF5722"),"HIIT","Jueves"),
            Actividad("11:30","S1",Color.parseColor("#4CAF50"),"TABATA","Jueves"),
            Actividad("12:15","SC",Color.parseColor("#E91E63"),"TRX","Jueves"),
            Actividad("13:00","S2",Color.parseColor("#03A9F4"),"BODY COMBAT","Jueves"),
            Actividad("13:45","S1",Color.parseColor("#9C27B0"),"BODY BALANCE","Jueves"),
            Actividad("14:30","SC",Color.parseColor("#4CAF50"),"GAP","Jueves"),
            Actividad("15:15","S2",Color.parseColor("#FFC107"),"SPINNING","Jueves"),
            Actividad("16:00","PI",Color.parseColor("#E91E63"),"YOGA","Jueves"),
            Actividad("16:45","S1",Color.parseColor("#03A9F4"),"BENEFICIO","Jueves"),

            // Viernes
            Actividad("07:00","SC",Color.parseColor("#4CAF50"),"CICLO EXPRESS","Viernes"),
            Actividad("07:45","S2",Color.parseColor("#FFC107"),"ZUMBA","Viernes"),
            Actividad("08:30","S1",Color.parseColor("#E91E63"),"PILATES","Viernes"),
            Actividad("09:15","PI",Color.parseColor("#03A9F4"),"AQUAFITNESS","Viernes"),
            Actividad("10:00","SC",Color.parseColor("#9C27B0"),"BODY PUMP","Viernes"),
            Actividad("10:45","S2",Color.parseColor("#FF5722"),"BODY BALANCE","Viernes"),
            Actividad("11:30","S1",Color.parseColor("#4CAF50"),"FUNCTIONAL","Viernes"),
            Actividad("12:15","SC",Color.parseColor("#E91E63"),"HIIT","Viernes"),
            Actividad("13:00","S2",Color.parseColor("#03A9F4"),"TRX","Viernes"),
            Actividad("13:45","S1",Color.parseColor("#9C27B0"),"TABATA","Viernes"),
            Actividad("14:30","SC",Color.parseColor("#4CAF50"),"GAP","Viernes"),
            Actividad("15:15","S2",Color.parseColor("#FFC107"),"SPINNING","Viernes"),
            Actividad("16:00","PI",Color.parseColor("#E91E63"),"YOGA","Viernes"),
            Actividad("16:45","S1",Color.parseColor("#03A9F4"),"BOXEO","Viernes"),

            // Sábado
            Actividad("08:00","S1",Color.parseColor("#4CAF50"),"BOXEO","Sábado"),
            Actividad("08:45","SC",Color.parseColor("#FFC107"),"ZUMBA","Sábado"),
            Actividad("09:30","S2",Color.parseColor("#E91E63"),"PILATES","Sábado"),
            Actividad("10:15","PI",Color.parseColor("#03A9F4"),"AQUAYOGA","Sábado"),
            Actividad("11:00","SC",Color.parseColor("#9C27B0"),"FUNCIONAL","Sábado"),
            Actividad("11:45","S1",Color.parseColor("#FF5722"),"HIIT","Sábado"),
            Actividad("12:30","S2",Color.parseColor("#4CAF50"),"TRX","Sábado"),
            Actividad("13:15","SC",Color.parseColor("#FFC107"),"BODY PUMP","Sábado"),
            Actividad("14:00","S1",Color.parseColor("#E91E63"),"BODY BALANCE","Sábado"),
            Actividad("14:45","PI",Color.parseColor("#03A9F4"),"TABATA","Sábado"),
            Actividad("15:30","SC",Color.parseColor("#9C27B0"),"SPINNING","Sábado"),
            Actividad("16:15","S2",Color.parseColor("#4CAF50"),"GAP","Sábado"),
            Actividad("17:00","S1",Color.parseColor("#FF5722"),"FUNCTIONAL","Sábado"),
            Actividad("17:45","SC",Color.parseColor("#03A9F4"),"BOXEO AVANZADO","Sábado"),

            // Domingo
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
        ))

        // 2️⃣ Configuramos RecyclerView
        adapter = ActividadAdapter(emptyList(), true) { act ->
            if (act.favorito) ActividadesRepository.agregar(act)
            else ActividadesRepository.eliminar(act)
        }
        b.rvTodas.layoutManager = LinearLayoutManager(requireContext())
        b.rvTodas.adapter = adapter

        // 3️⃣ Botones de filtro por día
        val botones = mapOf(
            "Lunes" to b.btnLunes,
            "Martes" to b.btnMartes,
            "Miércoles" to b.btnMiercoles,
            "Jueves" to b.btnJueves,
            "Viernes" to b.btnViernes,
            "Sábado" to b.btnSabado,
            "Domingo" to b.btnDomingo
        )

        // Función para filtrar
        fun filtrar(dia: String) {
            val filtradas = todas.filter { it.dia == dia }
            adapter = ActividadAdapter(filtradas, true) { act ->
                if (act.favorito) ActividadesRepository.agregar(act)
                else ActividadesRepository.eliminar(act)
            }
            b.rvTodas.adapter = adapter
        }

        // Llamada inicial
        filtrar("Lunes")

        // Asignar listeners
        botones.forEach { (dia, btn) ->
            btn.setOnClickListener { filtrar(dia) }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
