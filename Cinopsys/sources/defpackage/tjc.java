package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tjc {
    public final vjc a;
    public final String b;
    public final String c;

    public tjc(vjc vjcVar, String str) {
        vjcVar.getClass();
        this.a = vjcVar;
        this.b = str;
        this.c = vjcVar.a();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PurchasesError(code=");
        sb.append(this.a);
        sb.append(", underlyingErrorMessage=");
        sb.append(this.b);
        sb.append(", message='");
        return tb2.q(sb, this.c, "')");
    }
}
