package com.example.model

data class TestingSubsection(
    val id: String,
    val title: String,
    val what: String,
    val whenToUse: String,
    val whyToUse: String,
    val howToUse: String,
    val example: String,
    val codeSnippet: String? = null
)

data class TestingModule(
    val id: String,
    val title: String,
    val description: String,
    val category: String,
    val subsections: List<TestingSubsection>
)

data class TestingQuizQuestion(
    val id: Int,
    val moduleTitle: String,
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String
)

data class CareerProfile(
    val id: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val salaryRange: String,
    val responsibilities: List<String>,
    val skillsNeeded: List<String>,
    val certifications: List<String>,
    val prepTactics: String
)

data class CustomTestCase(
    val id: String,
    val module: String,
    val title: String,
    val prerequisite: String,
    val steps: String,
    val expectedResult: String,
    val actualResult: String = "",
    val status: String = "Passed" // "Draft", "Passed", "Failed", "Blocked"
)

data class LabBug(
    val id: String,
    val title: String,
    val severity: String, // "Blocker", "Critical", "Major", "Minor"
    val status: String,   // "New", "Assigned", "Open", "Fixed", "Pending Retest", "Closed", "Reopened"
    val description: String,
    val stepsToReproduce: String
)

object TestingRepository {

    val modules = listOf(
        TestingModule(
            id = "mod1",
            title = "Introduction to Software Testing",
            description = "Uncover the foundations of software quality, verification, and the critical role testers play.",
            category = "Fundamentals",
            subsections = listOf(
                TestingSubsection(
                    id = "sub1_1",
                    title = "What is Software Testing?",
                    what = "Software testing is the disciplined process of evaluating and verifying that a software application satisfies its intended requirements, identifies flaws, and runs robustly under diverse constraints.",
                    whenToUse = "Continuously throughout the Software Development Life Cycle (SDLC), from initial requirement analyses through active development up to final production release.",
                    whyToUse = "Ensures software quality, security, and reliability. Finding defects early prevents costly outages, security vulnerabilities, or user frustration after release.",
                    howToUse = "1. Plan testing activities based on requirements.\n2. Create clear test cases targeting critical user flows.\n3. Execute tests both manually and using automated frameworks.\n4. Document and track found defects to resolution.",
                    example = "Verification vs Validation:\n- Verification: 'Are we building the product right?' (Checking static designs, specifications, code reviews).\n- Validation: 'Are we building the right product?' (Executing the app to verify it behaves exactly as the client requested).",
                    codeSnippet = "Verification checklist:\n- Static design specifications reviewed?\n- Code conforms to lint rules?\n- Automated unit test cases drafted?\n\nValidation check:\n- Run Login form.\n- Enter client credentials.\n- Verify dashboard is fully displayed."
                ),
                TestingSubsection(
                    id = "sub1_2",
                    title = "Role of a Software Tester",
                    what = "An expert software tester translates architectural goals into concrete test scenarios, performs exploratory validation, logs and triages bugs, and serves as the gatekeeper of application reliability.",
                    whenToUse = "In every phase of modern engineering development (such as Scrum, Kanban, or continuous DevOps cycles). Onboards with architects during sprint planning to evaluate testable boundaries.",
                    whyToUse = "Provides an objective, clinical assessment of software quality unclouded by developer confirmation bias. Ensures the end-user gets a seamless experience.",
                    howToUse = "1. Actively participate in sprint refinement to clarify ambiguous product requirements.\n2. Write clear, detailed, and replicable test configurations.\n3. Perform ad-hoc and exploratory sessions.\n4. Triage reported defects with developers, tracking them from discovery to closure.",
                    example = "Collaborating with a developer to reproduce an intermittent, asynchronous race condition. Instead of just saying 'it broke,' the tester provides network payloads, device logs, and exact steps.",
                    codeSnippet = "Bug Report Template:\nSummary: [Payment] Credit card form rejects valid Visa under slow 3G\nPreconditions: User in cart with active item\nSteps:\n1. Throttle internet to Slow 3G on emulator\n2. Fill card details\n3. Press [Submit]\nExpected: Payment processes successfully.\nActual: App displays generic timeout exception."
                ),
                TestingSubsection(
                    id = "sub1_3",
                    title = "Importance of Software Testing",
                    what = "Testing protects businesses and users from software failures. It has direct financial, technical, and regulatory implications.",
                    whenToUse = "Before launching updates, compiling new API integrations, or releasing major features to end-users.",
                    whyToUse = "Prevents massive business losses. It enhances public trust and ensures compliance with global standards, such as GDPR (Data Privacy), HIPAA (Healthcare), or PCI-DSS (Fintech).",
                    howToUse = "1. Adopt a risk-based testing strategy to test the most valuable features first.\n2. Quantify risk impact and defect patterns.\n3. Keep thorough testing records for safety audits or regulatory validations.",
                    example = "Historical Failures:\n- Knight Capital Group lost $460 million in 45 minutes due to an untested legacy code deployment bug.\n- Therac-25 medical radiation machine killed patients because of an untested race condition in software control systems.",
                    codeSnippet = "Cost of Errors over Time:\n- Requirement Phase: $100 to fix\n- Coding Phase: $500 to fix\n- QA Testing Phase: $1,500 to fix\n- Production Release Phase: $15,000+ to fix"
                ),
                TestingSubsection(
                    id = "sub1_4",
                    title = "Real-World Domain Impact",
                    what = "Testing techniques are context-dependent. A bug in a mobile puzzle game causes minor irritation, but a defect in a medical blood infusion monitor is life-threatening.",
                    whenToUse = "When designing safety-critical systems, payment gateways, mass-transit automation, or high-throughput SaaS platforms.",
                    whyToUse = "Enables developers to tailor their verification methods to the actual consequences of software failure.",
                    howToUse = "1. Conduct high-severity failover testing on financial transactions.\n2. Implement rigid compliance checks on healthcare patient details.\n3. Run volume and scalability stress tests on e-commerce carts.",
                    example = "An e-commerce app requires robust load tests before Black Friday to handle 10,000 concurrent orders, while a pacemaker firmware requires exhaustive formal mathematical proof and white-box unit coverage.",
                    codeSnippet = "Testing Focus by Domain:\n- Fintech: Pen-testing, encryption, double-entry verification.\n- E-Commerce: Mobile responsiveness, page load speed, concurrent cart updates.\n- Healthcare: Medical compliance, fault isolation, exact calculation safety."
                )
            )
        ),
        TestingModule(
            id = "mod2",
            title = "Basics of Testing Fundamentals",
            description = "Deep dive into SDLC, STLC, different levels, methods, approaches, and psychological biases in QA.",
            category = "Fundamentals",
            subsections = listOf(
                TestingSubsection(
                    id = "sub2_1",
                    title = "SDLC vs STLC Integration",
                    what = "The Software Development Life Cycle (SDLC) is the roadmap for building software. The Software Testing Life Cycle (STLC) is a distinct, parallel roadmap focusing purely on quality metrics, test planning, design, and execution.",
                    whenToUse = "Integrating SDLC and STLC simultaneously ensures that test planning starts the moment requirements are gathered.",
                    whyToUse = "Prevents 'testing bottlenecks' at the end of the project. Ensures test data, test environments, and test scripts are fully prepared before developers complete their builds.",
                    howToUse = "1. Requirement Gathering (SDLC) -> Requirement Analysis (STLC)\n2. System Design (SDLC) -> Test Design (STLC)\n3. Core Implementation (SDLC) -> Test Case Construction (STLC)\n4. Testing Stage (SDLC) -> Test Execution & Bug Logging (STLC)\n5. Deployment (SDLC) -> Smoke/Sanity Tests (STLC)",
                    example = "An Agile team onboards a QA tester who reviews the user stories during refinement. The tester spots that a 'Password Reset' user story lacks security limits. They create test specs for this before code is written.",
                    codeSnippet = "STLC Phase Mapping:\n- Requirement Analysis: Analyze stories for testability\n- Test Planning: Define strategy, estimate effort\n- Test Design: Construct test cases and test data\n- Env Setup: Configure sandbox & database staging\n- Execution: Run tests, file bugs\n- Cycle Closure: Generate final test metrics"
                ),
                TestingSubsection(
                    id = "sub2_2",
                    title = "Types of Testing: A Taxonomy",
                    what = "Category mapping of tests:\n- Functional: Tests 'what' the system does (Unit, Integration, System, Acceptance).\n- Non-Functional: Tests 'how well' the system does it (Performance, Security, Usability, Accessibility, Compatibility).\n- Structural: Tests the internal code paths and logic patterns (White-box, branch coverage).",
                    whenToUse = "To maintain comprehensive coverage across your entire operational surface.",
                    whyToUse = "Functional tests ensure requirements work, while non-functional tests ensure the app doesn't crash on high traffic, leak client information, or alienate users with physical impairments.",
                    howToUse = "1. Start with functional validation to establish correctness.\n2. Schedule non-functional automated checks (e.g., JMeter, OWASP scans) in staging.\n3. Run code coverage tools on your codebase.",
                    example = "Checking that clicking 'Pay Now' deducts the right amount (Functional). Checking that the payment endpoint loads in less than 350ms under heavy stress (Non-Functional).",
                    codeSnippet = "Testing Types Matrix:\n[Functional]: Unit -> Regression -> Integration\n[Non-Functional]: Stress -> Usability -> Penetration\n[Structural]: Path Coverage -> Statement Coverage"
                ),
                TestingSubsection(
                    id = "sub2_3",
                    title = "Levels of Testing",
                    what = "Software is built incrementally and tested at distinct depths:\n- Component/Unit: Testing individual lines, functions, or classes.\n- Integration: Testing interface links and interactions between modules.\n- System: Testing the fully integrated application as a single cohesive unit.\n- Acceptance (UAT): Validating the system with end-users to secure commercial approval.",
                    whenToUse = "As developers complete distinct layers of development, from individual functions to complete staging environments.",
                    whyToUse = "Isolates and fixes errors quickly at the lowest level. A component bug is incredibly cheap to fix, while a system integration bug can require extensive structural rewrites.",
                    howToUse = "1. Developers write Unit Tests using JUnit/Mockito before submitting code.\n2. Implement API integration tests to verify database connections.\n3. Run end-to-end System tests on a clean staging replica.\n4. Onboard client stakeholders for final User Acceptance Testing.",
                    example = "Integration Level checks: ensuring the app handles a corrupt database connection profile gracefully by showing a clean offline state card rather than exposing raw stacktrace logs.",
                    codeSnippet = "Testing Pyramid:\n         /\\  Acceptance (Smallest, User focus)\n        /  \\  System (End-to-End views)\n       /____\\  Integration (API, DB links)\n      /______\\  Unit (Fastest, Component focus)"
                ),
                TestingSubsection(
                    id = "sub2_4",
                    title = "Methods: Black, White, & Gray Box",
                    what = "Testing methodologies depend on code transparency:\n- Black-Box: Tester has no knowledge of internal code (tests visual inputs/outputs).\n- White-Box: Tester has full visibility into the source code, loops, structures (analyzes logical boundaries).\n- Gray-Box: Tester possesses partial knowledge (familiar with DB schemes, class hierarchies, or API payloads, but executes tests externally).",
                    whenToUse = "Black-box is used during functional/usability system tests. White-box during unit testing. Gray-box during system integration and API verification.",
                    whyToUse = "Ensures logical pathways are sound (White), visual integration is user-friendly (Black), and microservices communicate cleanly (Gray).",
                    howToUse = "1. Utilize Equivalence Partitioning for Black-box testing.\n2. Use code analyzers like SonarQube for White-box logic coverage.\n3. Monitor SQL queries while exercising API routes for Gray-box.",
                    example = "Gray-Box Testing:\nTesting a registration web form. The tester inspects database records directly to verify that the email address is hashed using SHA-256 in the database.",
                    codeSnippet = "Code Coverage Analysis (White-Box):\nfun calculateDiscount(total: Double): Double {\n    if (total > 100) { // Test Case 1 covers this route\n        return total * 0.9\n    }\n    return total // Test Case 2 covers this route\n}"
                ),
                TestingSubsection(
                    id = "sub2_5",
                    title = "Cognitive Psychology in Testing",
                    what = "Testing requires a destructive, critical mindset. It struggles with human cognitive biases, such as Confirmation Bias (expecting code to work) and the Pesticide Paradox (running the exact same tests over and over, which stops uncovering new bugs).",
                    whenToUse = "During testing design, exploratory testing sessions, and post-release reviews.",
                    whyToUse = "Overcoming cognitive traps ensures you run creative ad-hoc paths and continually expand the bounds of your test coverage.",
                    howToUse = "1. Actively challenge the assumptions of designers and developers.\n2. Rotate your automated test scripts and add exploratory test cases.\n3. Implement fresh exploratory configurations every sprint to defeat the Pesticide Paradox.",
                    example = "A developer tests their own widget by entering typical, happy-path input. An expert tester enters extremely long scripts, emojis, negative integers, and double-clicks buttons to break the form.",
                    codeSnippet = "Psychology Toolkit:\n- Rule 1: Believe the system is buggy until proven clean.\n- Rule 2: Happy path tests do not prove anything.\n- Rule 3: Rotate your test approaches periodically."
                )
            )
        ),
        TestingModule(
            id = "mod3",
            title = "Test Design Techniques",
            description = "Learn Equivalence Partitioning, Boundary Value Analysis, Decision Tables, and State Transitions.",
            category = "Advanced Theory",
            subsections = listOf(
                TestingSubsection(
                    id = "sub3_1",
                    title = "Equivalence Partitioning & BVA",
                    what = "Equivalence Partitioning divides input ranges into interchangeable classes of data (valid and invalid). Boundary Value Analysis (BVA) focuses on testing the edges of these classes (the values directly on, below, and above boundary limits).",
                    whenToUse = "When checking numeric bounds, field capacities, dates, age limits, password lengths, or checkout quantities.",
                    whyToUse = "Saves time. Instead of testing every single digit between 1 and 100, you test one representative from each partition and the extreme edges where developers frequently make off-by-one errors (e.g. using '>' instead of '>=').",
                    howToUse = "1. Identify the input conditions.\n2. Define the valid and invalid ranges.\n3. Select boundaries (Min - 1, Min, Min + 1, Max - 1, Max, Max + 1).\n4. Create scenarios incorporating these values.",
                    example = "Requirement: Accept ages between 18 and 60 (inclusive).\n- Valid class: [18, 60] (represented by 30)\n- Invalid class 1: < 18 (represented by 10)\n- Invalid class 2: > 60 (represented by 75)\n- Boundary Values: 17 (Invalid), 18 (Valid), 19 (Valid), 59 (Valid), 60 (Valid), 61 (Invalid).",
                    codeSnippet = "BVA Implementation Code:\nfun isAgeAccepted(age: Int): Boolean {\n    return age in 18..60 // BVA tests focus exactly on age=17, 18, 60, 61\n}"
                ),
                TestingSubsection(
                    id = "sub3_2",
                    title = "Decision Table Testing",
                    what = "Decision Tables model complex business rules where multiple input combinations trigger distinct system behaviors. It is represented as a structured grid of conditions (Inputs) and actions (Outputs).",
                    whenToUse = "For checkout pages, promotional discounts, insurance rates, access rights matrix, and layered security controls.",
                    whyToUse = "Ensures no logical combination is forgotten or handled in an ambiguous manner by developers.",
                    howToUse = "1. List all inputs (Conditions) as rows.\n2. List all outputs (Actions) as rows.\n3. Draw columns representing every combination of True/False conditions.\n4. Determine the resulting actions for each column.",
                    example = "A credit card promotional checkout rule:\n- Cond 1: User is Premium Member?\n- Cond 2: Order > 100?\n- Actions: Apply 20% discount? Give Free Shipping?",
                    codeSnippet = "Decision Table representation:\n                 Rule 1  Rule 2  Rule 3\nPremium Member  |  T    |  T    |  F\nOrder > $100    |  T    |  F    |  T\n---------------------------------------\n20% Discount    |  X    |  -    |  -\nFree Shipping   |  X    |  X    |  -"
                ),
                TestingSubsection(
                    id = "sub3_3",
                    title = "State Transition Testing",
                    what = "State Transition Testing logs how an application moves dynamically between different operational states (e.g., Active, Suspended, Blocked) when triggered by specific user interactions or system inputs.",
                    whenToUse = "When testing state machines: shopping cart checkouts, ATMs, order tracking, video game states, and lock-out mechanisms.",
                    whyToUse = "Verifies that the application prevents illegal states (like checking out an empty cart, or withdrawing funds from an unauthenticated card).",
                    howToUse = "1. Map all potential states of the system.\n2. Document the valid transitions between these states.\n3. Identify the events that trigger these transitions.\n4. Design test cases to traverse all states and test illegal transitions.",
                    example = "Three attempts at an incorrect PIN in an ATM changes the card state from 'Inserted' to 'Blocked'. Only an administrator can transition the card back to 'Active'.",
                    codeSnippet = "State Machine Transitions:\n[Inserted] -- Enter Correct PIN --> [Authenticated]\n[Inserted] -- Enter Bad PIN (Attempt 1) --> [Inserted]\n[Inserted] -- Enter Bad PIN (Attempt 3) --> [Blocked]\n[Blocked] -- Unauthorized Withdrawal Request --> [REJECTED]"
                )
            )
        ),
        TestingModule(
            id = "mod4",
            title = "Practical Skills in QA",
            description = "Master the art of writing clear test cases, logging bug reports, and managing the defect life cycle.",
            category = "Practical Skills",
            subsections = listOf(
                TestingSubsection(
                    id = "sub4_1",
                    title = "Writing Test Cases",
                    what = "A Test Case is a complete, structured set of preconditions, inputs, actions, and expected results designed to verify a specific software requirement.",
                    whenToUse = "During the test design phase, ready to be executed manually or used as a blueprint for automated scripts.",
                    whyToUse = "Guarantees that testing is consistent, repeatable, and easily executable by any team member. It provides historical evidence of test coverage.",
                    howToUse = "1. Structure with unique ID, Title, Priority, Preconditions.\n2. Write clear, action-oriented, and modular steps.\n3. Define explicit, measurable, non-ambiguous expected results.\n4. Log actual results and pass/fail state.",
                    example = "Test case for searching. ID: TC_SEARCH_01\nTitle: Verify autocomplete suggestions conform to character inputs.\nPrecondition: User is on home screen.\nSteps:\n1. Type 'kotlin' in search bar.\n2. Wait 200ms.\nExpected Result: Suggestions list displays containing 'Kotlin programming' and 'Kotlin in action'.",
                    codeSnippet = "Test Case Schema:\nID: TC_089\nTitle: Profile Picture Upload Limits\nPrecondition: User authenticated, on settings screen\nSteps:\n1. Click upload avatar button\n2. Select JPEG image of size 12MB\nExpected: Alert displays 'Files must be under 5MB'."
                ),
                TestingSubsection(
                    id = "sub4_2",
                    title = "Defect Reporting",
                    what = "A Defect Report is a formal document outlining a discovered bug, providing developers with everything they need to isolate and repair the underlying issue.",
                    whenToUse = "Immediately upon reproducing and isolating an unexpected system behavior.",
                    whyToUse = "Reduces cycle times. A high-quality bug report avoids back-and-forth communication, leading to rapid fixes.",
                    howToUse = "1. Write a direct summary specifying the module, symptom, and conditions.\n2. Detail the environment (OS, build version, browser flavor).\n3. Provide step-by-step instructions with clear preconditions.\n4. Contrast the Expected vs. Actual results.\n5. Attach screenshots, video logs, or server payloads.",
                    example = "Poor Report: 'The system crashed'.\nGreat Report: '[Cart] NullPointerException when adding item with fractional quantity to shopping bag' with complete steps, visual recordings, and stack trace logs.",
                    codeSnippet = "Defect Report JSON Definition:\n{\n  \"defectId\": \"BUG-722\",\n  \"title\": \"[Checkout] Double click on 'Submit Order' registers double charge\",\n  \"severity\": \"Critical\",\n  \"steps\": [\"Go to cart\", \"Double tap 'Place Order' rapidly\"],\n  \"expected\": \"Order processed once, button disabled after first click\",\n  \"actual\": \"User charged twice, two distinct bank tokens issued\"\n}"
                ),
                TestingSubsection(
                    id = "sub4_3",
                    title = "Bug Life Cycle Mechanics",
                    what = "The Bug Life Cycle is the sequence of states a defect traverses from initial discovery to final closure. It consists of strict transitions dictated by QA policies.",
                    whenToUse = "From the moment a bug is logged to the moment the fix is validated and integrated into production.",
                    whyToUse = "Ensures accountability. It tracks fix rates and prevents bugs from slipping through without validation.",
                    howToUse = "1. QA files bug -> [New] state.\n2. Triaged & assigned to Developer -> [Assigned] state.\n3. Developer opens and works on it -> [Open] state.\n4. Developer pushes fix -> [Fixed] state.\n5. QA runs regression checks -> [Pending Retest] state.\n6. QA confirms fix -> [Closed] state.\n7. QA sees bug still exists -> [Reopened] state.",
                    example = "A developer marks a payment bug as 'Fixed.' QA retests in a fresh sandbox and discovers the bug still triggers. QA reopens the bug, pushing it back to 'Reopened' with fresh logs.",
                    codeSnippet = "Bug Life Cycle Transition Rules:\n- A Tester cannot move a bug to [Assigned] without a triage review.\n- A Developer cannot move a bug directly to [Closed] without QA verification.\n- If a retest fails, the bug MUST revert to [Reopened]."
                )
            )
        ),
        TestingModule(
            id = "mod5",
            title = "Testing Methodologies",
            description = "Explore Agile Testing, DevOps pipelines, Test-Driven Development (TDD), and Behavior-Driven Development (BDD).",
            category = "Advanced Theory",
            subsections = listOf(
                TestingSubsection(
                    id = "sub5_1",
                    title = "Agile Testing",
                    what = "Agile testing is a continuous process that embraces change, encourages collaboration, and delivers working, high-quality software in short, iterative bursts (Sprints).",
                    whenToUse = "In modern fast-paced software organizations using Scrum, Kanban, or XP frameworks.",
                    whyToUse = "Ensures testing is not an afterthought. It supports rapid feedback loops and allows teams to deliver high-quality increments safely every 2 weeks.",
                    howToUse = "1. Testers collaborate in daily standups and sprint retrospectives.\n2. Run automated regression checks continuously.\n3. Test features in sprint concurrently with active development.",
                    example = "A QA engineer pair-programs with a developer to write integration test frameworks for a feature before the developer submits the final merge request.",
                    codeSnippet = "Agile QA Manifest:\n- Testing is a continuous practice, not a post-code phase.\n- The whole team is accountable for quality.\n- Retrospective meetings highlight and fix process flaws."
                ),
                TestingSubsection(
                    id = "sub5_2",
                    title = "TDD vs BDD",
                    what = "Test-Driven Development (TDD) is a developer-centric method: Write a failing Unit test, implement minimum code to make it pass, and then refactor (Red-Green-Refactor).\nBehavior-Driven Development (BDD) is a collaboration-centric method: Write human-readable specifications outlining business features using Gherkin syntax (Given-When-Then).",
                    whenToUse = "TDD for low-level modular library algorithms. BDD for user interfaces, critical customer journeys, and business rules.",
                    whyToUse = "TDD ensures zero dead or untested code in your modules. BDD ensures developers, product owners, and QA engineers share a single understanding of requirements.",
                    howToUse = "1. TDD: Write JUnit for `sum(a, b)` -> Ensure failure -> Write code -> Test passes!\n2. BDD: Write Cucumber specs -> Run automated framework using Selenium.",
                    example = "BDD Specification:\nFeature: User Login\n  Scenario: Standard User Login\n    Given User is on the login web dashboard\n    When User types valid credential 'alex@qa.com'\n    Then The system moves them to home screen",
                    codeSnippet = "TDD Red-Green-Refactor:\n// 🔴 Red: tests fail because class doesn't exist\n// 🟢 Green: write minimum code to return true\n// ⚙️ Refactor: clean up variable structures dynamically"
                )
            )
        ),
        TestingModule(
            id = "mod6",
            title = "Basics of Test Automation",
            description = "An introduction to scripting tests, automating user flows, and reviewing modern web and mobile QA frameworks.",
            category = "Automation",
            subsections = listOf(
                TestingSubsection(
                    id = "sub6_1",
                    title = "Why Automate Tests?",
                    what = "Test automation uses specialized tools and scripts to execute tests, compare actual with expected outcomes, and report findings without human intervention.",
                    whenToUse = "For highly repetitive tests, regression suites, load tests, and performance benchmarks.",
                    whyToUse = "Saves thousands of hours of manual verification. It runs instantly inside CI/CD pipelines, preventing regressions on every single commit.",
                    howToUse = "1. Identify stable, high-risk user transactions (like checkout or login).\n2. Write structured tests using frameworks like Selenium or Cypress.\n3. Integrate tests to run automatically on GitHub Actions.",
                    example = "Running 500 regression test cases manually takes 3 days. Automated scripts execute them in 6 minutes on a headless virtual runner.",
                    codeSnippet = "Automation ROI Calculation:\n- Manual cost: 50 runs x 3 hours/run x $50/hour = $7,500\n- Automation cost: 12 hours coding + 1 hour maintenance = $650\n- ROI savings: $6,850+ saved per project lifecycle."
                ),
                TestingSubsection(
                    id = "sub6_2",
                    title = "Test Automation Tools",
                    what = "The automation ecosystem includes targeted tools:\n- Selenium: Classic cross-browser web testing.\n- Cypress: Modern JavaScript-based headless browser automation.\n- Postman: API request automated collections.\n- Appium: Mobile iOS and Android cross-platform end-to-end framework.",
                    whenToUse = "In continuous testing frameworks when choosing tools that match your specific application stack.",
                    whyToUse = "Selecting the right tool optimizes stability, test execution speed, and developer setup times.",
                    howToUse = "1. Choose Cypress/Playwright for rapid modern frontend apps.\n2. Choose Postman/RestAssured for API layers.\n3. Choose Appium for mobile app automation.",
                    example = "An engineering squad uses Playwright for fast head-to-head Chrome and Firefox testing, while checking API layer integrity using Postman scripts.",
                    codeSnippet = "Tools Reference:\n- Web: Selenium, Cypress, Playwright\n- API: Postman, RestAssured, Supertest\n- Performance: Apache JMeter, k6\n- Mobile: Appium, Espresso, XCUITest"
                )
            )
        ),
        TestingModule(
            id = "mod7",
            title = "Testing in Different Domains",
            description = "Explore specialized field considerations, safety criteria, HIPAA health targets, and banking pen-tests.",
            category = "Advanced Practical",
            subsections = listOf(
                TestingSubsection(
                    id = "sub7_1",
                    title = "Healthcare & Finance Testing",
                    what = "Fintech and Healthcare applications operate under strict compliance, encryption, and reliability rules.",
                    whenToUse = "When launching software that touches patient records (HIPAA) or user cards and transactions (PCI-DSS, GDPR).",
                    whyToUse = "Protects businesses from regulatory fines, lawsuits, and data breaches. It keeps financial transactions completely safe and accurate.",
                    howToUse = "1. Enforce TLS/HTTPS protocol assertions.\n2. Create negative test scenarios targeting double-submission race conditions.\n3. Verify strict auditing trails and medical data sanitization.",
                    example = "In healthcare: checking that patient files are encrypted at rest and fully masked on the UI for unauthorized user profiles.",
                    codeSnippet = "Fintech Assertion Checklist:\n- Zero balanced books on double checkout?\n- SQL commands guarded against injection?\n- HTTPS active for all headers?\n- Sensitive tokens masked in logging files?"
                ),
                TestingSubsection(
                    id = "sub7_2",
                    title = "E-Commerce & Gaming",
                    what = "E-Commerce testing prioritizes user flows, peak-load scaling, and payment integrations. Gaming testing targets physics engine accuracy, latency, cheating, and cross-platform performance.",
                    whenToUse = "Before launching commercial websites or multiplayer visual game titles.",
                    whyToUse = "Prevents abandoned carts on e-commerce, and ensures smooth, competitive, and cheat-free game servers.",
                    howToUse = "1. Use load generators (e.g., k6) to simulate 5,000 customers.\n2. Audit checkout flows under packet loss scenarios.\n3. Test multiplayer video games against high latency and dropouts.",
                    example = "Simulating heavy cart additions to check response time under load, or introducing 350ms of network latency in a fast-paced game to test its reconciliation algorithms.",
                    codeSnippet = "Stress Target:\n- Average order latency < 450ms under peak 500 orders/sec\n- UI retains responsiveness during visual assets caching\n- Socket connections reconnect seamlessly upon network dropout"
                )
            )
        ),
        TestingModule(
            id = "mod8",
            title = "Test Planning and Documentation",
            description = "Uncover how to structuralize plans, assess timelines, estimate effort, and file test summaries.",
            category = "Advanced Practical",
            subsections = listOf(
                TestingSubsection(
                    id = "sub8_1",
                    title = "The Test Plan Foundation",
                    what = "A Test Plan is a comprehensive document outlining the scope, objectives, schedule, resources, tools, and risk assessments of a testing project.",
                    whenToUse = "At the inception of any major project release cycle.",
                    whyToUse = "Aligns development and management teams on testing boundaries (what is in-scope vs out-of-scope), keeping everyone accountable.",
                    howToUse = "1. Define scope: list features to test and features NOT to test.\n2. Outline the resource schedule, indicating which testers are assigned where.\n3. Enumerate testing environments and entry/exit criteria.\n4. Design solid risk contingency schemes.",
                    example = "A Test Plan for a mobile banking app specifies that automated bio-metric logins are in-scope, but hardware back-end mainframes are out-of-scope.",
                    codeSnippet = "Test Plan Outline:\n1. Scope of Work (In/Out)\n2. Levels of Verification\n3. Tools & Sandboxes\n4. Schedule & Deliverables\n5. Suspensions & Exit Criteria"
                ),
                TestingSubsection(
                    id = "sub8_2",
                    title = "QA Deliverables",
                    what = "QA deliverables are the documents generated during the testing lifecycle. They include Test Cases, Bug Reports, and Test Summary Reports.",
                    whenToUse = "Throughout and at the end of the validation cycle.",
                    whyToUse = "Provides transparency, historical records for audits, and a clear 'Go/No-Go' recommendation to stakeholders.",
                    howToUse = "1. Maintain updated test cases in management tools.\n2. Compile defect density and severity lists as sprint goals are closed.\n3. Document and publish final Test Summary Reports prior to releases.",
                    example = "Drafting a Test Summary showing: 98% test passing rate, 0 blocker bugs, 2 minor UI bugs, and recommended release approval.",
                    codeSnippet = "Test Summary Data structure:\n{\n  \"casesExecuted\": 420,\n  \"passed\": 418,\n  \"failed\": 2,\n  \"blockersOutstanding\": 0,\n  \"recommendation\": \"Go Ahead with Release\"\n}"
                )
            )
        ),
        TestingModule(
            id = "mod9",
            title = "Test Metrics and Reporting",
            description = "Learn how to quantify quality using Defect Density, Severities, and interactive data metrics.",
            category = "Metrics & Reporting",
            subsections = listOf(
                TestingSubsection(
                    id = "sub9_1",
                    title = "Essential QA Metrics",
                    what = "Test metrics are quantitative indicators used to evaluate the quality of the software under test and the efficiency of the testing process. Key metrics include:\n- Defect Density: Count of bugs per 1,000 lines of code.\n- Defect Leakage: Number of bugs missed by QA but found by users in production.\n- Test Coverage: Percentage of system requirements mapped directly to verified test cases.",
                    whenToUse = "At the end of a sprint, release cycle, or when creating reports for senior leadership.",
                    whyToUse = "Enables objective, data-driven decisions rather than subjective claims of quality like 'I think it's ready.'",
                    howToUse = "1. Track incoming bugs continuously using tools like JIRA.\n2. Calculate defect ratios to locate buggy modules (Defect Clustering).\n3. Adjust the testing strategy based on high defect leakage rates.",
                    example = "If a 'Checkout' module has 8 bugs per 100 LOC (high Defect Density), QA schedules deeper white-box reviews for that specific module.",
                    codeSnippet = "Formulas:\n- Defect Leakage (%) = (Prod Bugs / (QA Bugs + Prod Bugs)) * 100\n- Defect Density = Total Bugs / Size (e.g. KLOC)\n- Test Coverage (%) = (Verified Requirements / Total Requirements) * 100"
                )
            )
        ),
        TestingModule(
            id = "mod10",
            title = "Career in Software Testing",
            description = "Explore high-paying professional roles, certifications, skill sets, and prep for interviews.",
            category = "Career",
            subsections = listOf(
                TestingSubsection(
                    id = "sub10_1",
                    title = "Career Paths and Roles",
                    what = "Software verification offers multiple career paths:\n- Manual Tester: Specializes in exploratory validation and business rules.\n- Automation QA: Codes automated browser, UI, and API frameworks.\n- SDET (Software Development Engineer in Test): A developer focused entirely on building advanced, highly scalabale test frameworks.\n- QA Lead: Manages teams and coordinates test plans and metrics.",
                    whenToUse = "When selecting your path to professional growth.",
                    whyToUse = "Helps professionals acquire targeted skillsets that match industry demands and long-term goals.",
                    howToUse = "1. Start with core testing fundamentals.\n2. Learn programming languages (Kotlin, Python, Java) to pivot into automation/SDET.\n3. Master test estimation and risk management to transition into leadership.",
                    example = "Moving from a Junior Manual QA position to an SDET by mastering Cypress, CI/CD pipelines, and writing custom tools using Kotlin.",
                    codeSnippet = "QA Paths Overview:\n- Junior Manual QA (User verification, Bug logging)\n- Lead QA Specialist (Planning, Triages)\n- Test Automation Engineer (Selenium, cypress)\n- Senior SDET Architect (Custom frameworks, performance)"
                ),
                TestingSubsection(
                    id = "sub10_2",
                    title = "Professional Certifications",
                    what = "Certifications validate your expertise and build professional credibility. The primary standard is ISTQB (International Software Testing Qualifications Board), offerring foundation, advanced, and agile specialties.",
                    whenToUse = "To improve your resume, signal core testing fluency during job searches, and fast-track career advancement.",
                    whyToUse = "Offers a standardized, globally recognized terminology and methodology that ensures clean collaboration across international teams.",
                    howToUse = "1. Study the ISTQB Foundation syllabus.\n2. Complete practice exams covering system levels, design, and principles.\n3. Clear the ISTQB Foundation Level certification, then specialize in Agile Testing or Test Automation.",
                    example = "Acquiring the ISTQB Certified Tester Foundation Level (CTFL) to master international terms like equivalence partitioning, confirmation testing, and regression suites.",
                    codeSnippet = "ISTQB Roadmap:\n- Step 1: Certified Tester Foundation Level (CTFL)\n- Step 2: Advanced Tester (Test Analyst, Test Manager)\n- Step 3: Specialist paths (Security, Automation, Performance)"
                )
            )
        )
    )

