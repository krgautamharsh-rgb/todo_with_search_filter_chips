package com.example.newtodo.domain.model

data class Todo(
    val id : Int = 0,
    val task : String,
    val status : Status = Status.ACTIVE,
)


enum class Status {
    ACTIVE,
    COMPLETED,
    UNKNOWN;

   companion object {
       fun fromValues(status : String) : Status {
           return Status.entries.find { it.name == status } ?: UNKNOWN
       }
   }
}