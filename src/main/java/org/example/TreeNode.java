package org.example;

public class TreeNode<T> {
        private T value;
        private TreeNode<T> left;
        private TreeNode<T> right;

        TreeNode(T value) {
            this.value = value;
            this.left = null;
            this.right = null;
        }
        public T getData() {
            return value;
        }
        public void setData(T value) {
            this.value = value;
        }
        public TreeNode getLeft() {         return left;     }

        public void setLeft(TreeNode left) {         this.left = left;     }

        public TreeNode getRight() {         return right;     }

        public void setRight(TreeNode right) {         this.right = right;     }



}
