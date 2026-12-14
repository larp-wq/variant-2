# Блок-схемы алгоритмов (Вариант 2, зачётка 267436)

## Задача 2. Поиск подмассива с максимальной суммой

```mermaid
flowchart TD
    A([Начало]) --> B[/Ввод массива arr/]
    B --> C["max_sum = arr[0], current_sum = arr[0], i = 1"]
    C --> D{"i < len(arr)?"}
    D -- Нет --> H[/Вывод max_sum/]
    H --> I([Конец])
    D -- Да --> E["current_sum = max(arr[i], current_sum + arr[i])"]
    E --> F["max_sum = max(max_sum, current_sum)"]
    F --> G["i = i + 1"]
    G --> D
```

---

## Задача 3. Поиск всех простых чисел в диапазоне

```mermaid
flowchart TD
    A([Начало]) --> B[/Ввод start, end/]
    B --> C["primes = [], num = max(2, start)"]
    C --> D{"num <= end?"}
    D -- Нет --> K[/Вывод primes/]
    K --> L([Конец])
    D -- Да --> E["is_prime = True, i = 2"]
    E --> F{"i <= sqrt(num)?"}
    F -- Нет --> I{"is_prime == True?"}
    F -- Да --> G{"num % i == 0?"}
    G -- Да --> H["is_prime = False"]
    H --> I
    G -- Нет --> F2["i = i + 1"]
    F2 --> F
    I -- Да --> J["Добавить num в primes"]
    I -- Нет --> M["num = num + 1"]
    J --> M
    M --> D
```

---

## Задача 4. Проверка на сбалансированные скобки

```mermaid
flowchart TD
    A([Начало]) --> B[/Ввод строки s/]
    B --> C["stack = [], i = 0"]
    C --> D{"i < len(s)?"}
    D -- Нет --> K{"stack пуст?"}
    K -- Да --> L[/Вывод True/]
    K -- Нет --> M[/Вывод False/]
    L --> N([Конец])
    M --> N
    D -- Да --> E{"s[i] — открывающая скобка?"}
    E -- Да --> F["Поместить s[i] в stack"]
    F --> J["i = i + 1"]
    E -- Нет --> G{"s[i] — закрывающая скобка?"}
    G -- Нет --> J
    G -- Да --> H{"stack пуст или верхний элемент не парный?"}
    H -- Да --> M
    H -- Нет --> I["Удалить верхний элемент из stack"]
    I --> J
    J --> D
```
