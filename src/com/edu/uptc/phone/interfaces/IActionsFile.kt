package com.edu.uptc.phone.interfaces

interface IActionsFile {
    fun loadFile()
    fun dumpFile(append: Boolean = false)
}