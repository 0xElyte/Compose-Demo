package com.example.composedemo

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.animation.core.EaseInOutBounce
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.composedemo.data.Dog
import com.example.composedemo.data.dogs
import com.example.composedemo.ui.theme.ComposeDemoTheme
import com.example.composedemo.ui.theme.WoofTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeDemoTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MyApp()
                }
            }
        }
    }
}

// ======================= Main App =======================
@Composable
fun MyApp() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "main_selection_screen") {
        composable("main_selection_screen") {
            MainSelectionScreen(navController)
        }

        composable(BottomTabNavigation.route) {
            BottomTabNavigation()
        }

        composable(HomePageApp.route) {
            ScreenNavigationApp(navController)
        }

        composable(
            route = TaskApp.route + "/{${TaskApp.tasksCompleted}}",
            arguments = listOf(
                navArgument(TaskApp.tasksCompleted) { type = NavType.IntType }
            )
        ) { backStackEntry ->
            TaskApp(backStackEntry.arguments?.getInt(TaskApp.tasksCompleted))
        }

        composable(ComposeTutorialApp.route) {
            ComposeTutorialApp()
        }

        composable(ComposeQuadrantApp.route) {
            ComposeQuadrantApp()
        }

        composable(LittleLemonApp.route) {
            LittleLemonApp()
        }

        composable(LoginScreenApp.route) {
            LoginScreenApp()
        }

        composable(AnimationDemoApp.route) {
            AnimationDemoApp()
        }

        composable(WoofApp.route) {
            WoofApp()
        }
    }
}

@Composable
fun MainSelectionScreen(navController: NavHostController) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        NavButton(
            "Screen Navigation",
            onClick = {
                navController.navigate(HomePageApp.route)
            }
        )

        NavButton(
            "Bottom Tab Navigation",
            onClick = {
                navController.navigate(BottomTabNavigation.route)
            }
        )
    }
}

// ======================= Bottom Tab Navigation =======================
@Composable
fun BottomTabNavigation() {
    val bottomNavController = rememberNavController()

    val destinationList = listOf(
        WoofAppBottomNav,
        TaskAppBottomNav,
        ComposeTutorialAppBottomNav,
        ComposeQuadrantAppBottomNav,
        LittleLemonAppBottomNav,
        LoginScreenAppBottomNav,
        AnimationDemoBottomNav
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by bottomNavController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                destinationList.forEach { item ->
                    NavigationBarItem(
                        selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                        onClick = {
                            bottomNavController.navigate(item.route) {
                                popUpTo(bottomNavController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title
                            )
                        },
                        label = { Text(item.title) }
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = bottomNavController,
            startDestination = TaskAppBottomNav.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(TaskApp.route) { TaskApp(97) }
            composable(ComposeTutorialApp.route) { ComposeTutorialApp() }
            composable(ComposeQuadrantApp.route) { ComposeQuadrantApp() }
            composable(LittleLemonApp.route) { LittleLemonApp() }
            composable(LoginScreenApp.route) { LoginScreenApp() }
            composable(AnimationDemoApp.route) { AnimationDemoApp() }
            composable(WoofApp.route) { WoofApp() }
        }
    }
}

// HomePage
@Composable
fun NavButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(size = 12.dp),
        modifier = Modifier
            .width(250.dp)
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Text(text)
    }
}

// ======================= HomePage App =======================
@Composable
fun ScreenNavigationApp(navController: NavHostController) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    )
    {
        NavButton(
            "Task App",
            onClick = {
                navController.navigate(TaskApp.route + "/10")
            }
        )

        NavButton(
            "Compose Tutorial App",
            onClick = {
                navController.navigate(ComposeTutorialApp.route)
            }
        )

        NavButton(
            "Compose Quadrant App",
            onClick = {
                navController.navigate(ComposeQuadrantApp.route)
            }
        )

        NavButton(
            "Little Lemon App",
            onClick = {
                navController.navigate(LittleLemonApp.route)
            }
        )

        NavButton(
            "LoginScreen App",
            onClick = {
                navController.navigate(LoginScreenApp.route)
            }
        )

        NavButton(
            "Animation Demo",
            onClick = {
                navController.navigate(AnimationDemoApp.route)
            }
        )

        NavButton(
            "Woof App",
            onClick = {
                navController.navigate(WoofApp.route)
            }
        )
    }
}

