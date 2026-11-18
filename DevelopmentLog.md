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
  * **[#??](https://github.com/org/repo/pull/14) — [PR Title]** *(Not Merged)*:
    * Network request handlers within Android codebase for new league creation fragment
    * Rough mockup of the `LeagueDetailsFragment`
    * Navigation Directions for `LeagueDetailsFragment` which takes in the league id as an argument which will be needed for fetching league data from the web server.
    * Creation of a custom button type called `NavigationButton` which houses an icon drawable, title, and subtext. This is primarily used in the `LeagueDetailsFragment` as seen in the `res/layouts/navigation_button.xml`, `res/values/attrs.xml` and `ui/NavigationButton.java` file
* Additional Notes

  Usage of the `NavigationButton` type
  ```xml
  <com.petersoboyejo.tasktracker.ui.NavigationButton
      android:id="@+id/navBtn"
      app:title="Tasks"
      app:subtitle="20 Tasks"
      app:icon="@drawable/groups"
      android:layout_width="match_parent"
      android:layout_height="wrap_content" />
  ```

#### Alex Bircsak
* **Focus Area:** TODO
* **Pull Requests:**
  * **[#??](https://github.com/org/repo/pull/15) — [PR Title]** *(Not Merged)*: Brief description of the changes made and how they connect to the overall output.

#### Taylor McDermott
* **Focus Area:** TODO
* **Pull Requests:**
  * **[#??](https://github.com/org/repo/pull/16) — [PR Title]** *(Not Merged)*: Brief description of tests added, CI/CD updates, or infrastructure work.

#### Yuuki Akira
* **Focus Area:** TODO
* **Pull Requests:**
  * **[#??](https://github.com/org/repo/pull/16) — [PR Title]** *(Not Merged)*: Brief description

---