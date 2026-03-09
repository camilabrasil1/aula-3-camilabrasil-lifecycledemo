package com.example.aula_3_lifecycledemo

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.graphics.Color

class MainActivity : AppCompatActivity() {

    //Definindo os atributos:

    private val TAG = "logLifecycleDemo"
    private lateinit var tvLog: TextView
    private var logText = ""


    //atributos do exercicio 2
    private lateinit var tvContador: TextView
    private lateinit var btnIncrementar: Button
    private lateinit var btnReset: Button
    private lateinit var btnDecrementar: Button

    private var contador: Int = 0

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("contador", contador)
    }

    //Criando a função atualizar UI
    fun atualizarUI() {
        tvContador.text = contador.toString()
        tvContador.setTextColor(
            when {
                contador > 0 -> Color.GREEN
                contador < 0 -> Color.RED
                else -> Color.GRAY
            }
        )
    }

    //Ponto de partida do app. Aqui estou ligando p código ao layout
    //preparando os componentes da tela para dar um uso a eles
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //define qual arquivo xml a tela vai puxar
        setContentView(R.layout.activity_main)

        //Exercício 2 - Salvamento da contagem de rotação
        //Inicializando as views

        tvContador = findViewById(R.id.tvContador)
        btnIncrementar = findViewById(R.id.btnIncrementar)
        btnDecrementar = findViewById(R.id.btnDecrementar)
        btnReset = findViewById(R.id.btnReset)

        //Ex2 restaurar estado
        contador = savedInstanceState?.getInt("contador") ?: 0
        atualizarUI()

        btnIncrementar.setOnClickListener {
            contador++
            atualizarUI()
        }
        btnDecrementar.setOnClickListener {
            contador--
            atualizarUI()
        }
        btnReset.setOnClickListener {
            contador = 0
            atualizarUI()
        }

        //Ex2 outras funções


        //Conecta a variável tvLog ao componente de texto pelo ID
        tvLog = findViewById(R.id.tvLog)

        //registra o "nascimento do app chamando a função de log personalizada
        addLog("onCreate")
    }



    //Definindo funções do ciclo de vida de um app

    //Iniciando o ciclo de vida, o 1ºstart no app
    override fun onStart(){
        super.onStart()
        addLog("onStart")
    }

    //parte em que o usuário interage diretamente com as coisinhas do app
    override fun onResume() {
        super.onResume()
        addLog("onResume")
    }

    //aparece algo na tela (ex: notificação ou ligação) que o app fica pausado
    //mas ainda está lá, esperando o usuário voltar para retornar a parte de
    //interações
    override fun onPause() {
        super.onPause()
        addLog("onPause")
    }

    //quando o usuário sai do app e vai pra outro, ele fica "escondido"
    override fun onStop() {
        super.onStop()
        addLog("onStop")
    }

    //quando o usuário volta para o 1º app que havia saido
    override fun onRestart() {
        super.onRestart()
        addLog("onRestart")
    }

    //quando o usuário fecha de vez o aplicativo, encerrando o programa
    //ele meio que "se desmonta"
    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy")
    }

    //criando a função personalizada para fazer as coisinhas
    //aparecerem na tela
    private fun addLog(method: String){
        logText += "$method -> "
        tvLog.text = logText
        Log.d(TAG, method)
    }
}