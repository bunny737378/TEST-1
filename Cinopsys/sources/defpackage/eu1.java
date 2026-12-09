package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class eu1 extends sbd {
    public final fc4 t;
    public final String u;
    public final String v;
    public final qyc w;

    public eu1(fc4 fc4Var, String str, String str2) {
        this.t = fc4Var;
        this.u = str;
        this.v = str2;
        this.w = new qyc(new oi1((l1g) fc4Var.u.get(1), this));
    }

    @Override // defpackage.sbd
    public final wp1 Y() {
        return this.w;
    }

    @Override // defpackage.sbd
    public final long c() {
        String str = this.v;
        if (str == null) {
            return -1L;
        }
        byte[] bArr = mhk.a;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @Override // defpackage.sbd
    public final xh9 g() {
        String str = this.u;
        if (str != null) {
            z1d z1dVar = xh9.e;
            try {
                return qt.v(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}
