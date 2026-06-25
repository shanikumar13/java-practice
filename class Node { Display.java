Singly linked list sort: void sort(Node start) {

        Node ptr1 = start;

        while (ptr1 != null) {

            Node ptr2 = ptr1.next;

            while (ptr2 != null) {

                if (ptr1.data > ptr2.data) {

                    int temp = ptr1.data;
                    ptr1.data = ptr2.data;
                    ptr2.data = temp;
                }

                ptr2 = ptr2.next;
            }

            ptr1 = ptr1.next;
        }
    }