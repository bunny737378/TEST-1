package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fe6 {
    public final long a;
    public final long b;
    public final float c;
    public final long d;
    public final long e;

    public fe6(float f, long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = f;
        this.d = j3;
        this.e = 0L;
    }

    public final long a() {
        return this.e;
    }

    public final long b() {
        return this.d;
    }

    public final long c() {
        return this.b;
    }

    public final float d() {
        return this.c;
    }

    public final long e() {
        return this.a;
    }

    public final String toString() {
        String strK = rma.k(this.b);
        String strK2 = rma.k(this.d);
        StringBuilder sbJ = ee6.j(this.a, "HistoricalChange(uptimeMillis=", ", position=", strK);
        sbJ.append(", scaleFactor=");
        sbJ.append(this.c);
        sbJ.append(", panOffset=");
        sbJ.append(strK2);
        sbJ.append(")");
        return sbJ.toString();
    }

    public fe6(long j, long j2, float f, long j3, long j4) {
        this(f, j, j2, j3);
        this.e = j4;
    }
}
