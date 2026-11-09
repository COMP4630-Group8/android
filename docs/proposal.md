# COMP 4630 Group 8 Project Proposal

### Project Description

"Task Tracker" is an app that allows users to create personal goals with friends as an effort to create a competitive and fun atmosphere. When a user creates a goal, said user is considered a host, giving them the ability to invite friends to the goal. Goals are only viewable among the host and users who are participents of the goal created. Goals can contain several tasks. Users are encouraged to post progress updates as proof of completion of a given task within a Goal group. The app is powered by an external server which responsible for managing users and various user actions. For the sake of simplicity, user logins (username, password, etc) will not be present. Upon the first launch of the app, users will be prompted to provide a display name and be assigned a unique ID, a "secret key" will be stored in local app storage and be used for authenticated requests.

- When Events are created, a start and end date will be set.

- Goals must contain at minimum 2 participents for activity to occur in relation to the event.

- The final ranking will not be produced until the event end time has been passed to create fairness. For individual tasks, the score will be calculated on a first-come basis

    - First Place: 1.75x
    - Second Place: 1.5x
    - Third Place: 1.25x
    - Less than third place: 1.0x

### App Structure

- Use of Android Navigation elements such as the Bottom Bar and Toolbar
- Navigation Graph and Fragments will be used to traverse through different pages in the app
- External Classes will be put in place for the sake of versatility throughout the codebase, making it easier to delegate tasks among group memebers for the project
    - Activity Classes
    - Fragment Classes
    - API Classes (containing schema definitions and callable functions that can be used to make network request)
    - Helper Class(es)
        - Commonly used functions for handling data
        - Abstraction class for handling local app storage

### The Event Schema

| Key          | Type           | Description                                                                                      |
|--------------|----------------|--------------------------------------------------------------------------------------------------|
| id           | ObjectId       | Unique ID pertaining to the Event                                                                |
| title        | String         | Title of Event set by host                                                                       |
| invite_code   | String         | Unique string to allow other users to join said event.                                           |
| date_created | Date           | ISO 8601 String (UTC Time)                                                                       |
| start_date   | Date           | ISO 8601 String (UTC Time)                                                                       |
| end_date     | Date           | ISO 8601 String (UTC Time)                                                                       |
| host         | ObjectId(User) | Unique User ID pertaining to the host user of an Event                                           |
| results      | Result         | Remains null throughout the duration of an event and is not populated until an event has passed. |
| tasks        | Array          | Sub-schema type containing task details defined by the host.                                     |


### The Task Sub-Schema

| Key    | Type   | Description                                               |
|--------|--------|-----------------------------------------------------------|
| id     | String | Unique ID pertaining to a host-defined task               |
| title  | String | Short description of the task                             |
| points | Number | Minimum points a user can gain from completing said task. |

### The Results Sub-Schema
| Key             | Type           | Description                                                                                               |
|-----------------|----------------|-----------------------------------------------------------------------------------------------------------|
| user            | ObjectId(User) | Unique ObjectId pertaining to user                                                                        |
| rank            | Number         | 1 = 1st place, 2 = 2nd place, ...                                                                         |
| total_points    | Number         | Total points, accounting for timeliness of completing tasks which earn users multiplier points for tasks. |
| tasks_completed | Number         | Number of tasks completed within the event                                                                |

### The Submission Schema

| Key          | Type            | Description                                                                             |
|--------------|-----------------|-----------------------------------------------------------------------------------------|
| id           | ObjectId        | Unique ID pertaining to the document                                                    |
| date_created | Date            | ISO 8601 String (UTC Time), this value is also used to determine the final point value. |
| created_by   | ObjectId(User)  | Unique user ID pertaining to the user that submitted said progress post.                |
| event        | ObjectId(Event) | ObjectId pertaining to event the user is submitting their progress to                   |
| text         | String          | Notes and information in relation to the users submission (Required field)              |
| image        | String          | CDN/Host URL of image submission (Required), this link gets generated via the server.   |
| Status       | Enum(Status)    | Can either be [pending, rejected, approved], when created it defaults to pending.       |

### The Participent Schema
Table responsible for determining the relationship of a user and an event
| Key          | Type            | Description                                                           |
|--------------|-----------------|-----------------------------------------------------------------------|
| id           | ObjectId        | Unique ID pertaining to the document                                  |
| date_created | Date            | ISO 8601 String (UTC Time)                                            |
| user         | ObjectId(User)  | Unique user ID pertaining to the user.                                |
| event        | ObjectId(Event) | ObjectId pertaining to event the user is submitting their progress to |

### The User Schema

| Key           | Type     | Description                                                                    |
|---------------|----------|--------------------------------------------------------------------------------|
| id            | ObjectId | Unique ID pertaining to the user                                               |
| date_created  | Date     | ISO 8601 String (UTC Time)                                                     |
| display_name  | String   | Unique display name pertaining to the user.                                    |
| secret_key    | String   | Unique hash for authorization, validated when used within authorized requests. |
| points_earned | Number   | Total points earned from completed events                                      |
