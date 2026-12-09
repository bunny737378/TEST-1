package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o4b extends Exception {
    public final String q;

    public o4b(String str) {
        super(str);
        this.q = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.q;
    }
}
