package com.travel.travelapp.data.repositorystub

import com.travel.travelapp.data.remote.dto.DocumentRequest
import com.travel.travelapp.data.remote.dto.ExpenseRequest
import com.travel.travelapp.data.remote.dto.PackingItemRequest
import com.travel.travelapp.data.remote.dto.TripRequest
import com.travel.travelapp.domain.model.Document
import com.travel.travelapp.domain.model.Expense
import com.travel.travelapp.domain.model.ItineraryItem
import com.travel.travelapp.domain.model.PackingItem
import com.travel.travelapp.domain.model.Trip
import com.travel.travelapp.domain.repository.TravelRepository
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.Long

@Singleton
class TravelRepositoryStub @Inject constructor() : TravelRepository {
    private val trips = mutableListOf<Trip>(
        Trip(1L, "Paris", "France", LocalDate.parse("2026-11-02"), LocalDate.parse("2026-12-01"), totalTasks = 4, completedTasks = 2, plannedBudget = 200.00, totalExpenses = 117.00),
        Trip(2L, "New York", "USA", LocalDate.parse("2026-02-20"), LocalDate.parse("2027-01-01"), plannedBudget = 7000.00),
        Trip(3L, "Tokyo", "Japan", LocalDate.parse("2027-02-01"), LocalDate.parse("2027-02-20"), plannedBudget = 800.00),
        Trip(4L, "Sydney", "Australia", LocalDate.parse("2027-11-25"), LocalDate.parse("2027-12-01"), plannedBudget = 150.00),
        Trip(5L, "Rome", "Italy", LocalDate.parse("2027-05-20"), LocalDate.parse("2027-05-24"), plannedBudget = 765.00),
    )

    private val documentsByTripId = mutableMapOf<Long, MutableList<Document>>(
        1L to mutableListOf(
            Document(1L, "Passport", "Identification", "US12345678", null, "2030-05-15"),
            Document(2L, "Flight Ticket", "Boarding Pass", "FL-8921", "https://example.com/ticket", null),
            Document(3L, "Hotel Reservation", "Voucher", "RES-55412", null, "2026-12-01")
        ),
        2L to mutableListOf(
            Document(2L, "Flight Ticket", "Boarding Pass", "FL-8921", "https://example.com/ticket", null),
            Document(3L, "Hotel Reservation", "Voucher", "RES-55412", null, "2026-12-01")
        ),
        3L to mutableListOf(
            Document(3L, "Hotel Reservation", "Voucher", "RES-55412", null, "2026-12-01")
        ),
        4L to mutableListOf(
            Document(4L, "Flight Ticket", "Boarding Pass", "FL-8921", "https://example.com/ticket", null),
            Document(5L, "Hotel Reservation", "Voucher", "RES-55412", null, "2026-12-01")
        ),
        5L to mutableListOf(
            Document(6L, "Flight Ticket", "Boarding Pass", "FL-8921", "https://example.com/ticket", null),
            Document(7L, "Hotel Reservation", "Voucher", "RES-55412", null, "2026-12-01")
        )
    )
    private val expensesByTripId = mutableMapOf<Long, MutableList<Expense>>(
        1L to mutableListOf(
            Expense(1L, 1L, "Flight Ticket Deposit", 75.00, LocalDate.parse("2026-10-15")),
            Expense(2L, 1L, "Museum Pass", 42.00, LocalDate.parse("2026-11-01"))
        ),
        2L to mutableListOf(
            Expense(3L, 2L, "Flight Ticket Deposit", 120.00, LocalDate.parse("2026-02-" +
                    "20")),
            ),
        3L to mutableListOf(
            Expense(4L, 3L, "Flight Ticket Deposit", 100.00, LocalDate.parse("2027-02-01")),
            Expense(5L, 3L, "Hotel Reservation", 150.00, LocalDate.parse("2027-02-05"))
        ),
        4L to mutableListOf(
            Expense(6L, 4L, "Flight Ticket Deposit", 150.00, LocalDate.parse("2027-11-25")),
        ),
        5L to mutableListOf(
            Expense(7L, 5L, "Flight Ticket Deposit", 100.00, LocalDate.parse("2027-05-20")),
            Expense(8L, 5L, "Hotel Reservation", 120.00, LocalDate.parse("2027-05-22"))
        )

    )
    private val packingItemsByTripId = mutableMapOf<Long, MutableList<PackingItem>>(
        1L to mutableListOf(
            PackingItem(1L, "Passport & Travel Documents", packed = true),
            PackingItem(2L, "Universal Power Adapter", packed = true),
            PackingItem(3L, "Warm Jacket & Umbrella", packed = false),
            PackingItem(4L, "Comfortable Walking Shoes", packed = false)
        )
    )

