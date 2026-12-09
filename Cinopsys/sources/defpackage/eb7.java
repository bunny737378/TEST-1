package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class eb7 extends o9e {
    public final String q;

    public eb7(String str) {
        super(str);
        this.q = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.q;
    }
}
