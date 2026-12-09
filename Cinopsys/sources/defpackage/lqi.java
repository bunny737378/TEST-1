package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lqi extends UnsupportedOperationException {
    public final a85 q;

    public lqi(a85 a85Var) {
        this.q = a85Var;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.q));
    }
}
