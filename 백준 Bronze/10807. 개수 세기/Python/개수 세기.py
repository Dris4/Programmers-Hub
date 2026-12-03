from collections import Counter
T = input()

counter = Counter(map(int, input().split()))
key = int(input())

print(counter[key])