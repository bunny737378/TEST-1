package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class w2b {
    public static final v2b a;
    public static final k2b b;

    static {
        v2b v2bVar = new v2b();
        a = v2bVar;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        b = new k2b(i, i2, i3, i4, 0, 0, akd.Q, new ol7((byte) 1), bv3.a(ip4.q), v2bVar, h63.b(0, 0, 0, 0, 15));
    }

    public static final long a(k2b k2bVar, int i) {
        int i2 = k2bVar.c;
        int i3 = k2bVar.b;
        long j = ((long) i) * ((long) (i2 + i3));
        int i4 = -k2bVar.f;
        int i5 = k2bVar.d;
        long j2 = ((j + ((long) i4)) + ((long) i5)) - ((long) i2);
        int i6 = (int) (k2bVar.e == dsa.t ? k2bVar.i() >> 32 : k2bVar.i() & 4294967295L);
        long jU = j2 - ((long) (i6 - zsk.u(k2bVar.n.q(i6, i3, i4, i5), 0, i6)));
        if (jU < 0) {
            return 0L;
        }
        return jU;
    }

    public static final qx3 b(int i, et5 et5Var, uu5 uu5Var, int i2, int i3) {
        boolean z = true;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        Object[] objArr = new Object[0];
        pq6 pq6Var = qx3.J;
        boolean zE = uu5Var.e(i) | uu5Var.d(0.0f);
        if ((((i2 & 896) ^ 384) <= 256 || !uu5Var.g(et5Var)) && (i2 & 384) != 256) {
            z = false;
        }
        boolean z2 = zE | z;
        Object objT = uu5Var.T();
        if (z2 || objT == a13.a) {
            objT = new oi6(i, et5Var);
            uu5Var.t0(objT);
        }
        qx3 qx3Var = (qx3) bf3.Y(objArr, pq6Var, (et5) objT, uu5Var, 0);
        qx3Var.I.setValue(et5Var);
        return qx3Var;
    }
}