// ======================= Compose Tutorial App =======================
@Composable
fun BannerImage(modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.bg_compose_background)

    Image(
        painter = image,
        contentDescription = null,
        modifier = modifier
    )
}

@Composable
fun HeaderText(textContent: String, modifier: Modifier = Modifier) {
    Text(
        text = textContent,
        fontSize = 24.sp,
        fontWeight = FontWeight.W400,
        modifier = modifier.padding(16.dp)
    )
}

@Composable
fun ContentText(textContent: String, modifier: Modifier) {
    Text(
        text = textContent,
        fontSize = 16.sp,
        textAlign = TextAlign.Justify,
        modifier = modifier
    )
}

@Composable
fun ComposeTutorialApp() {
    Column {
        BannerImage()

        HeaderText(stringResource(R.string.header_text))

        ContentText(
            stringResource(R.string.intro_text), Modifier.padding(
                start = 16.dp,
                end = 16.dp
            )
        )

        ContentText(stringResource(R.string.content_text), Modifier.padding(16.dp))
    }
}

// ======================= Task App (All Task Completed Screen) =======================
@Composable
fun CheckmarkImage() {
    Image(
        painter = painterResource(R.drawable.ic_task_completed),
        contentDescription = null,
    )
}

@Composable
fun TaskApp(tasksCompleted: Int?) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        CheckmarkImage()

        Text(
            text = if (tasksCompleted != null && tasksCompleted > 0) "All $tasksCompleted Tasks completed!" else "All tasks completed!",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
        )

        Text("Nice Work!", fontSize = 16.sp)
    }
}

// ======================= Compose Quadrant App =======================
@Composable
fun Quadrant(titleText: String, bodyText: String, bgColor: Color, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .background(bgColor)
            .padding(16.dp)
            .fillMaxHeight()
    ) {
        Text(titleText, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))

        Text(bodyText, textAlign = TextAlign.Justify, lineHeight = 28.sp)
    }
}

@Composable
fun ComposeQuadrantApp() {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Row(
            modifier = Modifier.weight(0.1f, fill = true)
        ) {
            Quadrant(
                titleText = stringResource(R.string.q1_title_text),
                bodyText = stringResource(R.string.q1_body_text),
                bgColor = colorResource(R.color.q1),
                modifier = Modifier.weight(0.1f)
            )

            Quadrant(
                titleText = stringResource(R.string.q2_title_text),
                bodyText = stringResource(R.string.q2_body_text),
                bgColor = colorResource(R.color.q2),
                modifier = Modifier.weight(0.1f)
            )
        }

        Row(
            modifier = Modifier.weight(0.1f, fill = true)
        ) {
            Quadrant(
                titleText = stringResource(R.string.q3_title_text),
                bodyText = stringResource(R.string.q3_body_text),
                bgColor = colorResource(R.color.q3),
                modifier = Modifier.weight(0.1f)
            )

            Quadrant(
                titleText = stringResource(R.string.q4_title_text),
                bodyText = stringResource(R.string.q4_body_text),
                bgColor = colorResource(R.color.q4),
                modifier = Modifier.weight(0.1f)
            )
        }
    }
}

