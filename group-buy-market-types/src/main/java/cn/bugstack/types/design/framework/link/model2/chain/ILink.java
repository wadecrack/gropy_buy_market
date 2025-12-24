package cn.bugstack.types.design.framework.link.model2.chain;

/**
 * ILink
 *
 * @author wadecrack
 * @since 2025-12-22 17:58
 **/
public interface ILink<E> {
    boolean add(E e);

    boolean addFirst(E e);

    boolean addLast(E e);

    boolean remove(Object o);

    E get(int index);

    void printLinkList();

}
