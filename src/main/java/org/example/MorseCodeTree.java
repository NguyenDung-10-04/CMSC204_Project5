package org.example;

import java.util.ArrayList;

/**
 * MorseCodeTree implements LinkedConverterTreeInterface<String>.
 * It stores English letters in a binary tree where '.' means go left,
 * '-' means go right.
 */
public class MorseCodeTree implements LinkedConverterTreeInterface<String> {

    /** Root of the Morse code tree */
    private TreeNode<String> root;

    /** Constructor – initializes the tree and builds it */
    public MorseCodeTree() {
        root = new TreeNode<>("");
        buildTree();
    }

    @Override
    public TreeNode<String> getRoot() {
        // TODO: return root
        return root;
    }

    @Override
    public void setRoot(TreeNode<String> newNode) {
        // TODO: this.root = newNode;
        this.root = newNode;
    }

    @Override
    public void insert(String code, String result) {
        addNode(root, code, result);
    }

    /*
    1. If the code has only ONE character:
    a. If the character is '.' (dot) → create/store the letter in the LEFT child of the current root
    b. If the character is '-' (dash) → create/store the letter in the RIGHT child of the current root
    c. Return (done)
    2. If the code has MORE than one character:
    a. If the first character is '.' (dot) → new root = left child of current root
    b. If the first character is '-' (dash) → new root = right child of current root
    c. new code = the remaining characters (code.substring(1))
    d. RECURSIVELY call: addNode(new root, new code, letter)
    ---
    1. Nếu mã Morse chỉ còn 1 ký tự:
    a. Nếu là '.' → đặt chữ cái vào con TRÁI của nút hiện tại
    b. Nếu là '-' → đặt chữ cái vào con PHẢI của nút hiện tại
    c. Dừng (return)

    2. Nếu mã Morse còn nhiều hơn 1 ký tự:
    a. Nếu ký tự đầu là '.' → chuyển sang nút con TRÁI làm gốc mới
    b. Nếu ký tự đầu là '-' → chuyển sang nút con PHẢI làm gốc mới
    c. Cập nhật mã mới = phần còn lại (bỏ ký tự đầu)
    d. Gọi ĐỆ QUY: addNode(nút mới, mã mới, chữ cái)
    ---
    +code:	Chuỗi mã Morse (ví dụ: ".-", "--.-") cho biết đường đi từ root hiện tại đến vị trí cần chèn letter.
    Trong mỗi lần đệ quy, code bị cắt đi ký tự đầu tiên (code.substring(1)).
    +root	Nút hiện tại trong cây con mà bạn đang xử lý trong lần gọi đệ quy này. Nó có thể là nút gốc (root của cả cây) hoặc
    bất kỳ nút con nào (trái/phải) ở các lần gọi đệ quy sau.
    +letter	Chữ cái (ví dụ: "a", "b") sẽ được gán vào nút lá khi code rỗng (tức là đã đi hết đường đi của mã Morse).
    ----
    Ví dụ thực tế: insert("..-", "u")
    Gọi đầu tiên: addNode(root_toàn_cây, "..-", "u")
   Level 0: root  ""
   Level 1:   ""

    Lần 1 (đầu vào):
    code = "..-" (3 ký tự)
    root = gốc cây (level 0, data = "")
    letter = "u"
    → code.length() > 1 → không gán letter
    → Ký tự đầu '.' → đi trái
    → Tạo left nếu chưa có: root.setLeft(new TreeNode<>(""))
    → Gọi đệ quy: addNode(root.getLeft(), ".-", "u")

    Lần 2:
    code = ".-" (2 ký tự) → không phải "toàn bộ cây"
    root = nút trái của gốc (level 1)
    letter = "u"
    → Ký tự đầu '.' → đi trái
    → Tạo left nếu chưa có
    → Gọi đệ quy: addNode(root.getLeft(), "-", "u")

    Lần 3:
    code = "-" (1 ký tự) → bây giờ mới là 1 ký tự
    root = nút trái của nút level 1 (level 2)
    letter = "u"
    → code.length() == 1 và '-' → gán vào con PHẢI
    → root.setRight(new TreeNode<>("u"))
    → Return (xong)
    Cây sau khi chèn "..-" → "u":
    "" (root, level 0)
      /
     "" (level 1)   ← root ở lần 2
    /
   "" (level 2)     ← root ở lần 3
    \
     "u" (leaf)

     "..-" -> String -> '.' -> char || ".-" -> String

     */
//    @Override
//    public void addNode(TreeNode<String> root, String code, String letter) {
//        if (code.length() == 1) {
//            // Chỉ gán khi còn 1 ký tự → đây là lá
//            if (code.charAt(0) == '.') {
//                root.setLeft(new TreeNode<>(letter));
//            } else {
//                root.setRight(new TreeNode<>(letter));
//            }
//        } else {
//            char first = code.charAt(0);
//            String remaining = code.substring(1);
//
//            if (first == '.') {
//                if (root.getLeft() == null) {
//                    root.setLeft(new TreeNode<>("")); // nút trung gian
//                }
//                addNode(root.getLeft(), remaining, letter);
//            } else {
//                if (root.getRight() == null) {
//                    root.setRight(new TreeNode<>("")); // nút trung gian
//                }
//                addNode(root.getRight(), remaining, letter);
//            }
//        }
//    }

