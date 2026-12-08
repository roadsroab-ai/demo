
// Get HTML elements
const studentForm = document.getElementById("studentForm");
const studentTable = document.getElementById("studentTable");
const searchInput = document.getElementById("searchInput");

const studentId = document.getElementById("studentId");
const studentName = document.getElementById("studentName");
const department = document.getElementById("department");
const gender = document.getElementById("gender");

const saveButton = document.getElementById("saveButton");
const cancelButton = document.getElementById("cancelButton");
const formTitle = document.getElementById("formTitle");

// Load saved student records
let students = [];

try {
    students = JSON.parse(
        localStorage.getItem("students")
    ) || [];
} catch (error) {
    students = [];
}

// Keep track of the student being edited
let editingId = null;


// Save records in browser Local Storage
function saveStudents() {

    localStorage.setItem(
        "students",
        JSON.stringify(students)
    );

}


// Add or update student
studentForm.addEventListener("submit", function(event) {

    event.preventDefault();

    const id = studentId.value.trim();
    const name = studentName.value.trim();
    const dept = department.value;
    const sex = gender.value;

    if (!id || !name || !dept || !sex) {
        alert("Please complete all fields!");
        return;
    }

    // Check whether another student has the same ID
    const duplicate = students.some(function(student) {
        return student.id.toLowerCase() === id.toLowerCase()
            && student.id !== editingId;
    });

    if (duplicate) {
        alert("This student ID already exists!");
        return;
    }

    if (editingId !== null) {

        // Update existing student
        const index = students.findIndex(function(student) {
            return student.id === editingId;
        });

        if (index !== -1) {
            students[index] = {
                id: id,
                name: name,
                department: dept,
                gender: sex
            };
        }

        alert("Student updated successfully!");

    } else {

        // Add new student
        students.push({
            id: id,
            name: name,
            department: dept,
            gender: sex
        });

        alert("Student added successfully!");
    }

    saveStudents();
    displayStudents();
    clearForm();

});


// Display student records
function displayStudents() {

    studentTable.innerHTML = "";

    const search = searchInput.value.toLowerCase();

    const filteredStudents = students.filter(function(student) {

        return (
            student.id.toLowerCase().includes(search) ||
            student.name.toLowerCase().includes(search) ||
            student.department.toLowerCase().includes(search) ||
            student.gender.toLowerCase().includes(search)
        );

    });

    if (filteredStudents.length === 0) {

        const row = studentTable.insertRow();
        const cell = row.insertCell();

        cell.colSpan = 5;
        cell.textContent = "No student records found.";
        cell.className = "empty-message";

    }

    filteredStudents.forEach(function(student) {

        const row = studentTable.insertRow();

        // Create safe text cells
        row.insertCell().textContent = student.id;
        row.insertCell().textContent = student.name;
        row.insertCell().textContent = student.department;
        row.insertCell().textContent = student.gender;

        const actionCell = row.insertCell();

        // Edit button
        const editButton = document.createElement("button");

        editButton.textContent = "Edit";
        editButton.className = "edit-btn";

        editButton.addEventListener("click", function() {
            editStudent(student.id);
        });

        actionCell.appendChild(editButton);

        // Delete button
        const deleteButton = document.createElement("button");

        deleteButton.textContent = "Delete";
        deleteButton.className = "delete-btn";

        deleteButton.addEventListener("click", function() {
            deleteStudent(student.id);
        });

        actionCell.appendChild(deleteButton);

    });

    document.getElementById("recordCount").textContent =
        "Showing " + filteredStudents.length + " of " +
        students.length + " students";

    updateStatistics();

}


// Edit student
function editStudent(id) {

    const student = students.find(function(item) {
        return item.id === id;
    });

    if (!student) return;

    studentId.value = student.id;
    studentName.value = student.name;
    department.value = student.department;
    gender.value = student.gender;

    editingId = student.id;

    formTitle.textContent = "Edit Student Information";
    saveButton.textContent = "Update Student";
    cancelButton.hidden = false;

    document.getElementById("registration")
        .scrollIntoView({ behavior: "smooth" });

}


// Delete student
function deleteStudent(id) {

    const confirmDelete = confirm(
        "Are you sure you want to delete this student?"
    );

    if (!confirmDelete) return;

    students = students.filter(function(student) {
        return student.id !== id;
    });

    if (editingId === id) {
        clearForm();
    }

    saveStudents();
    displayStudents();

}


// Clear form
function clearForm() {

    studentForm.reset();

    editingId = null;

    formTitle.textContent = "Register New Student";
    saveButton.textContent = "Add Student";
    cancelButton.hidden = true;

}


// Cancel editing
cancelButton.addEventListener("click", clearForm);


// Search students
searchInput.addEventListener("input", displayStudents);


// Update dashboard statistics
function updateStatistics() {

    const total = students.length;

    const male = students.filter(function(student) {
        return student.gender === "Male";
    }).length;

    const female = students.filter(function(student) {
        return student.gender === "Female";
    }).length;

    document.getElementById("totalStudents").textContent = total;
    document.getElementById("maleStudents").textContent = male;
    document.getElementById("femaleStudents").textContent = female;

}


// Load records when the page opens
displayStudents();

