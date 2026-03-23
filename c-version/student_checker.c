#include <stdio.h>

int main() {

    char studentName[100];
    int units;

    printf("Enter student name: ");
    fgets(studentName, sizeof(studentName), stdin);

    printf("Enter number of registered units: ");
    scanf("%d", &units);

    char *status;

    if (units > 7) {
        status = "Overload - Approval Required";
    } else {
        status = "Registration Accepted";
    }

    printf("\n===== REGISTRATION SUMMARY =====\n");
    printf("Student Name: %s", studentName);
    printf("Registered Units: %d\n", units);
    printf("Status: %s\n", status);

    return 0;
}
