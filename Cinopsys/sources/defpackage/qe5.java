package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class qe5 extends qd5 {
    public final int q;

    public qe5(Throwable th) {
        super("Unable to parse config update message.", th);
        this.q = 3;
    }

    public qe5(Exception exc, String str) {
        super(str, exc);
        this.q = 1;
    }

    public qe5(String str, int i) {
        super(str);
        this.q = i;
    }

    public qe5(String str) {
        super(str);
        this.q = 1;
    }
}
