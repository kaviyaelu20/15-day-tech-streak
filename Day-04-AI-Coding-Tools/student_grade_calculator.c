#include <stdio.h>
#include <string.h>

int main()
{
    char student_name[50];

    int subject_1, subject_2, subject_3, subject_4, subject_5;

    printf("Enter student name: ");
    fgets(student_name, sizeof(student_name), stdin);

    // Remove the newline character from the name
    student_name[strcspn(student_name, "\n")] = '\0';

    printf("Enter Tamil marks: ");
    scanf("%d", &subject_1);

    printf("Enter English marks: ");
    scanf("%d", &subject_2);

    printf("Enter Mathematics marks: ");
    scanf("%d", &subject_3);

    printf("Enter Science marks: ");
    scanf("%d", &subject_4);

    printf("Enter Social Science marks: ");
    scanf("%d", &subject_5);

    // Validate marks
    if (subject_1 < 0 || subject_1 > 100 ||
        subject_2 < 0 || subject_2 > 100 ||
        subject_3 < 0 || subject_3 > 100 ||
        subject_4 < 0 || subject_4 > 100 ||
        subject_5 < 0 || subject_5 > 100)
    {
        printf("\nInvalid marks! Enter marks between 0 and 100.\n");
        return 0;
    }

    // Calculate total and average
    int total = subject_1 + subject_2 + subject_3 + subject_4 + subject_5;

    float average = (float)total / 5;

    // Display results
    printf("\n----- STUDENT RESULT -----\n");

    printf("Student Name: %s\n", student_name);
    printf("Total Marks: %d/500\n", total);
    printf("Average: %.2f\n", average);

    // Calculate grade
    if (average >= 90)
    {
        printf("Grade: A\n");
    }
    else if (average >= 80)
    {
        printf("Grade: B\n");
    }
    else if (average >= 70)
    {
        printf("Grade: C\n");
    }
    else if (average >= 60)
    {
        printf("Grade: D\n");
    }
    else
    {
        printf("Grade: F\n");
    }

    return 0;
}
