package com.example.jsonobjectrequest

import android.media.MediaCodec
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.example.jsonobjectrequest.databinding.ActivityMainBinding
import org.json.JSONObject

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btn.setOnClickListener {
            var queue = Volley.newRequestQueue(this)
            var url = "https://arsarkar.xyz/SMR_practices/object1_post.php"

            var jsonObject = JSONObject()
            jsonObject.put("name", binding.edit1.text.toString())
            jsonObject.put("number", binding.edit2.text.toString())
            jsonObject.put("email", binding.edit3.text.toString())


            var objectRequest =
                JsonObjectRequest(Request.Method.POST, url, jsonObject, { respones ->

                    binding.text1.text = respones.toString()

                }, { error ->

                })


            queue.add(objectRequest)


        }


    }
}