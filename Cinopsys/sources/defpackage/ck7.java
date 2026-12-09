package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.style.LocaleSpan;
import android.util.TypedValue;
import androidx.core.graphics.drawable.IconCompat;
import com.cinopsys.movieshows.R;
import j$.time.LocalDate;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.locks.LockSupport;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ck7 {
    public static jw6 a;
    public static ea8 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;

    public static final jw6 A() {
        jw6 jw6Var = a;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Link", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(17.0f, 7.0f);
        q6bVar.g(-4.0f);
        q6bVar.o(2.0f);
        q6bVar.g(4.0f);
        q6bVar.e(1.65f, 0.0f, 3.0f, 1.35f, 3.0f, 3.0f);
        q6bVar.m(-1.35f, 3.0f, -3.0f, 3.0f);
        q6bVar.g(-4.0f);
        q6bVar.o(2.0f);
        q6bVar.g(4.0f);
        q6bVar.e(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        q6bVar.m(-2.24f, -5.0f, -5.0f, -5.0f);
        lra.y(q6bVar, 11.0f, 15.0f, 7.0f, 15.0f);
        q6bVar.e(-1.65f, 0.0f, -3.0f, -1.35f, -3.0f, -3.0f);
        q6bVar.m(1.35f, -3.0f, 3.0f, -3.0f);
        q6bVar.g(4.0f);
        q6bVar.h(11.0f, 7.0f);
        q6bVar.h(7.0f, 7.0f);
        q6bVar.e(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        q6bVar.m(2.24f, 5.0f, 5.0f, 5.0f);
        q6bVar.g(4.0f);
        q6bVar.o(-2.0f);
        q6bVar.c();
        q6bVar.j(8.0f, 11.0f);
        q6bVar.g(8.0f);
        q6bVar.o(2.0f);
        q6bVar.h(8.0f, 13.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        a = jw6VarB;
        return jw6VarB;
    }

    public static int B(vmb vmbVar) {
        int iOrdinal = vmbVar.i().ordinal();
        if (iOrdinal == 0) {
            return (int) (vmbVar.l() & 4294967295L);
        }
        if (iOrdinal == 1) {
            return (int) (vmbVar.l() >> 32);
        }
        qp3.c();
        return 0;
    }

    public static final jw6 C() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Notifications", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 22.0f);
        q6bVarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVarI.g(-4.0f);
        q6bVarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVarI.c();
        q6bVarI.j(18.0f, 16.0f);
        q6bVarI.o(-5.0f);
        q6bVarI.e(0.0f, -3.07f, -1.63f, -5.64f, -4.5f, -6.32f);
        q6bVarI.h(13.5f, 4.0f);
        q6bVarI.e(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        q6bVarI.m(-1.5f, 0.67f, -1.5f, 1.5f);
        q6bVarI.o(0.68f);
        q6bVarI.d(7.64f, 5.36f, 6.0f, 7.92f, 6.0f, 11.0f);
        q6bVarI.o(5.0f);
        q6bVarI.i(-2.0f, 2.0f);
        q6bVarI.o(1.0f);
        q6bVarI.g(16.0f);
        q6bVarI.o(-1.0f);
        q6bVarI.i(-2.0f, -2.0f);
        q6bVarI.c();
        q6bVarI.j(16.0f, 17.0f);
        q6bVarI.h(8.0f, 17.0f);
        q6bVarI.o(-6.0f);
        q6bVarI.e(0.0f, -2.48f, 1.51f, -4.5f, 4.0f, -4.5f);
        q6bVarI.m(4.0f, 2.02f, 4.0f, 4.5f);
        q6bVarI.o(6.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    public static final int D(zr9 zr9Var) {
        return gk7.x(zr9Var);
    }

    public static rpd E(vmb vmbVar, s sVar) {
        nl2 nl2Var;
        sVar.getClass();
        dsa dsaVarI = vmbVar.i();
        boolean zJ = vmbVar.j();
        dsaVarI.getClass();
        int iOrdinal = dsaVarI.ordinal();
        if (iOrdinal == 0) {
            nl2Var = new nl2(sVar.c, sVar.d);
        } else {
            if (iOrdinal != 1) {
                qp3.c();
                return null;
            }
            nl2Var = new nl2(sVar.a, sVar.b);
        }
        if (zJ) {
            nl2Var = new nl2(nl2Var.b, nl2Var.a);
        } else if (zJ) {
            qp3.c();
            return null;
        }
        return vmbVar.k(nl2Var);
    }

    public static rpd F(vmb vmbVar, nl2 nl2Var) {
        long jL;
        float f = nl2Var.a;
        float f2 = nl2Var.b;
        int iOrdinal = vmbVar.i().ordinal();
        if (iOrdinal == 0) {
            jL = vmbVar.l() & 4294967295L;
        } else {
            if (iOrdinal != 1) {
                qp3.c();
                return null;
            }
            jL = vmbVar.l() >> 32;
        }
        return new rpd(f, ((int) jL) - f2);
    }

    public static final int G(int[] iArr) {
        int length = iArr.length;
        int i = -1;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (i2 < i4) {
                i = i3;
                i2 = i4;
            }
        }
        return i;
    }

    public static int H(int[] iArr) {
        int length = iArr.length;
        int i = -1;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (-2147483647 <= i4 && i4 < i2) {
                i = i3;
                i2 = i4;
            }
        }
        return i;
    }

    public static final String I(String str) {
        str.getClass();
        return (edg.E0(str, "http://", false) || edg.E0(str, "https://", false)) ? str : "file://".concat(str);
    }

    public static LocaleSpan J(pd8 pd8Var) {
        int i = pd8Var.t;
        Locale[] localeArr = new Locale[i];
        for (int i2 = 0; i2 < i; i2++) {
            localeArr[i2] = pd8Var.b(i2).a;
        }
        return new LocaleSpan(new LocaleList(localeArr));
    }

    public static final int K(int[] iArr, long j) {
        int i = (int) (j & 4294967295L);
        int iMax = Integer.MIN_VALUE;
        for (int i2 = (int) (j >> 32); i2 < i; i2++) {
            iMax = Math.max(iMax, iArr[i2]);
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:318:0x064f  */
    /* JADX WARN: Code duplicated, block: B:412:0x084a A[LOOP:33: B:382:0x07c4->B:412:0x084a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:419:0x086f  */
    /* JADX WARN: Code duplicated, block: B:421:0x0873 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:422:0x0875  */
    /* JADX WARN: Code duplicated, block: B:424:0x087c  */
    /* JADX WARN: Code duplicated, block: B:426:0x0886 A[LOOP:36: B:423:0x087a->B:426:0x0886, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:427:0x0889  */
    /* JADX WARN: Code duplicated, block: B:429:0x0890  */
    /* JADX WARN: Code duplicated, block: B:434:0x089e  */
    /* JADX WARN: Code duplicated, block: B:435:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:437:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:439:0x08ab A[LOOP:37: B:436:0x08a5->B:439:0x08ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:444:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:449:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:450:0x08e6  */
    /* JADX WARN: Code duplicated, block: B:453:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:456:0x0947  */
    /* JADX WARN: Code duplicated, block: B:458:0x0955 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:459:0x0957  */
    /* JADX WARN: Code duplicated, block: B:460:0x0959  */
    /* JADX WARN: Code duplicated, block: B:463:0x0974  */
    /* JADX WARN: Code duplicated, block: B:464:0x0977  */
    /* JADX WARN: Code duplicated, block: B:466:0x097b  */
    /* JADX WARN: Code duplicated, block: B:468:0x0982 A[LOOP:38: B:467:0x0980->B:468:0x0982, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:470:0x0997  */
    /* JADX WARN: Code duplicated, block: B:473:0x099e  */
    /* JADX WARN: Code duplicated, block: B:475:0x09a4 A[LOOP:39: B:472:0x099c->B:475:0x09a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:478:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:480:0x09b3 A[LOOP:40: B:477:0x09ab->B:480:0x09b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:512:0x0b20  */
    /* JADX WARN: Code duplicated, block: B:604:0x0855 A[EDGE_INSN: B:604:0x0855->B:413:0x0855 BREAK  A[LOOP:33: B:382:0x07c4->B:412:0x084a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x0889 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x089e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x08b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x08ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x09a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x09b9 A[EDGE_INSN: B:616:0x09b9->B:482:0x09b9 BREAK  A[LOOP:39: B:472:0x099c->B:475:0x09a4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x09b6 A[SYNTHETIC] */
    public static final yo7 L(vo7 vo7Var, int i, int[] iArr, int[] iArr2, boolean z) {
        long j;
        np4 np4Var;
        ArrayList arrayList;
        boolean z2;
        je0[] je0VarArr;
        int iS0;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int[] iArr3;
        int i8;
        int[] iArr4;
        int i9;
        vo7 vo7Var2;
        int i10;
        int i11;
        boolean z3;
        int i12;
        long j2;
        int iG;
        int iG2;
        int iF;
        int i13;
        Object obj;
        int i14;
        ArrayList arrayList2;
        int i15;
        ArrayList arrayList3;
        int[] iArr5;
        int i16;
        int i17;
        int[] iArr6;
        int i18;
        Object obj2;
        ArrayList arrayList4;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z4;
        int i26;
        long jB;
        int i27;
        int iG3;
        int iF2;
        int i28;
        int size;
        int i29;
        int i30;
        int[] iArr7;
        int i31;
        int length;
        int i32;
        int i33;
        int size2;
        int i34;
        List list;
        ap7 ap7Var;
        int i35;
        int iMin;
        Object obj3;
        int i36;
        po7 po7Var;
        int[] iArr8;
        int[] iArr9;
        int i37;
        int[] iArrH;
        po7 po7Var2;
        int[] iArrH2;
        vo7Var = vo7Var;
        j27 j27Var = vo7Var.d;
        om7 om7Var = vo7Var.g;
        xdg xdgVar = om7Var.t;
        z2a z2aVar = vo7Var.b;
        int i38 = vo7Var.k;
        int i39 = vo7Var.l;
        List list2 = vo7Var.o;
        boolean z5 = vo7Var.f;
        fp7 fp7Var = vo7Var.a;
        int i40 = vo7Var.t;
        int i41 = vo7Var.h;
        int i42 = vo7Var.j;
        uo7 uo7Var = vo7Var.r;
        om7 om7Var2 = om7Var;
        long j3 = vo7Var.e;
        iv ivVar = vo7Var.s;
        List list3 = list2;
        po7 po7Var3 = vo7Var.c;
        j27 j27Var2 = j27Var;
        int iB = po7Var3.b();
        oo7 oo7Var = po7Var3.b;
        np4 np4Var2 = np4.q;
        mp4 mp4Var = mp4.q;
        if (iB <= 0 || i40 == 0) {
            int iJ = g63.j(j3);
            int i43 = g63.i(j3);
            fp7Var.r.d(0, iJ, i43, new ArrayList(), uo7Var.u.c, vo7Var.r, vo7Var.f, xdgVar.u0(), vo7Var.t, vo7Var.n, 0, 0, vo7Var.m, vo7Var.p, true);
            if (xdgVar.u0()) {
                j = j3;
            } else {
                long jB2 = fp7Var.r.b();
                if (a57.b(jB2, 0L)) {
                    j = j3;
                } else {
                    j = j3;
                    iJ = h63.g((int) (jB2 >> 32), j);
                    i43 = h63.f((int) (jB2 & 4294967295L), j);
                }
            }
            xa9 xa9VarA0 = om7Var2.a0(iJ, i43, np4Var2, new et6((byte) 20));
            boolean z6 = vo7Var.f;
            long j4 = (((long) g63.j(j)) << 32) | (((long) g63.i(j)) & 4294967295L);
            int i44 = vo7Var.j;
            int i45 = vo7Var.k;
            return new yo7(iArr, iArr2, 0.0f, xa9VarA0, 0.0f, false, z6, false, vo7Var.d, oo7Var.v, om7Var2, vo7Var.q, iB, mp4Var, j4, -i44, i41 + i45, i44, i45, vo7Var.l, vo7Var.m);
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
        int length2 = iArrCopyOf.length - 1;
        if (length2 >= 0) {
            while (true) {
                int i46 = length2 - 1;
                while (true) {
                    int i47 = iArrCopyOf[length2];
                    if (i47 < iB && ivVar.b(i47, length2)) {
                        break;
                    }
                    iArrCopyOf[length2] = ivVar.f(iArrCopyOf[length2], length2);
                    np4Var2 = np4Var2;
                    fp7Var = fp7Var;
                }
                int i48 = iArrCopyOf[length2];
                np4Var = np4Var2;
                if (i48 >= 0 && !po7Var3.b.v.C(i48)) {
                    if (ivVar.i(i48) == -2) {
                        int length3 = iArrCopyOf.length;
                        int i49 = 0;
                        while (true) {
                            if (i49 >= length3) {
                                i49 = -1;
                                break;
                            }
                            int i50 = length3;
                            if (iArrCopyOf[i49] == i48) {
                                break;
                            }
                            i49++;
                            length3 = i50;
                        }
                        int i51 = i49 + 1;
                        int i52 = i49;
                        if (i51 <= length2) {
                            while (true) {
                                if (iArrCopyOf[i51] == i48) {
                                    iArrCopyOf[i51] = ivVar.f(i48, i51);
                                }
                                if (i51 == length2) {
                                    break;
                                }
                                i51++;
                            }
                        }
                        length2 = i52;
                    }
                    ivVar.p(i48, length2);
                }
                if (i46 < 0) {
                    break;
                }
                length2 = i46;
                np4Var2 = np4Var;
                fp7Var = fp7Var;
            }
        } else {
            np4Var = np4Var2;
            fp7Var = fp7Var;
        }
        N(iArrCopyOf2, -i);
        je0[] je0VarArr2 = new je0[i40];
        for (int i53 = 0; i53 < i40; i53++) {
            je0VarArr2[i53] = new je0(16);
        }
        int i54 = -i42;
        N(iArrCopyOf2, i54);
        boolean z7 = false;
        loop5: while (true) {
            int length4 = iArrCopyOf.length;
            int i55 = 0;
            while (true) {
                arrayList = null;
                z2 = z7;
                if (i55 >= length4) {
                    je0VarArr = je0VarArr2;
                    iS0 = -1;
                    i2 = iB;
                    break loop5;
                }
                int i56 = iArrCopyOf[i55];
                int i57 = i55;
                je0VarArr = je0VarArr2;
                if (iArrCopyOf2[i55] >= Math.max(-i39, 0) || i56 <= 0) {
                    i55 = i57 + 1;
                    z7 = z2;
                    iB = iB;
                    je0VarArr2 = je0VarArr;
                    po7Var3 = po7Var3;
                    i39 = i39;
                }
            }
            iS0 = G(iArrCopyOf);
            int i58 = iArrCopyOf[iS0];
            int length5 = iArrCopyOf2.length;
            int i59 = 0;
            while (i59 < length5) {
                int i60 = length5;
                int i61 = i59;
                if (iArrCopyOf[i59] != iArrCopyOf[iS0]) {
                    int i62 = iArrCopyOf2[i61];
                    int i63 = iArrCopyOf2[iS0];
                    if (i62 < i63) {
                        iArrCopyOf2[i61] = i63;
                    }
                }
                i59 = i61 + 1;
                length5 = i60;
            }
            int iF3 = ivVar.f(i58, iS0);
            i2 = iB;
            if (iF3 < 0) {
                break;
            }
            long jA = vo7Var.a(po7Var3, iF3, iS0);
            int i64 = i39;
            po7 po7Var4 = po7Var3;
            int i65 = (int) (jA & 4294967295L);
            int i66 = (int) (jA >> 32);
            int i67 = i65 - i66;
            ivVar.p(iF3, i67 != 1 ? -2 : i66);
            ap7 ap7VarA0 = uo7Var.a0(iF3, jA);
            int iK = K(iArrCopyOf2, jA);
            int[] iArrH3 = i67 != 1 ? ivVar.h(iF3) : null;
            boolean z8 = z2;
            while (i66 < i65) {
                iArrCopyOf[i66] = iF3;
                int iN = ap7VarA0.n() + iK + (iArrH3 == null ? 0 : iArrH3[i66]);
                iArrCopyOf2[i66] = iN;
                if (i41 + iN <= 0) {
                    z8 = true;
                }
                i66++;
            }
            z7 = z8;
            iB = i2;
            je0VarArr2 = je0VarArr;
            po7Var3 = po7Var4;
            i39 = i64;
        }
        int i68 = i39;
        po7 po7Var5 = po7Var3;
        int i69 = iArrCopyOf2[0];
        if (i69 < i54) {
            int i70 = i54 - i69;
            N(iArrCopyOf2, i70);
            i3 = i - i70;
        } else {
            i3 = i;
        }
        N(iArrCopyOf2, i42);
        int i71 = -1;
        if (iS0 == -1) {
            iS0 = ze0.S0(iArrCopyOf, 0);
        }
        if (iS0 != -1 && M(iArrCopyOf, vo7Var, iArrCopyOf2, iS0) && z) {
            ivVar.m();
            int length6 = iArrCopyOf.length;
            int[] iArr10 = new int[length6];
            int i72 = 0;
            while (i72 < length6) {
                iArr10[i72] = i71;
                i72++;
                i71 = -1;
            }
            int length7 = iArrCopyOf2.length;
            int[] iArr11 = new int[length7];
            for (int i73 = 0; i73 < length7; i73++) {
                iArr11[i73] = iArrCopyOf2[iS0];
            }
            return L(vo7Var, i3, iArr10, iArr11, false);
        }
        int[] iArrCopyOf3 = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length);
        int length8 = iArrCopyOf2.length;
        int[] iArr12 = new int[length8];
        for (int i74 = 0; i74 < length8; i74++) {
            iArr12[i74] = -iArrCopyOf2[i74];
        }
        int i75 = i54 + i68;
        int i76 = i41 + i38;
        int i77 = i76 < 0 ? 0 : i76;
        int iH = H(iArrCopyOf3);
        boolean z9 = z2;
        int i78 = i54;
        int i79 = 0;
        while (true) {
            i3 = i3;
            if (iH == -1 || i79 >= i40) {
                break;
            }
            int i80 = iArrCopyOf3[iH];
            int i81 = i79;
            int length9 = iArrCopyOf3.length;
            iArrCopyOf = iArrCopyOf;
            i42 = i42;
            int i82 = Integer.MAX_VALUE;
            int i83 = 0;
            iH = -1;
            while (i83 < length9) {
                int i84 = i83;
                int i85 = i80 + 1;
                int i86 = length9;
                int i87 = iArrCopyOf3[i84];
                if (i85 <= i87 && i87 < i82) {
                    i82 = i87;
                    iH = i84;
                }
                i83 = i84 + 1;
                length9 = i86;
            }
            i79 = i81 + 1;
            if (i80 >= 0) {
                int[] iArr13 = iArrCopyOf2;
                po7Var2 = po7Var5;
                long jA2 = vo7Var.a(po7Var2, i80, iH);
                ap7 ap7VarA1 = uo7Var.a0(i80, jA2);
                int i88 = i41;
                int i89 = (int) (jA2 & 4294967295L);
                int[] iArr14 = iArrCopyOf3;
                int i90 = (int) (jA2 >> 32);
                int i91 = i89 - i90;
                ivVar.p(i80, i91 != 1 ? -2 : i90);
                int iK2 = K(iArr12, jA2);
                if (i91 != 1) {
                    iArrH2 = ivVar.h(i80);
                    if (iArrH2 == null) {
                        iArrH2 = new int[i40];
                    }
                } else {
                    iArrH2 = null;
                }
                int i92 = i90;
                while (i92 < i89) {
                    if (iArrH2 != null) {
                        iArrH2[i92] = iK2 - iArr12[i92];
                    }
                    iArr12[i92] = ap7VarA1.n() + iK2;
                    iArr14[i92] = i80;
                    int i93 = i92;
                    je0VarArr[i93].addLast(ap7VarA1);
                    i92 = i93 + 1;
                }
                if (iK2 < i75 && iArr12[i90] <= i75) {
                    ap7VarA1.l = false;
                    z9 = true;
                }
                if (i91 != 1) {
                    ivVar.o(iArrH2, i80);
                    vo7Var = vo7Var;
                    i3 = i3;
                    po7Var5 = po7Var2;
                    i79 = i40;
                    iArrCopyOf3 = iArr14;
                    iH = iH;
                    i41 = i88;
                    i42 = i42;
                    iArrCopyOf2 = iArr13;
                } else {
                    iArrCopyOf3 = iArr14;
                    i79 = i79;
                    i41 = i88;
                    iArrCopyOf2 = iArr13;
                }
            } else {
                po7Var2 = po7Var5;
            }
            po7Var5 = po7Var2;
        }
        int[] iArr15 = iArrCopyOf;
        int[] iArr16 = iArrCopyOf2;
        int i94 = i41;
        int i95 = i42;
        po7 po7Var6 = po7Var5;
        int[] iArr17 = iArrCopyOf3;
        loop15: while (true) {
            int i96 = 0;
            while (true) {
                if (i96 >= length8) {
                    for (int i97 = 0; i97 < i40; i97++) {
                        if (!je0VarArr[i97].isEmpty()) {
                            i4 = i2;
                            i5 = 1;
                            break loop15;
                        }
                    }
                    break;
                }
                int i98 = iArr12[i96];
                if (i98 < i77 || i98 <= 0) {
                    break;
                }
                i96++;
            }
            int iH2 = H(iArr12);
            i5 = 1;
            int iY0 = ze0.Y0(iArr17) + 1;
            i4 = i2;
            if (iY0 >= i4) {
                break;
            }
            int i99 = length8;
            int[] iArr18 = iArr12;
            iv ivVar2 = ivVar;
            int i100 = i77;
            po7 po7Var7 = po7Var6;
            int[] iArr19 = iArr17;
            om7 om7Var3 = om7Var2;
            np4 np4Var3 = np4Var;
            fp7 fp7Var2 = fp7Var;
            int[] iArr20 = iArr15;
            int i101 = i95;
            int i102 = i78;
            oo7 oo7Var2 = oo7Var;
            int i103 = i94;
            long jA3 = vo7Var.a(po7Var7, iY0, iH2);
            int i104 = (int) (jA3 & 4294967295L);
            int i105 = (int) (jA3 >> 32);
            int i106 = i104 - i105;
            ivVar2.p(iY0, i106 != 1 ? -2 : i105);
            ap7 ap7VarA2 = uo7Var.a0(iY0, jA3);
            iArr12 = iArr18;
            int iK3 = K(iArr12, jA3);
            if (i106 != 1) {
                iArrH = ivVar2.h(iY0);
                if (iArrH == null) {
                    iArrH = new int[i40];
                }
            } else {
                iArrH = null;
            }
            int i107 = i105;
            while (i107 < i104) {
                if (iArrH != null) {
                    iArrH[i107] = iK3 - iArr12[i107];
                }
                iArr19[i107] = iY0;
                iArr12[i107] = ap7VarA2.n() + iK3;
                je0VarArr[i107].addLast(ap7VarA2);
                i107++;
                i104 = i104;
            }
            ivVar2.o(iArrH, iY0);
            if (iK3 < i75 && iArr12[i105] <= i75) {
                ap7VarA2.l = false;
            }
            iArr17 = iArr19;
            ivVar = ivVar2;
            length8 = i99;
            i78 = i102;
            oo7Var = oo7Var2;
            po7Var6 = po7Var7;
            np4Var = np4Var3;
            i2 = i4;
            i94 = i103;
            om7Var2 = om7Var3;
            iArr15 = iArr20;
            i95 = i101;
            fp7Var = fp7Var2;
            i77 = i100;
        }
        int i108 = 0;
        while (i108 < i40) {
            je0 je0Var = je0VarArr[i108];
            while (je0Var.b() > i5 && !((ap7) je0Var.first()).l) {
                ap7 ap7Var2 = (ap7) je0Var.removeFirst();
                int[] iArrH4 = ap7Var2.f != i5 ? ivVar.h(ap7Var2.a) : null;
                iArr16[i108] = iArr16[i108] - (ap7Var2.n() + (iArrH4 == null ? 0 : iArrH4[i108]));
                i5 = 1;
            }
            ap7 ap7Var3 = (ap7) je0Var.m();
            iArr15[i108] = ap7Var3 != null ? ap7Var3.a : -1;
            i108++;
            i5 = 1;
        }
        int length10 = iArr17.length;
        int i109 = 0;
        while (true) {
            if (i109 >= length10) {
                i6 = i68;
                break;
            }
            if (iArr17[i109] == i4 - 1) {
                i6 = i68;
                N(iArr12, -i6);
                break;
            }
            i109++;
        }
        int i110 = 0;
        while (true) {
            if (i110 >= length8) {
                i7 = i94;
                int i111 = i7 - iArr12[G(iArr12)];
                iArr3 = iArr16;
                N(iArr3, -i111);
                N(iArr12, i111);
                boolean z10 = false;
                loop42: while (true) {
                    int length11 = iArr3.length;
                    int i112 = 0;
                    while (true) {
                        if (i112 >= length11) {
                            i8 = i111;
                            iArr4 = iArr15;
                            i9 = i95;
                            vo7Var2 = vo7Var;
                            i10 = i3;
                            break loop42;
                        }
                        z3 = z10;
                        int i113 = iArr3[i112];
                        int i114 = i112;
                        i12 = i95;
                        if (i113 < i12) {
                            break;
                        }
                        i112 = i114 + 1;
                        z10 = z3;
                        i111 = i111;
                        iArr17 = iArr17;
                        i95 = i12;
                        iArr15 = iArr15;
                        length8 = length8;
                    }
                    int iH3 = H(iArr3);
                    int iG4 = G(iArr15);
                    if (iH3 != iG4) {
                        if (iArr3[iH3] == iArr3[iG4]) {
                            iH3 = iG4;
                        } else {
                            iH3 = iH3;
                            z3 = true;
                        }
                    }
                    int i115 = iArr15[iH3];
                    i8 = i111;
                    if (i115 == -1) {
                        i115 = i4;
                    }
                    int iF4 = ivVar.f(i115, iH3);
                    vo7Var2 = vo7Var;
                    if (iF4 < 0) {
                        int[] iArr21 = iArr15;
                        if ((!z3 && !M(iArr21, vo7Var2, iArr3, iH3)) || !z) {
                            i9 = i12;
                            i10 = i3;
                            iArr4 = iArr21;
                            z10 = z3;
                            break;
                        }
                        ivVar.m();
                        int length12 = iArr21.length;
                        int[] iArr22 = new int[length12];
                        for (int i116 = 0; i116 < length12; i116++) {
                            iArr22[i116] = -1;
                        }
                        int length13 = iArr3.length;
                        int[] iArr23 = new int[length13];
                        for (int i117 = 0; i117 < length13; i117++) {
                            iArr23[i117] = iArr3[iH3];
                        }
                        return L(vo7Var2, i3, iArr22, iArr23, false);
                    }
                    int i118 = length8;
                    int i119 = i7;
                    int[] iArr24 = iArr15;
                    int[] iArr25 = iArr17;
                    int i120 = i3;
                    long jA4 = vo7Var2.a(po7Var6, iF4, iH3);
                    int i121 = i77;
                    po7 po7Var8 = po7Var6;
                    int i122 = (int) (jA4 & 4294967295L);
                    int i123 = (int) (jA4 >> 32);
                    int i124 = i122 - i123;
                    ivVar.p(iF4, i124 != 1 ? -2 : i123);
                    ap7 ap7VarA3 = uo7Var.a0(iF4, jA4);
                    int iK4 = K(iArr3, jA4);
                    int[] iArrH5 = i124 != 1 ? ivVar.h(iF4) : null;
                    int i125 = i123;
                    while (i125 < i122) {
                        int i126 = i122;
                        if (iArr3[i125] != iK4) {
                            z3 = true;
                        }
                        je0VarArr[i125].addFirst(ap7VarA3);
                        iArr24[i125] = iF4;
                        iArr3[i125] = ap7VarA3.n() + iK4 + (iArrH5 == null ? 0 : iArrH5[i125]);
                        i125++;
                        i122 = i126;
                    }
                    i3 = i120;
                    z10 = z3;
                    i111 = i8;
                    iArr17 = iArr25;
                    i7 = i119;
                    i95 = i12;
                    i77 = i121;
                    po7Var6 = po7Var8;
                    iArr15 = iArr24;
                    length8 = i118;
                }
                if (!z10 || !z) {
                    i11 = i10 + i8;
                    int i127 = iArr3[H(iArr3)];
                    if (i127 >= 0) {
                        break;
                    }
                    i11 += i127;
                    N(iArr12, i127);
                    N(iArr3, -i127);
                    break;
                }
                ivVar.m();
                return L(vo7Var2, i10, iArr4, iArr3, false);
            }
            int i128 = i94;
            if (iArr12[i110] >= i128) {
                vo7Var2 = vo7Var;
                i11 = i3;
                length8 = length8;
                i77 = i77;
                po7Var6 = po7Var6;
                iArr4 = iArr15;
                iArr3 = iArr16;
                iArr17 = iArr17;
                i9 = i95;
                i10 = i11;
                i7 = i128;
                break;
            }
            i110++;
            i94 = i128;
        }
        fp7 fp7Var3 = fp7Var;
        float fFloatValue = (xdgVar.u0() || !fp7Var3.a) ? fp7Var3.o : ((Number) ((c30) fp7Var3.v.u).t.getValue()).floatValue();
        float f = (Integer.signum(Math.round(fFloatValue)) != Integer.signum(i11) || Math.abs(Math.round(fFloatValue)) < Math.abs(i11)) ? fFloatValue : i11;
        float f2 = fFloatValue - f;
        float f3 = 0.0f;
        if (xdgVar.u0() && i11 > i10 && f2 <= 0.0f) {
            f3 = (i11 - i10) + f2;
        }
        int[] iArrCopyOf4 = Arrays.copyOf(iArr3, iArr3.length);
        int length14 = iArrCopyOf4.length;
        for (int i129 = 0; i129 < length14; i129++) {
            iArrCopyOf4[i129] = -iArrCopyOf4[i129];
        }
        int i130 = i9;
        if (i130 > i6) {
            int i131 = 0;
            while (i131 < i40) {
                je0 je0Var2 = je0VarArr[i131];
                int iB2 = je0Var2.b();
                int i132 = i131;
                int i133 = 0;
                while (true) {
                    if (i133 >= iB2) {
                        iArr8 = iArr4;
                        iArr9 = iArr3;
                        break;
                    }
                    iArr8 = iArr4;
                    ap7 ap7Var4 = (ap7) je0Var2.get(i133);
                    iArr9 = iArr3;
                    int[] iArrH6 = ivVar.h(ap7Var4.a);
                    int iN2 = ap7Var4.n() + (iArrH6 == null ? 0 : iArrH6[i132]);
                    if (i133 == je0Var2.size() - 1 || (i37 = iArr9[i132]) == 0 || i37 < iN2) {
                        break;
                    }
                    iArr9[i132] = i37 - iN2;
                    i133++;
                    iArr8[i132] = ((ap7) je0Var2.get(i133)).a;
                    iArr4 = iArr8;
                    iArr3 = iArr9;
                }
                i131 = i132 + 1;
                iArr4 = iArr8;
                iArr3 = iArr9;
            }
        }
        int[] iArr26 = iArr4;
        int[] iArr27 = iArr3;
        int i134 = i130 + i38;
        if (z5) {
            int iH4 = g63.h(j3);
            j2 = j3;
            iF = h63.f(ze0.Y0(iArr12) + i134, j2);
            iG = iH4;
            iG2 = iF;
        } else {
            j2 = j3;
            iG = h63.g(ze0.Y0(iArr12) + i134, j2);
            iG2 = g63.g(j2);
            iF = iG;
        }
        int i135 = i7;
        int iMin2 = (Math.min(iF, i135) - i130) + i38;
        int i136 = iArrCopyOf4[0];
        int[] iArr28 = z2aVar.a;
        int i137 = z2aVar.b - 1;
        ArrayList arrayList5 = null;
        while (-1 < i137) {
            int i138 = iArr28[i137];
            int i139 = i137;
            int i140 = ivVar.i(i138);
            int[] iArr29 = iArr12;
            if (i140 == -2 || i140 == -1) {
                int i141 = 0;
                while (true) {
                    if (i141 >= i40) {
                        po7Var = po7Var6;
                        long jA5 = vo7Var2.a(po7Var, i138, 0);
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                        }
                        ArrayList arrayList6 = arrayList5;
                        ap7 ap7VarA4 = uo7Var.a0(i138, jA5);
                        int iN3 = i136 - ap7VarA4.n();
                        ap7VarA4.o(iN3, 0, iMin2);
                        arrayList6.add(ap7VarA4);
                        arrayList5 = arrayList6;
                        i136 = iN3;
                    } else {
                        ap7 ap7Var5 = (ap7) je0VarArr[i141].m();
                        if ((ap7Var5 != null ? ap7Var5.a : -1) > i138) {
                            i141++;
                        } else {
                            po7Var = po7Var6;
                        }
                    }
                }
            } else {
                ap7 ap7Var6 = (ap7) je0VarArr[i140].m();
                if ((ap7Var6 != null ? ap7Var6.a : -1) > i138) {
                    po7Var = po7Var6;
                    long jA6 = vo7Var2.a(po7Var, i138, 0);
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                    }
                    ArrayList arrayList7 = arrayList5;
                    ap7 ap7VarA5 = uo7Var.a0(i138, jA6);
                    int iN4 = i136 - ap7VarA5.n();
                    ap7VarA5.o(iN4, 0, iMin2);
                    arrayList7.add(ap7VarA5);
                    arrayList5 = arrayList7;
                    i136 = iN4;
                } else {
                    po7Var = po7Var6;
                }
            }
            i137 = i139 - 1;
            po7Var6 = po7Var;
            iArr12 = iArr29;
            j2 = j2;
        }
        int[] iArr30 = iArr12;
        long j5 = j2;
        po7 po7Var9 = po7Var6;
        Object obj4 = arrayList5 == null ? mp4Var : arrayList5;
        int i142 = 0;
        for (int i143 = 0; i143 < i40; i143++) {
            i142 += je0VarArr[i143].u;
        }
        ArrayList arrayList8 = new ArrayList(i142);
        loop28: while (true) {
            int i144 = 0;
            while (true) {
                if (i144 >= i40) {
                    break loop28;
                }
                if (!je0VarArr[i144].isEmpty()) {
                    break;
                }
                i144++;
                fp7Var3 = fp7Var3;
                f = f;
                j27Var2 = j27Var2;
            }
            i135 = i135;
            int i145 = Integer.MAX_VALUE;
            int i146 = -1;
            int i147 = 0;
            while (i147 < i40) {
                int i148 = i147;
                ap7 ap7Var7 = (ap7) je0VarArr[i147].m();
                int i149 = ap7Var7 != null ? ap7Var7.a : Integer.MAX_VALUE;
                if (i145 > i149) {
                    i145 = i149;
                    i146 = i148;
                }
                i147 = i148 + 1;
            }
            ap7 ap7Var8 = (ap7) je0VarArr[i146].removeFirst();
            int i150 = ap7Var8.e;
            if (i150 == i146) {
                int i151 = i146;
                fp7 fp7Var4 = fp7Var3;
                float f4 = f;
                long j6 = (((long) i150) << 32) | (((long) (ap7Var8.f + i150)) & 4294967295L);
                int iK5 = K(iArrCopyOf4, j6);
                j27 j27Var3 = j27Var2;
                int[] iArr31 = iArrCopyOf4;
                int i152 = ((int[]) j27Var3.t)[i151];
                int i153 = i78;
                if (ap7Var8.m + iK5 >= i153) {
                    i36 = i77;
                    if (iK5 <= i36) {
                        ap7Var8.o(iK5, i152, iMin2);
                        arrayList8.add(ap7Var8);
                    }
                } else {
                    i36 = i77;
                }
                int i154 = (int) (j6 & 4294967295L);
                for (int i155 = (int) (j6 >> 32); i155 < i154; i155++) {
                    iArr31[i155] = ap7Var8.n() + iK5;
                }
                i77 = i36;
                i78 = i153;
                iArrCopyOf4 = iArr31;
                fp7Var3 = fp7Var4;
                f = f4;
                j27Var2 = j27Var3;
            }
        }
        int i156 = i135;
        fp7 fp7Var5 = fp7Var3;
        float f5 = f;
        j27 j27Var4 = j27Var2;
        int i157 = i77;
        int i158 = i78;
        int i159 = iArrCopyOf4[0];
        ap7 ap7Var9 = (ap7) ql2.T0(arrayList8);
        int i160 = ap7Var9 != null ? ap7Var9.a : -1;
        if (xdgVar.u0() && list3 != null && !list3.isEmpty()) {
            int size3 = list3.size() - 1;
            while (true) {
                if (-1 >= size3) {
                    i13 = i159;
                    list = list3;
                    ap7Var = null;
                    break;
                }
                list = list3;
                i13 = i159;
                if (((ap7) list.get(size3)).a > i160 && (size3 == 0 || ((ap7) list.get(size3 - 1)).a <= i160)) {
                    ap7Var = (ap7) list.get(size3);
                    break;
                }
                size3--;
                i159 = i13;
                list3 = list;
            }
            ap7 ap7Var10 = (ap7) ql2.S0(list);
            if (ap7Var != null && (i35 = ap7Var.a) <= (iMin = Math.min(ap7Var10.a, i4 - 1))) {
                int iN5 = i13;
                arrayList3 = null;
                Object obj5 = obj4;
                while (true) {
                    i14 = i158;
                    if (arrayList3 != null) {
                        int size4 = arrayList3.size();
                        arrayList2 = arrayList8;
                        int i161 = 0;
                        while (true) {
                            if (i161 < size4) {
                                ArrayList arrayList9 = arrayList3;
                                if (((ap7) arrayList3.get(i161)).a == i35) {
                                    arrayList3 = arrayList9;
                                } else {
                                    i161++;
                                    arrayList3 = arrayList9;
                                }
                            }
                            if (i35 != iMin) {
                                break;
                            }
                            i35++;
                            ivVar = ivVar;
                            i158 = i14;
                            arrayList8 = arrayList2;
                            obj5 = obj5;
                        }
                    } else {
                        arrayList2 = arrayList8;
                    }
                    ArrayList arrayList10 = arrayList3;
                    ArrayList arrayList11 = arrayList10 == null ? new ArrayList() : arrayList10;
                    int size5 = list.size();
                    int i162 = 0;
                    while (true) {
                        if (i162 >= size5) {
                            obj3 = null;
                            break;
                        }
                        obj3 = list.get(i162);
                        int i163 = size5;
                        if (((ap7) obj3).a == i35) {
                            break;
                        }
                        i162++;
                        size5 = i163;
                    }
                    ap7 ap7Var11 = (ap7) obj3;
                    int i164 = ap7Var11 != null ? ap7Var11.e : 0;
                    ap7 ap7VarA6 = uo7Var.a0(i35, vo7Var2.a(po7Var9, i35, i164));
                    arrayList11.add(ap7VarA6);
                    int[] iArr32 = (int[]) j27Var4.t;
                    ArrayList arrayList12 = arrayList11;
                    ap7VarA6.o(iN5, iArr32.length > i164 ? iArr32[i164] : 0, iMin2);
                    iN5 = ap7VarA6.n() + iN5;
                    arrayList3 = arrayList12;
                    if (i35 != iMin) {
                        break;
                        break;
                    }
                    i35++;
                    ivVar = ivVar;
                    i158 = i14;
                    arrayList8 = arrayList2;
                    obj5 = obj5;
                }
                i15 = iN5;
                obj = obj5;
            }
            iArr5 = z2aVar.a;
            i16 = z2aVar.b;
            i17 = 0;
            while (i17 < i16) {
                i30 = iArr5[i17];
                if (i30 >= i4) {
                    iArr7 = iArr17;
                    iArr5 = iArr5;
                    i4 = i4;
                } else if (arrayList3 != null) {
                    size2 = arrayList3.size();
                    i34 = 0;
                    while (true) {
                        if (i34 < size2) {
                            i31 = ivVar.i(i30);
                            if (i31 != -2 || i31 == -1) {
                                iArr7 = iArr17;
                                length = iArr7.length;
                                i32 = 0;
                                while (true) {
                                    if (i32 >= length) {
                                        i33 = 0;
                                    } else if (iArr7[i32] < i30) {
                                        i32++;
                                    } else {
                                        iArr5 = iArr5;
                                        i4 = i4;
                                    }
                                }
                            } else if (iArr17[i31] < i30) {
                                iArr7 = iArr17;
                                i33 = 0;
                            }
                            long jA7 = vo7Var2.a(po7Var9, i30, i33);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            ArrayList arrayList13 = arrayList;
                            ap7 ap7VarA7 = uo7Var.a0(i30, jA7);
                            ap7VarA7.o(i15, i33, iMin2);
                            int iN6 = ap7VarA7.n() + i15;
                            arrayList13.add(ap7VarA7);
                            i15 = iN6;
                            arrayList = arrayList13;
                        } else if (((ap7) arrayList3.get(i34)).a != i30) {
                            i34++;
                        }
                        iArr7 = iArr17;
                        iArr5 = iArr5;
                        i4 = i4;
                    }
                } else {
                    i31 = ivVar.i(i30);
                    if (i31 != -2) {
                        iArr7 = iArr17;
                        length = iArr7.length;
                        i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i33 = 0;
                                long jA8 = vo7Var2.a(po7Var9, i30, i33);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                ArrayList arrayList14 = arrayList;
                                ap7 ap7VarA8 = uo7Var.a0(i30, jA8);
                                ap7VarA8.o(i15, i33, iMin2);
                                int iN7 = ap7VarA8.n() + i15;
                                arrayList14.add(ap7VarA8);
                                i15 = iN7;
                                arrayList = arrayList14;
                            } else if (iArr7[i32] < i30) {
                                i32++;
                            } else {
                                iArr5 = iArr5;
                                i4 = i4;
                            }
                        }
                    } else {
                        iArr7 = iArr17;
                        length = iArr7.length;
                        i32 = 0;
                        while (true) {
                            if (i32 >= length) {
                                i33 = 0;
                                long jA9 = vo7Var2.a(po7Var9, i30, i33);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                ArrayList arrayList15 = arrayList;
                                ap7 ap7VarA9 = uo7Var.a0(i30, jA9);
                                ap7VarA9.o(i15, i33, iMin2);
                                int iN8 = ap7VarA9.n() + i15;
                                arrayList15.add(ap7VarA9);
                                i15 = iN8;
                                arrayList = arrayList15;
                            } else if (iArr7[i32] < i30) {
                                i32++;
                            } else {
                                iArr5 = iArr5;
                                i4 = i4;
                            }
                        }
                    }
                }
                i17++;
                iArr5 = iArr5;
                i4 = i4;
                iArr17 = iArr7;
            }
            iArr6 = iArr17;
            i18 = i4;
            if (arrayList == null) {
                obj2 = mp4Var;
            } else {
                obj2 = arrayList;
            }
            arrayList4 = new ArrayList();
            arrayList4.addAll(obj);
            ArrayList arrayList16 = arrayList2;
            arrayList4.addAll(arrayList16);
            if (arrayList3 != null) {
                arrayList4.addAll(arrayList3);
            }
            arrayList4.addAll(obj2);
            fp7Var5.r.d((int) f5, iG, iG2, arrayList4, uo7Var.u.c, vo7Var2.r, vo7Var2.f, xdgVar.u0(), vo7Var2.t, vo7Var2.n, ze0.a1(iArr27), ze0.Y0(iArr30) + i134, vo7Var2.m, vo7Var2.p, true);
            i19 = iG;
            i20 = iG2;
            if (xdgVar.u0()) {
                i21 = i19;
                i22 = i20;
            } else {
                jB = fp7Var5.r.b();
                if (a57.b(jB, 0L)) {
                    i21 = i19;
                    i22 = i20;
                } else {
                    if (z5) {
                        i27 = i20;
                    } else {
                        i27 = i19;
                    }
                    iG3 = h63.g(Math.max(i19, (int) (jB >> 32)), j5);
                    iF2 = h63.f(Math.max(i20, (int) (jB & 4294967295L)), j5);
                    if (z5) {
                        i28 = iF2;
                    } else {
                        i28 = iG3;
                    }
                    if (i28 != i27) {
                        size = arrayList4.size();
                        for (i29 = 0; i29 < size; i29++) {
                            ap7 ap7Var12 = (ap7) arrayList4.get(i29);
                            ap7Var12.r = i28;
                            ap7Var12.t = ap7Var12.h + i28;
                        }
                    }
                    i21 = iG3;
                    i22 = iF2;
                }
            }
            i23 = length8;
            i24 = 0;
            while (true) {
                if (i24 >= i23) {
                    for (int i165 : iArr6) {
                        if (i165 < i18 - 1) {
                            z4 = false;
                            vo7 vo7Var3 = vo7Var2;
                            om7 om7Var4 = om7Var2;
                            return new yo7(iArr26, iArr27, f5, om7Var4.a0(i21, i22, np4Var, new wo7(vo7Var3, arrayList4, vo7Var2.i, om7Var4, (byte) 0)), f3, z4, vo7Var3.f, z9, vo7Var3.d, oo7Var.v, om7Var4, vo7Var3.q, i18, arrayList16, (((long) i21) << 32) | (((long) i22) & 4294967295L), i14, i157, vo7Var3.j, vo7Var3.k, vo7Var3.l, vo7Var3.m);
                        }
                    }
                    break;
                }
                i26 = i156;
                if (iArr30[i24] <= i26) {
                    break;
                }
                i24++;
                i156 = i26;
            }
            z4 = true;
            vo7 vo7Var4 = vo7Var2;
            om7 om7Var5 = om7Var2;
            return new yo7(iArr26, iArr27, f5, om7Var5.a0(i21, i22, np4Var, new wo7(vo7Var4, arrayList4, vo7Var2.i, om7Var5, (byte) 0)), f3, z4, vo7Var4.f, z9, vo7Var4.d, oo7Var.v, om7Var5, vo7Var4.q, i18, arrayList16, (((long) i21) << 32) | (((long) i22) & 4294967295L), i14, i157, vo7Var4.j, vo7Var4.k, vo7Var4.l, vo7Var4.m);
        }
        i13 = i159;
        obj = obj4;
        i14 = i158;
        arrayList2 = arrayList8;
        ivVar = ivVar;
        i15 = i13;
        arrayList3 = null;
        iArr5 = z2aVar.a;
        i16 = z2aVar.b;
        i17 = 0;
        while (i17 < i16) {
            i30 = iArr5[i17];
            if (i30 >= i4) {
                iArr7 = iArr17;
                iArr5 = iArr5;
                i4 = i4;
            } else if (arrayList3 != null) {
                size2 = arrayList3.size();
                i34 = 0;
                while (true) {
                    if (i34 < size2) {
                        i31 = ivVar.i(i30);
                        if (i31 != -2) {
                            iArr7 = iArr17;
                            length = iArr7.length;
                            i32 = 0;
                            while (true) {
                                if (i32 >= length) {
                                    i33 = 0;
                                    long jA10 = vo7Var2.a(po7Var9, i30, i33);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    ArrayList arrayList17 = arrayList;
                                    ap7 ap7VarA10 = uo7Var.a0(i30, jA10);
                                    ap7VarA10.o(i15, i33, iMin2);
                                    int iN9 = ap7VarA10.n() + i15;
                                    arrayList17.add(ap7VarA10);
                                    i15 = iN9;
                                    arrayList = arrayList17;
                                } else if (iArr7[i32] < i30) {
                                    i32++;
                                } else {
                                    iArr5 = iArr5;
                                    i4 = i4;
                                }
                            }
                        } else {
                            iArr7 = iArr17;
                            length = iArr7.length;
                            i32 = 0;
                            while (true) {
                                if (i32 >= length) {
                                    i33 = 0;
                                    long jA11 = vo7Var2.a(po7Var9, i30, i33);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    ArrayList arrayList18 = arrayList;
                                    ap7 ap7VarA11 = uo7Var.a0(i30, jA11);
                                    ap7VarA11.o(i15, i33, iMin2);
                                    int iN10 = ap7VarA11.n() + i15;
                                    arrayList18.add(ap7VarA11);
                                    i15 = iN10;
                                    arrayList = arrayList18;
                                } else if (iArr7[i32] < i30) {
                                    i32++;
                                } else {
                                    iArr5 = iArr5;
                                    i4 = i4;
                                }
                            }
                        }
                    } else if (((ap7) arrayList3.get(i34)).a != i30) {
                        i34++;
                    }
                    iArr7 = iArr17;
                    iArr5 = iArr5;
                    i4 = i4;
                }
            } else {
                i31 = ivVar.i(i30);
                if (i31 != -2) {
                    iArr7 = iArr17;
                    length = iArr7.length;
                    i32 = 0;
                    while (true) {
                        if (i32 >= length) {
                            i33 = 0;
                            long jA12 = vo7Var2.a(po7Var9, i30, i33);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            ArrayList arrayList19 = arrayList;
                            ap7 ap7VarA12 = uo7Var.a0(i30, jA12);
                            ap7VarA12.o(i15, i33, iMin2);
                            int iN11 = ap7VarA12.n() + i15;
                            arrayList19.add(ap7VarA12);
                            i15 = iN11;
                            arrayList = arrayList19;
                        } else if (iArr7[i32] < i30) {
                            i32++;
                        } else {
                            iArr5 = iArr5;
                            i4 = i4;
                        }
                    }
                } else {
                    iArr7 = iArr17;
                    length = iArr7.length;
                    i32 = 0;
                    while (true) {
                        if (i32 >= length) {
                            i33 = 0;
                            long jA13 = vo7Var2.a(po7Var9, i30, i33);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            ArrayList arrayList110 = arrayList;
                            ap7 ap7VarA13 = uo7Var.a0(i30, jA13);
                            ap7VarA13.o(i15, i33, iMin2);
                            int iN12 = ap7VarA13.n() + i15;
                            arrayList110.add(ap7VarA13);
                            i15 = iN12;
                            arrayList = arrayList110;
                        } else if (iArr7[i32] < i30) {
                            i32++;
                        } else {
                            iArr5 = iArr5;
                            i4 = i4;
                        }
                    }
                }
            }
            i17++;
            iArr5 = iArr5;
            i4 = i4;
            iArr17 = iArr7;
        }
        iArr6 = iArr17;
        i18 = i4;
        if (arrayList == null) {
            obj2 = mp4Var;
        } else {
            obj2 = arrayList;
        }
        arrayList4 = new ArrayList();
        arrayList4.addAll(obj);
        ArrayList arrayList111 = arrayList2;
        arrayList4.addAll(arrayList111);
        if (arrayList3 != null) {
            arrayList4.addAll(arrayList3);
        }
        arrayList4.addAll(obj2);
        fp7Var5.r.d((int) f5, iG, iG2, arrayList4, uo7Var.u.c, vo7Var2.r, vo7Var2.f, xdgVar.u0(), vo7Var2.t, vo7Var2.n, ze0.a1(iArr27), ze0.Y0(iArr30) + i134, vo7Var2.m, vo7Var2.p, true);
        i19 = iG;
        i20 = iG2;
        if (xdgVar.u0()) {
            jB = fp7Var5.r.b();
            if (a57.b(jB, 0L)) {
                if (z5) {
                    i27 = i20;
                } else {
                    i27 = i19;
                }
                iG3 = h63.g(Math.max(i19, (int) (jB >> 32)), j5);
                iF2 = h63.f(Math.max(i20, (int) (jB & 4294967295L)), j5);
                if (z5) {
                    i28 = iF2;
                } else {
                    i28 = iG3;
                }
                if (i28 != i27) {
                    size = arrayList4.size();
                    while (i29 < size) {
                        ap7 ap7Var13 = (ap7) arrayList4.get(i29);
                        ap7Var13.r = i28;
                        ap7Var13.t = ap7Var13.h + i28;
                    }
                }
                i21 = iG3;
                i22 = iF2;
            } else {
                i21 = i19;
                i22 = i20;
            }
        } else {
            i21 = i19;
            i22 = i20;
        }
        i23 = length8;
        i24 = 0;
        while (true) {
            if (i24 >= i23) {
                while (i25 < r0) {
                    if (i165 < i18 - 1) {
                        z4 = false;
                        vo7 vo7Var5 = vo7Var2;
                        om7 om7Var6 = om7Var2;
                        return new yo7(iArr26, iArr27, f5, om7Var6.a0(i21, i22, np4Var, new wo7(vo7Var5, arrayList4, vo7Var2.i, om7Var6, (byte) 0)), f3, z4, vo7Var5.f, z9, vo7Var5.d, oo7Var.v, om7Var6, vo7Var5.q, i18, arrayList111, (((long) i21) << 32) | (((long) i22) & 4294967295L), i14, i157, vo7Var5.j, vo7Var5.k, vo7Var5.l, vo7Var5.m);
                    }
                }
                break;
                break;
            }
            i26 = i156;
            if (iArr30[i24] <= i26) {
                break;
                break;
            }
            i24++;
            i156 = i26;
        }
        z4 = true;
        vo7 vo7Var6 = vo7Var2;
        om7 om7Var7 = om7Var2;
        return new yo7(iArr26, iArr27, f5, om7Var7.a0(i21, i22, np4Var, new wo7(vo7Var6, arrayList4, vo7Var2.i, om7Var7, (byte) 0)), f3, z4, vo7Var6.f, z9, vo7Var6.d, oo7Var.v, om7Var7, vo7Var6.q, i18, arrayList111, (((long) i21) << 32) | (((long) i22) & 4294967295L), i14, i157, vo7Var6.j, vo7Var6.k, vo7Var6.l, vo7Var6.m);
    }

    public static final boolean M(int[] iArr, vo7 vo7Var, int[] iArr2, int i) {
        iv ivVar = vo7Var.s;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (ivVar.f(iArr[i2], i2) == -1 && iArr2[i2] != iArr2[i]) {
                return true;
            }
        }
        int length2 = iArr.length;
        for (int i3 = 0; i3 < length2; i3++) {
            if (ivVar.f(iArr[i3], i3) != -1 && iArr2[i3] >= iArr2[i]) {
                return true;
            }
        }
        int i4 = ivVar.i(0);
        return (i4 == 0 || i4 == -1 || i4 == -2) ? false : true;
    }

    public static final void N(int[] iArr, int i) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = iArr[i2] + i;
        }
    }

    public static final h3b O(int i, int i2, uu5 uu5Var) {
        TypedValue typedValue;
        boolean z;
        Context context = (Context) uu5Var.k(st.b);
        Resources resources = (Resources) uu5Var.k(st.c);
        fbd fbdVar = (fbd) uu5Var.k(st.e);
        synchronized (fbdVar) {
            typedValue = (TypedValue) fbdVar.a.b(i);
            z = true;
            if (typedValue == null) {
                typedValue = new TypedValue();
                resources.getValue(i, typedValue, true);
                fbdVar.a.g(i, typedValue);
            }
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && xcg.O0(charSequence, ".xml")) {
            uu5Var.i0(-1771798434);
            Resources.Theme theme = context.getTheme();
            int i3 = typedValue.changingConfigurations;
            mw6 mw6Var = (mw6) uu5Var.k(st.d);
            lw6 lw6Var = new lw6(theme, i);
            WeakReference weakReference = (WeakReference) mw6Var.a.get(lw6Var);
            kw6 kw6VarP = weakReference != null ? (kw6) weakReference.get() : null;
            if (kw6VarP == null) {
                XmlResourceParser xml = resources.getXml(i);
                for (int next = xml.next(); next != 2; next = xml.next()) {
                    if (next == 1) {
                        throw new XmlPullParserException("No start tag found");
                    }
                }
                if (!e77.i(xml.getName(), "vector")) {
                    ds.i("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
                    return null;
                }
                kw6VarP = bf3.P(theme, resources, xml, i3);
                mw6Var.a.put(lw6Var, new WeakReference(kw6VarP));
            }
            axi axiVarM = i53.M(kw6VarP.a, uu5Var);
            uu5Var.r(false);
            return axiVarM;
        }
        uu5Var.i0(-1771643000);
        Object theme2 = context.getTheme();
        boolean zG = uu5Var.g(charSequence);
        if ((((i2 & 14) ^ 6) <= 4 || !uu5Var.e(i)) && (i2 & 6) != 4) {
            z = false;
        }
        boolean zG2 = zG | z | uu5Var.g(theme2);
        Object objT = uu5Var.T();
        if (zG2 || objT == a13.a) {
            try {
                Drawable drawable = resources.getDrawable(i, null);
                drawable.getClass();
                objT = new hv(((BitmapDrawable) drawable).getBitmap());
                uu5Var.t0(objT);
            } catch (Exception e2) {
                throw new at3("Error attempting to load resource: " + ((Object) charSequence), e2, (byte) 4);
            }
        }
        rt6 rt6Var = (rt6) objT;
        vi1 vi1Var = new vi1(rt6Var, (((long) ((hv) rt6Var).a.getWidth()) << 32) | (((long) ((hv) rt6Var).a.getHeight()) & 4294967295L));
        uu5Var.r(false);
        return vi1Var;
    }

    public static void P(i1 i1Var, long j) {
        LockSupport.parkNanos(i1Var, Math.min(j, 2147483647999999999L));
    }

    public static final a2b Q(u2b u2bVar, int i, uu5 uu5Var, int i2) {
        boolean z = ((((i2 & 14) ^ 6) > 4 && uu5Var.g(u2bVar)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && uu5Var.e(i)) || (i2 & 48) == 32);
        Object objT = uu5Var.T();
        if (z || objT == a13.a) {
            objT = new a2b(u2bVar, i);
            uu5Var.t0(objT);
        }
        return (a2b) objT;
    }

    public static void R(py pyVar, pd8 pd8Var) {
        LocaleList textLocales = pyVar.getTextLocales();
        if (textLocales.size() == pd8Var.t) {
            int size = textLocales.size();
            for (int i = 0; i < size; i++) {
                if (e77.i(textLocales.get(i), pd8Var.b(i).a)) {
                }
            }
            return;
        }
        int i2 = pd8Var.t;
        Locale[] localeArr = new Locale[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            localeArr[i3] = pd8Var.b(i3).a;
        }
        pyVar.setTextLocales(new LocaleList(localeArr));
    }

    public static final String S(String str) {
        str.getClass();
        String string = xcg.y1(str).toString();
        Pattern patternCompile = Pattern.compile("^[\\p{L}\\p{N}]+(-[\\p{L}\\p{N}]+)+$");
        patternCompile.getClass();
        string.getClass();
        if (!patternCompile.matcher(string).matches()) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        String strReplace = string.replace('-', ' ');
        strReplace.getClass();
        return strReplace;
    }

    public static final String T(yd9 yd9Var, uu5 uu5Var) {
        int i;
        int i2;
        yd9Var.getClass();
        if (yd9Var.equals(td9.a)) {
            i = R.string.error_no_internet;
            i2 = -2057644529;
        } else if (yd9Var.equals(wd9.a)) {
            i = R.string.error_request_timeout;
            i2 = -2057642317;
        } else {
            if (!yd9Var.equals(ud9.a)) {
                if (!(yd9Var instanceof vd9)) {
                    if (!(yd9Var instanceof xd9)) {
                        throw q8k.g(-2057645786, uu5Var, false);
                    }
                    uu5Var.i0(637840779);
                    String strD0 = ((xd9) yd9Var).a;
                    if (strD0.length() == 0) {
                        strD0 = ual.d0(R.string.error_unknown, uu5Var);
                    }
                    uu5Var.r(false);
                    return strD0;
                }
                uu5Var.i0(637744834);
                vd9 vd9Var = (vd9) yd9Var;
                String strE0 = vd9Var.b;
                if (strE0 == null) {
                    uu5Var.i0(-2057637227);
                    strE0 = ual.e0(R.string.error_server_code, new Object[]{Integer.valueOf(vd9Var.a)}, uu5Var);
                } else {
                    uu5Var.i0(-2057637568);
                }
                uu5Var.r(false);
                uu5Var.r(false);
                return strE0;
            }
            i = R.string.error_not_found;
            i2 = -2057639955;
        }
        return cg5.l(uu5Var, i2, i, uu5Var, false);
    }

    public static final mui U(ws8 ws8Var) {
        String str;
        String strW;
        String strW2;
        String strW3;
        ws8Var.getClass();
        ts8 ts8Var = ws8Var.f;
        if (ts8Var != null) {
            Integer num = ts8Var.h;
            Integer num2 = ts8Var.g;
            Integer num3 = ts8Var.a;
            if (num3 != null) {
                int iIntValue = num3.intValue();
                String str2 = ts8Var.b;
                if (str2 != null && ((str = ws8Var.c) != null || (str = ws8Var.d) != null)) {
                    String str3 = str;
                    String str4 = ts8Var.d;
                    List listN = (str4 == null || (strW3 = W(str4, null)) == null) ? null : bn1.N(strW3);
                    String str5 = ts8Var.e;
                    bzh bzhVar = new bzh(124, (str5 == null || (strW2 = W(str5, "https://image.tmdb.org/t/p/w780")) == null) ? null : bn1.N(strW2), listN, null);
                    yyh yyhVar = new yyh(iIntValue, 112, num3, ts8Var.m, ts8Var.l);
                    String str6 = ws8Var.a;
                    if (str6 == null) {
                        str6 = "mdblist-" + iIntValue + "-" + num2 + "-" + num + "-" + str3;
                    }
                    Long lI0 = edg.I0(10, xcg.q1(':', str6, ""));
                    long jLongValue = lI0 != null ? (lI0.longValue() << 1) + (edg.E0(str6, "t:", false) ? 1L : 0L) : (-1) - (((long) str6.hashCode()) & 2147483647L);
                    String str7 = ws8Var.b;
                    if (e77.i(str7, "movie")) {
                        return new mui(jLongValue, str3, "watch", "movie", new l1i(str2, ts8Var.c, yyhVar, null, null, null, null, bzhVar, null, 133169144), null, null, str6, 96);
                    }
                    String str8 = str6;
                    if (e77.i(str7, "episode") && num2 != null) {
                        int iIntValue2 = num2.intValue();
                        if (num != null) {
                            int iIntValue3 = num.intValue();
                            hai haiVar = new hai(str2, ts8Var.c, yyhVar, null, null, null, null, bzhVar, null, null, 267386872);
                            String str9 = ts8Var.i;
                            fxh fxhVar = new fxh(7, null, ts8Var.j);
                            String str10 = ts8Var.k;
                            return new mui(jLongValue, str3, "watch", "episode", null, new ixh(iIntValue2, iIntValue3, str9, fxhVar, new bzh(63, null, null, (str10 == null || (strW = W(str10, "https://image.tmdb.org/t/p/w300")) == null) ? null : bn1.N(strW))), haiVar, str8, 16);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static final snc V(pz7 pz7Var, jsh jshVar) {
        d3j d3jVar;
        String str = pz7Var.a;
        wh9 wh9Var = pz7Var.b;
        String str2 = pz7Var.d;
        Integer num = pz7Var.e;
        Double d2 = pz7Var.i;
        String str3 = pz7Var.h;
        String str4 = pz7Var.f;
        Integer num2 = pz7Var.p;
        String str5 = pz7Var.o;
        String str6 = pz7Var.q;
        Integer num3 = pz7Var.r;
        Integer num4 = pz7Var.s;
        Integer num5 = pz7Var.t;
        String str7 = pz7Var.u;
        Integer num6 = pz7Var.v;
        String str8 = pz7Var.w;
        int iOrdinal = jshVar.ordinal();
        if (iOrdinal != 1) {
            d3jVar = iOrdinal != 3 ? d3j.q : d3j.u;
        } else {
            d3jVar = d3j.t;
        }
        return new snc(str, wh9Var, str2, null, num, d2, null, null, mp4.q, str3, str4, null, null, null, null, false, num2, str5, str6, num3, num4, num5, str7, num6, str8, jshVar, null, d3jVar, pz7Var.j, false, null, false, null, false, false, null, false, false, false, -1644134392, -266, 63);
    }

    public static final String W(String str, String str2) {
        if (!edg.E0(str, "http", false)) {
            if (str2 == null) {
                return null;
            }
            str = str2.concat(str);
        }
        return xcg.f1(xcg.f1(str, "https://"), "http://");
    }

    public static final void a(final List list, final float f, final boolean z, final Map map, uu5 uu5Var, final int i) {
        List list2;
        f0d f0dVarW;
        ut5 ut5Var;
        do7 do7Var;
        uu5Var.k0(-915847986);
        int i2 = i | (uu5Var.g(list) ? 4 : 2) | (uu5Var.g(map) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            if (list.isEmpty()) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5(list, f, z, map, i, b2) { // from class: hpa
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ List t;
                    public final /* synthetic */ float u;
                    public final /* synthetic */ boolean v;
                    public final /* synthetic */ Map w;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(433);
                                ck7.a(this.t, this.u, this.v, this.w, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(433);
                                ck7.a(this.t, this.u, this.v, this.w, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                list2 = list;
                ArrayList arrayList = new ArrayList(100);
                for (int i3 = 0; i3 < 100; i3++) {
                    arrayList.add((String) list2.get(i3 % list2.size()));
                }
                do7 do7VarA = fo7.a(z ? arrayList.size() / 2 : 0, 2, uu5Var);
                ns7 ns7Var = (ns7) uu5Var.k(ua8.a);
                boolean zI = uu5Var.i(ns7Var) | uu5Var.g(do7VarA);
                Object objT = uu5Var.T();
                Object obj = a13.a;
                if (zI || objT == obj) {
                    do7Var = do7VarA;
                    Object y34Var = new y34(ns7Var, z, f, do7Var, (ja3) null);
                    uu5Var.t0(y34Var);
                    objT = y34Var;
                } else {
                    do7Var = do7VarA;
                }
                jn4.h((ut5) objT, uu5Var, ns7Var);
                s1b s1bVar = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                ee0 ee0Var = new ee0(4.0f, true, new ds());
                boolean zI2 = uu5Var.i(arrayList) | ((i2 & 7168) == 2048);
                Object objT2 = uu5Var.T();
                if (zI2 || objT2 == obj) {
                    objT2 = new fu6((Object) arrayList, (Object) map, (byte) 27);
                    uu5Var.t0(objT2);
                }
                gk7.d(null, do7Var, s1bVar, ee0Var, null, null, false, null, null, (gt5) objT2, uu5Var, 12607872, 0, 873);
            }
            f0dVarW.d = ut5Var;
        }
        list2 = list;
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            final List list3 = list2;
            ut5Var = new ut5(list3, f, z, map, i, b3) { // from class: hpa
                public final /* synthetic */ byte q;
                public final /* synthetic */ List t;
                public final /* synthetic */ float u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ Map w;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iK = nal.K(433);
                            ck7.a(this.t, this.u, this.v, this.w, (uu5) obj2, iK);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iK2 = nal.K(433);
                            ck7.a(this.t, this.u, this.v, this.w, (uu5) obj2, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void b(vx5 vx5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5Var.k0(1060451148);
        if ((((uu5Var.g(vx5Var) ? 4 : 2) | i | 16 | (uu5Var.i(gt5Var) ? 256 : 128)) & 147) == 146 && uu5Var.G()) {
            uu5Var.b0();
        } else {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = qn7.z;
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) ((fu5) objT);
            tm tmVar = new tm(0, 1);
            ArrayList arrayList = new ArrayList();
            gt5Var.j(new tn7(arrayList));
            cz2 cz2Var = new cz2(-1119459778, true, new kj4((Object) arrayList, (Object) tmVar, (byte) 12));
            uu5Var.j0(-683746039);
            uu5Var.j0(-548224868);
            if (!(uu5Var.a instanceof cd0)) {
                ayc.K();
                throw null;
            }
            uu5Var.g0();
            if (uu5Var.T) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(new qj3((byte) 25), uu5Var, vx5Var);
            tl8.P(new qj3((byte) 26), uu5Var, new qm(0));
            cz2Var.p(uu5Var, 0);
            lra.x(uu5Var, true, false, false);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kj4(vx5Var, gt5Var, i, (byte) 11);
        }
    }

    public static final void c(long j, tm tmVar, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(1266032519);
        if ((((uu5Var.f(j) ? 4 : 2) | i | (uu5Var.g(tmVar) ? 32 : 16)) & 147) == 146 && uu5Var.G()) {
            uu5Var.b0();
        } else {
            uu5Var.f0(1181514974, Long.valueOf(j));
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = rn7.z;
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) ((fu5) objT);
            uu5Var.j0(-683746039);
            uu5Var.j0(-548224868);
            if (!(uu5Var.a instanceof cd0)) {
                ayc.K();
                throw null;
            }
            uu5Var.g0();
            if (uu5Var.T) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(new qj3((byte) 27), uu5Var, Long.valueOf(j));
            tl8.P(new qj3((byte) 28), uu5Var, tmVar);
            cz2Var.p(uu5Var, 6);
            uu5Var.r(true);
            uu5Var.r(false);
            uu5Var.r(false);
            uu5Var.r(false);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d11(j, tmVar, cz2Var, i);
        }
    }

    public static final void d(final List list, final gt5 gt5Var, final gt5 gt5Var2, final s1b s1bVar, sr9 sr9Var, final do7 do7Var, uu5 uu5Var, final int i) {
        final sr9 sr9Var2;
        sr9 sr9Var3;
        list.getClass();
        gt5Var.getClass();
        gt5Var2.getClass();
        uu5Var.k0(-1699154851);
        int i2 = (uu5Var.g(list) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(gt5Var2) ? 256 : 128;
        }
        int i3 = i2 | (uu5Var.g(s1bVar) ? 2048 : 1024) | 24576 | (uu5Var.g(do7Var) ? 131072 : 65536);
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                sr9Var3 = pr9.q;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
            }
            uu5Var.s();
            Integer numValueOf = Integer.valueOf(R.string.movies);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof wr7) {
                    arrayList.add(obj);
                }
            }
            k3b k3bVar = new k3b(numValueOf, arrayList);
            Integer numValueOf2 = Integer.valueOf(R.string.shows);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof yr7) {
                    arrayList2.add(obj2);
                }
            }
            k3b k3bVar2 = new k3b(numValueOf2, arrayList2);
            Integer numValueOf3 = Integer.valueOf(R.string.your_lists);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list) {
                if (obj3 instanceof xr7) {
                    arrayList3.add(obj3);
                }
            }
            k3b k3bVar3 = new k3b(numValueOf3, arrayList3);
            Integer numValueOf4 = Integer.valueOf(R.string.search_liked_lists_section);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : list) {
                if (obj4 instanceof vr7) {
                    arrayList4.add(obj4);
                }
            }
            List listO = bn1.O(k3bVar, k3bVar2, k3bVar3, new k3b(numValueOf4, arrayList4));
            sr9 sr9VarD = ttf.d(sr9Var3, 1.0f);
            boolean zI = uu5Var.i(listO) | ((i3 & 112) == 32) | ((i3 & 896) == 256);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new k12(listO, gt5Var, gt5Var2, (byte) 1);
                uu5Var.t0(objT);
            }
            gk7.b(sr9VarD, do7Var, s1bVar, null, null, null, false, null, null, (gt5) objT, uu5Var, ((i3 >> 12) & 112) | ((i3 >> 3) & 896), 0, 1016);
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: jr7
                @Override // defpackage.ut5
                public final Object p(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    ck7.d(list, gt5Var, gt5Var2, s1bVar, sr9Var2, do7Var, (uu5) obj5, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void e(i38 i38Var, et5 et5Var, et5 et5Var2, String str, sr9 sr9Var, int i, String str2, uu5 uu5Var, int i2, int i3) {
        String str3;
        int i4;
        int i5;
        int i6;
        String str4;
        int i7;
        String str5;
        int i8;
        String strL;
        String str6;
        et5Var.getClass();
        uu5Var.k0(1780758886);
        int i9 = i2 | (uu5Var.g(i38Var) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128);
        int i10 = i3 & 8;
        if (i10 != 0) {
            i4 = i9 | 3072;
            str3 = str;
        } else {
            str3 = str;
            i4 = i9 | (uu5Var.g(str3) ? 2048 : 1024);
        }
        int i11 = i4 | (uu5Var.g(sr9Var) ? 16384 : 8192);
        int i12 = i3 & 32;
        if (i12 != 0) {
            i6 = i11 | 196608;
            i5 = i;
        } else {
            i5 = i;
            i6 = i11 | (uu5Var.e(i5) ? 131072 : 65536);
        }
        int i13 = i3 & 64;
        if (i13 != 0) {
            i7 = i6 | 1572864;
            str4 = str2;
        } else {
            str4 = str2;
            i7 = i6 | (uu5Var.g(str4) ? 1048576 : 524288);
        }
        if (uu5Var.Y(i7 & 1, (599187 & i7) != 599186)) {
            String str7 = i10 != 0 ? null : str3;
            int i14 = i12 != 0 ? 0 : i5;
            if (i13 != 0) {
                str4 = null;
            }
            String str8 = i38Var.d;
            List list = i38Var.m;
            boolean zI = e77.i(i38Var.g, "private");
            String strH = ez1.H(i38Var.f, 0, uu5Var);
            String str9 = i38Var.e;
            String str10 = i38Var.l;
            if (e77.i(str10, "dynamic") || e77.i(str10, "external")) {
                strL = cg5.l(uu5Var, 1912324825, R.string.list_updates_automatically, uu5Var, false);
            } else {
                uu5Var.i0(-847417481);
                uu5Var.r(false);
                strL = null;
            }
            if (str4 == null) {
                uu5Var.i0(-847339237);
                uu5Var.r(false);
                str6 = null;
            } else {
                uu5Var.i0(-847339236);
                String strL2 = wj7.L(str4, uu5Var);
                uu5Var.r(false);
                str6 = strL2;
            }
            yg7.f(8 | (i7 & 112) | (i7 & 896) | ((i7 >> 3) & 7168), 0, et5Var, et5Var2, uu5Var, new qw7(str8, list, zI, str7, strH, str9, strL, i14, str6, i38Var.o ? i38Var.p : null, 4), sr9Var);
            str5 = str7;
            i8 = i14;
        } else {
            uu5Var.b0();
            str5 = str3;
            i8 = i5;
        }
        String str11 = str4;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t20(i38Var, et5Var, et5Var2, str5, sr9Var, i8, str11, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:105:0x021f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0229  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:64:0x012f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0140  */
    /* JADX WARN: Code duplicated, block: B:68:0x0144  */
    /* JADX WARN: Code duplicated, block: B:69:0x0157  */
    /* JADX WARN: Code duplicated, block: B:71:0x015b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0162  */
    /* JADX WARN: Code duplicated, block: B:74:0x0166  */
    /* JADX WARN: Code duplicated, block: B:75:0x016d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0171  */
    /* JADX WARN: Code duplicated, block: B:78:0x017c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0180  */
    /* JADX WARN: Code duplicated, block: B:81:0x018d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0191  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01eb  */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x00e8, please report this as an issue */
    public static final void f(ued uedVar, di0 di0Var, sr9 sr9Var, uu5 uu5Var, int i, int i2) {
        int i3;
        sr9 sr9Var2;
        int i4;
        boolean z;
        sr9 sr9Var3;
        f0d f0dVarW;
        sr9 sr9Var4;
        boolean z2;
        Object objT;
        iv ivVar;
        z30 z30Var;
        List listN;
        di0 di0Var2;
        boolean z3;
        Integer num;
        hoe hoeVar;
        int i5;
        boolean z4;
        Integer numValueOf;
        di0Var.getClass();
        uu5Var.k0(1311725673);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(uedVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.g(di0Var) ? 32 : 16;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var.g(sr9Var2) ? 256 : 128;
            }
            i4 = 1;
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i3 & 1, z)) {
                if (i6 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objT = uu5Var.T();
                if (z2 || objT == a13.a) {
                    ivVar = new iv((byte) 5);
                    z30Var = (z30) ivVar.b;
                    listN = bn1.N(new hi0(di0Var, false, null));
                    while (!listN.isEmpty()) {
                        hi0 hi0Var = (hi0) ql2.K0(listN);
                        di0Var2 = hi0Var.a;
                        z3 = hi0Var.b;
                        num = hi0Var.c;
                        di0Var2.getClass();
                        hoeVar = di0Var2.a;
                        listN = ql2.G0(listN, i4);
                        if (z3) {
                            i5 = i4;
                        } else {
                            z4 = hoeVar instanceof oh0;
                            if (z4) {
                                int iL = ivVar.l(wed.d);
                                String str = ((oh0) hoeVar).F;
                                str.getClass();
                                z30Var.d(str);
                                z30Var.g(iL);
                            } else {
                                if (hoeVar instanceof rh0) {
                                    numValueOf = Integer.valueOf(ivVar.l(xed.d));
                                } else if (hoeVar instanceof li0) {
                                    numValueOf = Integer.valueOf(ivVar.l(zed.d));
                                } else if (hoeVar instanceof xh0) {
                                    n17 n17Var = new n17(new rw7((byte) 29), new cz2(786218717, true, new ue2(hoeVar, (byte) 3)), 2);
                                    int i7 = ivVar.a;
                                    ivVar.a = i7 + 1;
                                    String strValueOf = String.valueOf(i7);
                                    ((LinkedHashMap) ivVar.c).put("inline:" + strValueOf, n17Var);
                                    z30 z30Var2 = (z30) ivVar.b;
                                    if ("�".length() <= 0) {
                                        m17.a("alternateText can't be an empty string.");
                                    }
                                    z30Var2.h("androidx.compose.foundation.text.inlineContent", strValueOf);
                                    z30Var2.d("�");
                                    z30Var2.f();
                                } else if (hoeVar instanceof ai0) {
                                    numValueOf = Integer.valueOf(ivVar.l(new yed(((ai0) hoeVar).F)));
                                } else if (hoeVar instanceof ki0) {
                                    z30Var.d(" ");
                                } else if (hoeVar instanceof th0) {
                                    z30Var.d("\n");
                                } else if (hoeVar instanceof mi0) {
                                    numValueOf = Integer.valueOf(ivVar.l(ved.d));
                                } else if (hoeVar instanceof ti0) {
                                    String str2 = ((ti0) hoeVar).F;
                                    str2.getClass();
                                    z30Var.d(str2);
                                } else if (hoeVar instanceof bi0) {
                                    numValueOf = Integer.valueOf(ivVar.l(new yed(((bi0) hoeVar).G)));
                                }
                                ArrayList arrayListF1 = ql2.f1(bn1.N(new hi0(di0Var2, true, numValueOf)), listN);
                                if (!(hoeVar instanceof ti0) || z4 || (hoeVar instanceof xh0) || (hoeVar instanceof ki0) || (hoeVar instanceof th0)) {
                                    i5 = 1;
                                } else {
                                    i5 = 1;
                                    Iterator it = c2i.l(di0Var2, true).iterator();
                                    while (it.hasNext()) {
                                        arrayListF1 = ql2.f1(bn1.N(new hi0((di0) it.next(), false, null)), arrayListF1);
                                    }
                                }
                                listN = arrayListF1;
                            }
                            numValueOf = null;
                            ArrayList arrayListF2 = ql2.f1(bn1.N(new hi0(di0Var2, true, numValueOf)), listN);
                            if (hoeVar instanceof ti0) {
                                i5 = 1;
                            } else {
                                i5 = 1;
                            }
                            listN = arrayListF2;
                        }
                        if (num != null) {
                            z30Var.g(num.intValue());
                        }
                        i4 = i5;
                    }
                    efd efdVar = new efd(z30Var.j(), jk8.c0((LinkedHashMap) ivVar.c));
                    uu5Var.t0(efdVar);
                    objT = efdVar;
                }
                h7e.D(uedVar, (efd) objT, sr9Var4, null, false, 0, 0, uu5Var, i3 & 910, 60);
                sr9Var3 = sr9Var4;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new st0((byte) 4, i, i2, (Object) uedVar, (Object) di0Var, (Object) sr9Var3);
            }
        }
        i3 |= 384;
        sr9Var2 = sr9Var;
        i4 = 1;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i3 & 1, z)) {
            if (i6 != 0) {
                sr9Var4 = pr9.q;
            } else {
                sr9Var4 = sr9Var2;
            }
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objT = uu5Var.T();
            if (z2) {
                ivVar = new iv((byte) 5);
                z30Var = (z30) ivVar.b;
                listN = bn1.N(new hi0(di0Var, false, null));
                while (!listN.isEmpty()) {
                    hi0 hi0Var2 = (hi0) ql2.K0(listN);
                    di0Var2 = hi0Var2.a;
                    z3 = hi0Var2.b;
                    num = hi0Var2.c;
                    di0Var2.getClass();
                    hoeVar = di0Var2.a;
                    listN = ql2.G0(listN, i4);
                    if (z3) {
                        z4 = hoeVar instanceof oh0;
                        if (z4) {
                            int iL2 = ivVar.l(wed.d);
                            String str3 = ((oh0) hoeVar).F;
                            str3.getClass();
                            z30Var.d(str3);
                            z30Var.g(iL2);
                        } else {
                            if (hoeVar instanceof rh0) {
                                numValueOf = Integer.valueOf(ivVar.l(xed.d));
                            } else if (hoeVar instanceof li0) {
                                numValueOf = Integer.valueOf(ivVar.l(zed.d));
                            } else if (hoeVar instanceof xh0) {
                                n17 n17Var2 = new n17(new rw7((byte) 29), new cz2(786218717, true, new ue2(hoeVar, (byte) 3)), 2);
                                int i8 = ivVar.a;
                                ivVar.a = i8 + 1;
                                String strValueOf2 = String.valueOf(i8);
                                ((LinkedHashMap) ivVar.c).put("inline:" + strValueOf2, n17Var2);
                                z30 z30Var3 = (z30) ivVar.b;
                                if ("�".length() <= 0) {
                                    m17.a("alternateText can't be an empty string.");
                                }
                                z30Var3.h("androidx.compose.foundation.text.inlineContent", strValueOf2);
                                z30Var3.d("�");
                                z30Var3.f();
                            } else if (hoeVar instanceof ai0) {
                                numValueOf = Integer.valueOf(ivVar.l(new yed(((ai0) hoeVar).F)));
                            } else if (hoeVar instanceof ki0) {
                                z30Var.d(" ");
                            } else if (hoeVar instanceof th0) {
                                z30Var.d("\n");
                            } else if (hoeVar instanceof mi0) {
                                numValueOf = Integer.valueOf(ivVar.l(ved.d));
                            } else if (hoeVar instanceof ti0) {
                                String str4 = ((ti0) hoeVar).F;
                                str4.getClass();
                                z30Var.d(str4);
                            } else if (hoeVar instanceof bi0) {
                                numValueOf = Integer.valueOf(ivVar.l(new yed(((bi0) hoeVar).G)));
                            }
                            ArrayList arrayListF3 = ql2.f1(bn1.N(new hi0(di0Var2, true, numValueOf)), listN);
                            if (hoeVar instanceof ti0) {
                                i5 = 1;
                            } else {
                                i5 = 1;
                            }
                            listN = arrayListF3;
                        }
                        numValueOf = null;
                        ArrayList arrayListF4 = ql2.f1(bn1.N(new hi0(di0Var2, true, numValueOf)), listN);
                        if (hoeVar instanceof ti0) {
                            i5 = 1;
                        } else {
                            i5 = 1;
                        }
                        listN = arrayListF4;
                    } else {
                        i5 = i4;
                    }
                    if (num != null) {
                        z30Var.g(num.intValue());
                    }
                    i4 = i5;
                }
                efd efdVar2 = new efd(z30Var.j(), jk8.c0((LinkedHashMap) ivVar.c));
                uu5Var.t0(efdVar2);
                objT = efdVar2;
            } else {
                ivVar = new iv((byte) 5);
                z30Var = (z30) ivVar.b;
                listN = bn1.N(new hi0(di0Var, false, null));
                while (!listN.isEmpty()) {
                    hi0 hi0Var3 = (hi0) ql2.K0(listN);
                    di0Var2 = hi0Var3.a;
                    z3 = hi0Var3.b;
                    num = hi0Var3.c;
                    di0Var2.getClass();
                    hoeVar = di0Var2.a;
                    listN = ql2.G0(listN, i4);
                    if (z3) {
                        z4 = hoeVar instanceof oh0;
                        if (z4) {
                            int iL3 = ivVar.l(wed.d);
                            String str5 = ((oh0) hoeVar).F;
                            str5.getClass();
                            z30Var.d(str5);
                            z30Var.g(iL3);
                        } else {
                            if (hoeVar instanceof rh0) {
                                numValueOf = Integer.valueOf(ivVar.l(xed.d));
                            } else if (hoeVar instanceof li0) {
                                numValueOf = Integer.valueOf(ivVar.l(zed.d));
                            } else if (hoeVar instanceof xh0) {
                                n17 n17Var3 = new n17(new rw7((byte) 29), new cz2(786218717, true, new ue2(hoeVar, (byte) 3)), 2);
                                int i9 = ivVar.a;
                                ivVar.a = i9 + 1;
                                String strValueOf3 = String.valueOf(i9);
                                ((LinkedHashMap) ivVar.c).put("inline:" + strValueOf3, n17Var3);
                                z30 z30Var4 = (z30) ivVar.b;
                                if ("�".length() <= 0) {
                                    m17.a("alternateText can't be an empty string.");
                                }
                                z30Var4.h("androidx.compose.foundation.text.inlineContent", strValueOf3);
                                z30Var4.d("�");
                                z30Var4.f();
                            } else if (hoeVar instanceof ai0) {
                                numValueOf = Integer.valueOf(ivVar.l(new yed(((ai0) hoeVar).F)));
                            } else if (hoeVar instanceof ki0) {
                                z30Var.d(" ");
                            } else if (hoeVar instanceof th0) {
                                z30Var.d("\n");
                            } else if (hoeVar instanceof mi0) {
                                numValueOf = Integer.valueOf(ivVar.l(ved.d));
                            } else if (hoeVar instanceof ti0) {
                                String str6 = ((ti0) hoeVar).F;
                                str6.getClass();
                                z30Var.d(str6);
                            } else if (hoeVar instanceof bi0) {
                                numValueOf = Integer.valueOf(ivVar.l(new yed(((bi0) hoeVar).G)));
                            }
                            ArrayList arrayListF5 = ql2.f1(bn1.N(new hi0(di0Var2, true, numValueOf)), listN);
                            if (hoeVar instanceof ti0) {
                                i5 = 1;
                            } else {
                                i5 = 1;
                            }
                            listN = arrayListF5;
                        }
                        numValueOf = null;
                        ArrayList arrayListF6 = ql2.f1(bn1.N(new hi0(di0Var2, true, numValueOf)), listN);
                        if (hoeVar instanceof ti0) {
                            i5 = 1;
                        } else {
                            i5 = 1;
                        }
                        listN = arrayListF6;
                    } else {
                        i5 = i4;
                    }
                    if (num != null) {
                        z30Var.g(num.intValue());
                    }
                    i4 = i5;
                }
                efd efdVar3 = new efd(z30Var.j(), jk8.c0((LinkedHashMap) ivVar.c));
                uu5Var.t0(efdVar3);
                objT = efdVar3;
            }
            h7e.D(uedVar, (efd) objT, sr9Var4, null, false, 0, 0, uu5Var, i3 & 910, 60);
            sr9Var3 = sr9Var4;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new st0((byte) 4, i, i2, (Object) uedVar, (Object) di0Var, (Object) sr9Var3);
        }
    }

    public static final void g(int i, uu5 uu5Var, String str) {
        uu5Var.k0(-465783871);
        int i2 = (uu5Var.g(str) ? 32 : 16) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            yn1 yn1Var = yn1.a;
            pr9 pr9Var = pr9.q;
            qgl.a(str, null, yn1Var.b(pr9Var), s73.a, uu5Var, ((i2 >> 3) & 14) | 1572912, 1976);
            tn1.a(0, uu5Var, v76.v(yn1Var.b(pr9Var), new fv7(bn1.O(new wl2(wl2.c(0.5f, -72057594037927936L)), new wl2(wl2.c(0.7f, -72057594037927936L))), null, 0L, 2139095040L), null, 6));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yk(str, i, (byte) 29);
        }
    }

    public static final void h(final di9 di9Var, final v30 v30Var, final et5 et5Var, sr9 sr9Var, final boolean z, uu5 uu5Var, final int i) {
        v30 v30Var2;
        di9 di9Var2;
        sr9 sr9Var2;
        wh9 wh9Var;
        long j;
        long jC;
        sr9 sr9VarW;
        String strR;
        boolean z2;
        uu5 uu5Var2 = uu5Var;
        di9Var.getClass();
        v30Var.getClass();
        et5Var.getClass();
        uu5Var2.k0(661484899);
        int i2 = i | (uu5Var2.i(di9Var) ? 4 : 2) | (uu5Var2.e(v30Var.ordinal()) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128) | 3072 | (uu5Var2.h(z) ? 16384 : 8192);
        if (uu5Var2.Y(i2 & 1, (i2 & 9363) != 9362)) {
            int i3 = di9Var.a;
            final pr9 pr9Var = pr9.q;
            if (i3 == 0 && di9Var.b == 0) {
                uu5Var2.i0(986981226);
                i(di9Var.j, di9Var.k, z, et5Var, pr9Var, uu5Var2, ((i2 >> 6) & 896) | ((i2 << 3) & 7168) | 24576);
                uu5Var2.r(false);
                f0d f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    final byte b2 = 0;
                    f0dVarW.d = new ut5(di9Var, v30Var, et5Var, pr9Var, z, i, b2) { // from class: ei9
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ di9 t;
                        public final /* synthetic */ v30 u;
                        public final /* synthetic */ et5 v;
                        public final /* synthetic */ sr9 w;
                        public final /* synthetic */ boolean x;

                        {
                            this.q = b2;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b3 = this.q;
                            woi woiVar = woi.a;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(1);
                                    ck7.h(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(1);
                                    ck7.h(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            uu5Var2.i0(987093663);
            uu5Var2.r(false);
            Boolean bool = di9Var.i;
            String strE0 = null;
            if (bool != null) {
                wh9Var = bool.booleanValue() ? wh9.t : wh9.u;
            } else {
                wh9Var = null;
            }
            String strP = e77.P(wh9Var, di9Var.g, di9Var.f, di9Var.h, uu5Var2, 0);
            boolean z3 = strP != null;
            if (z3) {
                uu5Var2.i0(31853352);
                uu5Var2.r(false);
                uu5Var2.i0(31856597);
                uu5Var2.r(false);
                j = -4294967296L;
                jC = wl2.c(0.8f, -4294967296L);
            } else {
                uu5Var2.i0(31854540);
                zk4 zk4Var = sl8.a;
                j = ((pl8) uu5Var2.k(zk4Var)).a.q;
                uu5Var2.r(false);
                uu5Var2.i0(31858195);
                jC = ((pl8) uu5Var2.k(zk4Var)).a.s;
                uu5Var2.r(false);
            }
            long j2 = j;
            sr9 sr9VarH = b3.h(16.0f, 16.0f, 16.0f, 16.0f, leg.H0(ttf.f(pr9Var, 1.0f), 16.0f, 0.0f, 2));
            if (z3) {
                uu5Var2.i0(987926447);
                uu5Var2.r(false);
                sr9VarW = pr9Var;
            } else {
                uu5Var2.i0(987821946);
                sr9VarW = v76.w(pr9Var, ((pl8) uu5Var2.k(sl8.a)).a.r, qt.e);
                uu5Var2.r(false);
            }
            sr9 sr9VarQ = ayc.q(sr9VarH.K(sr9VarW), false, null, null, et5Var, 15);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarQ);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z4 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z4) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            if (z3) {
                uu5Var2.i0(1689898918);
                g(6, uu5Var2, strP);
            } else {
                uu5Var2.i0(847286777);
            }
            uu5Var2.r(false);
            sr9 sr9VarG0 = leg.G0(pr9Var, 16.0f, 12.0f);
            bo2 bo2VarA = zn2.a(new ee0(6.0f, true, new ds()), xe8.G, uu5Var2, 6);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarG0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            sr9Var2 = pr9Var;
            long j3 = jC;
            j(di9Var, j2, j3, uu5Var2, i2 & 14);
            di9Var2 = di9Var;
            uu5Var2 = uu5Var2;
            String str = di9Var2.c;
            if (str != null) {
                v30Var2 = v30Var;
                strR = q6e.R(v30Var2, str, di9Var2.d);
            } else {
                v30Var2 = v30Var;
                strR = null;
            }
            int i4 = di9Var2.e;
            Integer numValueOf2 = Integer.valueOf(i4);
            if (i4 <= 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 == null) {
                uu5Var2.i0(1759518605);
                z2 = false;
            } else {
                z2 = false;
                uu5Var2.i0(1759518606);
                strE0 = ual.e0(R.string.stats_more_count, new Object[]{Integer.valueOf(numValueOf2.intValue())}, uu5Var2);
            }
            uu5Var2.r(z2);
            if (strR == null && strE0 == null) {
                uu5Var2.i0(1759673699);
            } else {
                uu5Var2.i0(-635974791);
                k(strR, strE0, j2, j3, uu5Var2, 0);
                uu5Var2 = uu5Var2;
            }
            uu5Var2.r(z2);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            v30Var2 = v30Var;
            di9Var2 = di9Var;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW2 = uu5Var2.w();
        if (f0dVarW2 != null) {
            final byte b3 = 1;
            final sr9 sr9Var3 = sr9Var2;
            final di9 di9Var3 = di9Var2;
            final v30 v30Var3 = v30Var2;
            f0dVarW2.d = new ut5(di9Var3, v30Var3, et5Var, sr9Var3, z, i, b3) { // from class: ei9
                public final /* synthetic */ byte q;
                public final /* synthetic */ di9 t;
                public final /* synthetic */ v30 u;
                public final /* synthetic */ et5 v;
                public final /* synthetic */ sr9 w;
                public final /* synthetic */ boolean x;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(1);
                            ck7.h(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(1);
                            ck7.h(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    public static final void i(ea8 ea8Var, boolean z, boolean z2, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        et5 et5Var2;
        float f;
        float f2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-684356206);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.i(ea8Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.h(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            et5Var2 = et5Var;
            i2 |= uu5Var2.i(et5Var2) ? 2048 : 1024;
        } else {
            et5Var2 = et5Var;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var2.g(sr9Var) ? 16384 : 8192;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 9363) != 9362)) {
            sr9 sr9VarH = b3.h(16.0f, 16.0f, 16.0f, 16.0f, leg.H0(ttf.f(sr9Var, 1.0f), 16.0f, 0.0f, 2));
            zk4 zk4Var = sl8.a;
            sr9 sr9VarG0 = leg.G0(ayc.q(v76.w(sr9VarH, ((pl8) uu5Var2.k(zk4Var)).a.r, qt.e), false, null, null, et5Var2, 15), 16.0f, 12.0f);
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            p(ea8Var, z2, uu5Var2, (i2 & 14) | ((i2 >> 3) & 112));
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f2 = Float.MAX_VALUE;
                f = Float.MAX_VALUE;
            } else {
                f = Float.MAX_VALUE;
                f2 = 1.0f;
            }
            xj7 xj7Var = new xj7(f2, true);
            bo2 bo2VarA = zn2.a(new ee0(2.0f, true, new ds()), xe8.G, uu5Var2, 6);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, xj7Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            xhd xhdVarA2 = uhd.a(jn4.a, qg1Var, uu5Var2, 48);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            String strD0 = ual.d0(R.string.memories_on_this_day, uu5Var2);
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.i;
            po5 po5Var = po5.A;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            r4h.b(strD0, new xj7(1.0f > f ? f : 1.0f, true), 0L, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572864, 0, 131004);
            rs6.a(dbg.R(), null, ttf.p(pr9Var, 16.0f), ((pl8) uu5Var.k(zk4Var)).a.s, uu5Var, 432, 0);
            uu5Var.r(true);
            r4h.b(ual.d0(z ? R.string.memories_starts_after : R.string.memories_empty, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 0, 24960, 110586);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pa3((Object) ea8Var, z, z2, (qt5) et5Var, sr9Var, i, (byte) 2);
        }
    }

    public static final void j(di9 di9Var, long j, long j2, uu5 uu5Var, int i) {
        int i2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(831797251);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.i(di9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.f(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.f(j2) ? 256 : 128;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xe8 xe8Var = jn4.g;
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(xe8Var, qg1Var, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            String strD0 = ual.d0(R.string.memories_on_this_day, uu5Var2);
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.i;
            int i3 = i2 << 3;
            int i4 = i2;
            r4h.b(strD0, null, j, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, (i3 & 896) | 1572864, 0, 131002);
            xhd xhdVarA2 = uhd.a(new ee0(4.0f, true, new ds()), qg1Var, uu5Var, 54);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            r4h.b(xg7.x0(di9Var.a, di9Var.b, uu5Var), null, j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, i4 & 896, 0, 131066);
            uu5Var2 = uu5Var;
            rs6.a(dbg.R(), null, ttf.p(pr9Var, 16.0f), j2, uu5Var2, (i3 & 7168) | 432, 0);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gi9(di9Var, j, j2, i);
        }
    }

    public static final void k(String str, String str2, long j, long j2, uu5 uu5Var, int i) {
        boolean z;
        String str3 = str2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(2016873365);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str3) ? 32 : 16) | (uu5Var2.f(j) ? 256 : 128) | (uu5Var2.f(j2) ? 2048 : 1024);
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9.q);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            if (str == null) {
                uu5Var2.i0(-1456461403);
                uu5Var2.r(false);
                z = false;
            } else {
                uu5Var2.i0(-1456461402);
                r4h.b(str, new xj7(1.0f, false), j, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.l, uu5Var2, (i2 & 896) | 1572864, 24960, 110520);
                uu5Var2 = uu5Var2;
                z = false;
                uu5Var2.r(false);
                str3 = str2;
            }
            if (str3 == null) {
                uu5Var2.i0(-1456089341);
                uu5Var2.r(z);
            } else {
                uu5Var2.i0(-1456089340);
                uu5 uu5Var3 = uu5Var2;
                r4h.b(str != null ? " · ".concat(str3) : str3, null, j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.l, uu5Var3, (i2 >> 3) & 896, 27648, 106490);
                uu5Var2 = uu5Var3;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fi9(i, j, j2, str, str2);
        }
    }

    public static final pt9 l(nrd nrdVar, ztk ztkVar, vqd vqdVar, w04 w04Var) {
        byte b2 = 0;
        z93 z93Var = new z93(new qt9(nrdVar, b2));
        return new pt9(z93Var, nrdVar, ztkVar, vqdVar, w04Var, new rt9(nrdVar, z93Var, b2));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:38:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:47:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x009e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00de  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:82:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0105  */
    /* JADX WARN: Code duplicated, block: B:85:0x010a  */
    /* JADX WARN: Code duplicated, block: B:86:0x010c  */
    /* JADX WARN: Code duplicated, block: B:92:0x015d  */
    /* JADX WARN: Code duplicated, block: B:95:0x016a  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    public static final void m(final q0a q0aVar, final et5 et5Var, final sr9 sr9Var, final et5 et5Var2, final boolean z, boolean z2, String str, final wv0 wv0Var, boolean z3, List list, uu5 uu5Var, final int i, final int i2) {
        boolean z4;
        int i3;
        String str2;
        int i4;
        int i5;
        int iOrdinal;
        int i6;
        int i7;
        int i8;
        boolean z5;
        int i9;
        int i10;
        int i11;
        List list2;
        int i12;
        int i13;
        boolean z6;
        final boolean z7;
        final String str3;
        final List list3;
        final boolean z8;
        f0d f0dVarW;
        boolean z9;
        Object objN;
        String str4;
        List list4;
        String str5;
        String str6;
        boolean zG;
        Object objT;
        et5Var.getClass();
        uu5Var.k0(-1298391615);
        int i14 = i | (uu5Var.g(q0aVar) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.g(sr9Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024);
        int i15 = i2 & 32;
        if (i15 == 0) {
            if ((i & 196608) == 0) {
                z4 = z2;
                i14 |= uu5Var.h(z4) ? 131072 : 65536;
            }
            i3 = i2 & 64;
            if (i3 != 0) {
                i5 = i14 | 1572864;
                str2 = str;
            } else {
                str2 = str;
                if (uu5Var.g(str2)) {
                    i4 = 1048576;
                } else {
                    i4 = 524288;
                }
                i5 = i14 | i4;
            }
            if (wv0Var == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = wv0Var.ordinal();
            }
            if (uu5Var.e(iOrdinal)) {
                i6 = 8388608;
            } else {
                i6 = 4194304;
            }
            i7 = i5 | i6;
            i8 = i2 & 256;
            if (i8 != 0) {
                i10 = i7 | 100663296;
                z5 = z3;
            } else {
                z5 = z3;
                if (uu5Var.h(z5)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i10 = i7 | i9;
            }
            i11 = i2 & 512;
            if (i11 != 0) {
                i13 = i10 | 805306368;
                list2 = list;
            } else {
                list2 = list;
                if (uu5Var.g(list2)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i13 = i10 | i12;
            }
            if ((306783379 & i13) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (uu5Var.Y(i13 & 1, z6)) {
                if (i15 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                objN = null;
                if (i3 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i8 != 0) {
                    z5 = false;
                }
                if (i11 != 0) {
                    list4 = mp4.q;
                } else {
                    list4 = list2;
                }
                str5 = q0aVar.i;
                str6 = q0aVar.j;
                zG = uu5Var.g(str5) | uu5Var.g(str6);
                objT = uu5Var.T();
                if (zG || objT == a13.a) {
                    if (z) {
                        if (str6 != null) {
                            objN = cz1.u0(str6);
                        }
                    } else if (str5 != null && !gu3.s(str5)) {
                        objN = gu3.n(str5);
                    }
                    uu5Var.t0(objN);
                    objT = objN;
                }
                int i16 = i13 << 3;
                String str7 = str4;
                yg7.j(q0aVar, (String) objT, et5Var, sr9Var, et5Var2, z9, yg7.Q((i13 >> 18) & 14, uu5Var, str4), true, wv0Var, false, null, z5, list4, uu5Var, (i13 & 14) | 12582912 | (i16 & 896) | (i16 & 7168) | (57344 & i16) | (458752 & i13) | (i16 & 234881024), (i13 >> 21) & 1008, 1536);
                z7 = z9;
                list3 = list4;
                str3 = str7;
            } else {
                uu5Var.b0();
                z7 = z4;
                str3 = str2;
                list3 = list2;
            }
            z8 = z5;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: r0a
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ck7.m(q0aVar, et5Var, sr9Var, et5Var2, z, z7, str3, wv0Var, z8, list3, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i14 |= 196608;
        z4 = z2;
        i3 = i2 & 64;
        if (i3 != 0) {
            i5 = i14 | 1572864;
            str2 = str;
        } else {
            str2 = str;
            if (uu5Var.g(str2)) {
                i4 = 1048576;
            } else {
                i4 = 524288;
            }
            i5 = i14 | i4;
        }
        if (wv0Var == null) {
            iOrdinal = -1;
        } else {
            iOrdinal = wv0Var.ordinal();
        }
        if (uu5Var.e(iOrdinal)) {
            i6 = 8388608;
        } else {
            i6 = 4194304;
        }
        i7 = i5 | i6;
        i8 = i2 & 256;
        if (i8 != 0) {
            i10 = i7 | 100663296;
            z5 = z3;
        } else {
            z5 = z3;
            if (uu5Var.h(z5)) {
                i9 = 67108864;
            } else {
                i9 = 33554432;
            }
            i10 = i7 | i9;
        }
        i11 = i2 & 512;
        if (i11 != 0) {
            i13 = i10 | 805306368;
            list2 = list;
        } else {
            list2 = list;
            if (uu5Var.g(list2)) {
                i12 = 536870912;
            } else {
                i12 = 268435456;
            }
            i13 = i10 | i12;
        }
        if ((306783379 & i13) != 306783378) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (uu5Var.Y(i13 & 1, z6)) {
            if (i15 != 0) {
                z9 = false;
            } else {
                z9 = z4;
            }
            objN = null;
            if (i3 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            if (i8 != 0) {
                z5 = false;
            }
            if (i11 != 0) {
                list4 = mp4.q;
            } else {
                list4 = list2;
            }
            str5 = q0aVar.i;
            str6 = q0aVar.j;
            zG = uu5Var.g(str5) | uu5Var.g(str6);
            objT = uu5Var.T();
            if (zG) {
                if (z) {
                    if (str6 != null) {
                        objN = cz1.u0(str6);
                    }
                } else if (str5 != null) {
                    objN = gu3.n(str5);
                }
                uu5Var.t0(objN);
                objT = objN;
            } else {
                if (z) {
                    if (str6 != null) {
                        objN = cz1.u0(str6);
                    }
                } else if (str5 != null) {
                    objN = gu3.n(str5);
                }
                uu5Var.t0(objN);
                objT = objN;
            }
            int i17 = i13 << 3;
            String str8 = str4;
            yg7.j(q0aVar, (String) objT, et5Var, sr9Var, et5Var2, z9, yg7.Q((i13 >> 18) & 14, uu5Var, str4), true, wv0Var, false, null, z5, list4, uu5Var, (i13 & 14) | 12582912 | (i17 & 896) | (i17 & 7168) | (57344 & i17) | (458752 & i13) | (i17 & 234881024), (i13 >> 21) & 1008, 1536);
            z7 = z9;
            list3 = list4;
            str3 = str8;
        } else {
            uu5Var.b0();
            z7 = z4;
            str3 = str2;
            list3 = list2;
        }
        z8 = z5;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: r0a
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ck7.m(q0aVar, et5Var, sr9Var, et5Var2, z, z7, str3, wv0Var, z8, list3, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void n(final List list, final sr9 sr9Var, final Map map, uu5 uu5Var, final int i) {
        Map map2;
        f0d f0dVarW;
        ut5 ut5Var;
        uu5 uu5Var2 = uu5Var;
        list.getClass();
        uu5Var2.k0(-1378711227);
        int i2 = i | (uu5Var2.g(list) ? 4 : 2) | (uu5Var2.g(sr9Var) ? 32 : 16) | (uu5Var2.g(map) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            if (list.isEmpty()) {
                f0dVarW = uu5Var2.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5(list, sr9Var, map, i, b2) { // from class: gpa
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ List t;
                    public final /* synthetic */ sr9 u;
                    public final /* synthetic */ Map v;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        Map map3 = this.v;
                        sr9 sr9Var2 = this.u;
                        List list2 = this.t;
                        uu5 uu5Var3 = (uu5) obj;
                        ((Integer) obj2).getClass();
                        switch (b3) {
                            case 0:
                                ck7.n(list2, sr9Var2, map3, uu5Var3, nal.K(1));
                                break;
                            default:
                                ck7.n(list2, sr9Var2, map3, uu5Var3, nal.K(1));
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                map2 = map;
                long j = ((pl8) uu5Var2.k(sl8.a)).a.n;
                List listQ1 = ql2.q1(list, 4);
                List listQ2 = ql2.q1(ql2.G0(list, 4), 4);
                List listQ3 = ql2.q1(ql2.G0(list, 8), 4);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9Var);
                u03.d.getClass();
                uu5Var2.m0();
                boolean z = uu5Var2.T;
                za7 za7Var = ci7.l0;
                if (z) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                e00 e00Var = akd.y;
                tl8.P(e00Var, uu5Var2, wa9VarC);
                e00 e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var2, scbVarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                e00 e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var2, numValueOf);
                tl8.K(uu5Var2);
                e00 e00Var4 = akd.w;
                tl8.P(e00Var4, uu5Var2, sr9VarF0);
                ee0 ee0Var = new ee0(4.0f, true, new ds());
                sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
                boolean zF = uu5Var2.f(j);
                Object objT = uu5Var2.T();
                if (zF || objT == a13.a) {
                    objT = new xa(j, (byte) 17);
                    uu5Var2.t0(objT);
                }
                sr9 sr9VarT = bv3.t(sr9VarF, (gt5) objT);
                bo2 bo2VarA = zn2.a(ee0Var, xe8.G, uu5Var2, 6);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarT);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, bo2VarA);
                tl8.P(e00Var2, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF1);
                Map map3 = (Map) map2.get(0);
                np4 np4Var = np4.q;
                a(listQ1, 0.5f, false, map3 == null ? np4Var : map3, uu5Var2, 432);
                Map map4 = (Map) map2.get(1);
                a(listQ2, 0.7f, true, map4 == null ? np4Var : map4, uu5Var, 432);
                Map map5 = (Map) map2.get(2);
                uu5Var2 = uu5Var;
                a(listQ3, 0.9f, false, map5 == null ? np4Var : map5, uu5Var2, 432);
                uu5Var2.r(true);
                uu5Var2.r(true);
            }
            f0dVarW.d = ut5Var;
        }
        map2 = map;
        uu5Var2.b0();
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            final Map map6 = map2;
            ut5Var = new ut5(list, sr9Var, map6, i, b3) { // from class: gpa
                public final /* synthetic */ byte q;
                public final /* synthetic */ List t;
                public final /* synthetic */ sr9 u;
                public final /* synthetic */ Map v;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    Map map7 = this.v;
                    sr9 sr9Var2 = this.u;
                    List list2 = this.t;
                    uu5 uu5Var3 = (uu5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            ck7.n(list2, sr9Var2, map7, uu5Var3, nal.K(1));
                            break;
                        default:
                            ck7.n(list2, sr9Var2, map7, uu5Var3, nal.K(1));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void o(int i, uu5 uu5Var, String str) {
        uu5 uu5Var2;
        uu5Var.k0(1015667008);
        byte b2 = 4;
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            hv6 hv6Var = new hv6((Context) uu5Var.k(st.b));
            hv6Var.c = str;
            uu5Var2 = uu5Var;
            qgl.a(hv6Var.a(), null, b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.h(ttf.t(pr9.q, 110.0f), 165.0f)), s73.a, uu5Var2, 1572912, 1976);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bda(str, i, b2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0387  */
    /* JADX WARN: Code duplicated, block: B:74:0x0391  */
    public static final void p(ea8 ea8Var, boolean z, uu5 uu5Var, int i) {
        int i2;
        Object bi8Var;
        yz yzVar;
        za7 za7Var;
        jy1 jy1Var;
        za7 za7Var2;
        uu5 uu5Var2 = uu5Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        dl6 dl6Var = qt.e;
        rg1 rg1Var = xe8.y;
        uu5Var2.k0(-1322787106);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var2.i(ea8Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.h(z) ? 32 : 16;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            boolean zG = uu5Var2.g(ea8Var);
            Object objT = uu5Var2.T();
            jy1 jy1Var2 = a13.a;
            if (zG || objT == jy1Var2) {
                objT = bf3.a(e77.i(b, ea8Var) ? 4.0f : 0.0f);
                uu5Var2.t0(objT);
            }
            yz yzVar2 = (yz) objT;
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var2) {
                objT2 = bf3.a(1.0f);
                uu5Var2.t0(objT2);
            }
            yz yzVar3 = (yz) objT2;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = ((i2 & 112) == 32) | uu5Var2.i(ea8Var) | uu5Var2.i(yzVar2) | uu5Var2.i(yzVar3);
            Object objT3 = uu5Var2.T();
            if (zI || objT3 == jy1Var2) {
                yzVar = yzVar3;
                bi8Var = new bi8(z, ea8Var, yzVar2, yzVar, (ja3) null);
                uu5Var2.t0(bi8Var);
            } else {
                bi8Var = objT3;
                yzVar = yzVar3;
            }
            jn4.i(boolValueOf, r2, (ut5) bi8Var, uu5Var2);
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var2.k(zk4Var)).a.n;
            w04 w04Var = (w04) uu5Var2.k(x13.e);
            long jY = w04Var.y(8.0f);
            long jY2 = w04Var.y(13.0f);
            long jY3 = w04Var.y(0.6f);
            po5 po5Var = po5.A;
            t5h t5hVar = new t5h(0L, jY, po5Var, null, null, jY3, 0L, 0, 0, jY2, null, null, 0, 16646009);
            t5h t5hVar2 = new t5h(0L, w04Var.y(19.0f), po5Var, null, null, 0L, 0L, 0, 0, 0L, null, null, 0, 16777209);
            t5h t5hVar3 = new t5h(0L, w04Var.y(11.0f), po5.y, null, null, 0L, 0L, 0, 0, 0L, null, null, 0, 16777209);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarQ = ttf.q(pr9Var, 40.0f, 46.0f);
            Object objT4 = uu5Var2.T();
            if (objT4 == jy1Var2) {
                objT4 = new md9((byte) 4);
                uu5Var2.t0(objT4);
            }
            sr9 sr9VarA = a8e.a(sr9VarQ, (gt5) objT4);
            boolean zI2 = uu5Var2.i(yzVar);
            Object objT5 = uu5Var2.T();
            if (zI2 || objT5 == jy1Var2) {
                objT5 = new gb0(yzVar, (byte) 9);
                uu5Var2.t0(objT5);
            }
            sr9 sr9VarD = ual.d(v76.w(dtk.g(ick.Z(sr9VarA, (gt5) objT5), khd.b(9.0f)), j, dl6Var), 1.0f, wl2.c(0.1f, ((pl8) uu5Var2.k(zk4Var)).a.q), khd.b(9.0f));
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarD);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var3 = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var3);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var4, uu5Var2, bo2VarA);
            tl8.P(e00Var3, uu5Var2, scbVarM);
            tb2.x(iHashCode, uu5Var2, e00Var2, uu5Var2);
            tl8.P(e00Var, uu5Var2, sr9VarF0);
            gu3 gu3Var = gu3.a;
            zr9 zr9VarC = r2.c();
            LocalDate localDate = ea8Var.q;
            String upperCase = gu3.i(gk7.x(zr9VarC), false).toUpperCase(Locale.ROOT);
            upperCase.getClass();
            yz yzVar4 = yzVar2;
            long j2 = j;
            dl6 dl6Var2 = dl6Var;
            jy1 jy1Var3 = jy1Var2;
            r4h.b(upperCase, v76.w(ttf.f(pr9Var, 1.0f), ((pl8) uu5Var2.k(zk4Var)).a.a, dl6Var), ((pl8) uu5Var2.k(zk4Var)).a.b, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 1, 0, null, t5hVar, uu5Var, 0, 24576, 113656);
            sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarD2);
            uu5Var.m0();
            if (uu5Var.T) {
                za7Var = za7Var3;
                uu5Var.l(za7Var);
            } else {
                za7Var = za7Var3;
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, wa9VarC);
            tl8.P(e00Var3, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF1);
            e00 e00Var5 = e00Var;
            e00 e00Var6 = e00Var2;
            e00 e00Var7 = e00Var3;
            e00 e00Var8 = e00Var4;
            za7 za7Var4 = za7Var;
            pr9 pr9Var2 = pr9Var;
            rg1 rg1Var2 = rg1Var;
            r4h.b(String.valueOf(localDate.getDayOfMonth()), null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar2, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.i0(2081144980);
            int i3 = 3;
            while (-1 < i3) {
                pr9 pr9Var3 = pr9Var2;
                sr9 sr9VarB = yn1.a.b(pr9Var3);
                yz yzVar5 = yzVar4;
                boolean zI3 = uu5Var2.i(yzVar5) | uu5Var2.e(i3);
                Object objT6 = uu5Var2.T();
                if (zI3) {
                    jy1Var = jy1Var3;
                } else {
                    jy1Var = jy1Var3;
                    byte b2 = objT6 != jy1Var ? (byte) 1 : (byte) 1;
                    sr9 sr9VarZ = ick.Z(sr9VarB, (gt5) objT6);
                    dl6 dl6Var3 = dl6Var2;
                    long j3 = j2;
                    sr9 sr9VarW = v76.w(sr9VarZ, j3, dl6Var3);
                    rg1 rg1Var3 = rg1Var2;
                    wa9 wa9VarC2 = tn1.c(rg1Var3, false);
                    int iHashCode3 = Long.hashCode(uu5Var2.U);
                    scb scbVarM3 = uu5Var2.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarW);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        za7Var2 = za7Var4;
                        uu5Var2.l(za7Var2);
                    } else {
                        za7Var2 = za7Var4;
                        uu5Var2.w0();
                    }
                    jy1 jy1Var4 = jy1Var;
                    e00 e00Var9 = e00Var8;
                    tl8.P(e00Var9, uu5Var2, wa9VarC2);
                    e00 e00Var10 = e00Var7;
                    tl8.P(e00Var10, uu5Var2, scbVarM3);
                    e00 e00Var11 = e00Var6;
                    tb2.x(iHashCode3, uu5Var2, e00Var11, uu5Var2);
                    e00 e00Var12 = e00Var5;
                    tl8.P(e00Var12, uu5Var2, sr9VarF2);
                    j2 = j3;
                    yzVar4 = yzVar5;
                    r4h.b(String.valueOf((localDate.getYear() - b2) - i3), null, ((pl8) uu5Var2.k(sl8.a)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar3, uu5Var, 0, 0, 131066);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(true);
                    i3--;
                    e00Var5 = e00Var12;
                    e00Var6 = e00Var11;
                    e00Var7 = e00Var10;
                    e00Var8 = e00Var9;
                    dl6Var2 = dl6Var3;
                    za7Var4 = za7Var2;
                    jy1Var3 = jy1Var4;
                    pr9Var2 = pr9Var3;
                    rg1Var2 = rg1Var3;
                }
                objT6 = new hb0(yzVar5, i3, (byte) 1);
                uu5Var2.t0(objT6);
                sr9 sr9VarZ2 = ick.Z(sr9VarB, (gt5) objT6);
                dl6 dl6Var4 = dl6Var2;
                long j4 = j2;
                sr9 sr9VarW2 = v76.w(sr9VarZ2, j4, dl6Var4);
                rg1 rg1Var4 = rg1Var2;
                wa9 wa9VarC3 = tn1.c(rg1Var4, false);
                int iHashCode4 = Long.hashCode(uu5Var2.U);
                scb scbVarM4 = uu5Var2.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarW2);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    za7Var2 = za7Var4;
                    uu5Var2.l(za7Var2);
                } else {
                    za7Var2 = za7Var4;
                    uu5Var2.w0();
                }
                jy1 jy1Var5 = jy1Var;
                e00 e00Var13 = e00Var8;
                tl8.P(e00Var13, uu5Var2, wa9VarC3);
                e00 e00Var14 = e00Var7;
                tl8.P(e00Var14, uu5Var2, scbVarM4);
                e00 e00Var15 = e00Var6;
                tb2.x(iHashCode4, uu5Var2, e00Var15, uu5Var2);
                e00 e00Var16 = e00Var5;
                tl8.P(e00Var16, uu5Var2, sr9VarF3);
                j2 = j4;
                yzVar4 = yzVar5;
                r4h.b(String.valueOf((localDate.getYear() - b2) - i3), null, ((pl8) uu5Var2.k(sl8.a)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar3, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                i3--;
                e00Var5 = e00Var16;
                e00Var6 = e00Var15;
                e00Var7 = e00Var14;
                e00Var8 = e00Var13;
                dl6Var2 = dl6Var4;
                za7Var4 = za7Var2;
                jy1Var3 = jy1Var5;
                pr9Var2 = pr9Var3;
                rg1Var2 = rg1Var4;
            }
            lra.x(uu5Var2, false, true, true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a50((Object) ea8Var, z, i, (byte) 3);
        }
    }

    public static final JSONObject q(String str) {
        try {
            return new JSONObject(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final src r(i39 i39Var) {
        String strW;
        String strW2;
        ts8 ts8Var = i39Var.g;
        String strConcat = null;
        if (ts8Var != null) {
            Integer num = ts8Var.g;
            Integer num2 = ts8Var.a;
            if (num2 != null) {
                int iIntValue = num2.intValue();
                String str = ts8Var.b;
                if (str != null) {
                    Double d2 = i39Var.f;
                    if (d2 == null) {
                        d2 = i39Var.e;
                    }
                    if (d2 != null) {
                        if (d2.doubleValue() <= 0.0d) {
                            d2 = null;
                        }
                        if (d2 != null) {
                            int iU = zsk.u(ul8.Q(d2.doubleValue()), 1, 10);
                            Double d3 = d2.doubleValue() % 1.0d == 0.0d ? null : d2;
                            String str2 = i39Var.c;
                            if (str2 == null && (str2 = i39Var.d) == null) {
                                str2 = "";
                            }
                            String str3 = ts8Var.d;
                            String str4 = (str3 == null || xcg.X0(str3)) ? null : str3;
                            String str5 = ts8Var.e;
                            String strConcat2 = (str5 == null || (strW2 = W(str5, "https://image.tmdb.org/t/p/w780")) == null) ? null : "https://".concat(strW2);
                            String str6 = i39Var.b;
                            if (str6 != null) {
                                switch (str6.hashCode()) {
                                    case -1544438277:
                                        String str7 = str2;
                                        if (str6.equals("episode")) {
                                            String strValueOf = String.valueOf(iIntValue);
                                            if (num != null) {
                                                int iIntValue2 = num.intValue();
                                                Integer num3 = ts8Var.h;
                                                if (num3 != null) {
                                                    int iIntValue3 = num3.intValue();
                                                    String str8 = str4;
                                                    String str9 = ts8Var.i;
                                                    String str10 = ts8Var.k;
                                                    if (str10 != null && (strW = W(str10, "https://image.tmdb.org/t/p/w300")) != null) {
                                                        strConcat = "https://".concat(strW);
                                                    }
                                                    return new nrc(iU, str7, strValueOf, iIntValue2, iIntValue3, str9, str, str8, strConcat2, strConcat, (Double) null, num2, d3, 4096);
                                                }
                                            }
                                        }
                                        break;
                                    case -906335517:
                                        String str11 = str2;
                                        if (str6.equals("season")) {
                                            String strValueOf2 = String.valueOf(iIntValue);
                                            if (num != null) {
                                                return new prc(iU, str11, strValueOf2, num.intValue(), str, str4, strConcat2, (Double) null, num2, d3, 512);
                                            }
                                        }
                                        break;
                                    case 3529469:
                                        String str12 = str2;
                                        if (str6.equals("show")) {
                                            return new qrc(iU, str12, String.valueOf(iIntValue), str, ts8Var.c, str4, strConcat2, (Double) null, num2, d3, false, 2560);
                                        }
                                        break;
                                    case 104087344:
                                        if (str6.equals("movie")) {
                                            return new orc(iU, str2, String.valueOf(iIntValue), str, ts8Var.c, str4, strConcat2, (Double) null, num2, d3, 512);
                                        }
                                        break;
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static final boolean s(nrd nrdVar, float f) {
        float fE = nrdVar.e(f);
        if (fE < 0.0f) {
            return nrdVar.a.c();
        }
        if (fE > 0.0f) {
            return nrdVar.a.d();
        }
        return false;
    }

    public static final String t(Object obj) {
        return obj + ":" + r1d.a(obj.getClass());
    }

    public static String u(int i, int i2) {
        return bjb.i(i, i2, "u:", ":");
    }

    public static k3b v(String str) {
        Integer numH0;
        Integer numH1;
        str.getClass();
        List listL1 = xcg.l1(str, new char[]{':'}, 6);
        if (listL1.size() != 3 || !e77.i(listL1.get(0), "u") || (numH0 = edg.H0((String) listL1.get(1))) == null || (numH1 = edg.H0((String) listL1.get(2))) == null) {
            return null;
        }
        return new k3b(numH0, numH1);
    }

    public static Bundle w(wga wgaVar) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatD = wgaVar.d();
        Bundle bundle2 = wgaVar.a;
        bundle.putInt("icon", iconCompatD != null ? iconCompatD.c() : 0);
        bundle.putCharSequence("title", wgaVar.g);
        bundle.putParcelable("actionIntent", wgaVar.h);
        Bundle bundle3 = bundle2 != null ? new Bundle(bundle2) : new Bundle();
        bundle3.putBoolean("android.support.allowGeneratedReplies", wgaVar.d);
        bundle.putBundle("extras", bundle3);
        t4d[] t4dVarArr = wgaVar.c;
        Bundle[] bundleArr = null;
        if (t4dVarArr != null) {
            Bundle[] bundleArr2 = new Bundle[t4dVarArr.length];
            if (t4dVarArr.length > 0) {
                t4d t4dVar = t4dVarArr[0];
                throw null;
            }
            bundleArr = bundleArr2;
        }
        bundle.putParcelableArray("remoteInputs", bundleArr);
        bundle.putBoolean("showsUserInterface", wgaVar.e);
        bundle.putInt("semanticAction", 0);
        return bundle;
    }

    public static void x() {
        wf8 wf8Var = wf8.d;
    }

    public static ArrayList y(vmb vmbVar, nl2 nl2Var) {
        rpd rpdVarK = vmbVar.k(nl2Var);
        float f = rpdVarK.a;
        float f2 = rpdVarK.b;
        int iOrdinal = vmbVar.i().ordinal();
        int i = 0;
        if (iOrdinal == 0) {
            ArrayList arrayListN = vmbVar.n();
            ArrayList arrayList = new ArrayList();
            int size = arrayListN.size();
            while (i < size) {
                Object obj = arrayListN.get(i);
                i++;
                bk7 bk7Var = (bk7) obj;
                if (((int) (bk7Var.c() & 4294967295L)) >= f && ((int) (bk7Var.c() & 4294967295L)) + ((int) (bk7Var.a() & 4294967295L)) <= f2) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        if (iOrdinal != 1) {
            qp3.c();
            return null;
        }
        ArrayList arrayListN2 = vmbVar.n();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayListN2.size();
        while (i < size2) {
            Object obj2 = arrayListN2.get(i);
            i++;
            bk7 bk7Var2 = (bk7) obj2;
            if (((int) (bk7Var2.c() >> 32)) >= f && ((int) (bk7Var2.c() >> 32)) + ((int) (bk7Var2.a() >> 32)) <= f2) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public static List z(vmb vmbVar, s sVar) {
        nl2 nl2Var;
        sVar.getClass();
        dsa dsaVarI = vmbVar.i();
        boolean zJ = vmbVar.j();
        dsaVarI.getClass();
        int iOrdinal = dsaVarI.ordinal();
        if (iOrdinal == 0) {
            nl2Var = new nl2(sVar.c, sVar.d);
        } else {
            if (iOrdinal != 1) {
                qp3.c();
                return null;
            }
            nl2Var = new nl2(sVar.a, sVar.b);
        }
        if (zJ) {
            nl2Var = new nl2(nl2Var.b, nl2Var.a);
        } else if (zJ) {
            qp3.c();
            return null;
        }
        switch (vmbVar.q) {
            case 4:
                return y(vmbVar, nl2Var);
            default:
                return y(vmbVar, nl2Var);
        }
    }
}