// ======================= Little Lemon App =======================
@Composable
fun LittleLemonApp() {
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val configuration = LocalConfiguration.current

    val bottomNavController = rememberNavController()

    val bottomTabs = listOf(
        LittleLemonHomeScreen,
        LittleLemonMenuScreen,
        LittleLemonLocationScreen
    )

    val selectedIndex = rememberSaveable{ mutableIntStateOf(0) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                DrawerPanel(
                    drawerState = drawerState,
                    scope = scope
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(drawerState, scope)
            },

            bottomBar = {
                NavigationBar {
                    for ((index, destination) in bottomTabs.withIndex()) {
                        NavigationBarItem(
                            selected = selectedIndex.intValue == index,

                            onClick = {
                                selectedIndex.intValue = index

                                bottomNavController.navigate(destination.route) {
                                    popUpTo(LittleLemonHomeScreen.route)
                                    launchSingleTop = true
                                }
                            },

                            icon = {
                                Icon(
                                    painter = painterResource(id = destination.icon),
                                    contentDescription = destination.title
                                )
                            },

                            label = { Text(text = destination.title) }
                        )
                    }
                }
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = colorResource(R.color.bg_off_white))
                    .padding(padding),
                contentAlignment = Alignment.TopStart
            ) {
                NavHost(
                    navController = bottomNavController,
                    startDestination = bottomTabs[selectedIndex.intValue].route,
                    modifier = Modifier.fillMaxSize()
                ) {
                    composable(LittleLemonHomeScreen.route) {
                        if (configuration.orientation == ORIENTATION_LANDSCAPE) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(color = colorResource(R.color.bg_off_white)),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                HeroSection(
                                    modifier = Modifier
                                        .weight(0.5f)
                                        .fillMaxHeight()
                                        .verticalScroll(rememberScrollState())
                                )
                                LowerPanel(
                                    modifier = Modifier
                                        .weight(0.5f)
                                        .fillMaxHeight()
                                        .verticalScroll(rememberScrollState())
                                )
                            }
                        } else {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(color = colorResource(R.color.bg_off_white))
                                    .verticalScroll(rememberScrollState())
                            ) {
                                HeroSection()
                                LowerPanel()
                            }
                        }
                    }

                    composable(LittleLemonMenuScreen.route) {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(100) {
                                Card(
                                    elevation = CardDefaults.cardElevation(16.dp),
                                    modifier = Modifier.padding(8.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .padding(8.dp)
                                            .fillMaxSize()
                                    ) {
                                        Image(
                                            painter = painterResource(id = R.drawable.greeksalad),
                                            contentDescription = "Greek Salad",
                                            contentScale = ContentScale.FillWidth,
                                            modifier = Modifier.fillMaxWidth()
                                        )
                                        Text(
                                            text = "Greek Salad",
                                            fontSize = 18.sp,
                                            fontWeight = FontWeight.Bold,
                                            textAlign = TextAlign.Center,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(Color.White)
                                                .align(Alignment.TopStart)

                                        )
                                        Text(
                                            text = "$12.99",
                                            fontSize = 18.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier
                                                .background(Color.White)
                                                .padding(start = 4.dp, end = 4.dp)
                                                .align(Alignment.BottomEnd)

                                        )
                                    }
                                }
                            }
                        }
                    }

                    composable(LittleLemonLocationScreen.route) {
                        Column(
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Text("Location Screen", fontSize = 24.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HeroSection(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Column(
        modifier
            .fillMaxWidth()
            .background(BrandColors.green)
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.little_lemon),
            fontSize = 40.sp,
            fontWeight = FontWeight.ExtraBold,
            color = BrandColors.yellow,
            modifier = Modifier.padding(top = 16.dp)
        )

        Text(
            text = stringResource(R.string.chicago),
            color = BrandColors.cloud,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            Text(
                text = stringResource(R.string.hero_description),
                color = BrandColors.cloud,
                fontSize = 18.sp,
                lineHeight = 20.sp,
                modifier = Modifier.weight(0.6f)
            )

            Image(
                painter = painterResource(R.drawable.little_lemon_hero_image),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .padding(start = 16.dp)
                    .clip(shape = RoundedCornerShape(size = 10.dp))
                    .weight(0.4f)
                    .height(120.dp)
            )
        }

        Button(
            onClick = {
                Toast.makeText(
                    context, "Order Successful", Toast.LENGTH_SHORT
                ).show()
            },
            colors = ButtonDefaults.buttonColors(containerColor = BrandColors.yellow),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text(
                text = stringResource(R.string.hero_cta_btn_text),
                color = colorResource(R.color.text_black),
                fontSize = 18.sp,
                fontWeight = FontWeight.W500,
            )
        }
    }
}

@Composable
fun LowerPanel(modifier: Modifier = Modifier) {
    Column(modifier = modifier
        .background(color = colorResource(R.color.white))
        .padding(8.dp)) {
        WeeklySpecialCard()
        Spacer(Modifier.height(8.dp))
        MenuDish()
    }
}

@Composable
fun WeeklySpecialCard(modifier: Modifier = Modifier) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        ),
        modifier = modifier
            .fillMaxWidth()
    ) {
        Text(
            text = "Weekly Special",
            color = BrandColors.charcoal,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(8.dp)
        )
    }
}

