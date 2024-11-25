package com.example.remise1.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.remise1.R

@Composable
fun ConnectionScreen(
    onValidationClick: (String) -> Unit,
    connectionViewModel: ConnectionViewModel = viewModel()
) {
    val email = remember { mutableStateOf("") }
    val isValid by connectionViewModel.isValid.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            TextField(
                value = email.value,
                onValueChange = { email.value = it },
                isError = !isValid,
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    connectionViewModel.validateEmail(email.value)
                    if (isValid) {
                        onValidationClick(email.value)
                    }
                }
            ) {
                Text(stringResource(id = R.string.validation))
            }
        }

        if (!isValid) {
            Text(
                text = stringResource(id = R.string.error),
                modifier = Modifier
                    .padding(top = 4.dp)
                    .align(Alignment.Start)
            )
        }
    }
}
