# Chain of Responsibility Pattern

## Intro

The Chain of Responsibility pattern allows a request sent by a client to be received by more than one object. It creates a chain of loosely-coupled objects that, upon receiving the request, either handle it or pass it to the next handler object.

Think of a customer support desk: the first-level agent tries to solve your problem. If they cannot, they pass it to the second level, and then to the manager. You only ever talk to the first person; you do not know or care who finally solves it.

In simple terms: **each handler either deals with the request or passes it to the next one.**

## The problem it solves

A support system has three levels. Without the pattern, one class decides who handles what:

```java
public class SupportDesk {

    public void handle(String issue, int level) {
        if (level <= 1) {
            System.out.println("L1 resolved: " + issue);
        } else if (level <= 2) {
            System.out.println("L2 resolved: " + issue);
        } else if (level <= 3) {
            System.out.println("Manager resolved: " + issue);
        } else {
            System.out.println("Nobody could handle: " + issue);
        }
    }
}
```

What goes wrong:

- Adding a new level (e.g. a director) means editing this method, which breaks the Open/Closed principle.
- Every level's logic lives in one class, so it keeps growing.
- The order is fixed in code. It cannot be rearranged or shortened for a different customer.

## The idea

Give every handler the same parent type and a link to the **next** handler. The client sends the request to the first one only.

```mermaid
classDiagram
    direction LR
    class ChainMain {
        main()
    }
    class SupportHandler {
        <<abstract>>
        -SupportHandler next
        setNext(next) SupportHandler
        handle(issue, level)
        canHandle(level) boolean
        resolve(issue)
    }
    class L1Support
    class L2Support
    class ManagerSupport
    ChainMain --> SupportHandler : sends to the first
    SupportHandler --> SupportHandler : next
    SupportHandler <|-- L1Support
    SupportHandler <|-- L2Support
    SupportHandler <|-- ManagerSupport
```

```
client ──► L1Support ──► L2Support ──► ManagerSupport ──► (end of chain)
            can I?         can I?          can I?
```

## Example: support levels

### 1. The handler

It holds the link to the next handler and the rule "handle it, or pass it on". Subclasses only say what they can handle and how.

```java
public abstract class SupportHandler {

    private SupportHandler next;

    public SupportHandler setNext(SupportHandler next) {
        this.next = next;
        return next;                       // lets us write a.setNext(b).setNext(c)
    }

    public void handle(String issue, int level) {
        if (canHandle(level)) {
            resolve(issue);
        } else if (next != null) {
            next.handle(issue, level);     // pass it along the chain
        } else {
            System.out.println("Nobody could handle: " + issue);
        }
    }

    protected abstract boolean canHandle(int level);

    protected abstract void resolve(String issue);
}
```

### 2. The concrete handlers

```java
public class L1Support extends SupportHandler {

    @Override
    protected boolean canHandle(int level) {
        return level <= 1;
    }

    @Override
    protected void resolve(String issue) {
        System.out.println("L1 resolved: " + issue);
    }
}
```

`L2Support` and `ManagerSupport` are the same, with `level <= 2` and `level <= 3`.

### 3. Building the chain and using it

```java
SupportHandler l1 = new L1Support();
l1.setNext(new L2Support()).setNext(new ManagerSupport());

l1.handle("Password reset", 1);
l1.handle("Payment failed", 2);
l1.handle("Refund request", 3);
l1.handle("Data centre on fire", 4);
```

Output:

```
L1 resolved: Password reset
L2 resolved: Payment failed
Manager resolved: Refund request
Nobody could handle: Data centre on fire
```

The client only calls `l1`. Adding a director is one new class and one more `setNext(...)`, with no change to the existing handlers.

`SupportHandler` is an abstract class and not an interface because all handlers share a field (`next`) and code (`handle`).

## Second example: ATM cash dispenser

Runnable code is in [ChainOfResponsibility-Code/](ChainOfResponsibility-Code/).

