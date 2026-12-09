package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l03 extends IllegalStateException {
    public final String q;

    public l03(String str) {
        this.q = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.q;
    }
}
