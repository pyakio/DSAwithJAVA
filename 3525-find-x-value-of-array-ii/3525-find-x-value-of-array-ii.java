class Node {
    int l;
    int r;
    int[] count = new int[5];
    int prod = 1;

    Node() {
    }

    Node(int l, int r) {
        this.l = l;
        this.r = r;
    }
}

class SegmentTree {
    public int n;
    public int k;
    public Node[] segTree;

    SegmentTree(int[] nums, int k) {
        this.k = k;
        this.n = nums.length;

        segTree = new Node[4 * n];

        build(1, 0, n - 1, nums);
    }

    void build(int i, int l, int r, int[] nums) {
        segTree[i] = new Node(l, r);

        if (l == r) {
            leafNode(i, nums[l]);
            return;
        }

        int mid = l + (r - l) / 2;

        build(2 * i, l, mid, nums);
        build(2 * i + 1, mid + 1, r, nums);

        pushUp(i);
    }

    void leafNode(int i, int val) {
        for (int x = 0; x < 5; x++) {
            segTree[i].count[x] = 0;
        }

        int r = val % k;

        segTree[i].prod = r;
        segTree[i].count[r] = 1;
    }

    Node mergeNodes(Node left, Node right) {
        Node result = new Node();

        result.prod = (left.prod * right.prod) % k;

        for (int x = 0; x < k; x++) {
            result.count[x] = left.count[x];
        }

        for (int x = 0; x < k; x++) {
            int remainder = (left.prod * x) % k;
            result.count[remainder] += right.count[x];
        }

        return result;
    }

    void pushUp(int i) {
        Node result = mergeNodes(segTree[2 * i], segTree[2 * i + 1]);

        segTree[i].prod = result.prod;

        for (int x = 0; x < 5; x++) {
            segTree[i].count[x] = result.count[x];
        }
    }

    void update(int index, int val) {
        update(1, 0, n - 1, index, val);
    }

    void update(int i, int l, int r, int index, int val) {
        if (l == r) {
            leafNode(i, val);
            return;
        }

        int mid = l + (r - l) / 2;

        if (index <= mid) {
            update(2 * i, l, mid, index, val);
        } else {
            update(2 * i + 1, mid + 1, r, index, val);
        }

        pushUp(i);
    }

    Node query(int start, int end) {
        return query(1, start, end);
    }

    Node query(int i, int ql, int qr) {
        int l = segTree[i].l;
        int r = segTree[i].r;

        if (ql <= l && r <= qr) {
            return segTree[i];
        }

        int mid = l + (r - l) / 2;

        if (qr <= mid) {
            return query(2 * i, ql, qr);
        }

        if (ql > mid) {
            return query(2 * i + 1, ql, qr);
        }

        Node left = query(2 * i, ql, qr);
        Node right = query(2 * i + 1, ql, qr);

        return mergeNodes(left, right);
    }
}

class Solution {
    public int[] resultArray(int[] nums, int k, int[][] queries) {
        int n = nums.length;

        SegmentTree segTree = new SegmentTree(nums, k);

        int[] result = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int index = queries[i][0];
            int val = queries[i][1];
            int start = queries[i][2];
            int x = queries[i][3];

            segTree.update(index, val);

            Node resultNode = segTree.query(start, n - 1);

            result[i] = resultNode.count[x];
        }

        return result;
    }
}