Each note size is one handler. Every handler gives the notes it can and passes **what is left** to the next one.

```
3800 ──► Dispenser2000 ──► Dispenser500 ──► Dispenser100
          gives 1 note      gives 3 notes     gives 3 notes
          passes on 1800    passes on 300     passes on 0
```

```java
public abstract class NoteDispenser {

    private NoteDispenser next;

    public NoteDispenser setNext(NoteDispenser next) {
        this.next = next;
        return next;
    }

    public void dispense(int amount) {
        int notes = amount / noteValue();         // how many of my notes fit
        int remaining = amount % noteValue();     // what I could not cover

        if (notes > 0) {
            System.out.println(noteValue() + " x " + notes);
        }

        if (remaining == 0) {
            return;                               // done, nothing to pass on
        }
        if (next != null) {
            next.dispense(remaining);             // pass the rest along the chain
        } else {
            System.out.println("Cannot dispense remaining " + remaining);
        }
    }

    protected abstract int noteValue();
}
```

A concrete handler only says which note it holds:

```java
public class Dispenser2000 extends NoteDispenser {

    @Override
    protected int noteValue() {
        return 2000;
    }
}
```

```java
NoteDispenser atm = new Dispenser2000();
atm.setNext(new Dispenser500()).setNext(new Dispenser100());

atm.dispense(3800);
```

```
2000 x 1
500 x 3
100 x 3
```

What an `if / else` ladder cannot do: the ATM runs out of 2000 notes. The chain is simply built without that
link, and no handler code changes.

```java
NoteDispenser atmWithout2000 = new Dispenser500();
atmWithout2000.setNext(new Dispenser100());

atmWithout2000.dispense(3800);      // 500 x 7, 100 x 3
```

Withdrawing 3850 prints `Cannot dispense remaining 50`: the request fell off the end of the chain.

## Is it just an if check?

Yes, each handler holds one `if`. The pattern does not remove the checks; it moves them so each class owns
only its own.

- For a few short branches, plain `if / else` is simpler and better.
- The chain pays off when handlers are large, change often, come from different places (my filter inside
  Spring's chain), or must be arranged at run time (the ATM without 2000 notes).

## Two ways a chain can work

| Style | What each handler does | Example |
|---|---|---|
| **Stop at the first** | Handles the request and stops, or passes it on. | Support levels (this example), exception `catch` blocks |
| **Everyone takes a turn** | Does its own part, then always passes it on. Any handler can also stop the chain. | Servlet filters, Spring Security filters |

## Chain of Responsibility vs Decorator

Both link objects of the same type one after another.

| | Chain of Responsibility | Decorator |
|---|-----------|--------|
| Purpose | Find who handles the request | Add behaviour on top of an object |
| Can a link stop the request? | Yes | No, it always calls the wrapped object |
| Who does the work | Usually one handler | Every wrapper adds something |

## Where it is used

- **Servlet `Filter` chain**: each filter does its work and calls `chain.doFilter(request, response)` to pass the request on, or returns early to block it.
- **Spring Security filter chain**: authentication, CSRF and session checks are separate filters in a chain. The session filter in my AlgoDesk app is one link in it.
- **Spring MVC `HandlerInterceptor`**: `preHandle` returning `false` stops the request from reaching the controller.
- **Exception handling**: an exception travels up the call stack until some `catch` block handles it.
- **Logging**: a logger passes a message to its parent logger's handlers.

## When to use

- More than one object may handle a request, and the handler is not known in advance.
- The set of handlers or their order should be changeable without touching the client.
- A request must pass through a series of checks (authentication, validation, rate limit) before the real work.

## Things to remember

- The sender knows only the first handler. It does not know who finally handles the request.
- A request can fall off the end of the chain unhandled, so decide what happens then (a default handler, or an error).
- The order of the chain matters. A general handler placed first will swallow everything.
- Long chains are harder to debug, because the request's path is not visible in one place.
