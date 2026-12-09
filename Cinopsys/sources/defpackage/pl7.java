package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class pl7 {
    public static final xk7 a = new xk7(null, 0, false, 0.0f, new ol7((byte) 0), 0.0f, false, bv3.a(ip4.q), bv3.b(1.0f), 0, new mn6(14), new mn6(15), 0, null, null, mp4.q, 0, 0, 0, dsa.q, 0, 0);

    public static final ml7 a(int i, int i2, uu5 uu5Var) {
        byte b = 0;
        if ((i2 & 1) != 0) {
            i = 0;
        }
        Object[] objArr = new Object[0];
        pq6 pq6Var = ml7.u;
        boolean zE = uu5Var.e(i) | uu5Var.e(0);
        Object objT = uu5Var.T();
        if (zE || objT == a13.a) {
            objT = new nl7(i, b);
            uu5Var.t0(objT);
        }
        return (ml7) bf3.Y(objArr, pq6Var, (et5) objT, uu5Var, 0);
    }
}
