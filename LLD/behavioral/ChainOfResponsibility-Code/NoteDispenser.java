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
