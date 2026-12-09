package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lmb {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final float f;
    public final byte g;
    public final boolean h;
    public final ArrayList i;
    public final long j;
    public final float k;
    public final long l;
    public final long m;

    /* JADX WARN: Multi-variable type inference failed */
    public lmb(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, ArrayList arrayList, long j5, float f2, long j6, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = f;
        this.g = i;
        this.h = z2;
        this.i = arrayList;
        this.j = j5;
        this.k = f2;
        this.l = j6;
        this.m = j7;
    }

    public final boolean a() {
        return this.e;
    }

    public final List b() {
        return this.i;
    }

    public final long c() {
        return this.a;
    }

    public final long d() {
        return this.m;
    }

    public final long e() {
        return this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lmb)) {
            return false;
        }
        lmb lmbVar = (lmb) obj;
        return imb.a(this.a, lmbVar.a) && this.b == lmbVar.b && rma.c(this.c, lmbVar.c) && rma.c(this.d, lmbVar.d) && this.e == lmbVar.e && Float.compare(this.f, lmbVar.f) == 0 && this.g == lmbVar.g && this.h == lmbVar.h && this.i.equals(lmbVar.i) && rma.c(this.j, lmbVar.j) && Float.compare(this.k, lmbVar.k) == 0 && rma.c(this.l, lmbVar.l) && rma.c(this.m, lmbVar.m);
    }

    public final long f() {
        return this.d;
    }

    public final long g() {
        return this.c;
    }

    public final float h() {
        return this.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.m) + bjb.d(fk2.b(this.k, bjb.d(ee6.g(this.i, tb2.d(bjb.b(this.g, fk2.b(this.f, tb2.d(bjb.d(bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31), 31), 31, this.h), 31), 31, this.j), 31), 31, this.l);
    }

    public final float i() {
        return this.k;
    }

    public final long j() {
        return this.j;
    }

    public final int k() {
        return this.g;
    }

    public final long l() {
        return this.b;
    }

    public final String toString() {
        String strB = imb.b(this.a);
        String strK = rma.k(this.c);
        String strK2 = rma.k(this.d);
        String strC = smb.c(this.g);
        String strK3 = rma.k(this.j);
        String strK4 = rma.k(this.l);
        String strK5 = rma.k(this.m);
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append(strB);
        sb.append(", uptime=");
        sb.append(this.b);
        tb2.A(sb, ", positionOnScreen=", strK, ", position=", strK2);
        sb.append(", down=");
        sb.append(this.e);
        sb.append(", pressure=");
        sb.append(this.f);
        sb.append(", type=");
        sb.append(strC);
        sb.append(", activeHover=");
        sb.append(this.h);
        sb.append(", historical=");
        sb.append(this.i);
        sb.append(", scrollDelta=");
        sb.append(strK3);
        sb.append(", scaleGestureFactor=");
        sb.append(this.k);
        sb.append(", panGestureOffset=");
        sb.append(strK4);
        return bjb.t(sb, ", originalEventPosition=", strK5, ")");
    }
}
