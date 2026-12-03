T = int(input())
star = '*'

for t in range(1, T+1):
    formatted = " "*(T - t) + star
    print(formatted)
    star += '*'