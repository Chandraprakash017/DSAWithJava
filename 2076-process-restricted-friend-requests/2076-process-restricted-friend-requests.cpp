#include <vector>
using namespace std;

class DSU {
public:
    vector<int> parent, rank;

    DSU(int n) : parent(n), rank(n, 0) {
        for (int i = 0; i < n; ++i) parent[i] = i;
    }

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    bool unite(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra == rb) return false;
        if (rank[ra] < rank[rb]) swap(ra, rb);
        parent[rb] = ra;
        if (rank[ra] == rank[rb]) ++rank[ra];
        return true;
    }
};

class Solution {
public:
    vector<bool> friendRequests(int n, vector<vector<int>>& restrictions, vector<vector<int>>& requests) {
        DSU dsu(n);
        vector<bool> ans;
        ans.reserve(requests.size());

        for (const auto& req : requests) {
            int pu = dsu.find(req[0]);
            int pv = dsu.find(req[1]);

            if (pu == pv) {
                ans.push_back(true);
                continue;
            }

            bool allowed = true;
            for (const auto& res : restrictions) {
                int px = dsu.find(res[0]);
                int py = dsu.find(res[1]);

                if ((px == pu && py == pv) || (px == pv && py == pu)) {
                    allowed = false;
                    break;
                }
            }

            if (allowed) {
                dsu.unite(pu, pv);
            }
            ans.push_back(allowed);
        }

        return ans;
    }
};