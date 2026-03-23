student_name = input("Enter student name: ")
units = int(input("Enter number of registered units: "))

if units > 7:
    status = "Overload - Approval Required"
else:
    status = "Registration Accepted"

print("\n===== REGISTRATION SUMMARY =====")
print(f"Student Name: {student_name}")
print(f"Registered Units: {units}")
print(f"Status: {status}")
