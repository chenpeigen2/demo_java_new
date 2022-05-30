#include <stdio.h>
#include <stdatomic.h>

int main() {
    printf("%ld" ,__STDC_VERSION__);
    printf("%ld" ,ATOMIC_VAR_INIT);

//
    printf("Hello, World!\n");
    return 0;
}
