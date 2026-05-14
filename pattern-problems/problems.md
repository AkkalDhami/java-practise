# Star Pattern Problems

### 1. Solid Star Square

#### Output:

```
 * * * * *
 * * * * *
 * * * * *
 * * * * *
 * * * * *
```

#### Code:

```java
int n = 5;

for (int r = 1; r <= n; r++) {
    for (int c = 1; c <= n; c++) {
        System.err.print(" * ");
    }
    System.err.println();
}
```

### 2. Solid Star Rectangle

#### Output:

```
 * * * * *
 * * * * *
 * * * * *
```

#### Code:

```java
int n = 3;

for (int r = 1; r <= n; r++) {
    for (int c = 1; c <= 5; c++) {
        System.err.print(" * ");
    }
    System.err.println();
}
```

### 3. Solid Right Angled Traingle

#### Output:

```
 * 
 *  * 
 *  *  * 
 *  *  *  * 
 *  *  *  *  * 
```

#### Code:

```java
int n = 5;

for (int r = 1; r <= n; r++) {
    for (int c = 1; c <= r; c++) {
        System.err.print(" * ");
    }
    System.err.println();
}
```

### 4. Solid Rhombus

#### Output:

```
         *  *  *  *  * 
       *  *  *  *  * 
     *  *  *  *  * 
   *  *  *  *  * 
 *  *  *  *  * 
```

#### Code:

```java
int n = 5;

for (int r = 1; r <= n; r++) {

    for (int c = 1; c <= n - r; c++) {
        System.err.print("  ");
    }

    for (int c = 1; c <= 5; c++) {
        System.err.print(" * ");
    }
    
    System.err.println();
}
```


### 5. Solid Inverted Right Angled Traingle

#### Output:

```
*  *  *  *  * 
*  *  *  * 
*  *  * 
*  * 
* 
```

#### Code:

```java
int n = 5;

for (int r = 1; r <= n; r++) {
    for (int c = 1; c <= n - r + 1; c++) {
        System.err.print(" * ");
    }
    System.err.println();
}
```