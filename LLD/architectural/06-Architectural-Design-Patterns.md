# Architectural Design Patterns

## Intro

Architectural patterns deal with **how an application is organised**. The other three categories shape a few classes; these shape larger parts of the app.

They come in two kinds:

| Kind | What it organises | Examples |
|------|-------------------|----------|
| **UI architectural patterns** | The code inside the presentation layer of an app. | MVC, MVP, MVVM |
| **System-level architectural patterns** | How the major parts of an application work together. | Layered architecture, microservices, client–server, event-driven architecture |

This page covers the UI architectural patterns.

![UI architectural patterns](../images/architectural-patterns.png)

## UI architectural patterns

These separate the **user interface, business logic, and data**, so each part can be tested and updated without breaking the others.

All three patterns have a Model and a View; they differ in the third part that connects the two.

- **Model**: the data and business logic.
- **View**: what the user sees and interacts with.

## Patterns

| Pattern | Parts | How it works | Use it when |
|---------|-------|--------------|-------------|
| **MVC** | Model, View, Controller | The Controller receives user input and updates the Model; the View displays the Model. | Classic web apps and server-side frameworks. |
| **MVP** | Model, View, Presenter | The Presenter sits between the two: it takes input from the View, updates the Model, then tells the View what to show. View and Model never talk directly. | You want a very thin View and easily testable UI logic. |
| **MVVM** | Model, View, ViewModel | The View binds to the ViewModel; data binding updates the View automatically when the ViewModel changes. | The framework supports data binding (e.g. modern frontend and mobile frameworks). |

## MVC (Model-View-Controller)

MVC separates an application into three connected parts. It is widely used for user interfaces and web applications.

| Part | Job | What it does not do |
|------|-----|---------------------|
| **Model** | Handles the data and business logic: the rules of the application, storing and retrieving data from a database, and any calculations. | It does not care how the data is displayed. |
| **View** | The user interface. It displays the data the Model provides, in a format that is easy to read and interact with. If the data changes, the View shows the new data. | It does not store any data itself. |
| **Controller** | Handles user input and bridges the View and the Model. It takes the input, tells the Model what to do with it (like saving new data), then decides which View to show next or how to update it. | |

```mermaid
flowchart LR
    User -->|clicks, submits| Controller
    Controller -->|updates| Model
    Controller -->|chooses| View
    View -->|reads data from| Model
    View -->|shown to| User
```

**Example:** in a web app, the HTML page is the View, the database and business rules are the Model, and the routes or handlers are the Controller. When a user clicks a button, the Controller updates the Model, and the View shows the latest data.

**Useful when:** you want to keep UI and logic separate, so you can update one without affecting the other.

## MVP (Model-View-Presenter)

MVP is similar to MVC, but replaces the Controller with a **Presenter**. The Presenter handles all the logic for the View.

| Part | Job |
|------|-----|
| **Model** | Holds the data and the business logic, as in MVC. It does not know how the data is shown to the user. |
| **View** | The user interface. It displays the data and sends user actions (button clicks, form submissions) to the Presenter. It is kept as simple as possible and contains no business logic. |
| **Presenter** | The middle layer between the View and the Model. It gets the required data from the Model, then updates the View with it. It also handles user input by deciding what to do when the user interacts with the View. |

Unlike the Controller in MVC, the Presenter has more control over the View: it tells the View exactly what to display.

```mermaid
flowchart LR
    User -->|clicks, types| View
    View -->|sends user actions| Presenter
    Presenter -->|gets and updates data| Model
    Presenter -->|tells exactly what to display| View
```

**Example:** in an Android app, the screen is the View, the data classes are the Model, and the Presenter handles what happens when the user clicks a button or enters text.

**Useful when:** you want to write unit tests for the logic without testing the actual UI.

## MVVM (Model-View-ViewModel)

MVVM goes a step further. It adds a **ViewModel** that prepares and manages data for the View.

| Part | Job |
|------|-----|
| **Model** | Holds the application's raw data and business logic. It manages the data and makes network or database calls. It does not know how the data is shown on the screen. |
| **View** | The user interface. It shows what the ViewModel provides and forwards user actions. It is kept as simple as possible and contains no business logic. |
| **ViewModel** | Sits between the View and the Model. It gets data from the Model and prepares it in a format that is easy for the View to display. It contains the presentation logic and handles commands and actions from the View, like button clicks. |

Unlike the Presenter in MVP, the ViewModel does not directly control the View. Data binding is used instead.

```mermaid
flowchart LR
    User -->|clicks, types| View
    View <-->|data binding| ViewModel
    ViewModel -->|gets and updates data| Model
```

### Data binding

Data binding is the key idea in MVVM: changes in the ViewModel's data are automatically reflected in the View, without extra update code. It works in both directions.

**Example:** in frameworks like WPF or Xamarin, a ViewModel contains a `UserProfile` with properties such as `Name` and `ProfilePicture`. The View (often defined in XAML) binds its text boxes and image controls directly to these properties.

- **View to ViewModel:** if the user updates their name in the form, data binding updates the ViewModel.
- **ViewModel to View:** if the ViewModel loads a new profile picture, the View shows it instantly, without manually refreshing the UI.

**Useful when:** the user interface should stay in sync with the underlying data automatically. It saves you from writing repetitive code to update the UI.

## How to tell them apart

- **MVC vs MVP**: in MVC the View can read the Model directly; in MVP everything goes through the Presenter.
- **MVP vs MVVM**: the Presenter holds a reference to the View and updates it by hand; the ViewModel does not know the View, and data binding does the updating.
- **Coupling between View and logic**: tightest in MVC, looser in MVP, loosest in MVVM.
