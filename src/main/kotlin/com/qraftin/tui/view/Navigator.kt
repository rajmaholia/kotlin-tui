package com.qraftin.tui.view

object Navigator {
    val history = mutableListOf<View>()
    var nesting = -1

    fun next(view: View) : Navigator {
        history.add(view)
        nesting++
        view.draw()
        return this
    }

    fun current() = history[history.lastIndex]

    fun back() : Navigator {
        current().close()
        val lastI = history.lastIndex
        history.removeAt(lastI)
        nesting--
        if(history.isNotEmpty())
                current().draw()
        return this
    }
}