    private val itineraryItemsByTripId = mutableMapOf<Long, MutableList<ItineraryItem>>(
        1L to mutableListOf(
            ItineraryItem(1L, "Eiffel Tower Summit Tour", "Guided summit tour", "Champ de Mars, Paris", "2026-11-03", "10:00 AM"),
            ItineraryItem(2L, "Louvre Museum Visit", "Explore classical art galleries", "Rue de Rivoli, Paris", "2026-11-04", "02:00 PM"),
            ItineraryItem(3L, "Seine River Dinner Cruise", "Evening boat tour", "Port de la Bourdonnais", "2026-11-05", "07:30 PM")
        )
    )

    override suspend fun addDocument(document: DocumentRequest): Result<Document> {
        val newDocument = Document(
            id = System.currentTimeMillis(),
            name = document.name,
            type = document.type,
            url = document.url,
            number = document.number,
            expirationDate = document.expirationDate
        )

        documentsByTripId.getOrPut(document.tripId) { mutableListOf() }.add(newDocument)

        return Result.success(newDocument)
    }

    override suspend fun getDocumentsList(tripId: Long): Result<List<Document>> {
        val documents = documentsByTripId[tripId] ?: emptyList()
        return Result.success(documents)
    }

    override suspend fun addExpense(tripId: Long, expense: ExpenseRequest): Result<Unit> {
        val newExpense = Expense(
            id = System.currentTimeMillis(),
            tripId = tripId,
            name = expense.name,
            amount = expense.amount,
            date = LocalDate.parse(expense.date)
        )

        expensesByTripId.getOrPut(tripId) { mutableListOf() }.add(newExpense)

        val tripIndex = trips.indexOfFirst { it.id == tripId }
        if (tripIndex != -1) {
            val trip = trips[tripIndex]
            trips[tripIndex] = trip.copy(totalExpenses = trip.totalExpenses + expense.amount)
        }

        return Result.success(Unit)
    }

    override suspend fun getExpensesList(tripId: Long): Result<List<Expense>> {
        val expenses = expensesByTripId[tripId] ?: emptyList()
        return Result.success(expenses)
    }

    override suspend fun addPackingItem(tripId: Long, item: PackingItemRequest): Result<PackingItem> {
        val newPackingItem = PackingItem(
            id = System.currentTimeMillis(),
            name = item.name,
            packed = item.packed
        )

        packingItemsByTripId.getOrPut(tripId) { mutableListOf() }.add(newPackingItem)

        return Result.success(newPackingItem)
    }

    override suspend fun getPackingList(tripId: Long): Result<List<PackingItem>> {
        val packingItems = packingItemsByTripId[tripId] ?: emptyList()
        return Result.success(packingItems)
    }

    override suspend fun updatePackingItem(id: Long, item: PackingItem): Result<Unit> {
        for(itemsList in packingItemsByTripId.values){
            val index = itemsList.indexOfFirst { it.id == id }
            if(index != -1){
                itemsList[index] = item
                return Result.success(Unit)
            }
        }

        return Result.failure(Exception("Packing item not found"))
    }

    override suspend fun createTrip(trip: TripRequest): Result<Trip> {
        val newTrip = Trip(
            id = System.currentTimeMillis(),
            title = trip.title,
            destination = trip.destination,
            startDate = LocalDate.parse(trip.startDate),
            endDate = LocalDate.parse(trip.endDate),
            plannedBudget = trip.plannedBudget
        )
        trips.add(newTrip)
        return Result.success(newTrip)
    }

    override suspend fun getTrip(id: Long): Result<Trip> {
        val trip = trips.find { it.id == id } ?: return Result.failure(Exception("Trip not found"))
        return Result.success(trip)
    }

    override suspend fun getTrips(): Result<List<Trip>> {
        return Result.success(trips)
    }

    override suspend fun updateTrip(id: Long, trip: TripRequest): Result<Trip> {
        val updatedTrip = Trip(
            id = id,
            title = trip.title,
            destination = trip.destination,
            startDate = LocalDate.parse(trip.startDate),
            endDate = LocalDate.parse(trip.endDate),
            plannedBudget = trip.plannedBudget
        )

        val index = trips.indexOfFirst { it.id == id }
        if(index != -1){
            trips[index] = updatedTrip
            return Result.success(updatedTrip)
        }

        return Result.failure(Exception("Trip not found"))
    }

    override suspend fun deleteTrip(id: Long): Result<Unit> {
        val index = trips.indexOfFirst { it.id == id }
        if(index != -1){
            trips.removeAt(index)
            return Result.success(Unit)
        }

        return Result.failure(Exception("Trip not found"))
    }

    override suspend fun getItineraryList(tripId: Long): Result<List<ItineraryItem>> {
        val itineraryItems = itineraryItemsByTripId[tripId] ?: emptyList()
        return Result.success(itineraryItems)
    }

    override suspend fun getPlannedBudget(tripId: Long): Result<Double> {
        val trip = trips.find { it.id == tripId } ?: return Result.failure(Exception("Trip not found"))
        return Result.success(trip.plannedBudget)

    }
}
