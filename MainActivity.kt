package com.mayank.stream

import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {
    private val auth by lazy { FirebaseAuth.getInstance() }
    private lateinit var root: LinearLayout
    private var player: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(9,9,9)
        window.navigationBarColor = android.graphics.Color.rgb(9,9,9)
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 20)
            setBackgroundColor(android.graphics.Color.rgb(9,9,9))
        }
        setContentView(root)
        if (auth.currentUser == null) showLogin() else showHome()
    }

    private fun label(text: String, size: Float, color: Int = 0xFFFFFFFF.toInt()): TextView =
        TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, 8, 0, 8)
        }

    private fun button(text: String, action: () -> Unit): Button =
        Button(this).apply {
            this.text = text
            isAllCaps = false
            setTextColor(0xFFFFFFFF.toInt())
            setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFFE50914.toInt()))
            setOnClickListener { action() }
        }

    private fun field(hintText: String, secret: Boolean = false): EditText =
        EditText(this).apply {
            hint = hintText
            setHintTextColor(0xFF888888.toInt())
            setTextColor(0xFFFFFFFF.toInt())
            setSingleLine(true)
            setPadding(16, 12, 16, 12)
            setBackgroundColor(0xFF1B1B1B.toInt())
            if (secret) inputType = android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
            else inputType = android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
        }

    private fun reset(title: String, subtitle: String) {
        root.removeAllViews()
        root.addView(label(title, 27f))
        root.addView(label(subtitle, 13f, 0xFFAAAAAA.toInt()))
    }

    private fun showLogin() {
        reset("MAYANK STREAM", "CREATED BY MAYANK • SIGN IN")
        val email = field("Email / User ID")
        val password = field("Password", true)
        root.addView(email, LinearLayout.LayoutParams(-1, 58).apply { topMargin = 24 })
        root.addView(password, LinearLayout.LayoutParams(-1, 58).apply { topMargin = 12 })
        val status = label("", 12f, 0xFFFF7777.toInt())
        root.addView(button("LOGIN") {
            val e = email.text.toString().trim()
            val p = password.text.toString()
            if (e.isBlank() || p.isBlank()) {
                status.text = "Enter your email/ID and password."
            } else {
                status.text = "Signing in..."
                auth.signInWithEmailAndPassword(e, p)
                    .addOnSuccessListener { showHome() }
                    .addOnFailureListener { status.text = "Login failed. Check ID/password or ask admin." }
            }
        }, LinearLayout.LayoutParams(-1, 54).apply { topMargin = 20 })
        root.addView(status)
        root.addView(label("Accounts are created by the admin. No public sign-up.", 11f, 0xFF777777.toInt()))
    }

    private fun showHome() {
        reset("MAYANK STREAM", "ALL LANGUAGES • CREATED BY MAYANK")
        root.addView(label("Choose a video to watch inside the app.", 14f, 0xFFBBBBBB.toInt()))
        root.addView(label("FREE DEMO VIDEO", 12f, 0xFFE50914.toInt()))
        root.addView(label("Big Buck Bunny • Sample video", 17f))
        root.addView(button("PLAY DEMO") { playDemo() },
            LinearLayout.LayoutParams(-1, 52).apply { topMargin = 8 })
        root.addView(label("PLATFORMS", 12f, 0xFFE50914.toInt()))
        val links = listOf(
            "Netflix" to "https://www.netflix.com/",
            "Prime Video" to "https://www.primevideo.com/",
            "Crunchyroll" to "https://www.crunchyroll.com/",
            "JioHotstar" to "https://www.hotstar.com/in/"
        )
        links.forEach { (name, url) ->
            root.addView(button("OPEN $name") {
                startActivity(android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(url)))
            })
        }
        root.addView(label("Paid platform subscriptions may be required. Only authorized videos can play inside this app.", 11f, 0xFF888888.toInt()))
        root.addView(button("LOG OUT") {
            releasePlayer()
            auth.signOut()
            showLogin()
        })
    }

    private fun playDemo() {
        releasePlayer()
        reset("MAYANK STREAM", "NOW PLAYING • CREATED BY MAYANK")
        val playerView = PlayerView(this)
        root.addView(playerView, LinearLayout.LayoutParams(-1, 240))
        player = ExoPlayer.Builder(this).build().also { exo ->
            playerView.player = exo
            exo.setMediaItem(MediaItem.fromUri("https://storage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"))
            exo.prepare()
            exo.playWhenReady = true
        }
        root.addView(button("BACK TO HOME") { releasePlayer(); showHome() })
    }

    private fun releasePlayer() {
        player?.release()
        player = null
    }

    override fun onStop() {
        super.onStop()
        releasePlayer()
    }
}
