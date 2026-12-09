package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class n2d {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final float[] f;
    public final rr9 g;

    public n2d(long j, long j2, long j3, long j4, long j5, float[] fArr, rr9 rr9Var) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = fArr;
        this.g = rr9Var;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj != null && n2d.class == obj.getClass()) {
                n2d n2dVar = (n2d) obj;
                if (this.a == n2dVar.a && this.b == n2dVar.b && this.e == n2dVar.e && r47.b(this.c, n2dVar.c) && r47.b(this.d, n2dVar.d)) {
                    float[] fArr = n2dVar.f;
                    float[] fArr2 = this.f;
                    if (fArr2 == null) {
                        if (fArr == null) {
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                    } else if (fArr == null) {
                        zEquals = false;
                    } else {
                        zEquals = fArr2.equals(fArr);
                    }
                    if (!zEquals || !this.g.equals(n2dVar.g)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iD = bjb.d(bjb.d(bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.e), 31, this.c), 31, this.d);
        float[] fArr = this.f;
        return this.g.hashCode() + ((iD + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31);
    }
}
