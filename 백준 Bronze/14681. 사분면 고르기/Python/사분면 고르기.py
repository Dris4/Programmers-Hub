x = int(input())
y = int(input())

caseX = x > 0
caseY = y > 0

if caseX and caseY:
    print(1)
elif (not caseX and not caseY):
    print(3)
elif caseX:
    print(4)
elif caseY:
    print(2)