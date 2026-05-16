package com.capgemini.ip.mavuno.service.bean.node;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DomTree {

    private HashMap<String, Node> domMap = new HashMap<String, Node>();

    private List<String> visibleEles = new ArrayList<String>();

    public List<String> getVisibleEles() {
        return this.visibleEles;
    }

    public void setVisibleEles(final List<String> visibleEles) {
        this.visibleEles = visibleEles;
    }

    public HashMap<String, Node> getDomMap() {
        return this.domMap;
    }

    public void setDomMap(final HashMap<String, Node> domMap) {
        this.domMap = domMap;
    }

    private Node<Element> root;

    /**
     * @return the root
     */
    public Node<Element> getRoot() {
        return this.root;
    }

    /**
     * @param root
     *            the root to set
     */
    public void setRoot(final Node<Element> root) {
        this.root = root;
    }

    public void addElement(final Element element) {

        final String path = element.getPath();
        if (!this.domMap.containsKey(path)) {
            final Node<Element> node = new Node<Element>();
            node.setData(element);
            this.domMap.put(path, node);
            final int indexofParent = path.lastIndexOf("/");
            if (indexofParent > 0) {
                final String parentNodePath = path.substring(0, indexofParent);
                if (this.domMap.containsKey(parentNodePath)) {
                    final Node parentNode = this.domMap.get(parentNodePath);
                    node.setParent(parentNode);
                    parentNode.addElement(node);
                }
            } else {
                setRoot(node);
            }
        }
    }

    public void addVisElement(final Element element) {
        this.visibleEles.add(element.getPath());
    }
}