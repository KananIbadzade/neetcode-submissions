class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        product = 1
        zero_case_prod =1
        zero_count = 0

        for num in nums:
            if num == 0:
                product *= num
                zero_count += 1
            else:
                product *= num
                zero_case_prod *= num

        for i in range(len(nums)):
            if nums[i] == 0 and zero_count < 2:
                nums[i] = zero_case_prod
                continue
            elif nums[i] == 0 and zero_count >= 2:
                nums[i] = 0
            else:
                nums[i] = int(product / nums[i])
        
        return nums