H, M = map(int, input().split())
T = int(input())

Th, Tm =  T//60, T % 60

#calculate Minute
if M + Tm >= 60:
    Th += 1
    M = M + Tm - 60
else:
    M += Tm

#calculate Hour
if H + Th >= 24:
    H = H + Th - 24
else:
    H += Th

print(H, M)