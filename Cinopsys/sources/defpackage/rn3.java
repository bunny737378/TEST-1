package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.Log;
import com.cinopsys.movieshows.R;
import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.LocalDateTime;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class rn3 {
    public static final z04 a = new z04(1.0f, 1.0f);

    public static o37 A(int i, long j) {
        long j2 = i;
        long j3 = j2 / 1000000000;
        if ((j2 ^ 1000000000) < 0 && j3 * 1000000000 != j2) {
            j3--;
        }
        long j4 = j + j3;
        if ((j ^ j4) < 0 && (j3 ^ j) >= 0) {
            return j > 0 ? o37.v : o37.u;
        }
        if (j4 < -31557014167219200L) {
            return o37.u;
        }
        if (j4 > 31556889864403199L) {
            return o37.v;
        }
        long j5 = j2 % 1000000000;
        return new o37((int) (j5 + ((((j5 ^ 1000000000) & ((-j5) | j5)) >> 63) & 1000000000)), j4);
    }

    public static void A0(int i, List list, ehd ehdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        znk znkVar = (znk) ehdVar.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                znkVar.M(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        znkVar.D(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        znkVar.V(i3);
        while (i2 < list.size()) {
            znkVar.T(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static final xr9 B(yb3 yb3Var) {
        xr9 xr9Var = (xr9) yb3Var.R(ya6.D);
        if (xr9Var != null) {
            return xr9Var;
        }
        ds.r("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
        return null;
    }

    public static int B0(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yok)) {
            int iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i)).longValue()) * 9)) >>> 6;
                i++;
            }
            return iNumberOfLeadingZeros;
        }
        yok yokVar = (yok) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i < size) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(yokVar.d(i)) * 9)) >>> 6;
            i++;
        }
        return iNumberOfLeadingZeros2;
    }

    public static final id7 C(id7 id7Var) {
        id7Var.getClass();
        return id7Var.e().c() ? id7Var : new gka(id7Var);
    }

    public static int C0(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yok)) {
            int iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i)).longValue()) * 9)) >>> 6;
                i++;
            }
            return iNumberOfLeadingZeros;
        }
        yok yokVar = (yok) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i < size) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(yokVar.d(i)) * 9)) >>> 6;
            i++;
        }
        return iNumberOfLeadingZeros2;
    }

    public static final void D(yb3 yb3Var, Throwable th) {
        if (th instanceof mc4) {
            th = ((mc4) th).q;
        }
        try {
            bc3 bc3Var = (bc3) yb3Var.R(ya6.w);
            if (bc3Var != null) {
                bc3Var.w(yb3Var, th);
            } else {
                hz1.j0(yb3Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                gq4.G(runtimeException, th);
                th = runtimeException;
            }
            hz1.j0(yb3Var, th);
        }
    }

    public static int D0(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yok)) {
            int iC = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iC += tb2.c(9, 640, (jLongValue << 1) ^ (jLongValue >> 63)) >>> 6;
                i++;
            }
            return iC;
        }
        yok yokVar = (yok) list;
        int iC2 = 0;
        while (i < size) {
            long jD = yokVar.d(i);
            iC2 += tb2.c(9, 640, (jD << 1) ^ (jD >> 63)) >>> 6;
            i++;
        }
        return iC2;
    }

    public static final boolean E(ci7 ci7Var) {
        if (ci7Var.A == null) {
            return false;
        }
        ci7 ci7VarV = ci7Var.v();
        return (ci7VarV != null ? ci7VarV.A : null) == null || ci7Var.Z.b;
    }

    public static int E0(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof hok)) {
            int iC = 0;
            while (i < size) {
                iC += tb2.c(9, 640, ((Integer) list.get(i)).intValue()) >>> 6;
                i++;
            }
            return iC;
        }
        hok hokVar = (hok) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += tb2.c(9, 640, hokVar.e(i)) >>> 6;
            i++;
        }
        return iC2;
    }

    public static final sr9 F(sr9 sr9Var, fd7 fd7Var, bn7 bn7Var, dsa dsaVar, boolean z) {
        return sr9Var.K(new en7(fd7Var, bn7Var, dsaVar, z));
    }

    public static int F0(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof hok)) {
            int iC = 0;
            while (i < size) {
                iC += tb2.c(9, 640, ((Integer) list.get(i)).intValue()) >>> 6;
                i++;
            }
            return iC;
        }
        hok hokVar = (hok) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += tb2.c(9, 640, hokVar.e(i)) >>> 6;
            i++;
        }
        return iC2;
    }

    public static final long G(long j, long j2, float f) {
        tna tnaVar = in2.x;
        long jB = wl2.b(j, tnaVar);
        long jB2 = wl2.b(j2, tnaVar);
        float fD = wl2.d(jB);
        float fH = wl2.h(jB);
        float fG = wl2.g(jB);
        float fE = wl2.e(jB);
        float fD2 = wl2.d(jB2);
        float fH2 = wl2.h(jB2);
        float fG2 = wl2.g(jB2);
        float fE2 = wl2.e(jB2);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        return wl2.b(n(tl8.w(fH, fH2, f), tl8.w(fG, fG2, f), tl8.w(fE, fE2, f), tl8.w(fD, fD2, f), tnaVar), wl2.f(j2));
    }

    public static int G0(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof hok)) {
            int iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
                i++;
            }
            return iNumberOfLeadingZeros;
        }
        hok hokVar = (hok) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i < size) {
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros(hokVar.e(i)) * 9)) >>> 6;
            i++;
        }
        return iNumberOfLeadingZeros2;
    }

    public static final pq6 H(ut5 ut5Var, gt5 gt5Var) {
        m0 m0Var = new m0(ut5Var, (byte) 6);
        gt5Var.getClass();
        bki.h(1, gt5Var);
        return new pq6(m0Var, gt5Var, (byte) 29);
    }

    public static int H0(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof hok)) {
            int iB = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iB += tb2.b((iIntValue << 1) ^ (iIntValue >> 31), 9, 352) >>> 6;
                i++;
            }
            return iB;
        }
        hok hokVar = (hok) list;
        int iB2 = 0;
        while (i < size) {
            int iE = hokVar.e(i);
            iB2 += tb2.b((iE << 1) ^ (iE >> 31), 9, 352) >>> 6;
            i++;
        }
        return iB2;
    }

    public static final float I(long j) {
        en2 en2VarF = wl2.f(j);
        if (!bv3.u(en2VarF.b, 12884901888L)) {
            i17.a("The specified color must be encoded in an RGB color space. The supplied color space is ".concat(bv3.S(en2VarF.b)));
        }
        ked kedVar = ((ned) en2VarF).p;
        double dC = kedVar.c(wl2.h(j));
        float fC = (float) ((kedVar.c(wl2.e(j)) * 0.0722d) + (kedVar.c(wl2.g(j)) * 0.7152d) + (dC * 0.2126d));
        if (fC < 0.0f) {
            fC = 0.0f;
        }
        if (fC > 1.0f) {
            return 1.0f;
        }
        return fC;
    }

    public static int I0(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ((tb2.b(i << 3, 9, 352) >>> 6) + 4) * size;
    }

    /* JADX WARN: Code duplicated, block: B:189:0x0455  */
    /* JADX WARN: Code duplicated, block: B:190:0x046b  */
    /* JADX WARN: Instruction removed from duplicated block: B:190:0x046b, please report this as an issue */
    public static o37 J(CharSequence charSequence) {
        int i;
        s37 s37VarB;
        int i2;
        int i3;
        int i4;
        char cCharAt;
        char cCharAt2;
        charSequence.getClass();
        if (charSequence.length() == 0) {
            s37VarB = new j27(charSequence, "An empty string is not a valid Instant");
        } else {
            char cCharAt3 = charSequence.charAt(0);
            if (cCharAt3 == '+' || cCharAt3 == '-') {
                i = 1;
            } else {
                i = 0;
                cCharAt3 = ' ';
            }
            int iCharAt = 0;
            int i5 = i;
            while (i5 < charSequence.length() && '0' <= (cCharAt2 = charSequence.charAt(i5)) && cCharAt2 < ':') {
                iCharAt = (iCharAt * 10) + (charSequence.charAt(i5) - '0');
                i5++;
            }
            int i6 = i5 - i;
            if (i6 > 10) {
                s37VarB = nal.C(charSequence, "Expected at most 10 digits for the year number, got " + i6 + " digits");
            } else if (i6 != 10 || charSequence.charAt(i) < '2') {
                byte b = 4;
                if (i6 < 4) {
                    s37VarB = nal.C(charSequence, "The year number must be padded to 4 digits, got " + i6 + " digits");
                } else if (cCharAt3 == '+' && i6 == 4) {
                    s37VarB = nal.C(charSequence, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
                } else if (cCharAt3 != ' ' || i6 == 4) {
                    if (cCharAt3 == '-') {
                        iCharAt = -iCharAt;
                    }
                    int i7 = i5 + 16;
                    if (charSequence.length() < i7) {
                        s37VarB = nal.C(charSequence, "The input string is too short");
                    } else {
                        j27 j27VarB = nal.B(charSequence, "'-'", i5, new mn6((byte) 3));
                        if (j27VarB != null) {
                            s37VarB = j27VarB;
                        } else {
                            s37VarB = nal.B(charSequence, "'-'", i5 + 3, new mn6(b));
                            if (s37VarB == null && (s37VarB = nal.B(charSequence, "'T' or 't'", i5 + 6, new mn6((byte) 5))) == null && (s37VarB = nal.B(charSequence, "':'", i5 + 9, new mn6((byte) 6))) == null && (s37VarB = nal.B(charSequence, "':'", i5 + 12, new mn6((byte) 7))) == null) {
                                int[] iArr = nal.e;
                                for (int i8 = 0; i8 < 10; i8++) {
                                    j27 j27VarB2 = nal.B(charSequence, "an ASCII digit", iArr[i8] + i5, new mn6((byte) 8));
                                    if (j27VarB2 != null) {
                                        s37VarB = j27VarB2;
                                    }
                                }
                                int iD = nal.D(charSequence, i5 + 1);
                                int iD2 = nal.D(charSequence, i5 + 4);
                                int iD3 = nal.D(charSequence, i5 + 7);
                                int iD4 = nal.D(charSequence, i5 + 10);
                                int iD5 = nal.D(charSequence, i5 + 13);
                                int i9 = i5 + 15;
                                if (charSequence.charAt(i9) == '.') {
                                    i9 = i7;
                                    int iCharAt2 = 0;
                                    while (i9 < charSequence.length() && '0' <= (cCharAt = charSequence.charAt(i9)) && cCharAt < ':') {
                                        iCharAt2 = (iCharAt2 * 10) + (charSequence.charAt(i9) - '0');
                                        i9++;
                                    }
                                    int i10 = i9 - i7;
                                    if (1 > i10 || i10 >= 10) {
                                        s37VarB = nal.C(charSequence, "1..9 digits are supported for the fraction of the second, got " + i10 + " digits");
                                    } else {
                                        i2 = iCharAt2 * nal.d[9 - i10];
                                    }
                                } else {
                                    i2 = 0;
                                }
                                if (i9 >= charSequence.length()) {
                                    s37VarB = nal.C(charSequence, "The UTC offset at the end of the string is missing");
                                } else {
                                    char cCharAt4 = charSequence.charAt(i9);
                                    if (cCharAt4 == '+' || cCharAt4 == '-') {
                                        int length = charSequence.length() - i9;
                                        if (length > 9) {
                                            s37VarB = nal.C(charSequence, "The UTC offset string \"" + nal.J(charSequence.subSequence(i9, charSequence.length()).toString(), 16) + "\" is too long");
                                        } else if (length % 3 != 0) {
                                            s37VarB = nal.C(charSequence, "Invalid UTC offset string \"" + charSequence.subSequence(i9, charSequence.length()).toString() + '\"');
                                        } else {
                                            int[] iArr2 = nal.f;
                                            int i11 = 0;
                                            for (int i12 = 2; i11 < i12; i12 = 2) {
                                                int i13 = i9 + iArr2[i11];
                                                if (i13 >= charSequence.length()) {
                                                    break;
                                                }
                                                if (charSequence.charAt(i13) != ':') {
                                                    StringBuilder sbT = lra.t(i13, "Expected ':' at index ", ", got '");
                                                    sbT.append(charSequence.charAt(i13));
                                                    sbT.append('\'');
                                                    s37VarB = nal.C(charSequence, sbT.toString());
                                                } else {
                                                    i11++;
                                                }
                                            }
                                            int[] iArr3 = nal.g;
                                            int i14 = 0;
                                            while (i14 < 6 && (i4 = iArr3[i14] + i9) < charSequence.length()) {
                                                char cCharAt5 = charSequence.charAt(i4);
                                                int[] iArr4 = iArr3;
                                                if ('0' > cCharAt5 || cCharAt5 >= ':') {
                                                    StringBuilder sbT2 = lra.t(i4, "Expected an ASCII digit at index ", ", got '");
                                                    sbT2.append(charSequence.charAt(i4));
                                                    sbT2.append('\'');
                                                    s37VarB = nal.C(charSequence, sbT2.toString());
                                                } else {
                                                    i14++;
                                                    iArr3 = iArr4;
                                                }
                                            }
                                            int iD6 = nal.D(charSequence, i9 + 1);
                                            int iD7 = length > 3 ? nal.D(charSequence, i9 + 4) : 0;
                                            int iD8 = length > 6 ? nal.D(charSequence, i9 + 7) : 0;
                                            if (iD7 > 59) {
                                                s37VarB = nal.C(charSequence, "Expected offset-minute-of-hour in 0..59, got " + iD7);
                                            } else if (iD8 > 59) {
                                                s37VarB = nal.C(charSequence, "Expected offset-second-of-minute in 0..59, got " + iD8);
                                            } else if (iD6 <= 17 || (iD6 == 18 && iD7 == 0 && iD8 == 0)) {
                                                i3 = ((iD7 * 60) + (iD6 * 3600) + iD8) * (cCharAt4 == '-' ? -1 : 1);
                                                if (1 <= iD || iD >= 13) {
                                                    s37VarB = nal.C(charSequence, "Expected a month number in 1..12, got " + iD);
                                                } else if (1 > iD2) {
                                                    StringBuilder sbS = cg5.s(iD, iCharAt, "Expected a valid day-of-month for month ", " of year ", ", got ");
                                                    sbS.append(iD2);
                                                    s37VarB = nal.C(charSequence, sbS.toString());
                                                } else {
                                                    int i15 = iCharAt & 3;
                                                    if (iD2 > (iD != 2 ? (iD == 4 || iD == 6 || iD == 9 || iD == 11) ? 30 : 31 : i15 == 0 && (iCharAt % 100 != 0 || iCharAt % 400 == 0) ? 29 : 28)) {
                                                        StringBuilder sbS2 = cg5.s(iD, iCharAt, "Expected a valid day-of-month for month ", " of year ", ", got ");
                                                        sbS2.append(iD2);
                                                        s37VarB = nal.C(charSequence, sbS2.toString());
                                                    } else if (iD3 > 23) {
                                                        s37VarB = nal.C(charSequence, "Expected hour in 0..23, got " + iD3);
                                                    } else if (iD4 > 59) {
                                                        s37VarB = nal.C(charSequence, "Expected minute-of-hour in 0..59, got " + iD4);
                                                    } else if (iD5 > 59) {
                                                        s37VarB = nal.C(charSequence, "Expected second-of-minute in 0..59, got " + iD5);
                                                    } else {
                                                        long j = iCharAt;
                                                        long j2 = 365 * j;
                                                        long j3 = (j >= 0 ? ((j + 399) / 400) + (((j + 3) / 4) - ((j + 99) / 100)) + j2 : j2 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + ((long) (((iD * 367) - 362) / 12)) + ((long) (iD2 - 1));
                                                        if (iD > 2) {
                                                            j3 = (i15 != 0 || (iCharAt % 100 == 0 && iCharAt % 400 != 0)) ? j3 - 2 : (-1) + j3;
                                                        }
                                                        s37VarB = new r37(i2, (((j3 - 719528) * 86400) + ((long) (((iD4 * 60) + (iD3 * 3600)) + iD5))) - ((long) i3));
                                                    }
                                                }
                                            } else {
                                                s37VarB = nal.C(charSequence, "Expected an offset in -18:00..+18:00, got " + charSequence.subSequence(i9, charSequence.length()).toString());
                                            }
                                        }
                                    } else if (cCharAt4 == 'Z' || cCharAt4 == 'z') {
                                        int i16 = i9 + 1;
                                        if (charSequence.length() == i16) {
                                            i3 = 0;
                                            if (1 <= iD) {
                                                s37VarB = nal.C(charSequence, "Expected a month number in 1..12, got " + iD);
                                            } else {
                                                s37VarB = nal.C(charSequence, "Expected a month number in 1..12, got " + iD);
                                            }
                                        } else {
                                            s37VarB = nal.C(charSequence, "Extra text after the instant at position " + i16);
                                        }
                                    } else {
                                        s37VarB = nal.C(charSequence, "Expected the UTC offset at position " + i9 + ", got '" + cCharAt4 + '\'');
                                    }
                                }
                            }
                        }
                    }
                } else {
                    s37VarB = nal.C(charSequence, "A '+' or '-' sign is required for year numbers longer than 4 digits");
                }
            } else {
                s37VarB = nal.C(charSequence, "Expected at most 9 digits for the year number or year 1000000000, got " + i6 + " digits");
            }
        }
        return s37VarB.toInstant();
    }

    public static int J0(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ((tb2.b(i << 3, 9, 352) >>> 6) + 8) * size;
    }

    public static final rr9 K(h4a h4aVar) {
        int i;
        if (h4aVar == null || (i = h4aVar.u) == 0) {
            return null;
        }
        return (rr9) h4aVar.m(i - 1);
    }

    public static int K0(int i, ink inkVar, mpk mpkVar) {
        return (((352 - (Integer.numberOfLeadingZeros(i << 3) * 9)) >>> 6) << 1) + inkVar.c(mpkVar);
    }

    public static final void L(cvf cvfVar, dd0 dd0Var, int i) {
        while (true) {
            int i2 = cvfVar.v;
            if (i > i2 && i < cvfVar.u) {
                return;
            }
            if (i2 == 0 && i == 0) {
                return;
            }
            cvfVar.O();
            if (cvfVar.y(cvfVar.v)) {
                dd0Var.p();
            }
            cvfVar.k();
        }
    }

    public static boolean L0(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static final File M(Context context, String str) {
        context.getClass();
        str.getClass();
        return e9e.k(context, str.concat(".preferences_pb"));
    }

    public static final Object N(ss7 ss7Var, ds7 ds7Var, ut5 ut5Var, ojg ojgVar) {
        Object objQ;
        if (ds7Var != ds7.t) {
            return (ss7Var.i == ds7.q || (objQ = bv3.q(ojgVar, new ub2(ss7Var, ds7Var, ut5Var, null, (byte) 7))) != jc3.q) ? woi.a : objQ;
        }
        ds.i("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        return null;
    }

    public static final void O(pz3 pz3Var) {
        as autofillManager;
        ci7 ci7VarS = S(pz3Var);
        if (ci7VarS.M) {
            return;
        }
        gt gtVar = (gt) fi7.a(ci7VarS);
        if (!gt.d() || (autofillManager = gtVar.m14getAutofillManager()) == null) {
            return;
        }
        Rect rect = autofillManager.x;
        c1d c1dVar = autofillManager.v;
        ci7 ci7Var = (ci7) c1dVar.a.b(ci7VarS.t);
        if (ci7Var == null || ci7Var.y == -4) {
            return;
        }
        px6 px6Var = c1dVar.c;
        int iD = c1dVar.d(ci7Var);
        long[] jArr = (long[]) px6Var.c;
        long j = jArr[iD];
        long j2 = jArr[iD + 1];
        rect.set((int) (j >> 32), (int) j, (int) (j2 >> 32), (int) j2);
        autofillManager.q.g(autofillManager.u, ci7VarS.t, rect);
    }

    public static final gca P(pz3 pz3Var, int i) {
        gca gcaVar = ((rr9) pz3Var).q.z;
        gcaVar.getClass();
        if (gcaVar.q1() != pz3Var || !hca.g(i)) {
            return gcaVar;
        }
        gca gcaVar2 = gcaVar.P;
        gcaVar2.getClass();
        return gcaVar2;
    }

    public static final f56 Q(pz3 pz3Var) {
        return ((gt) T(pz3Var)).getGraphicsContext();
    }

    public static final gca R(pz3 pz3Var) {
        if (!((rr9) pz3Var).q.F) {
            j17.c("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        gca gcaVarP = P(pz3Var, 2);
        if (!gcaVarP.q1().F) {
            j17.c("LayoutCoordinates is not attached.");
        }
        return gcaVarP;
    }

    public static final ci7 S(pz3 pz3Var) {
        gca gcaVar = ((rr9) pz3Var).q.z;
        if (gcaVar != null) {
            return gcaVar.M;
        }
        throw lra.g("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final t0b T(pz3 pz3Var) {
        gt gtVar = S(pz3Var).G;
        if (gtVar != null) {
            return gtVar;
        }
        throw lra.g("This node does not have an owner.");
    }

    public static final long U(float f, long j) {
        int i;
        long jL = d26.L(ysf.d(f, j));
        int i2 = (int) (jL >> 32);
        if (i2 <= 0 || (i = (int) (jL & 4294967295L)) <= 0) {
            return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(i2 / Float.intBitsToFloat((int) (j >> 32)))) << 32) | (((long) Float.floatToRawIntBits(i / Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L);
    }

    public static final sr9 V(sr9 sr9Var, yqd yqdVar, dsa dsaVar, vu vuVar, boolean z, bg5 bg5Var, c3a c3aVar, po1 po1Var) {
        dsa dsaVar2 = dsa.q;
        pr9 pr9Var = pr9.q;
        return sr9Var.K(dsaVar == dsaVar2 ? dtk.g(pr9Var, dl6.c) : dtk.g(pr9Var, dl6.b)).K(new nqd(vuVar, po1Var, bg5Var, c3aVar, dsaVar, yqdVar, z, false));
    }

    public static final oyc W(rg5 rg5Var, hc3 hc3Var, oqe oqeVar, Object obj) {
        u32 u32Var;
        rg5 rg5VarG;
        s32.c.getClass();
        r32 r32Var = r32.a;
        byte b = 2;
        y9e y9eVar = (!(rg5Var instanceof u32) || (rg5VarG = (u32Var = (u32) rg5Var).g()) == null) ? new y9e(rg5Var, ip4.q, b) : new y9e(rg5VarG, u32Var.q, b);
        n5g n5gVarA = o5g.a(obj);
        return new oyc(n5gVarA, i53.z(hc3Var, (yb3) y9eVar.u, oqeVar.equals(nqe.a) ? lc3.q : lc3.v, new ji5(oqeVar, (rg5) y9eVar.t, n5gVarA, obj, (ja3) null)));
    }

    public static final long X(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * Float.intBitsToFloat((int) (j & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public static final int Y(long j) {
        return (int) (wl2.b(j, in2.e) >>> 32);
    }

    public static final byte[] Z(String str, Charset charset) {
        str.getClass();
        charset.getClass();
        return charset.equals(g52.a) ? edg.v0(str) : d26.s(charset.newEncoder(), str, 0, str.length());
    }

    public static final void a(qgi qgiVar, sr9 sr9Var, gt5 gt5Var, rg1 rg1Var, gt5 gt5Var2, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(511725103);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(qgiVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(rg1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(gt5Var2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 131072 : 65536;
        }
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new n3((byte) 10);
                uu5Var.t0(objT);
            }
            c(qgiVar, sr9Var, gt5Var, rg1Var, gt5Var2, (gt5) objT, cz2Var, uu5Var, (i2 & 14) | 196608 | (i2 & 112) | (i2 & 896) | (i2 & 7168) | (57344 & i2) | ((i2 << 3) & 3670016));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g00(qgiVar, sr9Var, gt5Var, rg1Var, gt5Var2, cz2Var, i);
        }
    }

    public static o37 a0(oa8 oa8Var, vah vahVar) {
        oa8Var.getClass();
        vahVar.getClass();
        Instant instant = oa8Var.q.G(vahVar.a).toInstant();
        instant.getClass();
        o37 o37Var = o37.u;
        return A(instant.getNano(), instant.getEpochSecond());
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    public static final void b(final Object obj, sr9 sr9Var, final gt5 gt5Var, rg1 rg1Var, final String str, gt5 gt5Var2, final cz2 cz2Var, uu5 uu5Var, final int i, final int i2) {
        int i3;
        gt5 gt5Var3;
        boolean z;
        final sr9 sr9Var2;
        final gt5 gt5Var4;
        final rg1 rg1Var2;
        f0d f0dVarW;
        gt5 gt5Var5;
        Object objT;
        int i4;
        uu5Var.k0(1501828832);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? uu5Var.g(obj) : uu5Var.i(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 256 : 128;
        }
        int i6 = i3 | 3072;
        if ((i & 24576) == 0) {
            i6 |= uu5Var.g(str) ? 16384 : 8192;
        }
        int i7 = i2 & 32;
        if (i7 == 0) {
            if ((196608 & i) == 0) {
                gt5Var3 = gt5Var2;
                i6 |= uu5Var.i(gt5Var3) ? 131072 : 65536;
            }
            if ((1572864 & i) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i4 = 1048576;
                } else {
                    i4 = 524288;
                }
                i6 |= i4;
            }
            if ((599187 & i6) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i6 & 1, z)) {
                if (i5 != 0) {
                    sr9Var = pr9.q;
                }
                rg1 rg1Var3 = xe8.u;
                if (i7 != 0) {
                    objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = new n3((byte) 9);
                        uu5Var.t0(objT);
                    }
                    gt5Var5 = (gt5) objT;
                } else {
                    gt5Var5 = gt5Var3;
                }
                rgi rgiVarF0 = bki.f0(obj, str, uu5Var, (i6 & 14) | ((i6 >> 9) & 112), 0);
                int i8 = i6 & 8176;
                int i9 = i6 >> 3;
                gt5 gt5Var6 = gt5Var5;
                sr9 sr9Var3 = sr9Var;
                a(rgiVarF0, sr9Var3, gt5Var, rg1Var3, gt5Var6, cz2Var, uu5Var, i8 | (57344 & i9) | (i9 & 458752));
                sr9Var2 = sr9Var3;
                rg1Var2 = rg1Var3;
                gt5Var4 = gt5Var6;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                gt5Var4 = gt5Var3;
                rg1Var2 = rg1Var;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: f00
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        rn3.b(obj, sr9Var2, gt5Var, rg1Var2, str, gt5Var4, cz2Var, (uu5) obj2, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i6 |= 196608;
        gt5Var3 = gt5Var2;
        if ((1572864 & i) == 0) {
            if (uu5Var.i(cz2Var)) {
                i4 = 1048576;
            } else {
                i4 = 524288;
            }
            i6 |= i4;
        }
        if ((599187 & i6) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i6 & 1, z)) {
            if (i5 != 0) {
                sr9Var = pr9.q;
            }
            rg1 rg1Var4 = xe8.u;
            if (i7 != 0) {
                objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = new n3((byte) 9);
                    uu5Var.t0(objT);
                }
                gt5Var5 = (gt5) objT;
            } else {
                gt5Var5 = gt5Var3;
            }
            rgi rgiVarF1 = bki.f0(obj, str, uu5Var, (i6 & 14) | ((i6 >> 9) & 112), 0);
            int i10 = i6 & 8176;
            int i11 = i6 >> 3;
            gt5 gt5Var7 = gt5Var5;
            sr9 sr9Var4 = sr9Var;
            a(rgiVarF1, sr9Var4, gt5Var, rg1Var4, gt5Var7, cz2Var, uu5Var, i10 | (57344 & i11) | (i11 & 458752));
            sr9Var2 = sr9Var4;
            rg1Var2 = rg1Var4;
            gt5Var4 = gt5Var7;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            gt5Var4 = gt5Var3;
            rg1Var2 = rg1Var;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: f00
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    rn3.b(obj, sr9Var2, gt5Var, rg1Var2, str, gt5Var4, cz2Var, (uu5) obj2, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final oa8 b0(o37 o37Var, vah vahVar) {
        o37Var.getClass();
        vahVar.getClass();
        try {
            Instant instantOfEpochSecond = Instant.ofEpochSecond(o37Var.q, o37Var.t);
            instantOfEpochSecond.getClass();
            return new oa8(LocalDateTime.ofInstant(instantOfEpochSecond, vahVar.a));
        } catch (DateTimeException e) {
            throw new at3(e, (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0, types: [gt5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r32v0, types: [java.lang.Object, uu5] */
    /* JADX WARN: Type inference failed for: r3v1, types: [gt5] */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.lang.Object, vab] */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11, types: [gt5] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v8 */
    public static final void c(final qgi qgiVar, sr9 sr9Var, gt5 gt5Var, rg1 rg1Var, final gt5 gt5Var2, gt5 gt5Var3, cz2 cz2Var, uu5 uu5Var, int i) {
        ?? r6;
        int i2;
        boolean z;
        y3a y3aVar;
        kzf kzfVar;
        t00 t00Var;
        Object obj;
        ?? r7;
        jgi jgiVar;
        boolean z2;
        int i3;
        int i4;
        gt5 gt5Var4 = gt5Var;
        znk znkVar = qgiVar.a;
        uu5Var.k0(1935038908);
        int i5 = (i & 6) == 0 ? (uu5Var.g(qgiVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i5 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i5 |= uu5Var.i(gt5Var4) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i5 |= uu5Var.g(rg1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i5 |= uu5Var.i(gt5Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i5 |= uu5Var.i(gt5Var3) ? 131072 : 65536;
        }
        cz2 cz2Var2 = cz2Var;
        if ((1572864 & i) == 0) {
            i5 |= uu5Var.i(cz2Var2) ? 1048576 : 524288;
        }
        if (uu5Var.Y(i5 & 1, (599187 & i5) != 599186)) {
            int i6 = i5 & 14;
            boolean z3 = i6 == 4;
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (z3 || objT == obj2) {
                objT = new t00(qgiVar, rg1Var);
                uu5Var.t0(objT);
            }
            t00 t00Var2 = (t00) objT;
            boolean z4 = i6 == 4;
            Object objT2 = uu5Var.T();
            if (z4 || objT2 == obj2) {
                Object[] objArr = {znkVar.q()};
                kzf kzfVar2 = new kzf();
                kzfVar2.addAll(ze0.e1(objArr));
                uu5Var.t0(kzfVar2);
                objT2 = kzfVar2;
            }
            final kzf kzfVar3 = (kzf) objT2;
            f4b f4bVar = qgiVar.d;
            f4b f4bVar2 = qgiVar.c;
            boolean zG = (i6 == 4) | uu5Var.g(f4bVar.getValue());
            Object objT3 = uu5Var.T();
            if (zG || objT3 == obj2) {
                long[] jArr = cod.a;
                objT3 = new y3a();
                uu5Var.t0(objT3);
            }
            y3a y3aVar2 = (y3a) objT3;
            if (!kzfVar3.contains(znkVar.q())) {
                kzfVar3.clear();
                kzfVar3.add(znkVar.q());
            }
            if (e77.i(znkVar.q(), f4bVar2.getValue()) && f4bVar.getValue() == null) {
                if (kzfVar3.size() != 1 || !e77.i(kzfVar3.get(0), znkVar.q())) {
                    kzfVar3.clear();
                    kzfVar3.add(znkVar.q());
                }
                if (y3aVar2.e != 1 || y3aVar2.c(znkVar.q())) {
                    y3aVar2.a();
                }
                t00Var2.b = rg1Var;
            }
            Object value = f4bVar.getValue();
            if (value == null || value.equals(znkVar.q())) {
                i2 = i5;
            } else {
                Object objJ = gt5Var2.j(value);
                i2 = i5;
                if (!e77.i(objJ, gt5Var2.j(f4bVar2.getValue()))) {
                    ListIterator listIterator = kzfVar3.listIterator();
                    int i7 = 0;
                    while (true) {
                        r5g r5gVar = (r5g) listIterator;
                        if (!r5gVar.hasNext()) {
                            i4 = -1;
                            break;
                        }
                        ListIterator listIterator2 = listIterator;
                        if (e77.i(gt5Var2.j(r5gVar.next()), objJ)) {
                            i4 = i7;
                            break;
                        } else {
                            i7++;
                            listIterator = listIterator2;
                        }
                    }
                    if (i4 == -1) {
                        kzfVar3.add(value);
                    } else if (!e77.i(kzfVar3.get(i4), value)) {
                        kzfVar3.set(i4, value);
                    }
                }
            }
            if (e77.i(znkVar.q(), f4bVar2.getValue())) {
                z = true;
            } else {
                ListIterator listIterator3 = kzfVar3.listIterator();
                int i8 = 0;
                while (true) {
                    r5g r5gVar2 = (r5g) listIterator3;
                    if (!r5gVar2.hasNext()) {
                        i3 = -1;
                        break;
                    }
                    ListIterator listIterator4 = listIterator3;
                    if (e77.i(gt5Var2.j(r5gVar2.next()), gt5Var2.j(f4bVar2.getValue()))) {
                        i3 = i8;
                        break;
                    } else {
                        i8++;
                        listIterator3 = listIterator4;
                    }
                }
                if (i3 == -1) {
                    kzfVar3.add(f4bVar2.getValue());
                    z = true;
                } else {
                    if (e77.i(kzfVar3.get(i3), f4bVar2.getValue())) {
                        z = true;
                        if (i3 != kzfVar3.size() - 1) {
                        }
                    } else {
                        z = true;
                    }
                    e77.i(f4bVar2.getValue(), kzfVar3.get(i3));
                    kzfVar3.remove(i3);
                    kzfVar3.add(f4bVar2.getValue());
                }
            }
            final Object value2 = f4bVar.getValue();
            boolean zG2 = uu5Var.g(value2);
            Object objT4 = uu5Var.T();
            if (zG2 || objT4 == obj2) {
                objT4 = value2 != null ? new vab(t00Var2, f4bVar2.getValue(), value2) : null;
                uu5Var.t0(objT4);
            }
            final ?? r5 = (vab) objT4;
            boolean zG3 = uu5Var.g(r5) | ((i2 & 458752) == 131072 ? z : false);
            Object objT5 = uu5Var.T();
            if (zG3 || objT5 == obj2) {
                objT5 = r5 != 0 ? !e77.i(gt5Var2.j(r5.b), gt5Var2.j(r5.c)) ? (w2a) gt5Var3.j(r5) : new w2a() : null;
                uu5Var.t0(objT5);
            }
            w2a w2aVar = (w2a) objT5;
            if (y3aVar2.b(f4bVar2.getValue()) && y3aVar2.b(znkVar.q()) && (value2 == null || y3aVar2.b(value2))) {
                uu5Var.i0(-296643706);
                uu5Var.r(false);
                y3aVar = y3aVar2;
                kzfVar = kzfVar3;
                t00Var = t00Var2;
                obj = obj2;
                r7 = gt5Var4;
            } else {
                uu5Var.i0(-301931128);
                y3aVar2.a();
                w2 w2Var = tl8.q(kzfVar3).c;
                int i9 = 0;
                for (int size = w2Var.size(); i9 < size; size = size) {
                    y3a y3aVar3 = y3aVar2;
                    w2 w2Var2 = w2Var;
                    final Object obj3 = w2Var2.get(i9);
                    int i10 = i9;
                    Object obj4 = obj2;
                    final cz2 cz2Var3 = cz2Var2;
                    final t00 t00Var3 = t00Var2;
                    final gt5 gt5Var5 = gt5Var4;
                    final w2a w2aVar2 = w2aVar;
                    y3aVar3.m(obj3, ul8.N(427839334, new ut5() { // from class: h00
                        @Override // defpackage.ut5
                        public final Object p(Object obj5, Object obj6) {
                            j83 j83Var;
                            h15 h15Var;
                            int iIndexOf;
                            uu5 uu5Var2 = (uu5) obj5;
                            int iIntValue = ((Integer) obj6).intValue();
                            if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                qgi qgiVar2 = qgiVar;
                                f4b f4bVar3 = qgiVar2.d;
                                f4b f4bVar4 = qgiVar2.c;
                                Object value3 = f4bVar3.getValue();
                                Object obj7 = obj3;
                                boolean zH = uu5Var2.h(e77.i(obj7, value3));
                                Object objT6 = uu5Var2.T();
                                vab vabVar = r5;
                                gt5 gt5Var6 = gt5Var5;
                                t00 t00Var4 = t00Var3;
                                jy1 jy1Var = a13.a;
                                if (zH || objT6 == jy1Var) {
                                    if (!e77.i(obj7, f4bVar3.getValue()) || vabVar == null) {
                                        j83Var = (e77.i(obj7, qgiVar2.f().b()) || e77.i(obj7, qgiVar2.f().d())) ? (j83) gt5Var6.j(t00Var4) : (j83) gt5Var6.j(new vab(t00Var4, qgiVar2.f().b(), obj7));
                                    } else {
                                        j83Var = (j83) gt5Var6.j(vabVar);
                                    }
                                    objT6 = j83Var;
                                    uu5Var2.t0(objT6);
                                }
                                j83 j83Var2 = (j83) objT6;
                                boolean zH2 = uu5Var2.h(e77.i(qgiVar2.f().d(), obj7)) | uu5Var2.h(e77.i(obj7, f4bVar3.getValue()));
                                Object objT7 = uu5Var2.T();
                                if (zH2 || objT7 == jy1Var) {
                                    if (e77.i(qgiVar2.f().d(), obj7) || (e77.i(obj7, f4bVar3.getValue()) && vabVar != null)) {
                                        h15Var = h15.b;
                                    } else {
                                        h15Var = (e77.i(obj7, qgiVar2.f().b()) || e77.i(obj7, qgiVar2.f().d())) ? ((j83) gt5Var6.j(t00Var4)).b : ((j83) gt5Var6.j(new vab(t00Var4, obj7, qgiVar2.f().b()))).b;
                                    }
                                    objT7 = h15Var;
                                    uu5Var2.t0(objT7);
                                }
                                h15 h15Var2 = (h15) objT7;
                                Object objT8 = uu5Var2.T();
                                if (objT8 == jy1Var) {
                                    objT8 = new o00(e77.i(obj7, f4bVar4.getValue()));
                                    uu5Var2.t0(objT8);
                                }
                                o00 o00Var = (o00) objT8;
                                wr4 wr4Var = j83Var2.a;
                                chk chkVar = new chk(j83Var2.c.h(), obj7);
                                o00Var.q.setValue(Boolean.valueOf(e77.i(obj7, f4bVar4.getValue())));
                                gt5 gt5Var7 = gt5Var2;
                                Object objJ2 = gt5Var7.j(obj7);
                                Object obj8 = value2;
                                o00Var.t.setValue(Boolean.valueOf((obj8 == null || !e77.i(objJ2, gt5Var7.j(obj8)) || e77.i(objJ2, gt5Var7.j(f4bVar4.getValue())) || e77.i(objJ2, gt5Var7.j(qgiVar2.a.q()))) ? false : true));
                                sr9 sr9VarK = chkVar.K(o00Var);
                                w2a w2aVar3 = w2aVar2;
                                er4 er4Var = null;
                                if (w2aVar3 != null) {
                                    if (e77.i(obj7, f4bVar3.getValue())) {
                                        er4Var = w2aVar3.a;
                                    } else if (e77.i(obj7, f4bVar4.getValue())) {
                                        er4Var = w2aVar3.b;
                                    }
                                }
                                boolean z5 = qgiVar2 instanceof fz3;
                                kzf kzfVar4 = kzfVar3;
                                boolean z6 = z5 && (iIndexOf = kzfVar4.indexOf(obj7)) >= 0 && iIndexOf >= kzfVar4.size() + (-3);
                                boolean zI = uu5Var2.i(obj7);
                                Object objT9 = uu5Var2.T();
                                if (zI || objT9 == jy1Var) {
                                    objT9 = new j00(obj7, (byte) 0);
                                    uu5Var2.t0(objT9);
                                }
                                gt5 gt5Var8 = (gt5) objT9;
                                boolean zG4 = uu5Var2.g(h15Var2);
                                Object objT10 = uu5Var2.T();
                                if (zG4 || objT10 == jy1Var) {
                                    objT10 = new f6(h15Var2, (byte) 5);
                                    uu5Var2.t0(objT10);
                                }
                                ul8.a(qgiVar2, gt5Var8, sr9VarK, wr4Var, h15Var2, (ut5) objT10, er4Var, z6, ul8.N(-519005224, new vh(obj7, (Object) kzfVar4, (Object) t00Var4, (Object) cz2Var3, (byte) 1), uu5Var2), uu5Var2, 822083584, 64);
                            } else {
                                uu5Var2.b0();
                            }
                            return woi.a;
                        }
                    }, uu5Var));
                    w2aVar = w2aVar2;
                    gt5Var4 = gt5Var5;
                    t00Var2 = t00Var3;
                    kzfVar3 = kzfVar3;
                    obj2 = obj4;
                    cz2Var2 = cz2Var;
                    value2 = value2;
                    i9 = i10 + 1;
                    y3aVar2 = y3aVar3;
                    w2Var = w2Var2;
                }
                y3aVar = y3aVar2;
                kzfVar = kzfVar3;
                t00Var = t00Var2;
                obj = obj2;
                r7 = gt5Var4;
                uu5Var.r(false);
            }
            boolean zG4 = uu5Var.g(r5) | uu5Var.g(t00Var) | uu5Var.g(qgiVar.f());
            Object objT6 = uu5Var.T();
            if (zG4 || objT6 == obj) {
                if (r5 == 0) {
                    r5 = t00Var;
                }
                objT6 = (j83) r7.j(r5);
                uu5Var.t0(objT6);
            }
            j83 j83Var = (j83) objT6;
            qgi qgiVar2 = t00Var.a;
            boolean zG5 = uu5Var.g(t00Var);
            Object objT7 = uu5Var.T();
            if (zG5 || objT7 == obj) {
                objT7 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT7);
            }
            e4a e4aVar = (e4a) objT7;
            e4a e4aVarN = tl8.N(j83Var.d, uu5Var);
            if (e77.i(qgiVar2.a.q(), qgiVar2.c.getValue())) {
                e4aVar.setValue(Boolean.FALSE);
            } else if (e4aVarN.getValue() != null) {
                e4aVar.setValue(Boolean.TRUE);
            }
            boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
            sr9 sr9VarH = pr9.q;
            if (zBooleanValue) {
                uu5Var.i0(1353077497);
                jgi jgiVarN = bki.n(t00Var.a, ick.p, null, uu5Var, 0, 2);
                boolean zG6 = uu5Var.g(jgiVarN);
                Object objT8 = uu5Var.T();
                if (zG6 || objT8 == obj) {
                    auf aufVar = (auf) e4aVarN.getValue();
                    if (aufVar == null || aufVar.a) {
                        sr9VarH = dtk.h(sr9VarH);
                    }
                    sr9 sr9Var2 = sr9VarH;
                    uu5Var.t0(sr9Var2);
                    objT8 = sr9Var2;
                }
                sr9VarH = (sr9) objT8;
                uu5Var.r(false);
                jgiVar = jgiVarN;
            } else {
                uu5Var.i0(1353343539);
                uu5Var.r(false);
                jgiVar = null;
            }
            sr9 sr9VarK = sr9Var.K(sr9VarH.K(new p00(jgiVar, e4aVarN, t00Var)));
            Object objT9 = uu5Var.T();
            if (objT9 == obj) {
                objT9 = new l00(t00Var);
                uu5Var.t0(objT9);
            }
            l00 l00Var = (l00) objT9;
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, l00Var);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            uu5Var.i0(758586511);
            w2 w2Var3 = tl8.q(kzfVar).c;
            int size2 = w2Var3.size();
            for (int i11 = 0; i11 < size2; i11++) {
                Object obj5 = w2Var3.get(i11);
                uu5Var.f0(1420120067, gt5Var2.j(obj5));
                ut5 ut5Var = (ut5) y3aVar.g(obj5);
                if (ut5Var == null) {
                    uu5Var.i0(1074085574);
                    z2 = false;
                } else {
                    z2 = false;
                    uu5Var.i0(1420121243);
                    ut5Var.p(uu5Var, 0);
                }
                uu5Var.r(z2);
                uu5Var.r(z2);
            }
            uu5Var.r(false);
            uu5Var.r(z);
            r6 = r7;
        } else {
            r6 = gt5Var4;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new i00(qgiVar, sr9Var, (gt5) r6, rg1Var, gt5Var2, (gt5) gt5Var3, cz2Var, i);
        }
    }

    public static final ArrayList c0(List list) {
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ax1 ax1Var = (ax1) it.next();
            String strValueOf = String.valueOf(ax1Var.c.c.a);
            zwh zwhVar = ax1Var.b;
            arrayList.add(new b3d(strValueOf, zwhVar.a, zwhVar.b, ax1Var.a));
        }
        return arrayList;
    }

    public static rp1 d(int i, int i2, hp1 hp1Var) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        int i3 = i2 & 2;
        hp1 hp1Var2 = hp1.q;
        if (i3 != 0) {
            hp1Var = hp1Var2;
        }
        if (i == -2) {
            if (hp1Var != hp1Var2) {
                return new l43(1, hp1Var, null);
            }
            s32.c.getClass();
            return new rp1(r32.b, null);
        }
        if (i == -1) {
            if (hp1Var == hp1Var2) {
                return new l43(1, hp1.t, null);
            }
            ds.i("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            return null;
        }
        if (i == 0) {
            return hp1Var == hp1Var2 ? new rp1(0, null) : new l43(1, hp1Var, null);
        }
        if (i != Integer.MAX_VALUE) {
            return hp1Var == hp1Var2 ? new rp1(i, null) : new l43(i, hp1Var, null);
        }
        return new rp1(Integer.MAX_VALUE, null);
    }

    public static final xxi d0(yxi yxiVar) {
        yxiVar.getClass();
        int i = zxi.a[yxiVar.ordinal()];
        if (i == 1) {
            return xxi.NOT_REQUESTED;
        }
        if (i == 2) {
            return xxi.VERIFIED;
        }
        if (i == 3) {
            return xxi.FAILED;
        }
        if (i == 4) {
            return xxi.VERIFIED_ON_DEVICE;
        }
        qp3.c();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0162  */
    /* JADX WARN: Code duplicated, block: B:104:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x016a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0172  */
    /* JADX WARN: Code duplicated, block: B:110:0x0177  */
    /* JADX WARN: Code duplicated, block: B:111:0x0179  */
    /* JADX WARN: Code duplicated, block: B:113:0x017f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0188  */
    /* JADX WARN: Code duplicated, block: B:118:0x0195  */
    /* JADX WARN: Code duplicated, block: B:121:0x019b  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:77:0x0103  */
    /* JADX WARN: Code duplicated, block: B:78:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0115  */
    /* JADX WARN: Code duplicated, block: B:84:0x011b  */
    /* JADX WARN: Code duplicated, block: B:85:0x011e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0124  */
    /* JADX WARN: Code duplicated, block: B:88:0x012e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0144  */
    /* JADX WARN: Code duplicated, block: B:95:0x014a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0159  */
    public static final long e(float f, float f2, float f3, float f4, en2 en2Var) {
        int i;
        int i2;
        short s;
        float fB;
        float fA;
        int iFloatToRawIntBits;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        short s2;
        int i9;
        float fB2;
        float fA2;
        int iFloatToRawIntBits2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        short s3;
        int i16;
        float f5;
        if (en2Var.c()) {
            float f6 = f4 < 0.0f ? 0.0f : f4;
            if (f6 > 1.0f) {
                f6 = 1.0f;
            }
            int i17 = ((int) ((f6 * 255.0f) + 0.5f)) << 24;
            float f7 = f < 0.0f ? 0.0f : f;
            if (f7 > 1.0f) {
                f7 = 1.0f;
            }
            int i18 = i17 | (((int) ((f7 * 255.0f) + 0.5f)) << 16);
            float f8 = f2 < 0.0f ? 0.0f : f2;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            int i19 = i18 | (((int) ((f8 * 255.0f) + 0.5f)) << 8);
            f5 = f3 >= 0.0f ? f3 : 0.0f;
            return ((long) (i19 | ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 255.0f) + 0.5f)))) << 32;
        }
        int i20 = en2Var.c;
        if (i20 == -1) {
            i17.a("Unknown color space, please use a color space in ColorSpaces");
        }
        int i21 = 0;
        float fB3 = en2Var.b(0);
        float fA3 = en2Var.a(0);
        if (f >= fB3) {
            fB3 = f;
        }
        if (fB3 <= fA3) {
            fA3 = fB3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fA3);
        int i22 = iFloatToRawIntBits3 >>> 31;
        int i23 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i24 = iFloatToRawIntBits3 & 8388607;
        if (i23 == 255) {
            i2 = i24 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i23 - 112;
            if (i >= 31) {
                i2 = 0;
                i = 49;
            } else {
                if (i > 0) {
                    int i25 = i24 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        s = (short) ((((i << 10) | i25) + 1) | (i22 << 15));
                    } else {
                        i2 = i25;
                    }
                    fB = en2Var.b(1);
                    fA = en2Var.a(1);
                    if (f2 >= fB) {
                        fB = f2;
                    }
                    if (fB <= fA) {
                        fA = fB;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fA);
                    i3 = iFloatToRawIntBits >>> 31;
                    i4 = (iFloatToRawIntBits >>> 23) & 255;
                    i5 = iFloatToRawIntBits & 8388607;
                    if (i4 == 255) {
                        if (i5 != 0) {
                            i8 = 512;
                        } else {
                            i8 = 0;
                        }
                        i6 = 31;
                    } else {
                        i6 = i4 - 112;
                        if (i6 >= 31) {
                            i8 = 0;
                            i6 = 49;
                        } else {
                            if (i6 <= 0) {
                                i7 = i5 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    s2 = (short) ((((i6 << 10) | i7) + 1) | (i3 << 15));
                                } else {
                                    i8 = i7;
                                }
                                fB2 = en2Var.b(2);
                                fA2 = en2Var.a(2);
                                if (f3 >= fB2) {
                                    fB2 = f3;
                                }
                                if (fB2 <= fA2) {
                                    fA2 = fB2;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                                i10 = iFloatToRawIntBits2 >>> 31;
                                i11 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i12 = 8388607 & iFloatToRawIntBits2;
                                if (i11 == 255) {
                                    i15 = i12 != 0 ? 512 : 0;
                                    i21 = 31;
                                } else {
                                    i13 = i11 - 112;
                                    if (i13 >= 31) {
                                        i15 = 0;
                                        i21 = 49;
                                    } else {
                                        if (i13 <= 0) {
                                            i14 = i12 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                s3 = (short) ((((i13 << 10) | i14) + 1) | (i10 << 15));
                                            } else {
                                                i15 = i14;
                                                i21 = i13;
                                            }
                                            f5 = f4 >= 0.0f ? f4 : 0.0f;
                                            return ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i20) & 63);
                                        }
                                        if (i13 >= -10) {
                                            i16 = (i12 | 8388608) >> (1 - i13);
                                            if ((i16 & 4096) != 0) {
                                                i16 += 8192;
                                            }
                                            i15 = i16 >> 13;
                                        } else {
                                            i15 = 0;
                                        }
                                    }
                                }
                                s3 = (short) ((i10 << 15) | (i21 << 10) | i15);
                                if (f4 >= 0.0f) {
                                }
                                return ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i20) & 63);
                            }
                            if (i6 >= -10) {
                                i9 = (i5 | 8388608) >> (1 - i6);
                                if ((i9 & 4096) != 0) {
                                    i9 += 8192;
                                }
                                i8 = i9 >> 13;
                                i6 = 0;
                            } else {
                                i8 = 0;
                                i6 = 0;
                            }
                        }
                    }
                    s2 = (short) ((i3 << 15) | (i6 << 10) | i8);
                    fB2 = en2Var.b(2);
                    fA2 = en2Var.a(2);
                    if (f3 >= fB2) {
                        fB2 = f3;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i10 = iFloatToRawIntBits2 >>> 31;
                    i11 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i12 = 8388607 & iFloatToRawIntBits2;
                    if (i11 == 255) {
                        i15 = i12 != 0 ? 512 : 0;
                        i21 = 31;
                    } else {
                        i13 = i11 - 112;
                        if (i13 >= 31) {
                            i15 = 0;
                            i21 = 49;
                        } else {
                            if (i13 <= 0) {
                                i14 = i12 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    s3 = (short) ((((i13 << 10) | i14) + 1) | (i10 << 15));
                                } else {
                                    i15 = i14;
                                    i21 = i13;
                                }
                                if (f4 >= 0.0f) {
                                }
                                return ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i20) & 63);
                            }
                            if (i13 >= -10) {
                                i16 = (i12 | 8388608) >> (1 - i13);
                                if ((i16 & 4096) != 0) {
                                    i16 += 8192;
                                }
                                i15 = i16 >> 13;
                            } else {
                                i15 = 0;
                            }
                        }
                    }
                    s3 = (short) ((i10 << 15) | (i21 << 10) | i15);
                    if (f4 >= 0.0f) {
                    }
                    return ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i20) & 63);
                }
                if (i >= -10) {
                    int i26 = (i24 | 8388608) >> (1 - i);
                    if ((i26 & 4096) != 0) {
                        i26 += 8192;
                    }
                    i2 = i26 >> 13;
                    i = 0;
                } else {
                    i2 = 0;
                    i = 0;
                }
            }
        }
        s = (short) ((i22 << 15) | (i << 10) | i2);
        fB = en2Var.b(1);
        fA = en2Var.a(1);
        if (f2 >= fB) {
            fB = f2;
        }
        if (fB <= fA) {
            fA = fB;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fA);
        i3 = iFloatToRawIntBits >>> 31;
        i4 = (iFloatToRawIntBits >>> 23) & 255;
        i5 = iFloatToRawIntBits & 8388607;
        if (i4 == 255) {
            if (i5 != 0) {
                i8 = 512;
            } else {
                i8 = 0;
            }
            i6 = 31;
        } else {
            i6 = i4 - 112;
            if (i6 >= 31) {
                i8 = 0;
                i6 = 49;
            } else {
                if (i6 <= 0) {
                    i7 = i5 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        s2 = (short) ((((i6 << 10) | i7) + 1) | (i3 << 15));
                    } else {
                        i8 = i7;
                    }
                    fB2 = en2Var.b(2);
                    fA2 = en2Var.a(2);
                    if (f3 >= fB2) {
                        fB2 = f3;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i10 = iFloatToRawIntBits2 >>> 31;
                    i11 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i12 = 8388607 & iFloatToRawIntBits2;
                    if (i11 == 255) {
                        i15 = i12 != 0 ? 512 : 0;
                        i21 = 31;
                    } else {
                        i13 = i11 - 112;
                        if (i13 >= 31) {
                            i15 = 0;
                            i21 = 49;
                        } else {
                            if (i13 <= 0) {
                                i14 = i12 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    s3 = (short) ((((i13 << 10) | i14) + 1) | (i10 << 15));
                                } else {
                                    i15 = i14;
                                    i21 = i13;
                                }
                                if (f4 >= 0.0f) {
                                }
                                return ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i20) & 63);
                            }
                            if (i13 >= -10) {
                                i16 = (i12 | 8388608) >> (1 - i13);
                                if ((i16 & 4096) != 0) {
                                    i16 += 8192;
                                }
                                i15 = i16 >> 13;
                            } else {
                                i15 = 0;
                            }
                        }
                    }
                    s3 = (short) ((i10 << 15) | (i21 << 10) | i15);
                    if (f4 >= 0.0f) {
                    }
                    return ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i20) & 63);
                }
                if (i6 >= -10) {
                    i9 = (i5 | 8388608) >> (1 - i6);
                    if ((i9 & 4096) != 0) {
                        i9 += 8192;
                    }
                    i8 = i9 >> 13;
                    i6 = 0;
                } else {
                    i8 = 0;
                    i6 = 0;
                }
            }
        }
        s2 = (short) ((i3 << 15) | (i6 << 10) | i8);
        fB2 = en2Var.b(2);
        fA2 = en2Var.a(2);
        if (f3 >= fB2) {
            fB2 = f3;
        }
        if (fB2 <= fA2) {
            fA2 = fB2;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
        i10 = iFloatToRawIntBits2 >>> 31;
        i11 = (iFloatToRawIntBits2 >>> 23) & 255;
        i12 = 8388607 & iFloatToRawIntBits2;
        if (i11 == 255) {
            i15 = i12 != 0 ? 512 : 0;
            i21 = 31;
        } else {
            i13 = i11 - 112;
            if (i13 >= 31) {
                i15 = 0;
                i21 = 49;
            } else {
                if (i13 <= 0) {
                    i14 = i12 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        s3 = (short) ((((i13 << 10) | i14) + 1) | (i10 << 15));
                    } else {
                        i15 = i14;
                        i21 = i13;
                    }
                    if (f4 >= 0.0f) {
                    }
                    return ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i20) & 63);
                }
                if (i13 >= -10) {
                    i16 = (i12 | 8388608) >> (1 - i13);
                    if ((i16 & 4096) != 0) {
                        i16 += 8192;
                    }
                    i15 = i16 >> 13;
                } else {
                    i15 = 0;
                }
            }
        }
        s3 = (short) ((i10 << 15) | (i21 << 10) | i15);
        if (f4 >= 0.0f) {
        }
        return ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i20) & 63);
    }

    public static final j83 e0(wr4 wr4Var, h15 h15Var) {
        return new j83(wr4Var, h15Var, (auf) null, 12);
    }

    public static final long f(int i, int i2, int i3, int i4) {
        return ((long) (((((i4 & 255) << 24) | ((i & 255) << 16)) | ((i2 & 255) << 8)) | (i3 & 255))) << 32;
    }

    public static final Object f0(gt5 gt5Var, ojg ojgVar) {
        yb3 yb3Var = ojgVar.t;
        yb3Var.getClass();
        return B(yb3Var).K(ojgVar, new uw(gt5Var, (byte) 7));
    }

    public static long g(float f, float f2, float f3, tna tnaVar, int i) {
        en2 en2Var = tnaVar;
        if ((i & 16) != 0) {
            en2Var = in2.e;
        }
        return e(f, f2, f3, 1.0f, en2Var);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void g0(Object obj, Object obj2) {
        gok gokVar = (gok) obj;
        rpk rpkVar = gokVar.zzc;
        rpk rpkVar2 = ((gok) obj2).zzc;
        rpk rpkVar3 = rpk.f;
        if (!rpkVar3.equals(rpkVar2)) {
            if (rpkVar3.equals(rpkVar)) {
                int i = rpkVar.a + rpkVar2.a;
                int[] iArrCopyOf = Arrays.copyOf(rpkVar.b, i);
                System.arraycopy(rpkVar2.b, 0, iArrCopyOf, rpkVar.a, rpkVar2.a);
                Object[] objArrCopyOf = Arrays.copyOf(rpkVar.c, i);
                System.arraycopy(rpkVar2.c, 0, objArrCopyOf, rpkVar.a, rpkVar2.a);
                rpkVar = new rpk(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                rpkVar.getClass();
                if (!rpkVar2.equals(rpkVar3)) {
                    if (!rpkVar.e) {
                        vbd.i();
                        return;
                    }
                    int i2 = rpkVar.a + rpkVar2.a;
                    rpkVar.e(i2);
                    System.arraycopy(rpkVar2.b, 0, rpkVar.b, rpkVar.a, rpkVar2.a);
                    System.arraycopy(rpkVar2.c, 0, rpkVar.c, rpkVar.a, rpkVar2.a);
                    rpkVar.a = i2;
                }
            }
        }
        gokVar.zzc = rpkVar;
    }

    public static final a14 h(Context context) {
        float f = context.getResources().getConfiguration().fontScale;
        float f2 = context.getResources().getDisplayMetrics().density;
        zn5 zn5VarA = ao5.a(f);
        if (zn5VarA == null) {
            zn5VarA = new ev7(f);
        }
        return new a14(f2, f, zn5VarA);
    }

    public static Object h0(Object obj, int i, sok sokVar, mok mokVar, Object obj2) {
        if (mokVar == null) {
            return obj2;
        }
        if (sokVar == null) {
            Iterator it = sokVar.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!mokVar.a(iIntValue)) {
                    obj2 = i0(i, iIntValue, obj, obj2);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = sokVar.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) sokVar.get(i3);
            int iIntValue2 = num.intValue();
            if (mokVar.a(iIntValue2)) {
                if (i3 != i2) {
                    sokVar.set(i2, num);
                }
                i2++;
            } else {
                obj2 = i0(i, iIntValue2, obj, obj2);
            }
        }
        if (i2 != size) {
            sokVar.subList(i2, size).clear();
        }
        return obj2;
    }

    public static final void i(wxf wxfVar, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(-977568115);
        int i2 = (i & 6) == 0 ? (uu5Var.g(wxfVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            String strA = bv3.A(R.string.m3c_snackbar_pane_title, uu5Var);
            Object objT = uu5Var.T();
            Object obj = objT;
            if (objT == a13.a) {
                g35 g35Var = new g35();
                g35Var.a = new Object();
                g35Var.b = new ArrayList();
                uu5Var.t0(g35Var);
                obj = g35Var;
            }
            g35 g35Var2 = (g35) obj;
            Object obj2 = g35Var2.a;
            ArrayList arrayList = g35Var2.b;
            if (e77.i(wxfVar, obj2)) {
                uu5Var.i0(1443889109);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1441886385);
                g35Var2.a = wxfVar;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList2.add((wxf) ((f35) arrayList.get(i3)).c());
                }
                ArrayList arrayList3 = new ArrayList(arrayList2);
                if (!arrayList3.contains(wxfVar)) {
                    arrayList3.add(wxfVar);
                }
                arrayList.clear();
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    Object obj3 = arrayList3.get(i4);
                    if (obj3 != null) {
                        arrayList4.add(obj3);
                    }
                }
                int size3 = arrayList4.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    wxf wxfVar2 = (wxf) arrayList4.get(i5);
                    arrayList.add(new f35(wxfVar2, ul8.N(-1952400805, new mm7(wxfVar2, wxfVar, g35Var2, strA, (byte) 2), uu5Var)));
                }
                uu5Var.r(false);
            }
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            f0d f0dVarC = uu5Var.C();
            if (f0dVarC == null) {
                ds.r("no recompose scope found");
                return;
            }
            f0dVarC.f();
            g35Var2.c = f0dVarC;
            uu5Var.i0(-1888182177);
            int size4 = arrayList.size();
            for (int i6 = 0; i6 < size4; i6++) {
                f35 f35Var = (f35) arrayList.get(i6);
                Object obj4 = (wxf) f35Var.a();
                vt5 vt5VarB = f35Var.b();
                uu5Var.f0(1325010085, obj4);
                ((cz2) vt5VarB).g(ul8.N(-1893791890, new oa0(cz2Var, obj4, (byte) 19), uu5Var), uu5Var, 6);
                uu5Var.r(false);
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xy2(wxfVar, sr9Var, cz2Var, i);
        }
    }

    public static Object i0(int i, int i2, Object obj, Object obj2) {
        if (obj2 == null) {
            obj2 = xe8.H(obj);
        }
        ((rpk) obj2).d(i << 3, Long.valueOf(i2));
        return obj2;
    }

    public static final le0 j(id7 id7Var) {
        id7Var.getClass();
        return new le0(id7Var);
    }

    public static final aw7 k(id7 id7Var, id7 id7Var2) {
        id7Var.getClass();
        id7Var2.getClass();
        return new aw7(id7Var, id7Var2);
    }

    public static void k0(int i, List list, ehd ehdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        znk znkVar = (znk) ehdVar.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                znkVar.L(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        znkVar.D(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        znkVar.V(i3);
        while (i2 < list.size()) {
            znkVar.Y(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static auf l(int i) {
        return new auf((i & 1) != 0, new e00((byte) 0));
    }

    public static final void m(cyf cyfVar, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        int i3;
        uu5Var.k0(-1077081618);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(cyfVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            if (i4 != 0) {
                cz2Var = lyb.L;
            }
            wxf wxfVar = (wxf) cyfVar.b.getValue();
            t4 t4Var = (t4) uu5Var.k(x13.b);
            boolean zG = uu5Var.g(wxfVar) | uu5Var.i(t4Var);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new vt((byte) 21, (ja3) null, (Object) wxfVar, (Object) t4Var);
                uu5Var.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var, wxfVar);
            i((wxf) cyfVar.b.getValue(), sr9Var, cz2Var, uu5Var, i3 & 1008);
        } else {
            uu5Var.b0();
        }
        cz2 cz2Var2 = cz2Var;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zn1(cyfVar, sr9Var, cz2Var2, i, i2);
        }
    }

    public static void m0(int i, List list, ehd ehdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        znk znkVar = (znk) ehdVar.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                znkVar.J(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        znkVar.D(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        znkVar.V(i3);
        while (i2 < list.size()) {
            znkVar.W(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0091  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:33:0x0096  */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00de  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:64:0x0101  */
    /* JADX WARN: Code duplicated, block: B:65:0x010b  */
    public static final long n(float f, float f2, float f3, float f4, en2 en2Var) {
        int i;
        int i2;
        short s;
        int iFloatToRawIntBits;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        short s2;
        int i9;
        int iFloatToRawIntBits2;
        int i10;
        int i11;
        int i12;
        int i13;
        short s3;
        int i14;
        if (en2Var.c()) {
            return ((long) ((((((int) ((f4 * 255.0f) + 0.5f)) << 24) | (((int) ((f * 255.0f) + 0.5f)) << 16)) | (((int) ((f2 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f3) + 0.5f)))) << 32;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f);
        int i15 = iFloatToRawIntBits3 >>> 31;
        int i16 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i17 = iFloatToRawIntBits3 & 8388607;
        int i18 = 49;
        int i19 = 0;
        if (i16 == 255) {
            i2 = i17 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i16 - 112;
            if (i >= 31) {
                i = 49;
                i2 = 0;
            } else {
                if (i > 0) {
                    int i20 = i17 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        s = (short) ((((i << 10) | i20) + 1) | (i15 << 15));
                    } else {
                        i2 = i20;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(f2);
                    i3 = iFloatToRawIntBits >>> 31;
                    i4 = (iFloatToRawIntBits >>> 23) & 255;
                    i5 = iFloatToRawIntBits & 8388607;
                    if (i4 == 255) {
                        if (i5 != 0) {
                            i8 = 512;
                        } else {
                            i8 = 0;
                        }
                        i6 = 31;
                    } else {
                        i6 = i4 - 112;
                        if (i6 >= 31) {
                            i6 = 49;
                            i8 = 0;
                        } else {
                            if (i6 <= 0) {
                                i7 = i5 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    s2 = (short) ((((i6 << 10) | i7) + 1) | (i3 << 15));
                                } else {
                                    i8 = i7;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
                                i10 = iFloatToRawIntBits2 >>> 31;
                                i11 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i12 = 8388607 & iFloatToRawIntBits2;
                                if (i11 == 255) {
                                    i13 = i11 - 112;
                                    if (i13 >= 31) {
                                        if (i13 <= 0) {
                                            i19 = i12 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                s3 = (short) ((((i13 << 10) | i19) + 1) | (i10 << 15));
                                            } else {
                                                i18 = i13;
                                            }
                                        } else if (i13 >= -10) {
                                            i14 = (i12 | 8388608) >> (1 - i13);
                                            if ((i14 & 4096) != 0) {
                                                i14 += 8192;
                                            }
                                            i18 = 0;
                                            i19 = i14 >> 13;
                                        } else {
                                            i18 = 0;
                                        }
                                    }
                                    return ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) en2Var.c) & 63);
                                }
                                i19 = i12 == 0 ? 0 : 512;
                                i18 = 31;
                                s3 = (short) ((i10 << 15) | (i18 << 10) | i19);
                                return ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) en2Var.c) & 63);
                            }
                            if (i6 >= -10) {
                                i9 = (i5 | 8388608) >> (1 - i6);
                                if ((i9 & 4096) != 0) {
                                    i9 += 8192;
                                }
                                i8 = i9 >> 13;
                                i6 = 0;
                            } else {
                                i8 = 0;
                                i6 = 0;
                            }
                        }
                    }
                    s2 = (short) ((i3 << 15) | (i6 << 10) | i8);
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
                    i10 = iFloatToRawIntBits2 >>> 31;
                    i11 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i12 = 8388607 & iFloatToRawIntBits2;
                    if (i11 == 255) {
                        i13 = i11 - 112;
                        if (i13 >= 31) {
                            if (i13 <= 0) {
                                i19 = i12 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    s3 = (short) ((((i13 << 10) | i19) + 1) | (i10 << 15));
                                } else {
                                    i18 = i13;
                                }
                            } else if (i13 >= -10) {
                                i14 = (i12 | 8388608) >> (1 - i13);
                                if ((i14 & 4096) != 0) {
                                    i14 += 8192;
                                }
                                i18 = 0;
                                i19 = i14 >> 13;
                            } else {
                                i18 = 0;
                            }
                        }
                        return ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) en2Var.c) & 63);
                    }
                    i19 = i12 == 0 ? 0 : 512;
                    i18 = 31;
                    s3 = (short) ((i10 << 15) | (i18 << 10) | i19);
                    return ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) en2Var.c) & 63);
                }
                if (i >= -10) {
                    int i21 = (i17 | 8388608) >> (1 - i);
                    if ((i21 & 4096) != 0) {
                        i21 += 8192;
                    }
                    i2 = i21 >> 13;
                    i = 0;
                } else {
                    i2 = 0;
                    i = 0;
                }
            }
        }
        s = (short) ((i15 << 15) | (i << 10) | i2);
        iFloatToRawIntBits = Float.floatToRawIntBits(f2);
        i3 = iFloatToRawIntBits >>> 31;
        i4 = (iFloatToRawIntBits >>> 23) & 255;
        i5 = iFloatToRawIntBits & 8388607;
        if (i4 == 255) {
            if (i5 != 0) {
                i8 = 512;
            } else {
                i8 = 0;
            }
            i6 = 31;
        } else {
            i6 = i4 - 112;
            if (i6 >= 31) {
                i6 = 49;
                i8 = 0;
            } else {
                if (i6 <= 0) {
                    i7 = i5 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        s2 = (short) ((((i6 << 10) | i7) + 1) | (i3 << 15));
                    } else {
                        i8 = i7;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
                    i10 = iFloatToRawIntBits2 >>> 31;
                    i11 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i12 = 8388607 & iFloatToRawIntBits2;
                    if (i11 == 255) {
                        i13 = i11 - 112;
                        if (i13 >= 31) {
                            if (i13 <= 0) {
                                i19 = i12 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    s3 = (short) ((((i13 << 10) | i19) + 1) | (i10 << 15));
                                } else {
                                    i18 = i13;
                                }
                            } else if (i13 >= -10) {
                                i14 = (i12 | 8388608) >> (1 - i13);
                                if ((i14 & 4096) != 0) {
                                    i14 += 8192;
                                }
                                i18 = 0;
                                i19 = i14 >> 13;
                            } else {
                                i18 = 0;
                            }
                        }
                        return ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) en2Var.c) & 63);
                    }
                    i19 = i12 == 0 ? 0 : 512;
                    i18 = 31;
                    s3 = (short) ((i10 << 15) | (i18 << 10) | i19);
                    return ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) en2Var.c) & 63);
                }
                if (i6 >= -10) {
                    i9 = (i5 | 8388608) >> (1 - i6);
                    if ((i9 & 4096) != 0) {
                        i9 += 8192;
                    }
                    i8 = i9 >> 13;
                    i6 = 0;
                } else {
                    i8 = 0;
                    i6 = 0;
                }
            }
        }
        s2 = (short) ((i3 << 15) | (i6 << 10) | i8);
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
        i10 = iFloatToRawIntBits2 >>> 31;
        i11 = (iFloatToRawIntBits2 >>> 23) & 255;
        i12 = 8388607 & iFloatToRawIntBits2;
        if (i11 == 255) {
            i13 = i11 - 112;
            if (i13 >= 31) {
                if (i13 <= 0) {
                    i19 = i12 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        s3 = (short) ((((i13 << 10) | i19) + 1) | (i10 << 15));
                    } else {
                        i18 = i13;
                    }
                } else if (i13 >= -10) {
                    i14 = (i12 | 8388608) >> (1 - i13);
                    if ((i14 & 4096) != 0) {
                        i14 += 8192;
                    }
                    i18 = 0;
                    i19 = i14 >> 13;
                } else {
                    i18 = 0;
                }
            }
            return ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) en2Var.c) & 63);
        }
        i19 = i12 == 0 ? 0 : 512;
        i18 = 31;
        s3 = (short) ((i10 << 15) | (i18 << 10) | i19);
        return ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) en2Var.c) & 63);
    }

    public static final psi o(String str) {
        str.getClass();
        nli nliVar = new nli();
        oli.c(nliVar, str);
        return nliVar.b();
    }

    public static void o0(int i, List list, ehd ehdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        znk znkVar = (znk) ehdVar.q;
        int i2 = 0;
        if (!(list instanceof yok)) {
            if (!z) {
                while (i2 < list.size()) {
                    znkVar.K(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            znkVar.D(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i3)).longValue()) * 9)) >>> 6;
            }
            znkVar.V(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                znkVar.X(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        yok yokVar = (yok) list;
        if (!z) {
            while (i2 < yokVar.size()) {
                znkVar.K(i, yokVar.d(i2));
                i2++;
            }
            return;
        }
        znkVar.D(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < yokVar.size(); i4++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(yokVar.d(i4)) * 9)) >>> 6;
        }
        znkVar.V(iNumberOfLeadingZeros2);
        while (i2 < yokVar.size()) {
            znkVar.X(yokVar.d(i2));
            i2++;
        }
    }

    public static final void p(h4a h4aVar, rr9 rr9Var) {
        h4a h4aVarA = S(rr9Var).A();
        int i = h4aVarA.u - 1;
        Object[] objArr = h4aVarA.q;
        if (i < objArr.length) {
            while (i >= 0) {
                h4aVar.b((rr9) ((ci7) objArr[i]).Y.g);
                i--;
            }
        }
    }

    public static final void q(StringBuilder sb, String str, ra6 ra6Var, boolean z) {
        List listN;
        str.getClass();
        if (!xcg.X0(str) && !edg.E0(str, "/", false)) {
            sb.append('/');
        }
        sb.append((CharSequence) str);
        if (!((Map) ra6Var.q).isEmpty() || z) {
            sb.append("?");
        }
        Set setA = ra6Var.a();
        ArrayList arrayList = new ArrayList();
        Iterator it = setA.iterator();
        while (true) {
            byte b = 10;
            if (!it.hasNext()) {
                ql2.Q0(arrayList, sb, "&", new n4i(b), 60);
                return;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str2 = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.isEmpty()) {
                listN = bn1.N(new k3b(str2, null));
            } else {
                ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    lra.A(str2, (String) it2.next(), arrayList2);
                }
                listN = arrayList2;
            }
            vl2.x0(arrayList, listN);
        }
    }

    public static void q0(int i, List list, ehd ehdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        znk znkVar = (znk) ehdVar.q;
        int i2 = 0;
        if (!(list instanceof yok)) {
            if (!z) {
                while (i2 < list.size()) {
                    znkVar.K(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            znkVar.D(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i3)).longValue()) * 9)) >>> 6;
            }
            znkVar.V(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                znkVar.X(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        yok yokVar = (yok) list;
        if (!z) {
            while (i2 < yokVar.size()) {
                znkVar.K(i, yokVar.d(i2));
                i2++;
            }
            return;
        }
        znkVar.D(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < yokVar.size(); i4++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(yokVar.d(i4)) * 9)) >>> 6;
        }
        znkVar.V(iNumberOfLeadingZeros2);
        while (i2 < yokVar.size()) {
            znkVar.X(yokVar.d(i2));
            i2++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final qh7 r(rr9 rr9Var) {
        if ((rr9Var.u & 2) != 0) {
            if (rr9Var instanceof qh7) {
                return (qh7) rr9Var;
            }
            if (rr9Var instanceof sz3) {
                rr9 rr9Var2 = ((sz3) rr9Var).H;
                while (rr9Var2 != 0) {
                    if (rr9Var2 instanceof qh7) {
                        return (qh7) rr9Var2;
                    }
                    rr9Var2 = (!(rr9Var2 instanceof sz3) || (rr9Var2.u & 2) == 0) ? rr9Var2.x : ((sz3) rr9Var2).H;
                }
            }
        }
        return null;
    }

    public static void r0(int i, List list, ehd ehdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        znk znkVar = (znk) ehdVar.q;
        int i2 = 0;
        if (!(list instanceof yok)) {
            if (!z) {
                while (i2 < list.size()) {
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    znkVar.K(i, (jLongValue << 1) ^ (jLongValue >> 63));
                    i2++;
                }
                return;
            }
            znkVar.D(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iC += tb2.c(9, 640, (jLongValue2 << 1) ^ (jLongValue2 >> 63)) >>> 6;
            }
            znkVar.V(iC);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                znkVar.X((jLongValue3 << 1) ^ (jLongValue3 >> 63));
                i2++;
            }
            return;
        }
        yok yokVar = (yok) list;
        if (!z) {
            while (i2 < yokVar.size()) {
                long jD = yokVar.d(i2);
                znkVar.K(i, (jD << 1) ^ (jD >> 63));
                i2++;
            }
            return;
        }
        znkVar.D(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < yokVar.size(); i4++) {
            long jD2 = yokVar.d(i4);
            iC2 += tb2.c(9, 640, (jD2 << 1) ^ (jD2 >> 63)) >>> 6;
        }
        znkVar.V(iC2);
        while (i2 < yokVar.size()) {
            long jD3 = yokVar.d(i2);
            znkVar.X((jD3 << 1) ^ (jD3 >> 63));
            i2++;
        }
    }

    public static final oyc s(n5g n5gVar) {
        return new oyc(n5gVar, null);
    }

    public static void s0(int i, List list, ehd ehdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        znk znkVar = (znk) ehdVar.q;
        int i2 = 0;
        if (!(list instanceof yok)) {
            if (!z) {
                while (i2 < list.size()) {
                    znkVar.L(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            znkVar.D(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            znkVar.V(i3);
            while (i2 < list.size()) {
                znkVar.Y(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        yok yokVar = (yok) list;
        if (!z) {
            while (i2 < yokVar.size()) {
                znkVar.L(i, yokVar.d(i2));
                i2++;
            }
            return;
        }
        znkVar.D(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < yokVar.size(); i6++) {
            yokVar.d(i6);
            i5 += 8;
        }
        znkVar.V(i5);
        while (i2 < yokVar.size()) {
            znkVar.Y(yokVar.d(i2));
            i2++;
        }
    }

    public static o37 t(ea8 ea8Var, vah vahVar) {
        ea8Var.getClass();
        vahVar.getClass();
        Instant instant = ea8Var.q.atStartOfDay(vahVar.a).toInstant();
        instant.getClass();
        o37 o37Var = o37.u;
        return A(instant.getNano(), instant.getEpochSecond());
    }

    public static void t0(int i, List list, ehd ehdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        znk znkVar = (znk) ehdVar.q;
        int i2 = 0;
        if (!(list instanceof yok)) {
            if (!z) {
                while (i2 < list.size()) {
                    znkVar.L(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            znkVar.D(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            znkVar.V(i3);
            while (i2 < list.size()) {
                znkVar.Y(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        yok yokVar = (yok) list;
        if (!z) {
            while (i2 < yokVar.size()) {
                znkVar.L(i, yokVar.d(i2));
                i2++;
            }
            return;
        }
        znkVar.D(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < yokVar.size(); i6++) {
            yokVar.d(i6);
            i5 += 8;
        }
        znkVar.V(i5);
        while (i2 < yokVar.size()) {
            znkVar.Y(yokVar.d(i2));
            i2++;
        }
    }

    public static final long u(long j, long j2) {
        float f;
        float f2;
        long jB = wl2.b(j, wl2.f(j2));
        float fD = wl2.d(j2);
        float fD2 = wl2.d(jB);
        float f3 = 1.0f - fD2;
        float f4 = (fD * f3) + fD2;
        float fH = wl2.h(jB);
        float fH2 = wl2.h(j2);
        float f5 = 0.0f;
        if (f4 == 0.0f) {
            f = 0.0f;
        } else {
            f = (((fH2 * fD) * f3) + (fH * fD2)) / f4;
        }
        float fG = wl2.g(jB);
        float fG2 = wl2.g(j2);
        if (f4 == 0.0f) {
            f2 = 0.0f;
        } else {
            f2 = (((fG2 * fD) * f3) + (fG * fD2)) / f4;
        }
        float fE = wl2.e(jB);
        float fE2 = wl2.e(j2);
        if (f4 != 0.0f) {
            f5 = (((fE2 * fD) * f3) + (fE * fD2)) / f4;
        }
        return n(f, f2, f5, f4, wl2.f(j2));
    }

    public static void u0(int i, List list, ehd ehdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        znk znkVar = (znk) ehdVar.q;
        int i2 = 0;
        if (!(list instanceof hok)) {
            if (!z) {
                while (i2 < list.size()) {
                    znkVar.F(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            znkVar.D(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += tb2.c(9, 640, ((Integer) list.get(i3)).intValue()) >>> 6;
            }
            znkVar.V(iC);
            while (i2 < list.size()) {
                znkVar.U(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hok hokVar = (hok) list;
        if (!z) {
            while (i2 < hokVar.u) {
                znkVar.F(i, hokVar.e(i2));
                i2++;
            }
            return;
        }
        znkVar.D(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < hokVar.u; i4++) {
            iC2 += tb2.c(9, 640, hokVar.e(i4)) >>> 6;
        }
        znkVar.V(iC2);
        while (i2 < hokVar.u) {
            znkVar.U(hokVar.e(i2));
            i2++;
        }
    }

    public static x54 v(kag kagVar, sc4 sc4Var) {
        kagVar.getClass();
        int i = bl0.a[kagVar.ordinal()];
        if (i == 1) {
            return new jy1((byte) 13);
        }
        if (i == 2) {
            return new bgd((byte) 29);
        }
        if (i == 3) {
            return new er4((byte) 11);
        }
        Log.e("[Purchases] - ERROR", "Incompatible store (" + kagVar + ") used");
        ds.h(kagVar, ") used", "Couldn't configure SDK. Incompatible store (");
        return null;
    }

    public static void v0(int i, List list, ehd ehdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        znk znkVar = (znk) ehdVar.q;
        int i2 = 0;
        if (!(list instanceof hok)) {
            if (!z) {
                while (i2 < list.size()) {
                    znkVar.H(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            znkVar.D(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i3)).intValue()) * 9)) >>> 6;
            }
            znkVar.V(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                znkVar.V(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hok hokVar = (hok) list;
        if (!z) {
            while (i2 < hokVar.u) {
                znkVar.H(i, hokVar.e(i2));
                i2++;
            }
            return;
        }
        znkVar.D(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < hokVar.u; i4++) {
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros(hokVar.e(i4)) * 9)) >>> 6;
        }
        znkVar.V(iNumberOfLeadingZeros2);
        while (i2 < hokVar.u) {
            znkVar.V(hokVar.e(i2));
            i2++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    public static j56 w(p86 p86Var, p86 p86Var2, final long j, final float f, final long j2, j56 j56Var, int i) {
        int i2;
        final p86 p86Var3;
        j56 j56VarB = j56Var;
        final boolean z = (i & 64) == 0;
        long jL = d26.L(ysf.d(f, j2));
        int i3 = (int) (jL >> 32);
        if (i3 <= 0 || (i2 = (int) (jL & 4294967295L)) <= 0) {
            return null;
        }
        if (j56VarB == null) {
            p86Var3 = p86Var2;
            j56VarB = Q(p86Var3.t).b();
        } else {
            if (j56VarB.s) {
                j56VarB = null;
            }
            if (j56VarB != null) {
                p86Var3 = p86Var2;
            } else {
                p86Var3 = p86Var2;
                j56VarB = Q(p86Var3.t).b();
            }
        }
        final et5 et5Var = null;
        p86Var.A(jL, new gt5() { // from class: r86
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                long jFloatToRawIntBits;
                p86 p86Var4 = p86Var3;
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                et5 et5Var2 = et5Var;
                Shader shader = et5Var2 != null ? (Shader) et5Var2.b() : null;
                if (shader != null) {
                    ph4.U0(ph4Var, new yo1(shader), 0L, 0L, 0.0f, null, 0, 126);
                } else {
                    long j3 = j;
                    if (wl2.d(j3) > 0.0f) {
                        ph4.H0(ph4Var, j3, 0L, 0L, 0.0f, null, 0, 126);
                    }
                }
                boolean z2 = z;
                float f2 = f;
                if (z2) {
                    jFloatToRawIntBits = rn3.U(f2, j2);
                } else {
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
                }
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                ai2 ai2VarE0 = ph4Var.E0();
                long jO = ai2VarE0.O();
                ai2VarE0.H().j();
                try {
                    ((p26) ai2VarE0.t).A(fIntBitsToFloat, fIntBitsToFloat2, 0L);
                    p86Var4.c(ph4Var);
                    return woi.a;
                } finally {
                    lra.v(ai2VarE0, jO);
                }
            }
        }, j56VarB);
        long jFloatToRawIntBits = z ? (((long) Float.floatToRawIntBits(i3)) << 32) | (((long) Float.floatToRawIntBits(i2)) & 4294967295L) : ysf.d(f, j2);
        j56VarB.m(0L, (((long) Float.floatToRawIntBits((float) Math.ceil(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))))) << 32) | (((long) Float.floatToRawIntBits((float) Math.ceil(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))))) & 4294967295L), 0.0f);
        return j56VarB;
    }

    public static void w0(int i, List list, ehd ehdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        znk znkVar = (znk) ehdVar.q;
        int i2 = 0;
        if (!(list instanceof hok)) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    znkVar.H(i, (iIntValue << 1) ^ (iIntValue >> 31));
                    i2++;
                }
                return;
            }
            znkVar.D(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iB += tb2.b((iIntValue2 << 1) ^ (iIntValue2 >> 31), 9, 352) >>> 6;
            }
            znkVar.V(iB);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                znkVar.V((iIntValue3 << 1) ^ (iIntValue3 >> 31));
                i2++;
            }
            return;
        }
        hok hokVar = (hok) list;
        if (!z) {
            while (i2 < hokVar.u) {
                int iE = hokVar.e(i2);
                znkVar.H(i, (iE << 1) ^ (iE >> 31));
                i2++;
            }
            return;
        }
        znkVar.D(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < hokVar.u; i4++) {
            int iE2 = hokVar.e(i4);
            iB2 += tb2.b((iE2 << 1) ^ (iE2 >> 31), 9, 352) >>> 6;
        }
        znkVar.V(iB2);
        while (i2 < hokVar.u) {
            int iE3 = hokVar.e(i2);
            znkVar.V((iE3 << 1) ^ (iE3 >> 31));
            i2++;
        }
    }

    public static final void x(ph4 ph4Var, long j, long j2, boolean z, gt5 gt5Var) {
        float fMax = Math.max(Float.intBitsToFloat((int) (ph4Var.i() >> 32)) / Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) / Float.intBitsToFloat((int) (j2 & 4294967295L)));
        ai2 ai2VarE0 = ph4Var.E0();
        long jO = ai2VarE0.O();
        ai2VarE0.H().j();
        try {
            p26 p26Var = (p26) ai2VarE0.t;
            if (z) {
                p26.k(p26Var, 0.0f, 0.0f, 31);
            }
            if (((((j & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0 || rma.c(j, 0L)) {
                ai2 ai2VarE1 = ph4Var.E0();
                long jO2 = ai2VarE1.O();
                ai2VarE1.H().j();
                try {
                    ((p26) ai2VarE1.t).A(fMax, fMax, 0L);
                    gt5Var.j(ph4Var);
                    ai2VarE1.H().q();
                    ai2VarE1.j0(jO2);
                } catch (Throwable th) {
                    ai2VarE1.H().q();
                    ai2VarE1.j0(jO2);
                    throw th;
                }
            } else {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                ((p26) ph4Var.E0().t).E(fIntBitsToFloat, fIntBitsToFloat2);
                try {
                    ai2 ai2VarE2 = ph4Var.E0();
                    long jO3 = ai2VarE2.O();
                    ai2VarE2.H().j();
                    try {
                        ((p26) ai2VarE2.t).A(fMax, fMax, 0L);
                        gt5Var.j(ph4Var);
                        ai2VarE2.H().q();
                        ai2VarE2.j0(jO3);
                        ((p26) ph4Var.E0().t).E(-fIntBitsToFloat, -fIntBitsToFloat2);
                    } catch (Throwable th2) {
                        ai2VarE2.H().q();
                        ai2VarE2.j0(jO3);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    ((p26) ph4Var.E0().t).E(-fIntBitsToFloat, -fIntBitsToFloat2);
                    throw th3;
                }
            }
            lra.v(ai2VarE0, jO);
        } catch (Throwable th4) {
            lra.v(ai2VarE0, jO);
            throw th4;
        }
    }

    public static void x0(int i, List list, ehd ehdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        znk znkVar = (znk) ehdVar.q;
        int i2 = 0;
        if (!(list instanceof hok)) {
            if (!z) {
                while (i2 < list.size()) {
                    znkVar.J(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            znkVar.D(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            znkVar.V(i3);
            while (i2 < list.size()) {
                znkVar.W(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hok hokVar = (hok) list;
        if (!z) {
            while (i2 < hokVar.u) {
                znkVar.J(i, hokVar.e(i2));
                i2++;
            }
            return;
        }
        znkVar.D(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < hokVar.u; i6++) {
            hokVar.e(i6);
            i5 += 4;
        }
        znkVar.V(i5);
        while (i2 < hokVar.u) {
            znkVar.W(hokVar.e(i2));
            i2++;
        }
    }

    public static final void y(ph4 ph4Var, long j, long j2, boolean z, gt5 gt5Var) {
        ai2 ai2VarE0 = ph4Var.E0();
        long jO = ai2VarE0.O();
        ai2VarE0.H().j();
        try {
            p26 p26Var = (p26) ai2VarE0.t;
            if (z) {
                p26.k(p26Var, 0.0f, 0.0f, 31);
            }
            if (((((j & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0 || rma.c(j, 0L)) {
                float fIntBitsToFloat = 1.0f / Float.intBitsToFloat((int) (j2 >> 32));
                float fIntBitsToFloat2 = 1.0f / Float.intBitsToFloat((int) (j2 & 4294967295L));
                ai2 ai2VarE1 = ph4Var.E0();
                long jO2 = ai2VarE1.O();
                ai2VarE1.H().j();
                try {
                    ((p26) ai2VarE1.t).A(fIntBitsToFloat, fIntBitsToFloat2, 0L);
                    gt5Var.j(ph4Var);
                    ai2VarE1.H().q();
                    ai2VarE1.j0(jO2);
                } catch (Throwable th) {
                    ai2VarE1.H().q();
                    ai2VarE1.j0(jO2);
                    throw th;
                }
            } else {
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
                ((p26) ph4Var.E0().t).E(fIntBitsToFloat3, fIntBitsToFloat4);
                try {
                    float fIntBitsToFloat5 = 1.0f / Float.intBitsToFloat((int) (j2 >> 32));
                    float fIntBitsToFloat6 = 1.0f / Float.intBitsToFloat((int) (j2 & 4294967295L));
                    ai2 ai2VarE2 = ph4Var.E0();
                    long jO3 = ai2VarE2.O();
                    ai2VarE2.H().j();
                    try {
                        ((p26) ai2VarE2.t).A(fIntBitsToFloat5, fIntBitsToFloat6, 0L);
                        gt5Var.j(ph4Var);
                        ai2VarE2.H().q();
                        ai2VarE2.j0(jO3);
                        ((p26) ph4Var.E0().t).E(-fIntBitsToFloat3, -fIntBitsToFloat4);
                    } catch (Throwable th2) {
                        ai2VarE2.H().q();
                        ai2VarE2.j0(jO3);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    ((p26) ph4Var.E0().t).E(-fIntBitsToFloat3, -fIntBitsToFloat4);
                    throw th3;
                }
            }
            lra.v(ai2VarE0, jO);
        } catch (Throwable th4) {
            lra.v(ai2VarE0, jO);
            throw th4;
        }
    }

    public static void y0(int i, List list, ehd ehdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        znk znkVar = (znk) ehdVar.q;
        int i2 = 0;
        if (!(list instanceof hok)) {
            if (!z) {
                while (i2 < list.size()) {
                    znkVar.J(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            znkVar.D(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            znkVar.V(i3);
            while (i2 < list.size()) {
                znkVar.W(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hok hokVar = (hok) list;
        if (!z) {
            while (i2 < hokVar.u) {
                znkVar.J(i, hokVar.e(i2));
                i2++;
            }
            return;
        }
        znkVar.D(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < hokVar.u; i6++) {
            hokVar.e(i6);
            i5 += 4;
        }
        znkVar.V(i5);
        while (i2 < hokVar.u) {
            znkVar.W(hokVar.e(i2));
            i2++;
        }
    }

    public static o37 z(long j) {
        long j2 = j / 1000;
        if ((j ^ 1000) < 0 && j2 * 1000 != j) {
            j2--;
        }
        long j3 = j % 1000;
        int i = (int) ((j3 + ((((j3 ^ 1000) & ((-j3) | j3)) >> 63) & 1000)) * 1000000);
        if (j2 < -31557014167219200L) {
            return o37.u;
        }
        return j2 > 31556889864403199L ? o37.v : A(i, j2);
    }

    public static void z0(int i, List list, ehd ehdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        znk znkVar = (znk) ehdVar.q;
        int i2 = 0;
        if (!(list instanceof hok)) {
            if (!z) {
                while (i2 < list.size()) {
                    znkVar.F(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            znkVar.D(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += tb2.c(9, 640, ((Integer) list.get(i3)).intValue()) >>> 6;
            }
            znkVar.V(iC);
            while (i2 < list.size()) {
                znkVar.U(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hok hokVar = (hok) list;
        if (!z) {
            while (i2 < hokVar.u) {
                znkVar.F(i, hokVar.e(i2));
                i2++;
            }
            return;
        }
        znkVar.D(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < hokVar.u; i4++) {
            iC2 += tb2.c(9, 640, hokVar.e(i4)) >>> 6;
        }
        znkVar.V(iC2);
        while (i2 < hokVar.u) {
            znkVar.U(hokVar.e(i2));
            i2++;
        }
    }

    public int j0() {
        return 0;
    }

    public rkk l0(int i) {
        throw new IndexOutOfBoundsException("cannot read from empty metadata");
    }

    public Object n0(int i) {
        throw new IndexOutOfBoundsException("cannot read from empty metadata");
    }

    public Object p0(rkk rkkVar) {
        return null;
    }
}
