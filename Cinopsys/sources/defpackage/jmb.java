package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class jmb {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final float e;
    public final long f;
    public final long g;
    public final boolean h;
    public final int i;
    public final long j;
    public final float k;
    public final long l;
    public final List m;
    public final long n;
    public boolean o;
    public boolean p;
    public jmb q;

    public jmb(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6, float f2, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = f;
        this.f = j4;
        this.g = j5;
        this.h = z2;
        this.i = i;
        this.j = j6;
        this.k = f2;
        this.l = j7;
        this.n = 0L;
        this.o = z3;
        this.p = z3;
    }

    public static jmb b(jmb jmbVar, long j, long j2, ArrayList arrayList) {
        jmb jmbVar2 = jmbVar;
        jmb jmbVar3 = new jmb(jmbVar2.a, jmbVar2.b, j, jmbVar2.d, jmbVar2.e, jmbVar2.f, j2, jmbVar2.h, false, jmbVar2.i, arrayList, jmbVar2.j, jmbVar2.k, jmbVar2.l, jmbVar2.n);
        jmb jmbVar4 = jmbVar2.q;
        if (jmbVar4 == null) {
            jmbVar4 = jmbVar2;
        }
        jmbVar3.q = jmbVar4;
        jmb jmbVar5 = jmbVar2.q;
        if (jmbVar5 != null) {
            jmbVar2 = jmbVar5;
        }
        jmbVar3.q = jmbVar2;
        return jmbVar3;
    }

    public final void a() {
        jmb jmbVar = this.q;
        if (jmbVar == null) {
            this.o = true;
            this.p = true;
        } else if (jmbVar != null) {
            jmbVar.a();
        }
    }

    public final List c() {
        List list = this.m;
        return list == null ? mp4.q : list;
    }

    public final long d() {
        return this.a;
    }

    public final long e() {
        return this.n;
    }

    public final long f() {
        return this.l;
    }

    public final long g() {
        return this.c;
    }

    public final boolean h() {
        return this.d;
    }

    public final float i() {
        return this.e;
    }

    public final long j() {
        return this.g;
    }

    public final boolean k() {
        return this.h;
    }

    public final long l() {
        return this.f;
    }

    public final float m() {
        return this.k;
    }

    public final long n() {
        return this.j;
    }

    public final int o() {
        return this.i;
    }

    public final long p() {
        return this.b;
    }

    public final boolean q() {
        jmb jmbVar = this.q;
        if (jmbVar != null) {
            return jmbVar.q();
        }
        return this.o || this.p;
    }

    public final String toString() {
        String strB = imb.b(this.a);
        String strK = rma.k(this.c);
        String strK2 = rma.k(this.g);
        boolean zQ = q();
        String strC = smb.c(this.i);
        List listC = c();
        String strK3 = rma.k(this.j);
        String strK4 = rma.k(this.l);
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append(strB);
        sb.append(", uptimeMillis=");
        sb.append(this.b);
        sb.append(", position=");
        sb.append(strK);
        sb.append(", pressed=");
        sb.append(this.d);
        sb.append(", pressure=");
        sb.append(this.e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f);
        sb.append(", previousPosition=");
        sb.append(strK2);
        sb.append(", previousPressed=");
        sb.append(this.h);
        sb.append(", isConsumed=");
        sb.append(zQ);
        sb.append(", type=");
        sb.append(strC);
        sb.append(", historical=");
        sb.append(listC);
        sb.append(", scrollDelta=");
        sb.append(strK3);
        sb.append(", scaleFactor=");
        sb.append(this.k);
        return bjb.t(sb, ", panOffset=", strK4, ")");
    }

    public jmb(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, List list, long j6, float f2, long j7, long j8) {
        this(j, j2, j3, z, f, j4, j5, z2, z3, i, j6, f2, j7);
        this.m = list;
        this.n = j8;
    }

    public /* synthetic */ jmb(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, List list, long j6, float f2, long j7, long j8, int i2) {
        this(j, j2, j3, z, f, j4, j5, z2, z3, i, list, j6, f2, j7, j8);
    }

    public /* synthetic */ jmb(long j, long j2, long j3, float f, long j4, long j5, boolean z, boolean z2, int i) {
        this(j, j2, j3, false, f, j4, j5, z, z2, i, 0L, 1.0f, 0L);
    }
}
