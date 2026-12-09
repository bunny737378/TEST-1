package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qe4 extends IllegalStateException {
    public final String q;

    public qe4(ln6 ln6Var) {
        ln6Var.getClass();
        this.q = "Response already received: " + ln6Var;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.q;
    }
}
