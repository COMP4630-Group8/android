# Development Log

A chronological record of changes, pull requests, and individual contributions.

---

## Week 1 — [Nov 16 – Nov 22, 2026]

### Contributions and Changes

#### Peter Soboyejo
* **Focus Area:** Android and Web Server Develpment
* **Pull Requests:**
  * **[#3](https://github.com/COMP4630-Group8/android/pull/3) — League Creation and Details Fragment Changes** *(Merged)*:
    * Network request handlers within Android codebase for new league creation fragment
    * Rough mockup of the `LeagueDetailsFragment`
    * Navigation Directions for `LeagueDetailsFragment` which takes in the league id as an argument which will be needed for fetching league data from the web server.
    * Creation of a custom button type called `NavigationButton` which houses an icon drawable, title, and subtext. This is primarily used in the `LeagueDetailsFragment` as seen in the `res/layouts/navigation_button.xml`, `res/values/attrs.xml` and `ui/NavigationButton.java` file

  * **[#4](https://github.com/COMP4630-Group8/android/pull/4) — DetailedLeaguesFragment additions and changes** *(Merged)*:
    * Refactored the entire codebase with a new name space (`uml.edu.group8.tasktracker`)
    * Created Custom Card View for Post Submissions that will be used within the `FeedFragment` and `LeagueDetailsFragment`
    * Creation of `LeagueSubmissionAdapter` which houses the Submission Card responsible for displaying group submissions. In addition to that an Interface class (`OnLeagueSubmissionsListener`) has been added to expose button click events for navigation to the host fragment (`LeagueDetailsFragment` in this case)
    * New API models added (`Submission` and `Task`) which represents the `Submission` Schema that is to be returned via the Web API
    * Changes made to the `Client.java` class with placeholder output JSON mimicking an HTTP GET Request for fetching submissions for a group. The method is denoted as `getLeagueSubmissions(String id) -> List<Submission>`. A sample output has been provided in the assets folder for the time-being as the web server is still under completion. Web server development has been halted for the time being until Android UI/UX is mostly complete to account for schema design which is purely based off of the Android app itself to avoid redundancy. 
    * Minor UI adjustments to the Task Creation Card

  * **[#5](https://github.com/COMP4630-Group8/android/pull/5) — Nov 18-19, 2026 Changes and Updates** *(Merged)*:
    * New Fragments Created/Started for `AgendaFragment`, `TaskFragment`, `TasksFragment`, and `ParticipantsFragment`
    * `LeagueDetailsFragment` changes made for dynamic fetching for UI views for data passed.
    * Added sample file (`tasks.json`) file which mimicks an API response.
    * Updates to the `Task` model, including a new field called `completed` to the JSON Object payload alongside with the class definition which includes a getter value for it, which is used to determine if a user has completed the task being viewed or not.
    * Added a sub-model called `TaskStatus` use to provide additional informative in relation to a specific `Task`.
    * `getTask()` method added to `Client.java` file which is responsible for handling HTTP requests.
    * Changes to the `LeagueSubmissionsAdapter` which powers the submission cards seen on the `FeedFragment`, `TaskFragment`, and `LeagueDetailsFragment`. Added an additional parameter that takes in an Enum called `Mode` and made the listener an `@Nullable` parameter as it is not needed for every use case. The mode parameter determines what will be displayed in the `CardView` as on certain fragments it is not ideal to display every detail as redundancy and overlap is prone to happen. This was the most viable option as this class acts as a dynamic layout that can be reused throughout the codebase opposed to having to make a different adapter for every use case.
    * Created a custom UI element called `TaskCard` which houses `ask details as this UI elements is to be used among different fragments such as the `TaskFragment` and `TasksFragment` alongside with the `AgendaFragment` which is to be used in the future. A custom listener was added in addition, for when the submit button is clicked which can be handled within the parent class posing a very useful feature.

  * **[#6](https://github.com/COMP4630-Group8/android/pull/6) — Completed TasksFragment** *(Merged)*:
    * Added a chip group which is to be used for filtering tasks between completed, incomplete, and all tasks pertaining tasks in a league.
    * Added a `task_card_item.xml`, simple resource file that allows the TaskCard to be used in a RecyclerView
    * Made changes to the `TaskCard` class to contain a function for hiding the league name from the task card if needed. In this case it was needed for the use in the `TasksCardFragment` class.

  * **[#7](https://github.com/COMP4630-Group8/android/pull/7) — LeagueParticipantsFragment changes** *(Merged)*:
    * New model type created called `Participant`
    * Asset file created named `participants.json` which is an example response of participants request.
    * Custom card item created to `RecyclerView` in `LeagueParticipantsFragment`.
    * Added `getParticipants(String leagueID)` method to the `Client.java` file which houses the fetch logic with the HTTP server.
    * Added an additional argument to `LeagueParticipantsFragment` in the navigation graph called `taskCount` which passes the total number of tasks in a league to the fragment as this is used for the progress calculation in the adapter that houses the Recycler View in the `LeagueParticipantsFragment`.

  * **[#8](https://github.com/COMP4630-Group8/android/pull/8) — FeedFragment Updates** *(Merged)*:
    * Added `submissionLeagueName` TextView to the Submission Card, in addition to that made `SubmissionCard` its own independent UI class.
    * `SubmissionAdapter` which is used throughout 3 different fragments housing a `SubmissionCard` has been added and modified to accommodate for dynamic views.
    * New method added to `Client.java` file for fetching collective submissions from all active feeds a user is currently in.
    * Change to `Submission` schema and response to include the League Title. With that, the `TaskDetailsFragment` now just takes one argument instead of two.
  * **[#9](https://github.com/COMP4630-Group8/android/pull/9) — Agenda Fragment** *(Merged)*:
    * Changed the constructor the `TaskAdapter` to contain a condition that determines whether or not to display the league name.
    * Implementation of the `TaskAdapter` and `RecyclerView` on the `AgendaFragment` screen.
    * Bug fix for displaying bottom bar active state by manually managing the active state in the `MainActivity` file.

#### Taylor McDermott
* **Focus Area:** User Interface
* **Pull Requests:**
  * **[#1](https://github.com/COMP4630-Group8/android/pull/1) — Layout changes** *(Merged)*:
    * Added XML and Java files for all fragments we plan to implement
    * Added string resources for all currently implemented fragments
    * Replaced some hardcoded strings with string resource equivalents in `create_league`, `leagues`, and `item_league_card`
  * **[#2](https://github.com/COMP4630-Group8/android/pull/2) — ActivitySetup Fragments XML** *(Merged)*:
    * Implemented XML for `fragment_welcome`, `fragment_enter_secret_key`, and `fragment_secret_key`; no Java implementation yet.

#### Alex Bircsak
* **Focus Area:** None
* **Pull Requests:**
  * None

#### Yuuki Akira
* **Focus Area:** None
* **Pull Requests:**
  * None

---

## Week 2 — [Nov 23 – Nov 29, 2026]

### Contributions and Changes

#### Peter Soboyejo
* **Focus Area:** Android and Web Server Develpment
* **Pull Requests:**
  * **[#10](https://github.com/COMP4630-Group8/android/pull/10) — SubmitFragment Init** *(Merged)*:
    * Added an argument to every sub-fragment (every fragment except for top level fragments) in the navigation graph called `originTab` which is used for backtracking to the origin point of a fragment. This was used to revise the active state logic which is handled in the Main Activity class enabling cleaner handling of the Navigation controller and bottom bar. 
    * Modification to all SafeArgs within the Fragments to adhere to the addition of the `originTab` argument.
    * Creation of `SubmitFragment`
    * Implementation of Material UI Toolbar Subtitle for SubmitFragment (values for it are passed via SafeArgs)
    * Functional Image Picker for the SubmitFragment featuring conditional viewing on UI components depending on the type of submission.
  * **[#11](https://github.com/COMP4630-Group8/android/pull/11) — View Models** *(Merged)*:
    * Bug Fix for Navigation action for TasksFragment to SubmitFragment is broken selecting the wrong task
    * Upon discovery, I learned that it is not ideal to perform asynchronous HTTP calls within Fragment classes in Android as it can yield irregular behavior. As a result a several view model classes were created to enable this type of functionality that best suits this application as a majority of the fragments depend on these calls to load active data.
    * Classes that have been modified to adhere to the following changes discussed
      * FeedFragment
      * TaskFragment
      * LeaguesFragment
      * TasksFragment
      * AgendaFragment
      * ParticipantsFragment
      * LeagueDetailsFragment
  * **[#12](https://github.com/COMP4630-Group8/android/pull/12) — API Implementation** *(Merged)*:
    * Majority of the changes were performed on the `Client.java` file to make real network requests to the server to complement the completed web server that was developed.
    * Minor changes to a few schema definitions to better align with the applications needs
    * All fragments now function and align with realistic values from the database, the “dummy” data has been completely eliminated now.
    * Functional HTTP implementation for Creating Submissions and Leagues
  * **[#14](https://github.com/COMP4630-Group8/android/pull/14) — RV Tweaks** *(Merged)*:
    * View handling for empty recycler view’s throughout several fragments
    * Creation of the JoinLeagueDialog which is a reusable class that creates a text input Dialog that has the addition of a listener.
    * Better Error Response Parsing for Dialogs
    * Join Leagues Dialog Creation and Functionality

#### Taylor McDermott
* **Focus Area:** TBD
* **Pull Requests:**
  * None at this moment

#### Alex Bircsak
* **Focus Area:** TBD
* **Pull Requests:**
  * None at this moment

#### Yuuki Akira
* **Focus Area:** TBD
* **Pull Requests:**
  * None at this moment

---

## Week 3 — [Nov 30 – Dev 7, 2026]

### Contributions and Changes

#### Peter Soboyejo
* **Focus Area:** Web Server and Final API implmentations
* **Pull Requests:**
  * **[#18](https://github.com/COMP4630-Group8/android/pull/18) — Setup Activity Part 2** *(Merged)*:
    * Addition of `login()` method to the `Client.java` file
    * Functional Async functionality and implementation for `EnterSecretKeyFragment` class
  * **[#19](https://github.com/COMP4630-Group8/android/pull/19) — Profile Fragment** *(Merged)*:
    * Confirmation Alert Dialog for Signing Out
    * Renamed SettingsFragment to ProfileFragment
    * Creation of MaterialCardView for ProfileFragment that houses user information
    * Functional RecyclerView for Completed Leagues
    * Added Honor Statement
    * Formatting Corrections for Date days

#### Taylor McDermott
* **Focus Area:** User Interface
* **Pull Requests:**
  * **[#15](https://github.com/COMP4630-Group8/android/pull/15) — Removed hardcoded strings** *(Merged)*:
    * Changes were made to strings.xml and most XML files
    * Any strings that rely on plurals will use a "temp" string in the XML file itself; these should be set to their plurals in their respective Java files (a future TODO for me)
    * Some strings in certain Fragments use string resources from other Fragments because they're essentially the same (the main overlap is between fragment_league_details.xml and league_card_item.xml). For most other overlapping instances, I made separate string resources out of caution; I can always merge them later if I decide that having multiple is redundant
    * Two strings being referenced in fragment_league_details.xml didn't exist in strings.xml ("empty1" and "empty2") - I fixed these to reference their proper strings ("feed_empty1" and "feed_empty2"). The app should run properly now

#### Alex Bircsak
* **Focus Area:** Inital Activity Fragments and User Authorization
* **Pull Requests:**
  * **[#17](https://github.com/COMP4630-Group8/android/pull/17) — Setup Activity Part 1** *(Merged)*:
    * New Navigation Layout added for SetupActivity with the addition of 3 Fragment that are housed within it
    * Functional Copy to Clipboard
    * Functional User registration
    * Creation of UserViewModel
    * Creation of UserSummary Object Type
    * Conversion to SafeArgs
    * Authorization Check upon initial launch to determine Activity state condition
  * **[#18](https://github.com/COMP4630-Group8/android/pull/18) — Setup Activity Part 2** *(Merged)*:
    * Creation of back button for `enterSecretKeyFragment`
    * Added additional EditText field for users display name
    * Overall clean up Fragment resources in `setup_nav_graph`

#### Yuuki Akira
* **Focus Area:** Account Managment
* **Pull Requests:**
  * **[#19](https://github.com/COMP4630-Group8/android/pull/19) — Profile Fragment** *(Merged)*:
    * Rendering of Statistical Data for ProfileFragment
    * Date/Time conversions within the ProfileFragment