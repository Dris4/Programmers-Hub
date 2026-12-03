import sys

T = int(sys.stdin.readline().rstrip())

for t in range(1, T+1):
    a, b = map(int, sys.stdin.readline().rstrip().split())
    print(f"Case #{t}: {a} + {b} = {a+b}")