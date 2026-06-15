package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.BuildConfig
import com.example.api.Content
import com.example.api.GeminiRequest
import com.example.api.Part
import com.example.api.RetrofitClient
import com.example.model.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class ChatMessage(val sender: String, val message: String)

class AppViewModel : ViewModel() {

    // --- Tab Selection ---
    // 0 = Learn (Theory), 1 = Practical Labs (Test Cases, Simulator, Automation), 2 = Quizzes, 3 = Career & AI Mock Interview
    private val _currentTab = MutableStateFlow(0)
    val currentTab = _currentTab.asStateFlow()

    fun selectTab(index: Int) {
        _currentTab.value = index
    }

    // --- Module & Syllabus State ---
    private val _selectedModuleId = MutableStateFlow("mod1")
    val selectedModuleId = _selectedModuleId.asStateFlow()

    private val _selectedSubsectionId = MutableStateFlow("sub1_1")
    val selectedSubsectionId = _selectedSubsectionId.asStateFlow()

    fun selectModule(moduleId: String) {
        _selectedModuleId.value = moduleId
        // Automatically default selected subsection to first subsection in selected module
        val defaultSub = TestingRepository.modules.find { it.id == moduleId }?.subsections?.firstOrNull()?.id ?: ""
        _selectedSubsectionId.value = defaultSub
    }

    fun selectSubsection(subsectionId: String) {
        _selectedSubsectionId.value = subsectionId
    }


    // --- BVA & EP Interactive Simulation State ---
    private val _bvaMinVal = MutableStateFlow("18")
    val bvaMinVal = _bvaMinVal.asStateFlow()

    private val _bvaMaxVal = MutableStateFlow("60")
    val bvaMaxVal = _bvaMaxVal.asStateFlow()

    data class BvaTestCase(val input: Int, val expected: String, val description: String)
    private val _bvaTestCases = MutableStateFlow<List<BvaTestCase>>(emptyList())
    val bvaTestCases = _bvaTestCases.asStateFlow()

    fun setBvaMin(value: String) {
        _bvaMinVal.value = value
        calculateBVA()
    }

    fun setBvaMax(value: String) {
        _bvaMaxVal.value = value
        calculateBVA()
    }

    init {
        calculateBVA()
        resetDragAndDrop()
        resetMatchingGame()
    }

    private fun calculateBVA() {
        val min = _bvaMinVal.value.toIntOrNull() ?: 18
        val max = _bvaMaxVal.value.toIntOrNull() ?: 60
        if (min >= max) {
            _bvaTestCases.value = emptyList()
            return
        }
        _bvaTestCases.value = listOf(
            BvaTestCase(min - 1, "Invalid / Rejected", "Off-by-one Below (Min - 1)"),
            BvaTestCase(min, "Valid / Accepted", "Lower Boundary Limit (Min)"),
            BvaTestCase(min + 1, "Valid / Accepted", "Immediate Inside Bound (Min + 1)"),
            BvaTestCase((min + max) / 2, "Valid / Accepted", "Mid-Range Nominal Value"),
            BvaTestCase(max - 1, "Valid / Accepted", "Immediate Inside Bound (Max - 1)"),
            BvaTestCase(max, "Valid / Accepted", "Upper Boundary Limit (Max)"),
            BvaTestCase(max + 1, "Invalid / Rejected", "Off-by-one Above (Max + 1)")
        )
    }


    // --- Testing Types Sorting Game State ---
    data class SortableItem(val name: String, val category: String)
    private val _allSortingItems = listOf(
        SortableItem("UI Header Alignment", "Functional"),
        SortableItem("Load Stress with 10k Users", "Non-Functional"),
        SortableItem("Loop Logic Branch Analysis", "Structural"),
        SortableItem("SQL Injection Vulnerability", "Non-Functional"),
        SortableItem("Adding Item to Shopping Bag", "Functional"),
        SortableItem("Statement Integration Match", "Structural"),
        SortableItem("Screen Privacy Protection", "Non-Functional"),
        SortableItem("UAT Checkout Verification", "Functional")
    )

    private val _sortingItemState = MutableStateFlow<List<SortableItem>>(emptyList())
    val sortingItemState = _sortingItemState.asStateFlow()

    private val _sortingAnswers = MutableStateFlow<Map<String, String>>(emptyMap()) // itemName -> category
    val sortingAnswers = _sortingAnswers.asStateFlow()

    private val _isSortingChecked = MutableStateFlow(false)
    val isSortingChecked = _isSortingChecked.asStateFlow()

