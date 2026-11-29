package com.officeworks

import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.officeworks.BuildConfig
import com.officeworks.data.Product
import com.officeworks.ui.CataloguePage
import com.officeworks.ui.CatalogueViewModel
import com.officeworks.ui.theme.OfficeWorksTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.URL
import java.util.concurrent.ConcurrentHashMap

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val viewModel: CatalogueViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OfficeWorksTheme(dynamicColor = false) {
                Surface(Modifier.fillMaxSize(), color = Color(0xFFF8F7F4)) {
                    CatalogueApp(viewModel)
                }
            }
        }
    }
}

@Composable
private fun CatalogueApp(state: CatalogueViewModel) {
    LaunchedEffect(Unit) { state.loadHome() }

    val showBottomBar = state.page in setOf(CataloguePage.HOME, CataloguePage.CATEGORIES, CataloguePage.SEARCH)
    Scaffold(
        containerColor = Color(0xFFF8F7F4),
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(containerColor = Color.White) {
                    listOf(CataloguePage.HOME to "Discover", CataloguePage.CATEGORIES to "Categories", CataloguePage.SEARCH to "Search").forEach { (page, label) ->
                        NavigationBarItem(
                            selected = state.page == page,
                            onClick = { state.showPage(page) },
                            icon = { Text(when (page) { CataloguePage.HOME -> "⌂"; CataloguePage.CATEGORIES -> "▦"; else -> "⌕" }, fontSize = 22.sp) },
                            label = { Text(label) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            if (state.page in setOf(CataloguePage.HOME, CataloguePage.CATEGORIES, CataloguePage.SEARCH)) BrandHeader()
            when (state.page) {
                CataloguePage.HOME -> HomeScreen(state, onRetry = { state.loadHome() }, onOpenCategory = { state.openCategory(it) }, onOpenProduct = { state.openProduct(it) })
                CataloguePage.CATEGORIES -> CategoriesScreen(state.categories, state.loading, state.error, onRetry = { state.loadHome() }, onClick = { state.openCategory(it) })
                CataloguePage.SEARCH -> SearchScreen(state, onSearch = { state.search(it) }, onOpenProduct = { state.openProduct(it) })
                CataloguePage.CATEGORY -> CategoryScreen(state, onBack = { state.showPage(CataloguePage.CATEGORIES) }, onOpenProduct = { state.openProduct(it) }, onRetry = { if (state.selectedCategory.isNotBlank()) state.openCategory(state.selectedCategory) })
                CataloguePage.DETAIL -> ProductDetailScreen(state, onBack = { state.showPage(CataloguePage.HOME) }, onEnquire = { state.showPage(CataloguePage.ENQUIRY) })
                CataloguePage.ENQUIRY -> EnquiryScreen(state, onBack = { state.showPage(CataloguePage.DETAIL) }, onSubmit = { n, e, p, m -> state.submit(n, e, p, m) })
                CataloguePage.THANKS -> ThanksScreen(state.selected, onDone = { state.showPage(CataloguePage.HOME) })
            }
        }
    }
}

@Composable
private fun BrandHeader() {
    Row(Modifier.fillMaxWidth().padding(horizontal = 22.dp, vertical = 16.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(38.dp).clip(CircleShape).background(Color(0xFF183C35)), contentAlignment = Alignment.Center) {
            Text("M", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        }
        Spacer(Modifier.width(10.dp))
        Column {
            Text("MARKET / PLACE", fontSize = 10.sp, letterSpacing = 2.sp, color = Color(0xFF63736E), fontWeight = FontWeight.SemiBold)
            Text("Objects for living", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF183C35))
        }
    }
}

@Composable
private fun HomeScreen(state: CatalogueViewModel, onRetry: () -> Unit, onOpenCategory: (String) -> Unit, onOpenProduct: (Product) -> Unit) {
    LazyColumn(contentPadding = androidx.compose.foundation.layout.PaddingValues(start = 20.dp, end = 20.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        item {
            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(Color(0xFFE2E9E1)).padding(22.dp)) {
                Text("THE EVERYDAY EDIT", color = Color(0xFF537166), fontSize = 11.sp, letterSpacing = 1.8.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
                Text("Good things,\nwell chosen.", color = Color(0xFF183C35), fontSize = 32.sp, lineHeight = 36.sp, fontWeight = FontWeight.Medium)
                Spacer(Modifier.height(8.dp))
                Text("Browse considered finds for home and life.", color = Color(0xFF53615B), fontSize = 14.sp)
            }
        }
        item { SectionTitle("Shop by category", "A place for everything") }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                state.categories.take(3).forEach { name ->
                    OutlinedButton(onClick = { onOpenCategory(name) }, shape = RoundedCornerShape(14.dp)) {
                        Text(name.toCategoryTitle(), maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
            }
        }
        item { SectionTitle("Top rated", "Loved by our customers") }
        if (state.error != null && state.featured.isEmpty()) item { ErrorPanel(state.error!!, onRetry = onRetry) }
        if (state.loading && state.featured.isEmpty()) item { LoadingPanel() }
        items(state.featured, key = { it.id }) { product -> ProductRow(product, onClick = { onOpenProduct(product) }) }
    }
}

@Composable
private fun CategoriesScreen(categories: List<String>, loading: Boolean, error: String?, onRetry: () -> Unit, onClick: (String) -> Unit) {
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        SectionTitle("Explore categories", "Find your next favourite")
        Spacer(Modifier.height(18.dp))
        when {
            loading && categories.isEmpty() -> LoadingPanel()
            error != null && categories.isEmpty() -> ErrorPanel(error, onRetry)
            else -> categories.forEach { category ->
                Card(Modifier.fillMaxWidth().padding(bottom = 12.dp).clickable { onClick(category) }, shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Row(Modifier.padding(horizontal = 18.dp, vertical = 18.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(44.dp).clip(RoundedCornerShape(14.dp)).background(Color(0xFFF0F2EC)), contentAlignment = Alignment.Center) {
                            Text(category.firstOrNull()?.uppercase() ?: "•", color = Color(0xFF315C4E), fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        }
                        Spacer(Modifier.width(14.dp))
                        Text(category.toCategoryTitle(), Modifier.weight(1f), fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Text("→", color = Color(0xFF315C4E), fontSize = 20.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryScreen(state: CatalogueViewModel, onBack: () -> Unit, onOpenProduct: (Product) -> Unit, onRetry: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        DetailTopBar(state.selectedCategory.toCategoryTitle(), onBack)
        when {
            state.loading -> LoadingPanel(Modifier.weight(1f))
            state.error != null -> ErrorPanel(state.error!!, onRetry, Modifier.padding(20.dp))
            state.category != null -> LazyColumn(contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 20.dp, vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                item { SectionTitle("Top rated", "The standouts in this collection") }
                items(state.category!!.featured, key = { "f-${it.id}" }) { ProductRow(it, onClick = { onOpenProduct(it) }) }
                item { SectionTitle("More to explore", "Every find in this category") }
                items(state.category!!.products.filterNot { p -> state.category!!.featured.any { it.id == p.id } }, key = { "p-${it.id}" }) { ProductRow(it, onClick = { onOpenProduct(it) }) }
            }
        }
    }
}

@Composable
private fun SearchScreen(state: CatalogueViewModel, onSearch: (String) -> Unit, onOpenProduct: (Product) -> Unit) {
    var query by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        SectionTitle("Search the catalogue", "Try a product, material or category")
        Spacer(Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(query, { query = it }, Modifier.weight(1f), singleLine = true, label = { Text("What are you looking for?") })
            Spacer(Modifier.width(8.dp))
            Button(onClick = { if (query.isNotBlank()) onSearch(query.trim()) }, enabled = query.isNotBlank(), shape = RoundedCornerShape(14.dp)) { Text("Go") }
        }
        Spacer(Modifier.height(14.dp))
        when {
            state.loading -> LoadingPanel()
            state.error != null -> ErrorPanel(state.error!!, onRetry = { if (query.isNotBlank()) onSearch(query.trim()) })
            state.searchResults != null && state.searchResults!!.isEmpty() -> Text("No products matched “$query”. Try another search.", color = Color(0xFF62716B), modifier = Modifier.padding(top = 12.dp))
            state.searchResults != null -> LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) { items(state.searchResults!!, key = { it.id }) { ProductRow(it) { onOpenProduct(it) } } }
            else -> Text("Search product names, descriptions and categories.", color = Color(0xFF62716B), modifier = Modifier.padding(top = 12.dp))
        }
    }
}

@Composable
private fun ProductDetailScreen(state: CatalogueViewModel, onBack: () -> Unit, onEnquire: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        DetailTopBar("Product details", onBack)
        val product = state.selected
        if (state.loading && product == null) LoadingPanel(Modifier.weight(1f))
        else if (state.error != null && product == null) ErrorPanel(state.error!!, {}, Modifier.padding(20.dp))
        else if (product != null) {
            Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 22.dp)) {
                RemoteProductImage(product.id, Modifier.fillMaxWidth().height(270.dp).clip(RoundedCornerShape(22.dp)))
                Spacer(Modifier.height(20.dp))
                Text(product.category.toCategoryTitle().uppercase(), color = Color(0xFF648075), fontSize = 11.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold)
                Text(product.title, fontSize = 27.sp, lineHeight = 32.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF183C35), modifier = Modifier.padding(top = 6.dp))
                Text("$${"%.2f".format(product.price)}", fontSize = 22.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = 10.dp))
                Text("★ ${"%.1f".format(product.ratingScore)}  ·  ${product.ratingCount} reviews", color = Color(0xFF7B6C3F), modifier = Modifier.padding(top = 6.dp))
                HorizontalDivider(Modifier.padding(vertical = 18.dp), color = Color(0xFFE5E4DE))
                Text("About this find", fontWeight = FontWeight.SemiBold, fontSize = 17.sp)
                Text(product.description, color = Color(0xFF5C6964), lineHeight = 23.sp, modifier = Modifier.padding(top = 8.dp, bottom = 24.dp))
            }
            Button(onClick = onEnquire, Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp).height(54.dp), shape = RoundedCornerShape(16.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF183C35))) {
                Text("Enquire about this product", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun EnquiryScreen(state: CatalogueViewModel, onBack: () -> Unit, onSubmit: (String, String, String, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var validation by remember { mutableStateOf<String?>(null) }
    Column(Modifier.fillMaxSize()) {
        DetailTopBar("Send an enquiry", onBack)
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
            Text("Let's talk about it", fontSize = 26.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF183C35))
            Text(state.selected?.title.orEmpty(), color = Color(0xFF66736D), modifier = Modifier.padding(top = 5.dp, bottom = 18.dp))
            OutlinedTextField(name, { name = it; validation = null }, Modifier.fillMaxWidth(), label = { Text("Your name") }, singleLine = true)
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(email, { email = it; validation = null }, Modifier.fillMaxWidth(), label = { Text("Email address") }, singleLine = true)
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(phone, { phone = it }, Modifier.fillMaxWidth(), label = { Text("Phone (optional)") }, singleLine = true)
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(message, { message = it }, Modifier.fillMaxWidth(), label = { Text("Anything else? (optional)") }, minLines = 4)
            validation?.let { Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 10.dp)) }
            state.error?.let { Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 10.dp)) }
            Text("Your details will be shared with our sales team to help with your enquiry.", color = Color(0xFF76817C), fontSize = 12.sp, modifier = Modifier.padding(top = 14.dp))
        }
        Button(
            onClick = {
                validation = when {
                    name.trim().length < 2 -> "Enter your name (at least 2 characters)."
                    !email.trim().matches(Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) -> "Enter a valid email address."
                    else -> null
                }
                if (validation == null) onSubmit(name.trim(), email.trim(), phone.trim(), message.trim())
            },
            enabled = !state.sending,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp).height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF183C35))
        ) { Text(if (state.sending) "Sending…" else "Send enquiry", fontWeight = FontWeight.SemiBold) }
    }
}

