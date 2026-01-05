class UniGroup {
    private Scholar[] stack = new Scholar[2];
    private int activeCount = 0;

    public void add(Scholar s) {
        if (activeCount == stack.length) {
            Scholar[] temp = new Scholar[stack.length * 2];
            System.arraycopy(stack, 0, temp, 0, stack.length);
            stack = temp;
        }
        stack[activeCount++] = s;
    }

    public void remove(int targetId) {
        for (int i = 0; i < activeCount; i++) {
            if (stack[i].getId() == targetId) {
                for (int j = i; j < activeCount - 1; j++) stack[j] = stack[j + 1];
                stack[--activeCount] = null;
                return;
            }
        }
    }

    public void listAll() {
        for (int i = 0; i < activeCount; i++) stack[i].show();
    }
}
