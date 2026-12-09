package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d6h {
    public static final okb i = new okb((byte) 23);
    public final int a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final long f;
    public final boolean g;
    public final p0h h;

    public d6h(int i2, String str, String str2, long j, long j2, long j3, boolean z, int i3) {
        j3 = (i3 & 32) != 0 ? System.currentTimeMillis() : j3;
        z = (i3 & 64) != 0 ? true : z;
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = z;
        if (str.length() == 0 && str2.length() == 0) {
            ds.i("Either pre or post text must not be empty");
            throw null;
        }
        this.h = (str.length() != 0 || str2.length() <= 0) ? (str.length() <= 0 || str2.length() != 0) ? p0h.u : p0h.t : p0h.q;
    }

    public final m0h a() {
        p0h p0hVar = this.h;
        p0h p0hVar2 = p0h.t;
        m0h m0hVar = m0h.v;
        if (p0hVar != p0hVar2) {
            return m0hVar;
        }
        long j = this.e;
        if (!h5h.d(j)) {
            return m0hVar;
        }
        long j2 = this.d;
        boolean zD = h5h.d(j2);
        long j3 = j2 >> 32;
        if (zD) {
            return ((int) j3) > ((int) (j >> 32)) ? m0h.q : m0h.t;
        }
        int i2 = (int) j3;
        return (i2 == ((int) (j >> 32)) && i2 == this.a) ? m0h.u : m0hVar;
    }
}
