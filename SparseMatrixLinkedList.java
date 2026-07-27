import java.util.Scanner;

class Node {
    int row, col, value;
    Node next;

    Node(int row, int col, int value) {
        this.row = row;
        this.col = col;
        this.value = value;
        this.next = null;
    }
}

public class SparseMatrixLinkedList {

    static Node head = null;

    // Insert non-zero element into linked list
    static void insert(int row, int col, int value) {
        Node newNode = new Node(row, col, value);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newNode;
        }
    }

    // Display sparse matrix as linked list
    static void displaySparse() {
        System.out.println("\nSparse Matrix (Linked List Representation):");
        System.out.println("Row\tCol\tValue");

        Node temp = head;
        while (temp != null) {
            System.out.println(temp.row + "\t" + temp.col + "\t" + temp.value);
            temp = temp.next;
        }
    }

    // Spiral Traversal
    static void spiralTraversal(int[][] matrix, int rows, int cols) {

        int top = 0, bottom = rows - 1;
        int left = 0, right = cols - 1;

        System.out.println("\nSpiral Traversal:");

        while (top <= bottom && left <= right) {

            // Left to Right
            for (int i = left; i <= right; i++)
                System.out.print(matrix[top][i] + " ");
            top++;

            // Top to Bottom
            for (int i = top; i <= bottom; i++)
                System.out.print(matrix[i][right] + " ");
            right--;

            // Right to Left
            if (top <= bottom) {
                for (int i = right; i >= left; i--)
                    System.out.print(matrix[bottom][i] + " ");
                bottom--;
            }

            // Bottom to Top
            if (left <= right) {
                for (int i = bottom; i >= top; i--)
                    System.out.print(matrix[i][left] + " ");
                left++;
            }
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        int[][] matrix = new int[rows][cols];

        System.out.println("Enter matrix elements:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                matrix[i][j] = sc.nextInt();

                if (matrix[i][j] != 0)
                    insert(i, j, matrix[i][j]);
            }
        }

        displaySparse();

        spiralTraversal(matrix, rows, cols);

        sc.close();
    }
}