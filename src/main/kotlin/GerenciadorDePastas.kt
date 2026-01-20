package org.example

import java.io.File
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object GerenciadorDePastas {

    var pastaAtual = "Downloads"

    fun criarPastaAudit(){
        val username = readln()
        val dataHora = LocalDateTime.now()
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss")
        val nomePasta = username + dataHora.format(formatter)

        val homeDoUsuario = System.getProperty("user.home")
        val caminhoBase = "$homeDoUsuario/Downloads/$nomePasta"

        val diretorio = File(caminhoBase)

        if(!diretorio.exists()) {
            diretorio.mkdirs()
            println("Pasta evidenciada criada em: $caminhoBase")
        }

        criarPastaSistema1(diretorio)
    }

    fun criarPastaSistema1(diretorioExists: File){

        val caminhoBase = "$diretorioExists/sistema1"
        val diretorio = File(caminhoBase)

        if(!diretorio.exists()) {
            diretorio.mkdirs()
            println("Pasta evidenciada em: $caminhoBase")
        }

    }

}