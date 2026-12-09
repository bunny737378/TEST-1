package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gzc extends sbd {
    public final String t;
    public final long u;
    public final qyc v;

    public gzc(String str, long j, qyc qycVar) {
        this.t = str;
        this.u = j;
        this.v = qycVar;
    }

    @Override // defpackage.sbd
    public final wp1 Y() {
        return this.v;
    }

    @Override // defpackage.sbd
    public final long c() {
        return this.u;
    }

    @Override // defpackage.sbd
    public final xh9 g() {
        String str = this.t;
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
