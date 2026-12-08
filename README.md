--- Who Wants to Be a Millionaire? ---

A quiz game built with Java and JavaFX. Answer 15 multiple-choice questions to win the top prize of ₱2,000,000.


--- Requirements ---

* JDK 21 or later (the project compiles with source/target 21)
* IntelliJ IDEA
* An internet connection for the first build, so Maven can download dependencies


--- How to Run ---

1. Download the `.zip` file.
2. Extract the `.zip` file.
3. In IntelliJ, click on File > Open, then select the folder of the extracted `.zip` file.
4. Wait for IntelliJ to finish loading the project. A progress bar at the bottom right shows Maven downloading the dependencies (JavaFX controls, FXML and media). This can take a few minutes the first time.
5. Open `src/main/java/com/example/cmsc23mpranarubinas/Launcher.java`.
6. Click the green Run arrow next to `main`. The game window will open.

Alternatively, you can run the game from a terminal in the project folder:

```
./mvnw javafx:run          (macOS / Linux)
mvnw.cmd javafx:run        (Windows)
```

--- Troubleshooting ---

- "JavaFX runtime components are missing": Run `Launcher` instead of `MainApp`. `Launcher` is there to avoid this error.
- Nothing happens or the red errors don't go away: Open the Maven panel on the right side of IntelliJ and click the Reload All Maven Projects button, then run again. Also make sure the project SDK is JDK 21 or later (File > Project Structure > Project).
- No sound or video: Check that your computer's volume is on. If a file can't be found, the game still runs and prints a message in the Run console.


--- How to Play ---

1. Click "Start" on the title screen.
2. Read the question and click the answer you think is correct (A, B, C or D).
3. If you are right, the answer turns blue and the game moves on to the next question. The prize ladder on the side highlights the question you are currently on.
4. If you are wrong, your answer turns red, the correct answer turns blue, and the game ends.
5. Answer all 15 questions correctly to win ₱2,000,000.

* Prize Ladder *

| Question | Prize | Question | Prize |
|:--:|--:|:--:|--:|
| 1 | ₱1,000 | 9 | ₱50,000 |
| 2 | ₱2,000 | 10 (safe level) | ₱100,000 |
| 3 | ₱3,000 | 11 | ₱200,000 |
| 4 | ₱5,000 | 12 | ₱300,000 |
| 5 (safe level) | ₱10,000 | 13 | ₱500,000 |
| 6 | ₱20,000 | 14 | ₱1,000,000 |
| 7 | ₱30,000 | 15 | ₱2,000,000 |
| 8 | ₱40,000 | | |

* Safe Levels *

Questions 5 and 10 are safe levels. If you answer a safe-level question correctly, that prize is guaranteed even if you get a later question wrong.

| If you get this question wrong | You take home |
|---|--:|
| Questions 1 to 5 | ₱0 |
| Questions 6 to 10 | ₱10,000 |
| Questions 11 to 15 | ₱100,000 |

* Lifelines *

You have three lifelines, and each one can be used only once per game. A used lifeline is greyed out. The Play Again button brings them all back.

- 50:50: Removes two wrong answers, leaving the correct answer and one wrong answer.
- Phone a Friend: Your friend suggests an answer. Your friend is more reliable on the early questions and less reliable on the harder ones, so the suggestion is not always right.
- Ask the Audience: Shows the percentage of the audience that voted for each answer (the four percentages add up to 100%). The audience is also more reliable on the easier questions.

* Other Controls *

- Play Again (on the game screen): Restarts the game from Question 1 at any time and restores all lifelines.
- Play Again (on the end screen): After a win or a loss, starts a new game.


--- Project Structure ---

```
CMSC-23-MP-RANA-RUBINAS/
├── pom.xml                         Maven build file (dependencies and Java 21 settings)
├── mvnw, mvnw.cmd                  Maven wrapper scripts
└── src/main/
    ├── java/com/example/cmsc23mpranarubinas/
    │   ├── Launcher.java           Entry point that starts the app
    │   ├── MainApp.java            JavaFX application; opens the start screen
    │   ├── model/                  Game logic (no JavaFX code)
    │   │   ├── Question.java       One question: text, four choices, correct answer
    │   │   ├── QuestionBank.java   The list of all 15 questions
    │   │   ├── PrizeLadder.java    Prize for each level, safe levels, money formatting
    │   │   └── GameEngine.java     Game state, answer checking, lifelines, reset
    │   ├── controller/             Connects the screens to the game logic
    │   │   ├── StartController.java    Title screen: Start button and background video
    │   │   ├── GameController.java     Game screen: questions, answers, lifelines, ladder
    │   │   └── EndController.java      End screen: win/lose result and Play Again
    │   └── util/                   Helper classes
    │       ├── SoundManager.java   Loads and plays sound effects and the theme music
    │       └── VideoBackground.java  Plays the looping background video
    └── resources/com/example/cmsc23mpranarubinas/
        ├── view/                   FXML screen layouts
        │   ├── StartView.fxml
        │   ├── GameView.fxml
        │   └── EndView.fxml
        ├── css/game.css            Styling for the game and end screens
        ├── images/                 Game template, ladder highlights, lifeline icons, start button
        ├── media/                  Background videos (start_bg.mp4, game_bg.mp4)
        └── sounds/                 Sound effects and music (.mp3)
```


--- How the Pieces Work Together ---

The project is split into three layers so each part has one job:

- Model (`model/`): Holds the rules of the game. It stores the questions and the prize ladder, and `GameEngine` tracks the current question, checks answers, handles the three lifelines, and resets the game. It does not use any JavaFX, so it can be tested on its own.
- View (`resources/.../view/` and `css/`): The FXML files describe how each screen looks, and `game.css` styles them.
- Controller (`controller/`): Reacts to clicks on the screen, asks `GameEngine` what to do, and updates the labels, buttons and colors.

A typical turn works like this: the player clicks an answer, `GameController` calls `engine.isCorrect(...)`, the button changes color, and the controller then either calls `engine.nextQuestion()` or opens the end screen with `engine.getPrizeOnLoss()` or `engine.getPrizeOnWin()`.
