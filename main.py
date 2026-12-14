# Задача 2. Поиск подмассива с максимальной суммой
def max_subarray_sum(arr):
    max_sum = current_sum = arr[0]
    for num in arr[1:]:
        current_sum = max(num, current_sum + num)
        max_sum = max(max_sum, current_sum)
    return max_sum

# Задача 3. Поиск всех простых чисел в диапазоне
def find_primes(start, end):
    primes = []
    for num in range(max(2, start), end + 1):
        is_prime = True
        for i in range(2, int(num ** 0.5) + 1):
            if num % i == 0:
                is_prime = False
                break
        if is_prime:
            primes.append(num)
    print(primes)

# Задача 4. Проверка на сбалансированные скобки
def is_balanced(s):
    stack = []
    pairs = {')': '(', ']': '[', '}': '{'}
    for char in s:
        if char in '([{':
            stack.append(char)
        elif char in ')]}':
            if not stack or stack.pop() != pairs[char]:
                return False
    return len(stack) == 0

# Примеры проверки работы функций:
if __name__ == "__main__":
    print("Задача 2:", max_subarray_sum([-2, 1, -3, 4, -1, 2, 1, -5, 4]))  # Вывод: 6
    print("Задача 3:", end=" ")
    find_primes(10, 30)  # Вывод: [11, 13, 17, 19, 23, 29]
    print("Задача 4:", is_balanced("({[]})"))  # Вывод: True
