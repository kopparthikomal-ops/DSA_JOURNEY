class Solution(object):
    def search(self, nums, target):
        l = 0
        u = len(nums) -1
        while(l<=u):
            mid = (l+u)//2
            if nums[mid] == target:
                return mid
            elif nums[mid]<target:
                l = mid+1
            else:
                u = mid-1
        return -1


    
