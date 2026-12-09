package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cpi {
    public static zoi a(Object obj) {
        pv5 pv5Var = (pv5) obj;
        zoi zoiVar = pv5Var.unknownFields;
        if (zoiVar != zoi.f) {
            return zoiVar;
        }
        zoi zoiVarC = zoi.c();
        pv5Var.unknownFields = zoiVarC;
        return zoiVarC;
    }

    public static boolean b(int i, lj1 lj1Var, Object obj) throws n87 {
        int i2 = lj1Var.b;
        ej2 ej2Var = (ej2) lj1Var.e;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            lj1Var.w(0);
            ((zoi) obj).d(i3 << 3, Long.valueOf(ej2Var.l()));
            return true;
        }
        if (i4 == 1) {
            lj1Var.w(1);
            ((zoi) obj).d((i3 << 3) | 1, Long.valueOf(ej2Var.i()));
            return true;
        }
        if (i4 == 2) {
            ((zoi) obj).d((i3 << 3) | 2, lj1Var.f());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw n87.c();
            }
            lj1Var.w(5);
            ((zoi) obj).d((i3 << 3) | 5, Integer.valueOf(ej2Var.h()));
            return true;
        }
        zoi zoiVarC = zoi.c();
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new n87("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (lj1Var.b() != Integer.MAX_VALUE && b(i7, lj1Var, zoiVarC)) {
        }
        if (i6 != lj1Var.b) {
            throw new n87("Protocol message end-group tag did not match expected tag.");
        }
        if (zoiVarC.e) {
            zoiVarC.e = false;
        }
        ((zoi) obj).d(i5 | 3, zoiVarC);
        return true;
    }
}
