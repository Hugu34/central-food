package mx.com.dmi.centralfood.activities

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import mx.com.dmi.centralfood.R
import com.google.android.gms.security.ProviderInstaller

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Install security provider to fix "Chain validation failed" on older devices
        updateSecurityProvider()

        Handler(Looper.getMainLooper()).postDelayed({
            showLogin()
        }, 3000)
    }

    private fun updateSecurityProvider() {
        ProviderInstaller.installIfNeededAsync(this, object : ProviderInstaller.ProviderInstallListener {
            override fun onProviderInstalled() {
                Log.d("MainActivity", "Security provider installed successfully")
            }

            override fun onProviderInstallFailed(errorCode: Int, recoveryIntent: Intent?) {
                Log.e("MainActivity", "Security provider installation failed with error code: $errorCode")
            }
        })
    }

    private fun showLogin() {
        val intent = Intent(this@MainActivity, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}