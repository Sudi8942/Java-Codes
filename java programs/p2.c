#include <stdio.h>
#include <unistd.h>
#include <sys/types.h>

int main() {
    pid_t child1_pid, child2_pid;

    // Create the first child process
    child1_pid =fork();

    // Check for errors
    if (child1_pid < 0) {
        // Fork failed
        perror("fork");
        return 1;
    } else if (child1_pid == 0) {
        // Child process 1
        printf("Child 1 PID: %d\n", getpid());
        // Child process 1 should do its work here
        return 0;
    } else {
        // Parent process
        // Create the second child process
        child2_pid = fork();

        // Check for errors
        if (child2_pid < 0) {
            // Fork failed
            perror("fork");
            return 1;
        } else if (child2_pid == 0) {
            // Child process 2
            printf("Child 2 PID: %d\n", getpid());
            // Child process 2 should do its work here
            return 0;
        } else {
            // Parent process
            printf("Parent PID: %d\n", getpid());
            // Parent process should do its work here
            // Optionally, you can wait for both child processes to finish
            // using waitpid() or wait() if needed
            return 0;
        }
    }
}