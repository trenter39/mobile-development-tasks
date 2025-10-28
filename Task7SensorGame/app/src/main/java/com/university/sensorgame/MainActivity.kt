package com.university.sensorgame

import android.os.Bundle
import android.content.Context
import android.graphics.RectF
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import android.widget.FrameLayout

class MainActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var accelerometer: Sensor? = null
    private lateinit var player: View
    private lateinit var gameArea: FrameLayout
    private lateinit var tvScore: TextView
    private lateinit var btnStart: Button
    private lateinit var switchGravity: Switch
    private lateinit var target: View

    private var posX = 0f
    private var posY = 0f
    private var score = 0
    private var isGameRunning = false
    private var isInsideTarget = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        player = findViewById(R.id.player)
        gameArea = findViewById(R.id.gameArea)
        tvScore = findViewById(R.id.tvScore)
        btnStart = findViewById(R.id.btnStart)
        switchGravity = findViewById(R.id.switchGravity)
        target = findViewById(R.id.target)

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

        btnStart.setOnClickListener { startGame() }
    }

    private fun startGame() {
        if (accelerometer == null) {
            Toast.makeText(this, "Accelerometer not supported", Toast.LENGTH_SHORT).show()
            return
        }

        score = 0
        tvScore.text = "Score: $score"
        isGameRunning = true
        isInsideTarget = false
        player.visibility = View.VISIBLE

        gameArea.post {
            posX = (gameArea.width - player.width) / 2f
            posY = (gameArea.height - player.height) / 2f

            player.x= posX
            player.y = posY

            sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_GAME)
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type != Sensor.TYPE_ACCELEROMETER || !isGameRunning) return

        var deltaX = -event.values[0]
        var deltaY = event.values[1]

        if (switchGravity.isChecked) {
            deltaX = -deltaX
            deltaY = -deltaY
        }

        val speed = 3.5f
        posX += deltaX * speed
        posY += deltaY * speed

        val maxX = gameArea.width - player.width
        val maxY = gameArea.height - player.height
        posX = posX.coerceIn(0f, maxX.toFloat())
        posY = posY.coerceIn(0f, maxY.toFloat())

        player.x = posX
        player.y = posY

        checkTargetCollision()
    }

    private fun checkTargetCollision() {
        val playerRect = RectF(
            player.x,
            player.y,
            player.x + player.width,
            player.y + player.height
        )

        val targetRect = RectF(
            target.x,
            target.y,
            target.x + target.width,
            target.y + target.height
        )

        val isCurrentlyInside = RectF.intersects(playerRect, targetRect)

        if (isCurrentlyInside && isInsideTarget) {
            score++
            tvScore.text = "Score: $score"
        }

        isInsideTarget = isCurrentlyInside
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    override fun onResume() {
        super.onResume()
        if (isGameRunning) {
            accelerometer?.also {
                sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
            }
        }
    }
}
