package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i8h {
    public final a3a a;
    public h8h b;
    public long c;
    public long d;
    public long e;
    public long f;
    public float[] g;

    public i8h() {
        a3a a3aVar = q47.a;
        this.a = new a3a();
        this.c = -1L;
        this.d = 0L;
        this.e = 0L;
    }

    public final void a(h8h h8hVar, long j, long j2, float[] fArr, long j3) {
        long j4 = h8hVar.g;
        if (j3 - j4 > 0 || j4 == Long.MIN_VALUE) {
            h8hVar.g = j3;
            h8hVar.a(h8hVar.e, h8hVar.f, j, j2, fArr);
        }
    }

    public final boolean b(long j, long j2, float[] fArr, int i, int i2) {
        boolean z;
        if (r47.b(j2, this.d)) {
            z = false;
        } else {
            this.d = j2;
            z = true;
        }
        if (!r47.b(j, this.e)) {
            this.e = j;
            z = true;
        }
        if (fArr != null) {
            this.g = fArr;
            z = true;
        }
        long j3 = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (j3 == this.f) {
            return z;
        }
        this.f = j3;
        return true;
    }
}
