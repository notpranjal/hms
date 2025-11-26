// Seed script for MongoDB Atlas (mongosh)
// Usage:
//   mongosh "mongodb+srv://<user>:<pass>@<cluster>/?retryWrites=true&w=majority" --file seed_atlas.js
// Notes:
// - This seeds domain collections (patients, doctors, appointments, bills).
// - Create auth users via backend /api/auth/register or DataInitializer.

(async () => {
  const database = db.getName();
  const patientsCol = db.getCollection('patients');
  const doctorsCol = db.getCollection('doctors');
  const appointmentsCol = db.getCollection('appointments');
  const billsCol = db.getCollection('bills');

  const patients = [
    {
      name: 'John Doe',
      email: 'john.doe@patient.com',
      phone: '+1-555-1000',
      dateOfBirth: ISODate('1990-05-14T00:00:00Z'),
      address: '123 Main St, Springfield',
      gender: 'Male'
    },
    {
      name: 'Jane Smith',
      email: 'jane.smith@patient.com',
      phone: '+1-555-1001',
      dateOfBirth: ISODate('1988-03-22T00:00:00Z'),
      address: '456 Oak Ave, Springfield',
      gender: 'Female'
    }
  ];

  const doctors = [
    {
      name: 'Dr. Gregory House',
      email: 'dr.house@hospital.com',
      phone: '+1-555-2000',
      specialization: 'Diagnostics',
      qualification: 'MD, Nephrology',
      experience: 15
    },
    {
      name: 'Dr. Meredith Grey',
      email: 'meredith.grey@hospital.com',
      phone: '+1-555-2001',
      specialization: 'General Surgery',
      qualification: 'MD, Surgery',
      experience: 10
    }
  ];

  print(`Using database: ${database}`);

  // Upsert patients
  for (const p of patients) {
    await patientsCol.updateOne(
      { email: p.email },
      { $setOnInsert: p },
      { upsert: true }
    );
  }

  // Upsert doctors
  for (const d of doctors) {
    await doctorsCol.updateOne(
      { email: d.email },
      { $setOnInsert: d },
      { upsert: true }
    );
  }

  // Reload IDs
  const john = await patientsCol.findOne({ email: 'john.doe@patient.com' });
  const jane = await patientsCol.findOne({ email: 'jane.smith@patient.com' });
  const house = await doctorsCol.findOne({ email: 'dr.house@hospital.com' });
  const grey = await doctorsCol.findOne({ email: 'meredith.grey@hospital.com' });

  // Upsert appointments
  const appointments = [
    {
      patientId: john?._id?.toString(),
      doctorId: house?._id?.toString(),
      appointmentDate: ISODate('2025-11-10T00:00:00Z'),
      appointmentTime: '10:30',
      reason: 'Routine checkup',
      status: 'SCHEDULED'
    },
    {
      patientId: jane?._id?.toString(),
      doctorId: grey?._id?.toString(),
      appointmentDate: ISODate('2025-11-12T00:00:00Z'),
      appointmentTime: '14:00',
      reason: 'Follow-up consultation',
      status: 'SCHEDULED'
    }
  ];

  for (const a of appointments) {
    if (!a.patientId || !a.doctorId) continue;
    await appointmentsCol.updateOne(
      { patientId: a.patientId, doctorId: a.doctorId, appointmentDate: a.appointmentDate, appointmentTime: a.appointmentTime },
      { $setOnInsert: a },
      { upsert: true }
    );
  }

  // Upsert bills
  const bills = [
    {
      patientId: john?._id?.toString(),
      amount: 150.0,
      services: ['Consultation', 'Blood Test'],
      billDate: ISODate('2025-11-06T00:00:00Z'),
      paymentStatus: 'PAID'
    },
    {
      patientId: jane?._id?.toString(),
      amount: 220.0,
      services: ['X-Ray', 'Consultation'],
      billDate: ISODate('2025-11-08T00:00:00Z'),
      paymentStatus: 'PENDING'
    }
  ];

  for (const b of bills) {
    if (!b.patientId) continue;
    await billsCol.updateOne(
      { patientId: b.patientId, billDate: b.billDate, amount: b.amount },
      { $setOnInsert: b },
      { upsert: true }
    );
  }

  print('Seeding complete.');
})();





