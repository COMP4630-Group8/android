# Development Log

A chronological record of changes, pull requests, and individual contributions.

---

## Week 1 — [Nov 16 – Nov 22, 2026]

### Overall Output
* **Key Milestone:** Functional user authorization and league creation. The work for this week primarily involves proper integration for networking and UI development.
* **System State:** Completed Fragments for the `LeaguesFragment` and `CreateLeagueFragment`
* **Blockers / Next Steps:**
  * Web server needs to be complete, there still hasn't been any work done or performed for the `SetupActivity` and user authorization.
  * View Model will likely be needed for the `MainActivity` lifecycle to avoid redudant HTTP requests. Saving the response state as the user moves between different fragments within the Navigation Fragment Holder. 
  * Rename projects package to `edu.uml.group8.tasktracker`

#### Peter Soboyejo
* **Focus Area:** Android and Web Server Develpment
* **Pull Requests:**
  * **[#3](https://github.com/COMP4630-Group8/android/pull/3) — League Creation and Details Fragment Changes** *(Merged)*:
    * Network request handlers within Android codebase for new league creation fragment
    * Rough mockup of the `LeagueDetailsFragment`
    * Navigation Directions for `LeagueDetailsFragment` which takes in the league id as an argument which will be needed for fetching league data from the web server.
    * Creation of a custom button type called `NavigationButton` which houses an icon drawable, title, and subtext. This is primarily used in the `LeagueDetailsFragment` as seen in the `res/layouts/navigation_button.xml`, `res/values/attrs.xml` and `ui/NavigationButton.java` file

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