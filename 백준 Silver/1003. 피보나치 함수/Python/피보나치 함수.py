T = int(input())

for t in range(T):
    n = int(input())
    if n == 0:
        print(1, 0)
        continue
    elif n == 1:
        print(0, 1)
        continue

    arry = [1,1]
    for i in range(n-2):
        arry = [arry[1], arry[0]+arry[1]]
    
    print(arry[0],arry[1])