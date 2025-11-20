package com.example.a20112025_mob_2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a20112025_mob_2.adapters.MyRecyclerViewAdapter
import com.example.a20112025_mob_2.databinding.ActivityMainBinding
import com.example.a20112025_mob_2.models.Email

class MainActivity : AppCompatActivity() {

    private lateinit var binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = MyRecyclerViewAdapter()
        binding.myRecyclerView.adapter = adapter
        binding.myRecyclerView.layoutManager = LinearLayoutManager(this@MainActivity)

        adapter.submitList(getData())

    }

    private fun getData(): MutableList<Email> {
        return mutableListOf(
            Email("user1","","this is the email i sent To you","https://images.unsplash.com/photo-1546636889-ba9fdd63583e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user2","subject 2","this is you","https://images.unsplash.com/photo-1510265236892-329bfd7de7a1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user3","subject 3","this is you, this is youthis is youthis is youthis is youthis is youthis is youthis is youthis is you","https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user4","subject 4","this","https://images.unsplash.com/photo-1493515322954-4fa727e97985?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTl8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user1","","this is the email i sent To you","https://images.unsplash.com/photo-1546636889-ba9fdd63583e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user2","subject 2","this is you","https://images.unsplash.com/photo-1510265236892-329bfd7de7a1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user3","subject 3","this is you, this is youthis is youthis is youthis is youthis is youthis is youthis is youthis is you","https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user4","subject 4","this","https://images.unsplash.com/photo-1493515322954-4fa727e97985?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTl8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user1","","this is the email i sent To you","https://images.unsplash.com/photo-1546636889-ba9fdd63583e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user2","subject 2","this is you","https://images.unsplash.com/photo-1510265236892-329bfd7de7a1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user3","subject 3","this is you, this is youthis is youthis is youthis is youthis is youthis is youthis is youthis is you","https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user4","subject 4","this","https://images.unsplash.com/photo-1493515322954-4fa727e97985?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTl8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user1","","this is the email i sent To you","https://images.unsplash.com/photo-1546636889-ba9fdd63583e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user2","subject 2","this is you","https://images.unsplash.com/photo-1510265236892-329bfd7de7a1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user3","subject 3","this is you, this is youthis is youthis is youthis is youthis is youthis is youthis is youthis is you","https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user4","subject 4","this","https://images.unsplash.com/photo-1493515322954-4fa727e97985?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTl8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user1","","this is the email i sent To you","https://images.unsplash.com/photo-1546636889-ba9fdd63583e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user2","subject 2","this is you","https://images.unsplash.com/photo-1510265236892-329bfd7de7a1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user3","subject 3","this is you, this is youthis is youthis is youthis is youthis is youthis is youthis is youthis is you","https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user4","subject 4","this","https://images.unsplash.com/photo-1493515322954-4fa727e97985?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTl8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user1","","this is the email i sent To you","https://images.unsplash.com/photo-1546636889-ba9fdd63583e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user2","subject 2","this is you","https://images.unsplash.com/photo-1510265236892-329bfd7de7a1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user3","subject 3","this is you, this is youthis is youthis is youthis is youthis is youthis is youthis is youthis is you","https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user4","subject 4","this","https://images.unsplash.com/photo-1493515322954-4fa727e97985?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTl8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user1","","this is the email i sent To you","https://images.unsplash.com/photo-1546636889-ba9fdd63583e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user2","subject 2","this is you","https://images.unsplash.com/photo-1510265236892-329bfd7de7a1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user3","subject 3","this is you, this is youthis is youthis is youthis is youthis is youthis is youthis is youthis is you","https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user4","subject 4","this","https://images.unsplash.com/photo-1493515322954-4fa727e97985?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTl8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user1","","this is the email i sent To you","https://images.unsplash.com/photo-1546636889-ba9fdd63583e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user2","subject 2","this is you","https://images.unsplash.com/photo-1510265236892-329bfd7de7a1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user3","subject 3","this is you, this is youthis is youthis is youthis is youthis is youthis is youthis is youthis is you","https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user4","subject 4","this","https://images.unsplash.com/photo-1493515322954-4fa727e97985?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTl8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user1","","this is the email i sent To you","https://images.unsplash.com/photo-1546636889-ba9fdd63583e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user2","subject 2","this is you","https://images.unsplash.com/photo-1510265236892-329bfd7de7a1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user3","subject 3","this is you, this is youthis is youthis is youthis is youthis is youthis is youthis is youthis is you","https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user4","subject 4","this","https://images.unsplash.com/photo-1493515322954-4fa727e97985?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTl8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user1","","this is the email i sent To you","https://images.unsplash.com/photo-1546636889-ba9fdd63583e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user2","subject 2","this is you","https://images.unsplash.com/photo-1510265236892-329bfd7de7a1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user3","subject 3","this is you, this is youthis is youthis is youthis is youthis is youthis is youthis is youthis is you","https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user4","subject 4","this","https://images.unsplash.com/photo-1493515322954-4fa727e97985?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTl8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user1","","this is the email i sent To you","https://images.unsplash.com/photo-1546636889-ba9fdd63583e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user2","subject 2","this is you","https://images.unsplash.com/photo-1510265236892-329bfd7de7a1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user3","subject 3","this is you, this is youthis is youthis is youthis is youthis is youthis is youthis is youthis is you","https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user4","subject 4","this","https://images.unsplash.com/photo-1493515322954-4fa727e97985?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTl8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user1","","this is the email i sent To you","https://images.unsplash.com/photo-1546636889-ba9fdd63583e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user2","subject 2","this is you","https://images.unsplash.com/photo-1510265236892-329bfd7de7a1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user3","subject 3","this is you, this is youthis is youthis is youthis is youthis is youthis is youthis is youthis is you","https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user4","subject 4","this","https://images.unsplash.com/photo-1493515322954-4fa727e97985?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTl8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user1","","this is the email i sent To you","https://images.unsplash.com/photo-1546636889-ba9fdd63583e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user2","subject 2","this is you","https://images.unsplash.com/photo-1510265236892-329bfd7de7a1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user3","subject 3","this is you, this is youthis is youthis is youthis is youthis is youthis is youthis is youthis is you","https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user4","subject 4","this","https://images.unsplash.com/photo-1493515322954-4fa727e97985?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTl8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user1","","this is the email i sent To you","https://images.unsplash.com/photo-1546636889-ba9fdd63583e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user2","subject 2","this is you","https://images.unsplash.com/photo-1510265236892-329bfd7de7a1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user3","subject 3","this is you, this is youthis is youthis is youthis is youthis is youthis is youthis is youthis is you","https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user4","subject 4","this","https://images.unsplash.com/photo-1493515322954-4fa727e97985?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTl8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user1","","this is the email i sent To you","https://images.unsplash.com/photo-1546636889-ba9fdd63583e?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user2","subject 2","this is you","https://images.unsplash.com/photo-1510265236892-329bfd7de7a1?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8c3RyZWV0fGVufDB8fDB8fHwy"),
            Email("user3","subject 3","this is you, this is youthis is youthis is youthis is youthis is youthis is youthis is youthis is you","https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),
            Email("user4","subject 4","this","https://images.unsplash.com/photo-1493515322954-4fa727e97985?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTl8fHN0cmVldHxlbnwwfHwwfHx8Mg%3D%3D"),

        )
    }
}