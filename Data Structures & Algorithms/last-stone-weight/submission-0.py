class Solution:
    def lastStoneWeight(self, stones: List[int]) -> int:
        n = len(stones)
        if n==1:
            return stones[0]
        
        heap = []
        
        for stone in stones:
            heapq.heappush(heap,-stone)
        
        while len(heap) >1:
            x= -heapq.heappop(heap)
            y =-heapq.heappop(heap)

            if x != y:
                heapq.heappush(heap,-abs(x-y))
        
        return 0 if not heap else -heapq.heappop(heap)
