package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class bki {
    public static final Object[] a = new Object[0];
    public static final az5 b = new az5(0);
    public static final l3b c = new l3b();
    public static final n4i d = new n4i(8);
    public static volatile ActivityInfo e;
    public static volatile boolean f;
    public static dvg g;

    public static final yb3 B(ugd ugdVar, boolean z, la3 la3Var) {
        if (!ugdVar.j()) {
            da3 da3Var = ugdVar.a;
            if (da3Var != null) {
                return da3Var.q;
            }
            e77.X("coroutineScope");
            throw null;
        }
        if (la3Var.s().R(ofi.q) != null) {
            w46.o();
            return null;
        }
        if (z) {
            yb3 yb3Var = ugdVar.b;
            if (yb3Var != null) {
                return yb3Var;
            }
            e77.X("transactionContext");
            throw null;
        }
        da3 da3Var2 = ugdVar.a;
        if (da3Var2 != null) {
            return da3Var2.q;
        }
        e77.X("coroutineScope");
        throw null;
    }

    public static final Object C(t3a t3aVar, qpb qpbVar, Serializable serializable) {
        t3aVar.getClass();
        qpbVar.getClass();
        Object objC = t3aVar.c(qpbVar);
        return objC == null ? serializable : objC;
    }

    public static pjc D() {
        pjc pjcVar = pjc.v;
        if (pjcVar != null) {
            return pjcVar;
        }
        throw new at3("There is no singleton instance. Make sure you configure Purchases before trying to get the default instance. More info here: https://errors.rev.cat/configuring-sdk", (byte) 8);
    }

    public static String E(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return "TRuntime.".concat(str);
        }
        String strConcat = "TRuntime.".concat(str);
        return strConcat.length() > 23 ? strConcat.substring(0, 23) : strConcat;
    }

    public static final boolean F(b40 b40Var) {
        int length = b40Var.t.length();
        List list = b40Var.q;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                a40 a40Var = (a40) list.get(i);
                if ((a40Var.a instanceof pv7) && c40.b(0, length, a40Var.b, a40Var.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean G(jhd jhdVar) {
        jhdVar.getClass();
        z04 z04VarB = bv3.b(1.0f);
        return N(jhdVar.a.h(4575657222473777152L, z04VarB)) && N(jhdVar.b.h(4575657222473777152L, z04VarB)) && N(jhdVar.c.h(4575657222473777152L, z04VarB)) && N(jhdVar.d.h(4575657222473777152L, z04VarB));
    }

    public static yr6 H(long j, uu5 uu5Var, int i) {
        yr6 yr6Var;
        long jE = (i & 1) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j;
        long jE2 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
        long jC = wl2.c(0.38f, -4294967296L);
        cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
        long j2 = ((wl2) uu5Var.k(a73.a)).a;
        yr6 yr6Var2 = cn2Var.h0;
        if (yr6Var2 == null) {
            yr6 yr6Var3 = new yr6(0L, j2, 0L, wl2.c(0.38f, j2));
            cn2Var.h0 = yr6Var3;
            yr6Var = yr6Var3;
        } else {
            yr6Var = yr6Var2;
        }
        return yr6Var.a(jE, -4294967296L, jE2, jC);
    }

    public static int I(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        if (i == 512) {
            return 9;
        }
        ds.i(bjb.C(i, "type needs to be >= FIRST and <= LAST, type="));
        return 0;
    }

    public static final boolean J(d8e d8eVar) {
        w7e w7eVarK = d8eVar.k();
        return w7eVarK.q.c(i8e.C);
    }

    public static boolean K(int i, Object obj) {
        int iD;
        if (obj instanceof qt5) {
            if (obj instanceof eu5) {
                iD = ((eu5) obj).d();
            } else if (obj instanceof et5) {
                iD = 0;
            } else if (obj instanceof gt5) {
                iD = 1;
            } else if (obj instanceof ut5) {
                iD = 2;
            } else if (obj instanceof vt5) {
                iD = 3;
            } else if (obj instanceof wt5) {
                iD = 4;
            } else if (obj instanceof xt5) {
                iD = 5;
            } else if (obj instanceof yt5) {
                iD = 6;
            } else if (obj instanceof zt5) {
                iD = 7;
            } else if (obj instanceof au5) {
                iD = 8;
            } else if (obj instanceof bu5) {
                iD = 9;
            } else if (obj instanceof ft5) {
                iD = 10;
            } else if (obj instanceof ht5) {
                iD = 11;
            } else if (obj instanceof jt5) {
                iD = 13;
            } else if (obj instanceof kt5) {
                iD = 14;
            } else if (obj instanceof lt5) {
                iD = 15;
            } else if (obj instanceof mt5) {
                iD = 16;
            } else if (obj instanceof nt5) {
                iD = 17;
            } else if (obj instanceof ot5) {
                iD = 18;
            } else if (obj instanceof pt5) {
                iD = 19;
            } else if (obj instanceof rt5) {
                iD = 20;
            } else {
                iD = obj instanceof st5 ? 21 : -1;
            }
            if (iD == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean L(Object obj) {
        if (obj instanceof Map.Entry) {
            return !(obj instanceof zc7) || (obj instanceof cd7);
        }
        return false;
    }

    public static final boolean M(ArrayList arrayList) {
        return !arrayList.isEmpty();
    }

    public static final boolean N(float f2) {
        return Math.abs(f2) <= Float.MAX_VALUE && f2 <= 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x016d A[LOOP:5: B:100:0x016b->B:101:0x016d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:104:0x0183  */
    /* JADX WARN: Code duplicated, block: B:106:0x018f  */
    /* JADX WARN: Code duplicated, block: B:112:0x01aa A[LOOP:7: B:111:0x01a8->B:112:0x01aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:122:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:142:0x0232  */
    /* JADX WARN: Code duplicated, block: B:144:0x0236  */
    /* JADX WARN: Code duplicated, block: B:146:0x023a  */
    /* JADX WARN: Code duplicated, block: B:148:0x023e  */
    /* JADX WARN: Code duplicated, block: B:149:0x0240  */
    /* JADX WARN: Code duplicated, block: B:150:0x0243  */
    /* JADX WARN: Code duplicated, block: B:151:0x0246  */
    /* JADX WARN: Code duplicated, block: B:153:0x0249  */
    /* JADX WARN: Code duplicated, block: B:154:0x024b  */
    /* JADX WARN: Code duplicated, block: B:159:0x0259 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x025b  */
    /* JADX WARN: Code duplicated, block: B:163:0x0267 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x0269  */
    /* JADX WARN: Code duplicated, block: B:166:0x027c  */
    /* JADX WARN: Code duplicated, block: B:198:0x02aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x02aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0224 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0292 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x028e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x028a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0166 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x01a3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x009c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0123  */
    /* JADX WARN: Code duplicated, block: B:86:0x012d  */
    /* JADX WARN: Code duplicated, block: B:92:0x013e  */
    /* JADX WARN: Code duplicated, block: B:94:0x014e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0156  */
    public static long O(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        int i6;
        int i7;
        int i8;
        long j2;
        char cCharAt;
        yk4 yk4Var;
        char cCharAt2;
        yk4 yk4Var2;
        long jE;
        int i9;
        int iMin;
        int i10;
        int i11;
        int i12;
        int iMin2;
        int i13;
        int i14;
        int i15;
        int i16;
        double d2;
        long jS;
        char cCharAt3;
        int i17;
        char cCharAt4;
        char cCharAt5;
        char cCharAt6;
        wf8 wf8Var;
        int i18;
        char cCharAt7;
        int i19;
        if (str.length() == 0) {
            ds.i("The string is empty");
            return 0L;
        }
        char cCharAt8 = str.charAt(0);
        int i20 = 1;
        char c2 = '-';
        char c3 = '+';
        if (cCharAt8 != '+') {
            i2 = cCharAt8 != '-' ? 0 : 1;
            i = i2;
        } else {
            i = 0;
            i2 = 1;
        }
        if (str.length() <= i2) {
            ds.i("No components");
            return 0L;
        }
        if (str.charAt(i2) != 'P') {
            ds.i("");
            return 0L;
        }
        int i21 = i2 + 1;
        if (i21 == str.length()) {
            ds.i("");
            return 0L;
        }
        int i22 = 0;
        yk4 yk4Var3 = null;
        long jF = 0;
        long j3 = 0;
        while (i21 < str.length()) {
            char cCharAt9 = str.charAt(i21);
            if (cCharAt9 != 'T') {
                wf8 wf8Var2 = wf8.d;
                ck7.x();
                wf8 wf8Var3 = wf8.d;
                if (wf8Var3.a) {
                    i3 = i20;
                    char cCharAt10 = str.charAt(i21);
                    if (cCharAt10 == c3) {
                        i4 = i21 + 1;
                        i5 = i3;
                    } else if (cCharAt10 == c2) {
                        i4 = i21 + 1;
                        i5 = -1;
                    }
                    while (i4 < str.length() && str.charAt(i4) == '0') {
                        i4++;
                    }
                    j = 0;
                    while (true) {
                        if (i4 < str.length()) {
                            cCharAt6 = str.charAt(i4);
                            wf8Var = wf8Var3;
                            if ('0' > cCharAt6 && cCharAt6 < ':') {
                                i18 = cCharAt6 - '0';
                                if (j <= wf8Var.b) {
                                    if (j == wf8Var.b) {
                                        i19 = i;
                                        if (i18 > wf8Var.c) {
                                            i7 = i19;
                                        }
                                    } else {
                                        i19 = i;
                                    }
                                    int i23 = i19;
                                    j = (j << 3) + (j << i3) + ((long) i18);
                                    i4++;
                                    wf8Var3 = wf8Var;
                                    i21 = i21;
                                    i = i23;
                                } else {
                                    i7 = i;
                                }
                                int i24 = i21;
                                while (i4 < str.length() && '0' <= (cCharAt7 = str.charAt(i4)) && cCharAt7 < ':') {
                                    i4++;
                                }
                                if (i4 != str.length()) {
                                    if (i4 != i24 + ((cCharAt9 == '+' || cCharAt9 == '-') ? i3 : 0)) {
                                        wf8 wf8Var4 = wf8.d;
                                        j = 4611686018427387903L;
                                        j2 = j;
                                        cCharAt = str.charAt(i4);
                                        yk4Var = yk4.SECONDS;
                                        if (cCharAt == '.') {
                                            i9 = i4 + 1;
                                            iMin = Math.min(i4 + 7, str.length());
                                            i11 = 0;
                                            for (i10 = i9; i10 < iMin; i10++) {
                                                cCharAt5 = str.charAt(i10);
                                                if ('0' <= cCharAt5 || cCharAt5 >= ':') {
                                                    for (i12 = 0; i12 < 6 - (i10 - i9); i12++) {
                                                        i11 = (i11 << 1) + (i11 << 3);
                                                    }
                                                    iMin2 = Math.min(i10 + 9, str.length());
                                                    i13 = i10;
                                                    i14 = 0;
                                                    while (true) {
                                                        if (i13 < iMin2) {
                                                            i17 = iMin2;
                                                            cCharAt4 = str.charAt(i13);
                                                            i15 = i13;
                                                            if ('0' > cCharAt4 && cCharAt4 < ':') {
                                                                i14 = (cCharAt4 - '0') + (i14 << 3) + (i14 << 1);
                                                                i13 = i15 + 1;
                                                                iMin2 = i17;
                                                            }
                                                        } else {
                                                            i15 = i13;
                                                        }
                                                    }
                                                    for (i16 = 0; i16 < 9 - (i15 - i10); i16++) {
                                                        i14 = (i14 << 1) + (i14 << 3);
                                                    }
                                                    i4 = i15;
                                                    while (i4 < str.length() && '0' <= (cCharAt3 = str.charAt(i4)) && cCharAt3 < ':') {
                                                        i4++;
                                                    }
                                                    if (i4 != i9 || i4 == str.length() || str.charAt(i4) != 'S') {
                                                        ds.i("");
                                                        return 0L;
                                                    }
                                                    long j4 = (((long) i11) * 1000000000) + ((long) i14);
                                                    long j5 = i5;
                                                    double d3 = j4;
                                                    switch (yk4Var.ordinal()) {
                                                        case 0:
                                                            d2 = 1.0E-15d;
                                                            jS = ul8.S(d3 * d2);
                                                            break;
                                                        case 1:
                                                            d2 = 1.0E-12d;
                                                            jS = ul8.S(d3 * d2);
                                                            break;
                                                        case 2:
                                                            d2 = 1.0E-9d;
                                                            jS = ul8.S(d3 * d2);
                                                            break;
                                                        case 3:
                                                            d2 = 1.0E-6d;
                                                            jS = ul8.S(d3 * d2);
                                                            break;
                                                        case 4:
                                                            d2 = 6.0E-5d;
                                                            jS = ul8.S(d3 * d2);
                                                            break;
                                                        case 5:
                                                            d2 = 0.0036d;
                                                            jS = ul8.S(d3 * d2);
                                                            break;
                                                        case 6:
                                                            d2 = 0.0864d;
                                                            jS = ul8.S(d3 * d2);
                                                            break;
                                                        default:
                                                            qp3.i("Unknown unit: ", yk4Var);
                                                            jS = 0;
                                                            break;
                                                    }
                                                    j3 = jS * j5;
                                                } else {
                                                    i11 = (cCharAt5 - '0') + (i11 << 3) + (i11 << 1);
                                                }
                                            }
                                            while (i12 < 6 - (i10 - i9)) {
                                                i11 = (i11 << 1) + (i11 << 3);
                                            }
                                            iMin2 = Math.min(i10 + 9, str.length());
                                            i13 = i10;
                                            i14 = 0;
                                            while (true) {
                                                if (i13 < iMin2) {
                                                    i17 = iMin2;
                                                    cCharAt4 = str.charAt(i13);
                                                    i15 = i13;
                                                    if ('0' > cCharAt4) {
                                                    }
                                                } else {
                                                    i15 = i13;
                                                }
                                                i14 = (cCharAt4 - '0') + (i14 << 3) + (i14 << 1);
                                                i13 = i15 + 1;
                                                iMin2 = i17;
                                            }
                                            while (i16 < 9 - (i15 - i10)) {
                                                i14 = (i14 << 1) + (i14 << 3);
                                            }
                                            i4 = i15;
                                            while (i4 < str.length()) {
                                                i4++;
                                            }
                                            if (i4 != i9) {
                                            }
                                            ds.i("");
                                            return 0L;
                                        }
                                        cCharAt2 = str.charAt(i4);
                                        yk4Var2 = yk4.DAYS;
                                        if (cCharAt2 == 'D') {
                                            yk4Var = yk4Var2;
                                        } else if (cCharAt2 == 'H') {
                                            yk4Var = yk4.HOURS;
                                        } else if (cCharAt2 == 'M') {
                                            yk4Var = yk4.MINUTES;
                                        } else if (cCharAt2 != 'S') {
                                            yk4Var = null;
                                        }
                                        if (yk4Var == null) {
                                            throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i4));
                                        }
                                        if (yk4Var3 == null && yk4Var3.compareTo(yk4Var) <= 0) {
                                            ds.i("Unexpected order of duration components");
                                            return 0L;
                                        }
                                        if (yk4Var == yk4Var2) {
                                            if (i22 != 0) {
                                                ds.i("");
                                                return 0L;
                                            }
                                            jF = ick.F(j2, yk4Var) * ((long) i5);
                                        } else {
                                            if (i22 == 0) {
                                                ds.i("");
                                                return 0L;
                                            }
                                            jE = e(jF, ick.F(j2, yk4Var) * ((long) i5));
                                            if (jE == 9223372036854759646L) {
                                                ds.i("");
                                                return 0L;
                                            }
                                            jF = jE;
                                        }
                                        i21 = i4 + 1;
                                        yk4Var3 = yk4Var;
                                        i20 = i3;
                                        i = i7;
                                        c2 = '-';
                                        c3 = '+';
                                    }
                                }
                                ds.i("");
                                return 0L;
                            }
                        }
                        i6 = i21;
                        i7 = i;
                        if (i4 == str.length()) {
                            if (cCharAt9 != '+' || cCharAt9 == '-') {
                                i8 = i3;
                            } else {
                                i8 = 0;
                            }
                            if (i4 == i6 + i8) {
                            }
                            j2 = j;
                            cCharAt = str.charAt(i4);
                            yk4Var = yk4.SECONDS;
                            if (cCharAt == '.') {
                                i9 = i4 + 1;
                                iMin = Math.min(i4 + 7, str.length());
                                i11 = 0;
                                while (i10 < iMin) {
                                    cCharAt5 = str.charAt(i10);
                                    if ('0' <= cCharAt5) {
                                    }
                                    while (i12 < 6 - (i10 - i9)) {
                                        i11 = (i11 << 1) + (i11 << 3);
                                    }
                                    iMin2 = Math.min(i10 + 9, str.length());
                                    i13 = i10;
                                    i14 = 0;
                                    while (true) {
                                        if (i13 < iMin2) {
                                            i17 = iMin2;
                                            cCharAt4 = str.charAt(i13);
                                            i15 = i13;
                                            if ('0' > cCharAt4) {
                                            }
                                        } else {
                                            i15 = i13;
                                        }
                                        i14 = (cCharAt4 - '0') + (i14 << 3) + (i14 << 1);
                                        i13 = i15 + 1;
                                        iMin2 = i17;
                                    }
                                    while (i16 < 9 - (i15 - i10)) {
                                        i14 = (i14 << 1) + (i14 << 3);
                                    }
                                    i4 = i15;
                                    while (i4 < str.length()) {
                                        i4++;
                                    }
                                    if (i4 != i9) {
                                    }
                                    ds.i("");
                                    return 0L;
                                }
                                while (i12 < 6 - (i10 - i9)) {
                                    i11 = (i11 << 1) + (i11 << 3);
                                }
                                iMin2 = Math.min(i10 + 9, str.length());
                                i13 = i10;
                                i14 = 0;
                                while (true) {
                                    if (i13 < iMin2) {
                                        i17 = iMin2;
                                        cCharAt4 = str.charAt(i13);
                                        i15 = i13;
                                        if ('0' > cCharAt4) {
                                        }
                                    } else {
                                        i15 = i13;
                                    }
                                    i14 = (cCharAt4 - '0') + (i14 << 3) + (i14 << 1);
                                    i13 = i15 + 1;
                                    iMin2 = i17;
                                }
                                while (i16 < 9 - (i15 - i10)) {
                                    i14 = (i14 << 1) + (i14 << 3);
                                }
                                i4 = i15;
                                while (i4 < str.length()) {
                                    i4++;
                                }
                                if (i4 != i9) {
                                }
                                ds.i("");
                                return 0L;
                            }
                            cCharAt2 = str.charAt(i4);
                            yk4Var2 = yk4.DAYS;
                            if (cCharAt2 == 'D') {
                                yk4Var = yk4Var2;
                            } else if (cCharAt2 == 'H') {
                                yk4Var = yk4.HOURS;
                            } else if (cCharAt2 == 'M') {
                                yk4Var = yk4.MINUTES;
                            } else if (cCharAt2 != 'S') {
                                yk4Var = null;
                            }
                            if (yk4Var == null) {
                                throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i4));
                            }
                            if (yk4Var3 == null) {
                            }
                            if (yk4Var == yk4Var2) {
                                if (i22 != 0) {
                                    ds.i("");
                                    return 0L;
                                }
                                jF = ick.F(j2, yk4Var) * ((long) i5);
                            } else {
                                if (i22 == 0) {
                                    ds.i("");
                                    return 0L;
                                }
                                jE = e(jF, ick.F(j2, yk4Var) * ((long) i5));
                                if (jE == 9223372036854759646L) {
                                    ds.i("");
                                    return 0L;
                                }
                                jF = jE;
                            }
                            i21 = i4 + 1;
                            yk4Var3 = yk4Var;
                            i20 = i3;
                            i = i7;
                            c2 = '-';
                            c3 = '+';
                        }
                        ds.i("");
                        return 0L;
                    }
                }
                i3 = i20;
                i4 = i21;
                i5 = i3;
                while (i4 < str.length()) {
                    i4++;
                }
                j = 0;
                while (true) {
                    if (i4 < str.length()) {
                        cCharAt6 = str.charAt(i4);
                        wf8Var = wf8Var3;
                        if ('0' > cCharAt6) {
                        }
                    }
                    i6 = i21;
                    i7 = i;
                    if (i4 == str.length()) {
                        if (cCharAt9 != '+') {
                            i8 = i3;
                        } else {
                            i8 = i3;
                        }
                        if (i4 == i6 + i8) {
                        }
                        j2 = j;
                        cCharAt = str.charAt(i4);
                        yk4Var = yk4.SECONDS;
                        if (cCharAt == '.') {
                            i9 = i4 + 1;
                            iMin = Math.min(i4 + 7, str.length());
                            i11 = 0;
                            while (i10 < iMin) {
                                cCharAt5 = str.charAt(i10);
                                if ('0' <= cCharAt5) {
                                }
                                while (i12 < 6 - (i10 - i9)) {
                                    i11 = (i11 << 1) + (i11 << 3);
                                }
                                iMin2 = Math.min(i10 + 9, str.length());
                                i13 = i10;
                                i14 = 0;
                                while (true) {
                                    if (i13 < iMin2) {
                                        i17 = iMin2;
                                        cCharAt4 = str.charAt(i13);
                                        i15 = i13;
                                        if ('0' > cCharAt4) {
                                        }
                                    } else {
                                        i15 = i13;
                                    }
                                    i14 = (cCharAt4 - '0') + (i14 << 3) + (i14 << 1);
                                    i13 = i15 + 1;
                                    iMin2 = i17;
                                }
                                while (i16 < 9 - (i15 - i10)) {
                                    i14 = (i14 << 1) + (i14 << 3);
                                }
                                i4 = i15;
                                while (i4 < str.length()) {
                                    i4++;
                                }
                                if (i4 != i9) {
                                }
                                ds.i("");
                                return 0L;
                            }
                            while (i12 < 6 - (i10 - i9)) {
                                i11 = (i11 << 1) + (i11 << 3);
                            }
                            iMin2 = Math.min(i10 + 9, str.length());
                            i13 = i10;
                            i14 = 0;
                            while (true) {
                                if (i13 < iMin2) {
                                    i17 = iMin2;
                                    cCharAt4 = str.charAt(i13);
                                    i15 = i13;
                                    if ('0' > cCharAt4) {
                                    }
                                } else {
                                    i15 = i13;
                                }
                                i14 = (cCharAt4 - '0') + (i14 << 3) + (i14 << 1);
                                i13 = i15 + 1;
                                iMin2 = i17;
                            }
                            while (i16 < 9 - (i15 - i10)) {
                                i14 = (i14 << 1) + (i14 << 3);
                            }
                            i4 = i15;
                            while (i4 < str.length()) {
                                i4++;
                            }
                            if (i4 != i9) {
                            }
                            ds.i("");
                            return 0L;
                        }
                        cCharAt2 = str.charAt(i4);
                        yk4Var2 = yk4.DAYS;
                        if (cCharAt2 == 'D') {
                            yk4Var = yk4Var2;
                        } else if (cCharAt2 == 'H') {
                            yk4Var = yk4.HOURS;
                        } else if (cCharAt2 == 'M') {
                            yk4Var = yk4.MINUTES;
                        } else if (cCharAt2 != 'S') {
                            yk4Var = null;
                        }
                        if (yk4Var == null) {
                            throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i4));
                        }
                        if (yk4Var3 == null) {
                        }
                        if (yk4Var == yk4Var2) {
                            if (i22 != 0) {
                                ds.i("");
                                return 0L;
                            }
                            jF = ick.F(j2, yk4Var) * ((long) i5);
                        } else {
                            if (i22 == 0) {
                                ds.i("");
                                return 0L;
                            }
                            jE = e(jF, ick.F(j2, yk4Var) * ((long) i5));
                            if (jE == 9223372036854759646L) {
                                ds.i("");
                                return 0L;
                            }
                            jF = jE;
                        }
                        i21 = i4 + 1;
                        yk4Var3 = yk4Var;
                        i20 = i3;
                        i = i7;
                        c2 = '-';
                        c3 = '+';
                    }
                    ds.i("");
                    return 0L;
                    int i25 = i19;
                    j = (j << 3) + (j << i3) + ((long) i18);
                    i4++;
                    wf8Var3 = wf8Var;
                    i21 = i21;
                    i = i25;
                }
            } else {
                if (i22 != 0 || (i21 = i21 + 1) == str.length()) {
                    ds.i("");
                    return 0L;
                }
                i22 = i20;
            }
        }
        int i26 = i;
        long jH = uk4.h(e0(jF, yk4.MILLISECONDS), e0(j3, yk4.NANOSECONDS));
        return (i26 == 0 || jH == uk4.w) ? jH : uk4.k(jH);
    }

    public static final Object P(ugd ugdVar, boolean z, boolean z2, gt5 gt5Var) {
        ugdVar.getClass();
        ugdVar.a();
        if (!ugdVar.j() || ugdVar.k() || ugdVar.i.get() == null) {
            return X(new tm3(ugdVar, z, z2, gt5Var, (ja3) null));
        }
        ds.r("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object Q(ugd ugdVar, boolean z, boolean z2, gt5 gt5Var, la3 la3Var) {
        um3 um3Var;
        ugd ugdVar2;
        boolean z3;
        boolean z4;
        gt5 gt5Var2;
        if (la3Var instanceof um3) {
            um3Var = (um3) la3Var;
            int i = um3Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                um3Var.A = i - Integer.MIN_VALUE;
            } else {
                um3Var = new um3(la3Var);
            }
        } else {
            um3Var = new um3(la3Var);
        }
        um3 um3Var2 = um3Var;
        Object obj = um3Var2.z;
        int i2 = um3Var2.A;
        jc3 jc3Var = jc3.q;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    boolean z5 = um3Var2.y;
                    boolean z6 = um3Var2.x;
                    gt5 gt5Var3 = um3Var2.w;
                    ugd ugdVar3 = um3Var2.v;
                    d26.N(obj);
                    z4 = z5;
                    z3 = z6;
                    gt5Var2 = gt5Var3;
                    ugdVar2 = ugdVar3;
                } else if (i2 != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            d26.N(obj);
            return obj;
        }
        d26.N(obj);
        if (ugdVar.j() && ugdVar.m() && ugdVar.k()) {
            sm3 sm3Var = new sm3(z2, z, ugdVar, null, gt5Var, (byte) 1);
            um3Var2.A = 1;
            Object objQ = ugdVar.q(z, sm3Var, um3Var2);
            if (objQ != jc3Var) {
                return objQ;
            }
        } else {
            um3Var2.v = ugdVar;
            um3Var2.w = gt5Var;
            um3Var2.x = z;
            um3Var2.y = z2;
            um3Var2.A = 2;
            yb3 yb3VarB = B(ugdVar, z2, um3Var2);
            if (yb3VarB != jc3Var) {
                ugdVar2 = ugdVar;
                z3 = z;
                obj = yb3VarB;
                z4 = z2;
                gt5Var2 = gt5Var;
            }
        }
        tm3 tm3Var = new tm3((ja3) null, ugdVar2, z3, z4, gt5Var2);
        um3Var2.v = null;
        um3Var2.w = null;
        um3Var2.A = 3;
        Object objT = i53.T((yb3) obj, tm3Var, um3Var2);
        return objT == jc3Var ? jc3Var : objT;
    }

    public static final Object R(ArrayList arrayList) {
        return arrayList.remove(arrayList.size() - 1);
    }

    public static maa U(qyc qycVar) {
        int i = Integer.parseInt(qycVar.z(Long.MAX_VALUE));
        long j = Long.parseLong(qycVar.z(Long.MAX_VALUE));
        long j2 = Long.parseLong(qycVar.z(Long.MAX_VALUE));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i2 = Integer.parseInt(qycVar.z(Long.MAX_VALUE));
        for (int i3 = 0; i3 < i2; i3++) {
            String strZ = qycVar.z(Long.MAX_VALUE);
            int iT0 = xcg.T0(strZ, ':', 0, 6);
            if (iT0 == -1) {
                ds.g("Unexpected header: ".concat(strZ));
                return null;
            }
            String string = xcg.y1(strZ.substring(0, iT0)).toString();
            String strSubstring = strZ.substring(iT0 + 1);
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Object objU = linkedHashMap.get(lowerCase);
            if (objU == null) {
                objU = cg5.u(lowerCase, linkedHashMap);
            }
            ((List) objU).add(strSubstring);
        }
        return new maa(i, j, j2, new v9a(jk8.c0(linkedHashMap)), null, null);
    }

    public static final qgi V(znk znkVar, String str, uu5 uu5Var, int i, int i2) {
        int i3 = (i & 14) ^ 6;
        boolean z = true;
        boolean z2 = (i3 > 4 && uu5Var.g(znkVar)) || (i & 6) == 4;
        Object objT = uu5Var.T();
        Object obj = a13.a;
        ja3 ja3Var = null;
        if (z2 || objT == obj) {
            syf syfVarR = xw2.r();
            gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
            syf syfVarU = xw2.u(syfVarR);
            try {
                Object rgiVar = new rgi(znkVar, null);
                xw2.x(syfVarR, syfVarU, gt5VarE);
                uu5Var.t0(rgiVar);
                objT = rgiVar;
            } catch (Throwable th) {
                xw2.x(syfVarR, syfVarU, gt5VarE);
                throw th;
            }
        }
        qgi qgiVar = (qgi) objT;
        if (znkVar instanceof o5e) {
            uu5Var.i0(-1357398105);
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = jn4.B(uu5Var);
                uu5Var.t0(objT2);
            }
            Object obj2 = (hc3) objT2;
            boolean zI = uu5Var.i(obj2) | ((i3 > 4 && uu5Var.i(znkVar)) || (i & 6) == 4);
            Object objT3 = uu5Var.T();
            if (zI || objT3 == obj) {
                objT3 = new i2b(znkVar, obj2, (byte) 15);
                uu5Var.t0(objT3);
            }
            jn4.c(obj2, (gt5) objT3, uu5Var);
            o5e o5eVar = (o5e) znkVar;
            Object value = o5eVar.u.getValue();
            Object value2 = o5eVar.t.getValue();
            if ((i3 <= 4 || !uu5Var.i(znkVar)) && (i & 6) != 4) {
                z = false;
            }
            Object objT4 = uu5Var.T();
            if (z || objT4 == obj) {
                objT4 = new oy0(znkVar, ja3Var, (byte) 24);
                uu5Var.t0(objT4);
            }
            jn4.i(value, value2, (ut5) objT4, uu5Var);
            uu5Var.r(false);
        } else {
            uu5Var.i0(-1356407283);
            qgiVar.a(znkVar.s(), uu5Var, 0);
            uu5Var.r(false);
        }
        boolean zG = uu5Var.g(qgiVar);
        Object objT5 = uu5Var.T();
        if (zG || objT5 == obj) {
            objT5 = new iqd((Object) qgiVar, (byte) 17);
            uu5Var.t0(objT5);
        }
        jn4.c(qgiVar, (gt5) objT5, uu5Var);
        return qgiVar;
    }

    public static final boolean W(float f2) {
        return f2 > 0.0f && f2 < 1.0f;
    }

    public static final Object X(ut5 ut5Var) {
        Thread.interrupted();
        return bf3.b0(ip4.q, new vi(ut5Var, null, (byte) 16));
    }

    public static void Y(Context context) {
        context.getClass();
        mpa mpaVar = (mpa) new lpa(NotificationCheckWorker.class).b();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gckVarE.d("notification_check_once", y05.v, mpaVar);
        NotificationCheckWorker.p.getClass();
    }

    public static void Z(Context context) {
        context.getClass();
        ncb ncbVar = (ncb) ((mcb) new mcb(NotificationCheckWorker.class, 30L, TimeUnit.MINUTES).e(k31.q, 10000L, TimeUnit.MILLISECONDS)).b();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gckVarE.c("notification_check_periodic", x05.t, ncbVar);
        NotificationCheckWorker.p.getClass();
    }

    public static final void a(final m7a m7aVar, final a6a a6aVar, final epa epaVar, final et5 et5Var, final gt5 gt5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1578565081);
        byte b2 = 2;
        byte b3 = 4;
        int i2 = i | (uu5Var2.i(m7aVar) ? 4 : 2) | (uu5Var2.i(a6aVar) ? 32 : 16) | (uu5Var2.i(epaVar) ? 256 : 128) | (uu5Var2.i(et5Var) ? 2048 : 1024) | (uu5Var2.i(gt5Var) ? 16384 : 8192);
        if (uu5Var2.Y(i2 & 1, (i2 & 9363) != 9362)) {
            uu5Var2.d0();
            if ((i & 1) != 0 && !uu5Var2.D()) {
                uu5Var2.b0();
            }
            uu5Var2.s();
            wzi wziVarA = zl9.a(uu5Var2);
            zk4 zk4Var = zl9.a;
            final kie kieVar = (kie) d26.R(r1d.a(kie.class), wziVarA, null, (szi) uu5Var2.k(zk4Var), v76.I(wziVarA), uu5Var);
            final Resources resources = (Resources) uu5Var.k(st.c);
            boolean zG = uu5Var.g(m7aVar);
            Object objT = uu5Var.T();
            byte b4 = 3;
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new qge(new wc2(m7aVar, b2), new wc2(m7aVar, b4), new wc2(m7aVar, b3), new pd2(m7aVar, (byte) 0), new pd2(m7aVar, (byte) 1), new wc2(m7aVar, (byte) 5), new wc2(m7aVar, (byte) 6), new wc2(m7aVar, (byte) 7), new wc2(m7aVar, (byte) 0), new wc2(m7aVar, (byte) 1), new wc2(m7aVar, (byte) 8), new wc2(m7aVar, (byte) 11), new wc2(m7aVar, (byte) 12), new wc2(m7aVar, (byte) 13));
                uu5Var.t0(objT);
            }
            final qge qgeVar = (qge) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new xd2((byte) 2);
                uu5Var.t0(objT2);
            }
            xe8 xe8Var = xe8.T;
            Map mapSingletonMap = Collections.singletonMap(xe8Var.toString(), (gt5) objT2);
            mapSingletonMap.getClass();
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new xd2((byte) 4);
                uu5Var.t0(objT3);
            }
            ya6 ya6Var = ya6.E;
            Map mapSingletonMap2 = Collections.singletonMap(ya6Var.toString(), (gt5) objT3);
            mapSingletonMap2.getClass();
            LinkedHashMap linkedHashMapW = jk8.W(mapSingletonMap, mapSingletonMap2);
            Object objT4 = uu5Var.T();
            if (objT4 == jy1Var) {
                objT4 = new e00((byte) 14);
                uu5Var.t0(objT4);
            }
            pp6 pp6Var = pp6.G;
            Map mapSingletonMap3 = Collections.singletonMap(pp6Var.toString(), (ut5) objT4);
            mapSingletonMap3.getClass();
            final LinkedHashMap linkedHashMapW2 = jk8.W(linkedHashMapW, mapSingletonMap3);
            Object objT5 = uu5Var.T();
            if (objT5 == jy1Var) {
                objT5 = new xd2((byte) 5);
                uu5Var.t0(objT5);
            }
            Map mapSingletonMap4 = Collections.singletonMap(xe8Var.toString(), (gt5) objT5);
            mapSingletonMap4.getClass();
            Object objT6 = uu5Var.T();
            if (objT6 == jy1Var) {
                objT6 = new n3((byte) 26);
                uu5Var.t0(objT6);
            }
            Map mapSingletonMap5 = Collections.singletonMap(ya6Var.toString(), (gt5) objT6);
            mapSingletonMap5.getClass();
            LinkedHashMap linkedHashMapW3 = jk8.W(mapSingletonMap4, mapSingletonMap5);
            Object objT7 = uu5Var.T();
            if (objT7 == jy1Var) {
                objT7 = new e00((byte) 10);
                uu5Var.t0(objT7);
            }
            Map mapSingletonMap6 = Collections.singletonMap(pp6Var.toString(), (ut5) objT7);
            mapSingletonMap6.getClass();
            final LinkedHashMap linkedHashMapW4 = jk8.W(linkedHashMapW3, mapSingletonMap6);
            Object objT8 = uu5Var.T();
            if (objT8 == jy1Var) {
                objT8 = new n3((byte) 27);
                uu5Var.t0(objT8);
            }
            Map mapSingletonMap7 = Collections.singletonMap(xe8Var.toString(), (gt5) objT8);
            mapSingletonMap7.getClass();
            Object objT9 = uu5Var.T();
            if (objT9 == jy1Var) {
                objT9 = new n3((byte) 28);
                uu5Var.t0(objT9);
            }
            Map mapSingletonMap8 = Collections.singletonMap(ya6Var.toString(), (gt5) objT9);
            mapSingletonMap8.getClass();
            LinkedHashMap linkedHashMapW5 = jk8.W(mapSingletonMap7, mapSingletonMap8);
            Object objT10 = uu5Var.T();
            if (objT10 == jy1Var) {
                objT10 = new e00((byte) 11);
                uu5Var.t0(objT10);
            }
            Map mapSingletonMap9 = Collections.singletonMap(pp6Var.toString(), (ut5) objT10);
            mapSingletonMap9.getClass();
            final LinkedHashMap linkedHashMapW6 = jk8.W(linkedHashMapW5, mapSingletonMap9);
            Object objT11 = uu5Var.T();
            if (objT11 == jy1Var) {
                objT11 = new n3((byte) 29);
                uu5Var.t0(objT11);
            }
            Map mapSingletonMap10 = Collections.singletonMap(ya6Var.toString(), (gt5) objT11);
            mapSingletonMap10.getClass();
            Object objT12 = uu5Var.T();
            if (objT12 == jy1Var) {
                objT12 = new e00((byte) 12);
                uu5Var.t0(objT12);
            }
            Map mapSingletonMap11 = Collections.singletonMap(pp6Var.toString(), (ut5) objT12);
            mapSingletonMap11.getClass();
            final LinkedHashMap linkedHashMapW7 = jk8.W(mapSingletonMap10, mapSingletonMap11);
            hqe.a(null, ul8.N(1906187995, new vt5() { // from class: id2
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    eqe eqeVar = (eqe) obj;
                    uu5 uu5Var3 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    eqeVar.getClass();
                    byte b5 = 2;
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= uu5Var3.g(eqeVar) ? 4 : 2;
                    }
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                        ggc ggcVarA = fpe.a.a(eqeVar);
                        zk4 zk4Var2 = op2.c;
                        final m7a m7aVar2 = m7aVar;
                        boolean zI = uu5Var3.i(m7aVar2);
                        Object objT13 = uu5Var3.T();
                        jy1 jy1Var2 = a13.a;
                        if (zI || objT13 == jy1Var2) {
                            objT13 = new pd2(m7aVar2, b5);
                            uu5Var3.t0(objT13);
                        }
                        ggc ggcVarA2 = zk4Var2.a((gt5) objT13);
                        zk4 zk4Var3 = roc.a;
                        boolean zI2 = uu5Var3.i(m7aVar2);
                        Object objT14 = uu5Var3.T();
                        if (zI2 || objT14 == jy1Var2) {
                            objT14 = new pd2(m7aVar2, (byte) 3);
                            uu5Var3.t0(objT14);
                        }
                        ggc ggcVarA3 = zk4Var3.a((gt5) objT14);
                        zk4 zk4Var4 = up4.a;
                        boolean zI3 = uu5Var3.i(m7aVar2);
                        Object objT15 = uu5Var3.T();
                        if (zI3 || objT15 == jy1Var2) {
                            objT15 = new wc2(m7aVar2, (byte) 9);
                            uu5Var3.t0(objT15);
                        }
                        ggc[] ggcVarArr = {ggcVarA, ggcVarA2, ggcVarA3, zk4Var4.a((et5) objT15)};
                        final LinkedHashMap linkedHashMap = linkedHashMapW7;
                        final LinkedHashMap linkedHashMap2 = linkedHashMapW6;
                        final LinkedHashMap linkedHashMap3 = linkedHashMapW2;
                        final LinkedHashMap linkedHashMap4 = linkedHashMapW4;
                        final a6a a6aVar2 = a6aVar;
                        final epa epaVar2 = epaVar;
                        final et5 et5Var2 = et5Var;
                        final gt5 gt5Var2 = gt5Var;
                        final Resources resources2 = resources;
                        final qge qgeVar2 = qgeVar;
                        final kie kieVar2 = kieVar;
                        ick.d(ggcVarArr, ul8.N(-1390951909, new ut5() { // from class: td2
                            @Override // defpackage.ut5
                            public final Object p(Object obj4, Object obj5) {
                                uu5 uu5Var4 = (uu5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                byte b6 = 0;
                                byte b7 = 1;
                                final byte b8 = 2;
                                if (uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    final m7a m7aVar3 = m7aVar2;
                                    kzf kzfVar = m7aVar3.e;
                                    boolean zI4 = uu5Var4.i(m7aVar3);
                                    Object objT16 = uu5Var4.T();
                                    byte b9 = 10;
                                    jy1 jy1Var3 = a13.a;
                                    if (zI4 || objT16 == jy1Var3) {
                                        objT16 = new wc2(m7aVar3, b9);
                                        uu5Var4.t0(objT16);
                                    }
                                    et5 et5Var3 = (et5) objT16;
                                    fkd fkdVarZ = bf3.Z(uu5Var4);
                                    wzi wziVar = (wzi) uu5Var4.k(jd8.a);
                                    if (wziVar == null) {
                                        ds.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                                        return null;
                                    }
                                    Bundle bundleV = jn4.v((k3b[]) Arrays.copyOf(new k3b[0], 0));
                                    vg3 vg3VarI = v76.I(wziVar);
                                    szi sziVarA = wziVar instanceof q76 ? ((q76) wziVar).a() : wy3.b;
                                    Long lValueOf = Long.valueOf(uu5Var4.U);
                                    boolean zG2 = uu5Var4.g(wziVar) | uu5Var4.g(lValueOf);
                                    Object objT17 = uu5Var4.T();
                                    if (zG2 || objT17 == jy1Var3) {
                                        objT17 = new c0j(wziVar, lValueOf, bundleV, vg3VarI, sziVarA);
                                        uu5Var4.t0(objT17);
                                    }
                                    c0j c0jVar = (c0j) objT17;
                                    ss7 ss7VarH = ((ns7) uu5Var4.k(ua8.a)).h();
                                    boolean zI5 = uu5Var4.i(c0jVar) | uu5Var4.i(ss7VarH);
                                    Object objT18 = uu5Var4.T();
                                    if (zI5 || objT18 == jy1Var3) {
                                        objT18 = new i2b(c0jVar, ss7VarH, (byte) 7);
                                        uu5Var4.t0(objT18);
                                    }
                                    jn4.d(c0jVar, ss7VarH, (gt5) objT18, uu5Var4);
                                    boolean zG3 = uu5Var4.g(c0jVar);
                                    Object objT19 = uu5Var4.T();
                                    byte b10 = 9;
                                    byte b11 = 19;
                                    if (zG3 || objT19 == jy1Var3) {
                                        objT19 = new vzi(new iqd(c0jVar, b11), new cz2(-1481256515, true, new gv0(c0jVar, b10)));
                                        uu5Var4.t0(objT19);
                                    }
                                    List listO = bn1.O(fkdVarZ, (vzi) objT19);
                                    Object objT20 = uu5Var4.T();
                                    if (objT20 == jy1Var3) {
                                        objT20 = new xd2(b6);
                                        uu5Var4.t0(objT20);
                                    }
                                    gt5 gt5Var3 = (gt5) objT20;
                                    Object objT21 = uu5Var4.T();
                                    if (objT21 == jy1Var3) {
                                        objT21 = new xd2(b7);
                                        uu5Var4.t0(objT21);
                                    }
                                    gt5 gt5Var4 = (gt5) objT21;
                                    Object objT22 = uu5Var4.T();
                                    byte b12 = 13;
                                    if (objT22 == jy1Var3) {
                                        objT22 = new e00(b12);
                                        uu5Var4.t0(objT22);
                                    }
                                    ut5 ut5Var = (ut5) objT22;
                                    uu5Var4.i0(-969873546);
                                    final pe8 pe8Var = new pe8((byte) 24);
                                    Object objT23 = uu5Var4.T();
                                    byte b13 = 3;
                                    if (objT23 == jy1Var3) {
                                        objT23 = new xd2(b13);
                                        uu5Var4.t0(objT23);
                                    }
                                    final a6a a6aVar3 = a6aVar2;
                                    pe8Var.b(r1d.a(ond.class), (gt5) objT23, new ce2(linkedHashMap, (byte) 0), ul8.N(633724611, new vt5() { // from class: wd2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b14 = b8;
                                            a6a a6aVar4 = a6aVar3;
                                            m7a m7aVar4 = m7aVar3;
                                            woi woiVar = woi.a;
                                            switch (b14) {
                                                case 0:
                                                    qvb qvbVar = (qvb) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    qvbVar.getClass();
                                                    n86.b(ul8.N(1032913703, new g5((Object) m7aVar4, (Object) a6aVar4, (Object) qvbVar, (byte) 23), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x84) obj6).getClass();
                                                    if (!uu5Var6.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var6.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1030501923, new ad2(m7aVar4, a6aVar4), uu5Var6), uu5Var6, 6);
                                                    }
                                                    break;
                                                case 2:
                                                    ond ondVar = (ond) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ondVar.getClass();
                                                    m7a m7aVar5 = m7aVar3;
                                                    boolean zI6 = uu5Var7.i(m7aVar5);
                                                    Object objT24 = uu5Var7.T();
                                                    if (zI6 || objT24 == a13.a) {
                                                        b0 b0Var = new b0(1, m7aVar5, m7a.class, "goTo", "goTo(Lcom/cinopsys/movieshows/ui/navigation/CinopsysKey;)V", 0, (byte) 1);
                                                        uu5Var7.t0(b0Var);
                                                        objT24 = b0Var;
                                                    }
                                                    cf2.b(ondVar, m7aVar5, a6aVar3, (gt5) ((fu5) objT24), uu5Var7, iIntValue4 & 14);
                                                    break;
                                                default:
                                                    tx9 tx9Var = (tx9) obj6;
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tx9Var.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var8);
                                                    n86.b(ul8.N(1911166440, new aj((Object) m7aVar3, (Object) a6aVar3, d26.R(r1d.a(l0a.class), wziVarA2, null, new ge2((gc0) uu5Var8.k(zl9.a), tx9Var, (byte) 7), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var8), (Object) tx9Var, (byte) 16), uu5Var8), uu5Var8, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    epa epaVar3 = epaVar2;
                                    et5 et5Var4 = et5Var2;
                                    cz2 cz2VarN = ul8.N(-55727334, new mm7(epaVar3, et5Var4, m7aVar3, gt5Var2, (byte) 1), uu5Var4);
                                    d60 d60Var = d60.z;
                                    kg2 kg2VarA = r1d.a(l77.class);
                                    LinkedHashMap linkedHashMap5 = linkedHashMap2;
                                    pe8Var.b(kg2VarA, d60Var, new ce2(linkedHashMap5, (byte) 1), cz2VarN);
                                    final byte b14 = 3;
                                    cz2 cz2VarN2 = ul8.N(1510470534, new vt5() { // from class: wd2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b15 = b14;
                                            a6a a6aVar4 = a6aVar3;
                                            m7a m7aVar4 = m7aVar3;
                                            woi woiVar = woi.a;
                                            switch (b15) {
                                                case 0:
                                                    qvb qvbVar = (qvb) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    qvbVar.getClass();
                                                    n86.b(ul8.N(1032913703, new g5((Object) m7aVar4, (Object) a6aVar4, (Object) qvbVar, (byte) 23), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x84) obj6).getClass();
                                                    if (!uu5Var6.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var6.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1030501923, new ad2(m7aVar4, a6aVar4), uu5Var6), uu5Var6, 6);
                                                    }
                                                    break;
                                                case 2:
                                                    ond ondVar = (ond) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ondVar.getClass();
                                                    m7a m7aVar5 = m7aVar3;
                                                    boolean zI6 = uu5Var7.i(m7aVar5);
                                                    Object objT24 = uu5Var7.T();
                                                    if (zI6 || objT24 == a13.a) {
                                                        b0 b0Var = new b0(1, m7aVar5, m7a.class, "goTo", "goTo(Lcom/cinopsys/movieshows/ui/navigation/CinopsysKey;)V", 0, (byte) 1);
                                                        uu5Var7.t0(b0Var);
                                                        objT24 = b0Var;
                                                    }
                                                    cf2.b(ondVar, m7aVar5, a6aVar3, (gt5) ((fu5) objT24), uu5Var7, iIntValue4 & 14);
                                                    break;
                                                default:
                                                    tx9 tx9Var = (tx9) obj6;
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tx9Var.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var8);
                                                    n86.b(ul8.N(1911166440, new aj((Object) m7aVar3, (Object) a6aVar3, d26.R(r1d.a(l0a.class), wziVarA2, null, new ge2((gc0) uu5Var8.k(zl9.a), tx9Var, (byte) 7), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var8), (Object) tx9Var, (byte) 16), uu5Var8), uu5Var8, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4);
                                    d60 d60Var2 = d60.K;
                                    kg2 kg2VarA2 = r1d.a(tx9.class);
                                    LinkedHashMap linkedHashMap6 = linkedHashMap3;
                                    pe8Var.b(kg2VarA2, d60Var2, new ce2(linkedHashMap6, (byte) 2), cz2VarN2);
                                    final byte b15 = 6;
                                    pe8Var.b(r1d.a(bu9.class), d60.V, new de2((byte) 23), ul8.N(1355160772, new vt5() { // from class: ae2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b16 = b15;
                                            woi woiVar = woi.a;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b16) {
                                                case 0:
                                                    yt6 yt6Var = (yt6) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    yt6Var.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var5);
                                                    vu6 vu6Var = (vu6) d26.R(r1d.a(vu6.class), wziVarA2, null, new ge2((gc0) uu5Var5.k(zl9.a), yt6Var, (byte) 17), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var5);
                                                    String str = yt6Var.g;
                                                    boolean zI6 = uu5Var5.i(m7aVar4);
                                                    Object objT24 = uu5Var5.T();
                                                    if (zI6 || objT24 == a13.a) {
                                                        objT24 = new zc2(m7aVar4, (byte) 3);
                                                        uu5Var5.t0(objT24);
                                                    }
                                                    as4.n((et5) objT24, str, vu6Var, uu5Var5, 0);
                                                    break;
                                                case 1:
                                                    nf0 nf0Var = (nf0) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    nf0Var.getClass();
                                                    n86.b(ul8.N(-1867918650, new bd2((Object) m7aVar4, (Object) nf0Var, (byte) 12), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    c0g c0gVar = (c0g) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    c0gVar.getClass();
                                                    n86.b(ul8.N(1802377770, new c6((Object) m7aVar4, (Object) c0gVar, (byte) 26), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((bl5) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(1541446229, new xc2(m7aVar4, (byte) 2), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    vrc vrcVar = (vrc) obj6;
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vrcVar.getClass();
                                                    n86.b(ul8.N(-1073939689, new c6((Object) m7aVar4, (Object) vrcVar, (byte) 28), uu5Var9), uu5Var9, 6);
                                                    break;
                                                case 5:
                                                    w55 w55Var = (w55) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    w55Var.getClass();
                                                    n86.b(ul8.N(366359298, new c6((Object) m7aVar4, (Object) w55Var, (byte) 21), uu5Var10), uu5Var10, 6);
                                                    break;
                                                default:
                                                    bu9 bu9Var = (bu9) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    bu9Var.getClass();
                                                    n86.b(ul8.N(-123130202, new bd2((Object) m7aVar4, (Object) bu9Var, (byte) 4), uu5Var11), uu5Var11, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final Resources resources3 = resources2;
                                    final byte b16 = 2;
                                    pe8Var.b(r1d.a(owe.class), ee2.C, new ce2(linkedHashMap6, (byte) 4), ul8.N(1858473669, new vt5() { // from class: vd2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b17 = b16;
                                            byte b18 = 24;
                                            woi woiVar = woi.a;
                                            Object obj9 = resources3;
                                            Object obj10 = a6aVar3;
                                            switch (b17) {
                                                case 0:
                                                    a6a a6aVar4 = (a6a) obj10;
                                                    Resources resources4 = (Resources) obj9;
                                                    exd exdVar = (exd) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    exdVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var5);
                                                    n86.b(ul8.N(1645512511, new kz0((Object) m7aVar3, d26.R(r1d.a(wzd.class), wziVarA2, null, new ge2((gc0) uu5Var5.k(zl9.a), exdVar, b18), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var5), (Object) a6aVar4, (Object) resources4, (Object) exdVar, (byte) 5), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    sz7 sz7Var = (sz7) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sz7Var.getClass();
                                                    n86.b(ul8.N(-1277790161, new aj((Object) m7aVar3, obj10, obj9, (Object) sz7Var, (byte) 13), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    a6a a6aVar5 = (a6a) obj10;
                                                    Resources resources5 = (Resources) obj9;
                                                    owe oweVar = (owe) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oweVar.getClass();
                                                    wzi wziVarA3 = zl9.a(uu5Var7);
                                                    n86.b(ul8.N(1455757347, new kz0((Object) m7aVar3, (Object) a6aVar5, d26.R(r1d.a(bze.class), wziVarA3, null, new ge2((gc0) uu5Var7.k(zl9.a), oweVar, (byte) 20), wziVarA3 instanceof q76 ? ((q76) wziVarA3).c() : ug3.b, uu5Var7), (Object) oweVar, (Object) resources5, (byte) 3), uu5Var7), uu5Var7, 6);
                                                    break;
                                                default:
                                                    qge qgeVar3 = (qge) obj10;
                                                    kie kieVar3 = (kie) obj9;
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((pge) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(1315722886, new g5(m7aVar3, qgeVar3, kieVar3, b18), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b17 = 0;
                                    pe8Var.b(r1d.a(vre.class), ee2.L, new ee2((byte) 23), ul8.N(-2102035261, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b18 = b17;
                                            jy1 jy1Var4 = a13.a;
                                            byte b19 = 7;
                                            byte b20 = 10;
                                            byte b21 = 2;
                                            byte b22 = 3;
                                            byte b23 = 9;
                                            byte b24 = 16;
                                            byte b25 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b26 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b18) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b24), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b22), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b20), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b22), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b19), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b25), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b25), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b23), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b23), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b26), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b19), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b20), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b22), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b23), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b21), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b18 = 0;
                                    pe8Var.b(r1d.a(exd.class), d60.u, new ee2((byte) 24), ul8.N(2108841313, new vt5() { // from class: vd2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b19 = b18;
                                            byte b110 = 24;
                                            woi woiVar = woi.a;
                                            Object obj9 = resources3;
                                            Object obj10 = a6aVar3;
                                            switch (b19) {
                                                case 0:
                                                    a6a a6aVar4 = (a6a) obj10;
                                                    Resources resources4 = (Resources) obj9;
                                                    exd exdVar = (exd) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    exdVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var5);
                                                    n86.b(ul8.N(1645512511, new kz0((Object) m7aVar3, d26.R(r1d.a(wzd.class), wziVarA2, null, new ge2((gc0) uu5Var5.k(zl9.a), exdVar, b110), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var5), (Object) a6aVar4, (Object) resources4, (Object) exdVar, (byte) 5), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    sz7 sz7Var = (sz7) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sz7Var.getClass();
                                                    n86.b(ul8.N(-1277790161, new aj((Object) m7aVar3, obj10, obj9, (Object) sz7Var, (byte) 13), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    a6a a6aVar5 = (a6a) obj10;
                                                    Resources resources5 = (Resources) obj9;
                                                    owe oweVar = (owe) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oweVar.getClass();
                                                    wzi wziVarA3 = zl9.a(uu5Var7);
                                                    n86.b(ul8.N(1455757347, new kz0((Object) m7aVar3, (Object) a6aVar5, d26.R(r1d.a(bze.class), wziVarA3, null, new ge2((gc0) uu5Var7.k(zl9.a), oweVar, (byte) 20), wziVarA3 instanceof q76 ? ((q76) wziVarA3).c() : ug3.b, uu5Var7), (Object) oweVar, (Object) resources5, (byte) 3), uu5Var7), uu5Var7, 6);
                                                    break;
                                                default:
                                                    qge qgeVar3 = (qge) obj10;
                                                    kie kieVar3 = (kie) obj9;
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((pge) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(1315722886, new g5(m7aVar3, qgeVar3, kieVar3, b110), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b19 = 1;
                                    pe8Var.b(r1d.a(gud.class), d60.v, new ee2((byte) 25), ul8.N(-602690337, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b19;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b20 = 10;
                                            byte b21 = 2;
                                            byte b22 = 3;
                                            byte b23 = 9;
                                            byte b24 = 16;
                                            byte b25 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b26 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b24), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b22), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b20), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b22), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b25), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b25), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b23), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b23), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b26), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b20), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b22), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b23), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b21), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b20 = 2;
                                    pe8Var.b(r1d.a(ot4.class), d60.w, new ee2((byte) 26), ul8.N(-1280534050, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b20;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b21 = 10;
                                            byte b22 = 2;
                                            byte b23 = 3;
                                            byte b24 = 9;
                                            byte b25 = 16;
                                            byte b26 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b27 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b25), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b23), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b21), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b23), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b26), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b26), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b24), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b24), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b27), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b21), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b23), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b24), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b22), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b21 = 0;
                                    pe8Var.b(r1d.a(qvb.class), d60.x, new ee2((byte) 27), ul8.N(1896505285, new vt5() { // from class: wd2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b21;
                                            a6a a6aVar4 = a6aVar3;
                                            m7a m7aVar4 = m7aVar3;
                                            woi woiVar = woi.a;
                                            switch (b110) {
                                                case 0:
                                                    qvb qvbVar = (qvb) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    qvbVar.getClass();
                                                    n86.b(ul8.N(1032913703, new g5((Object) m7aVar4, (Object) a6aVar4, (Object) qvbVar, (byte) 23), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x84) obj6).getClass();
                                                    if (!uu5Var6.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var6.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1030501923, new ad2(m7aVar4, a6aVar4), uu5Var6), uu5Var6, 6);
                                                    }
                                                    break;
                                                case 2:
                                                    ond ondVar = (ond) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ondVar.getClass();
                                                    m7a m7aVar5 = m7aVar3;
                                                    boolean zI6 = uu5Var7.i(m7aVar5);
                                                    Object objT24 = uu5Var7.T();
                                                    if (zI6 || objT24 == a13.a) {
                                                        b0 b0Var = new b0(1, m7aVar5, m7a.class, "goTo", "goTo(Lcom/cinopsys/movieshows/ui/navigation/CinopsysKey;)V", 0, (byte) 1);
                                                        uu5Var7.t0(b0Var);
                                                        objT24 = b0Var;
                                                    }
                                                    cf2.b(ondVar, m7aVar5, a6aVar3, (gt5) ((fu5) objT24), uu5Var7, iIntValue4 & 14);
                                                    break;
                                                default:
                                                    tx9 tx9Var = (tx9) obj6;
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tx9Var.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var8);
                                                    n86.b(ul8.N(1911166440, new aj((Object) m7aVar3, (Object) a6aVar3, d26.R(r1d.a(l0a.class), wziVarA2, null, new ge2((gc0) uu5Var8.k(zl9.a), tx9Var, (byte) 7), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var8), (Object) tx9Var, (byte) 16), uu5Var8), uu5Var8, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b22 = 3;
                                    pe8Var.b(r1d.a(x4a.class), d60.y, new ee2((byte) 28), ul8.N(-1221081096, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b22;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b23 = 10;
                                            byte b24 = 2;
                                            byte b25 = 3;
                                            byte b26 = 9;
                                            byte b27 = 16;
                                            byte b28 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b29 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b27), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b25), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b23), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b25), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b28), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b28), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b26), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b26), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b29), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b23), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b25), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b26), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b24), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b23 = 4;
                                    pe8Var.b(r1d.a(sfa.class), d60.A, new ee2((byte) 29), ul8.N(-1874200412, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b23;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b24 = 10;
                                            byte b25 = 2;
                                            byte b26 = 3;
                                            byte b27 = 9;
                                            byte b28 = 16;
                                            byte b29 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b210 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b28), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b26), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b24), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b26), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b29), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b29), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b27), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b27), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b210), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b24), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b26), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b27), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b25), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b24 = 5;
                                    pe8Var.b(r1d.a(xti.class), d60.B, new de2((byte) 0), ul8.N(-655949287, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b24;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b25 = 10;
                                            byte b26 = 2;
                                            byte b27 = 3;
                                            byte b28 = 9;
                                            byte b29 = 16;
                                            byte b210 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b211 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b29), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b27), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b25), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b27), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b210), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b210), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b28), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b28), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b211), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b25), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b27), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b28), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b26), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b25 = 6;
                                    pe8Var.b(r1d.a(tt7.class), d60.C, new de2((byte) 1), ul8.N(739759331, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b25;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b26 = 10;
                                            byte b27 = 2;
                                            byte b28 = 3;
                                            byte b29 = 9;
                                            byte b210 = 16;
                                            byte b211 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b212 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b210), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b28), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b26), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b28), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b211), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b211), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b29), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b29), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b212), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b26), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b28), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b29), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b27), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b26 = 7;
                                    pe8Var.b(r1d.a(f44.class), d60.D, new de2((byte) 2), ul8.N(-374390795, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b26;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b27 = 10;
                                            byte b28 = 2;
                                            byte b29 = 3;
                                            byte b210 = 9;
                                            byte b211 = 16;
                                            byte b212 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b213 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b211), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b29), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b27), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b29), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b212), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b212), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b210), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b210), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b213), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b27), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b29), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b210), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b28), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b27 = 8;
                                    pe8Var.b(r1d.a(sje.class), d60.E, new de2((byte) 3), ul8.N(1698156150, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b27;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b28 = 10;
                                            byte b29 = 2;
                                            byte b210 = 3;
                                            byte b211 = 9;
                                            byte b212 = 16;
                                            byte b213 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b214 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b212), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b210), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b28), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b210), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b213), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b213), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b211), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b211), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b214), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b28), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b210), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b211), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b29), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b28 = 9;
                                    pe8Var.b(r1d.a(ii9.class), d60.F, new de2((byte) 4), ul8.N(-1553113315, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b28;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b29 = 10;
                                            byte b210 = 2;
                                            byte b211 = 3;
                                            byte b212 = 9;
                                            byte b213 = 16;
                                            byte b214 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b215 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b213), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b211), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b29), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b211), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b214), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b214), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b212), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b212), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b215), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b29), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b211), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b212), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b210), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b29 = 10;
                                    pe8Var.b(r1d.a(oyb.class), d60.G, new de2((byte) 5), ul8.N(-293836224, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b29;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    pe8Var.b(r1d.a(cs5.class), d60.H, new de2((byte) 6), ul8.N(-476138419, new n20(m7aVar3, resources3, (byte) 2), uu5Var4));
                                    final qge qgeVar3 = qgeVar2;
                                    final kie kieVar3 = kieVar2;
                                    final byte b30 = 3;
                                    pe8Var.b(r1d.a(pge.class), d60.I, new de2((byte) 7), ul8.N(-1996422236, new vt5() { // from class: vd2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b30;
                                            byte b111 = 24;
                                            woi woiVar = woi.a;
                                            Object obj9 = kieVar3;
                                            Object obj10 = qgeVar3;
                                            switch (b110) {
                                                case 0:
                                                    a6a a6aVar4 = (a6a) obj10;
                                                    Resources resources4 = (Resources) obj9;
                                                    exd exdVar = (exd) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    exdVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var5);
                                                    n86.b(ul8.N(1645512511, new kz0((Object) m7aVar3, d26.R(r1d.a(wzd.class), wziVarA2, null, new ge2((gc0) uu5Var5.k(zl9.a), exdVar, b111), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var5), (Object) a6aVar4, (Object) resources4, (Object) exdVar, (byte) 5), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    sz7 sz7Var = (sz7) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sz7Var.getClass();
                                                    n86.b(ul8.N(-1277790161, new aj((Object) m7aVar3, obj10, obj9, (Object) sz7Var, (byte) 13), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    a6a a6aVar5 = (a6a) obj10;
                                                    Resources resources5 = (Resources) obj9;
                                                    owe oweVar = (owe) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oweVar.getClass();
                                                    wzi wziVarA3 = zl9.a(uu5Var7);
                                                    n86.b(ul8.N(1455757347, new kz0((Object) m7aVar3, (Object) a6aVar5, d26.R(r1d.a(bze.class), wziVarA3, null, new ge2((gc0) uu5Var7.k(zl9.a), oweVar, (byte) 20), wziVarA3 instanceof q76 ? ((q76) wziVarA3).c() : ug3.b, uu5Var7), (Object) oweVar, (Object) resources5, (byte) 3), uu5Var7), uu5Var7, 6);
                                                    break;
                                                default:
                                                    qge qgeVar4 = (qge) obj10;
                                                    kie kieVar4 = (kie) obj9;
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((pge) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(1315722886, new g5(m7aVar3, qgeVar4, kieVar4, b111), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    pe8Var.b(r1d.a(ige.class), d60.J, new de2((byte) 8), ul8.N(1072038616, new yd2(m7aVar3, qgeVar3, kieVar3, pe8Var), uu5Var4));
                                    pe8Var.b(r1d.a(ekg.class), d60.L, new de2((byte) 9), ul8.N(-1928941408, new yd2(kieVar3, qgeVar3, m7aVar3, pe8Var), uu5Var4));
                                    final byte b31 = 11;
                                    pe8Var.b(r1d.a(q7a.class), d60.M, new de2((byte) 10), ul8.N(-566765862, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b31;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    pe8Var.b(r1d.a(g98.class), d60.N, new de2((byte) 11), ul8.N(-1439721099, new n20(kieVar3, m7aVar3, (byte) 3), uu5Var4));
                                    final byte b32 = 12;
                                    pe8Var.b(r1d.a(dgg.class), d60.O, new de2((byte) 12), ul8.N(-379244652, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b32;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b33 = 13;
                                    pe8Var.b(r1d.a(f6d.class), d60.P, new de2((byte) 13), ul8.N(-1943712546, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b33;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b34 = 0;
                                    pe8Var.b(r1d.a(s3g.class), d60.Q, new de2((byte) 14), ul8.N(1259408529, new vt5() { // from class: zd2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b35 = b34;
                                            woi woiVar = woi.a;
                                            pe8 pe8Var2 = pe8Var;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b35) {
                                                case 0:
                                                    s3g s3gVar = (s3g) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    s3gVar.getClass();
                                                    n86.b(ul8.N(1165254003, new bd2(m7aVar4, s3gVar, pe8Var2), uu5Var5), uu5Var5, 6);
                                                    break;
                                                default:
                                                    hja hjaVar = (hja) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    hjaVar.getClass();
                                                    n86.b(ul8.N(584683694, new c6(m7aVar4, hjaVar, pe8Var2), uu5Var6), uu5Var6, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b35 = 1;
                                    pe8Var.b(r1d.a(hja.class), d60.R, new de2((byte) 15), ul8.N(-1641185076, new vt5() { // from class: zd2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b36 = b35;
                                            woi woiVar = woi.a;
                                            pe8 pe8Var2 = pe8Var;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b36) {
                                                case 0:
                                                    s3g s3gVar = (s3g) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    s3gVar.getClass();
                                                    n86.b(ul8.N(1165254003, new bd2(m7aVar4, s3gVar, pe8Var2), uu5Var5), uu5Var5, 6);
                                                    break;
                                                default:
                                                    hja hjaVar = (hja) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    hjaVar.getClass();
                                                    n86.b(ul8.N(584683694, new c6(m7aVar4, hjaVar, pe8Var2), uu5Var6), uu5Var6, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b36 = 14;
                                    pe8Var.b(r1d.a(xbg.class), d60.S, new de2((byte) 16), ul8.N(-172211159, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b36;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b37 = 15;
                                    pe8Var.b(r1d.a(mb.class), d60.T, new de2((byte) 17), ul8.N(1465038276, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b37;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b38 = 16;
                                    pe8Var.b(r1d.a(km5.class), d60.U, new de2((byte) 18), ul8.N(541187701, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b38;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b39 = 17;
                                    pe8Var.b(r1d.a(o7d.class), d60.W, new de2((byte) 19), ul8.N(-669285753, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b39;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b40 = 18;
                                    pe8Var.b(r1d.a(e7d.class), ee2.t, new de2((byte) 20), ul8.N(-1160315532, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b40;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b41 = 19;
                                    pe8Var.b(r1d.a(o6d.class), ee2.u, new de2((byte) 21), ul8.N(59735133, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b41;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b42 = 20;
                                    pe8Var.b(r1d.a(c8d.class), ee2.v, new de2((byte) 22), ul8.N(2049067354, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b42;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b43 = 21;
                                    pe8Var.b(r1d.a(qj1.class), ee2.w, new de2((byte) 24), ul8.N(-1958992649, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b43;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b44 = 22;
                                    pe8Var.b(r1d.a(z5.class), ee2.x, new de2((byte) 25), ul8.N(695578928, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b44;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b45 = 23;
                                    pe8Var.b(r1d.a(d93.class), ee2.y, new de2((byte) 26), ul8.N(-496460675, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b45;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b46 = 1;
                                    pe8Var.b(r1d.a(sz7.class), ee2.z, new de2((byte) 27), ul8.N(-1678486067, new vt5() { // from class: vd2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b46;
                                            byte b111 = 24;
                                            woi woiVar = woi.a;
                                            Object obj9 = resources3;
                                            Object obj10 = a6aVar3;
                                            switch (b110) {
                                                case 0:
                                                    a6a a6aVar4 = (a6a) obj10;
                                                    Resources resources4 = (Resources) obj9;
                                                    exd exdVar = (exd) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    exdVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var5);
                                                    n86.b(ul8.N(1645512511, new kz0((Object) m7aVar3, d26.R(r1d.a(wzd.class), wziVarA2, null, new ge2((gc0) uu5Var5.k(zl9.a), exdVar, b111), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var5), (Object) a6aVar4, (Object) resources4, (Object) exdVar, (byte) 5), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    sz7 sz7Var = (sz7) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sz7Var.getClass();
                                                    n86.b(ul8.N(-1277790161, new aj((Object) m7aVar3, obj10, obj9, (Object) sz7Var, (byte) 13), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    a6a a6aVar5 = (a6a) obj10;
                                                    Resources resources5 = (Resources) obj9;
                                                    owe oweVar = (owe) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oweVar.getClass();
                                                    wzi wziVarA3 = zl9.a(uu5Var7);
                                                    n86.b(ul8.N(1455757347, new kz0((Object) m7aVar3, (Object) a6aVar5, d26.R(r1d.a(bze.class), wziVarA3, null, new ge2((gc0) uu5Var7.k(zl9.a), oweVar, (byte) 20), wziVarA3 instanceof q76 ? ((q76) wziVarA3).c() : ug3.b, uu5Var7), (Object) oweVar, (Object) resources5, (byte) 3), uu5Var7), uu5Var7, 6);
                                                    break;
                                                default:
                                                    qge qgeVar4 = (qge) obj10;
                                                    kie kieVar4 = (kie) obj9;
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((pge) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(1315722886, new g5(m7aVar3, qgeVar4, kieVar4, b111), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b47 = 24;
                                    pe8Var.b(r1d.a(lh.class), ee2.A, new de2((byte) 28), ul8.N(1697396585, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b47;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b48 = 25;
                                    pe8Var.b(r1d.a(uvf.class), ee2.B, new de2((byte) 29), ul8.N(-1832404105, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b48;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b49 = 26;
                                    pe8Var.b(r1d.a(wkd.class), ee2.D, new fe2((byte) 0), ul8.N(1034241872, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b49;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b50 = 27;
                                    pe8Var.b(r1d.a(vw7.class), ee2.E, new fe2((byte) 1), ul8.N(-1652038199, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b50;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b51 = 28;
                                    pe8Var.b(r1d.a(i12.class), ee2.F, new fe2((byte) 2), ul8.N(850256024, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b51;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b52 = 29;
                                    pe8Var.b(r1d.a(jfb.class), ee2.G, new ce2(linkedHashMap6, (byte) 3), ul8.N(2131937439, new vt5() { // from class: ud2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b52;
                                            jy1 jy1Var4 = a13.a;
                                            byte b111 = 7;
                                            byte b210 = 10;
                                            byte b211 = 2;
                                            byte b212 = 3;
                                            byte b213 = 9;
                                            byte b214 = 16;
                                            byte b215 = 1;
                                            boolean z = false;
                                            woi woiVar = woi.a;
                                            byte b216 = 6;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    vre vreVar = (vre) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vreVar.getClass();
                                                    n86.b(ul8.N(1729603233, new c6(m7aVar4, vreVar, b214), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    gud gudVar = (gud) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    gudVar.getClass();
                                                    n86.b(ul8.N(814929725, new bd2(m7aVar4, gudVar, b212), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    ot4 ot4Var = (ot4) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    ot4Var.getClass();
                                                    n86.b(ul8.N(-283985088, new c6((Object) m7aVar4, (Object) ot4Var, (byte) 19), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x4a) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(-820385190, new xc2(m7aVar4, (byte) 5), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ((sfa) obj6).getClass();
                                                    if (!uu5Var9.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                        uu5Var9.b0();
                                                    } else {
                                                        n86.b(ul8.N(1284530434, new xc2(m7aVar4, (byte) 12), uu5Var9), uu5Var9, 6);
                                                    }
                                                    break;
                                                case 5:
                                                    xti xtiVar = (xti) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    xtiVar.getClass();
                                                    n86.b(ul8.N(-2134240261, new c6((Object) m7aVar4, (Object) xtiVar, (byte) 29), uu5Var10), uu5Var10, 6);
                                                    break;
                                                case 6:
                                                    tt7 tt7Var = (tt7) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tt7Var.getClass();
                                                    n86.b(ul8.N(1140455237, new bd2(m7aVar4, tt7Var, b210), uu5Var11), uu5Var11, 6);
                                                    break;
                                                case 7:
                                                    f44 f44Var = (f44) obj6;
                                                    uu5 uu5Var12 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    f44Var.getClass();
                                                    bch bchVar = (bch) uu5Var12.k(lch.a);
                                                    boolean zI6 = uu5Var12.i(bchVar);
                                                    Object objT24 = uu5Var12.T();
                                                    Object obj9 = objT24;
                                                    if (zI6 || objT24 == jy1Var4) {
                                                        be2 be2Var = new be2(bchVar, null, (byte) 0);
                                                        uu5Var12.t0(be2Var);
                                                        obj9 = be2Var;
                                                    }
                                                    jn4.h((ut5) obj9, uu5Var12, woiVar);
                                                    n86.b(ul8.N(1043229267, new c6((Object) m7aVar4, (Object) f44Var, (byte) 23), uu5Var12), uu5Var12, 6);
                                                    break;
                                                case 8:
                                                    sje sjeVar = (sje) obj6;
                                                    uu5 uu5Var13 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    sjeVar.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var13);
                                                    tme tmeVar = (tme) d26.R(r1d.a(tme.class), wziVarA2, null, new ge2((gc0) uu5Var13.k(zl9.a), sjeVar, b212), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var13);
                                                    String str = sjeVar.d;
                                                    boolean zI7 = uu5Var13.i(m7aVar4);
                                                    Object objT25 = uu5Var13.T();
                                                    if (zI7 || objT25 == jy1Var4) {
                                                        objT25 = new zc2(m7aVar4, (byte) 1);
                                                        uu5Var13.t0(objT25);
                                                    }
                                                    et5 et5Var5 = (et5) objT25;
                                                    boolean zI8 = uu5Var13.i(m7aVar4);
                                                    Object objT26 = uu5Var13.T();
                                                    if (zI8 || objT26 == jy1Var4) {
                                                        objT26 = new zc2(m7aVar4, (byte) 2);
                                                        uu5Var13.t0(objT26);
                                                    }
                                                    h6e.A(tmeVar, str, et5Var5, (et5) objT26, uu5Var13, 0);
                                                    break;
                                                case 9:
                                                    uu5 uu5Var14 = (uu5) obj7;
                                                    int iIntValue5 = ((Integer) obj8).intValue();
                                                    ((ii9) obj6).getClass();
                                                    if (!uu5Var14.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                        uu5Var14.b0();
                                                    } else {
                                                        n86.b(ul8.N(1759031807, new xc2(m7aVar4, b111), uu5Var14), uu5Var14, 6);
                                                    }
                                                    break;
                                                case 10:
                                                    oyb oybVar = (oyb) obj6;
                                                    uu5 uu5Var15 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    oybVar.getClass();
                                                    n86.b(ul8.N(1123783838, new c6((Object) m7aVar4, (Object) oybVar, (byte) 25), uu5Var15), uu5Var15, 6);
                                                    break;
                                                case 11:
                                                    q7a q7aVar = (q7a) obj6;
                                                    uu5 uu5Var16 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    q7aVar.getClass();
                                                    n86.b(ul8.N(429783100, new bd2(m7aVar4, q7aVar, b215), uu5Var16), uu5Var16, 6);
                                                    break;
                                                case 12:
                                                    dgg dggVar = (dgg) obj6;
                                                    uu5 uu5Var17 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    dggVar.getClass();
                                                    n86.b(ul8.N(-1380779918, new c6((Object) m7aVar4, (Object) dggVar, (byte) 18), uu5Var17), uu5Var17, 6);
                                                    break;
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    uu5 uu5Var18 = (uu5) obj7;
                                                    int iIntValue6 = ((Integer) obj8).intValue();
                                                    ((f6d) obj6).getClass();
                                                    if (!uu5Var18.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                                        uu5Var18.b0();
                                                    } else {
                                                        n86.b(ul8.N(-947163584, new xc2(m7aVar4, b215), uu5Var18), uu5Var18, 6);
                                                    }
                                                    break;
                                                case 14:
                                                    uu5 uu5Var19 = (uu5) obj7;
                                                    int iIntValue7 = ((Integer) obj8).intValue();
                                                    ((xbg) obj6).getClass();
                                                    if (!uu5Var19.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                                                        uu5Var19.b0();
                                                    } else {
                                                        n86.b(ul8.N(1203965831, new xc2(m7aVar4, b213), uu5Var19), uu5Var19, 6);
                                                    }
                                                    break;
                                                case 15:
                                                    uu5 uu5Var20 = (uu5) obj7;
                                                    int iIntValue8 = ((Integer) obj8).intValue();
                                                    ((mb) obj6).getClass();
                                                    if (!uu5Var20.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                                                        uu5Var20.b0();
                                                    } else {
                                                        n86.b(ul8.N(-13252698, new rd2(m7aVar4, b213), uu5Var20), uu5Var20, 6);
                                                    }
                                                    break;
                                                case 16:
                                                    uu5 uu5Var21 = (uu5) obj7;
                                                    int iIntValue9 = ((Integer) obj8).intValue();
                                                    ((km5) obj6).getClass();
                                                    if (!uu5Var21.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                                                        uu5Var21.b0();
                                                    } else {
                                                        n86.b(ul8.N(1537736663, new rd2(m7aVar4, (byte) 8), uu5Var21), uu5Var21, 6);
                                                    }
                                                    break;
                                                case 17:
                                                    uu5 uu5Var22 = (uu5) obj7;
                                                    int iIntValue10 = ((Integer) obj8).intValue();
                                                    ((o7d) obj6).getClass();
                                                    if (!uu5Var22.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                                                        uu5Var22.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1013125531, new xc2(m7aVar4, b216), uu5Var22), uu5Var22, 6);
                                                    }
                                                    break;
                                                case 18:
                                                    uu5 uu5Var23 = (uu5) obj7;
                                                    int iIntValue11 = ((Integer) obj8).intValue();
                                                    ((e7d) obj6).getClass();
                                                    if (!uu5Var23.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                                                        uu5Var23.b0();
                                                    } else {
                                                        n86.b(ul8.N(-994140970, new xc2(m7aVar4, (byte) 11), uu5Var23), uu5Var23, 6);
                                                    }
                                                    break;
                                                case 19:
                                                    uu5 uu5Var24 = (uu5) obj7;
                                                    int iIntValue12 = ((Integer) obj8).intValue();
                                                    ((o6d) obj6).getClass();
                                                    if (!uu5Var24.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                                                        uu5Var24.b0();
                                                    } else {
                                                        n86.b(ul8.N(342190267, new rd2(m7aVar4, b111), uu5Var24), uu5Var24, 6);
                                                    }
                                                    break;
                                                case 20:
                                                    uu5 uu5Var25 = (uu5) obj7;
                                                    int iIntValue13 = ((Integer) obj8).intValue();
                                                    ((c8d) obj6).getClass();
                                                    if (!uu5Var25.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                                                        uu5Var25.b0();
                                                    } else {
                                                        n86.b(ul8.N(-20031172, new xc2(m7aVar4, b210), uu5Var25), uu5Var25, 6);
                                                    }
                                                    break;
                                                case 21:
                                                    uu5 uu5Var26 = (uu5) obj7;
                                                    int iIntValue14 = ((Integer) obj8).intValue();
                                                    ((qj1) obj6).getClass();
                                                    if (!uu5Var26.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                                                        uu5Var26.b0();
                                                    } else {
                                                        n86.b(ul8.N(857683673, new xc2(m7aVar4, b212), uu5Var26), uu5Var26, 6);
                                                    }
                                                    break;
                                                case 22:
                                                    uu5 uu5Var27 = (uu5) obj7;
                                                    int iIntValue15 = ((Integer) obj8).intValue();
                                                    ((z5) obj6).getClass();
                                                    if (!uu5Var27.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                                                        uu5Var27.b0();
                                                    } else {
                                                        n86.b(ul8.N(-782712046, new xc2(m7aVar4, z ? (byte) 1 : (byte) 0), uu5Var27), uu5Var27, 6);
                                                    }
                                                    break;
                                                case 23:
                                                    uu5 uu5Var28 = (uu5) obj7;
                                                    int iIntValue16 = ((Integer) obj8).intValue();
                                                    ((d93) obj6).getClass();
                                                    if (!uu5Var28.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                                                        uu5Var28.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1974751649, new xc2(m7aVar4, (byte) 4), uu5Var28), uu5Var28, 6);
                                                    }
                                                    break;
                                                case 24:
                                                    lh lhVar = (lh) obj6;
                                                    uu5 uu5Var29 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    lhVar.getClass();
                                                    n86.b(ul8.N(219105611, new bd2(m7aVar4, lhVar, b213), uu5Var29), uu5Var29, 6);
                                                    break;
                                                case 25:
                                                    uvf uvfVar = (uvf) obj6;
                                                    uu5 uu5Var30 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    uvfVar.getClass();
                                                    n86.b(ul8.N(-1004157355, new c6((Object) m7aVar4, (Object) uvfVar, (byte) 20), uu5Var30), uu5Var30, 6);
                                                    break;
                                                case 26:
                                                    wkd wkdVar = (wkd) obj6;
                                                    uu5 uu5Var31 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    wkdVar.getClass();
                                                    n86.b(ul8.N(-1884548434, new bd2(m7aVar4, wkdVar, b211), uu5Var31), uu5Var31, 6);
                                                    break;
                                                case 27:
                                                    vw7 vw7Var = (vw7) obj6;
                                                    uu5 uu5Var32 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vw7Var.getClass();
                                                    n86.b(ul8.N(1164638123, new c6((Object) m7aVar4, (Object) vw7Var, (byte) 24), uu5Var32), uu5Var32, 6);
                                                    break;
                                                case 28:
                                                    i12 i12Var = (i12) obj6;
                                                    uu5 uu5Var33 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    i12Var.getClass();
                                                    n86.b(ul8.N(-132566150, new c6((Object) m7aVar4, (Object) i12Var, (byte) 27), uu5Var33), uu5Var33, 6);
                                                    break;
                                                default:
                                                    jfb jfbVar = (jfb) obj6;
                                                    uu5 uu5Var34 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    jfbVar.getClass();
                                                    n86.b(ul8.N(653646465, new bd2(m7aVar4, jfbVar, z ? (byte) 1 : (byte) 0), uu5Var34), uu5Var34, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    pe8Var.b(r1d.a(ll0.class), ee2.H, new ce2(linkedHashMap5, (byte) 5), ul8.N(1087989799, new n20(et5Var4, m7aVar3, (byte) 4), uu5Var4));
                                    final byte b53 = 0;
                                    pe8Var.b(r1d.a(yt6.class), ee2.I, new ce2(linkedHashMap4, (byte) 6), ul8.N(363755217, new vt5() { // from class: ae2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b53;
                                            woi woiVar = woi.a;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    yt6 yt6Var = (yt6) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    yt6Var.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var5);
                                                    vu6 vu6Var = (vu6) d26.R(r1d.a(vu6.class), wziVarA2, null, new ge2((gc0) uu5Var5.k(zl9.a), yt6Var, (byte) 17), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var5);
                                                    String str = yt6Var.g;
                                                    boolean zI6 = uu5Var5.i(m7aVar4);
                                                    Object objT24 = uu5Var5.T();
                                                    if (zI6 || objT24 == a13.a) {
                                                        objT24 = new zc2(m7aVar4, (byte) 3);
                                                        uu5Var5.t0(objT24);
                                                    }
                                                    as4.n((et5) objT24, str, vu6Var, uu5Var5, 0);
                                                    break;
                                                case 1:
                                                    nf0 nf0Var = (nf0) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    nf0Var.getClass();
                                                    n86.b(ul8.N(-1867918650, new bd2((Object) m7aVar4, (Object) nf0Var, (byte) 12), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    c0g c0gVar = (c0g) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    c0gVar.getClass();
                                                    n86.b(ul8.N(1802377770, new c6((Object) m7aVar4, (Object) c0gVar, (byte) 26), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((bl5) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(1541446229, new xc2(m7aVar4, (byte) 2), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    vrc vrcVar = (vrc) obj6;
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vrcVar.getClass();
                                                    n86.b(ul8.N(-1073939689, new c6((Object) m7aVar4, (Object) vrcVar, (byte) 28), uu5Var9), uu5Var9, 6);
                                                    break;
                                                case 5:
                                                    w55 w55Var = (w55) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    w55Var.getClass();
                                                    n86.b(ul8.N(366359298, new c6((Object) m7aVar4, (Object) w55Var, (byte) 21), uu5Var10), uu5Var10, 6);
                                                    break;
                                                default:
                                                    bu9 bu9Var = (bu9) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    bu9Var.getClass();
                                                    n86.b(ul8.N(-123130202, new bd2((Object) m7aVar4, (Object) bu9Var, (byte) 4), uu5Var11), uu5Var11, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b54 = 1;
                                    pe8Var.b(r1d.a(nf0.class), ee2.J, new fe2((byte) 3), ul8.N(1009428584, new vt5() { // from class: ae2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b54;
                                            woi woiVar = woi.a;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    yt6 yt6Var = (yt6) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    yt6Var.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var5);
                                                    vu6 vu6Var = (vu6) d26.R(r1d.a(vu6.class), wziVarA2, null, new ge2((gc0) uu5Var5.k(zl9.a), yt6Var, (byte) 17), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var5);
                                                    String str = yt6Var.g;
                                                    boolean zI6 = uu5Var5.i(m7aVar4);
                                                    Object objT24 = uu5Var5.T();
                                                    if (zI6 || objT24 == a13.a) {
                                                        objT24 = new zc2(m7aVar4, (byte) 3);
                                                        uu5Var5.t0(objT24);
                                                    }
                                                    as4.n((et5) objT24, str, vu6Var, uu5Var5, 0);
                                                    break;
                                                case 1:
                                                    nf0 nf0Var = (nf0) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    nf0Var.getClass();
                                                    n86.b(ul8.N(-1867918650, new bd2((Object) m7aVar4, (Object) nf0Var, (byte) 12), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    c0g c0gVar = (c0g) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    c0gVar.getClass();
                                                    n86.b(ul8.N(1802377770, new c6((Object) m7aVar4, (Object) c0gVar, (byte) 26), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((bl5) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(1541446229, new xc2(m7aVar4, (byte) 2), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    vrc vrcVar = (vrc) obj6;
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vrcVar.getClass();
                                                    n86.b(ul8.N(-1073939689, new c6((Object) m7aVar4, (Object) vrcVar, (byte) 28), uu5Var9), uu5Var9, 6);
                                                    break;
                                                case 5:
                                                    w55 w55Var = (w55) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    w55Var.getClass();
                                                    n86.b(ul8.N(366359298, new c6((Object) m7aVar4, (Object) w55Var, (byte) 21), uu5Var10), uu5Var10, 6);
                                                    break;
                                                default:
                                                    bu9 bu9Var = (bu9) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    bu9Var.getClass();
                                                    n86.b(ul8.N(-123130202, new bd2((Object) m7aVar4, (Object) bu9Var, (byte) 4), uu5Var11), uu5Var11, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b55 = 2;
                                    pe8Var.b(r1d.a(c0g.class), ee2.K, new fe2((byte) 4), ul8.N(1401681864, new vt5() { // from class: ae2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b55;
                                            woi woiVar = woi.a;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    yt6 yt6Var = (yt6) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    yt6Var.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var5);
                                                    vu6 vu6Var = (vu6) d26.R(r1d.a(vu6.class), wziVarA2, null, new ge2((gc0) uu5Var5.k(zl9.a), yt6Var, (byte) 17), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var5);
                                                    String str = yt6Var.g;
                                                    boolean zI6 = uu5Var5.i(m7aVar4);
                                                    Object objT24 = uu5Var5.T();
                                                    if (zI6 || objT24 == a13.a) {
                                                        objT24 = new zc2(m7aVar4, (byte) 3);
                                                        uu5Var5.t0(objT24);
                                                    }
                                                    as4.n((et5) objT24, str, vu6Var, uu5Var5, 0);
                                                    break;
                                                case 1:
                                                    nf0 nf0Var = (nf0) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    nf0Var.getClass();
                                                    n86.b(ul8.N(-1867918650, new bd2((Object) m7aVar4, (Object) nf0Var, (byte) 12), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    c0g c0gVar = (c0g) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    c0gVar.getClass();
                                                    n86.b(ul8.N(1802377770, new c6((Object) m7aVar4, (Object) c0gVar, (byte) 26), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((bl5) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(1541446229, new xc2(m7aVar4, (byte) 2), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    vrc vrcVar = (vrc) obj6;
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vrcVar.getClass();
                                                    n86.b(ul8.N(-1073939689, new c6((Object) m7aVar4, (Object) vrcVar, (byte) 28), uu5Var9), uu5Var9, 6);
                                                    break;
                                                case 5:
                                                    w55 w55Var = (w55) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    w55Var.getClass();
                                                    n86.b(ul8.N(366359298, new c6((Object) m7aVar4, (Object) w55Var, (byte) 21), uu5Var10), uu5Var10, 6);
                                                    break;
                                                default:
                                                    bu9 bu9Var = (bu9) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    bu9Var.getClass();
                                                    n86.b(ul8.N(-123130202, new bd2((Object) m7aVar4, (Object) bu9Var, (byte) 4), uu5Var11), uu5Var11, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b56 = 3;
                                    pe8Var.b(r1d.a(bl5.class), tw.C, new rt((byte) 5), ul8.N(544897267, new vt5() { // from class: ae2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b56;
                                            woi woiVar = woi.a;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    yt6 yt6Var = (yt6) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    yt6Var.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var5);
                                                    vu6 vu6Var = (vu6) d26.R(r1d.a(vu6.class), wziVarA2, null, new ge2((gc0) uu5Var5.k(zl9.a), yt6Var, (byte) 17), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var5);
                                                    String str = yt6Var.g;
                                                    boolean zI6 = uu5Var5.i(m7aVar4);
                                                    Object objT24 = uu5Var5.T();
                                                    if (zI6 || objT24 == a13.a) {
                                                        objT24 = new zc2(m7aVar4, (byte) 3);
                                                        uu5Var5.t0(objT24);
                                                    }
                                                    as4.n((et5) objT24, str, vu6Var, uu5Var5, 0);
                                                    break;
                                                case 1:
                                                    nf0 nf0Var = (nf0) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    nf0Var.getClass();
                                                    n86.b(ul8.N(-1867918650, new bd2((Object) m7aVar4, (Object) nf0Var, (byte) 12), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    c0g c0gVar = (c0g) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    c0gVar.getClass();
                                                    n86.b(ul8.N(1802377770, new c6((Object) m7aVar4, (Object) c0gVar, (byte) 26), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((bl5) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(1541446229, new xc2(m7aVar4, (byte) 2), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    vrc vrcVar = (vrc) obj6;
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vrcVar.getClass();
                                                    n86.b(ul8.N(-1073939689, new c6((Object) m7aVar4, (Object) vrcVar, (byte) 28), uu5Var9), uu5Var9, 6);
                                                    break;
                                                case 5:
                                                    w55 w55Var = (w55) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    w55Var.getClass();
                                                    n86.b(ul8.N(366359298, new c6((Object) m7aVar4, (Object) w55Var, (byte) 21), uu5Var10), uu5Var10, 6);
                                                    break;
                                                default:
                                                    bu9 bu9Var = (bu9) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    bu9Var.getClass();
                                                    n86.b(ul8.N(-123130202, new bd2((Object) m7aVar4, (Object) bu9Var, (byte) 4), uu5Var11), uu5Var11, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b57 = 1;
                                    pe8Var.b(r1d.a(x84.class), tw.D, new rt((byte) 2), ul8.N(-936347397, new vt5() { // from class: wd2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b57;
                                            a6a a6aVar4 = a6aVar3;
                                            m7a m7aVar4 = m7aVar3;
                                            woi woiVar = woi.a;
                                            switch (b110) {
                                                case 0:
                                                    qvb qvbVar = (qvb) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    qvbVar.getClass();
                                                    n86.b(ul8.N(1032913703, new g5((Object) m7aVar4, (Object) a6aVar4, (Object) qvbVar, (byte) 23), uu5Var5), uu5Var5, 6);
                                                    break;
                                                case 1:
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((x84) obj6).getClass();
                                                    if (!uu5Var6.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var6.b0();
                                                    } else {
                                                        n86.b(ul8.N(-1030501923, new ad2(m7aVar4, a6aVar4), uu5Var6), uu5Var6, 6);
                                                    }
                                                    break;
                                                case 2:
                                                    ond ondVar = (ond) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ondVar.getClass();
                                                    m7a m7aVar5 = m7aVar3;
                                                    boolean zI6 = uu5Var7.i(m7aVar5);
                                                    Object objT24 = uu5Var7.T();
                                                    if (zI6 || objT24 == a13.a) {
                                                        b0 b0Var = new b0(1, m7aVar5, m7a.class, "goTo", "goTo(Lcom/cinopsys/movieshows/ui/navigation/CinopsysKey;)V", 0, (byte) 1);
                                                        uu5Var7.t0(b0Var);
                                                        objT24 = b0Var;
                                                    }
                                                    cf2.b(ondVar, m7aVar5, a6aVar3, (gt5) ((fu5) objT24), uu5Var7, iIntValue4 & 14);
                                                    break;
                                                default:
                                                    tx9 tx9Var = (tx9) obj6;
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    tx9Var.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var8);
                                                    n86.b(ul8.N(1911166440, new aj((Object) m7aVar3, (Object) a6aVar3, d26.R(r1d.a(l0a.class), wziVarA2, null, new ge2((gc0) uu5Var8.k(zl9.a), tx9Var, (byte) 7), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var8), (Object) tx9Var, (byte) 16), uu5Var8), uu5Var8, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b58 = 4;
                                    pe8Var.b(r1d.a(vrc.class), tw.A, new rt((byte) 3), ul8.N(-1474635595, new vt5() { // from class: ae2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b58;
                                            woi woiVar = woi.a;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    yt6 yt6Var = (yt6) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    yt6Var.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var5);
                                                    vu6 vu6Var = (vu6) d26.R(r1d.a(vu6.class), wziVarA2, null, new ge2((gc0) uu5Var5.k(zl9.a), yt6Var, (byte) 17), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var5);
                                                    String str = yt6Var.g;
                                                    boolean zI6 = uu5Var5.i(m7aVar4);
                                                    Object objT24 = uu5Var5.T();
                                                    if (zI6 || objT24 == a13.a) {
                                                        objT24 = new zc2(m7aVar4, (byte) 3);
                                                        uu5Var5.t0(objT24);
                                                    }
                                                    as4.n((et5) objT24, str, vu6Var, uu5Var5, 0);
                                                    break;
                                                case 1:
                                                    nf0 nf0Var = (nf0) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    nf0Var.getClass();
                                                    n86.b(ul8.N(-1867918650, new bd2((Object) m7aVar4, (Object) nf0Var, (byte) 12), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    c0g c0gVar = (c0g) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    c0gVar.getClass();
                                                    n86.b(ul8.N(1802377770, new c6((Object) m7aVar4, (Object) c0gVar, (byte) 26), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((bl5) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(1541446229, new xc2(m7aVar4, (byte) 2), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    vrc vrcVar = (vrc) obj6;
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vrcVar.getClass();
                                                    n86.b(ul8.N(-1073939689, new c6((Object) m7aVar4, (Object) vrcVar, (byte) 28), uu5Var9), uu5Var9, 6);
                                                    break;
                                                case 5:
                                                    w55 w55Var = (w55) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    w55Var.getClass();
                                                    n86.b(ul8.N(366359298, new c6((Object) m7aVar4, (Object) w55Var, (byte) 21), uu5Var10), uu5Var10, 6);
                                                    break;
                                                default:
                                                    bu9 bu9Var = (bu9) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    bu9Var.getClass();
                                                    n86.b(ul8.N(-123130202, new bd2((Object) m7aVar4, (Object) bu9Var, (byte) 4), uu5Var11), uu5Var11, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    final byte b59 = 5;
                                    pe8Var.b(r1d.a(w55.class), tw.B, new rt((byte) 4), ul8.N(-34336608, new vt5() { // from class: ae2
                                        @Override // defpackage.vt5
                                        public final Object g(Object obj6, Object obj7, Object obj8) {
                                            byte b110 = b59;
                                            woi woiVar = woi.a;
                                            m7a m7aVar4 = m7aVar3;
                                            switch (b110) {
                                                case 0:
                                                    yt6 yt6Var = (yt6) obj6;
                                                    uu5 uu5Var5 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    yt6Var.getClass();
                                                    wzi wziVarA2 = zl9.a(uu5Var5);
                                                    vu6 vu6Var = (vu6) d26.R(r1d.a(vu6.class), wziVarA2, null, new ge2((gc0) uu5Var5.k(zl9.a), yt6Var, (byte) 17), wziVarA2 instanceof q76 ? ((q76) wziVarA2).c() : ug3.b, uu5Var5);
                                                    String str = yt6Var.g;
                                                    boolean zI6 = uu5Var5.i(m7aVar4);
                                                    Object objT24 = uu5Var5.T();
                                                    if (zI6 || objT24 == a13.a) {
                                                        objT24 = new zc2(m7aVar4, (byte) 3);
                                                        uu5Var5.t0(objT24);
                                                    }
                                                    as4.n((et5) objT24, str, vu6Var, uu5Var5, 0);
                                                    break;
                                                case 1:
                                                    nf0 nf0Var = (nf0) obj6;
                                                    uu5 uu5Var6 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    nf0Var.getClass();
                                                    n86.b(ul8.N(-1867918650, new bd2((Object) m7aVar4, (Object) nf0Var, (byte) 12), uu5Var6), uu5Var6, 6);
                                                    break;
                                                case 2:
                                                    c0g c0gVar = (c0g) obj6;
                                                    uu5 uu5Var7 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    c0gVar.getClass();
                                                    n86.b(ul8.N(1802377770, new c6((Object) m7aVar4, (Object) c0gVar, (byte) 26), uu5Var7), uu5Var7, 6);
                                                    break;
                                                case 3:
                                                    uu5 uu5Var8 = (uu5) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((bl5) obj6).getClass();
                                                    if (!uu5Var8.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        uu5Var8.b0();
                                                    } else {
                                                        n86.b(ul8.N(1541446229, new xc2(m7aVar4, (byte) 2), uu5Var8), uu5Var8, 6);
                                                    }
                                                    break;
                                                case 4:
                                                    vrc vrcVar = (vrc) obj6;
                                                    uu5 uu5Var9 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    vrcVar.getClass();
                                                    n86.b(ul8.N(-1073939689, new c6((Object) m7aVar4, (Object) vrcVar, (byte) 28), uu5Var9), uu5Var9, 6);
                                                    break;
                                                case 5:
                                                    w55 w55Var = (w55) obj6;
                                                    uu5 uu5Var10 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    w55Var.getClass();
                                                    n86.b(ul8.N(366359298, new c6((Object) m7aVar4, (Object) w55Var, (byte) 21), uu5Var10), uu5Var10, 6);
                                                    break;
                                                default:
                                                    bu9 bu9Var = (bu9) obj6;
                                                    uu5 uu5Var11 = (uu5) obj7;
                                                    ((Integer) obj8).getClass();
                                                    bu9Var.getClass();
                                                    n86.b(ul8.N(-123130202, new bd2((Object) m7aVar4, (Object) bu9Var, (byte) 4), uu5Var11), uu5Var11, 6);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    }, uu5Var4));
                                    ju0 ju0Var = new ju0(pe8Var, new LinkedHashMap(), (byte) 8);
                                    uu5Var4.r(false);
                                    v76.m(kzfVar, null, null, et5Var3, listO, null, null, gt5Var3, gt5Var4, ut5Var, ju0Var, uu5Var4, 805306368);
                                } else {
                                    uu5Var4.b0();
                                }
                                return woi.a;
                            }
                        }, uu5Var3), uu5Var3, 48);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 48);
            wzi wziVarA2 = zl9.a(uu5Var);
            uu5Var2 = uu5Var;
            oae oaeVar = (oae) d26.R(r1d.a(oae.class), wziVarA2, null, (szi) uu5Var.k(zk4Var), v76.I(wziVarA2), uu5Var2);
            n86.c(ul8.N(1559414406, new oa0(oaeVar, zsk.B(oaeVar.d, uu5Var2), (byte) 3), uu5Var2), uu5Var2, 6);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ld2(m7aVar, a6aVar, epaVar, et5Var, gt5Var, i, (byte) 0);
        }
    }

    public static void a0(String str, Object obj) {
        ClassCastException classCastException = new ClassCastException(lra.p(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        e77.U(classCastException, bki.class.getName());
        throw classCastException;
    }

    public static final void b(fd7 fd7Var, sr9 sr9Var, ym7 ym7Var, nm7 nm7Var, uu5 uu5Var, int i) {
        nm7 nm7Var2;
        ym7 ym7Var2;
        sr9 sr9Var2;
        uu5Var.k0(1055276397);
        int i2 = (uu5Var.i(fd7Var) ? 4 : 2) | i | (uu5Var.g(sr9Var) ? 32 : 16) | (uu5Var.g(ym7Var) ? 256 : 128) | (uu5Var.g(nm7Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            nm7Var2 = nm7Var;
            mm7 mm7Var = new mm7(ym7Var, sr9Var, nm7Var2, tl8.N(fd7Var, uu5Var), (byte) 0);
            ym7Var2 = ym7Var;
            sr9Var2 = sr9Var;
            dtk.c(ul8.N(-933153643, mm7Var, uu5Var), uu5Var, 6);
        } else {
            nm7Var2 = nm7Var;
            ym7Var2 = ym7Var;
            sr9Var2 = sr9Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s01(fd7Var, sr9Var2, ym7Var2, nm7Var2, i);
        }
    }

    public static final Object[] b0(Collection collection) {
        collection.getClass();
        int size = collection.size();
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArrCopyOf = new Object[size];
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    objArrCopyOf[i] = it.next();
                    if (i2 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                    } else if (!it.hasNext()) {
                        return Arrays.copyOf(objArrCopyOf, i2);
                    }
                    i = i2;
                }
            }
        }
        return a;
    }

    public static final void c(qgi qgiVar, ngi ngiVar, Object obj, Object obj2, id5 id5Var, uu5 uu5Var, int i) {
        uu5Var.k0(867041821);
        int i2 = (uu5Var.g(qgiVar) ? 4 : 2) | i | (uu5Var.g(ngiVar) ? 32 : 16) | (uu5Var.g(obj) ? 256 : 128) | (uu5Var.g(obj2) ? 2048 : 1024) | (uu5Var.g(id5Var) ? 16384 : 8192);
        if (!uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            uu5Var.b0();
        } else if (qgiVar.h()) {
            ngiVar.g(obj, obj2, id5Var);
        } else {
            ngiVar.h(obj2, id5Var, null, null);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ld2(qgiVar, ngiVar, obj, obj2, id5Var, i, (byte) 2);
        }
    }

    public static final Object[] c0(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        collection.getClass();
        objArr.getClass();
        int size = collection.size();
        int i = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    objNewInstance.getClass();
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i2 = i + 1;
                    objArrCopyOf[i] = it.next();
                    if (i2 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf != objArr) {
                            return Arrays.copyOf(objArrCopyOf, i2);
                        }
                        objArr[i2] = null;
                        return objArr;
                    }
                    i = i2;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    public static final void d(m7a m7aVar, a6a a6aVar, String str, et5 et5Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1525619374);
        byte b2 = 2;
        int i2 = i | (uu5Var.i(m7aVar) ? 4 : 2) | (uu5Var.i(a6aVar) ? 32 : 16) | (uu5Var.g(str) ? 256 : 128) | (uu5Var.i(et5Var) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            qvb qvbVar = new qvb(str);
            wzi wziVarA = zl9.a(uu5Var);
            byte b3 = 27;
            mxb mxbVar = (mxb) d26.R(r1d.a(mxb.class), wziVarA, null, new ge2((gc0) uu5Var.k(zl9.a), qvbVar, b3), wziVarA instanceof q76 ? ((q76) wziVarA).c() : ug3.b, uu5Var);
            boolean zI = uu5Var.i(m7aVar);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new od2(m7aVar, b3);
                uu5Var.t0(objT);
            }
            et5 et5Var2 = (et5) objT;
            boolean zI2 = uu5Var.i(a6aVar) | uu5Var.i(m7aVar);
            Object objT2 = uu5Var.T();
            byte b4 = 5;
            if (zI2 || objT2 == jy1Var) {
                objT2 = new ad2(b4, a6aVar, m7aVar);
                uu5Var.t0(objT2);
            }
            ut5 ut5Var = (ut5) objT2;
            boolean zI3 = uu5Var.i(a6aVar) | uu5Var.i(m7aVar);
            Object objT3 = uu5Var.T();
            byte b5 = 6;
            if (zI3 || objT3 == jy1Var) {
                objT3 = new ad2(b5, a6aVar, m7aVar);
                uu5Var.t0(objT3);
            }
            ut5 ut5Var2 = (ut5) objT3;
            boolean zI4 = uu5Var.i(m7aVar);
            Object objT4 = uu5Var.T();
            if (zI4 || objT4 == jy1Var) {
                objT4 = new jd2(m7aVar, b4);
                uu5Var.t0(objT4);
            }
            wt5 wt5Var = (wt5) objT4;
            boolean zI5 = uu5Var.i(m7aVar);
            Object objT5 = uu5Var.T();
            if (zI5 || objT5 == jy1Var) {
                objT5 = new gd2(m7aVar, b5);
                uu5Var.t0(objT5);
            }
            vt5 vt5Var = (vt5) objT5;
            boolean zI6 = uu5Var.i(m7aVar);
            Object objT6 = uu5Var.T();
            if (zI6 || objT6 == jy1Var) {
                objT6 = new rd2(m7aVar, b5);
                uu5Var.t0(objT6);
            }
            ut5 ut5Var3 = (ut5) objT6;
            boolean zI7 = uu5Var.i(m7aVar);
            Object objT7 = uu5Var.T();
            if (zI7 || objT7 == jy1Var) {
                objT7 = new sd2(m7aVar, b2);
                uu5Var.t0(objT7);
            }
            et5 et5Var3 = (et5) objT7;
            boolean zI8 = uu5Var.i(m7aVar);
            Object objT8 = uu5Var.T();
            if (zI8 || objT8 == jy1Var) {
                objT8 = new qd2(m7aVar, (byte) 20);
                uu5Var.t0(objT8);
            }
            gt5 gt5Var = (gt5) objT8;
            boolean zI9 = uu5Var.i(m7aVar);
            Object objT9 = uu5Var.T();
            if (zI9 || objT9 == jy1Var) {
                objT9 = new qd2(m7aVar, (byte) 21);
                uu5Var.t0(objT9);
            }
            gt5 gt5Var2 = (gt5) objT9;
            boolean zI10 = uu5Var.i(m7aVar);
            Object objT10 = uu5Var.T();
            if (zI10 || objT10 == jy1Var) {
                objT10 = new qd2(m7aVar, (byte) 22);
                uu5Var.t0(objT10);
            }
            gt5 gt5Var3 = (gt5) objT10;
            boolean zI11 = uu5Var.i(m7aVar);
            Object objT11 = uu5Var.T();
            if (zI11 || objT11 == jy1Var) {
                objT11 = new qd2(m7aVar, (byte) 15);
                uu5Var.t0(objT11);
            }
            gt5 gt5Var4 = (gt5) objT11;
            boolean zI12 = uu5Var.i(m7aVar);
            Object objT12 = uu5Var.T();
            if (zI12 || objT12 == jy1Var) {
                objT12 = new od2(m7aVar, (byte) 28);
                uu5Var.t0(objT12);
            }
            et5 et5Var4 = (et5) objT12;
            boolean zI13 = uu5Var.i(m7aVar);
            Object objT13 = uu5Var.T();
            if (zI13 || objT13 == jy1Var) {
                objT13 = new qd2(m7aVar, (byte) 16);
                uu5Var.t0(objT13);
            }
            gt5 gt5Var5 = (gt5) objT13;
            boolean zI14 = uu5Var.i(m7aVar);
            Object objT14 = uu5Var.T();
            if (zI14 || objT14 == jy1Var) {
                objT14 = new qd2(m7aVar, (byte) 17);
                uu5Var.t0(objT14);
            }
            gt5 gt5Var6 = (gt5) objT14;
            boolean zI15 = uu5Var.i(m7aVar);
            Object objT15 = uu5Var.T();
            if (zI15 || objT15 == jy1Var) {
                objT15 = new qd2(m7aVar, (byte) 18);
                uu5Var.t0(objT15);
            }
            gt5 gt5Var7 = (gt5) objT15;
            boolean zI16 = uu5Var.i(m7aVar);
            Object objT16 = uu5Var.T();
            if (zI16 || objT16 == jy1Var) {
                objT16 = new od2(m7aVar, (byte) 29);
                uu5Var.t0(objT16);
            }
            et5 et5Var5 = (et5) objT16;
            boolean zI17 = uu5Var.i(m7aVar);
            Object objT17 = uu5Var.T();
            if (zI17 || objT17 == jy1Var) {
                objT17 = new sd2(m7aVar, (byte) 0);
                uu5Var.t0(objT17);
            }
            et5 et5Var6 = (et5) objT17;
            boolean zI18 = uu5Var.i(m7aVar);
            Object objT18 = uu5Var.T();
            if (zI18 || objT18 == jy1Var) {
                objT18 = new sd2(m7aVar, (byte) 1);
                uu5Var.t0(objT18);
            }
            et5 et5Var7 = (et5) objT18;
            boolean zI19 = uu5Var.i(m7aVar);
            Object objT19 = uu5Var.T();
            if (zI19 || objT19 == jy1Var) {
                objT19 = new rd2(m7aVar, (byte) 5);
                uu5Var.t0(objT19);
            }
            ut5 ut5Var4 = (ut5) objT19;
            boolean zI20 = uu5Var.i(m7aVar);
            Object objT20 = uu5Var.T();
            if (zI20 || objT20 == jy1Var) {
                objT20 = new qd2(m7aVar, (byte) 19);
                uu5Var.t0(objT20);
            }
            n7b.s(str, true, 0, et5Var, et5Var2, ut5Var, ut5Var2, wt5Var, vt5Var, ut5Var3, et5Var3, gt5Var, gt5Var2, gt5Var3, gt5Var4, et5Var4, gt5Var5, gt5Var6, gt5Var7, et5Var5, et5Var6, et5Var7, ut5Var4, (gt5) objT20, mxbVar, uu5Var, (i2 >> 6) & 8190);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj((byte) 14, i, (Object) m7aVar, (Object) a6aVar, (Object) str, (Object) et5Var);
        }
    }

    public static final long d0(int i, yk4 yk4Var) {
        if (yk4Var.compareTo(yk4.SECONDS) > 0) {
            return e0(i, yk4Var);
        }
        return t(TimeUnit.NANOSECONDS.convert(i, yk4Var.q));
    }

    public static final long e(long j, long j2) {
        if (j != 4611686018427387903L && j != -4611686018427387903L) {
            return (j2 == 4611686018427387903L || j2 == -4611686018427387903L) ? j2 : zsk.v(j + j2, -4611686018427387903L, 4611686018427387903L);
        }
        if ((-4611686018427387903L >= j2 || j2 >= 4611686018427387903L) && (j2 ^ j) < 0) {
            return 9223372036854759646L;
        }
        return j;
    }

    public static final long e0(long j, yk4 yk4Var) {
        TimeUnit timeUnit = yk4Var.q;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long jConvert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-jConvert) <= j && j <= jConvert) {
            return t(timeUnit2.convert(j, timeUnit));
        }
        if (yk4Var.compareTo(yk4.MILLISECONDS) < 0) {
            return s(zsk.v(TimeUnit.MILLISECONDS.convert(j, timeUnit), -4611686018427387903L, 4611686018427387903L));
        }
        long jSignum = Long.signum(j);
        if (j < -9223372036854775807L) {
            j = -9223372036854775807L;
        }
        return s(ick.F(Math.abs(j), yk4Var) * jSignum);
    }

    public static Collection f(Object obj) {
        if ((obj instanceof zc7) && !(obj instanceof ad7)) {
            a0("kotlin.collections.MutableCollection", obj);
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e2) {
            e77.U(e2, bki.class.getName());
            throw e2;
        }
    }

    public static final rgi f0(Object obj, String str, uu5 uu5Var, int i, int i2) {
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = new rgi(new f4a(obj), null);
            uu5Var.t0(objT);
        }
        rgi rgiVar = (rgi) objT;
        rgiVar.a(obj, uu5Var, (i & 8) | 48 | (i & 14));
        Object objT2 = uu5Var.T();
        if (objT2 == jy1Var) {
            objT2 = new iqd((Object) rgiVar, (byte) 16);
            uu5Var.t0(objT2);
        }
        jn4.c(rgiVar, (gt5) objT2, uu5Var);
        return rgiVar;
    }

    public static Map g(Object obj) {
        if ((obj instanceof zc7) && !(obj instanceof dd7)) {
            a0("kotlin.collections.MutableMap", obj);
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e2) {
            e77.U(e2, bki.class.getName());
            throw e2;
        }
    }

    public static void g0(Object obj, String str, String str2) {
        String strE = E(str);
        if (Log.isLoggable(strE, 5)) {
            Log.w(strE, String.format(str2, obj));
        }
    }

    public static void h(int i, Object obj) {
        if (obj == null || K(i, obj)) {
            return;
        }
        a0("kotlin.jvm.functions.Function" + i, obj);
        throw null;
    }

    public static void h0(maa maaVar, pyc pycVar) {
        pycVar.b0(maaVar.a);
        pycVar.writeByte(10);
        pycVar.b0(maaVar.b);
        pycVar.writeByte(10);
        pycVar.b0(maaVar.c);
        pycVar.writeByte(10);
        Set<Map.Entry> setEntrySet = maaVar.d.a.entrySet();
        Iterator it = setEntrySet.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        pycVar.b0(size);
        pycVar.writeByte(10);
        for (Map.Entry entry : setEntrySet) {
            for (String str : (List) entry.getValue()) {
                pycVar.I((String) entry.getKey());
                pycVar.I(":");
                pycVar.I(str);
                pycVar.writeByte(10);
            }
        }
    }

    public static vg1 l(kag kagVar, Application application, gy0 gy0Var, u54 u54Var, boolean z, m64 m64Var, zkc zkcVar, boolean z2, mu5 mu5Var, vv0 vv0Var) {
        mu5Var.getClass();
        int i = ch1.a[kagVar.ordinal()];
        if (i == 1) {
            return new yrf(u54Var, new Handler(application.getMainLooper()), zkcVar, vv0Var);
        }
        if (i == 2) {
            return new ki1(new ci1(application, false), new Handler(application.getMainLooper()), u54Var, m64Var, zkcVar, z2);
        }
        if (i == 3) {
            try {
                Context applicationContext = application.getApplicationContext();
                applicationContext.getClass();
                return new vn(applicationContext, u54Var, z, new Handler(application.getMainLooper()), gy0Var, zkcVar, m64Var);
            } catch (NoClassDefFoundError e2) {
                Log.e("[Purchases] - ERROR", "Make sure purchases-amazon is added as dependency", e2);
                throw e2;
            }
        }
        if (i == 4) {
            try {
                Context applicationContext2 = application.getApplicationContext();
                applicationContext2.getClass();
                return zr4.D(zkcVar, applicationContext2, mu5Var, u54Var);
            } catch (NoClassDefFoundError e3) {
                Log.e("[Purchases] - ERROR", "Make sure purchases-galaxy is added as dependency", e3);
                throw e3;
            }
        }
        Log.e("[Purchases] - ERROR", "Incompatible store (" + kagVar + ") used");
        ds.h(kagVar, ") used", "Couldn't configure SDK. Incompatible store (");
        return null;
    }

    public static final rgi m(qgi qgiVar, Object obj, Object obj2, uu5 uu5Var, int i) {
        int i2 = (i & 14) ^ 6;
        boolean z = true;
        boolean z2 = (i2 > 4 && uu5Var.g(qgiVar)) || (i & 6) == 4;
        Object objT = uu5Var.T();
        Object obj3 = a13.a;
        if (z2 || objT == obj3) {
            objT = new rgi(new f4a(obj), qgiVar);
            uu5Var.t0(objT);
        }
        rgi rgiVar = (rgi) objT;
        if ((i2 <= 4 || !uu5Var.g(qgiVar)) && (i & 6) != 4) {
            z = false;
        }
        boolean zG = z | uu5Var.g(rgiVar);
        Object objT2 = uu5Var.T();
        if (zG || objT2 == obj3) {
            objT2 = new i2b(qgiVar, rgiVar, (byte) 17);
            uu5Var.t0(objT2);
        }
        jn4.c(rgiVar, (gt5) objT2, uu5Var);
        if (qgiVar.h()) {
            rgiVar.l(obj, obj2);
            return rgiVar;
        }
        rgiVar.s(obj2);
        rgiVar.k.setValue(Boolean.FALSE);
        return rgiVar;
    }

    public static final jgi n(qgi qgiVar, zji zjiVar, String str, uu5 uu5Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            str = "DeferredAnimation";
        }
        boolean zG = uu5Var.g(qgiVar);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (zG || objT == obj) {
            objT = new jgi(qgiVar, zjiVar, str);
            uu5Var.t0(objT);
        }
        jgi jgiVar = (jgi) objT;
        boolean zG2 = uu5Var.g(qgiVar) | uu5Var.i(jgiVar);
        Object objT2 = uu5Var.T();
        if (zG2 || objT2 == obj) {
            objT2 = new b5h(qgiVar, jgiVar, (byte) 5);
            uu5Var.t0(objT2);
        }
        jn4.c(jgiVar, (gt5) objT2, uu5Var);
        if (qgiVar.h()) {
            jgiVar.e();
        }
        return jgiVar;
    }

    public static final ngi o(qgi qgiVar, Object obj, Object obj2, id5 id5Var, zji zjiVar, uu5 uu5Var, int i) {
        boolean zG = uu5Var.g(qgiVar);
        Object objT = uu5Var.T();
        Object obj3 = a13.a;
        if (zG || objT == obj3) {
            syf syfVarR = xw2.r();
            gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
            syf syfVarU = xw2.u(syfVarR);
            try {
                j30 j30Var = (j30) zjiVar.a.j(obj2);
                j30Var.d();
                objT = new ngi(qgiVar, obj, j30Var, zjiVar);
                xw2.x(syfVarR, syfVarU, gt5VarE);
                uu5Var.t0(objT);
            } catch (Throwable th) {
                xw2.x(syfVarR, syfVarU, gt5VarE);
                throw th;
            }
        }
        ngi ngiVar = (ngi) objT;
        c(qgiVar, ngiVar, obj, obj2, id5Var, uu5Var, 0);
        boolean zG2 = uu5Var.g(qgiVar) | uu5Var.g(ngiVar);
        Object objT2 = uu5Var.T();
        if (zG2 || objT2 == obj3) {
            objT2 = new i2b(qgiVar, ngiVar, (byte) 16);
            uu5Var.t0(objT2);
        }
        jn4.c(ngiVar, (gt5) objT2, uu5Var);
        return ngiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object p(s13 s13Var, egc egcVar) {
        if (!((rr9) s13Var).q.F) {
            j17.c("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        scb scbVar = (scb) rn3.S(s13Var).U;
        scbVar.getClass();
        return e9e.z(scbVar, egcVar);
    }

    public static void q(Object obj, String str, String str2) {
        String strE = E(str);
        if (Log.isLoggable(strE, 3)) {
            Log.d(strE, String.format(str2, obj));
        }
    }

    public static gri r(Integer num, boolean z, List list) {
        Object obj;
        int iIntValue = num != null ? num.intValue() : z ? 0 : 2020114;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            gri griVar = (gri) obj2;
            if (griVar.i) {
                int i = iIntValue + 1;
                int i2 = griVar.b;
                if (i <= i2 && i2 <= 2020114) {
                    arrayList.add(obj2);
                }
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int i3 = ((gri) next).b;
                do {
                    Object next2 = it.next();
                    int i4 = ((gri) next2).b;
                    if (i3 < i4) {
                        next = next2;
                        i3 = i4;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (gri) obj;
    }

    public static final long s(long j) {
        long j2 = (j << 1) + 1;
        uk4.t.getClass();
        int i = wk4.a;
        return j2;
    }

    public static final long t(long j) {
        xw2 xw2Var = uk4.t;
        long j2 = j << 1;
        int i = wk4.a;
        return j2;
    }

    public static void u(String str, String str2, Exception exc) {
        String strE = E(str);
        if (Log.isLoggable(strE, 6)) {
            Log.e(strE, str2, exc);
        }
    }

    public static int w(String str, byte[] bArr, int i, int i2) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        if (bytes.length - i > i2) {
            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
        }
        System.arraycopy(bytes, 0, bArr, i, bytes.length);
        return i + bytes.length;
    }

    public static yr6 y(long j, long j2, uu5 uu5Var, int i) {
        yr6 yr6Var;
        ned nedVar = in2.u;
        long jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        long jE2 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
        cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
        yr6 yr6Var2 = cn2Var.i0;
        if (yr6Var2 == null) {
            yr6 yr6Var3 = new yr6(dn2.d(cn2Var, 25), dn2.d(cn2Var, 9), wl2.c(0.1f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
            cn2Var.i0 = yr6Var3;
            yr6Var = yr6Var3;
        } else {
            yr6Var = yr6Var2;
        }
        return yr6Var.a(j, j2, jE, jE2);
    }

    public r1 A(i1 i1Var) {
        return (r1) k1.j.getAndSet(i1Var, r1.c);
    }

    public void S(r1 r1Var, r1 r1Var2) {
        k1.i.lazySet(r1Var, r1Var2);
    }

    public void T(r1 r1Var, Thread thread) {
        k1.h.lazySet(r1Var, thread);
    }

    public boolean i(i1 i1Var, d1 d1Var, d1 d1Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k1.k;
        while (!atomicReferenceFieldUpdater.compareAndSet(i1Var, d1Var, d1Var2)) {
            if (atomicReferenceFieldUpdater.get(i1Var) != d1Var) {
                return false;
            }
        }
        return true;
    }

    public boolean j(t1 t1Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k1.l;
        while (!atomicReferenceFieldUpdater.compareAndSet(t1Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(t1Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public boolean k(t1 t1Var, r1 r1Var, r1 r1Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k1.j;
        while (!atomicReferenceFieldUpdater.compareAndSet(t1Var, r1Var, r1Var2)) {
            if (atomicReferenceFieldUpdater.get(t1Var) != r1Var) {
                return false;
            }
        }
        return true;
    }

    public int v(String str, byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        char cCharAt;
        int length = str.length();
        int i5 = i + i2;
        int i6 = 0;
        while (i6 < length && (i4 = i6 + i) < i5 && (cCharAt = str.charAt(i6)) < 128) {
            bArr[i4] = (byte) cCharAt;
            i6++;
        }
        if (i6 == length) {
            return i + length;
        }
        int i7 = i + i6;
        while (i6 < length) {
            char cCharAt2 = str.charAt(i6);
            if (cCharAt2 < 128 && i7 < i5) {
                bArr[i7] = (byte) cCharAt2;
                i7++;
            } else if (cCharAt2 < 2048 && i7 <= i5 - 2) {
                int i8 = i7 + 1;
                bArr[i7] = (byte) ((cCharAt2 >>> 6) | 960);
                i7 += 2;
                bArr[i8] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i7 > i5 - 3) {
                    if (i7 > i5 - 4) {
                        if (55296 > cCharAt2 || cCharAt2 > 57343 || ((i3 = i6 + 1) != str.length() && Character.isSurrogatePair(cCharAt2, str.charAt(i3)))) {
                            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                        }
                        return w(str, bArr, i, i2);
                    }
                    i6++;
                    if (i6 != str.length()) {
                        char cCharAt3 = str.charAt(i6);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i7] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i7 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            int i9 = i7 + 3;
                            bArr[i7 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i7 += 4;
                            bArr[i9] = (byte) ((codePoint & 63) | 128);
                        }
                    }
                    return w(str, bArr, i, i2);
                }
                bArr[i7] = (byte) ((cCharAt2 >>> '\f') | 480);
                int i10 = i7 + 2;
                bArr[i7 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                i7 += 3;
                bArr[i10] = (byte) ((cCharAt2 & '?') | 128);
            }
            i6++;
        }
        return i7;
    }

    public int x(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) < 128) {
            i++;
        }
        int iA = length;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 2048) {
                try {
                    iA += tvi.a(i, str);
                    break;
                } catch (qvi unused) {
                    return str.getBytes(StandardCharsets.UTF_8).length;
                }
            }
            iA += (127 - cCharAt) >>> 31;
            i++;
        }
        if (iA >= length) {
            return iA;
        }
        vbd.k(((long) iA) + 4294967296L);
        return 0;
    }

    public d1 z(i1 i1Var) {
        return (d1) k1.k.getAndSet(i1Var, d1.d);
    }
}