    private val _sortingFeedback = MutableStateFlow("")
    val sortingFeedback = _sortingFeedback.asStateFlow()

    fun selectSortingAnswer(itemName: String, category: String) {
        val currentAnswers = _sortingAnswers.value.toMutableMap()
        currentAnswers[itemName] = category
        _sortingAnswers.value = currentAnswers
    }

    fun verifySortingGame() {
        _isSortingChecked.value = true
        var correctCount = 0
        val answers = _sortingAnswers.value
        _allSortingItems.forEach { item ->
            if (answers[item.name] == item.category) {
                correctCount++
            }
        }
        _sortingFeedback.value = if (correctCount == _allSortingItems.size) {
            "🎉 PERFECT! You sorted all $correctCount items into Functional, Non-Functional, and Structural categories flawlessly!"
        } else {
            "⚠️ Solved $correctCount of ${_allSortingItems.size} correctly. Some testing concepts are placed in incorrect categories. Take a look and retry!"
        }
    }

    fun resetDragAndDrop() {
        _sortingItemState.value = _allSortingItems.shuffled()
        _sortingAnswers.value = emptyMap()
        _isSortingChecked.value = false
        _sortingFeedback.value = ""
    }


    // --- 7 Principles Matching Game State ---
    data class MatchingPair(val principle: String, val description: String)
    private val _principlesReference = listOf(
        MatchingPair("Testing shows defects", "Testing can demonstrate that faults are present, but cannot prove their absolute absence."),
        MatchingPair("Exhaustive testing is impossible", "Testing absolutely everything (all inputs & routes) is unfeasible; use risk assessments to prioritize."),
        MatchingPair("Early testing", "QA activities should start as early as possible in the SDLC to catch errors before coding compiles."),
        MatchingPair("Defect clustering", "A small number of modules usually hold the vast majority of critical system defects."),
        MatchingPair("Pesticide paradox", "Repeating the same test cases over and over will eventually stop uncovering new bugs."),
        MatchingPair("Absence of errors fallacy", "Finding and resolving 100% of bugs is useless if the system fails to satisfy user needs.")
    )

    private val _principlesList = MutableStateFlow<List<String>>(emptyList())
    val principlesList = _principlesList.asStateFlow()

    private val _descriptionsList = MutableStateFlow<List<String>>(emptyList())
    val descriptionsList = _descriptionsList.asStateFlow()

    private val _matchingAnswers = MutableStateFlow<Map<String, String>>(emptyMap()) // principle -> description
    val matchingAnswers = _matchingAnswers.asStateFlow()

    private val _matchingFeedback = MutableStateFlow("")
    val matchingFeedback = _matchingFeedback.asStateFlow()

    private val _isMatchingChecked = MutableStateFlow(false)
    val isMatchingChecked = _isMatchingChecked.asStateFlow()

    fun selectMatchingAnswer(principle: String, description: String) {
        val current = _matchingAnswers.value.toMutableMap()
        current[principle] = description
        _matchingAnswers.value = current
    }

    fun verifyMatchingGame() {
        _isMatchingChecked.value = true
        var correct = 0
        val answers = _matchingAnswers.value
        _principlesReference.forEach { pair ->
            if (answers[pair.principle] == pair.description) {
                correct++
            }
        }
        _matchingFeedback.value = if (correct == _principlesReference.size) {
            "🎉 Outstanding! You matched all $correct testing principles with their exact semantic explanations!"
        } else {
            "⚠️ Matched $correct of ${_principlesReference.size} correctly. Double-check your mappings and recompute!"
        }
    }

    fun resetMatchingGame() {
        _principlesList.value = _principlesReference.map { it.principle }.shuffled()
        _descriptionsList.value = _principlesReference.map { it.description }.shuffled()
        _matchingAnswers.value = emptyMap()
        _isMatchingChecked.value = false
        _matchingFeedback.value = ""
    }


    // --- Lab 1: Test Case Manager State ---
    private val _testCases = MutableStateFlow<List<CustomTestCase>>(
        listOf(
            CustomTestCase(
                id = "TC-101",
                module = "Authentication",
                title = "Successful login with correct credentials",
                prerequisite = "User has an active, validated account",
                steps = "1. Navigate to /login\n2. Enter valid email 'tester@qa.com'\n3. Enter password 'secure123'\n4. Press Login button",
                expectedResult = "System transitions to customer Dashboard showing a welcoming toast"
            ),
            CustomTestCase(
                id = "TC-102",
                module = "Shopping Cart",
                title = "Add single nominal item to shopping bag",
                prerequisite = "User is logged in; catalogue stores is loaded",
                steps = "1. Locate item card with ID 224\n2. Click 'Add to Bag' button\n3. Observe the cart bubble icon",
                expectedResult = "Cart badge increments by 1. Item with ID 224 appears in shopping bag listing."
            )
        )
    )
    val testCases = _testCases.asStateFlow()

