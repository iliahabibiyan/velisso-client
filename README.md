# 🍽️ Velisso Client

A JavaFX desktop **frontend** for an online restaurant and food-ordering application, built as a university project.

> **Important:** This repository contains **only the frontend**. The backend was developed separately and is intentionally not included here.

---

## ✨ Overview

Velisso Client is the graphical client of a restaurant/food-ordering system. The application was designed to cover the main user flows of a food-ordering platform while keeping the frontend independent from the backend implementation.

The project was built with **JavaFX**, using **FXML** for UI layouts, **CSS** for styling, and Java controllers/models for application logic and in-memory state.

The frontend currently demonstrates flows for three roles:

- 👤 **Buyer** – browse foods/restaurants, filter results, manage the cart, view order history, and submit reviews.
- 🏪 **Seller** – manage restaurant information, create/manage menu items, and update order statuses.
- 🚴 **Courier** – view available orders and update delivery status.

---

## 👨‍💻 Author

**Ilia**

This project was developed as the **frontend/client application** of the larger restaurant ordering system.

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| **Java 21** | Main programming language |
| **JavaFX 23.0.2** | Desktop UI framework |
| **FXML** | Declarative UI layout |
| **CSS** | UI styling and themes |
| **Maven** | Build and dependency management |
| **Maven Wrapper** | Easy project setup and execution |
| **IntelliJ IDEA** | Development environment |

---

## 📁 Project Structure

```text
VelissoClient/
├── .mvn/
│   └── wrapper/
├── src/
│   ├── Main.java
│   ├── controller/
│   │   ├── BuyerDashboardController.java
│   │   ├── BuyerOrderHistoryController.java
│   │   ├── BrowseFoodsController.java
│   │   ├── BrowseRestaurantsController.java
│   │   ├── CartController.java
│   │   ├── CartPageController.java
│   │   ├── CourierOrdersPageController.java
│   │   ├── LoginController.java
│   │   ├── MenuSetupController.java
│   │   ├── PaymentController.java
│   │   ├── ProfileController.java
│   │   ├── RegisterController.java
│   │   ├── RegisterRestaurantController.java
│   │   ├── SellerDashboardController.java
│   │   └── SellerOrdersPageController.java
│   │
│   ├── model/
│   │   ├── CartItemModel.java
│   │   ├── MenuItemModel.java
│   │   ├── OrderItem.java
│   │   ├── OrderModel.java
│   │   ├── RestaurantModel.java
│   │   └── SellerData.java
│   │
│   └── resources/
│       ├── *.fxml
│       ├── *.css
│       └── images/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── .gitignore
```

---

## 🎯 Main Features

### Buyer

- Browse available restaurants
- Browse food items
- Search by name
- Filter by category
- Add items to cart
- Increase/decrease cart quantities
- Remove individual items or clear the entire cart
- View total cart price
- Submit an order
- View order history
- Filter orders by status/date-style input
- Review completed orders

### Seller

- Register/edit restaurant information
- Set address, phone number, and working hours
- Upload a restaurant logo
- Create menu items
- Set price, category, description, and stock
- Upload food images
- Delete menu items
- View incoming orders
- Update order status

### Courier

- View available orders
- View customer and delivery information
- Select an order
- Update delivery status
- Confirm completed deliveries

### Payment UI

- Display order ID and total amount
- Accept a card number input
- Simulate payment processing
- Display payment success/failure messages

---

## 🧩 Architecture

The project follows a lightweight MVC-style structure:

### `controller/`

Contains the JavaFX controllers responsible for handling UI events, navigation, filtering, table/list configuration, and interaction with the models.

### `model/`

Contains the data models used by the frontend, including menu items, restaurants, orders, and cart items.

### `resources/`

Contains the FXML views, CSS files, and image assets used by the application.

### Shared frontend state

A small amount of application state is kept in-memory through singleton-style controllers/data holders such as:

- `CartController`
- `SellerData`

This is intentional for the current frontend prototype and can later be replaced by API/database-backed state supplied by the backend.

---

## 🚀 Getting Started

### Requirements

- **JDK 21**
- Internet connection for the first Maven dependency download
- A Java-compatible IDE is recommended, but not required

Maven itself does **not** need to be installed globally because the project includes the **Maven Wrapper**.

---

## ▶️ Run the Project

### Windows

From the project root:

```powershell
.\mvnw.cmd clean javafx:run
```

### macOS / Linux

```bash
./mvnw clean javafx:run
```

The application starts from `Main.java` and opens the login screen.

---

## 📦 Maven Configuration

The project uses Maven for dependency and build management.

JavaFX dependencies are defined in `pom.xml`, while the project keeps its existing source layout:

```text
src/
├── Main.java
├── controller/
├── model/
└── resources/
```

The Maven configuration explicitly maps:

- `src/` → Java source files
- `src/resources/` → application resources such as FXML, CSS, and images

This means the project can keep its current structure without moving everything into the conventional `src/main/java` layout.

The Maven Wrapper files (`mvnw`, `mvnw.cmd`, and `.mvn/`) are included so that a fresh clone can be built without requiring a system-wide Maven installation.

---

## 🖼️ Resources

The `src/resources/images/` directory contains images used directly by the frontend, such as food, restaurant, background, and logo assets.

These files are part of the application and **should be included in the Git repository**. They are not generated build files.

---

## ⚠️ Current Prototype Limitations

This repository is intentionally a **frontend-only project**, so some parts are simulated or backed by mock data.

### Mock data

Some screens currently use locally created sample data rather than data fetched from the backend. This includes restaurant listings, food listings, and several order-management screens.

### Login / registration

The UI and navigation flow are implemented, but real authentication and account persistence are expected to be provided by the backend.

### Payment

The payment page is a frontend simulation. It validates the entered card number at a basic UI level and simulates a short processing delay instead of communicating with a real payment service.

### Orders

Order creation and status changes are currently handled in frontend memory for demonstration purposes. Real order persistence and synchronization belong to the backend.

### Persistence

Some frontend state is kept only while the application is running. Restarting the application does not provide persistent database-backed state.

---

## 🔌 Backend Integration

The original system was designed as a client/server application. The backend is **not included in this repository** because this repository is intended to showcase the frontend implementation separately.

The frontend can therefore be viewed and tested independently using the included mock/sample data.

A future integrated version can replace the local/mock data flows with API calls to the backend without changing the overall UI structure.

---

## 🧪 Development Notes

The project was cleaned up before publishing, including:

- JavaDoc added to the main models and controllers
- unused imports and unnecessary comments removed
- JavaFX/FXML controller bindings checked
- frontend-only mock flows kept intentionally
- Maven build configuration added
- Maven Wrapper added for easier setup
- generated build output excluded through `.gitignore`

Generated/build files such as `target/`, IntelliJ metadata, and `.iml` files should not be committed.

---

## 📌 Project Status

**Frontend prototype / university project — functional UI with mock data and backend-independent flows.**

The main purpose of this repository is to demonstrate the Java/JavaFX frontend implementation, UI design, controller logic, model structure, and application flow.

---

## 📄 License

No open-source license has been assigned to this project at the moment.

---

## ⭐ About Velisso

Velisso is the restaurant brand used for the project and its UI identity. The frontend was developed as a client application for an online food-ordering experience.
