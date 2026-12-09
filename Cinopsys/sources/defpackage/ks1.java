package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ks1 implements js1 {
    public final fy1 b;
    public final Throwable c;

    public ks1(fy1 fy1Var) {
        this.b = fy1Var;
        String property = System.getProperty("io.ktor.development");
        if (property == null || !Boolean.parseBoolean(property)) {
            return;
        }
        int iHashCode = fy1Var.hashCode();
        jn4.y(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        Throwable th = new Throwable("WriteTask 0x".concat(string));
        gq4.i0(th);
        this.c = th;
    }

    @Override // defpackage.js1
    public final Throwable c() {
        return this.c;
    }

    @Override // defpackage.js1
    public final ja3 d() {
        return this.b;
    }
}
