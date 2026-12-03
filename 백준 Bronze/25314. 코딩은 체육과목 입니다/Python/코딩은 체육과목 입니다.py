N = int(input())

result = "int"
for n in range(N//4):
    result = "long " + result

print(result)