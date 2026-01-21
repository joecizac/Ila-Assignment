package com.ila.assignment.presentation.home.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ila.assignment.R
import com.ila.assignment.domain.model.Statistics
import com.ila.assignment.presentation.theme.Dimens

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsBottomSheet(
    statistics: Statistics?,
    onDismissRequest: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState()

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .padding(bottom = 24.dp)
        ) {
            Text(
                text = stringResource(id = R.string.txt_stats),
                fontSize = Dimens.TextSizeStatsTitle,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = stringResource(id = R.string.txt_label_page_item_count),
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(Dimens.SpacingMedium))

            Text(
                text = statistics?.totalItemCount?.toString()
                    ?: stringResource(id = R.string.txt_loading),
                fontSize = Dimens.TextSizeContent,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(Dimens.SpacingLarge))

            Text(
                text = stringResource(id = R.string.txt_label_page_top_chars),
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(Dimens.SpacingMedium))

            val topCharsText =
                statistics?.topCharacters?.joinToString(separator = "\n") { (char, count) ->
                    "'$char' = $count"
                } ?: stringResource(id = R.string.txt_loading)

            val finalText =
                if (statistics != null && statistics.topCharacters.isEmpty()) stringResource(R.string.txt_placeholder_no_data) else topCharsText

            Text(
                text = finalText,
                fontSize = Dimens.TextSizeContent,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(Dimens.SpacingXLarge))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StatisticsBottomSheetPreview() {
    StatisticsBottomSheet(
        Statistics(
            5,
            listOf(Pair('A', 4), Pair('B', 2), Pair('C', 1))
        ),
        {}
    )
}
