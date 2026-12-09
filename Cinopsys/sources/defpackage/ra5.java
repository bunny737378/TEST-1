package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class ra5 {
    public static final /* synthetic */ int c = 0;
    public final ivf a = new ivf();
    public boolean b;

    static {
        new ra5(0);
    }

    public ra5(int i) {
        a();
        a();
    }

    public static void b(bz bzVar, obk obkVar, int i, Object obj) throws IOException {
        if (obkVar == obk.v) {
            bzVar.D(i, 3);
            ((rv5) ((p2) obj)).k(bzVar);
            bzVar.D(i, 4);
        }
        bzVar.D(i, obkVar.t);
        switch (obkVar.ordinal()) {
            case 0:
                bzVar.x(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                bzVar.v(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                bzVar.H(((Long) obj).longValue());
                break;
            case 3:
                bzVar.H(((Long) obj).longValue());
                break;
            case 4:
                bzVar.z(((Integer) obj).intValue());
                break;
            case 5:
                bzVar.x(((Long) obj).longValue());
                break;
            case 6:
                bzVar.v(((Integer) obj).intValue());
                break;
            case 7:
                bzVar.p(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof st1)) {
                    bzVar.C((String) obj);
                } else {
                    bzVar.t((st1) obj);
                }
                break;
            case 9:
                ((rv5) ((p2) obj)).k(bzVar);
                break;
            case 10:
                p2 p2Var = (p2) obj;
                bzVar.F(((rv5) p2Var).a(null));
                ((rv5) p2Var).k(bzVar);
                break;
            case 11:
                if (!(obj instanceof st1)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    bzVar.F(length);
                    bzVar.q(bArr, 0, length);
                } else {
                    bzVar.t((st1) obj);
                }
                break;
            case 12:
                bzVar.F(((Integer) obj).intValue());
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                bzVar.z(((Integer) obj).intValue());
                break;
            case 14:
                bzVar.v(((Integer) obj).intValue());
                break;
            case 15:
                bzVar.x(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                bzVar.F((iIntValue << 1) ^ (iIntValue >> 31));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                bzVar.H((jLongValue << 1) ^ (jLongValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        ivf ivfVar = this.a;
        ivfVar.d();
        if (ivfVar.t > 0) {
            ivfVar.f();
            throw null;
        }
        if (!ivfVar.u) {
            ivfVar.d();
            Object[] objArr = ivfVar.q;
            if (objArr != null && ivfVar.t > 0) {
                throw lra.k(objArr[0]);
            }
            ivfVar.u = true;
        }
        this.b = true;
    }

    public final Object clone() {
        ra5 ra5Var = new ra5();
        ivf ivfVar = this.a;
        ivfVar.d();
        if (ivfVar.t <= 0) {
            return ra5Var;
        }
        ivfVar.f();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ra5)) {
            return false;
        }
        ivf ivfVar = ((ra5) obj).a;
        ivf ivfVar2 = this.a;
        ivfVar2.d();
        int i = ivfVar2.t;
        ivfVar.d();
        if (i != ivfVar.t || !ivfVar2.keySet().equals(ivfVar.keySet())) {
            return false;
        }
        gvf gvfVar = (gvf) ((oe0) ivfVar2.entrySet()).iterator();
        if (!gvfVar.hasNext()) {
            return true;
        }
        gvfVar.next();
        throw null;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public ra5() {
    }
}
