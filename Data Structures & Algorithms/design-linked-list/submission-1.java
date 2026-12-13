class MyLinkedList {
    ListNode head = null;
    ListNode tail = null;
    int size;

    class ListNode {
        ListNode next = null;
        int val = 0;
        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public MyLinkedList() {}

    public int get(int index) {
        if (index < 0 || index >= size) {
            return -1;
        }

        if (index == 0) {
            return head.val;
        }

        ListNode curr = head;
        for (int i = 0; i <= index - 1; i++) {
            curr = curr.next;
        }

        return curr.val;
    }

    public void addAtHead(int val) {
        if (size == 0) {
            ListNode newNode = new ListNode(val, null);
            head = newNode;
            tail = newNode;
            size++;
        } else {
            ListNode newNode = new ListNode(val, null);
            ListNode temp = head;
            head = newNode;
            newNode.next = temp;
            size++;
        }
    }

    public void addAtTail(int val) {
        if (size == 0) {
            ListNode newNode = new ListNode(val, null);
            head = newNode;
            tail = newNode;
            size++;
        } else {
            ListNode newNode = new ListNode(val, null);
            tail.next = newNode;
            tail = newNode;
            size++;
        }
    }

    public void addAtIndex(int index, int val) {
        if (index < 0 || index > size) {
            return;
        }

        else if (index == 0) {
            addAtHead(val);
        } else if (index == size) {
            addAtTail(val);
        } else {
            ListNode curr = head;
            ListNode newNode = new ListNode(val, null);

            for (int i = 0; i <= index - 2; i++) {
                curr = curr.next;
            }

            ListNode temp = curr.next;
            curr.next = newNode;
            newNode.next = temp;
            size++;
        }
    }

    public void deleteAtIndex(int index) {
        if (index < 0 || index >= size) {
            return;
        }

        else if (index == 0) {
            if (size == 1) {
                head = head.next;
                tail = null;
            } else {
            head = head.next;
            }

        } else {
            ListNode curr = head;

            for (int i = 0; i <= index - 2; i++) {
                curr = curr.next;
            }

            if (curr.next.next == null || curr.next == null) {
                tail = curr;
                tail.next = null;

            } else {
                curr.next = curr.next.next;
            }
        }
        size--;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */