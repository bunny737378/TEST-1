package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class bok {
    public final opk a = new opk();
    public boolean b;

    static {
        new bok(0);
    }

    public bok(int i) {
        a();
        a();
    }

    public static void b(znk znkVar, ypk ypkVar, int i, Object obj) {
        if (ypkVar == ypk.v) {
            znkVar.D(i, 3);
            ((gok) ((ink) obj)).f(znkVar);
            znkVar.D(i, 4);
            return;
        }
        znkVar.D(i, ypkVar.t);
        zpk zpkVar = zpk.q;
        switch (ypkVar.ordinal()) {
            case 0:
                znkVar.Y(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                znkVar.W(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                znkVar.X(((Long) obj).longValue());
                break;
            case 3:
                znkVar.X(((Long) obj).longValue());
                break;
            case 4:
                znkVar.U(((Integer) obj).intValue());
                break;
            case 5:
                znkVar.Y(((Long) obj).longValue());
                break;
            case 6:
                znkVar.W(((Integer) obj).intValue());
                break;
            case 7:
                znkVar.T(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof onk)) {
                    znkVar.Z((String) obj);
                } else {
                    znkVar.Q((onk) obj);
                }
                break;
            case 9:
                ((gok) ((ink) obj)).f(znkVar);
                break;
            case 10:
                znkVar.S((ink) obj);
                break;
            case 11:
                if (!(obj instanceof onk)) {
                    byte[] bArr = (byte[]) obj;
                    znkVar.R(bArr.length, bArr);
                } else {
                    znkVar.Q((onk) obj);
                }
                break;
            case 12:
                znkVar.V(((Integer) obj).intValue());
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (!(obj instanceof iok)) {
                    znkVar.U(((Integer) obj).intValue());
                } else {
                    znkVar.U(((iok) obj).a());
                }
                break;
            case 14:
                znkVar.W(((Integer) obj).intValue());
                break;
            case 15:
                znkVar.Y(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                znkVar.V((iIntValue << 1) ^ (iIntValue >> 31));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                znkVar.X((jLongValue << 1) ^ (jLongValue >> 63));
                break;
        }
    }

    public static int c(ypk ypkVar, int i, Object obj) {
        int iNumberOfLeadingZeros;
        int iC;
        int iB;
        int iB2;
        int iB3 = tb2.b(i << 3, 9, 352) >>> 6;
        if (ypkVar == ypk.v) {
            iB3 <<= 1;
        }
        zpk zpkVar = zpk.q;
        Object obj2 = null;
        int iC2 = 1;
        switch (ypkVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iC2 = 8;
                return iC2 + iB3;
            case 1:
                ((Float) obj).getClass();
                iC2 = 4;
                return iC2 + iB3;
            case 2:
                iNumberOfLeadingZeros = Long.numberOfLeadingZeros(((Long) obj).longValue());
                iC2 = (640 - (iNumberOfLeadingZeros * 9)) >>> 6;
                return iC2 + iB3;
            case 3:
                iNumberOfLeadingZeros = Long.numberOfLeadingZeros(((Long) obj).longValue());
                iC2 = (640 - (iNumberOfLeadingZeros * 9)) >>> 6;
                return iC2 + iB3;
            case 4:
                iC = tb2.c(9, 640, ((Integer) obj).intValue());
                iC2 = iC >>> 6;
                return iC2 + iB3;
            case 5:
                ((Long) obj).getClass();
                iC2 = 8;
                return iC2 + iB3;
            case 6:
                ((Integer) obj).getClass();
                iC2 = 4;
                return iC2 + iB3;
            case 7:
                ((Boolean) obj).getClass();
                return iC2 + iB3;
            case 8:
                if (obj instanceof onk) {
                    iB = ((onk) obj).d();
                    iB2 = tb2.b(iB, 9, 352);
                } else {
                    iB = xpk.b((String) obj);
                    iB2 = tb2.b(iB, 9, 352);
                }
                iC2 = (iB2 >>> 6) + iB;
                return iC2 + iB3;
            case 9:
                iC2 = ((gok) ((ink) obj)).c(null);
                return iC2 + iB3;
            case 10:
                if (obj instanceof tok) {
                    obj2.getClass();
                    throw null;
                }
                iB = ((gok) ((ink) obj)).c(null);
                iB2 = tb2.b(iB, 9, 352);
                iC2 = (iB2 >>> 6) + iB;
                return iC2 + iB3;
            case 11:
                if (obj instanceof onk) {
                    iB = ((onk) obj).d();
                    iB2 = tb2.b(iB, 9, 352);
                } else {
                    iB = ((byte[]) obj).length;
                    iB2 = tb2.b(iB, 9, 352);
                }
                iC2 = (iB2 >>> 6) + iB;
                return iC2 + iB3;
            case 12:
                iC2 = (352 - (Integer.numberOfLeadingZeros(((Integer) obj).intValue()) * 9)) >>> 6;
                return iC2 + iB3;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                iC = obj instanceof iok ? tb2.c(9, 640, ((iok) obj).a()) : tb2.c(9, 640, ((Integer) obj).intValue());
                iC2 = iC >>> 6;
                return iC2 + iB3;
            case 14:
                ((Integer) obj).getClass();
                iC2 = 4;
                return iC2 + iB3;
            case 15:
                ((Long) obj).getClass();
                iC2 = 8;
                return iC2 + iB3;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iC = tb2.b((iIntValue << 1) ^ (iIntValue >> 31), 9, 352);
                iC2 = iC >>> 6;
                return iC2 + iB3;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iC = tb2.c(9, 640, (jLongValue << 1) ^ (jLongValue >> 63));
                iC2 = iC >>> 6;
                return iC2 + iB3;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        opk opkVar = this.a;
        opkVar.c();
        if (opkVar.t > 0) {
            opkVar.a();
            throw null;
        }
        if (!opkVar.u) {
            opkVar.c();
            Object[] objArr = opkVar.q;
            if (objArr != null && opkVar.t > 0) {
                throw lra.k(objArr[0]);
            }
            opkVar.u = true;
        }
        this.b = true;
    }

    public final Object clone() {
        bok bokVar = new bok();
        opk opkVar = this.a;
        opkVar.c();
        if (opkVar.t <= 0) {
            return bokVar;
        }
        opkVar.a();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bok)) {
            return false;
        }
        opk opkVar = ((bok) obj).a;
        opk opkVar2 = this.a;
        opkVar2.c();
        int i = opkVar2.t;
        opkVar.c();
        if (i != opkVar.t || !opkVar2.keySet().equals(opkVar.keySet())) {
            return false;
        }
        for (Map.Entry entry : (oe0) opkVar2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            opkVar.get(key);
            if (value != null) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public bok() {
    }
}
