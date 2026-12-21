# Game of Life Conway

An Android implementation of [Conway's Game of Life](https://en.wikipedia.org/wiki/Conway%27s_Game_of_Life), built with modern Android development practices using Kotlin and Jetpack Compose.

## App Demo

https://github.com/user-attachments/assets/6ebcd599-bcba-4f5b-b726-e4579fc1910a

## Features
* **Interactive Grid:** Tap cells to toggle their alive/dead state.
* **Simulation Controls:** Play, pause, or clear the simulation.
* **Responsive UI:** Built entirely with Jetpack Compose to seamlessly fit different screen sizes.
* **Material Design 3:** Follows modern Android design guidelines.

## Rules of the Game
The universe of the Game of Life is a two-dimensional orthogonal grid of square cells, each of which is in one of two possible states, *alive* or *dead*. Every cell interacts with its eight neighbours:
1. Any live cell with fewer than two live neighbours dies, as if by underpopulation.
2. Any live cell with two or three live neighbours lives on to the next generation.
3. Any live cell with more than three live neighbours dies, as if by overpopulation.
4. Any dead cell with exactly three live neighbours becomes a live cell, as if by reproduction.

## Tech Stack
* **Language:** [Kotlin](https://kotlinlang.org/)
* **UI Toolkit:** [Jetpack Compose](https://developer.android.com/jetpack/compose)
* **Design:** Material 3
* **Build System:** Gradle (Version Catalogs via `libs.versions.toml`)

## Getting Started

### Prerequisites
* [Android Studio](https://developer.android.com/studio) (Latest stable version recommended)
* Android SDK & Gradle

### Building and Running
1. Clone this repository to your local machine.
2. Open the project in Android Studio.
3. Sync the project with Gradle files.
4. Build and run the app on an emulator or a physical Android device.

## License
This project is open-source. Feel free to fork and modify it.

## Support
If you like this project and want to support my work, consider buying me a coffee:

[![Buy Me A Coffee](https://cdn.buymeacoffee.com/buttons/v2/default-yellow.png)](https://www.buymeacoffee.com/infinityvaibhav)

Or via link: [buymeacoffee.com/infinityvaibhav](https://buymeacoffee.com/infinityvaibhav)

