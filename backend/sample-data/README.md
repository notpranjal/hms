# Sample Data (MongoDB)

Two options to load sample data:

1) Auto-seed on startup
- Already enabled via `DataInitializer` (seeds admin, one doctor, one patient, a sample appointment, and a paid bill) when collections are empty.

2) Manual import using mongoimport
- Ensure MongoDB is running and the database from `application.properties` exists (default: `hospital_management`).

```powershell
# Users
mongoimport --uri "mongodb://localhost:27017/hospital_management" \
  --collection users --file users.json --jsonArray

# Patients
mongoimport --uri "mongodb://localhost:27017/hospital_management" \
  --collection patients --file patients.json --jsonArray

# Doctors
mongoimport --uri "mongodb://localhost:27017/hospital_management" \
  --collection doctors --file doctors.json --jsonArray

# Appointments (requires resolving emails to IDs if you want strict references)
# The provided JSON uses patientEmail/doctorEmail for readability. Adjust to your needs.

# Bills (same note as appointments for email references)
```

Notes:
- Password hashes in `users.json` are placeholders; prefer the auto-seed for valid encoded passwords or update hashes accordingly.
- The auto-seed creates credentials:
  - admin: `admin@hospital.com` / `Admin@123`
  - doctor: `dr.house@hospital.com` / `Doctor@123`
  - patient: `john.doe@patient.com` / `Patient@123`




