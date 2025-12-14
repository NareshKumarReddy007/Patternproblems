no of lines - no of rows (outer loop)
identify for every row - how many columns are there - types of element

*
**
***
for(int i=1;i<=n;i++){
    for(int j=1;j<=i;j++){
        System.out.print("*");
    }
    System.out.println();
}

***
***
***
for(int i=1;i<=n;i++){
    for(int j=1;j<=n;j++){
        System.out.print("*");
    }
    System.out.println();
}

***
**
*
for(int i=n;i>=1;i--){
    for(int j=n;j>=i;j--){
        System.out.print("*");
    }
    System.out.println();
}

for(int i=1;i<=n;i++){
    for(int j=1;j<=n-i+1;j++){
        System.out.print("*");
    }
    System.out.println();
}

1
12
123
for(int i=1;i<=n;i++){
    for(int j=1;j<=i;j++){
        System.out.print(j);
    }
    System.out.println();
}

1*
2**
3***
4**
5*
2n-row - *
2n-1 rows
for(int i=1;i<=2*n-1;i++){
    int j = i>n ? 2*n-i:i;
    for(int k=1;k<=j;k++){
        System.out.print("*");
    }
    System.out.println();
}

1   *
2  **
3 ***
4  **
5   *
for(int i=1;i<=2*n-1;i++){
    int j = i>n ? 2*n-i:i;
    int spaces=n-j;
    for(int k=1;k<=spaces;k++){
        System.out.print(" ";)
    }
    for(int l=1;l<=j;l++){
        System.out.print("*");
    }
    System.out.println();
}

   *
  * *
*  *  *
  * *
   *
for(int i=1;i<=2*n-1;i++){
    int j = i>n ? 2*n-i:i;
    int spaces=n-j;
    for(int k=1;k<=spaces;k++){
        System.out.print(" ");
    }
    for(int l=1;l<=j;l++){
        System.out.print("* ");
    }
    System.out.println();
}

1   1
2  212
3 32123
for(int i=1;i<=n;i++){
    for(int k=1;k<=n-i;k++){//spaces=n-i
        System.out.print(" ");
    }
    for(int j=i;j>=1;j--){
        System.out.print(j);//21
    }
    for(int j=2;j<=i;j++){
        System.out.print(j);//2
    }
    System.out.println();
}

1   1
2  212
3 32123
4  212
5   1
for(int i=1;i<=2*n-1;i++){
    int l=i>n ? 2*n-i:i;
    for(int k=1;k<=n-l;k++){
        System.out.print(" ");
    }
    for(int j=l;j>=1;j--){
        System.out.print(j);
    }
    for(int j=2;j<=l;j++){
        System.out.print(j);
    }
    System.out.println();
}

    *
   ***
  *****
 *******
*********
for(int i=1;i<=n;i++){
    for(int k=1;k<=n-i;k++){
        System.out.print(" ");
    }
    for(int j=1;j<=2*i-1;j++){
        System.out.print("*");
    }
    System.out.println();
}