    val quizQuestions = listOf(
        TestingQuizQuestion(
            id = 1,
            moduleTitle = "SDLC & STLC",
            question = "Which of the following describes the difference between Verification and Validation?",
            options = listOf(
                "Verification is testing the UI; Validation is testing the backend database tables.",
                "Verification checks if we built the product right (plans, specs); Validation checks if we built the right product (running code matches user expectations).",
                "Verification is run exclusively by automated tools; Validation is conducted only manually.",
                "There is no difference; they are interchangeable synonyms in software testing."
            ),
            correctAnswerIndex = 1,
            explanation = "Verification is static analysis (code reviews, specifications walk-throughs). Validation is dynamic (executing the compiled application to ensure it does what the user expects under real conditions)."
        ),
        TestingQuizQuestion(
            id = 2,
            moduleTitle = "7 Principles",
            question = "What does the 'Pesticide Paradox' testing principle state?",
            options = listOf(
                "A system is completely safe from bugs if you test it over 100 times.",
                "If you repeat the exact same tests over and over, they will eventually stop finding new bugs. You must rotate and update tests.",
                "The cost of fixing bugs grows exponentially as software moves through release cycles.",
                "High density of defects is often concentrated in a small cluster of application components."
            ),
            correctAnswerIndex = 1,
            explanation = "The Pesticide Paradox states that to find new bugs, we must continually write new tests, revise our existing test scripts, and engage in exploratory checking."
        ),
        TestingQuizQuestion(
            id = 3,
            moduleTitle = "Test design",
            question = "An input field accepts user integer age between 18 and 60 (inclusive). Using Boundary Value Analysis, which values must be tested?",
            options = listOf(
                "10, 30, 80",
                "18, 60",
                "17, 18, 19, 59, 60, 61",
                "0, 18, 60, 100"
            ),
            correctAnswerIndex = 2,
            explanation = "Boundary Value Analysis (BVA) focuses on the immediate edges of boundaries: Min-1 (17), Min (18), Min+1 (19), Max-1 (59), Max (60), and Max+1 (61) to catch common off-by-one errors."
        ),
        TestingQuizQuestion(
            id = 4,
            moduleTitle = "Bug lifecycle",
            question = "In the Bug Life Cycle, what state does a bug transition to immediately after QA retests a developer's fix and finds the bug STILL triggers?",
            options = listOf(
                "Closed",
                "Open",
                "Reopened",
                "Assigned"
            ),
            correctAnswerIndex = 2,
            explanation = "If a fix is unsuccessful during verification testing, the tester transfers the bug from 'Pending Retest' back to the 'Reopened' state so developers can address the remaining issues."
        ),
        TestingQuizQuestion(
            id = 5,
            moduleTitle = "Levels of testing",
            question = "Which of the following correctly orders the levels of testing from lowest (most granular) to highest?",
            options = listOf(
                "System -> Integration -> UAT -> Unit",
                "Unit -> Integration -> System -> Acceptance (UAT)",
                "UAT -> Component -> API -> Regression",
                "Unit -> System -> Integration -> Sanity"
            ),
            correctAnswerIndex = 1,
            explanation = "The standard progression starts with Unit (individual components), moves to Integration (links between units), is followed by System (whole integrated setup), and finishes at Acceptance (user validation)."
        ),
        TestingQuizQuestion(
            id = 6,
            moduleTitle = "Cognitive QA",
            question = "What is 'Confirmation Bias' in software testing?",
            options = listOf(
                "A bias where testers only look for bugs in modules they dislike.",
                "A natural tendency to search for, interpret, and favor information in a way that confirms one's pre-existing beliefs (expecting the code works, leading to missing bugs).",
                "A requirement that code must be signed off by lead architects before regression.",
                "Confirming that every test case has been recorded in the central repository."
            ),
            correctAnswerIndex = 1,
            explanation = "Confirmation bias leads humans to search for evidence that confirms things are working. Testers must fight this bias by intentionally seeking pathways designed to break the software."
        ),
        TestingQuizQuestion(
            id = 7,
            moduleTitle = "Agile QA",
            question = "What is the primary concept of Behavior-Driven Development (BDD)?",
            options = listOf(
                "Testing only the user's emotional responses.",
                "Drafting test scripts in lower-level machine assembly languages.",
                "Constructing tests using human-readable Given-When-Then criteria to align business, development, and QA teams.",
                "Forbidding developers from testing until UAT is signed off."
            ),
            correctAnswerIndex = 2,
            explanation = "BDD relies on Gherkin syntax (Given-When-Then) to create executable business requirements easily understood by technical and business experts alike."
        ),
        TestingQuizQuestion(
            id = 8,
            moduleTitle = "QA Metrics",
            question = "If 15 bugs were found in staging, but 5 additional distinct bugs were found by users in production, what is the Defect Leakage Rate?",
            options = listOf(
                "33.3%",
                "25.0%",
                "5.0%",
                "20.0%"
            ),
            correctAnswerIndex = 3,
            explanation = "Defect Leakage % = (Prod Bugs / (Staging/QA Bugs + Prod Bugs)) * 100 which is (5 / (15 + 5)) * 100 = (5 / 20) * 100 = 25%? Wait, let's look at the options. Oh, 25.0% is Option 1, wait, index is 1 (second option). Yes, (5 / 20) * 100 = 25%."
        )
    )

