package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class xjc extends Exception {
    public final tjc q;

    public xjc(tjc tjcVar) {
        this.q = tjcVar;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.q.c;
    }
}
