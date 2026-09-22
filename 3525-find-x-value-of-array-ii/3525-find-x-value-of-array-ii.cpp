struct Node {
    int prod = 1;
    array<int, 5> cnt{};
};

class SegmentTree {
    int n, k, size;
    vector<Node> tree;

    void pull(int p) {
        const Node &L = tree[p << 1];
        const Node &R = tree[p << 1 | 1];

        tree[p].prod = (L.prod * R.prod) % k;

        for (int x = 0; x < k; ++x)
            tree[p].cnt[x] = L.cnt[x];

        for (int x = 0; x < k; ++x) {
            int rem = (L.prod * x) % k;
            tree[p].cnt[rem] += R.cnt[x];
        }
    }

    void mergeInto(Node &a, const Node &b) {
        int p = a.prod;
        array<int, 5> temp{};

        for (int x = 0; x < k; ++x)
            temp[x] = a.cnt[x];

        for (int x = 0; x < k; ++x) {
            int rem = (p * x) % k;
            temp[rem] += b.cnt[x];
        }

        a.prod = (p * b.prod) % k;
        a.cnt = temp;
    }

    void prependInto(Node &a, const Node &b) {
        int p = b.prod;
        array<int, 5> temp{};

        for (int x = 0; x < k; ++x)
            temp[x] = b.cnt[x];

        for (int x = 0; x < k; ++x) {
            int rem = (p * x) % k;
            temp[rem] += a.cnt[x];
        }

        a.prod = (p * a.prod) % k;
        a.cnt = temp;
    }

public:
    SegmentTree(const vector<int>& nums, int k) : n(nums.size()), k(k) {
        size = 1;
        while (size < n) size <<= 1;

        tree.resize(size << 1);

        for (int i = 0; i < n; ++i) {
            int pos = size + i;
            int r = nums[i] % k;
            tree[pos].prod = r;
            tree[pos].cnt[r] = 1;
        }

        for (int i = size - 1; i; --i)
            pull(i);
    }

    void update(int index, int val) {
        int p = size + index;
        int r = val % k;

        tree[p].prod = r;
        tree[p].cnt.fill(0);
        tree[p].cnt[r] = 1;

        for (p >>= 1; p; p >>= 1)
            pull(p);
    }

    int querySuffix(int start, int x) {
        int l = size + start;
        int r = size + n;

        Node leftRes, rightRes;

        while (l < r) {
            if (l & 1)
                mergeInto(leftRes, tree[l++]);

            if (r & 1)
                prependInto(rightRes, tree[--r]);

            l >>= 1;
            r >>= 1;
        }

        mergeInto(leftRes, rightRes);
        return leftRes.cnt[x];
    }
};

class Solution {
public:
    vector<int> resultArray(vector<int>& nums, int k, vector<vector<int>>& queries) {
        SegmentTree st(nums, k);
        vector<int> ans;
        ans.reserve(queries.size());

        int n = nums.size();

        for (const auto& q : queries) {
            int index = q[0];
            int val = q[1];
            int start = q[2];
            int x = q[3];

            st.update(index, val);
            ans.push_back(st.querySuffix(start, x));
        }

        return ans;
    }
};