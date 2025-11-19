// Solutions to advanced binary tree problems
// Author: GitHub Copilot

import java.util.*;

public class AdvancedBinaryTreeProblems {
    // TreeNode definition
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int x) { val = x; }
    }

    // 1. Count Nodes Having All Grandchildren
    public static int countNodesWithAllGrandchildren(TreeNode root) {
        if (root == null) return 0;
        int count = 0;
        if (root.left != null && root.right != null) {
            if (root.left.left != null && root.left.right != null &&
                root.right.left != null && root.right.right != null) {
                count = 1;
            }
        }
        return count + countNodesWithAllGrandchildren(root.left) + countNodesWithAllGrandchildren(root.right);
    }

    // 2. Convert Binary Tree to a “Depth-Indexed” Linked Structure (DFS only)
    public static List<LinkedList<TreeNode>> depthIndexedLists(TreeNode root) {
        List<LinkedList<TreeNode>> res = new ArrayList<>();
        dfsDepthIndexed(root, 0, res);
        return res;
    }
    private static void dfsDepthIndexed(TreeNode node, int depth, List<LinkedList<TreeNode>> res) {
        if (node == null) return;
        if (res.size() == depth) res.add(new LinkedList<>());
        res.get(depth).add(node);
        dfsDepthIndexed(node.left, depth + 1, res);
        dfsDepthIndexed(node.right, depth + 1, res);
    }

    // 3. Mirror Subtree Locator
    public static boolean areMirrors(TreeNode a, TreeNode b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return areMirrors(a.left, b.right) && areMirrors(a.right, b.left);
    }

    // 4. Path Sum with Even-Odd Alternation
    public static int countEvenOddPaths(TreeNode root) {
        return dfsEvenOdd(root, 0);
    }
    private static int dfsEvenOdd(TreeNode node, int depth) {
        if (node == null) return 0;
        if ((depth % 2 == 0 && node.val % 2 != 0) || (depth % 2 == 1 && node.val % 2 != 1)) return 0;
        if (node.left == null && node.right == null) return 1;
        return dfsEvenOdd(node.left, depth + 1) + dfsEvenOdd(node.right, depth + 1);
    }

    // 5. Count Good “Zig-Zag” Nodes
    public static int countZigZagGood(TreeNode root) {
        if (root == null) return 0;
        int count = 0;
        if ((root.left == null) != (root.right == null)) {
            TreeNode child = root.left != null ? root.left : root.right;
            if ((child.left == null) != (child.right == null)) count = 1;
        }
        return count + countZigZagGood(root.left) + countZigZagGood(root.right);
    }

    // 6. Maximum Product of Sibling Subtrees
    public static int maxSiblingProduct(TreeNode root) {
        int[] max = new int[1];
        subtreeSizeProduct(root, max);
        return max[0];
    }
    private static int subtreeSizeProduct(TreeNode node, int[] max) {
        if (node == null) return 0;
        int left = subtreeSizeProduct(node.left, max);
        int right = subtreeSizeProduct(node.right, max);
        if (node.left != null && node.right != null) {
            max[0] = Math.max(max[0], left * right);
        }
        return 1 + left + right;
    }

    // 7. Detect “Wandering Node”
    public static int countWanderingNodes(TreeNode root) {
        return countWanderingNodesHelper(root, null);
    }
    private static int countWanderingNodesHelper(TreeNode node, TreeNode parent) {
        if (node == null) return 0;
        int count = 0;
        if (node.right != null) {
            TreeNode pred = node.right;
            while (pred.left != null) pred = pred.left;
            TreeNode succ = node.right;
            while (succ.right != null) succ = succ.right;
            if (isDescendant(node.right, pred) && isDescendant(node.right, succ)) count = 1;
        }
        return count + countWanderingNodesHelper(node.left, node) + countWanderingNodesHelper(node.right, node);
    }
    private static boolean isDescendant(TreeNode root, TreeNode target) {
        if (root == null) return false;
        if (root == target) return true;
        return isDescendant(root.left, target) || isDescendant(root.right, target);
    }

    // 8. Normalize a Binary Tree (swap values only)
    public static int normalizeTree(TreeNode root) {
        int[] swaps = new int[1];
        normalizeHelper(root, swaps);
        return swaps[0];
    }
    private static void normalizeHelper(TreeNode node, int[] swaps) {
        if (node == null) return;
        if (node.left != null && node.left.val > node.val) {
            int t = node.left.val; node.left.val = node.val; node.val = t; swaps[0]++;
        }
        if (node.right != null && node.right.val <= node.val) {
            int t = node.right.val; node.right.val = node.val; node.val = t; swaps[0]++;
        }
        normalizeHelper(node.left, swaps);
        normalizeHelper(node.right, swaps);
    }

    // 9. Find Largest Subtree That is k-Balanced
    public static int largestKBalanced(TreeNode root, int k) {
        int[] max = new int[1];
        kBalancedHelper(root, k, max);
        return max[0];
    }
    private static int[] kBalancedHelper(TreeNode node, int k, int[] max) {
        if (node == null) return new int[]{0, 0}; // {height, size}
        int[] l = kBalancedHelper(node.left, k, max);
        int[] r = kBalancedHelper(node.right, k, max);
        int h = 1 + Math.max(l[0], r[0]);
        int sz = 1 + l[1] + r[1];
        if (Math.abs(l[0] - r[0]) <= k) max[0] = Math.max(max[0], sz);
        return new int[]{h, sz};
    }

    // 10. Binary Tree “Node Influence Score”
    public static TreeNode maxInfluenceNode(TreeNode root) {
        double[] max = new double[]{Double.NEGATIVE_INFINITY};
        TreeNode[] res = new TreeNode[1];
        influenceHelper(root, max, res);
        return res[0];
    }
    private static int[] influenceHelper(TreeNode node, double[] max, TreeNode[] res) {
        if (node == null) return new int[]{0, 0}; // {sum, height}
        int[] l = influenceHelper(node.left, max, res);
        int[] r = influenceHelper(node.right, max, res);
        int sum = node.val + l[0] + r[0];
        int h = 1 + Math.max(l[1], r[1]);
        double inf = h == 0 ? 0 : (double)sum / h;
        if (inf > max[0]) { max[0] = inf; res[0] = node; }
        return new int[]{sum, h};
    }

    // 11. Count Equivalent Structure Groups
    public static int countStructureGroups(List<TreeNode> roots) {
        Set<String> shapes = new HashSet<>();
        for (TreeNode r : roots) shapes.add(structureSignature(r));
        return shapes.size();
    }
    private static String structureSignature(TreeNode node) {
        if (node == null) return "#";
        return "(" + structureSignature(node.left) + "," + structureSignature(node.right) + ")";
    }

    // 12. Maximum Variance Path
    public static int minVariancePath(TreeNode root) {
        int[] minVar = new int[]{Integer.MAX_VALUE};
        dfsVariance(root, Integer.MAX_VALUE, Integer.MIN_VALUE, minVar);
        return minVar[0];
    }
    private static void dfsVariance(TreeNode node, int min, int max, int[] minVar) {
        if (node == null) return;
        min = Math.min(min, node.val);
        max = Math.max(max, node.val);
        if (node.left == null && node.right == null) {
            minVar[0] = Math.min(minVar[0], max - min);
        }
        dfsVariance(node.left, min, max, minVar);
        dfsVariance(node.right, min, max, minVar);
    }

    // 13. Multi-Root Mergeability Check
    public static boolean canMerge(TreeNode a, TreeNode b, TreeNode c) {
        return canMergeHelper(a, b, c);
    }
    private static boolean canMergeHelper(TreeNode a, TreeNode b, TreeNode c) {
        if (c == null) return a == null && b == null;
        boolean left = canMergeHelper(a != null ? a.left : null, b != null ? b.left : null, c.left);
        boolean right = canMergeHelper(a != null ? a.right : null, b != null ? b.right : null, c.right);
        return left && right;
    }

    // 14. Tree “Compression Score”
    public static int compressionScore(TreeNode root) {
        if (root == null) return 0;
        int left = root.left != null ? root.left.val : 0;
        int right = root.right != null ? root.right.val : 0;
        int score = (root.left != null && root.right != null && root.val == left + right) ? 1 : 0;
        return score + compressionScore(root.left) + compressionScore(root.right);
    }

    // 15. Lowest Common Ancestor With Value Constraint
    public static TreeNode lcaWithConstraint(TreeNode root, TreeNode u, TreeNode v, int L, int R) {
        if (root == null || root.val < L || root.val > R) return null;
        if (root == u || root == v) return root;
        TreeNode left = lcaWithConstraint(root.left, u, v, L, R);
        TreeNode right = lcaWithConstraint(root.right, u, v, L, R);
        if (left != null && right != null) return root;
        return left != null ? left : right;
    }

    // 16. Tree Rotation Solver (AVL-like)
    public static int minRotationsToFull(TreeNode root) {
        int[] rot = new int[1];
        rotationsHelper(root, rot);
        return rot[0];
    }
    private static int rotationsHelper(TreeNode node, int[] rot) {
        if (node == null) return 0;
        int l = rotationsHelper(node.left, rot);
        int r = rotationsHelper(node.right, rot);
        if ((node.left == null) != (node.right == null)) rot[0]++;
        return 1 + Math.max(l, r);
    }

    // 17. Root-to-Leaf “Segmented Sum”
    public static int maxSegmentedSum(TreeNode root, int k) {
        int[] max = new int[]{Integer.MIN_VALUE};
        dfsSegmentedSum(root, k, new ArrayList<>(), max);
        return max[0];
    }
    private static void dfsSegmentedSum(TreeNode node, int k, List<Integer> path, int[] max) {
        if (node == null) return;
        path.add(node.val);
        if (node.left == null && node.right == null) {
            int sum = 0;
            for (int i = 0; i < path.size(); i += k) {
                int seg = 0;
                for (int j = i; j < Math.min(i + k, path.size()); ++j) seg += path.get(j);
                sum += seg;
            }
            max[0] = Math.max(max[0], sum);
        }
        dfsSegmentedSum(node.left, k, path, max);
        dfsSegmentedSum(node.right, k, path, max);
        path.remove(path.size() - 1);
    }

    // 18. Find the “Most Symmetric” Node
    public static TreeNode mostSymmetricNode(TreeNode root) {
        int[] max = new int[]{0};
        TreeNode[] res = new TreeNode[1];
        symmetryHelper(root, max, res);
        return res[0];
    }
    private static int symmetryHelper(TreeNode node, int[] max, TreeNode[] res) {
        if (node == null) return 0;
        int size = mirrorSize(node.left, node.right);
        if (size > max[0]) { max[0] = size; res[0] = node; }
        symmetryHelper(node.left, max, res);
        symmetryHelper(node.right, max, res);
        return size;
    }
    private static int mirrorSize(TreeNode a, TreeNode b) {
        if (a == null && b == null) return 0;
        if (a == null || b == null) return 0;
        return 1 + mirrorSize(a.left, b.right) + mirrorSize(a.right, b.left);
    }

    // 19. Count Subtrees That Are “Palindrome Trees”
    public static int countPalindromeSubtrees(TreeNode root) {
        int[] count = new int[1];
        palindromeHelper(root, count);
        return count[0];
    }
    private static List<Integer> palindromeHelper(TreeNode node, int[] count) {
        List<Integer> inorder = new ArrayList<>();
        if (node == null) return inorder;
        List<Integer> left = palindromeHelper(node.left, count);
        inorder.addAll(left);
        inorder.add(node.val);
        List<Integer> right = palindromeHelper(node.right, count);
        inorder.addAll(right);
        if (isPalindrome(inorder)) count[0]++;
        return inorder;
    }
    private static boolean isPalindrome(List<Integer> list) {
        int l = 0, r = list.size() - 1;
        while (l < r) if (!list.get(l++).equals(list.get(r--))) return false;
        return true;
    }

    // 20. Tree Depth Jump Queries
    // Preprocess: O(n), Query: O(log n), no parent pointers
    static class JumpInfo {
        TreeNode node;
        List<TreeNode> up;
        JumpInfo(TreeNode n, int maxDepth) {
            node = n;
            up = new ArrayList<>(Collections.nCopies(maxDepth + 1, null));
        }
    }
    public static Map<TreeNode, JumpInfo> preprocessJump(TreeNode root) {
        Map<TreeNode, JumpInfo> map = new HashMap<>();
        dfsJump(root, null, 0, map);
        return map;
    }
    private static void dfsJump(TreeNode node, TreeNode parent, int depth, Map<TreeNode, JumpInfo> map) {
        if (node == null) return;
        int maxDepth = 20; // supports up to 2^20 jumps
        JumpInfo info = new JumpInfo(node, maxDepth);
        info.up.set(0, parent);
        for (int i = 1; i <= maxDepth; ++i) {
            TreeNode prev = info.up.get(i - 1);
            info.up.set(i, prev == null ? null : map.get(prev).up.get(i - 1));
        }
        map.put(node, info);
        dfsJump(node.left, node, depth + 1, map);
        dfsJump(node.right, node, depth + 1, map);
    }
    public static TreeNode jump(TreeNode u, int k, Map<TreeNode, JumpInfo> map) {
        JumpInfo info = map.get(u);
        for (int i = 0; i < 21 && u != null; ++i) {
            if (((k >> i) & 1) != 0) u = info.up.get(i);
        }
        return u;
    }
}
