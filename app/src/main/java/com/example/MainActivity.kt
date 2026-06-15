package com.example

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.text.TextStyle
import com.example.model.*
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.AppViewModel
import com.example.viewmodel.ChatMessage

class MainActivity : ComponentActivity() {
    private val viewModel: AppViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainAppScreen(viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScreen(viewModel: AppViewModel) {
    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val context = LocalContext.current

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(end = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Terminal,
                                contentDescription = "Terminal logo",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(26.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "QA testing mastery",
                                fontWeight = FontWeight.Bold,
                                fontSize = 19.sp,
                                color = Color.White
                            )
                        }
                        // Level Indicator Badge
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
                        ) {
                            Text(
                                text = "STLC PRO",
                                color = MaterialTheme.colorScheme.primary,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                },
                actions = {
                    if (currentTab == 3) {
                        IconButton(
                            onClick = { 
                                viewModel.clearChat() 
                                Toast.makeText(context, "Interview chat reset.", Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier.testTag("reset_chat_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Reset Chat History",
                                tint = Color.LightGray
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = Color.White
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp,
                modifier = Modifier.navigationBarsPadding()
            ) {
                NavigationBarItem(
                    selected = currentTab == 0,
                    onClick = { viewModel.selectTab(0) },
                    icon = { Icon(imageVector = if (currentTab == 0) Icons.Filled.MenuBook else Icons.Outlined.MenuBook, contentDescription = "Learn syllabus tab") },
                    label = { Text("Syllabus", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray,
                        indicatorColor = MaterialTheme.colorScheme.surfaceVariant
                    ),
                    modifier = Modifier.testTag("tab_syllabus")
                )
                NavigationBarItem(
                    selected = currentTab == 1,
                    onClick = { viewModel.selectTab(1) },
                    icon = { Icon(imageVector = if (currentTab == 1) Icons.Filled.BugReport else Icons.Outlined.BugReport, contentDescription = "Active labs tab") },
                    label = { Text("Active Labs", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray,
                        indicatorColor = MaterialTheme.colorScheme.surfaceVariant
                    ),
                    modifier = Modifier.testTag("tab_labs")
                )
                NavigationBarItem(
                    selected = currentTab == 2,
                    onClick = { viewModel.selectTab(2) },
                    icon = { Icon(imageVector = if (currentTab == 2) Icons.Filled.School else Icons.Outlined.School, contentDescription = "Practice quiz tab") },
                    label = { Text("Practice Quiz", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray,
                        indicatorColor = MaterialTheme.colorScheme.surfaceVariant
                    ),
                    modifier = Modifier.testTag("tab_quiz")
                )
                NavigationBarItem(
                    selected = currentTab == 3,
                    onClick = { viewModel.selectTab(3) },
                    icon = { Icon(imageVector = if (currentTab == 3) Icons.Filled.Work else Icons.Outlined.Work, contentDescription = "Career path tab") },
                    label = { Text("QA Career", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray,
                        indicatorColor = MaterialTheme.colorScheme.surfaceVariant
                    ),
                    modifier = Modifier.testTag("tab_career")
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
        ) {
            AnimatedContent(
                targetState = currentTab,
                transitionSpec = {
                    fadeIn() togetherWith fadeOut()
                },
                label = "CoreTabTransition"
            ) { targetTab ->
                when (targetTab) {
                    0 -> SyllabusTabScreen(viewModel)
                    1 -> HandsOnLabsTabScreen(viewModel)
                    2 -> ComprehensiveQuizTabScreen(viewModel)
                    3 -> CareerMentorTabScreen(viewModel)
                }
            }
        }
    }
}

// ======================== TAB 0: SYLLABUS SCREEN ========================

@Composable
fun SyllabusTabScreen(viewModel: AppViewModel) {
    val selectedModuleId by viewModel.selectedModuleId.collectAsStateWithLifecycle()
    val selectedSubsectionId by viewModel.selectedSubsectionId.collectAsStateWithLifecycle()

    val currentModule = TestingRepository.modules.find { it.id == selectedModuleId } ?: TestingRepository.modules.first()
    val currentSubsection = currentModule.subsections.find { it.id == selectedSubsectionId } ?: currentModule.subsections.firstOrNull() ?: currentModule.subsections.first()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Welcoming Headline
        Text(
            text = "Master Software QA Engineering",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Select a formal learning module from our 10-part curriculum database below to study comprehensive testing theories, context, and examples.",
            style = MaterialTheme.typography.bodySmall,
            color = Color.LightGray,
            modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
        )

        // Modules Horizontal Chip Selection
        Text(
            text = "CHOOSE MODULES (1 - 10)",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.ExtraBold,
            color = Color.Gray
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TestingRepository.modules.forEachIndexed { index, m ->
                val isSel = m.id == selectedModuleId
                val bg = if (isSel) MaterialTheme.colorScheme.primary.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant
                val stroke = if (isSel) MaterialTheme.colorScheme.primary else Color.Gray.copy(alpha = 0.25f)

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(bg)
                        .border(1.dp, stroke, RoundedCornerShape(20.dp))
                        .clickable { viewModel.selectModule(m.id) }
                        .padding(horizontal = 14.dp, vertical = 10.dp)
                        .testTag("mod_chip_${m.id}")
                ) {
                    Text(
                        text = "Module ${index + 1}: ${m.title}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSel) MaterialTheme.colorScheme.primary else Color.White
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Large Module Summary Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = currentModule.category.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = currentModule.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(top = 2.dp)
                )
                Text(
                    text = currentModule.description,
                    fontSize = 13.sp,
                    color = Color.LightGray,
                    modifier = Modifier.padding(top = 6.dp)
                )

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color.Gray.copy(0.15f))

                // Subsection Selector Chips
                Text(
                    text = "TOPICAL SUB-SECTIONS:",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    currentModule.subsections.forEach { sub ->
                        val isSubSel = sub.id == selectedSubsectionId
                        val chipCol = if (isSubSel) MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f) else Color.Black.copy(0.4f)
                        val chipStr = if (isSubSel) MaterialTheme.colorScheme.secondary else Color.DarkGray

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(chipCol)
                                .border(1.dp, chipStr, RoundedCornerShape(8.dp))
                                .clickable { viewModel.selectSubsection(sub.id) }
                                .padding(horizontal = 10.dp, vertical = 7.dp)
                                .testTag("sub_chip_${sub.id}")
                        ) {
                            Text(
                                text = sub.title,
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (isSubSel) MaterialTheme.colorScheme.secondary else Color.White
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Subsection Deep Content Showcase
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.Black.copy(0.4f)),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Color.Gray.copy(0.1f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = currentSubsection.title,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Theory breakdown grid with beautiful titles
                        InstructionDetailBox(title = "📝 WHAT IS IT?", content = currentSubsection.what)
                        Spacer(modifier = Modifier.height(10.dp))
                        InstructionDetailBox(title = "⏱️ WHEN DO WE USE IT?", content = currentSubsection.whenToUse)
                        Spacer(modifier = Modifier.height(10.dp))
                        InstructionDetailBox(title = "⭐️ WHY IS IT SECURED?", content = currentSubsection.whyToUse)
                        Spacer(modifier = Modifier.height(10.dp))
                        InstructionDetailBox(title = "⚙️ HOW TO EXECUTE IT?", content = currentSubsection.howToUse)
                        Spacer(modifier = Modifier.height(10.dp))
                        InstructionDetailBox(title = "💡 REAL-WORLD ANALOGY & CASE STUDY", content = currentSubsection.example)

                        if (currentSubsection.codeSnippet != null) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "💻 CODE OR ARTIFACT LOG:",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color.Black, RoundedCornerShape(8.dp))
                                    .border(1.dp, Color.DarkGray, RoundedCornerShape(8.dp))
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text = currentSubsection.codeSnippet,
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 11.sp,
                                    lineHeight = 15.sp,
                                    color = Color(0xFF00FFB2)
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Dynamic Embedded Interactive Widgets based on the active selection!
        // To make the theoretical part highly interactive, we incorporate custom simulation features directly inside this page!
        Text(
            text = "MODULE CLASSROOM LABS & INTERACTIVE ASSESSMENTS",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        when (selectedModuleId) {
            "mod1" -> SortingGameWidget(viewModel)
            "mod2" -> PrinciplesMatchingWidget(viewModel)
            "mod3" -> BvaCalculatorWidget(viewModel)
            else -> DefaultInteractionWidget()
        }
    }
}

@Composable
fun InstructionDetailBox(title: String, content: String) {
    Column {
        Text(
            text = title,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray,
            letterSpacing = 1.sp
        )
        Text(
            text = content,
            fontSize = 13.sp,
            color = Color.White,
            lineHeight = 18.sp,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}

// ======================== DYNAMIC SYLLABUS INTERACTIVE WIDGETS ========================

@Composable
fun BvaCalculatorWidget(viewModel: AppViewModel) {
    val min by viewModel.bvaMinVal.collectAsStateWithLifecycle()
    val max by viewModel.bvaMaxVal.collectAsStateWithLifecycle()
    val bvaTestCases by viewModel.bvaTestCases.collectAsStateWithLifecycle()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "⚡️ Live Boundary Value Analysis (BVA) Compiler",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.tertiary
            )
            Text(
                text = "Adjust bounds below dynamically. The QA algorithm will generate extreme values and expected results based on standard BVA rules instantly as you type!",
                fontSize = 11.5.sp,
                color = Color.LightGray,
                modifier = Modifier.padding(vertical = 6.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = min,
                    onValueChange = { viewModel.setBvaMin(it) },
                    label = { Text("Lower Bound (Min)") },
                    textStyle = TextStyle(fontSize = 13.sp, color = Color.White),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    modifier = Modifier.weight(1f).testTag("bva_min_input"),
                    shape = RoundedCornerShape(10.dp)
                )
                OutlinedTextField(
                    value = max,
                    onValueChange = { viewModel.setBvaMax(it) },
                    label = { Text("Upper Bound (Max)") },
                    textStyle = TextStyle(fontSize = 13.sp, color = Color.White),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    modifier = Modifier.weight(1f).testTag("bva_max_input"),
                    shape = RoundedCornerShape(10.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "GENERATED EDGE VALUE TEST CASE MATRIX:",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = Color.LightGray
            )

            Spacer(modifier = Modifier.height(6.dp))

            if (bvaTestCases.isEmpty()) {
                Text(
                    text = "⚠️ Please enter valid integers where Min is strictly less than Max.",
                    color = Color.Red,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            } else {
                bvaTestCases.forEach { tc ->
                    val expectedColor = if (tc.expected.contains("Valid")) Color(0xFF00FFB2) else Color(0xFFFF5252)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .background(Color.Black.copy(0.4f), RoundedCornerShape(6.dp))
                            .border(1.dp, Color.Gray.copy(0.15f), RoundedCornerShape(6.dp))
                            .padding(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = tc.description,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = "Test Input: age = ${tc.input}",
                                    fontSize = 12.sp,
                                    color = Color.White
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = expectedColor.copy(alpha = 0.12f),
                                border = BorderStroke(1.dp, expectedColor.copy(alpha = 0.3f))
                            ) {
                                Text(
                                    text = tc.expected,
                                    color = expectedColor,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SortingGameWidget(viewModel: AppViewModel) {
    val itemsToSort by viewModel.sortingItemState.collectAsStateWithLifecycle()
    val answers by viewModel.sortingAnswers.collectAsStateWithLifecycle()
    val checked by viewModel.isSortingChecked.collectAsStateWithLifecycle()
    val feedback by viewModel.sortingFeedback.collectAsStateWithLifecycle()

    val categories = listOf("Functional", "Non-Functional", "Structural")

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "🏷️ Testing Type Sorter Game",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Evaluate our 8 tech items below. Map each checking action to its logical category, then parse compliance results and feedback!",
                fontSize = 11.5.sp,
                color = Color.LightGray,
                modifier = Modifier.padding(vertical = 4.dp)
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = Color.Gray.copy(0.15f))

            itemsToSort.forEach { item ->
                val currentSel = answers[item.name] ?: "Unmapped"
                
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .background(Color.Black.copy(0.3f), RoundedCornerShape(8.dp))
                        .padding(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = item.name,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White,
                            modifier = Modifier.weight(1.2f)
                        )
                        Row(modifier = Modifier.weight(2f), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            categories.forEach { cat ->
                                val isChosen = currentSel == cat
                                val pillBg = if (isChosen) {
                                    if (checked) {
                                        if (item.category == cat) Color(0xFF003822) else Color(0xFF4C1D1D)
                                    } else {
                                        MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                                    }
                                } else Color.Transparent

                                val pillStr = if (isChosen) {
                                    if (checked) {
                                        if (item.category == cat) Color(0xFF00FFB2) else Color(0xFFFF5252)
                                    } else {
                                        MaterialTheme.colorScheme.primary
                                    }
                                } else Color.DarkGray

                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(pillBg)
                                        .border(1.dp, pillStr, RoundedCornerShape(6.dp))
                                        .clickable { viewModel.selectSortingAnswer(item.name, cat) }
                                        .padding(horizontal = 6.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = cat,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isChosen) Color.White else Color.Gray
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (feedback.isNotEmpty()) {
                Spacer(modifier = Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.Black.copy(0.6f), RoundedCornerShape(8.dp))
                        .border(1.dp, Color.Gray.copy(0.15f), RoundedCornerShape(8.dp))
                        .padding(10.dp)
                ) {
                    Text(text = feedback, fontSize = 12.sp, color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = { viewModel.verifySortingGame() },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1.2f)
                ) {
                    Text("Verify Classifications", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
                Button(
                    onClick = { viewModel.resetDragAndDrop() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(0.8f)
                ) {
                    Text("Shuffle / Clear", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun PrinciplesMatchingWidget(viewModel: AppViewModel) {
    val principles by viewModel.principlesList.collectAsStateWithLifecycle()
    val descriptions by viewModel.descriptionsList.collectAsStateWithLifecycle()
    val answers by viewModel.matchingAnswers.collectAsStateWithLifecycle()
    val checked by viewModel.isMatchingChecked.collectAsStateWithLifecycle()
    val feedback by viewModel.matchingFeedback.collectAsStateWithLifecycle()

    var selectedPrinciple by remember { mutableStateOf<String?>(null) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "🧩 7 Principles Tester's Matcher Game",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary
            )
            Text(
                text = "1. Click a Testing Principle block below.\n2. Click its corresponding explanation from the right column to link them together!",
                fontSize = 11.5.sp,
                color = Color.LightGray,
                modifier = Modifier.padding(vertical = 4.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth().height(260.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Principles left column
                Column(modifier = Modifier.weight(1f).fillMaxHeight().verticalScroll(rememberScrollState())) {
                    Text("Principles", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                    Spacer(modifier = Modifier.height(4.dp))
                    principles.forEach { pr ->
                        val isChosen = selectedPrinciple == pr
                        val isMapped = answers.containsKey(pr)

                        val bcol = when {
                            isChosen -> MaterialTheme.colorScheme.secondary
                            isMapped -> MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
                            else -> Color.DarkGray
                        }

                        val bg = when {
                            isChosen -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.12f)
                            isMapped -> MaterialTheme.colorScheme.primary.copy(alpha = 0.05f)
                            else -> Color.Black.copy(0.3f)
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(bg)
                                .border(1.dp, bcol, RoundedCornerShape(6.dp))
                                .clickable { selectedPrinciple = pr }
                                .padding(6.dp)
                        ) {
                            Text(
                                text = pr,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isChosen || isMapped) Color.White else Color.LightGray
                            )
                        }
                    }
                }

                // Descriptions right column
                Column(modifier = Modifier.weight(1f).fillMaxHeight().verticalScroll(rememberScrollState())) {
                    Text("Semantic Meanings", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                    Spacer(modifier = Modifier.height(4.dp))
                    descriptions.forEach { ds ->
                        // Reverse search if this description is mapped to a principle
                        val mappedPrinciple = answers.filterValues { it == ds }.keys.firstOrNull()
                        val isLinked = mappedPrinciple != null

                        val strokeColor = if (isLinked) {
                            if (checked) {
                                val isCorrect = TestingRepository.modules
                                    .flatMap { it.subsections }
                                    .any { /* match fallback simple checks */ false } 
                                // Simplified checker based on reference
                                val refMatch = viewModel.matchingAnswers.value[mappedPrinciple] == ds
                                if (refMatch) Color(0xFF00FFB2) else Color(0xFFFF5252)
                            } else {
                                MaterialTheme.colorScheme.secondary
                            }
                        } else Color.DarkGray

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color.Black.copy(0.3f))
                                .border(1.dp, strokeColor, RoundedCornerShape(6.dp))
                                .clickable {
                                    val pr = selectedPrinciple
                                    if (pr != null) {
                                        viewModel.selectMatchingAnswer(pr, ds)
                                        selectedPrinciple = null
                                    }
                                }
                                .padding(6.dp)
                        ) {
                            Text(
                                text = ds,
                                fontSize = 9.sp,
                                color = if (isLinked) Color.White else Color.Gray,
                                lineHeight = 11.5.sp
                            )
                        }
                    }
                }
            }

            if (feedback.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.Black.copy(0.6f), RoundedCornerShape(8.dp))
                        .border(1.dp, Color.Gray.copy(0.15f), RoundedCornerShape(8.dp))
                        .padding(10.dp)
                ) {
                    Text(text = feedback, fontSize = 11.5.sp, color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { viewModel.verifyMatchingGame() },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1.2f)
                ) {
                    Text("Verify Match", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
                Button(
                    onClick = { viewModel.resetMatchingGame() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(0.8f)
                ) {
                    Text("Declassify & Clear", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun DefaultInteractionWidget() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(1.dp, Color.Gray.copy(0.15f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = "Module info",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Full Module Active Mastery Sandbox Ready",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = Color.White
            )
            Text(
                text = "Study the visual theories and checklists provided in this module's subsections. To apply your manual verification, defect logging, or automated scripting competencies, switch to the Active Labs tab!",
                fontSize = 11.sp,
                color = Color.LightGray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

// ======================== TAB 1: HANDS-ON PRACTICAL LABS SCREEN ========================

@Composable
fun HandsOnLabsTabScreen(viewModel: AppViewModel) {
    var activeLabIndex by remember { mutableStateOf(0) } // 0=Draft Case, 1=Lifecycle simulator, 2=Automation runner

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "QA Simulation Laboratories",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Practice real manual and automated testing operations. Create test specifications, triage defects, or command our automation compiler.",
            style = MaterialTheme.typography.bodySmall,
            color = Color.LightGray,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Lab Selector Tab Array
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            listOf("📝 Draft Cases", "💡 Lifecycle Sim", "💻 Automation Terminal").forEachIndexed { idx, label ->
                val chosen = activeLabIndex == idx
                val bg = if (chosen) MaterialTheme.colorScheme.primary.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant
                val str = if (chosen) MaterialTheme.colorScheme.primary else Color.Gray.copy(alpha = 0.2f)

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .background(bg)
                        .border(1.dp, str, RoundedCornerShape(10.dp))
                        .clickable { activeLabIndex = idx }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (chosen) MaterialTheme.colorScheme.primary else Color.White
                    )
                }
            }
        }

        Box(modifier = Modifier.fillMaxSize()) {
            when (activeLabIndex) {
                0 -> TestCaseLabView(viewModel)
                1 -> BugLifecycleLabView(viewModel)
                2 -> AutomationRunnerLabView(viewModel)
            }
        }
    }
}

@Composable
fun TestCaseLabView(viewModel: AppViewModel) {
    val cases by viewModel.testCases.collectAsStateWithLifecycle()

    var moduleExt by remember { mutableStateOf("Billing") }
    var titleExt by remember { mutableStateOf("") }
    var prereqExt by remember { mutableStateOf("") }
    var stepsExt by remember { mutableStateOf("") }
    var expectedExt by remember { mutableStateOf("") }

    val scroll = rememberScrollState()

    Column(modifier = Modifier.fillMaxSize().verticalScroll(scroll)) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            shape = RoundedCornerShape(14.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "🔨 Draft New Verification Formula",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = moduleExt,
                    onValueChange = { moduleExt = it },
                    label = { Text("App Module / Area") },
                    textStyle = TextStyle(fontSize = 12.sp, color = Color.White),
                    modifier = Modifier.fillMaxWidth().testTag("tc_mod_input")
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = titleExt,
                    onValueChange = { titleExt = it },
                    label = { Text("Case Title (Symptom/Goal)") },
                    textStyle = TextStyle(fontSize = 12.sp, color = Color.White),
                    modifier = Modifier.fillMaxWidth().testTag("tc_title_input")
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = prereqExt,
                    onValueChange = { prereqExt = it },
                    label = { Text("Pre-conditions / Staging States") },
                    textStyle = TextStyle(fontSize = 12.sp, color = Color.White),
                    modifier = Modifier.fillMaxWidth().testTag("tc_prereq_input")
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = stepsExt,
                    onValueChange = { stepsExt = it },
                    label = { Text("Exact Steps (Line by line)") },
                    textStyle = TextStyle(fontSize = 12.sp, color = Color.White),
                    modifier = Modifier.fillMaxWidth().height(80.dp).testTag("tc_steps_input")
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = expectedExt,
                    onValueChange = { expectedExt = it },
                    label = { Text("Expected Outcome (Oracle Statement)") },
                    textStyle = TextStyle(fontSize = 12.sp, color = Color.White),
                    modifier = Modifier.fillMaxWidth().testTag("tc_expected_input")
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        if (titleExt.isNotBlank() && expectedExt.isNotBlank()) {
                            viewModel.createTestCase(moduleExt, titleExt, prereqExt, stepsExt, expectedExt)
                            titleExt = ""
                            prereqExt = ""
                            stepsExt = ""
                            expectedExt = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().testTag("btn_save_tc")
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "Add symbol", tint = Color.Black)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Add to Verification Ledger", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.5.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "VERIFIED SYSTEM TEST MANUAL CASES LEDGER:",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(6.dp))

        cases.forEach { tc ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, Color.Gray.copy(0.12f))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = "${tc.id} [${tc.module}]",
                                color = MaterialTheme.colorScheme.secondary,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                        IconButton(
                            onClick = { viewModel.deleteTestCase(tc.id) },
                            modifier = Modifier.size(24.dp).testTag("delete_tc_${tc.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete Case Record",
                                tint = Color.Red,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    Text(
                        text = tc.title,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(top = 4.dp)
                    )

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Preconditions: ${tc.prerequisite}", fontSize = 11.5.sp, color = Color.LightGray)
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Execution Steps:\n${tc.steps}", fontSize = 11.5.sp, color = Color.LightGray, lineHeight = 14.sp)
                    
                    Spacer(modifier = Modifier.height(6.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.Black.copy(0.4f), RoundedCornerShape(6.dp))
                            .padding(8.dp)
                    ) {
                        Text(
                            text = "✔️ Expected Outcome: ${tc.expectedResult}",
                            fontSize = 11.sp,
                            color = Color(0xFF00FFB2),
                            lineHeight = 14.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BugLifecycleLabView(viewModel: AppViewModel) {
    val bug by viewModel.simulatorBug.collectAsStateWithLifecycle()
    val err by viewModel.simulationError.collectAsStateWithLifecycle()
    val logs by viewModel.bugLogs.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val scroll = rememberScrollState()

    Column(modifier = Modifier.fillMaxSize().verticalScroll(scroll)) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, Color.Gray.copy(0.1f))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🐞 Triaging Ticket: ${bug.id}",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    // Current Status Pill
                    val pillColor = when (bug.status) {
                        "New", "Reopened" -> Color(0xFFFFB300)
                        "Assigned", "Open" -> Color(0xFF00E5FF)
                        "Fixed" -> Color(0xFFC51162)
                        "Pending Retest" -> Color(0xFF9C27B0)
                        "Closed" -> Color(0xFF00FFB2)
                        else -> Color.Gray
                    }
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = pillColor.copy(alpha = 0.15f),
                        border = BorderStroke(1.dp, pillColor)
                    ) {
                        Text(
                            text = bug.status.uppercase(),
                            color = pillColor,
                            fontSize = 10.5.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = bug.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = bug.description,
                    fontSize = 12.sp,
                    color = Color.LightGray,
                    modifier = Modifier.padding(top = 4.dp),
                    lineHeight = 16.sp
                )

                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Steps to Reproduce:\n${bug.stepsToReproduce}",
                    fontSize = 11.5.sp,
                    color = Color.LightGray,
                    lineHeight = 14.sp
                )

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color.Gray.copy(0.15f))

                // Error validation panel
                if (err != null) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp)
                            .background(Color(0xFF3E1212), RoundedCornerShape(8.dp))
                            .border(1.2.dp, Color.Red, RoundedCornerShape(8.dp))
                            .padding(10.dp)
                    ) {
                        Text(
                            text = err!!,
                            fontSize = 11.5.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Interaction controls grid based on STLC bug laws
                Text(
                    text = "CHRONOLOGICAL STLC COMMAND BUTTONS:",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray,
                    modifier = Modifier.padding(bottom = 6.dp)
                )

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Button(
                            onClick = { viewModel.updateBugStatus("Triage") },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.weight(1f).testTag("bug_triage_btn"),
                            contentPadding = PaddingValues(vertical = 8.dp)
                        ) {
                            Text("Triage Defect", fontSize = 11.sp, color = Color.White)
                        }
                        Button(
                            onClick = { viewModel.updateBugStatus("Work") },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.weight(1f).testTag("bug_work_btn"),
                            contentPadding = PaddingValues(vertical = 8.dp)
                        ) {
                            Text("Start Coding Fix", fontSize = 11.sp, color = Color.White)
                        }
                        Button(
                            onClick = { viewModel.updateBugStatus("Fix") },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.weight(1f).testTag("bug_fix_btn"),
                            contentPadding = PaddingValues(vertical = 8.dp)
                        ) {
                            Text("Push Code Fix", fontSize = 11.sp, color = Color.White)
                        }
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Button(
                            onClick = { viewModel.updateBugStatus("SubmitRetest") },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.weight(1f).testTag("bug_retest_btn"),
                            contentPadding = PaddingValues(vertical = 8.dp)
                        ) {
                            Text("Deploy to QA Retest", fontSize = 10.5.sp, color = Color.Black, fontWeight = FontWeight.Bold)
                        }
                        Button(
                            onClick = { viewModel.updateBugStatus("VerifyPass") },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF003822)),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.weight(1f).testTag("bug_pass_btn"),
                            contentPadding = PaddingValues(vertical = 8.dp)
                        ) {
                            Text("Verify Fix -> Close", fontSize = 10.5.sp, color = Color(0xFF00FFB2), fontWeight = FontWeight.Bold)
                        }
                        Button(
                            onClick = { viewModel.updateBugStatus("VerifyFail") },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4C1D1D)),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.weight(1f).testTag("bug_fail_btn"),
                            contentPadding = PaddingValues(vertical = 8.dp)
                        ) {
                            Text("Fail Fix -> Reopen", fontSize = 10.5.sp, color = Color(0xFFFF5252), fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = { viewModel.resetBugSimulator() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black.copy(0.4f)),
                    border = BorderStroke(1.dp, Color.Gray),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Restart Simulator Scenario", fontSize = 11.5.sp, color = Color.White)
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "LIFECYCLE TRANSITION LOG HISTORY:",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(6.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.Black),
            shape = RoundedCornerShape(10.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                logs.forEach { log ->
                    Text(
                        text = log,
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace,
                        color = Color(0xFF00FFB2),
                        lineHeight = 14.sp,
                        modifier = Modifier.padding(vertical = 3.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun AutomationRunnerLabView(viewModel: AppViewModel) {
    val logs by viewModel.automationTerminalLogs.collectAsStateWithLifecycle()
    val running by viewModel.isAutomationRunning.collectAsStateWithLifecycle()
    val activeScript by viewModel.selectedScriptType.collectAsStateWithLifecycle()
    val browserState by viewModel.mockBrowserScreen.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize()) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            shape = RoundedCornerShape(14.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "🤖 Automation Engine Sandbox",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Choose an automated test suite layout. The compiler compiles lines and displays dynamic progress checks on our virtual browser screen!",
                    fontSize = 11.sp,
                    color = Color.LightGray,
                    modifier = Modifier.padding(vertical = 4.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    listOf("Cypress", "Selenium", "Postman API").forEach { type ->
                        val active = activeScript == type
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (active) MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f) else Color.Black.copy(0.4f))
                                .border(1.dp, if (active) MaterialTheme.colorScheme.secondary else Color.DarkGray, RoundedCornerShape(6.dp))
                                .clickable { viewModel.selectScriptType(type) }
                                .padding(vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(type, fontSize = 11.sp, color = if (active) Color.White else Color.Gray, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Virtual emulator / browser screen render
                Text(
                    text = "VIRTUAL BROWSER SCREEN MOCK:",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray,
                    modifier = Modifier.padding(bottom = 4.dp)
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF1E2430))
                        .border(1.2.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f), RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    // Browser Window Container
                    Column(modifier = Modifier.fillMaxSize()) {
                        // Browser Bar Tab
                        Row(
                            modifier = Modifier.fillMaxWidth().height(26.dp).background(Color(0xFF0F131A)).padding(horizontal = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                Box(modifier = Modifier.size(7.dp).background(Color(0xFFFF5252), CircleShape))
                                Box(modifier = Modifier.size(7.dp).background(Color(0xFFFFB300), CircleShape))
                                Box(modifier = Modifier.size(7.dp).background(Color(0xFF00FFB2), CircleShape))
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Surface(
                                modifier = Modifier.width(180.dp).height(16.dp),
                                shape = RoundedCornerShape(4.dp),
                                color = Color.DarkGray.copy(0.4f)
                            ) {
                                Text("https://shop-qa.com/login", color = Color.LightGray, fontSize = 9.sp, modifier = Modifier.padding(start = 4.dp))
                            }
                        }

                        // Screen render body based on active automation script steps
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            when (browserState) {
                                "Idle" -> {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Icon(imageVector = Icons.Default.Code, contentDescription = "Code icon", tint = Color.Gray, modifier = Modifier.size(28.dp))
                                        Text("Browser Engine: Standby", color = Color.Gray, fontSize = 11.5.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                                "Home" -> {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text("SHOP-QA ONLINE PORTAL", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                        Text("Please log in to check out", color = Color.Gray, fontSize = 10.5.sp)
                                    }
                                }
                                "TypeUser" -> {
                                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text("Typing Username...", color = MaterialTheme.colorScheme.secondary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                        Box(modifier = Modifier.fillMaxWidth().height(30.dp).background(Color.Black.copy(0.5f)).border(1.dp, Color.Gray).padding(4.dp)) {
                                            Text("alex_automation", color = Color.White, fontSize = 11.sp, fontFamily = FontFamily.Monospace)
                                        }
                                    }
                                }
                                "TypePass" -> {
                                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text("Typing Password...", color = MaterialTheme.colorScheme.secondary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                        Box(modifier = Modifier.fillMaxWidth().height(30.dp).background(Color.Black.copy(0.5f)).border(1.dp, Color.Gray).padding(4.dp)) {
                                            Text("••••••••••••••", color = Color.White, fontSize = 11.sp)
                                        }
                                    }
                                }
                                "Success" -> {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Icon(imageVector = Icons.Default.CheckCircle, contentDescription = "Passed icon", tint = Color(0xFF00FFB2), modifier = Modifier.size(36.dp))
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text("UAT SUITE RECONCILIATED", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                                        Text("Status Code: 200 OK - Dashboard Load Successful", color = Color.Gray, fontSize = 10.1.sp)
                                    }
                                }
                                "Failed" -> {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Icon(imageVector = Icons.Default.Cancel, contentDescription = "Failed icon", tint = Color.Red, modifier = Modifier.size(36.dp))
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text("DEADLOCK DETECTED", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text("TimeoutException: Element not present within 3000ms", color = Color.Red, fontSize = 10.sp)
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { viewModel.runAutomationSimulation() },
                    enabled = !running,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, disabledContainerColor = Color.DarkGray),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth().testTag("btn_run_automation")
                ) {
                    Text(
                        text = if (running) "Executing Script..." else "Run Automation Script Test",
                        color = if (running) Color.Gray else Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "QA COMPILER TERMINAL OUTPUT CONSOLE:",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(6.dp))

        Card(
            modifier = Modifier.fillMaxWidth().weight(1f),
            colors = CardDefaults.cardColors(containerColor = Color.Black),
            shape = RoundedCornerShape(10.dp)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(logs) { log ->
                    Text(
                        text = log,
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace,
                        color = if (log.contains("Passed") || log.contains("SUCCESS") || log.contains("successfully")) Color(0xFF00FFB2) else if (log.contains("Failed") || log.contains("Exception")) Color.Red else Color.LightGray,
                        lineHeight = 14.sp
                    )
                }
            }
        }
    }
}

// ======================== TAB 2: COMPREHENSIVE QUIZZES SCREEN ========================

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun ComprehensiveQuizTabScreen(viewModel: AppViewModel) {
    val qIndex by viewModel.currentQuestionIndex.collectAsStateWithLifecycle()
    val chosenIndex by viewModel.selectedAnswerIndex.collectAsStateWithLifecycle()
    val isSubmitted by viewModel.quizSubmitted.collectAsStateWithLifecycle()
    val scoreVal by viewModel.score.collectAsStateWithLifecycle()
    val quizFinished by viewModel.isQuizFinished.collectAsStateWithLifecycle()

    val total = TestingRepository.quizQuestions.size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "QA Specialist Certification Board",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Assess your proficiency in manual checking, BVA edge boundaries, test metrics, and software philosophies.",
            style = MaterialTheme.typography.bodySmall,
            color = Color.LightGray,
            modifier = Modifier.padding(bottom = 14.dp)
        )

        if (!quizFinished) {
            val question = TestingRepository.quizQuestions[qIndex]

            // Progress Metrics Row
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Review Question ${qIndex + 1} of $total", fontSize = 11.5.sp, color = Color.LightGray)
                Text(text = "Rating Profile: $scoreVal/$total Correct", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            }

            // Continuous Linear tracking indicators
            LinearProgressIndicator(
                progress = (qIndex + 1).toFloat() / total.toFloat(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = MaterialTheme.colorScheme.primary,
                trackColor = Color.DarkGray
            )

            // Dynamic question card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "[${question.moduleTitle.uppercase()}]",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.secondary,
                        letterSpacing = 1.sp
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = question.question,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    // Choices lists
                    question.options.forEachIndexed { optIndex, choice ->
                        val isSelected = chosenIndex == optIndex

                        val optionBgColor = when {
                            isSubmitted && optIndex == question.correctAnswerIndex -> Color(0xFF003822)
                            isSubmitted && isSelected && optIndex != question.correctAnswerIndex -> Color(0xFF4C1D1D)
                            isSelected -> MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                            else -> Color.Black.copy(0.4f)
                        }

                        val optionStrokeColor = when {
                            isSubmitted && optIndex == question.correctAnswerIndex -> Color(0xFF00FFB2)
                            isSubmitted && isSelected && optIndex != question.correctAnswerIndex -> Color(0xFFFF5252)
                            isSelected -> MaterialTheme.colorScheme.primary
                            else -> Color.DarkGray
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(optionBgColor)
                                .border(1.2.dp, optionStrokeColor, RoundedCornerShape(8.dp))
                                .clickable {
                                    if (!isSubmitted) {
                                        viewModel.answerQuestion(optIndex)
                                    }
                                }
                                .padding(12.dp)
                                .testTag("quiz_choice_$optIndex")
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(16.dp)
                                        .background(if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent, CircleShape)
                                        .border(1.5.dp, if (isSelected) MaterialTheme.colorScheme.primary else Color.Gray, CircleShape)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(text = choice, fontSize = 12.5.sp, color = Color.White)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    if (isSubmitted) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.Black.copy(0.6f), RoundedCornerShape(8.dp))
                                .border(1.dp, Color.Gray.copy(0.15f), RoundedCornerShape(8.dp))
                                .padding(12.dp)
                        ) {
                            Column {
                                val isCorrect = chosenIndex == question.correctAnswerIndex
                                val badgeText = if (isCorrect) "✓ CORRECT RATIONALE" else "✗ INCORRECT PATTERN"
                                val badgeColor = if (isCorrect) Color(0xFF00FFB2) else Color(0xFFFF5252)

                                Text(
                                    text = badgeText,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = badgeColor
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = question.explanation,
                                    fontSize = 12.sp,
                                    color = Color.LightGray,
                                    lineHeight = 15.sp
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                    }

                    if (!isSubmitted) {
                        Button(
                            onClick = { viewModel.submitAnswer(question.correctAnswerIndex) },
                            enabled = chosenIndex != null,
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, disabledContainerColor = Color.DarkGray),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.fillMaxWidth().height(46.dp).testTag("quiz_submit_btn")
                        ) {
                            Text("Confirm & Verify Correctness", fontWeight = FontWeight.Bold, color = if (chosenIndex != null) Color.Black else Color.Gray)
                        }
                    } else {
                        Button(
                            onClick = { viewModel.nextQuestion(total) },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.fillMaxWidth().height(46.dp).testTag("quiz_next_btn")
                        ) {
                            Text(
                                text = if (qIndex + 1 == total) "Examine Board Summary" else "Navigate Next Topic",
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                        }
                    }
                }
            }
        } else {
            // Certification / Report Card Screen
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.EmojiEvents,
                        contentDescription = "Trophy award logo",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(76.dp)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "QA Mastery Certificate of Achievement",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "This officially confirms that the user has successfully finished the Software Quality Assurance diagnostic assessment metrics syllabus.",
                        fontSize = 12.sp,
                        color = Color.LightGray,
                        textAlign = TextAlign.Center,
                        lineHeight = 16.sp
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Circular dynamic score progress
                    Box(
                        modifier = Modifier
                            .size(110.dp)
                            .background(Color.Black, CircleShape)
                            .border(3.dp, MaterialTheme.colorScheme.secondary, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "$scoreVal / $total",
                                fontSize = 26.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = "PASSED",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Gray,
                                letterSpacing = 1.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = { viewModel.resetQuiz() },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Recheck Assessment / Restart Board", color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

// ======================== TAB 3: CAREER & AI MOCK INTERVIEW SCREEN ========================

@Composable
fun CareerMentorTabScreen(viewModel: AppViewModel) {
    val selectedRole by viewModel.selectedMentorRole.collectAsStateWithLifecycle()
    val messages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val isAILoading by viewModel.isAILoading.collectAsStateWithLifecycle()
    
    val activeOfflineQuestIdx by viewModel.selectedOfflineQuestionIdx.collectAsStateWithLifecycle()
    val strategyRevealed by viewModel.revealedOfflineStrategy.collectAsStateWithLifecycle()

    var userTextResponse by remember { mutableStateOf("") }
    val keyboard = LocalSoftwareKeyboardController.current
    val focus = LocalFocusManager.current

    val activeRoleProfile = TestingRepository.careerProfiles.find { it.id == selectedRole } ?: TestingRepository.careerProfiles.first()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "QA Career Launcher: Roles & Interview Simulator",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Compare professional QA career archetypes, learn core recruitment skills, and launch our interactive AI Recruiter Mock Interview simulator!",
            style = MaterialTheme.typography.bodySmall,
            color = Color.LightGray,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Profiles selector Row
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            TestingRepository.careerProfiles.forEach { r ->
                val chosen = r.id == selectedRole
                val col = if (chosen) MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant
                val str = if (chosen) MaterialTheme.colorScheme.secondary else Color.Gray.copy(alpha = 0.2f)

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .background(col)
                        .border(1.dp, str, RoundedCornerShape(10.dp))
                        .clickable { viewModel.selectMentorRole(r.id) }
                        .padding(vertical = 10.dp, horizontal = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = r.title,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (chosen) Color.White else Color.Gray,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        // Active Profile Specifications Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, Color.Gray.copy(0.12f))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = activeRoleProfile.title,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFF003822),
                        border = BorderStroke(1.dp, Color(0xFF00FFB2))
                    ) {
                        Text(
                            text = activeRoleProfile.salaryRange,
                            color = Color(0xFF00FFB2),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }

                Text(
                    text = activeRoleProfile.subtitle,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.padding(top = 2.dp)
                )

                Text(
                    text = activeRoleProfile.description,
                    fontSize = 12.5.sp,
                    color = Color.LightGray,
                    modifier = Modifier.padding(top = 6.dp),
                    lineHeight = 16.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Responsibilities list
                Text(
                    text = "KEY ACCOUNTABILITIES & DUTIES:",
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.LightGray
                )
                activeRoleProfile.responsibilities.forEach { resp ->
                    Text(
                        text = "• $resp",
                        fontSize = 11.5.sp,
                        color = Color.LightGray,
                        modifier = Modifier.padding(start = 4.dp, top = 1.dp, bottom = 1.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Skills list
                Text(
                    text = "CRITICAL TOOLSETS & CERTIFICATIONS:",
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.LightGray
                )
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp).horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    activeRoleProfile.skillsNeeded.forEach { sk ->
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = Color.Black.copy(0.4f),
                            border = BorderStroke(1.dp, Color.DarkGray)
                        ) {
                            Text(
                                text = sk,
                                fontSize = 9.5.sp,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.Black.copy(0.4f), RoundedCornerShape(8.dp))
                        .padding(10.dp)
                ) {
                    Text(
                        text = "🎯 RECRUITMENT INTERVIEW PREPARATION TACTIC:\n${activeRoleProfile.prepTactics}",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.tertiary,
                        lineHeight = 15.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Large Cyber Recruiter Live Chat terminal
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.Black),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(8.dp).background(Color(0xFF00FFB2), CircleShape))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "LIVE AI RECRUITER SIMULATOR (GEMINI POWERED)",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        letterSpacing = 0.5.sp
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Chat Messages screen
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                        .background(Color(0xFF090B0F), RoundedCornerShape(8.dp))
                        .border(1.dp, Color.DarkGray, RoundedCornerShape(8.dp))
                        .padding(10.dp)
                ) {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(messages) { msg ->
                            val isAssistant = msg.sender == "assistant"
                            val bubbleBg = if (isAssistant) Color.DarkGray.copy(0.4f) else MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                            val align = if (isAssistant) Alignment.Start else Alignment.End

                            Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = align) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = bubbleBg,
                                    border = BorderStroke(1.dp, if (isAssistant) Color.DarkGray else MaterialTheme.colorScheme.primary.copy(0.3f))
                                ) {
                                    Text(
                                        text = msg.message,
                                        fontSize = 11.5.sp,
                                        color = Color.White,
                                        lineHeight = 14.5.sp,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }
                        }

                        if (isAILoading) {
                            item {
                                Text(
                                    text = "AI Recruiter is examining your answers & compiling metrics...",
                                    fontSize = 10.5.sp,
                                    color = MaterialTheme.colorScheme.secondary,
                                    fontFamily = FontFamily.Monospace,
                                    modifier = Modifier.padding(start = 4.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Send controls
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    OutlinedTextField(
                        value = userTextResponse,
                        onValueChange = { userTextResponse = it },
                        placeholder = { Text("Answer the interview challenge detail...") },
                        textStyle = TextStyle(fontSize = 12.sp, color = Color.White),
                        modifier = Modifier.weight(1f).testTag("chat_input"),
                        shape = RoundedCornerShape(10.dp),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                        keyboardActions = KeyboardActions(onSend = {
                            if (userTextResponse.isNotBlank()) {
                                viewModel.sendUserPrompt(userTextResponse)
                                userTextResponse = ""
                                keyboard?.hide()
                                focus.clearFocus()
                            }
                        })
                    )

                    Button(
                        onClick = {
                            if (userTextResponse.isNotBlank()) {
                                viewModel.sendUserPrompt(userTextResponse)
                                userTextResponse = ""
                                keyboard?.hide()
                                focus.clearFocus()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.height(48.dp).testTag("chat_send_btn")
                    ) {
                        Icon(imageVector = Icons.Default.Send, contentDescription = "Send", tint = Color.Black)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Offline Diagnostic Prep Library (Fail-safe module)
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            shape = RoundedCornerShape(14.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "💼 Offline Interview Diagnostic Prep Library",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = "Select a common QA interview question below. Study key strategy rationales and explore 'A+' model responses offline!",
                    fontSize = 11.sp,
                    color = Color.LightGray,
                    modifier = Modifier.padding(vertical = 4.dp)
                )

                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = Color.Gray.copy(0.15f))

                viewModel.offlineQuestions.forEachIndexed { qIdx, oq ->
                    val chosen = activeOfflineQuestIdx == qIdx
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 3.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (chosen) Color.Black.copy(0.4f) else Color.Transparent)
                            .border(1.dp, if (chosen) MaterialTheme.colorScheme.secondary else Color.Transparent, RoundedCornerShape(6.dp))
                            .clickable { viewModel.selectOfflineQuestion(qIdx) }
                            .padding(8.dp)
                    ) {
                        Text(
                            text = "Q${qIdx + 1}: ${oq.question}",
                            fontSize = 12.sp,
                            color = if (chosen) Color.White else Color.Gray,
                            fontWeight = if (chosen) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Show selected Prep strategy details
                val currentOfflineQuest = viewModel.offlineQuestions[activeOfflineQuestIdx]

                if (!strategyRevealed) {
                    Button(
                        onClick = { viewModel.revealStrategy() },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().testTag("reveal_strategy_btn")
                    ) {
                        Text("Reveal Response Strategy & Suggested Solution", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.Black.copy(0.4f), RoundedCornerShape(8.dp))
                            .padding(12.dp)
                    ) {
                        Text(
                            text = "💡 RECRUITMENT FOCUS & RATIONALE:",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                        Text(
                            text = currentOfflineQuest.answerGuideline,
                            fontSize = 12.sp,
                            color = Color.White,
                            lineHeight = 15.sp,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        Text(
                            text = "✨ A+ EXEMPLAR RESPONSE:",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF00FFB2)
                        )
                        Text(
                            text = currentOfflineQuest.sampleResponse,
                            fontSize = 11.5.sp,
                            color = Color.LightGray,
                            lineHeight = 15.sp
                        )
                    }
                }
            }
        }
    }
}