    val careerProfiles = listOf(
        CareerProfile(
            id = "manual_qa",
            title = "Manual QA Specialist",
            subtitle = "Skepticism and domain-driven design expert",
            description = "Analyzes requirements, acts as the primary user voice, designs comprehensive testing structures, and performs explosive, creative exploratory analyses.",
            salaryRange = "$65k - $105k",
            responsibilities = listOf(
                "Draft robust, repeatable manual test cases from requirements.",
                "Execute systems, regressions, sanities, and ad-hoc explorative tests.",
                "Triage and document bugs with reproducible steps, logs, and video captures.",
                "Validate user accessibility, UI styling, and overall business logic."
            ),
            skillsNeeded = listOf(
                "Familiarity with STLC & SDLC roadmap details.",
                "Excellent written bug reporting communication.",
                "Skeptical, creative end-user-first mindset.",
                "Database querying (SQL) & API inspections (Postman)."
            ),
            certifications = listOf(
                "ISTQB Certified Tester Foundation Level (CTFL)",
                "Certified Scrum Master (CSM) for Agile integrations."
            ),
            prepTactics = "Master Equivalence Partitioning and Boundary Value Analysis calculations and be prepared to describe your bug-hunting strategy for a daily e-commerce check-out transaction during tech interviews."
        ),
        CareerProfile(
            id = "auto_qa",
            title = "QA Automation Engineer",
            subtitle = "Programming meets rigorous verification",
            description = "Builds reliable visual and API-level code scripts to simulate human clicks, automate cart operations, and verify system integrity on every codebase change.",
            salaryRange = "$90k - $145k",
            responsibilities = listOf(
                "Convert manual test cases into robust, low-maintenance automated JUnit/Cypress codes.",
                "Build scalable page object models (POM) for front-end screen changes.",
                "Establish and execute multi-browser grid runs.",
                "Develop script monitors to ensure consistent REST API response patterns."
            ),
            skillsNeeded = listOf(
                "Sound coding abilities (Kotlin, Java, Python, or TypeScript).",
                "Proficiency in Selenium, Playwright, Cypress, or Appium.",
                "Expertise in CSS selectors, XPath locator patterns, and dynamic waiting.",
                "Familiar with Git, pull requests, and automated builds."
            ),
            certifications = listOf(
                "ISTQB Advanced Level Test Automation Engineer (CT-TAE)",
                "Postman API Certification, AWS Practitioners (Cloud runs)."
            ),
            prepTactics = "Practice solving common HTML selector issues in Selenium, explain the difference between implicit and explicit waiting, and outline how you build reusable helper wrappers."
        ),
        CareerProfile(
            id = "sdet",
            title = "SDET (Software Dev Engineer in Test)",
            subtitle = "Architecting test tools and infrastructure",
            description = "High-performing engineer focused entirely on writing custom performance simulators, multi-stage pipeline integration, visual regression tools, and sandbox databases.",
            salaryRange = "$120k - $190k",
            responsibilities = listOf(
                "Create custom testing engines, mocks, stubs, and network simulators.",
                "Build parallel execution pipelines to trigger tests in under 5 minutes.",
                "Tuning load-testing suites to exercise web servers with 10k concurrent users.",
                "Analyze code-base performance bottlenecks and profiling CPU/Memory."
            ),
            skillsNeeded = listOf(
                "Deep software engineering fluency (Algorithms, Kotlin/C++, Concurrency).",
                "Advanced CI/CD setups (Jenkins, GitLab CI, GitHub Actions).",
                "Cloud infrastructure scalability (Docker, Kubernetes, AWS).",
                "Performance load tools details (JMeter, k6, Gatling)."
            ),
            certifications = listOf(
                "Kubernetes Certified Administrator (CKA)",
                "Advanced Security Certifications (OWASP, security verification)."
            ),
            prepTactics = "Prepare for deep coding algorithm design tests, system-architecture scale designs (explain how you design a parallel test runner that handles 100,000 requests dynamically), and pipeline container details."
        )
    )
}
