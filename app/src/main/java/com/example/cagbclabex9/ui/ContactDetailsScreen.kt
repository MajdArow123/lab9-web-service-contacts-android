package com.example.cagbclabex9.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.cagbclabex9.model.User
import com.example.cagbclabex9.network.RetrofitInstance

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactDetailsScreen(userId: Int?, onBack: () -> Unit) {
    var user by remember { mutableStateOf<User?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var loading by remember { mutableStateOf(true) }

    LaunchedEffect(userId) {
        if (userId == null) {
            errorMessage = "Invalid user ID."
            loading = false
            return@LaunchedEffect
        }
        try {
            user = RetrofitInstance.api.getUser(userId)
        } catch (e: Exception) {
            errorMessage = e.message ?: "Unable to load contact."
        } finally {
            loading = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Contact Details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            val currentUser = user
            when {
                loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                errorMessage != null -> {
                    Text(
                        text = "Error: $errorMessage",
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp)
                    )
                }

                currentUser != null -> {
                    ContactDetails(user = currentUser)
                }
            }
        }
    }
}

@Composable
fun ContactDetails(user: User, modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(text = user.name, style = MaterialTheme.typography.headlineMedium)

        DetailRow(label = "ID", value = user.id.toString())
        DetailRow(label = "Username", value = user.username)
        DetailRow(label = "Email", value = user.email)

        Column {
            Text(
                text = "Phone",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = user.phone,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.clickable { dialPhoneNumber(context, user.phone) }
            )
        }

        DetailRow(label = "Website", value = user.website)

        HorizontalDivider()

        Text(text = "Address", style = MaterialTheme.typography.titleMedium)
        DetailRow(label = "Street", value = user.address.street)
        DetailRow(label = "Suite", value = user.address.suite)
        DetailRow(label = "City", value = user.address.city)
        DetailRow(label = "Zip code", value = user.address.zipcode)
        DetailRow(label = "Latitude", value = user.address.geo.lat)
        DetailRow(label = "Longitude", value = user.address.geo.lng)

        HorizontalDivider()

        Text(text = "Company", style = MaterialTheme.typography.titleMedium)
        DetailRow(label = "Name", value = user.company.name)
        DetailRow(label = "Catch phrase", value = user.company.catchPhrase)
        DetailRow(label = "Business", value = user.company.bs)
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold
        )
        Text(text = value)
    }
}

fun dialPhoneNumber(context: Context, phoneNumber: String) {
    val uri = Uri.parse("tel:$phoneNumber")
    val intent = Intent(Intent.ACTION_DIAL, uri)
    if (intent.resolveActivity(context.packageManager) != null) {
        context.startActivity(intent)
    }
}