@Composable
private fun ThanksScreen(product: Product?, onDone: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(28.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.size(76.dp).clip(CircleShape).background(Color(0xFFDCEADF)), contentAlignment = Alignment.Center) { Text("✓", color = Color(0xFF183C35), fontSize = 36.sp) }
        Text("Thank you", fontSize = 30.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF183C35), modifier = Modifier.padding(top = 20.dp))
        Text("Your enquiry about ${product?.title ?: "this product"} has been sent. Our team will be in touch.", color = Color(0xFF66736D), lineHeight = 24.sp, modifier = Modifier.padding(top = 8.dp, bottom = 24.dp))
        Button(onClick = onDone, shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF183C35))) { Text("Back to discover") }
    }
}

@Composable
private fun ProductRow(product: Product, onClick: () -> Unit) {
    Card(Modifier.fillMaxWidth().clickable(onClick = onClick), shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            RemoteProductImage(product.id, Modifier.size(94.dp).clip(RoundedCornerShape(13.dp)))
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(product.category.toCategoryTitle().uppercase(), fontSize = 9.sp, letterSpacing = 1.2.sp, color = Color(0xFF74857D), fontWeight = FontWeight.SemiBold)
                Text(product.title, fontSize = 15.sp, lineHeight = 19.sp, maxLines = 2, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.SemiBold, color = Color(0xFF21352E), modifier = Modifier.padding(top = 4.dp))
                Text("★ ${"%.1f".format(product.ratingScore)}  ·  ${product.ratingCount} reviews", fontSize = 11.sp, color = Color(0xFF8A7946), modifier = Modifier.padding(top = 4.dp))
                Text("$${"%.2f".format(product.price)}", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color(0xFF183C35), modifier = Modifier.padding(top = 5.dp))
            }
        }
    }
}

