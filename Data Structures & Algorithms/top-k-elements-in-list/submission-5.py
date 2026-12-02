class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
      hash_map = {}

      for num in nums:
        if num not in hash_map:
          hash_map[num] = 0
        hash_map[num] += 1
      
      freq = [[] for i in range(len(nums)+1)]
      for n, cnt in hash_map.items():
        freq[cnt].append(n)
       
      res = []
      for i in range(len(nums), 0, -1):
        for num in freq[i]:
          res.append(num)
          if len(res) == k:
            return res
