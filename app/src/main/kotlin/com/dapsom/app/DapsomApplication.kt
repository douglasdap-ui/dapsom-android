package com.dapsom.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/** Ponto de entrada da aplicação e raiz do grafo de dependências do Hilt. */
@HiltAndroidApp
class DapsomApplication : Application()