@Composable
private fun RemoteProductImage(productId: Int, modifier: Modifier = Modifier) {
    val url = "${BuildConfig.CATALOGUE_API_BASE_URL.trimEnd('/')}/api/products/$productId/image"
    var bitmap by remember(url) { mutableStateOf<ImageBitmap?>(null) }
    LaunchedEffect(url) {
        bitmap = imageCache[url] ?: withContext(Dispatchers.IO) {
            runCatching {
                (URL(url).openConnection() as java.net.HttpURLConnection).run {
                    connectTimeout = 5_000
                    readTimeout = 8_000
                    inputStream.use(BitmapFactory::decodeStream).asImageBitmap()
                }
            }.getOrNull()
        }?.also { imageCache[url] = it }
    }
    Box(modifier.background(Color(0xFFF0F1ED)), contentAlignment = Alignment.Center) {
        val loadedBitmap = bitmap
        if (loadedBitmap != null) Image(loadedBitmap, contentDescription = "Product image", modifier = Modifier.fillMaxSize().padding(10.dp), contentScale = ContentScale.Fit)
        else Text("✦", color = Color(0xFF9BA69E), fontSize = 26.sp)
    }
}

private val imageCache = ConcurrentHashMap<String, ImageBitmap>()

@Composable
private fun SectionTitle(title: String, subtitle: String) {
    Column {
        Text(title, color = Color(0xFF183C35), fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
        Text(subtitle, color = Color(0xFF7B8580), fontSize = 12.sp, modifier = Modifier.padding(top = 3.dp))
    }
}

@Composable
private fun DetailTopBar(title: String, onBack: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        TextButton(onClick = onBack) { Text("←", fontSize = 22.sp, color = Color(0xFF183C35)) }
        Text(title, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF183C35))
    }
}

@Composable
private fun LoadingPanel(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxWidth().padding(28.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = Color(0xFF315C4E)) }
}

@Composable
private fun ErrorPanel(message: String, onRetry: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxWidth().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(message, color = Color(0xFF7D3F36), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
        TextButton(onClick = onRetry) { Text("Try again") }
    }
}

private fun String.toCategoryTitle() = replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