    fun createTestCase(module: String, title: String, prereq: String, steps: String, expected: String) {
        val newId = "TC-${(100 + _testCases.value.size + 1)}"
        val newCase = CustomTestCase(
            id = newId,
            module = module,
            title = title,
            prerequisite = prereq,
            steps = steps,
            expectedResult = expected
        )
        _testCases.value = _testCases.value + newCase
    }

    fun deleteTestCase(id: String) {
        _testCases.value = _testCases.value.filterNot { it.id == id }
    }


    // --- Lab 2: Bug Life Cycle Simulator ---
    private val _simulatorBug = MutableStateFlow(
        LabBug(
            id = "BUG-908",
            title = "Integer overflow when adding custom quantity to cart",
            severity = "Critical",
            status = "New",
            description = "Entering a very large integer amount (e.g., 9999999999) on the cart spinner bypasses front-end filters and crashes the payment gateway API during checkout.",
            stepsToReproduce = "1. Log in to checkout demo.\n2. Navigate to product detail page.\n3. Type '9999999999' as quantity.\n4. Click Add to Cart -> Press Pay."
        )
    )
    val simulatorBug = _simulatorBug.asStateFlow()

    private val _bugLogs = MutableStateFlow<List<String>>(
        listOf(
            "System: Bug BUG-908 was discovered and reported by QA Specialist. Status set to [New]."
        )
    )
    val bugLogs = _bugLogs.asStateFlow()

    private val _simulationError = MutableStateFlow<String?>(null)
    val simulationError = _simulationError.asStateFlow()

    fun updateBugStatus(action: String) {
        _simulationError.value = null
        val currentStatus = _simulatorBug.value.status
        var targetStatus = currentStatus
        var explanation = ""

        when (action) {
            "Triage" -> {
                // Must be New or Reopened to triage/assign
                if (currentStatus == "New" || currentStatus == "Reopened") {
                    targetStatus = "Assigned"
                    explanation = "QA triage board verified the issue. Defect was mapped to Dev Team. Status: [Assigned]."
                } else {
                    _simulationError.value = "⚠️ Invalid Transition: You can only Triage and Assign a bug that is currently in [New] or [Reopened] state!"
                }
            }
            "Work" -> {
                if (currentStatus == "Assigned") {
                    targetStatus = "Open"
                    explanation = "Lead Developer on-boarded and in-progress of debugging the codebase. Status: [Open]."
                } else {
                    _simulationError.value = "⚠️ Invalid Transition: To write code changes, the bug must first be [Assigned] to a developer!"
                }
            }
            "Fix" -> {
                if (currentStatus == "Open") {
                    targetStatus = "Fixed"
                    explanation = "Developer solved the overflow exception, disabled button clicks during network request, and pushed changes back to QA. Status: [Fixed]."
                } else {
                    _simulationError.value = "⚠️ Invalid Transition: Code fixes can only be completed when the bug is actively being worked on ([Open] state)!"
                }
            }
            "SubmitRetest" -> {
                if (currentStatus == "Fixed") {
                    targetStatus = "Pending Retest"
                    explanation = "Code deployed to QA Staging Sandbox environment. Awaiting QA verification. Status: [Pending Retest]."
                } else {
                    _simulationError.value = "⚠️ Invalid Transition: The bug must be marked as [Fixed] by developers before QA can begin retesting!"
                }
            }
            "VerifyPass" -> {
                if (currentStatus == "Pending Retest") {
                    targetStatus = "Closed"
                    explanation = "QA retested with 10 different invalid boundary sizes. Exception is resolved and handled elegantly. Ticket officially: [Closed]!"
                } else {
                    _simulationError.value = "⚠️ Invalid Transition: You cannot verify and complete a bug fix unless it is currently [Pending Retest] in staging!"
                }
            }
            "VerifyFail" -> {
                if (currentStatus == "Pending Retest") {
                    targetStatus = "Reopened"
                    explanation = "QA Retest failed! Double clicking checkout still results in a double charge API deadlock. Defect re-logged. Status: [Reopened]."
                } else {
                    _simulationError.value = "⚠️ Invalid Transition: You can only reject/fail a fix if the bug is currently under test in [Pending Retest] state!"
                }
            }
        }

        if (targetStatus != currentStatus) {
            _simulatorBug.value = _simulatorBug.value.copy(status = targetStatus)
            _bugLogs.value = _bugLogs.value + explanation
        }
    }

