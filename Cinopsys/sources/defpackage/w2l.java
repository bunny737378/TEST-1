package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class w2l {
    public final qzk a;

    public w2l(q5l q5lVar, q5l q5lVar2, p5l p5lVar) {
        this.a = new qzk((Object) q5lVar, (Serializable) q5lVar2, (Object) p5lVar, (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0122  */
    /* JADX WARN: Code duplicated, block: B:48:0x012b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0131  */
    /* JADX WARN: Code duplicated, block: B:51:0x0141  */
    /* JADX WARN: Code duplicated, block: B:52:0x0152  */
    /* JADX WARN: Code duplicated, block: B:53:0x0159  */
    /* JADX WARN: Code duplicated, block: B:55:0x0161  */
    /* JADX WARN: Code duplicated, block: B:57:0x0165  */
    /* JADX WARN: Code duplicated, block: B:58:0x0170  */
    /* JADX WARN: Code duplicated, block: B:59:0x017d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0189  */
    /* JADX WARN: Code duplicated, block: B:62:0x018d  */
    /* JADX WARN: Code duplicated, block: B:64:0x019b  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:80:0x0204  */
    /* JADX WARN: Code duplicated, block: B:81:0x020f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0216  */
    public static int b(qzk qzkVar, Object obj, Object obj2) {
        int iF;
        int iN;
        int iE;
        int i;
        int iE2;
        int iN2;
        int iE3;
        q5l q5lVar = (q5l) qzkVar.t;
        q5l q5lVar2 = (q5l) qzkVar.u;
        int i2 = o0l.c;
        int iF2 = 8;
        int iE4 = ij2.E(8);
        q5l q5lVar3 = q5l.v;
        if (q5lVar == q5lVar3) {
            iE4 <<= 1;
        }
        s5l s5lVar = s5l.q;
        Object obj3 = null;
        switch (q5lVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iF = 8;
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i3 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue << 1) ^ (iIntValue >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue << 1) ^ (jLongValue >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 1:
                ((Float) obj).getClass();
                iF = 4;
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i4 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue2 << 1) ^ (iIntValue2 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue2 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue2 << 1) ^ (jLongValue2 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 2:
                iF = ij2.F(((Long) obj).longValue());
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i5 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue3 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue3 << 1) ^ (iIntValue3 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue3 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue3 << 1) ^ (jLongValue3 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 3:
                iF = ij2.F(((Long) obj).longValue());
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i6 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue4 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue4 << 1) ^ (iIntValue4 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue4 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue4 << 1) ^ (jLongValue4 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 4:
                iF = ij2.F(((Integer) obj).intValue());
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i7 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue5 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue5 << 1) ^ (iIntValue5 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue5 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue5 << 1) ^ (jLongValue5 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 5:
                ((Long) obj).getClass();
                iF = 8;
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i8 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue6 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue6 << 1) ^ (iIntValue6 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue6 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue6 << 1) ^ (jLongValue6 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 6:
                ((Integer) obj).getClass();
                iF = 4;
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i9 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue7 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue7 << 1) ^ (iIntValue7 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue7 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue7 << 1) ^ (jLongValue7 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 7:
                ((Boolean) obj).getClass();
                iF = 1;
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i10 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue8 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue8 << 1) ^ (iIntValue8 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue8 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue8 << 1) ^ (jLongValue8 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 8:
                if (obj instanceof rzk) {
                    iN = ((rzk) obj).e();
                    iE = ij2.E(iN);
                } else {
                    int i11 = l5l.a;
                    iN = e9e.N((String) obj);
                    iE = ij2.E(iN);
                }
                iF = iN + iE;
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i12 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue9 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue9 << 1) ^ (iIntValue9 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue9 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue9 << 1) ^ (jLongValue9 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 9:
                iF = ((dzk) obj).d();
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i13 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue10 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue10 << 1) ^ (iIntValue10 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue10 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue10 << 1) ^ (jLongValue10 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 10:
                if (obj instanceof s1l) {
                    obj3.getClass();
                    throw null;
                }
                iN = ((dzk) obj).d();
                iE = ij2.E(iN);
                iF = iN + iE;
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i14 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue11 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue11 << 1) ^ (iIntValue11 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue11 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue11 << 1) ^ (jLongValue11 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 11:
                if (obj instanceof rzk) {
                    iN = ((rzk) obj).e();
                    iE = ij2.E(iN);
                } else {
                    iN = ((byte[]) obj).length;
                    iE = ij2.E(iN);
                }
                iF = iN + iE;
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i15 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue12 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue12 << 1) ^ (iIntValue12 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue12 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue12 << 1) ^ (jLongValue12 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 12:
                iF = ij2.E(((Integer) obj).intValue());
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i16 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue13 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue13 << 1) ^ (iIntValue13 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue13 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue13 << 1) ^ (jLongValue13 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                iF = obj instanceof w6l ? ij2.F(((w6l) obj).q) : ij2.F(((Integer) obj).intValue());
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i17 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue14 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue14 << 1) ^ (iIntValue14 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue14 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue14 << 1) ^ (jLongValue14 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 14:
                ((Integer) obj).getClass();
                iF = 4;
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i18 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue15 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue15 << 1) ^ (iIntValue15 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue15 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue15 << 1) ^ (jLongValue15 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 15:
                ((Long) obj).getClass();
                iF = 8;
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i19 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue16 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue16 << 1) ^ (iIntValue16 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue16 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue16 << 1) ^ (jLongValue16 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 16:
                int iIntValue17 = ((Integer) obj).intValue();
                iF = ij2.E((iIntValue17 << 1) ^ (iIntValue17 >> 31));
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i110 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue18 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue18 << 1) ^ (iIntValue18 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue17 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue17 << 1) ^ (jLongValue17 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 17:
                long jLongValue18 = ((Long) obj).longValue();
                iF = ij2.F((jLongValue18 << 1) ^ (jLongValue18 >> 63));
                i = iF + iE4;
                iE2 = ij2.E(16);
                if (q5lVar2 == q5lVar3) {
                    iE2 <<= 1;
                }
                switch (q5lVar2.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 2:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 3:
                        iF2 = ij2.F(((Long) obj2).longValue());
                        return iF2 + iE2 + i;
                    case 4:
                        iF2 = ij2.F(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case 5:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        iF2 = 1;
                        return iF2 + iE2 + i;
                    case 8:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            int i111 = l5l.a;
                            iN2 = e9e.N((String) obj2);
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 9:
                        iF2 = ((dzk) obj2).d();
                        return iF2 + iE2 + i;
                    case 10:
                        if (!(obj2 instanceof s1l)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((dzk) obj2).d();
                        iE3 = ij2.E(iN2);
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 11:
                        if (obj2 instanceof rzk) {
                            iN2 = ((rzk) obj2).e();
                            iE3 = ij2.E(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iE3 = ij2.E(iN2);
                        }
                        iF2 = iE3 + iN2;
                        return iF2 + iE2 + i;
                    case 12:
                        iF2 = ij2.E(((Integer) obj2).intValue());
                        return iF2 + iE2 + i;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (obj2 instanceof w6l) {
                            iF2 = ij2.F(((w6l) obj2).q);
                        } else {
                            iF2 = ij2.F(((Integer) obj2).intValue());
                        }
                        return iF2 + iE2 + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iF2 = 4;
                        return iF2 + iE2 + i;
                    case 15:
                        ((Long) obj2).getClass();
                        return iF2 + iE2 + i;
                    case 16:
                        int iIntValue19 = ((Integer) obj2).intValue();
                        iF2 = ij2.E((iIntValue19 << 1) ^ (iIntValue19 >> 31));
                        return iF2 + iE2 + i;
                    case 17:
                        long jLongValue19 = ((Long) obj2).longValue();
                        iF2 = ij2.F((jLongValue19 << 1) ^ (jLongValue19 >> 63));
                        return iF2 + iE2 + i;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static void d(ij2 ij2Var, qzk qzkVar, Object obj, Object obj2) throws kj2 {
        o0l.b(ij2Var, (q5l) qzkVar.t, 1, obj);
        o0l.b(ij2Var, (q5l) qzkVar.u, 2, obj2);
    }

    public final int a(int i, Object obj, Object obj2) {
        int iE = ij2.E(i << 3);
        int iB = b(this.a, obj, obj2);
        return q8k.e(iB, iB, iE);
    }

    public final qzk c() {
        return this.a;
    }
}
