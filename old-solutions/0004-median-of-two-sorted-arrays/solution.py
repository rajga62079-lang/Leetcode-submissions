class Solution:
    def findMedianSortedArrays(self, nums1: List[int], nums2: List[int]) -> float:
        import math
        arr=sorted(nums1+nums2)
        l=len(arr)
        if l%2!=0:
            return arr[(len(arr)//2)]
        else:
            return (arr[len(arr)//2]+arr[(len(arr)//2)-1])/2
        