    public void addNode(TreeNode<String> root, String code, String letter) {
        if (root == null) return;                  // phòng thủ
        if (code == null) code = "";
        // Base case: đã đi hết mã → gán letter cho node hiện tại
        if (code.isEmpty()) {
            root.setData(letter);
            return;
        }
        char first = code.charAt(0);
        String remaining = code.substring(1);
        if (first == '.') {
            if (root.getLeft() == null) {
                root.setLeft(new TreeNode<>("")); // nút trung gian
            }
            addNode(root.getLeft(), remaining, letter);
        } else if (first == '-') { // explicit là '-' (Morse)
            if (root.getRight() == null) {
                root.setRight(new TreeNode<>("")); // nút trung gian
            }
            addNode(root.getRight(), remaining, letter);
        } else {
            throw new IllegalArgumentException("Invalid morse char: " + first);
        }
    }

    @Override
    public String fetch(String code) {
        return fetchNode(root, code);
    }

    /*
    This is the recursive method that fetches the data of the TreeNode that corresponds with the code.
    - A '.' (dot)  means traverse to the LEFT child
    - A '-' (dash) means traverse to the RIGHT child
    Example:
    The code "..-" would fetch the data of the TreeNode stored as:
        of the LEFT child
        of the LEFT child
        of the RIGHT child
     */
    @Override
    public String fetchNode(TreeNode<String> node, String code) {
        if (node == null) return "";
        if (code.isEmpty()) {
            String data = node.getData();
            return (data != null) ? data : "";
        }
        char first = code.charAt(0);
        String remaining = code.substring(1);

        if (first == '.') {
            return fetchNode(node.getLeft(), remaining);
        } else {
            return fetchNode(node.getRight(), remaining);
        }
    }

    @Override
    public LinkedConverterTreeInterface<String> delete(String data)
            throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Delete is not supported");
    }

    @Override
    public LinkedConverterTreeInterface<String> update()
            throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Update is not supported");
    }

    @Override
    public void buildTree() {
        insert(".-",   "a"); insert("-...", "b"); insert("-.-.", "c"); insert("-..",  "d");
        insert(".",    "e"); insert("..-.", "f"); insert("--.",  "g"); insert("....", "h");
        insert("..",   "i"); insert(".---", "j"); insert("-.-",  "k"); insert(".-..", "l");
        insert("--",   "m"); insert("-.",   "n"); insert("---",  "o"); insert(".--.", "p");
        insert("--.-", "q"); insert(".-.",  "r"); insert("...",  "s"); insert("-",    "t");
        insert("..-",  "u"); insert("...-", "v"); insert(".--",  "w"); insert("-..-", "x");
        insert("-.--", "y"); insert("--..", "z");
    }

    @Override
    public ArrayList<String> toArrayList() {
        ArrayList<String> list = new ArrayList<>();
        LNRoutputTraversal(root, list);
        return list;
    }

//    static void preorder(TreeNode.Node root) {
//        if (root == null) return;
//        System.out.print(root.value + " "); // in
//        preorder(root.left); // di trai
//        preorder(root.right); // di phai
//    }
//
//    static void inorder(TreeNode.Node root) {
//        if (root == null) return;
//        inorder(root.left); // di trai
//        System.out.print(root.value + " "); // in
//        inorder(root.right); // di phai
//    }
//
//    static void postorder(TreeNode.Node root) {
//        if (root == null) return;
//        postorder(root.left); // di trai
//        postorder(root.right); // di phai
//        System.out.print(root.value + " "); // in
//    }
//
//    static int countNodes(TreeNode.Node root) {
//        if (root == null) return 0;
//        // count++ -> trai -> phai
//        int leftCount = countNodes(root.left); // 1 ->
//        int rightCount = countNodes(root.right);
//        return 1 + leftCount + rightCount;
//    }
//
//    static boolean searchValue(TreeNode.Node root, int value) {
//        if (root == null) return false;
//        if (root.value == value) return true;
//        if (searchValue(root.left, value)) return true;
//        if (searchValue(root.right, value)) return true; // phai
//        // check -> di trai -> di phai
//        return false;
//    }
//
//    // https://docs.google.com/spreadsheets/d/18Sy8ollKbTTeHBK0WkCuFMiSMTij1QZIR-y7_h5kOMU/edit?gid=0#gid=0
//    static void deleteNote(TreeNode.Node root) {
//        if (root == null) return;
//        deleteNote(root.left); // trai
//        deleteNote(root.right); // phai
//        root.left = null; // xoa
//        root.right = null;
//    }
//
//    static int height(TreeNode.Node root) {
//        if (root == null) return 0;
//        return 1 + Math.max(height(root.left), height(root.right));
//    }
//
//    static TreeNode.Node insert(TreeNode.Node root, int value) {
//        if (root == null) return new TreeNode.Node(value);
//        if (value < root.value) root.left = insert(root.left, value); // 30
//        if (value > root.value) root.right = insert(root.right, value); // 70
//        // 70 > 50 -> chen vao ben phai
//        // root.right = null -> thay doi gia tri (70)
//        // insert(null,70)
//        // new Node(70);
//        return root;
//    }
    @Override
    public void LNRoutputTraversal(TreeNode<String> root, ArrayList<String> list) {
        if (root == null) return;
        LNRoutputTraversal(root.getLeft(), list);
        list.add(root.getData());
        LNRoutputTraversal(root.getRight(), list);
    }
}