    fun resetBugSimulator() {
        _simulatorBug.value = LabBug(
            id = "BUG-908",
            title = "Integer overflow when adding custom quantity to cart",
            severity = "Critical",
            status = "New",
            description = "Entering a very large integer amount (e.g., 9999999999) on the cart spinner bypasses front-end filters and crashes the payment gateway API during checkout.",
            stepsToReproduce = "1. Log in to checkout demo.\n2. Navigate to product detail page.\n3. Type '9999999999' as quantity.\n4. Click Add to Cart -> Press Pay."
        )
        _bugLogs.value = listOf(
            "System: Bug BUG-908 was discovered and reported by QA Specialist. Status set to [New]."
        )
        _simulationError.value = null
    }


    // --- Lab 3: Automation Sandbox Terminal Runner ---
    private val _automationTerminalLogs = MutableStateFlow<List<String>>(
        listOf(
            "QA-Runner: Staging runner sandbox loaded. Select an automation script from the toggles and press [Run Automation]."
        )
    )
    val automationTerminalLogs = _automationTerminalLogs.asStateFlow()

    private val _selectedScriptType = MutableStateFlow("Cypress") // "Cypress", "Selenium", "Postman API"
    val selectedScriptType = _selectedScriptType.asStateFlow()

    private val _isAutomationRunning = MutableStateFlow(false)
    val isAutomationRunning = _isAutomationRunning.asStateFlow()

    private val _mockBrowserScreen = MutableStateFlow("Idle") // "Idle", "Home", "TypeUser", "TypePass", "Success", "Failed"
    val mockBrowserScreen = _mockBrowserScreen.asStateFlow()

    fun selectScriptType(type: String) {
        _selectedScriptType.value = type
        _automationTerminalLogs.value = listOf("QA-Runner: Switched sandbox config to $type script.")
        _mockBrowserScreen.value = "Idle"
    }

    fun runAutomationSimulation() {
        if (_isAutomationRunning.value) return
        _isAutomationRunning.value = true
        _automationTerminalLogs.value = emptyList()

        viewModelScope.launch {
            when (_selectedScriptType.value) {
                "Cypress" -> executeCypressSim()
                "Selenium" -> executeSeleniumSim()
                "Postman API" -> executePostmanSim()
            }
            _isAutomationRunning.value = false
        }
    }

    private suspend fun executeCypressSim() {
        val steps = listOf(
            "Cypress: Launching Headless Chromium Browser Spec: login_spec.js" to "Home",
            "Cypress: cy.visit('https://shop-qa.com/login') - Status: 200 OK" to "Home",
            "Cypress: cy.get('#username').type('alex_automation')" to "TypeUser",
            "Cypress: cy.get('#password').type('secretPass111')" to "TypePass",
            "Cypress: cy.get('button[type=submit]').click()" to "Success",
            "Cypress: Assertion Passed! cy.url() should include '/dashboard'" to "Success",
            "Cypress: Test Suite: [User Login Flows] passed successfully in 3240ms! 🚀" to "Success"
        )
        for (step in steps) {
            _automationTerminalLogs.value = _automationTerminalLogs.value + step.first
            _mockBrowserScreen.value = step.second
            delay(500)
        }
    }

    private suspend fun executeSeleniumSim() {
        val steps = listOf(
            "Selenium: ChromeDriver initialized (v124.0.1)" to "Home",
            "Selenium: driver.get('https://shop-qa.com/cart')" to "Home",
            "Selenium: Finding element by ID 'checkout-btn' ... FOUND" to "Home",
            "Selenium: Clicking checkout button..." to "TypeUser",
            "Selenium: Waiting for popup modal using WebDriverWait ..." to "TypePass",
            "Selenium: Assertion Failed! expected 'Success modal' but caught NullPointerException: element timed out after 3000ms ❌" to "Failed",
            "Selenium: Closing chromedriver process." to "Failed"
        )
        for (step in steps) {
            _automationTerminalLogs.value = _automationTerminalLogs.value + step.first
            _mockBrowserScreen.value = step.second
            delay(550)
        }
    }