@Composable
fun MenuDish(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.Transparent
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Column {
                    Text(
                        text = "Greek Salad",
                        color = BrandColors.charcoal,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "The famous Greek salad of " +
                                "crispy lettuce, peppers, olives, " +
                                "our Chicago ...",
                        color = BrandColors.green,
                        modifier = Modifier
                            .padding(top = 5.dp, bottom = 5.dp)
                            .fillMaxWidth(.75f)
                    )

                    Text(
                        text = "$12.99",
                        color = BrandColors.green,
                        fontWeight = FontWeight.Bold
                    )
                }

                Image(
                    painter = painterResource(id = R.drawable.greeksalad),
                    contentDescription = "",
                )
            }
        }

        HorizontalDivider(
            modifier = Modifier.padding(start = 8.dp, end = 8.dp),
            thickness = 1.dp,
            color = BrandColors.yellow,
        )
    }
}

// ======================= Little Lemon Login Screen =======================
@Composable
fun LoginScreenApp() {
    // Data/State
    var username by remember { mutableStateOf(TextFieldValue("")) }
    var password by remember { mutableStateOf(TextFieldValue("")) }

    val context = LocalContext.current

    // UI
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        // Logo
        Image(
            painter = painterResource(
                id = R.drawable.littlelemonlogo
            ),
            contentDescription = "Logo Image",
            modifier = Modifier.padding(10.dp)
        )

        // Username
        TextField(
            value = username,
            onValueChange = {
                username = it
            },
            label = { Text(text = "Username") },
            modifier = Modifier.padding(10.dp)
        )

        TextField(
            value = password,
            onValueChange = {
                password = it
            },
            label = { Text(text = "Password:") },
            modifier = Modifier.padding(10.dp)
        )

        // Submit Button
        Button(
            onClick = {
                if (username.text == "LordDregg"
                    && password.text == "littlelemon"
                ) {
                    Toast.makeText(
                        context,
                        "Welcome to Little Lemon!",
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    Toast.makeText(
                        context,
                        "Invalid credentials."
                                + "Please try again.",
                        Toast.LENGTH_LONG
                    ).show()
                }
            },
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Login")
        }

    }
}

// ======================= Animation Demo Screen =======================
@Composable
fun AnimationDemoApp() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "animation_demo_home") {
        composable("animation_demo_home") {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.wrapContentSize()
                ) {
                    NavButton("Text Styling Demo") { navController.navigate(TextStylingDemoApp.route) }
                }
            }
        }

        composable(TextStylingDemoApp.route) { TextStylingDemo() }
    }
}

