function someFunction(code) {
    eval(code);
}

// constant string, not user input
const safeCode = "console.log('Hello World')";

someFunction(safeCode);