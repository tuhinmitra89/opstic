package com.capgemini.ip.mavuno.service.bean.node;

import java.util.ArrayList;
import java.util.List;

public class Node<T> {

    private T data;
    private Node<T> parent;
    private List<Node<T>> children;

    public T getData() {
        return data;
    }

    public void setData(final T data) {
        this.data = data;
    }

    public Node<T> getParent() {
        return parent;
    }

    public void setParent(final Node<T> parent) {
        this.parent = parent;
    }

    public List<Node<T>> getChildren() {
        return children;
    }

    /*
     * public void setChildren(List<Node<T>> children) { this.children =
     * children; }
     */
    public void addElement(final Node<T> node) {
        if (this.children == null) {
            this.children = new ArrayList<Node<T>>();
        }
        this.children.add(node);
    }
}
