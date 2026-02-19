package com.example.contactapp.ui_layer.screen

import android.content.Intent
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.contactapp.ui_layer.viewModel.ContactAppViewModel
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.contactapp.ui_layer.navigation.AddEditScreen
import com.example.contactapp.ui_layer.state.ContactState

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreenUI(navController: NavController, viewModel: ContactAppViewModel = hiltViewModel() , state: ContactState) {

    val context = LocalContext.current
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate(AddEditScreen) }) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add")
            }
        },
        modifier = Modifier.background(MaterialTheme.colorScheme.background),
        containerColor = MaterialTheme.colorScheme.background
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(it)
        ) {
            items(state.contactList) {
                Card(
//

                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .padding(horizontal = 10.dp)
                        .combinedClickable(
                            onClick = {
//                                navController.navigate(AddEditScreen)
                            },
                            onDoubleClick = {
                                state.id.value = it.id
                                state.name.value = it.name
                                state.email.value = it.email
                                state.phoneNumber.value = it.phoneNumber
                                state.dob.value = it.dob
                                state.image.value = it.image
                                navController.navigate(AddEditScreen)

                                Log.d("TAG", "HomeScreenUI: ${it.id}")

                            },
                            onLongClick = {
                                val callIntent = Intent(Intent.ACTION_CALL)
                                callIntent.setData(Uri.parse("tel:${it.phoneNumber}"))

                                context.startActivity(callIntent)
                            }

                        ),

                    ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(10.dp)
                    ) {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            if (it.image == null) {
                                val test = it.name.split(" ", ignoreCase = false)
                                val test2 = test.filter { it.isNotBlank() }
                                val abc = test2.map { it.first() }
                                Text(text = abc.joinToString(separator = ""))


                            } else {
                                Image(
                                    bitmap = BitmapFactory.decodeByteArray(
                                        it.image,
                                        0,
                                        it.image.size
                                    ).asImageBitmap(), contentDescription = null,
                                    modifier = Modifier.size(40.dp)
                                )
                            }
                            Column {
                                Text(text = it.name)
                                Text(text = it.phoneNumber)
                                Text(text = it.email)
                            }
                            Icon(
                                imageVector = Icons.Rounded.Delete,
                                contentDescription = null,
                                modifier = Modifier.clickable {
                                    viewModel.state.value.id.value = it.id
                                    viewModel.state.value.name.value = it.name
                                    viewModel.state.value.email.value = it.email
                                    viewModel.state.value.phoneNumber.value = it.phoneNumber
                                    viewModel.state.value.dob.value = it.dob
                                    viewModel.state.value.image.value = it.image
                                    Log.d("TAG", "HomeScreenUI: ${it.id}")
                                    viewModel.deleteContact()
                                })
                        }
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}