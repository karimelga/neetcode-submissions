class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
        dupe = False
        temp = 0
        hashtable = {}
        if(len(nums) <= 1):
            return False

        #put values in hashtable
        for i in range(len(nums)):
            if(nums[i] in hashtable):
                dupe = True
                return dupe
            else:
                hashtable[nums[i]] = nums[i]
        return dupe

