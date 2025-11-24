package com.arv.estadojetpack

data class WellnessTask (val id:Int,val label:String)
fun getWellnessTasks()=List(30) { i-> WellnessTask(i,"Tarea # $i") }