package basics.singleton;

/**
 * Lazy singleton with double-checked locking: the instance is created on first use, a
 * fast null check avoids locking once it exists, a second null check inside the
 * {@code synchronized} block prevents a duplicate creation by a thread that was waiting,
 * and {@code volatile} ensures other threads see a fully constructed instance. The long
 * trailing comment explains each piece in detail.
 */
public class SingletonLazyInstantiation {

    /*
    n Java, volatile is mainly about visibility between threads.

Think of it as telling Java:

"Whenever one thread changes this variable, other threads must see the latest value."

     */
    private static volatile SingletonLazyInstantiation instance;

    // Private constructor
    private SingletonLazyInstantiation() {
    }
    // Global access point
    public static SingletonLazyInstantiation getInstance() {

        if (instance == null) {

            synchronized (SingletonLazyInstantiation.class) {
                if (instance == null) {
                    instance = new SingletonLazyInstantiation();
                }
            }
        }

        return instance;
    }
}

/*

Key points: private constructor + static instance + getInstance() + volatile + double-checked locking.

            /*
1. Why do we need synchronized?

Imagine two threads:

Thread A                         Thread B

instance == null                 instance == null
       ↓                              ↓
creates object                   creates object

Without synchronization, both threads could create different objects.

That violates the Singleton requirement:

2. Then why the first null check?

Suppose the Singleton has already been created.

instance != null

If we synchronized every time:

public static SingletonLazyInstantiation getInstance() {

    synchronized (SingletonLazyInstantiation.class) {
        if (instance == null) {
            instance = new SingletonLazyInstantiation();
        }
    }

    return instance;
}

Every call would have to acquire the lock.

Imagine:

Thread A → getInstance()
Thread B → getInstance()
Thread C → getInstance()
Thread D → getInstance()
...

Even though the object already exists, every thread would still enter the synchronization mechanism.

That's unnecessary overhead.

So we first check:

if (instance == null)

If the object already exists:

instance != null
      ↓
skip synchronized
      ↓
return instance

This makes normal calls faster.

3. But why check null AGAIN?

This is the most important part.

Imagine two threads arrive at the same time:

Thread A                    Thread B

instance == null            instance == null
      ↓                           ↓
enter synchronized          waiting...
      ↓
create object
      ↓
exit synchronized
                            enter synchronized
                                 ↓
                            ????

If you don't check again:

if (instance == null) {

    synchronized (SingletonLazyInstantiation.class) {

        instance = new SingletonLazyInstantiation();

    }
}

Thread B would enter the synchronized block after Thread A has already created the object, but it would still create another object.

You need:

if (instance == null) {

    synchronized (SingletonLazyInstantiation.class) {

        // CHECK AGAIN
        if (instance == null) {
            instance = new SingletonLazyInstantiation();
        }
    }
}

Now:

Thread A                         Thread B

instance == null                 instance == null
      ↓                              ↓
LOCK acquired                    waiting
      ↓
instance == null
      ↓
create Object #1
      ↓
unlock
                                 LOCK acquired
                                      ↓
                                 instance == null?
                                      ↓
                                     NO
                                      ↓
                                 Don't create

Therefore:

Object #1 → created
Object #2 → NOT created
The two checks have different purposes
Check	Purpose
First if (instance == null)	Avoid synchronization once object already exists
Second if (instance == null)	Make sure another thread didn't create it while we were waiting for the lock

That's the key concept.

4. Why volatile?

You also have:

private static volatile SingletonLazyInstantiation instance;

volatile is important with double-checked locking because it ensures that when one thread creates the object, other threads see the properly initialized reference/object state, rather than observing a problematic partially constructed state due to JVM/compiler reordering.
 */
