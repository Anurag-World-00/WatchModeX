<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/57d791d9-5c2f-4d0b-980a-6216b8258ecb" />                   <img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/0add68fd-0dff-49d2-ab88-39e8ec909a9c" />


WatchmodX 🎬

WatchmodX is a modern Movie & TV Show Discovery App built with Jetpack Compose, MVVM architecture, and clean, scalable patterns.

🚀 Key Features

Movies & TV Shows: Browse the latest movies and TV series with dynamic filtering.

Movie Details: Tap on a title to view detailed information fetched from API.

Infinite Scrolling: Smooth Paging 3 integration for lazy-loading large datasets efficiently.

Parallel API Calls: RxKotlin Single.zip() fetches Movies and TV Shows simultaneously for faster performance.

Error Handling & Retry: User-friendly error messages with retry button for failed network calls.

Responsive UI: LocalConfiguration adapts layouts for phones, tablets, portrait, and landscape.

Smooth & Reactive: Compose + Flow + RxKotlin ensures instant UI updates and smooth scrolling.

🏗 Architecture & Libraries

MVVM: Clear separation of concerns with ViewModel, Repository, and PagingSource.

Koin: Dependency injection for Retrofit, Repo, and ViewModel.

Retrofit + RxJava3 + Gson: Handles network requests, JSON parsing, and reactive streams.

Paging 3 + Coroutines: For modern, efficient, and memory-friendly infinite scrolling.

Jetpack Compose: Modern declarative UI for fast and smooth rendering.

🔹 Technical Highlights

RxKotlin Single.zip(): Parallel fetching of Movies and TV Shows.

Paging 3: Seamless infinite scrolling with Coroutine Flow.

ResultedState: Unified state handling for Loading, Success, and Error.

CompositeDisposable: Safe cleanup of Rx subscriptions.

LocalConfiguration: Adapts UI elements dynamically to screen size and orientation.

🖥 Screens & Navigation

Home Screen: Shows movies and TV shows in separate lists.

Movie Detail Screen: Shows detailed information with back navigation.

Navigation: Built with Jetpack Compose Navigation for smooth screen transitions.






<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/77f44b30-7053-4bbd-8529-41ced9d228d1" />
🔹 Modern & Reactive Architecture

In WatchmodX, I’ve implemented a hybrid data-fetching strategy to ensure both performance and modern architecture:

Paging 3 (Coroutines)

All movie and TV show lists use Paging 3, providing smooth, infinite scrolling.

Efficiently loads large datasets page by page without blocking the UI.

Ensures modern, scalable, and memory-friendly list handling.

RxKotlin (Single.zip())

Simultaneously fetches Movies and TV Shows using Single.zip().

Demonstrates reactive programming and parallel API calls.

Improves performance by combining multiple network requests efficiently.

<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/59cf3934-9057-45c0-8b7c-20b122d01820" />
📱 Responsive Screens

WatchmodX adapts seamlessly to different screen sizes and orientations using Jetpack Compose’s LocalConfiguration:

Dynamically reads screen width, height, and orientation at runtime.

Adjusts LazyColumn/LazyRow layouts, paddings, and grid spans for phones and tablets.

Ensures consistent spacing, font sizes, and item sizes across devices.

Works perfectly in portrait and landscape without UI clipping or overflow.

Result: A fluid, device-adaptive UI that looks great on all screen sizes.

<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/3238f083-7d22-47f1-bcca-e7c2348ad5a7" />
⚠️ Error Handling & Retry

WatchmodX provides clear, user-friendly error feedback with easy retry options:

Readable error messages for network issues, API failures, or empty data.

Retry button allows users to attempt fetching data again without restarting the app.

Integrated with Paging 3 and RxKotlin, so errors in either lists or parallel API calls are handled gracefully.

Prevents app crashes and improves overall UX by keeping users informed and in control.

Result: A robust, smooth experience even when network or server issues occur.








This combination shows advanced Android skills, leveraging modern Jetpack Compose patterns, coroutines, and reactive programming to deliver a responsive and scalable user experience.
