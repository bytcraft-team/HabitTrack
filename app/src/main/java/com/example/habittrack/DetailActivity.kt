package com.example.habittrack

import android.animation.ObjectAnimator
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.animation.DecelerateInterpolator
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DetailActivity : BaseActivity() {

    private lateinit var tvDetailTitle: TextView
    private lateinit var tvDetailStatus: TextView
    private lateinit var pbProgress: ProgressBar
    private lateinit var rvTasks: RecyclerView

    private var habit: Habit? = null
    private lateinit var taskAdapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Views
        tvDetailTitle = findViewById(R.id.tvDetailTitle)
        tvDetailStatus = findViewById(R.id.tvDetailStatus)
        pbProgress = findViewById(R.id.pbProgress)
        rvTasks = findViewById(R.id.rvTasks)


        habit = intent.getSerializableExtra("habit") as? Habit

        habit?.let {
            updateUI(animated = false)
            setupTasks()
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                val resultIntent = Intent().apply {
                    putExtra("updatedHabit", habit)
                    putExtra("position", intent.getIntExtra("position", -1))
                }
                setResult(Activity.RESULT_OK, resultIntent)
                finish()
            }
        })
    }

    private fun setupTasks() {
        taskAdapter = TaskAdapter(habit!!.tasks) {
            updateProgress()
        }
        rvTasks.layoutManager = LinearLayoutManager(this)
        rvTasks.adapter = taskAdapter
    }

    private fun updateProgress() {
        val oldProgress = habit!!.progress

        val totalTasks = habit!!.tasks.size
        if (totalTasks > 0) {
            val doneTasks = habit!!.tasks.count { it.done }
            habit!!.progress = (doneTasks * 100) / totalTasks
            habit!!.done = habit!!.progress == 100
        } else {
            habit!!.progress = 0
            habit!!.done = false
        }

        animateProgress(oldProgress, habit!!.progress)
        updateUI(animated = true)
    }

    private fun updateUI(animated: Boolean) {
        habit?.let {
            tvDetailTitle.text = it.title


            tvDetailStatus.text =
                if (it.done) "Statut : Terminée✅\n" else "Statut : En cours⏳\n"

            if (animated) {
                tvDetailStatus.alpha = 0f
                tvDetailStatus.animate()
                    .alpha(1f)
                    .setDuration(300)
                    .start()
            }

            pbProgress.progress = it.progress
        }
    }

    private fun animateProgress(from: Int, to: Int) {
        val animator = ObjectAnimator.ofInt(pbProgress, "progress", from, to)
        animator.duration = 600
        animator.interpolator = DecelerateInterpolator()
        animator.start()
    }
}

