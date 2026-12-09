package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qa5 {
    public final hvf a = new hvf();
    public boolean b;

    static {
        new qa5(0);
    }

    public qa5(int i) {
        b();
        b();
    }

    public static int a(nbk nbkVar, int i, Object obj) {
        int iX;
        int iC;
        int iB = ij2.b(i);
        if (nbkVar == nbk.w) {
            iB <<= 1;
        }
        Object obj2 = null;
        int iD = 1;
        switch (nbkVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iD = 8;
                return iD + iB;
            case 1:
                ((Float) obj).getClass();
                iD = 4;
                return iD + iB;
            case 2:
                iD = ij2.d(((Long) obj).longValue());
                return iD + iB;
            case 3:
                iD = ij2.d(((Long) obj).longValue());
                return iD + iB;
            case 4:
                iD = ij2.d(((Integer) obj).intValue());
                return iD + iB;
            case 5:
                ((Long) obj).getClass();
                iD = 8;
                return iD + iB;
            case 6:
                ((Integer) obj).getClass();
                iD = 4;
                return iD + iB;
            case 7:
                ((Boolean) obj).getClass();
                return iD + iB;
            case 8:
                if (obj instanceof rt1) {
                    iX = ((rt1) obj).size();
                    iC = ij2.c(iX);
                } else {
                    iX = tvi.a.x((String) obj);
                    iC = ij2.c(iX);
                }
                iD = iC + iX;
                return iD + iB;
            case 9:
                iD = ((qv5) ((o2) obj)).g(null);
                return iD + iB;
            case 10:
                if (obj instanceof o67) {
                    obj2.getClass();
                    throw null;
                }
                iX = ((qv5) ((o2) obj)).g(null);
                iC = ij2.c(iX);
                iD = iC + iX;
                return iD + iB;
            case 11:
                if (obj instanceof rt1) {
                    iX = ((rt1) obj).size();
                    iC = ij2.c(iX);
                } else {
                    iX = ((byte[]) obj).length;
                    iC = ij2.c(iX);
                }
                iD = iC + iX;
                return iD + iB;
            case 12:
                iD = ij2.c(((Integer) obj).intValue());
                return iD + iB;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                iD = obj instanceof c67 ? ij2.d(((c67) obj).a()) : ij2.d(((Integer) obj).intValue());
                return iD + iB;
            case 14:
                ((Integer) obj).getClass();
                iD = 4;
                return iD + iB;
            case 15:
                ((Long) obj).getClass();
                iD = 8;
                return iD + iB;
            case 16:
                iD = ij2.a(((Integer) obj).intValue());
                return iD + iB;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iD = ij2.d((jLongValue << 1) ^ (jLongValue >> 63));
                return iD + iB;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static void c(ij2 ij2Var, nbk nbkVar, int i, Object obj) throws kj2 {
        if (nbkVar == nbk.w) {
            ij2Var.m(i, 3);
            ((o2) obj).h(ij2Var);
            ij2Var.m(i, 4);
        }
        ij2Var.m(i, nbkVar.t);
        switch (nbkVar.ordinal()) {
            case 0:
                ij2Var.i(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                ij2Var.h(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                ij2Var.p(((Long) obj).longValue());
                break;
            case 3:
                ij2Var.p(((Long) obj).longValue());
                break;
            case 4:
                ij2Var.k(((Integer) obj).intValue());
                break;
            case 5:
                ij2Var.i(((Long) obj).longValue());
                break;
            case 6:
                ij2Var.h(((Integer) obj).intValue());
                break;
            case 7:
                ij2Var.e(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof rt1)) {
                    ij2Var.l((String) obj);
                } else {
                    rt1 rt1Var = (rt1) obj;
                    ij2Var.o(rt1Var.size());
                    rt1Var.m(ij2Var);
                }
                break;
            case 9:
                ((o2) obj).h(ij2Var);
                break;
            case 10:
                o2 o2Var = (o2) obj;
                ij2Var.o(((qv5) o2Var).g(null));
                o2Var.h(ij2Var);
                break;
            case 11:
                if (!(obj instanceof rt1)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    ij2Var.o(length);
                    ij2Var.f(bArr, 0, length);
                } else {
                    rt1 rt1Var2 = (rt1) obj;
                    ij2Var.o(rt1Var2.size());
                    rt1Var2.m(ij2Var);
                }
                break;
            case 12:
                ij2Var.o(((Integer) obj).intValue());
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (!(obj instanceof c67)) {
                    ij2Var.k(((Integer) obj).intValue());
                } else {
                    ij2Var.k(((c67) obj).a());
                }
                break;
            case 14:
                ij2Var.h(((Integer) obj).intValue());
                break;
            case 15:
                ij2Var.i(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                ij2Var.o((iIntValue << 1) ^ (iIntValue >> 31));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                ij2Var.p((jLongValue << 1) ^ (jLongValue >> 63));
                break;
        }
    }

    public final void b() {
        if (this.b) {
            return;
        }
        hvf hvfVar = this.a;
        hvfVar.d();
        if (hvfVar.t > 0) {
            hvfVar.f();
            throw null;
        }
        if (!hvfVar.u) {
            hvfVar.d();
            Object[] objArr = hvfVar.q;
            if (objArr != null && hvfVar.t > 0) {
                throw lra.k(objArr[0]);
            }
            hvfVar.u = true;
        }
        this.b = true;
    }

    public final Object clone() {
        qa5 qa5Var = new qa5();
        hvf hvfVar = this.a;
        hvfVar.d();
        if (hvfVar.t <= 0) {
            return qa5Var;
        }
        hvfVar.f();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qa5)) {
            return false;
        }
        hvf hvfVar = ((qa5) obj).a;
        hvf hvfVar2 = this.a;
        hvfVar2.d();
        int i = hvfVar2.t;
        hvfVar.d();
        if (i != hvfVar.t || !hvfVar2.keySet().equals(hvfVar.keySet())) {
            return false;
        }
        gvf gvfVar = (gvf) ((oe0) hvfVar2.entrySet()).iterator();
        if (!gvfVar.hasNext()) {
            return true;
        }
        gvfVar.next();
        throw null;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public qa5() {
    }
}
