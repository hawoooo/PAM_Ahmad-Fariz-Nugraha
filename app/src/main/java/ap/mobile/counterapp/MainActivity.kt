package ap.mobile.counterapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import ap.mobile.counterapp.ui.FormViewModel
import ap.mobile.counterapp.ui.theme.CounterAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CounterAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FormScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun FormScreen(modifier: Modifier = Modifier, vm: FormViewModel = viewModel()) {
    val uiState by vm.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Form Input Data", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = uiState.firstName,
            onValueChange = { vm.updateFirstName(it) },
            label = { Text("Nama Depan") },
            isError = uiState.firstNameError != null,
            modifier = Modifier.fillMaxWidth()
        )
        if (uiState.firstNameError != null) {
            Text(uiState.firstNameError!!, color = MaterialTheme.colorScheme.error)
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = uiState.lastName,
            onValueChange = { vm.updateLastName(it) },
            label = { Text("Nama Belakang") },
            isError = uiState.lastNameError != null,
            modifier = Modifier.fillMaxWidth()
        )
        if (uiState.lastNameError != null) {
            Text(uiState.lastNameError!!, color = MaterialTheme.colorScheme.error)
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = uiState.email,
            onValueChange = { vm.updateEmail(it) },
            label = { Text("Email") },
            isError = uiState.emailError != null,
            modifier = Modifier.fillMaxWidth()
        )
        if (uiState.emailError != null) {
            Text(uiState.emailError!!, color = MaterialTheme.colorScheme.error)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { vm.submitForm() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Submit")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (uiState.fullName.isNotEmpty()) {
            Text(
                "Nama Lengkap: ${uiState.fullName}",
                style = MaterialTheme.typography.bodyLarge
            )
            Text("Email: ${uiState.email}")
        }
    }
}
