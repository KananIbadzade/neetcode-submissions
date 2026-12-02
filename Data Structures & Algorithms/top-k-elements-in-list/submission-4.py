class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
      hashMap = {}
      for num in nums:
        hashMap[num] = 1 + hashMap.get(num, 0)

      freq = [[] for _ in range(len(nums) + 1)]
      for key in hashMap.keys():
        freq[hashMap[key]].append(key)

      res = []
      for i in range(len(freq)-1, 0, -1):
        for num in freq[i]:
          res.append(num)
          if len(res) == k:
            return res