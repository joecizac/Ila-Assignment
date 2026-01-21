package com.ila.assignment.presentation.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ila.assignment.R
import com.ila.assignment.domain.model.CategoryItem
import com.ila.assignment.presentation.theme.Dimens

@Composable
fun CategoryItemRow(item: CategoryItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.SpacingMedium, vertical = Dimens.SpacingSmall),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.SpacingMedium),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(
                    id = item.imageResId ?: R.drawable.ic_launcher_background
                ),
                contentDescription = null,
                modifier = Modifier
                    .size(Dimens.SizeListIcon)
                    .clip(RoundedCornerShape(12.dp))
            )

            Spacer(modifier = Modifier.width(Dimens.SpacingLarge))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.title,
                    fontSize = Dimens.TextSizeTitle,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(Dimens.SpacingSmall))
                Text(
                    text = item.subtitle,
                    fontSize = Dimens.TextSizeSubtitle,
                    color = Color.Gray
                )
            }
        }
    }
}

fun LazyListScope.categoryItemList(
    items: List<CategoryItem>,
    isEmpty: Boolean
) {
    if (isEmpty) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(Dimens.SpacingXLarge),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.txt_placeholder_no_data),
                    textAlign = TextAlign.Center,
                    fontSize = Dimens.TextSizeSubtitle,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
    } else {
        items(items, key = { it.id }) { item ->
            CategoryItemRow(item = item)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CategoryItemRowPreview() {
    CategoryItemRow(CategoryItem(1, "Title", "Subtitle", R.drawable.ic_cars))
}