    private suspend fun executePostmanSim() {
        val steps = listOf(
            "Postman: Executing collection [Payment Gateway Mock APIs]" to "Home",
            "Postman: POST https://api-qa.com/v1/auth/token -> 200 OK" to "Home",
            "Postman: Extracted JWT authorization token header." to "TypeUser",
            "Postman: POST https://api-qa.com/v1/checkout/charge -> Body quantity = -5" to "TypePass",
            "Postman: Response 400 Bad Request. Message: 'Quantity must be positive integer'" to "Success",
            "Postman: Assertion Passed! Pm.response.to.have.status(400)" to "Success",
            "Postman: Assertion Passed! PM checks verified successfully. 2/2 tests passed!" to "Success"
        )
        for (step in steps) {
            _automationTerminalLogs.value = _automationTerminalLogs.value + step.first
            _mockBrowserScreen.value = step.second
            delay(450)
        }
    }


    // --- Quiz State ---
    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex = _currentQuestionIndex.asStateFlow()

    private val _selectedAnswerIndex = MutableStateFlow<Int?>(null)
    val selectedAnswerIndex = _selectedAnswerIndex.asStateFlow()

    private val _quizSubmitted = MutableStateFlow(false)
    val quizSubmitted = _quizSubmitted.asStateFlow()

    private val _score = MutableStateFlow(0)
    val score = _score.asStateFlow()

    private val _isQuizFinished = MutableStateFlow(false)
    val isQuizFinished = _isQuizFinished.asStateFlow()

    fun answerQuestion(index: Int) {
        if (!_quizSubmitted.value) {
            _selectedAnswerIndex.value = index
        }
    }

    fun submitAnswer(correctIndex: Int) {
        if (_selectedAnswerIndex.value != null && !_quizSubmitted.value) {
            _quizSubmitted.value = true
            if (_selectedAnswerIndex.value == correctIndex) {
                _score.value += 1
            }
        }
    }

    fun nextQuestion(totalQuestions: Int) {
        _selectedAnswerIndex.value = null
        _quizSubmitted.value = false
        if (_currentQuestionIndex.value + 1 < totalQuestions) {
            _currentQuestionIndex.value += 1
        } else {
            _isQuizFinished.value = true
        }
    }

    fun resetQuiz() {
        _currentQuestionIndex.value = 0
        _selectedAnswerIndex.value = null
        _quizSubmitted.value = false
        _score.value = 0
        _isQuizFinished.value = false
    }


    // --- Career Mentor & AI Mock Interview State ---
    private val _selectedMentorRole = MutableStateFlow("manual_qa") // "manual_qa", "auto_qa", "sdet"
    val selectedMentorRole = _selectedMentorRole.asStateFlow()

    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chatMessages = _chatMessages.asStateFlow()

    private val _isAILoading = MutableStateFlow(false)
    val isAILoading = _isAILoading.asStateFlow()

    // Offline Mock Interview Questions and strategies
    data class OfflineInterviewQuestion(val question: String, val answerGuideline: String, val sampleResponse: String)
    val offlineQuestions = listOf(
        OfflineInterviewQuestion(
            "How do you prioritize your test cases when there is compressed timeframe before release?",
            "Focus on business-risk level. Define high-value customer journeys (Smoke tests). Use a risk impact matrix and prioritize P0 paths first.",
            "I apply risk-based testing. I prioritize the primary core user flows (happy paths like register, add item, and check out) as severity P0. Next, I execute regression scripts on historical bug-prone components (Defect Clustering). I mark cosmetic or minor features as P2/P3 to test only if time permits."
        ),
        OfflineInterviewQuestion(
            "What do you do if a developer rejects your bug report saying 'It is not a bug, it's a feature' or 'It works on my machine'?",
            "Cite the original specifications/acceptance criteria. Provide clean replication instructions, video proof, and screen logs. Avoid emotional debate.",
            "I do not argue. First, I double-check the requirements specification/User Story acceptance criteria. If it clearly violates requirements, I attach my direct steps, environment, device data, and screen captures. I then host a brief sync with the developer or product owner to align expectations."
        ),
        OfflineInterviewQuestion(
            "What is the difference between explicit wait and implicit wait in test automation scripts?",
            "Implicit wait is a global retry threshold for all elements. Explicit wait targets a specific condition (like elementToBeClickable) for a custom time.",
            "Implicit wait applies a generic, global timeout limit on the entire web driver lifecycle. Explicit wait, on the other hand, is highly targeted, pausing execution conditionally for a specific element (e.g., waiting specifically for a Loading spinner to vanish or checkout dialog to turn active). This prevents flaky tests."
        )
    )

