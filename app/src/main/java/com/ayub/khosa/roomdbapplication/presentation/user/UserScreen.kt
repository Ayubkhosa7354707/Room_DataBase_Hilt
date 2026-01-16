package com.ayub.khosa.roomdbapplication.presentation.user

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.MutableLiveData
import com.ayub.khosa.roomdbapplication.data.local.model.User
import com.ayub.khosa.roomdbapplication.utils.PrintLogs

@Composable
fun UserScreen(viewModel: UserViewModel, modifier: Modifier = Modifier) {




    val userList: MutableState<List<User>> = viewModel.userList


    LaunchedEffect(Unit) {
        // Perform one-time data fetching
        viewModel.getAllUsers()
    }

    var is_list by rememberSaveable { mutableStateOf(false) }

    var first_name by rememberSaveable { mutableStateOf("") }
    var last_name by rememberSaveable { mutableStateOf("") }
    Column(modifier = modifier.padding(top = 80.dp, start = 10.dp, end = 10.dp)) {
        Text(
            modifier = Modifier
                .clickable {
                    PrintLogs.printInfo("Welcome to Room Db")
                }
                .padding(10.dp)
                .fillMaxWidth(),
            text = "Welcome to Room Db",
            color = Color.Blue, fontSize = 15.sp,
        )
        OutlinedTextField(
            value = first_name, singleLine = true,
            onValueChange = { newText -> first_name = newText },
            label = { Text("Enter first_name") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(
            value = last_name, singleLine = true,
            onValueChange = { newText -> last_name = newText },
            label = { Text("Enter Last_name") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(10.dp))


        Button(
            onClick = {
                viewModel.addUser(User(firstName = first_name, lastName = last_name))
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = first_name.isNotEmpty() && last_name.isNotEmpty()
        ) {
            Text(text = "Add User")
        }
        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                viewModel.getAllUsers()
                PrintLogs.printInfo("userList Size "+viewModel.userList.value.size.toString())
            },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(text = "Get DB")
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = {
                PrintLogs.printInfo("userList Size "+viewModel.userList.value.size.toString())

                if(is_list){
                    is_list =false
                }else{
                    is_list =true
                }
            },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(text = "Get userList size ")
        }
        Spacer(modifier = Modifier.height(10.dp))
            if(is_list==true){
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .background(Color.LightGray),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    items(userList.value) { user ->
                        MyUser(user, onClick = { userClicked ->
                            viewModel.deleteUser(userClicked)
                        })
                    }
                }
            }
    }
}

@Composable
fun MyUser(user: User, onClick: (User) -> Unit) {

    Card(
        modifier = Modifier
            .fillMaxSize()
            .clickable { onClick(user) }
            .padding(vertical = 2.dp),

        ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 4.dp),
            ) {
            Text( text = "First Name: ${user.firstName}",)
            Text( text = "Last Name: ${user.lastName}"   )

        }
    }

}


