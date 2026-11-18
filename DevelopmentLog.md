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
* **Focus Area:** TBD
* **Pull Requests:**
  * None at this moment

#### Yuuki Akira
* **Focus Area:** TBD
* **Pull Requests:**
  * None at this moment

---