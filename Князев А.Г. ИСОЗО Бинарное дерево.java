public class SimpleBinaryTree {

    // Вложенный класс для узла дерева
    private static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    private Node root; // Корень дерева (изначально null)

    /**
     * Добавляет число в дерево.
     * Использует цикл вместо рекурсии — проще для понимания.
     */
    public void insert(int value) {
        if (root == null) {
            root = new Node(value);
            return;
        }

        Node current = root;
        while (true) {
            if (value < current.value) {
                if (current.left == null) {
                    current.left = new Node(value);
                    break;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new Node(value);
                    break;
                }
                current = current.right;
            }
        }
    }

    /**
     * Проверяет, есть ли число в дереве.
     * Идёт по дереву, сравнивая значения.
     */
    public boolean contains(int value) {
        Node current = root;
        while (current != null) {
            if (value == current.value) {
                return true;
            }
            if (value < current.value) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return false;
    }

    /**
     * Выводит все элементы в порядке возрастания (in‑order).
     * Для этого вызывает рекурсивный вспомогательный метод.
     */
    public void printInOrder() {
        printInOrderRecursive(root);
        System.out.println(); // Перевод строки в конце
    }

    /**
     * Рекурсивно выводит левое поддерево, затем корень, затем правое.
     */
    private void printInOrderRecursive(Node node) {
        if (node == null) return;
        printInOrderRecursive(node.left);
        System.out.print(node.value + " ");
        printInOrderRecursive(node.right);
    }


    // === ДЕМОНСТРАЦИЯ РАБОТЫ (точка входа) ===

    /**
     * Точка входа в программу.
     * Создаёт дерево, добавляет элементы, ищет и выводит.
     */
    public static void main(String[] args) {
        // Создаём дерево
        SimpleBinaryTree tree = new SimpleBinaryTree();

        // Добавляем числа (порядок важен — от него зависит форма дерева)
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);

        // Выводим все элементы по порядку (должно быть: 20 30 40 50 60 70 80)
        System.out.print("Элементы в порядке возрастания: ");
        tree.printInOrder();

        // Проверяем наличие элементов
        System.out.println("Есть ли число 40? " + tree.contains(40)); // true
        System.out.println("Есть ли число 25? " + tree.contains(25)); // false

        // Можно добавить ещё элемент и снова вывести
        tree.insert(25);
        System.out.print("После добавления 25: ");
        tree.printInOrder();
    }
}
