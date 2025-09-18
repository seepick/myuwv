package com.github.seepick.myuwv.javaNews;

import lombok.val;

/*


 */
public class TryWithResources {
    public static void main(String[] args) {

    }
    static void oldWay() {
        MyCloseable closeable = null;
        try {
            closeable = new MyCloseable();
            closeable.operateAndFail();
        } catch (Exception e) {
            System.out.println("failed: " + e.getMessage());
        } finally {
            if(closeable != null) {
                closeable.close();
            }
        }
    }

    static void newWay() {
        try (MyCloseable closeable = new MyCloseable()) {
            closeable.operateAndFail();
        } catch (Exception e) {
            System.out.println("failed: " + e.getMessage());
        }
    }

    static void example() {
        System.out.println("BEFORE");
        try(val closeable = new MyCloseable()) {
            closeable.operateAndFail();
        } catch (Exception e) {
            System.out.println("oops, error: " + e.getMessage());
        } // automatically a "final" block executed to close resource
        System.out.println("AFTER");
    }
}

class MyCloseable implements AutoCloseable {

    @Override
    public void close() {
        System.out.println("close() invoked");
//        throw new Exception("close failed deliberately!");
    }
    public void operateAndFail() throws Exception {
        System.out.println("operateAndFail() invoked");
        throw new Exception("operation failing!");
    }
}
