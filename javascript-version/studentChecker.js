const readline = require("readline");

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

rl.question("Enter student name: ", function(studentName) {

    rl.question("Enter number of registered units: ", function(units) {

        units = parseInt(units);

        let status;

        if (units > 7) {
            status = "Overload - Approval Required";
        } else {
            status = "Registration Accepted";
        }

        console.log("\n===== REGISTRATION SUMMARY =====");
        console.log("Student Name:", studentName);
        console.log("Registered Units:", units);
        console.log("Status:", status);

        rl.close();
    });
});
