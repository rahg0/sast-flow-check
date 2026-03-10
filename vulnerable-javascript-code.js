function someFunction(userInput) {
    eval(userInput);
}

// Simulating user input
const input = process.argv[2];

someFunction(input);