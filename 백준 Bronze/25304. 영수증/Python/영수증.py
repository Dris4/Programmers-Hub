price = int(input())
N = int(input())
result = 0
for n in range(N):
    a, b = map(int, input().split())
    result += a*b
print("Yes" if price == result else "No")
