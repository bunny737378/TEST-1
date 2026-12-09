package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yjc extends Exception {
    public final ujc q;
    public final String t;

    public yjc(ujc ujcVar, String str) {
        this.q = ujcVar;
        this.t = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String str = this.t;
        return str == null ? this.q.q.b() : str;
    }
}