    private val _selectedOfflineQuestionIdx = MutableStateFlow(0)
    val selectedOfflineQuestionIdx = _selectedOfflineQuestionIdx.asStateFlow()

    private val _revealedOfflineStrategy = MutableStateFlow(false)
    val revealedOfflineStrategy = _revealedOfflineStrategy.asStateFlow()

    fun selectOfflineQuestion(idx: Int) {
        _selectedOfflineQuestionIdx.value = idx
        _revealedOfflineStrategy.value = false
    }

    fun revealStrategy() {
        _revealedOfflineStrategy.value = true
    }

    fun selectMentorRole(role: String) {
        _selectedMentorRole.value = role
        clearChatForRole(role)
    }

    private fun clearChatForRole(role: String) {
        val roleTitle = when (role) {
            "manual_qa" -> "Manual QA Lead Specialist"
            "auto_qa" -> "Senior QA Automation Architect"
            else -> "Lead SDET Infrastructure Director"
        }
        _chatMessages.value = listOf(
            ChatMessage(
                "assistant",
                "Hello! I am your interactive AI Mock Recruiter conducting your virtual technical diagnostic for our **$roleTitle** vacancy.\n\nLet's get started. To evaluate your competencies, please answer the following challenge:\n\n**Question:** \"How do you design, optimize, and prioritize test coverage for an advanced, high-velocity checkout transaction that occasionally fails asynchronously?\""
            )
        )
    }

    init {
        clearChatForRole("manual_qa")
    }

    fun sendUserPrompt(text: String) {
        if (text.isBlank()) return

        // Append user prompt first
        _chatMessages.value = _chatMessages.value + ChatMessage("user", text)
        _isAILoading.value = true

        viewModelScope.launch {
            try {
                val roleTitle = when (_selectedMentorRole.value) {
                    "manual_qa" -> "Manual QA Lead"
                    "auto_qa" -> "Senior Automation Architect"
                    else -> "Lead SDET Developer"
                }
                val instructions = """
                    You are an expert, supportive Chief QA Technical Recruiter conducting a live mock technical interview for a highly demanding $roleTitle role.
                    Your objective is to:
                    1. Read the candidate's last response carefully.
                    2. Provide a constructive, educational performance assessment. Assign a conversational mock score or Grade (e.g., A, B, C, or Needs Improvement) for that specific answer, highlighting specific software testing terminologies they correctly used or missed (such as boundary value analysis, defect clustering, explicit wait, risk matrix, or test latency).
                    3. Offer brief advice on how an expert would answers that challenge.
                    4. Ask one follow-up technical software testing question relevant to their chosen path ($roleTitle). Keep your questions advanced, interesting, and practical.
                    Be extremely clear, direct, professional, and supportive. Use markdown formatting with clear headings.
                """.trimIndent()

                val requestBody = GeminiRequest(
                    contents = listOf(
                        Content(parts = listOf(Part(text = text)))
                    ),
                    systemInstruction = Content(parts = listOf(Part(text = instructions)))
                )

                val key = BuildConfig.GEMINI_API_KEY
                if (key.isBlank() || key == "MY_GEMINI_API_KEY" || key.contains("PLACEHOLDER") || key == "MY_API_KEY") {
                    _chatMessages.value = _chatMessages.value + ChatMessage(
                        "assistant",
                        "⚠️ GEMINI_API_KEY is currently offline. No worries! Our elite offline study companion is active below this panel. Prepare your responses, explore standard QA questions, and review suggested strategies to excel in your technical interviews!"
                    )
                    return@launch
                }

                val response = withContext(Dispatchers.IO) {
                    RetrofitClient.api.generateContent(key, requestBody)
                }

                val textReply = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                    ?: "I received your response but returned an empty assessment. Let's try rephrasing your QA verification strategies!"

                _chatMessages.value = _chatMessages.value + ChatMessage("assistant", textReply)

            } catch (e: Exception) {
                e.printStackTrace()
                _chatMessages.value = _chatMessages.value + ChatMessage(
                    "assistant",
                    "❌ Connection Timeout: Could not connect to the interactive AI panel. If you are offline, you can study the key questions and strategies in our Offline Interviewer section below. Detail: ${e.localizedMessage ?: "Unknown API response."}"
                )
            } finally {
                _isAILoading.value = false
            }
        }
    }

    fun clearChat() {
        clearChatForRole(_selectedMentorRole.value)
    }
}
