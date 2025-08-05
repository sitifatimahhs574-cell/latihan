package com.example.fatimah

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

        private lateinit var dbHelper: UserDatabaseHelper

        //deklarasi variable
        private lateinit var username: EditText
        private lateinit var pasword: EditText
        private lateinit var login: Button
        private lateinit var usr:String
        private lateinit var pwd:String

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            enableEdgeToEdge()
            setContentView(R.layout.activity_main)
            //memanggil widget
            dbHelper = UserDatabaseHelper(this)

            username=findViewById(R.id.Username)
            pasword=findViewById(R.id.password)
            login=findViewById(R.id.Log)
            dbHelper = UserDatabaseHelper(this)

            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
            //ketika tombol di klik
            login.setOnClickListener(){
                usr=username.text.toString()
                pwd=pasword.text.toString()


                if (dbHelper.checkUser(usr, pwd)){
                    Toast.makeText(applicationContext,"Login Berhasil", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this@MainActivity,izin_siswa::class.java))
                    finish()
                }
                else{
                    AlertDialog.Builder(this).apply {
                        setCancelable(false)
                        setMessage("Username atau Password Salah !")
                        setPositiveButton("Keluar"){
                                _,_ ->
                            finishAndRemoveTask()
                            Toast.makeText(applicationContext,"Semangat", Toast.LENGTH_SHORT).show()
                        }
                        setNegativeButton("Ulangi"){
                                dialog,_ ->
                            dialog.cancel()
                        }
                        create()
                        show()
                    }
                }
            }
        }
    }
