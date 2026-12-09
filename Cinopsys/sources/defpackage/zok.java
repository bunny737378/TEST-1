package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zok {
    public final w1 a;

    public zok(ypk ypkVar, ypk ypkVar2, Object obj) {
        this.a = new w1((Object) ypkVar, (Object) ypkVar2, obj, (byte) 28);
    }

    public static void a(znk znkVar, w1 w1Var, Object obj, Object obj2) {
        bok.b(znkVar, (ypk) w1Var.t, 1, obj);
        bok.b(znkVar, (ypk) w1Var.u, 2, obj2);
    }

    public static int b(w1 w1Var, Object obj, Object obj2) {
        ypk ypkVar = (ypk) w1Var.t;
        ypk ypkVar2 = (ypk) w1Var.u;
        return bok.c(ypkVar2, 2, obj2) + bok.c(ypkVar, 1, obj);
    }

    public final int c(int i, Object obj, Object obj2) {
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i << 3) * 9;
        int iB = b(this.a, obj, obj2);
        return ((352 - iNumberOfLeadingZeros) >>> 6) + (tb2.b(iB, 9, 352) >>> 6) + iB;
    }

    public final w1 d() {
        return this.a;
    }
}
