class Solution {
public:
/*
7,1,7,2,2,4




*/
    int largestRectangleArea(vector<int>& heights) {
        // {val, index}
        vector<pair<int,int>> stk;
        stk.push_back({heights[0], 0});
        int best = 0; // 

        // stk = {{1,0},{2,2},{4,5}}

        for (int i = 1; i < heights.size(); i++) {
            // 7,1,7,2,2,4 , i = 1
            int minIdx = i;
            while (!stk.empty() && heights[i] <= stk.back().first) {
                minIdx = min(minIdx, stk.back().second);
                best = max(best, (i - minIdx) * stk.back().first);
                stk.pop_back();
            }
            stk.push_back({heights[i], minIdx});

            if ( heights[i] > stk.back().first ) {
                stk.push_back({heights[i], i});
            }

            best = max(best, stk.back().first * (i - stk.back().second + 1));
        }

        for (int i = 0; i < stk.size(); i++) {
            cout << stk[i].first << ' ' << stk[i].second << '\n';
        }

        while (!stk.empty()) {
            auto p = stk.back();
            stk.pop_back();
            int val = p.first;
            int idx = p.second;

            best = max(best, val * ((int) heights.size() - idx));
            
        }
        return best;
        // {{1,0},{5,2},{2,3}}
        // best = 6
        // 2,1,5,6,2,3

    }
};
