package com.example.myapp_bd

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private lateinit var dbHelper: DatabasOpenHelper

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        dbHelper = DatabasOpenHelper(this)
        setContent {
            addUser()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun addUser() {

    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }


    var gender by remember { mutableStateOf("") }
    val genderOptions = listOf("Male", "Female", "Other")
    var expended by remember { mutableStateOf(false) }


    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    var users by remember { mutableStateOf(dbHelper.getAllUsers()) }

    Column (modifier = Modifier.padding(50.dp)){
        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") }
        )
        TextField(
            value = lastName,
            onValueChange = { lastName = it },
            label = { Text("Last Name") }
        )
        TextField(
            value = age,
            onValueChange = { age = it },
            label = { Text("Age") }
        )
        OutlinedTextField(
            value = gender,
            onValueChange = { gender = it },
            label = { Text("Gender") },
            modifier = Modifier.width(280.dp),
            trailingIcon = {
                IconButton(onClick = { expended = !expended }){
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = null
                    )
                }
                DropdownMenu(
                    expanded = expended,
                    onDismissRequest = { expended = false }
                ) {
                    genderOptions.forEach { selectionOption ->
                        DropdownMenuItem(
                            text = { Text(selectionOption) },
                            onClick = {
                                gender = selectionOption
                                expended = false
                            }
                        )
                    }
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Phone") }
        )
        TextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") }
        )

        Button(onClick =
            {
                if (dbHelper.insertUser(name, lastName, age.toIntOrNull() ?: 0, gender, phone, email)) {
                    Toast.makeText(context, "Usuario agregado exitosamente", Toast.LENGTH_LONG).show()
                        users = dbHelper.getAllUsers()
                } else {
                    Toast.makeText(context, "Error al agregar el usuario", Toast.LENGTH_LONG).show()
                }
            }){

                Text("Agregar Usuario")
            }
            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(modifier = Modifier.fillMaxSize()){
                items(users) { user ->
                    UsersRow(user)
            }

        }
    }
}

@Composable
fun UsersRow(user: Map<String, Any>) {
    Column(modifier = Modifier.padding(8.dp).fillMaxSize()) {
        Text(text = "Name: ${user["name"]}")
        Text(text = "Last Name: ${user["last_name"]}")
        Text(text = "Age: ${user["age"]}")
        Text(text = "Gender: ${user["gender"]}")
        Text(text = "Phone: ${user["phone"]}")
        Text(text = "Email: ${user["email"]}")
        Spacer(modifier = Modifier.height(8.dp))
    }
}
