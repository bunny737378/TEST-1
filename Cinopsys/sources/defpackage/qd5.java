package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class qd5 extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd5(String str) {
        super(str);
        ual.n(str, "Detail message must not be empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd5(String str, Throwable th) {
        super(str, th);
        ual.n(str, "Detail message must not be empty");
    }
}
