package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lcl {
    public static final lcl b;
    public final k2d a;

    static {
        int i = vx6.x;
        b = new lcl(k2d.z);
    }

    public lcl(k2d k2dVar) {
        this.a = k2dVar;
    }

    public static lcl b(gj2 gj2Var) throws vok {
        String strU;
        long j;
        kcl kclVar;
        int iE0 = gj2Var.e0();
        if (iE0 < 0) {
            vbd.v("Negative number of flags");
            return null;
        }
        int i = vx6.x;
        ux6 ux6Var = new ux6(4);
        long j2 = 0;
        for (int i2 = 0; i2 < iE0; i2++) {
            long jF0 = gj2Var.f0();
            int i3 = (int) jF0;
            long j3 = jF0 >>> 3;
            if (j3 == 0) {
                j = 0;
                strU = gj2Var.U();
            } else {
                long j4 = j3 + j2;
                if (j4 > 2305843009213693951L) {
                    vbd.v("Flag name larger than max size");
                    return null;
                }
                strU = null;
                j = j4;
            }
            int i4 = i3 & 7;
            if (i4 == 0 || i4 == 1) {
                kclVar = new kcl(j, strU, i4, 0L, null);
            } else if (i4 == 2) {
                kclVar = new kcl(j, strU, i4, gj2Var.f0(), null);
            } else if (i4 == 3) {
                kclVar = new kcl(j, strU, i4, Double.doubleToRawLongBits(gj2Var.M()), null);
            } else if (i4 == 4) {
                kclVar = new kcl(j, strU, i4, 0L, gj2Var.U());
            } else {
                if (i4 != 5) {
                    vbd.v(bjb.s(new StringBuilder(String.valueOf(i4).length() + 23), "Unrecognized flag type ", i4));
                    return null;
                }
                kclVar = new kcl(j, strU, i4, 0L, gj2Var.X());
            }
            long j5 = kclVar.q;
            if (j5 != 0) {
                j2 = j5;
            }
            ux6Var.a(kclVar);
        }
        return new lcl(ux6Var.c());
    }

    public final void a(px6 px6Var) {
        npi it = this.a.iterator();
        while (true) {
            fx6 fx6Var = (fx6) it;
            if (!fx6Var.hasNext()) {
                return;
            }
            kcl kclVar = (kcl) fx6Var.next();
            String string = kclVar.t;
            if (string == null) {
                string = Long.toString(kclVar.q);
            }
            px6Var.g(string, kclVar.a());
        }
    }

    public final int c() {
        return this.a.y.size();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lcl)) {
            return false;
        }
        return this.a.equals(((lcl) obj).a);
    }

    public final int hashCode() {
        k2d k2dVar = this.a;
        k2dVar.getClass();
        return h6e.m0(k2dVar);
    }
}
