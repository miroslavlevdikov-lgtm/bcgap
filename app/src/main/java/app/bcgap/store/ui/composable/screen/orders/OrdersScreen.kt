package app.bcgap.store.ui.composable.screen.orders

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import app.bcgap.store.R
import app.bcgap.store.data.entity.OrderEntity
import app.bcgap.store.ui.composable.shared.DataBasedContainer
import app.bcgap.store.ui.composable.shared.DataEmptyContent
import app.bcgap.store.ui.composable.shared.ItemsList
import app.bcgap.store.ui.state.DataUiState
import app.bcgap.store.ui.viewmodel.OrderViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun OrdersScreen(
    modifier: Modifier = Modifier,
    viewModel: OrderViewModel = koinViewModel(),
) {
    val ordersState by viewModel.ordersState.collectAsState()

    OrdersContent(
        ordersState = ordersState,
        modifier = modifier,
    )
}

@Composable
private fun OrdersContent(
    ordersState: DataUiState<List<OrderEntity>>,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {

        DataBasedContainer(
            dataState = ordersState,

            dataPopulated = {
                val orders = (ordersState as DataUiState.Populated).data

                ItemsList(
                    items = orders,
                    modifier = Modifier.fillMaxSize(),
                    itemCard = { order -> OrderItem(order) }
                )
            },

            dataEmpty = {
                DataEmptyContent(
                    primaryText = stringResource(R.string.orders_state_empty_primary_text),
                    modifier = Modifier.fillMaxSize(),
                )
            },
        )
    }
}