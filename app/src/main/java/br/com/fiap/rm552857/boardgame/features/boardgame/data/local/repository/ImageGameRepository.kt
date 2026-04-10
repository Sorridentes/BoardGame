package br.com.fiap.rm552857.boardgame.features.boardgame.data.local.repository

import br.com.fiap.rm552857.boardgame.R

val DUNGEORUMMY = R.drawable.dungeo_rummy
val ENDEAVOR = R.drawable.endeavor
val LUNAR = R.drawable.lunar
val MONOPOLY = R.drawable.monopoly
val QUARTZ = R.drawable.quartz

fun getAllImg(): List<Int> {
    return listOf(
        DUNGEORUMMY,
        ENDEAVOR,
        LUNAR,
        MONOPOLY,
        QUARTZ
    )
}
