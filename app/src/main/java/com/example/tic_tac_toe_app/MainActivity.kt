package com.example.tic_tac_toe_app

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.tic_tac_toe_app.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    enum class Turn {
        NOUGHT,
        CROSS
    }

    private var firstTurn = Turn.CROSS
    private var currentTurn = Turn.CROSS

    private var crossesScore = 0
    private var noughtsScore = 0

    private val boardList = mutableListOf<Button>()
    private lateinit var binding: ActivityMainBinding

    companion object {
        const val NOUGHT = "O"
        const val CROSS = "X"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initBoard()
        setTurnLabel()
    }

    private fun initBoard() {
        boardList.addAll(
            listOf(
                binding.a1, binding.a2, binding.a3,
                binding.b1, binding.b2, binding.b3,
                binding.c1, binding.c2, binding.c3
            )
        )
    }

    fun boardTapped(view: View) {
        if (view !is Button) return

        if (view.text != "") return

        addToBoard(view)

        if (checkForVictory(NOUGHT)) {
            noughtsScore++
            result("Noughts win!")
        } else if (checkForVictory(CROSS)) {
            crossesScore++
            result("Crosses win!")
        } else if (fullBoard()) {
            result("Draw!")
        }
    }

    private fun addToBoard(button: Button) {
        button.text = if (currentTurn == Turn.NOUGHT) NOUGHT else CROSS
        currentTurn = if (currentTurn == Turn.NOUGHT) Turn.CROSS else Turn.NOUGHT
        setTurnLabel()
    }

    private fun checkForVictory(symbol: String): Boolean {
        val b = binding

        return (match(b.a1, symbol) && match(b.a2, symbol) && match(b.a3, symbol)) ||
                (match(b.b1, symbol) && match(b.b2, symbol) && match(b.b3, symbol)) ||
                (match(b.c1, symbol) && match(b.c2, symbol) && match(b.c3, symbol)) ||

                (match(b.a1, symbol) && match(b.b1, symbol) && match(b.c1, symbol)) ||
                (match(b.a2, symbol) && match(b.b2, symbol) && match(b.c2, symbol)) ||
                (match(b.a3, symbol) && match(b.b3, symbol) && match(b.c3, symbol)) ||

                (match(b.a1, symbol) && match(b.b2, symbol) && match(b.c3, symbol)) ||
                (match(b.a3, symbol) && match(b.b2, symbol) && match(b.c1, symbol))
    }

    private fun match(button: Button, symbol: String) = button.text == symbol

    private fun fullBoard(): Boolean {
        return boardList.none { it.text == "" }
    }

    private fun result(title: String) {
        val message = "\nNoughts: $noughtsScore\nCrosses: $crossesScore"

        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("Reset") { _, _ -> resetBoard() }
            .setCancelable(false)
            .show()
    }

    private fun resetBoard() {
        boardList.forEach { it.text = "" }

        firstTurn = if (firstTurn == Turn.NOUGHT) Turn.CROSS else Turn.NOUGHT
        currentTurn = firstTurn
        setTurnLabel()
    }

    private fun setTurnLabel() {
        val turnText = if (currentTurn == Turn.CROSS) "Turn $CROSS" else "Turn $NOUGHT"
        binding.turnTv.text = turnText
    }
}
