package defpackage;

import android.os.IBinder;

/* JADX INFO: loaded from: classes2.dex */
public final class rnb {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final IBinder g;
    public final float h;
    public final float i;

    public rnb(int i, boolean z, boolean z2) {
        zk4 zk4Var = ww.a;
        int i2 = !z ? 262152 : 262144;
        this.a = z2 ? i2 : i2 | 512;
        this.b = true;
        this.c = true;
        this.d = true;
        this.e = true;
        this.f = 1002;
        this.g = null;
        this.h = Float.NaN;
        this.i = Float.NaN;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rnb)) {
            return false;
        }
        rnb rnbVar = (rnb) obj;
        if (this.a != rnbVar.a || this.b != rnbVar.b || this.c != rnbVar.c || this.d != rnbVar.d || this.e != rnbVar.e || this.f != rnbVar.f || !e77.i(this.g, rnbVar.g) || !cf4.c(this.h, rnbVar.h)) {
            return false;
        }
        float f = rnbVar.i;
        float f2 = this.i;
        return (Float.isNaN(f2) && Float.isNaN(f)) || f2 == f;
    }

    public final int hashCode() {
        int iHashCode = (((((Boolean.hashCode(this.e) + tb2.d(tb2.d(tb2.d(this.a * 31, 31, this.b), 31, this.c), 31, this.d)) * 31) + 1237) * 31) + this.f) * 31;
        IBinder iBinder = this.g;
        return Float.hashCode(this.i) + fk2.b(this.h, (iHashCode + (iBinder != null ? iBinder.hashCode() : 0)) * 31, 31);
    }

    public rnb(int i, boolean z) {
        this(1536, (i & 1) != 0 ? false : z, (i & 8) != 0);
    }
}
