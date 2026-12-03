
const API_BASE_URL = "/api/v1/hall-bookings";

let allBookings = [];
let editingId = null;

// Load bookings when page opens
document.addEventListener("DOMContentLoaded", function () {
    displayBookings();
});

// Show messages
function showMessage(message) {
    const box = document.getElementById("message");
    box.textContent = message;
    box.hidden = false;
}

// Escape HTML
function escapeHTML(value) {
    return String(value ?? "").replace(/[&<>"']/g, function (char) {
        return {
            "&": "&amp;",
            "<": "&lt;",
            ">": "&gt;",
            '"': "&quot;",
            "'": "&#39;"
        }[char];
    });
}

// Get booking ID
function getId(booking) {
    return booking.bookingId ?? booking.bookingID;
}

// Load all bookings
async function displayBookings() {
    const tbody = document.getElementById("bookingTableBody");

    try {
        const response = await fetch(API_BASE_URL);

        if (!response.ok) {
            throw new Error("HTTP " + response.status);
        }

        const data = await response.json();

        allBookings = Array.isArray(data)
            ? data
            : (data.content || []);

        updateDashboard();
        renderBookings(allBookings);

        document.getElementById("recordCount").textContent =
            allBookings.length + " Records Found";

    } catch (error) {
        console.error(error);

        tbody.innerHTML = `
            <tr>
                <td colspan="8">
                    Unable to load bookings. Check backend API.
                </td>
            </tr>`;

        showMessage("Could not load bookings: " + error.message);
    }
}

// Update dashboard statistics
function updateDashboard() {
    const total = allBookings.length;

    const confirmed = allBookings.filter(
        b => String(b.bookingStatus).toLowerCase() === "confirmed"
    ).length;

    const pending = allBookings.filter(
        b => String(b.bookingStatus).toLowerCase() === "pending"
    ).length;

    const cancelled = allBookings.filter(
        b => String(b.bookingStatus).toLowerCase() === "cancelled"
    ).length;

    document.getElementById("totalBookings").textContent = total;
    document.getElementById("confirmedBookings").textContent = confirmed;
    document.getElementById("pendingBookings").textContent = pending;
    document.getElementById("cancelledBookings").textContent = cancelled;
}

// Display booking table
function renderBookings(bookings) {
    const tbody = document.getElementById("bookingTableBody");

    tbody.innerHTML = "";

    if (bookings.length === 0) {
        tbody.innerHTML = `
            <tr>
                <td colspan="8">No booking records found.</td>
            </tr>`;
        document.getElementById("recordCount").textContent =
            "0 Records Found";
        return;
    }

    bookings.forEach(booking => {
        const id = getId(booking);
        const status = String(booking.bookingStatus || "");
        const row = document.createElement("tr");

        row.innerHTML = `
            <td>#${escapeHTML(id)}</td>
            <td>${escapeHTML(booking.customerName)}</td>
            <td>${escapeHTML(booking.hallName)}</td>
            <td>${escapeHTML(booking.eventDate)}</td>
            <td>${escapeHTML(booking.hallCapacity)}</td>
            <td>₹${escapeHTML(booking.rentAmount)}</td>
            <td>
                <span class="status ${escapeHTML(status)}">
                    ${escapeHTML(status.toUpperCase())}
                </span>
            </td>
            <td>
                <button class="edit-btn"
                    onclick="editBooking(${Number(id)})">
                    ✎ Edit
                </button>

                <button class="delete-btn"
                    onclick="deleteBooking(${Number(id)})">
                    ✕ Cancel
                </button>
            </td>
        `;

        tbody.appendChild(row);
    });

    document.getElementById("recordCount").textContent =
        bookings.length + " Records Found";
}

