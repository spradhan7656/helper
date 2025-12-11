package com.example.helpertesting

import android.annotation.SuppressLint
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.RectF
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat.enableEdgeToEdge
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var overlay: FrameLayout
    private lateinit var tipText: TextView

    private lateinit var homeButton: View
    private lateinit var statsButton: View
    private lateinit var profileButton: View

    private var tipIndex = 0

    private val tips = listOf(
        "This is your Home Button",
        "This is your Stats Button",
        "This is your Profile Button"
    )

    private lateinit var adapter: MyAdapter
    private val targets = mutableListOf<View>()
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        adapter = MyAdapter(listOf("One", "Two", "Three", "Four" ,"Five", "Two", "Three", "Four" ,"Five" ))

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        findViewById<Button>(R.id.btnGetSelected).setOnClickListener {
            val selected = adapter.getSelectedItems()

            Toast.makeText(this, selected.toString(), Toast.LENGTH_SHORT).show()
        }
//        homeButton = findViewById(R.id.homeButton)
//        statsButton = findViewById(R.id.statsButton)
//        profileButton = findViewById(R.id.profileButton)
//
//        overlay = layoutInflater.inflate(R.layout.overlay_tutorial, null) as FrameLayout
//        tipText = overlay.findViewById(R.id.tipText)
//
//        addContentView(
//            overlay,
//            ViewGroup.LayoutParams(
//                ViewGroup.LayoutParams.MATCH_PARENT,
//                ViewGroup.LayoutParams.MATCH_PARENT
//            )
//        )
//
//        targets.add(homeButton)
//        targets.add(statsButton)
//        targets.add(profileButton)
//
//        overlay.findViewById<Button>(R.id.nextBtn).setOnClickListener {
//            gotoNextTip()
//        }
//
//        overlay.findViewById<Button>(R.id.prevBtn).setOnClickListener {
//            gotoPrevTip()
//        }
//
//        startTutorial()
    }
    private fun startTutorial() {
        overlay.visibility = View.VISIBLE
        showTip()
    }

    private fun gotoNextTip() {
        if (tipIndex < tips.lastIndex) {
            tipIndex++
            showTip()
        } else {
            overlay.visibility = View.GONE
        }
    }

    private fun gotoPrevTip() {
        if (tipIndex > 0) {
            tipIndex--
            showTip()
        }
    }

    private fun showTip() {
        val target = targets[tipIndex]
        tipText.text = tips[tipIndex]

        overlay.setWillNotDraw(false)
        overlay.addOnLayoutChangeListener { _, _, _, _, _, _, _, _, _ ->
            overlay.invalidate()
        }

        overlay.setLayerType(View.LAYER_TYPE_HARDWARE, null)

        overlay.background = object : Drawable() {
            override fun draw(canvas: Canvas) {

                val paint = Paint().apply {
                    color = Color.parseColor("#99000000")
                }

                // Draw dark background
                canvas.drawRect(0f, 0f, canvas.width.toFloat(), canvas.height.toFloat(), paint)

                // Highlight (hole)
                val loc = IntArray(2)

                // FIX: Correct coordinate system
                target.getLocationInWindow(loc)

                val left = loc[0].toFloat()
                val top = loc[1].toFloat()
                val right = left + target.width
                val bottom = top + target.height

                paint.xfermode = PorterDuffXfermode(PorterDuff.Mode.CLEAR)

                canvas.drawRoundRect(
                    RectF(left, top, right, bottom),
                    40f, 40f, paint
                )
            }

            override fun setAlpha(alpha: Int) {}
            override fun getOpacity(): Int = PixelFormat.TRANSLUCENT
            override fun setColorFilter(colorFilter: ColorFilter?) {}
        }
    }


    private fun getStatusBarHeight(): Int {
        val resId = resources.getIdentifier("status_bar_height", "dimen", "android")
        return if (resId > 0) resources.getDimensionPixelSize(resId) else 0
    }
}