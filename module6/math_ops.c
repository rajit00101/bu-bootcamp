#include <stdio.h>

void print_math(int a, int b) {
    long long sum = (long long)a + b;
    long long product = (long long)a * b;

    printf("Sum: %lld\n", sum);
    printf("Product: %lld\n", product);
}

int main(void) {
    int first;
    int second;

    printf("Enter first number: ");
    if (scanf("%d", &first) != 1) {
        fprintf(stderr, "Enter a valid integer.\n");
        return 1;
    }

    printf("Enter second number: ");
    if (scanf("%d", &second) != 1) {
        fprintf(stderr, "Enter a valid integer.\n");
        return 1;
    }

    print_math(first, second);
    return 0;
}
