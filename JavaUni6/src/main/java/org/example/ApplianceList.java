package org.example;

import java.util.*;

/**
 * A custom implementation of the {@link List} interface for storing {@link Appliance} objects
 * using a doubly-linked list as the internal data structure.
 * <p>
 * This class provides a complete implementation of the List interface with specialized
 * functionality for managing electrical appliances. It supports all standard list operations
 * while maintaining efficient insertion and deletion at both ends of the list.
 * </p>
 *
 * @author Butkevych Yevhenii Oleksandrovych
 * @version 1.0
 * @since 2025-01-01
 * @see List
 * @see Appliance
 */
public class ApplianceList implements List<Appliance> {

    /**
     * Represents a node in the doubly-linked list.
     * <p>
     * Each node contains an appliance reference and links to its previous
     * and next nodes in the list.
     * </p>
     */
    private static class Node {
        /** The appliance data stored in this node */
        Appliance data;

        /** Reference to the previous node in the list */
        Node prev;

        /** Reference to the next node in the list */
        Node next;

        /**
         * Constructs a new node with the specified appliance data.
         *
         * @param data the appliance to store in this node
         */
        Node(Appliance data) {
            this.data = data;
        }

        /**
         * Constructs a new node with the specified appliance data and neighbor references.
         *
         * @param data the appliance to store in this node
         * @param prev the previous node in the list
         * @param next the next node in the list
         */
        Node(Appliance data, Node prev, Node next) {
            this.data = data;
            this.prev = prev;
            this.next = next;
        }
    }

    /** The first node in the list (head) */
    private Node head;

    /** The last node in the list (tail) */
    private Node tail;

    /** The number of appliances in the list */
    private int size = 0;

    /**
     * Constructs an empty appliance list.
     */
    public ApplianceList() {}

    /**
     * Constructs an appliance list containing the specified appliance.
     *
     * @param appliance the initial appliance to add to the list
     * @throws NullPointerException if the specified appliance is null
     */
    public ApplianceList(Appliance appliance) {
        add(appliance);
    }

    /**
     * Constructs an appliance list containing the appliances from the specified collection,
     * in the order they are returned by the collection's iterator.
     *
     * @param collection the collection whose appliances are to be placed into this list
     * @throws NullPointerException if the specified collection is null
     */
    public ApplianceList(Collection<? extends Appliance> collection) {
        addAll(collection);
    }

