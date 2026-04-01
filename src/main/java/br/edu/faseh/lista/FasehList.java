package br.edu.faseh.lista;

public class FasehList<T> {
    private Node<T> firstNode;
    private int totalElements;


    public void insertAtBeginning(T value) {
        Node<T> newNode = new Node<>(value);
        newNode.setNext(firstNode);
        firstNode = newNode;
        totalElements++;
    }


    public Node<T> removeAtBeginning() {
        if (firstNode == null) {
            return null;
        }

        Node<T> aux = firstNode;
        firstNode = firstNode.getNext();
        totalElements--;
        return aux;
    }

    public void insertAtEnd(T value) {
        Node<T> newNode = new Node<>(value);

        if (this.totalElements == 0) {
            this.firstNode = newNode;
        } else {
            Node<T> current = firstNode;

            while (current.getNext() != null) {
                current = current.getNext();
            }

            current.setNext(newNode);
        }

        totalElements++;
    }


    public boolean contains(T value) {
        Node<T> current = firstNode;

        while (current != null) {
            if (current.getValue().equals(value)) {
                return true;
            }
            current = current.getNext();
        }

        return false;
    }


    public Node<T> removeAtEnd() {
        if (this.totalElements == 0) {
            return null;
        }

        if (this.totalElements == 1) {
            Node<T> removed = firstNode;
            firstNode = null;
            totalElements--;
            return removed;
        }

        Node<T> current = firstNode;

        while (current.getNext().getNext() != null) {
            current = current.getNext();
        }

        Node<T> removed = current.getNext();
        current.setNext(null);

        totalElements--;
        return removed;
    }


    public boolean removeByValue(T value) {
        if (this.totalElements == 0) {
            return false;
        }

        // Se for o primeiro
        if (firstNode.getValue().equals(value)) {
            firstNode = firstNode.getNext();
            totalElements--;
            return true;
        }

        Node<T> current = firstNode;

        while (current.getNext() != null) {
            if (current.getNext().getValue().equals(value)) {
                current.setNext(current.getNext().getNext());
                totalElements--;
                return true;
            }
            current = current.getNext();
        }

        return false;
    }

    @Override
    public String toString() {
        if (this.totalElements == 0) {
            return "[ ]";
        }

        Node<T> currentNode = firstNode;
        StringBuilder builder = new StringBuilder("[");

        for (int i = 0; i < totalElements; i++) {
            builder.append(currentNode.getValue());

            if (i < totalElements - 1) {
                builder.append(", ");
            }

            currentNode = currentNode.getNext();
        }

        builder.append("]");
        return builder.toString();
    }
}