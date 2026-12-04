# Project Status & Tasks

Current Sprint
Stabilize Domain Models (Trip, Expense, ItineraryItem, PackingItem).
Complete UI & ViewModels ( HomeScreen,  TripDetailsScreen) using existing repositories/stubs.
Finalize API Contracts

Next Sprint
Add Room DB & Entities + Create DAOs and Entities (TripEntity, ExpenseEntity, etc.) with LocalDate TypeConverters.
Upgrade repositories to implement an Offline-First / Single Source of Truth pattern (Local Room DB + Remote ApiService).
Offline-First Caching  
Network-Local Sync

## Screen Structure
├── auth (Login/Register)
├── home (Dashboard)
├── trips (List of all trips)
├── packing (Checklist)
├── budget (Expenses & Planning)
├── itinerary (Daily schedule)
└── profile (User settings)