    /**
     * Returns the number of appliances in this list.
     *
     * @return the number of appliances in this list
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Returns {@code true} if this list contains no appliances.
     *
     * @return {@code true} if this list contains no appliances
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Appends the specified appliance to the end of this list.
     *
     * @param appliance appliance to be appended to this list
     * @return {@code true} (as specified by {@link Collection#add})
     * @throws NullPointerException if the specified appliance is null
     */
    @Override
    public boolean add(Appliance appliance) {
        Node newNode = new Node(Objects.requireNonNull(appliance, "Appliance cannot be null"));
        if (tail == null) { // first element
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
        return true;
    }

    /**
     * Returns the appliance at the specified position in this list.
     *
     * @param index index of the appliance to return
     * @return the appliance at the specified position in this list
     * @throws IndexOutOfBoundsException if the index is out of range
     *         ({@code index < 0 || index >= size()})
     */
    @Override
    public Appliance get(int index) {
        checkElementIndex(index);
        return getNode(index).data;
    }

    /**
     * Replaces the appliance at the specified position in this list with the specified appliance.
     *
     * @param index index of the appliance to replace
     * @param element appliance to be stored at the specified position
     * @return the appliance previously at the specified position
     * @throws IndexOutOfBoundsException if the index is out of range
     *         ({@code index < 0 || index >= size()})
     * @throws NullPointerException if the specified appliance is null
     */
    @Override
    public Appliance set(int index, Appliance element) {
        checkElementIndex(index);
        Node node = getNode(index);
        Appliance old = node.data;
        node.data = Objects.requireNonNull(element, "Element cannot be null");
        return old;
    }

    /**
     * Inserts the specified appliance at the specified position in this list.
     * Shifts the appliance currently at that position (if any) and any
     * subsequent appliances to the right (adds one to their indices).
     *
     * @param index index at which the specified appliance is to be inserted
     * @param element appliance to be inserted
     * @throws IndexOutOfBoundsException if the index is out of range
     *         ({@code index < 0 || index > size()})
     * @throws NullPointerException if the specified appliance is null
     */
    @Override
    public void add(int index, Appliance element) {
        checkPositionIndex(index);

        if (index == size) {
            add(element);
            return;
        }

        Node current = getNode(index);
        Node newNode = new Node(Objects.requireNonNull(element, "Element cannot be null"));

        newNode.prev = current.prev;
        newNode.next = current;

        if (current.prev != null) {
            current.prev.next = newNode;
        } else {
            head = newNode;
        }
        current.prev = newNode;
        size++;
    }

    /**
     * Removes the appliance at the specified position in this list.
     * Shifts any subsequent appliances to the left (subtracts one from their indices).
     * Returns the appliance that was removed from the list.
     *
     * @param index the index of the appliance to be removed
     * @return the appliance previously at the specified position
     * @throws IndexOutOfBoundsException if the index is out of range
     *         ({@code index < 0 || index >= size()})
     */
    @Override
    public Appliance remove(int index) {
        checkElementIndex(index);
        Node node = getNode(index);
        return removeNode(node);
    }

    /**
     * Removes the first occurrence of the specified appliance from this list,
     * if it is present. If this list does not contain the appliance, it is
     * unchanged.
     *
     * @param o appliance to be removed from this list, if present
     * @return {@code true} if this list contained the specified appliance
     */
    @Override
    public boolean remove(Object o) {
        Node current = head;
        while (current != null) {
            if (Objects.equals(current.data, o)) {
                removeNode(current);
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Removes all appliances from this list.
     * The list will be empty after this call returns.
     */
    @Override
    public void clear() {
        // Clear all references to help garbage collection
        Node current = head;
        while (current != null) {
            Node next = current.next;
            current.data = null;
            current.prev = null;
            current.next = null;
            current = next;
        }
        head = tail = null;
        size = 0;
    }

    /**
     * Returns an iterator over the appliances in this list in proper sequence.
     *
     * @return an iterator over the appliances in this list in proper sequence
     */
    @Override
    public Iterator<Appliance> iterator() {
        return new Iterator<Appliance>() {
            private Node current = head;
            private Node lastReturned = null;

            /**
             * Returns {@code true} if the iteration has more appliances.
             *
             * @return {@code true} if the iteration has more appliances
             */
            @Override
            public boolean hasNext() {
                return current != null;
            }

            /**
             * Returns the next appliance in the iteration.
             *
             * @return the next appliance in the iteration
             * @throws NoSuchElementException if the iteration has no more appliances
             */
            @Override
            public Appliance next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                lastReturned = current;
                Appliance data = current.data;
                current = current.next;
                return data;
            }

            /**
             * Removes from the underlying collection the last element returned
             * by this iterator.
             *
             * @throws IllegalStateException if the {@code next} method has not
             *         yet been called, or the {@code remove} method has already
             *         been called after the last call to the {@code next} method
             */
            @Override
            public void remove() {
                if (lastReturned == null) {
                    throw new IllegalStateException();
                }
                removeNode(lastReturned);
                lastReturned = null;
            }
        };
    }

    /**
     * Removes the specified node from the list and returns its data.
     *
     * @param node the node to remove
     * @return the appliance data that was stored in the removed node
     */
    private Appliance removeNode(Node node) {
        Appliance removed = node.data;

        if (node.prev != null) {
            node.prev.next = node.next;
        } else {
            head = node.next;
        }

        if (node.next != null) {
            node.next.prev = node.prev;
        } else {
            tail = node.prev;
        }

        // Clear references to help garbage collection
        node.data = null;
        node.prev = null;
        node.next = null;

        size--;
        return removed;
    }

    /**
     * Returns the node at the specified position in this list.
     *
     * @param index index of the node to return
     * @return the node at the specified position
     */
    private Node getNode(int index) {
        checkElementIndex(index);
        Node current;
        if (index < size / 2) { // search from head
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else { // search from tail
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }
        return current;
    }

    /**
     * Checks if the specified index is a valid element index.
     *
     * @param index the index to check
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    private void checkElementIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    /**
     * Checks if the specified index is a valid position index.
     *
     * @param index the index to check
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    private void checkPositionIndex(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    // ==== Complete List Interface Implementation ====

    /**
     * Returns {@code true} if this list contains the specified appliance.
     *
     * @param o appliance whose presence in this list is to be tested
     * @return {@code true} if this list contains the specified appliance
     */
    @Override
    public boolean contains(Object o) {
        return indexOf(o) != -1;
    }

    /**
     * Returns an array containing all appliances in this list in proper sequence.
     *
     * @return an array containing all appliances in this list in proper sequence
     */
    @Override
    public Object[] toArray() {
        Object[] arr = new Object[size];
        int i = 0;
        for (Appliance a : this) {
            arr[i++] = a;
        }
        return arr;
    }

    /**
     * Returns an array containing all appliances in this list in proper sequence;
     * the runtime type of the returned array is that of the specified array.
     *
     * @param <T> the component type of the array to contain the collection
     * @param a the array into which the appliances of this list are to be stored,
     *        if it is big enough; otherwise, a new array of the same runtime type
     *        is allocated for this purpose
     * @return an array containing the appliances of this list
     * @throws ArrayStoreException if the runtime type of the specified array
     *         is not a supertype of the runtime type of every appliance in this list
     * @throws NullPointerException if the specified array is null
     */
    @Override
    @SuppressWarnings("unchecked")
    public <T> T[] toArray(T[] a) {
        if (a.length < size) {
            a = (T[]) java.lang.reflect.Array.newInstance(
                    a.getClass().getComponentType(), size);
        }

        int i = 0;
        for (Appliance appliance : this) {
            a[i++] = (T) appliance;
        }

        if (a.length > size) {
            a[size] = null;
        }

        return a;
    }

    /**
     * Returns {@code true} if this list contains all appliances in the specified collection.
     *
     * @param c collection to be checked for containment in this list
     * @return {@code true} if this list contains all appliances in the specified collection
     * @throws NullPointerException if the specified collection is null
     */
    @Override
    public boolean containsAll(Collection<?> c) {
        Objects.requireNonNull(c, "Collection cannot be null");
        for (Object o : c) {
            if (!contains(o)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Appends all appliances in the specified collection to the end of this list,
     * in the order that they are returned by the specified collection's iterator.
     *
     * @param c collection containing appliances to be added to this list
     * @return {@code true} if this list changed as a result of the call
     * @throws NullPointerException if the specified collection is null
     */
    @Override
    public boolean addAll(Collection<? extends Appliance> c) {
        Objects.requireNonNull(c, "Collection cannot be null");
        boolean modified = false;
        for (Appliance a : c) {
            if (add(a)) {
                modified = true;
            }
        }
        return modified;
    }

    /**
     * Inserts all appliances in the specified collection into this list
     * at the specified position.
     *
     * @param index index at which to insert the first appliance from the specified collection
     * @param c collection containing appliances to be added to this list
     * @return {@code true} if this list changed as a result of the call
     * @throws IndexOutOfBoundsException if the index is out of range
     *         ({@code index < 0 || index > size()})
     * @throws NullPointerException if the specified collection is null
     */
    @Override
    public boolean addAll(int index, Collection<? extends Appliance> c) {
        checkPositionIndex(index);
        Objects.requireNonNull(c, "Collection cannot be null");

        if (c.isEmpty()) {
            return false;
        }

        int i = index;
        for (Appliance a : c) {
            add(i++, a);
        }
        return true;
    }

    /**
     * Removes from this list all of its appliances that are contained in the specified collection.
     *
     * @param c collection containing appliances to be removed from this list
     * @return {@code true} if this list changed as a result of the call
     * @throws NullPointerException if the specified collection is null
     */
    @Override
    public boolean removeAll(Collection<?> c) {
        Objects.requireNonNull(c, "Collection cannot be null");
        boolean modified = false;
        Iterator<Appliance> it = iterator();
        while (it.hasNext()) {
            if (c.contains(it.next())) {
                it.remove();
                modified = true;
            }
        }
        return modified;
    }

    /**
     * Retains only the appliances in this list that are contained in the specified collection.
     *
     * @param c collection containing appliances to be retained in this list
     * @return {@code true} if this list changed as a result of the call
     * @throws NullPointerException if the specified collection is null
     */
    @Override
    public boolean retainAll(Collection<?> c) {
        Objects.requireNonNull(c, "Collection cannot be null");
        boolean modified = false;
        Iterator<Appliance> it = iterator();
        while (it.hasNext()) {
            if (!c.contains(it.next())) {
                it.remove();
                modified = true;
            }
        }
        return modified;
    }

    /**
     * Returns the index of the first occurrence of the specified appliance in this list,
     * or -1 if this list does not contain the appliance.
     *
     * @param o appliance to search for
     * @return the index of the first occurrence of the specified appliance in this list,
     *         or -1 if this list does not contain the appliance
     */
    @Override
    public int indexOf(Object o) {
        int index = 0;
        for (Appliance a : this) {
            if (Objects.equals(a, o)) {
                return index;
            }
            index++;
        }
        return -1;
    }

    /**
     * Returns the index of the last occurrence of the specified appliance in this list,
     * or -1 if this list does not contain the appliance.
     *
     * @param o appliance to search for
     * @return the index of the last occurrence of the specified appliance in this list,
     *         or -1 if this list does not contain the appliance
     */
    @Override
    public int lastIndexOf(Object o) {
        int index = size - 1;
        Node current = tail;
        while (current != null) {
            if (Objects.equals(current.data, o)) {
                return index;
            }
            current = current.prev;
            index--;
        }
        return -1;
    }

    /**
     * Returns a list iterator over the appliances in this list (in proper sequence).
     *
     * @return a list iterator over the appliances in this list (in proper sequence)
     */
    @Override
    public ListIterator<Appliance> listIterator() {
        return new ApplianceListIterator(0);
    }

    /**
     * Returns a list iterator over the appliances in this list (in proper sequence),
     * starting at the specified position in the list.
     *
     * @param index index of the first appliance to be returned from the list iterator
     * @return a list iterator over the appliances in this list (in proper sequence),
     *         starting at the specified position in the list
     * @throws IndexOutOfBoundsException if the index is out of range
     *         ({@code index < 0 || index > size()})
     */
    @Override
    public ListIterator<Appliance> listIterator(int index) {
        checkPositionIndex(index);
        return new ApplianceListIterator(index);
    }

    /**
     * Returns a view of the portion of this list between the specified
     * {@code fromIndex}, inclusive, and {@code toIndex}, exclusive.
     *
     * @param fromIndex low endpoint (inclusive) of the subList
     * @param toIndex high endpoint (exclusive) of the subList
     * @return a view of the specified range within this list
     * @throws IndexOutOfBoundsException for an illegal endpoint index value
     *         ({@code fromIndex < 0 || toIndex > size || fromIndex > toIndex})
     */
    @Override
    public List<Appliance> subList(int fromIndex, int toIndex) {
        checkElementIndex(fromIndex);
        checkElementIndex(toIndex - 1);

        if (fromIndex > toIndex) {
            throw new IllegalArgumentException("fromIndex (" + fromIndex +
                    ") > toIndex (" + toIndex + ")");
        }

        ApplianceList subList = new ApplianceList();
        Node current = getNode(fromIndex);
        for (int i = fromIndex; i < toIndex; i++) {
            subList.add(current.data);
            current = current.next;
        }
        return subList;
    }

    /**
     * Returns a string representation of this list.
     *
     * @return a string representation of this list
     */
    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder("[");
        Node current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * A list iterator for the ApplianceList.
     * <p>
     * This implementation supports bidirectional traversal and modification
     * of the underlying list.
     * </p>
     */
    private class ApplianceListIterator implements ListIterator<Appliance> {
        private Node next;
        private Node lastReturned = null;
        private int nextIndex;

        /**
         * Constructs a new list iterator starting at the specified position.
         *
         * @param index the starting position for the iterator
         */
        ApplianceListIterator(int index) {
            next = (index == size) ? null : getNode(index);
            nextIndex = index;
        }

        /**
         * Returns {@code true} if this list iterator has more appliances when
         * traversing the list in the forward direction.
         *
         * @return {@code true} if the list iterator has more appliances when
         *         traversing the list in the forward direction
         */
        @Override
        public boolean hasNext() {
            return nextIndex < size;
        }

        /**
         * Returns the next appliance in the list and advances the cursor position.
         *
         * @return the next appliance in the list
         * @throws NoSuchElementException if the iteration has no next appliance
         */
        @Override
        public Appliance next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            lastReturned = next;
            next = next.next;
            nextIndex++;
            return lastReturned.data;
        }

        /**
         * Returns {@code true} if this list iterator has more appliances when
         * traversing the list in the reverse direction.
         *
         * @return {@code true} if the list iterator has more appliances when
         *         traversing the list in the reverse direction
         */
        @Override
        public boolean hasPrevious() {
            return nextIndex > 0;
        }

        /**
         * Returns the previous appliance in the list and moves the cursor position backwards.
         *
         * @return the previous appliance in the list
         * @throws NoSuchElementException if the iteration has no previous appliance
         */
        @Override
        public Appliance previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            next = (next == null) ? tail : next.prev;
            lastReturned = next;
            nextIndex--;
            return lastReturned.data;
        }

        /**
         * Returns the index of the appliance that would be returned by a subsequent call to {@code next()}.
         *
         * @return the index of the appliance that would be returned by a subsequent call to {@code next},
         *         or list size if the list iterator is at the end of the list
         */
        @Override
        public int nextIndex() {
            return nextIndex;
        }

        /**
         * Returns the index of the appliance that would be returned by a subsequent call to {@code previous()}.
         *
         * @return the index of the appliance that would be returned by a subsequent call to {@code previous},
         *         or -1 if the list iterator is at the beginning of the list
         */
        @Override
        public int previousIndex() {
            return nextIndex - 1;
        }

        /**
         * Removes from the list the last appliance that was returned by {@code next()} or {@code previous()}.
         *
         * @throws IllegalStateException if neither {@code next} nor {@code previous}
         *         have been called, or {@code remove} or {@code add} have been
         *         called after the last call to {@code next} or {@code previous}
         */
        @Override
        public void remove() {
            if (lastReturned == null) {
                throw new IllegalStateException();
            }
            Node lastNext = lastReturned.next;
            removeNode(lastReturned);
            if (next == lastReturned) {
                next = lastNext;
            } else {
                nextIndex--;
            }
            lastReturned = null;
        }

        /**
         * Replaces the last appliance returned by {@code next()} or {@code previous()}
         * with the specified appliance.
         *
         * @param appliance the appliance with which to replace the last appliance returned
         * @throws IllegalStateException if neither {@code next} nor {@code previous}
         *         have been called, or {@code remove} or {@code add} have been
         *         called after the last call to {@code next} or {@code previous}
         * @throws NullPointerException if the specified appliance is null
         */
        @Override
        public void set(Appliance appliance) {
            if (lastReturned == null) {
                throw new IllegalStateException();
            }
            lastReturned.data = Objects.requireNonNull(appliance);
        }

        /**
         * Inserts the specified appliance into the list immediately before the element
         * that would be returned by {@code next()}.
         *
         * @param appliance the appliance to insert
         * @throws NullPointerException if the specified appliance is null
         */
        @Override
        public void add(Appliance appliance) {
            lastReturned = null;
            if (next == null) {
                ApplianceList.this.add(appliance);
            } else {
                Node newNode = new Node(appliance, next.prev, next);
                if (next.prev != null) {
                    next.prev.next = newNode;
                } else {
                    head = newNode;
                }
                next.prev = newNode;
                size++;
            }
            nextIndex++;
        }
    }
}