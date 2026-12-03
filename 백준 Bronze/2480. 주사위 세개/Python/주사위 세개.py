a, b, c = map(int, input().split())
aray = [a, b, c]
aray.sort()
s = set(aray)

if len(s) == 1:
    result = 10000 + a * 1000
elif len(s) == 2:
    result = 1000 + aray[1] * 100
else:
    result = aray[2] * 100

print(result)