@Composable
fun TextStylingDemo() {
    var textAlpha by remember{
        mutableFloatStateOf(0f)
    }

    val animateTextAlpha by animateFloatAsState(
        targetValue = textAlpha,
        animationSpec = tween(
            durationMillis = 4000,
            easing = EaseInOutBounce
        )
    )

    Surface(
        color = Color(0xFFAF6DFF),
        shape = RoundedCornerShape(60.dp),
        border = BorderStroke(
            width = 10.dp,
            color = Color(0x8CFFFFFF)
        ),
        modifier = Modifier.fillMaxSize().background(Color.Black).clickable{
            textAlpha = if (textAlpha > 0f) 0f else 1f
        }
    ) {
        Text(
            buildAnnotatedString {
                withStyle(
                    style = SpanStyle(
                        color = Color.White,
                        fontSize = 50.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace,
                        textDecoration = TextDecoration.combine(
                            listOf(
                                TextDecoration.LineThrough,
                                TextDecoration.Underline
                            )
                        ),
                        shadow = Shadow(
                            color = Color.Yellow,
                            offset = Offset(8f, 4f),
                            blurRadius = 32f,

                            )
                    ),
                ) {
                    append("M")
                }

                withStyle(
                    style = SpanStyle(
                        fontSize = 38.sp,
                        color = Color.White,
                        textDecoration = TextDecoration.combine(
                            listOf(
                                TextDecoration.LineThrough,
                                TextDecoration.Underline
                            )
                        ),
                    )
                ) {
                    append("y ")
                }

                withStyle(
                    style = SpanStyle(
                        color = Color.White,
                        fontSize = 50.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace,
                        textDecoration = TextDecoration.combine(
                            listOf(
                                TextDecoration.LineThrough,
                                TextDecoration.Underline
                            )
                        ),
                        shadow = Shadow(
                            color = Color.Yellow,
                            offset = Offset(8f, 4f),
                            blurRadius = 32f,

                            )
                    ),
                ) {
                    append("T")
                }

                withStyle(
                    style = SpanStyle(
                        fontSize = 38.sp,
                        color = Color.White,
                        textDecoration = TextDecoration.combine(
                            listOf(
                                TextDecoration.LineThrough,
                                TextDecoration.Underline
                            )
                        ),
                    )
                ) {
                    append("ext")
                }
            },
            letterSpacing = 7.sp,
            modifier = Modifier.wrapContentSize(align = Alignment.Center).alpha(animateTextAlpha)
        )
    }
}

// ======================= Woof App =======================
@Composable
fun WoofApp() {
    WoofTheme {
        // A surface container using the 'background' color from the theme
        Surface(
            modifier = Modifier.fillMaxSize()
        ) {
            WoofAppContent()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WoofTopAppBar(modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        title = { Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                modifier = Modifier
                    .size(dimensionResource(id = R.dimen.image_size))
                    .padding(dimensionResource(id = R.dimen.padding_small)),
                painter = painterResource(R.drawable.ic_woof_logo),
                contentDescription = null
            )

            Text(
                text = stringResource(R.string.woof_app_name),
                style = MaterialTheme.typography.displayLarge
            )
        } },
        modifier = modifier
    )
}

@Composable
fun WoofAppContent() {
    Scaffold(
        topBar = { WoofTopAppBar() }
    ) { it ->
        LazyColumn(contentPadding = it) {
            items(dogs) {
                DogItem(
                    dog = it,
                    modifier = Modifier.padding(dimensionResource(R.dimen.padding_small))
                )
            }
        }
    }
}

/**
 * Composable that displays a list item containing a dog icon and their information.
 *
 * @param dog contains the data that populates the list item
 * @param modifier modifiers to set to this composable
 */
@Composable
fun DogItem(
    dog: Dog,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(topEnd = 16.dp, bottomStart = 16.dp),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(id = R.dimen.padding_small))
        ) {
            DogIcon(dog.imageResourceId)
            DogInformation(dog.name, dog.age)
        }
    }
}

/**
 * Composable that displays a photo of a dog.
 *
 * @param dogIcon is the resource ID for the image of the dog
 * @param modifier modifiers to set to this composable
 */
@Composable
fun DogIcon(
    @DrawableRes dogIcon: Int,
    modifier: Modifier = Modifier
) {
    Image(
        modifier = modifier
            .size(dimensionResource(R.dimen.image_size))
            .padding(dimensionResource(R.dimen.padding_small))
            .clip(MaterialTheme.shapes.small),
        contentScale = ContentScale.Crop,
        painter = painterResource(dogIcon),

        // Content Description is not needed here - image is decorative, and setting a null content
        // description allows accessibility services to skip this element during navigation.

        contentDescription = null
    )
}

/**
 * Composable that displays a dog's name and age.
 *
 * @param dogName is the resource ID for the string of the dog's name
 * @param dogAge is the Int that represents the dog's age
 * @param modifier modifiers to set to this composable
 */
@Composable
fun DogInformation(
    @StringRes dogName: Int,
    dogAge: Int,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = stringResource(dogName),
            style = MaterialTheme.typography.displayMedium,
            modifier = Modifier.padding(top = dimensionResource(R.dimen.padding_small))
        )
        Text(
            text = stringResource(R.string.years_old, dogAge),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}