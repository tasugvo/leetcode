from typing import List
from collections import Counter

class Solution:
    def majorityElement(self, nums: List[int]) -> int:
        counts = Counter(nums)
        elemento_majoritario, _ = counts.most_common(1)[0]
        return elemento_majoritario