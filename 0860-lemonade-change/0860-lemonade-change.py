class Solution:
    def lemonadeChange(self, bills: list[int]) -> bool:
        cash=0
        five=0
        ten=0
        for i in bills:
            if i==5:
                cash+=5
                five+=1
            else:
                if i==10:
                    if five==0:
                        return False
                    else:
                        ten+=1
                        five-=1
                        cash+=5
                else:
                    if five==0 or cash<15:
                        return False
                    elif ten!=0:
                        ten-=1
                        five-=1
                        cash-=15
                    else:
                        five-=3
                        cash-=15
        return True
