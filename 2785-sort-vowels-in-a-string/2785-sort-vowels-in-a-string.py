class Solution:
    def sortVowels(self, s: str) -> str:
        vowels=[]
        for ch in s:
            if ch in "aeiouAEIOU":
                vowels.append(ch)
        vowels.sort()
        resu=[]
        j=0
        for ch in s:
            if ch in "aeiouAEIOU":
                resu.append(vowels[j])
                j+=1
            else:
                resu.append(ch)
        return "".join(resu)