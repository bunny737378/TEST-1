package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fj8 {
    public final ai2 a;

    public fj8(gbk gbkVar, kbk kbkVar, zpb zpbVar) {
        this.a = new ai2((Object) gbkVar, (Object) kbkVar, (Object) zpbVar, (byte) 23);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0113  */
    /* JADX WARN: Code duplicated, block: B:45:0x011c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0122  */
    /* JADX WARN: Code duplicated, block: B:48:0x0132  */
    /* JADX WARN: Code duplicated, block: B:49:0x0143  */
    /* JADX WARN: Code duplicated, block: B:51:0x014b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0153  */
    /* JADX WARN: Code duplicated, block: B:54:0x0160  */
    /* JADX WARN: Code duplicated, block: B:55:0x016c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0170  */
    /* JADX WARN: Code duplicated, block: B:59:0x017e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0186  */
    /* JADX WARN: Code duplicated, block: B:62:0x018a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0197  */
    /* JADX WARN: Code duplicated, block: B:65:0x019b  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01df  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01fc  */
    public static int a(ai2 ai2Var, Object obj, Object obj2) {
        int i;
        int iN;
        int iH;
        int i2;
        kbk kbkVar;
        int iG;
        int iN2;
        int iH2;
        gbk gbkVar = (gbk) ai2Var.t;
        int i3 = ra5.c;
        int i4 = 1;
        int iG2 = bz.g(1);
        ibk ibkVar = obk.v;
        if (gbkVar == ibkVar) {
            iG2 <<= 1;
        }
        Object obj3 = null;
        switch (gbkVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue << 1) ^ (iIntValue >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue << 1) ^ (jLongValue >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 1:
                ((Float) obj).getClass();
                i = 4;
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue2 << 1) ^ (iIntValue2 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue2 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue2 << 1) ^ (jLongValue2 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 2:
                i = bz.i(((Long) obj).longValue());
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue3 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue3 << 1) ^ (iIntValue3 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue3 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue3 << 1) ^ (jLongValue3 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 3:
                i = bz.i(((Long) obj).longValue());
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue4 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue4 << 1) ^ (iIntValue4 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue4 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue4 << 1) ^ (jLongValue4 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 4:
                i = bz.i(((Integer) obj).intValue());
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue5 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue5 << 1) ^ (iIntValue5 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue5 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue5 << 1) ^ (jLongValue5 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 5:
                ((Long) obj).getClass();
                i = 8;
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue6 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue6 << 1) ^ (iIntValue6 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue6 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue6 << 1) ^ (jLongValue6 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 6:
                ((Integer) obj).getClass();
                i = 4;
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue7 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue7 << 1) ^ (iIntValue7 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue7 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue7 << 1) ^ (jLongValue7 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 7:
                ((Boolean) obj).getClass();
                i = 1;
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue8 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue8 << 1) ^ (iIntValue8 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue8 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue8 << 1) ^ (jLongValue8 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 8:
                if (obj instanceof st1) {
                    iN = ((st1) obj).size();
                    iH = bz.h(iN);
                } else {
                    iN = uvi.a.N((String) obj);
                    iH = bz.h(iN);
                }
                i = iN + iH;
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue9 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue9 << 1) ^ (iIntValue9 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue9 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue9 << 1) ^ (jLongValue9 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 9:
                i = ((rv5) ((p2) obj)).a(null);
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue10 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue10 << 1) ^ (iIntValue10 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue10 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue10 << 1) ^ (jLongValue10 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 10:
                if (obj instanceof p67) {
                    obj3.getClass();
                    throw null;
                }
                iN = ((rv5) ((p2) obj)).a(null);
                iH = bz.h(iN);
                i = iN + iH;
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue11 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue11 << 1) ^ (iIntValue11 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue11 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue11 << 1) ^ (jLongValue11 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 11:
                if (obj instanceof st1) {
                    iN = ((st1) obj).size();
                    iH = bz.h(iN);
                } else {
                    iN = ((byte[]) obj).length;
                    iH = bz.h(iN);
                }
                i = iN + iH;
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue12 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue12 << 1) ^ (iIntValue12 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue12 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue12 << 1) ^ (jLongValue12 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 12:
                i = bz.h(((Integer) obj).intValue());
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue13 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue13 << 1) ^ (iIntValue13 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue13 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue13 << 1) ^ (jLongValue13 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                i = bz.i(((Integer) obj).intValue());
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue14 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue14 << 1) ^ (iIntValue14 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue14 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue14 << 1) ^ (jLongValue14 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 14:
                ((Integer) obj).getClass();
                i = 4;
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue15 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue15 << 1) ^ (iIntValue15 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue15 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue15 << 1) ^ (jLongValue15 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 15:
                ((Long) obj).getClass();
                i = 8;
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue16 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue16 << 1) ^ (iIntValue16 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue16 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue16 << 1) ^ (jLongValue16 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 16:
                int iIntValue17 = ((Integer) obj).intValue();
                i = bz.h((iIntValue17 << 1) ^ (iIntValue17 >> 31));
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue18 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue18 << 1) ^ (iIntValue18 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue17 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue17 << 1) ^ (jLongValue17 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 17:
                long jLongValue18 = ((Long) obj).longValue();
                i = bz.i((jLongValue18 << 1) ^ (jLongValue18 >> 63));
                i2 = i + iG2;
                kbkVar = (kbk) ai2Var.u;
                iG = bz.g(2);
                if (kbkVar == ibkVar) {
                    iG <<= 1;
                }
                switch (kbkVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 1:
                        ((Float) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 2:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 3:
                        i4 = bz.i(((Long) obj2).longValue());
                        return i4 + iG + i2;
                    case 4:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 5:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 6:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i4 + iG + i2;
                    case 8:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = uvi.a.N((String) obj2);
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 9:
                        i4 = ((rv5) ((p2) obj2)).a(null);
                        return i4 + iG + i2;
                    case 10:
                        if (!(obj2 instanceof p67)) {
                            obj3.getClass();
                            throw null;
                        }
                        iN2 = ((rv5) ((p2) obj2)).a(null);
                        iH2 = bz.h(iN2);
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 11:
                        if (obj2 instanceof st1) {
                            iN2 = ((st1) obj2).size();
                            iH2 = bz.h(iN2);
                        } else {
                            iN2 = ((byte[]) obj2).length;
                            iH2 = bz.h(iN2);
                        }
                        i4 = iH2 + iN2;
                        return i4 + iG + i2;
                    case 12:
                        i4 = bz.h(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = bz.i(((Integer) obj2).intValue());
                        return i4 + iG + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        i4 = 4;
                        return i4 + iG + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        i4 = 8;
                        return i4 + iG + i2;
                    case 16:
                        int iIntValue19 = ((Integer) obj2).intValue();
                        i4 = bz.h((iIntValue19 << 1) ^ (iIntValue19 >> 31));
                        return i4 + iG + i2;
                    case 17:
                        long jLongValue19 = ((Long) obj2).longValue();
                        i4 = bz.i((jLongValue19 << 1) ^ (jLongValue19 >> 63));
                        return i4 + iG + i2;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}
