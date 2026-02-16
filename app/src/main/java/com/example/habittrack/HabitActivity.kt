package com.example.habittrack

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.SearchView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HabitActivity : BaseActivity() {

    private lateinit var adapter: HabitAdapter
    private val habitList = mutableListOf<Habit>()
    private val displayList = mutableListOf<Habit>()

    private val REQUEST_ADD_HABIT = 1
    private val REQUEST_UPDATE_HABIT = 2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activityhabits)

        val rvHabits = findViewById<RecyclerView>(R.id.rvHabits)
        val searchView = findViewById<SearchView>(R.id.etSearch)
        val btnAddHabit = findViewById<Button>(R.id.btnAddHabit)

        val btnAbout = findViewById<Button>(R.id.btnAbout)

        // Données initiales
        habitList.addAll(
            listOf(
                Habit("Sport", false),
                Habit("Read Book", true),
                Habit("Drink Water", false)
            )
        )
        displayList.addAll(habitList)

        adapter = HabitAdapter(displayList)
        rvHabits.layoutManager = LinearLayoutManager(this)
        rvHabits.adapter = adapter

        // ➕ Ajoute ItemTouchHelper pour swipe-to-delete
        val itemTouchHelper = ItemTouchHelper(object :
            ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                return false  // Pas de drag-and-drop
            }

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    // Supprime de la liste
                    habitList.removeAt(position)
                    displayList.removeAt(position)
                    adapter.notifyItemRemoved(position)
                    // Animation simple : slide out (géré automatiquement par RecyclerView)
                }
            }
        })
        itemTouchHelper.attachToRecyclerView(rvHabits)

        // 🔍 SearchView
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                filterHabits(query ?: "")
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterHabits(newText ?: "")
                return true
            }
        })

        btnAbout.setOnClickListener {
            val intent2 = Intent(this, AboutActivity::class.java)
            startActivity(intent2)
        }

        // ➕ Add Habit
        btnAddHabit.setOnClickListener {
            val intent = Intent(this, FormActivity::class.java)
            startActivityForResult(intent, REQUEST_ADD_HABIT)
        }
    }

    private fun filterHabits(query: String) {
        displayList.clear()
        if (query.isEmpty()) {
            displayList.addAll(habitList)
        } else {
            displayList.addAll(
                habitList.filter { it.title.contains(query, ignoreCase = true) }
            )
        }
        adapter.updateList(displayList)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == REQUEST_ADD_HABIT && resultCode == Activity.RESULT_OK) {
            val newHabit = data?.getSerializableExtra("newHabit") as? Habit
            if (newHabit != null) {
                habitList.add(newHabit)       // تحديث القائمة الأصلية
                displayList.add(newHabit)     // تحديث القائمة المعروضة
                adapter.updateList(displayList)  // إعلام Adapter
            }
        }

        if (requestCode == REQUEST_UPDATE_HABIT && resultCode == Activity.RESULT_OK) {
            val updatedHabit = data?.getSerializableExtra("updatedHabit") as? Habit
            val position = data?.getIntExtra("position", -1) ?: -1
            if (updatedHabit != null && position != -1) {
                habitList[position] = updatedHabit
                displayList[position] = updatedHabit
                adapter.updateList(displayList)
            }
        }
    }
}