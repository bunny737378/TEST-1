package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class lzk {
    public static final lzk c = new lzk(100);
    public static final rx6 d;
    public final EnumMap a;
    public final int b;

    static {
        rx6 qsfVar;
        int i = rx6.u;
        qgl.v(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        kzk[] kzkVarArrValues = kzk.values();
        int length = kzkVarArrValues.length;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        while (i2 < length) {
            String str = kzkVarArrValues[i2].q;
            int iB = qx6.b(objArrCopyOf.length, i3 + 1);
            if (iB > objArrCopyOf.length || z) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB);
                z = false;
            }
            objArrCopyOf[i3] = str;
            i2++;
            i3++;
        }
        if (i3 == 0) {
            qsfVar = j2d.B;
        } else if (i3 != 1) {
            qsfVar = rx6.o(i3, objArrCopyOf);
            qsfVar.size();
        } else {
            Object obj = objArrCopyOf[0];
            Objects.requireNonNull(obj);
            qsfVar = new qsf(obj);
        }
        d = qsfVar;
    }

    public lzk(int i) {
        EnumMap enumMap = new EnumMap(kzk.class);
        this.a = enumMap;
        kzk kzkVar = kzk.t;
        izk izkVar = izk.t;
        enumMap.put(kzkVar, izkVar);
        enumMap.put(kzk.u, izkVar);
        this.b = i;
    }

    public static String a(int i) {
        if (i == -30) {
            return "TCF";
        }
        if (i == -20) {
            return "API";
        }
        if (i == -10) {
            return "MANIFEST";
        }
        if (i == 0) {
            return "1P_API";
        }
        if (i == 30) {
            return "1P_INIT";
        }
        if (i != 90) {
            return i != 100 ? "OTHER" : "UNKNOWN";
        }
        return "REMOTE_CONFIG";
    }

    public static lzk b(int i, Bundle bundle) {
        if (bundle == null) {
            return new lzk(i);
        }
        EnumMap enumMap = new EnumMap(kzk.class);
        for (kzk kzkVar : jzk.STORAGE.q) {
            enumMap.put(kzkVar, d(bundle.getString(kzkVar.q)));
        }
        return new lzk(enumMap, i);
    }

    public static lzk c(int i, String str) {
        EnumMap enumMap = new EnumMap(kzk.class);
        kzk[] kzkVarArr = jzk.STORAGE.q;
        for (int i2 = 0; i2 < kzkVarArr.length; i2++) {
            String str2 = str == null ? "" : str;
            kzk kzkVar = kzkVarArr[i2];
            int i3 = i2 + 2;
            if (i3 < str2.length()) {
                enumMap.put(kzkVar, e(str2.charAt(i3)));
            } else {
                enumMap.put(kzkVar, izk.t);
            }
        }
        return new lzk(enumMap, i);
    }

    public static izk d(String str) {
        izk izkVar = izk.t;
        if (str == null) {
            return izkVar;
        }
        if (str.equals("granted")) {
            return izk.w;
        }
        return str.equals("denied") ? izk.v : izkVar;
    }

    public static izk e(char c2) {
        if (c2 == '+') {
            return izk.u;
        }
        if (c2 != '0') {
            return c2 != '1' ? izk.t : izk.w;
        }
        return izk.v;
    }

    public static char h(izk izkVar) {
        if (izkVar == null) {
            return '-';
        }
        int iOrdinal = izkVar.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal == 3 ? '1' : '-';
        }
        return '0';
    }

    public static boolean l(int i, int i2) {
        int i3 = -30;
        if (i == -20) {
            if (i2 == -30) {
                return true;
            }
            i = -20;
        }
        if (i != -30) {
            i3 = i;
        } else if (i2 == -20) {
            return true;
        }
        return i3 == i2 || i < i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lzk) {
            lzk lzkVar = (lzk) obj;
            for (kzk kzkVar : jzk.STORAGE.q) {
                if (this.a.get(kzkVar) == lzkVar.a.get(kzkVar)) {
                }
            }
            if (this.b == lzkVar.b) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    public final String f() {
        int iOrdinal;
        StringBuilder sb = new StringBuilder("G1");
        for (kzk kzkVar : jzk.STORAGE.q) {
            izk izkVar = (izk) this.a.get(kzkVar);
            char c2 = '-';
            if (izkVar != null && (iOrdinal = izkVar.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c2 = '1';
                } else if (iOrdinal == 2) {
                    c2 = '0';
                } else if (iOrdinal == 3) {
                    c2 = '1';
                }
            }
            sb.append(c2);
        }
        return sb.toString();
    }

    public final String g() {
        StringBuilder sb = new StringBuilder("G1");
        for (kzk kzkVar : jzk.STORAGE.q) {
            sb.append(h((izk) this.a.get(kzkVar)));
        }
        return sb.toString();
    }

    public final int hashCode() {
        Iterator it = this.a.values().iterator();
        int iHashCode = this.b * 17;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((izk) it.next()).hashCode();
        }
        return iHashCode;
    }

    public final boolean i(kzk kzkVar) {
        return ((izk) this.a.get(kzkVar)) != izk.v;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    public final lzk j(lzk lzkVar) {
        EnumMap enumMap = new EnumMap(kzk.class);
        for (kzk kzkVar : jzk.STORAGE.q) {
            izk izkVar = (izk) this.a.get(kzkVar);
            izk izkVar2 = (izk) lzkVar.a.get(kzkVar);
            if (izkVar == null) {
                izkVar = izkVar2;
            } else if (izkVar2 != null) {
                izk izkVar3 = izk.t;
                if (izkVar == izkVar3) {
                    izkVar = izkVar2;
                } else if (izkVar2 != izkVar3) {
                    izk izkVar4 = izk.u;
                    if (izkVar == izkVar4) {
                        izkVar = izkVar2;
                    } else if (izkVar2 != izkVar4) {
                        izk izkVar5 = izk.v;
                        izkVar = (izkVar == izkVar5 || izkVar2 == izkVar5) ? izkVar5 : izk.w;
                    }
                }
            }
            if (izkVar != null) {
                enumMap.put(kzkVar, izkVar);
            }
        }
        return new lzk(enumMap, 100);
    }

    public final lzk k(lzk lzkVar) {
        EnumMap enumMap = new EnumMap(kzk.class);
        for (kzk kzkVar : jzk.STORAGE.q) {
            izk izkVar = (izk) this.a.get(kzkVar);
            if (izkVar == izk.t) {
                izkVar = (izk) lzkVar.a.get(kzkVar);
            }
            if (izkVar != null) {
                enumMap.put(kzkVar, izkVar);
            }
        }
        return new lzk(enumMap, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(a(this.b));
        for (kzk kzkVar : jzk.STORAGE.q) {
            sb.append(',');
            sb.append(kzkVar.q);
            sb.append('=');
            izk izkVar = (izk) this.a.get(kzkVar);
            if (izkVar == null) {
                izkVar = izk.t;
            }
            sb.append(izkVar);
        }
        return sb.toString();
    }

    public lzk(EnumMap enumMap, int i) {
        EnumMap enumMap2 = new EnumMap(kzk.class);
        this.a = enumMap2;
        enumMap2.putAll(enumMap);
        this.b = i;
    }
}