// Save new or updated booking
document.getElementById("bookingForm")
    .addEventListener("submit", async function(event) {

    event.preventDefault();

    const booking = {
        customerName: document.getElementById("customerName").value.trim(),
        hallName: document.getElementById("hallName").value.trim(),
        eventDate: document.getElementById("eventDate").value,
        hallCapacity: Number(document.getElementById("hallCapacity").value),
        rentAmount: Number(document.getElementById("rentAmount").value),
        bookingStatus: document.getElementById("bookingStatus").value
    };

    if (booking.hallCapacity <= 50 || booking.rentAmount <= 0) {
        alert("Capacity must be greater than 50 and rent must be greater than 0.");
        return;
    }

    const url = editingId
        ? `${API_BASE_URL}/${editingId}`
        : API_BASE_URL;

    try {
        const response = await fetch(url, {
            method: editingId ? "PUT" : "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(booking)
        });

        if (!response.ok) {
            throw new Error("HTTP " + response.status);
        }

        alert(editingId
            ? "Booking updated successfully!"
            : "Booking saved successfully!");

        resetForm();
        await displayBookings();

    } catch (error) {
        console.error(error);
        alert("Unable to save booking: " + error.message);
    }
});

// Edit booking
function editBooking(id) {
    const booking = allBookings.find(
        b => Number(getId(b)) === Number(id)
    );

    if (!booking) {
        alert("Booking not found");
        return;
    }

    editingId = id;

    document.getElementById("bookingId").value = id;
    document.getElementById("customerName").value = booking.customerName;
    document.getElementById("hallName").value = booking.hallName;
    document.getElementById("eventDate").value =
        String(booking.eventDate).substring(0, 10);
    document.getElementById("hallCapacity").value = booking.hallCapacity;
    document.getElementById("rentAmount").value = booking.rentAmount;
    document.getElementById("bookingStatus").value = booking.bookingStatus;

    document.querySelector(".panel-heading").textContent =
        "✎ Update Booking";

    document.getElementById("submitBtn").textContent =
        "Update Booking";

    document.getElementById("booking-form").scrollIntoView({
        behavior: "smooth"
    });
}

// Delete booking
async function deleteBooking(id) {
    if (!confirm("Are you sure you want to delete this booking?")) {
        return;
    }

    try {
        const response = await fetch(`${API_BASE_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("HTTP " + response.status);
        }

        alert("Booking deleted successfully!");
        await displayBookings();

    } catch (error) {
        alert("Unable to delete booking: " + error.message);
    }
}

// Reset form
function resetForm() {
    document.getElementById("bookingForm").reset();

    editingId = null;
    document.getElementById("bookingId").value = "";

    document.querySelector(".panel-heading").textContent =
        "⊕ Add New Booking";

    document.getElementById("submitBtn").textContent =
        "◉ Save Booking";
}

// Reset button
document.getElementById("resetBtn")
    .addEventListener("click", resetForm);

// Filter by date
function filterByDate() {
    const start = document.getElementById("startDate").value;
    const end = document.getElementById("endDate").value;

    if (!start || !end) {
        alert("Please select both start date and end date.");
        return;
    }

    if (start > end) {
        alert("Start date cannot be after end date.");
        return;
    }

    const filtered = allBookings.filter(b => {
        const date = String(b.eventDate).substring(0, 10);
        return date >= start && date <= end;
    });

    renderBookings(filtered);
}

// Filter by capacity
function filterByCapacity() {
    const capacity = Number(
        document.getElementById("minCapacity").value
    );

    if (!capacity || capacity <= 0) {
        alert("Please enter a valid minimum capacity.");
        return;
    }

    const filtered = allBookings.filter(
        b => Number(b.hallCapacity) >= capacity
    );

    renderBookings(filtered);
}

// Filter by status
function filterByStatus() {
    const status = document.getElementById("filterStatus").value;

    if (!status) {
        alert("Please select a booking status.");
        return;
    }

    const filtered = allBookings.filter(
        b => String(b.bookingStatus).toLowerCase() ===
             status.toLowerCase()
    );

    renderBookings(filtered);
}
