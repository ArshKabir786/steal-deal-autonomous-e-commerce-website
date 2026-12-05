# Project Implementation Journey: Steal Deal E-commerce

This document outlines the step-by-step process of building the Steal Deal e-commerce application, from initial concepts to the final polished product.

## Phase 1: Core Engine Development (The "Brain")
The first step was building a robust backend without external dependencies.
*   **The Server:** I chose `com.sun.net.httpserver` because it's built into Java. This makes the project lightweight and "portable"—it runs anywhere with Java installed.
*   **Data Architecture:** I implemented a **Repository Pattern**. `ProductRepository.java` handles all data logic (listing, searching, filtering) so the server code stays clean.
*   **Logic Isolation:** I created `CartService.java` to handle the complexity of shopping carts. This keeps the cart logic separate from the server's routing logic.

## Phase 2: Building the Dynamic API
To make the application feel like a modern "Single Page Application" (SPA):
*   **RESTful Endpoints:** I built JSON-based endpoints (`/api/products`, `/api/cart/add`, etc.). This allows the frontend to talk to the backend without refreshing the page.
*   **Session Management:** I implemented a simple `sessionId` system so different users (or browser tabs) could have their own personal carts.

## Phase 3: Premium UI & UX (The "Face")
Design was a top priority. I didn't want a "student project" look; I wanted a "professional startup" look.
*   **Custom Design System:** I used a Deep Navy (#0f172a) and Teal (#2dd4bf) palette for a premium tech feel.
*   **Interactivity:** I wrote custom JavaScript to handle:
    *   **Live Search:** Filtering products as the user types.
    *   **Instant Cart Updates:** Using "toast" notifications and dynamic DOM updates when items are added.

## Phase 4: Automation & Developer Experience
The final phase was making the project easy to run and maintain.
*   **The Run Script ([run.bat](file:///c:/Users/Arsha/OneDrive/Desktop/java%20e%20commerce%20steal%20deal/run.bat)):** I created a batch file that automates the `javac` (compilation) and [java](file:///c:/Users/Arsha/OneDrive/Desktop/java%20e%20commerce%20steal%20deal/src/StealDealServer.java) (execution) steps. This ensures that any change you make is immediately reflected when you restart.
*   **Browser Auto-Launch:** I integrated a feature that automatically opens `http://localhost:8080` in your default web browser the moment the server is ready.
*   **PowerShell Compatibility:** I fixed execution policy and environment path issues to ensure the project runs smoothly on modern Windows systems.

## Summary of Completed Work
1.  ✅ **Multi-threaded Web Server** (Handles 10+ concurrent requests).
2.  ✅ **Dynamic Product Catalog** (Searchable and filterable).
3.  ✅ **Stateful Shopping Cart** (Add/Remove/Update qty).
4.  ✅ **Responsive Premium Design** (Optimized for all screens).
5.  ✅ **One-Click Startup** (Via [run.bat](file:///c:/Users/Arsha/OneDrive/Desktop/java%20e%20commerce%20steal%20deal/run.bat) and browser auto-launch).
