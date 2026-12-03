H, M = map(int, input().split())

if M - 45 >= 0:
    M -= 45
else:
    if H == 0:
        H = 23
        M1 = 45 - M
        M = 60 - M1
    else:
        H -= 1
        M1 = 45 - M
        M = 60 - M1
        
print(H, M)