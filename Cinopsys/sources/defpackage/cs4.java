package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.util.SparseIntArray;
import com.cinopsys.movieshows.R;
import java.io.EOFException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cs4 implements s5e {
    public static jw6 A;
    public static jw6 B;
    public static jw6 C;
    public static jw6 q;
    public static jw6 t;
    public static jw6 u;
    public static jw6 v;
    public static jw6 w;
    public static jw6 x;
    public static jw6 y;
    public static jw6 z;

    public static final boolean B(long j, long j2) {
        return j == j2;
    }

    public static final jw5 D(iw5 iw5Var) {
        return new jw5(iw5Var);
    }

    public static final jw6 E() {
        jw6 jw6Var = q;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.ExpandLess", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(12.0f, 8.0f));
        arrayList.add(new e7b(-6.0f, 6.0f));
        arrayList.add(new e7b(1.41f, 1.41f));
        arrayList.add(new w6b(12.0f, 10.83f));
        arrayList.add(new e7b(4.59f, 4.58f));
        arrayList.add(new w6b(18.0f, 14.0f));
        arrayList.add(t6b.c);
        iw6.a(iw6Var, arrayList, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        q = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 H() {
        jw6 jw6Var = t;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.FavoriteBorder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(16.5f, 3.0f);
        q6bVarI.e(-1.74f, 0.0f, -3.41f, 0.81f, -4.5f, 2.09f);
        q6bVarI.d(10.91f, 3.81f, 9.24f, 3.0f, 7.5f, 3.0f);
        q6bVarI.d(4.42f, 3.0f, 2.0f, 5.42f, 2.0f, 8.5f);
        q6bVarI.e(0.0f, 3.78f, 3.4f, 6.86f, 8.55f, 11.54f);
        q6bVarI.h(12.0f, 21.35f);
        q6bVarI.i(1.45f, -1.32f);
        q6bVarI.d(18.6f, 15.36f, 22.0f, 12.28f, 22.0f, 8.5f);
        q6bVarI.d(22.0f, 5.42f, 19.58f, 3.0f, 16.5f, 3.0f);
        q6bVarI.c();
        q6bVarI.j(12.1f, 18.55f);
        q6bVarI.i(-0.1f, 0.1f);
        q6bVarI.i(-0.1f, -0.1f);
        q6bVarI.d(7.14f, 14.24f, 4.0f, 11.39f, 4.0f, 8.5f);
        q6bVarI.d(4.0f, 6.5f, 5.5f, 5.0f, 7.5f, 5.0f);
        q6bVarI.e(1.54f, 0.0f, 3.04f, 0.99f, 3.57f, 2.36f);
        q6bVarI.g(1.87f);
        q6bVarI.d(13.46f, 5.99f, 14.96f, 5.0f, 16.5f, 5.0f);
        q6bVarI.e(2.0f, 0.0f, 3.5f, 1.5f, 3.5f, 3.5f);
        q6bVarI.e(0.0f, 2.89f, -3.14f, 5.74f, -7.9f, 10.05f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        t = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 I() {
        jw6 jw6Var = A;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Image", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(19.0f, 5.0f);
        q6bVar.o(14.0f);
        q6bVar.h(5.0f, 19.0f);
        q6bVar.h(5.0f, 5.0f);
        q6bVar.g(14.0f);
        q6bVar.k(0.0f, -2.0f);
        q6bVar.h(5.0f, 3.0f);
        q6bVar.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVar.o(14.0f);
        q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVar.g(14.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVar.h(21.0f, 5.0f);
        q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        q6bVar.c();
        q6bVar.j(14.14f, 11.86f);
        q6bVar.i(-3.0f, 3.87f);
        q6bVar.h(9.0f, 13.14f);
        q6bVar.h(6.0f, 17.0f);
        q6bVar.g(12.0f);
        q6bVar.i(-3.86f, -5.14f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        A = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 J() {
        jw6 jw6Var = B;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Info", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(11.0f, 7.0f);
        q6bVar.g(2.0f);
        q6bVar.o(2.0f);
        q6bVar.g(-2.0f);
        q6bVar.c();
        cg5.B(q6bVar, 11.0f, 11.0f, 2.0f, 6.0f);
        q6bVar.g(-2.0f);
        q6bVar.c();
        q6bVar.j(12.0f, 2.0f);
        q6bVar.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        q6bVar.m(4.48f, 10.0f, 10.0f, 10.0f);
        q6bVar.m(10.0f, -4.48f, 10.0f, -10.0f);
        q6bVar.l(17.52f, 2.0f, 12.0f, 2.0f);
        q6bVar.c();
        q6bVar.j(12.0f, 20.0f);
        q6bVar.e(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        q6bVar.m(3.59f, -8.0f, 8.0f, -8.0f);
        q6bVar.m(8.0f, 3.59f, 8.0f, 8.0f);
        q6bVar.m(-3.59f, 8.0f, -8.0f, 8.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        B = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 K() {
        jw6 jw6Var = C;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Rounded.KeyboardArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarE = cg5.e(9.29f, 15.88f, 13.17f, 12.0f);
        q6bVarE.h(9.29f, 8.12f);
        q6bVarE.e(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        q6bVarE.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        q6bVarE.i(4.59f, 4.59f);
        q6bVarE.e(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        q6bVarE.h(10.7f, 17.3f);
        q6bVarE.e(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        q6bVarE.e(-0.38f, -0.39f, -0.39f, -1.03f, 0.0f, -1.42f);
        q6bVarE.c();
        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        C = jw6VarB;
        return jw6VarB;
    }

    public static final int L(q1a q1aVar, long j, fzi fziVar) {
        float fH = fziVar != null ? fziVar.h() : 0.0f;
        int i = (int) (4294967295L & j);
        int iE = q1aVar.e(Float.intBitsToFloat(i));
        if (Float.intBitsToFloat(i) < q1aVar.f(iE) - fH || Float.intBitsToFloat(i) > q1aVar.b(iE) + fH) {
            return -1;
        }
        int i2 = (int) (j >> 32);
        if (Float.intBitsToFloat(i2) < (-fH) || Float.intBitsToFloat(i2) > q1aVar.d + fH) {
            return -1;
        }
        return iE;
    }

    public static final int M(q1a q1aVar, long j, dh7 dh7Var, fzi fziVar) {
        long jT;
        int iL;
        if (dh7Var == null || (iL = L(q1aVar, (jT = dh7Var.T(j)), fziVar)) == -1) {
            return -1;
        }
        return q1aVar.g(rma.a((q1aVar.b(iL) + q1aVar.f(iL)) / 2.0f, 1, jT));
    }

    public static final long N(u4h u4hVar, long j, long j2, dh7 dh7Var, fzi fziVar) {
        if (u4hVar != null) {
            q1a q1aVar = u4hVar.b;
            if (dh7Var != null) {
                long jT = dh7Var.T(j);
                long jT2 = dh7Var.T(j2);
                int iL = L(q1aVar, jT, fziVar);
                int iL2 = L(q1aVar, jT2, fziVar);
                if (iL != -1) {
                    if (iL2 != -1) {
                        iL = Math.min(iL, iL2);
                    }
                    iL2 = iL;
                } else if (iL2 == -1) {
                    return h5h.b;
                }
                float fB = (q1aVar.b(iL2) + q1aVar.f(iL2)) / 2.0f;
                int i = (int) (jT >> 32);
                int i2 = (int) (jT2 >> 32);
                return q1aVar.h(new b1d(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), fB - 0.1f, Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), fB + 0.1f), 0, bgd.J);
            }
        }
        return h5h.b;
    }

    public static final long O(eq7 eq7Var, b1d b1dVar, int i) {
        v4h v4hVarE = eq7Var.e();
        q1a q1aVar = v4hVarE != null ? v4hVarE.a.b : null;
        dh7 dh7VarD = eq7Var.d();
        return (q1aVar == null || dh7VarD == null) ? h5h.b : q1aVar.h(b1dVar.m(dh7VarD.T(0L)), i, bgd.K);
    }

    public static final long P(w4h w4hVar, b1d b1dVar, int i) {
        u4h u4hVarD = w4hVar.d();
        q1a q1aVar = u4hVarD != null ? u4hVarD.b : null;
        dh7 dh7VarF = w4hVar.f();
        return (q1aVar == null || dh7VarF == null) ? h5h.b : q1aVar.h(b1dVar.m(dh7VarF.T(0L)), i, bgd.K);
    }

    public static final long Q(eq7 eq7Var, b1d b1dVar, b1d b1dVar2, int i) {
        long jO = O(eq7Var, b1dVar, i);
        if (h5h.d(jO)) {
            return h5h.b;
        }
        long jO2 = O(eq7Var, b1dVar2, i);
        return h5h.d(jO2) ? h5h.b : ual.c((int) (jO >> 32), (int) (jO2 & 4294967295L));
    }

    public static final long R(w4h w4hVar, b1d b1dVar, b1d b1dVar2, int i) {
        long jP = P(w4hVar, b1dVar, i);
        if (h5h.d(jP)) {
            return h5h.b;
        }
        long jP2 = P(w4hVar, b1dVar2, i);
        return h5h.d(jP2) ? h5h.b : ual.c((int) (jP >> 32), (int) (jP2 & 4294967295L));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void S(zj5 zj5Var) {
        if (!((rr9) zj5Var).q.F) {
            j17.c("visitChildren called on an unattached node");
        }
        h4a h4aVar = new h4a(0, new rr9[16]);
        rr9 rr9Var = ((rr9) zj5Var).q;
        rr9 rr9Var2 = rr9Var.x;
        if (rr9Var2 == null) {
            rn3.p(h4aVar, rr9Var);
        } else {
            h4aVar.b(rr9Var2);
        }
        while (true) {
            int i = h4aVar.u;
            if (i == 0) {
                return;
            }
            rr9 rr9VarK = (rr9) h4aVar.m(i - 1);
            if ((rr9VarK.v & 1024) == 0) {
                rn3.p(h4aVar, rr9VarK);
            } else {
                while (rr9VarK != null) {
                    if ((rr9VarK.u & 1024) != 0) {
                        h4a h4aVar2 = null;
                        while (rr9VarK != null) {
                            if (rr9VarK instanceof lk5) {
                                lk5 lk5Var = (lk5) rr9VarK;
                                qj5 qj5Var = ((uj5) ((gt) rn3.T(lk5Var)).getFocusOwner()).e;
                                if (qj5Var.c.a(lk5Var)) {
                                    qj5Var.a();
                                }
                            } else if ((rr9VarK.u & 1024) != 0 && (rr9VarK instanceof sz3)) {
                                int i2 = 0;
                                for (rr9 rr9Var3 = ((sz3) rr9VarK).H; rr9Var3 != null; rr9Var3 = rr9Var3.x) {
                                    if ((rr9Var3.u & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            rr9VarK = rr9Var3;
                                        } else {
                                            if (h4aVar2 == null) {
                                                h4aVar2 = new h4a(0, new rr9[16]);
                                            }
                                            if (rr9VarK != null) {
                                                h4aVar2.b(rr9VarK);
                                                rr9VarK = null;
                                            }
                                            h4aVar2.b(rr9Var3);
                                        }
                                    }
                                }
                                if (i2 != 1) {
                                }
                            }
                            rr9VarK = rn3.K(h4aVar2);
                        }
                        break;
                    }
                    rr9VarK = rr9VarK.x;
                }
            }
        }
    }

    public static final boolean T(u4h u4hVar, int i) {
        q1a q1aVar = u4hVar.b;
        int iD = q1aVar.d(i);
        return i == u4hVar.j(iD) || i == q1aVar.c(iD, false) ? u4hVar.k(i) != u4hVar.a(i) : u4hVar.a(i) != u4hVar.a(i - 1);
    }

    public static final boolean U(dp1 dp1Var) {
        dp1Var.getClass();
        try {
            qyc qycVar = new qyc(new tab(dp1Var));
            for (long j = 0; j < 16 && !qycVar.t(); j++) {
                int iY = qycVar.y();
                if (Character.isISOControl(iY) && !Character.isWhitespace(iY)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static final boolean V(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean W(int i) {
        return Character.isWhitespace(i) || i == 160;
    }

    public static final boolean X(int i) {
        int type;
        return (!W(i) || (type = Character.getType(i)) == 14 || type == 13 || i == 10) ? false : true;
    }

    public static int Y(int i) {
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        if (i <= 0) {
            ds.i(tb2.k(i, "x (", ") must be > 0"));
            return 0;
        }
        switch (n47.a[roundingMode.ordinal()]) {
            case 1:
                if (!((i > 0) & (((i + (-1)) & i) == 0))) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i);
                return (31 - iNumberOfLeadingZeros) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros) - i))) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    public static final long a(float f, boolean z2, boolean z3) {
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((z2 ? 1L : 0L) | (z3 ? 2L : 0L)) & 4294967295L);
    }

    public static final long b0(CharSequence charSequence, int i) {
        int iCharCount = i;
        while (iCharCount > 0) {
            int iCodePointBefore = Character.codePointBefore(charSequence, iCharCount);
            if (!W(iCodePointBefore)) {
                break;
            }
            iCharCount -= Character.charCount(iCodePointBefore);
        }
        while (i < charSequence.length()) {
            int iCodePointAt = Character.codePointAt(charSequence, i);
            if (!W(iCodePointAt)) {
                break;
            }
            i += Character.charCount(iCodePointAt);
        }
        return ual.c(iCharCount, i);
    }

    public static final Object c0(p3a p3aVar) {
        if (p3aVar.j()) {
            vbd.m("List is empty.");
            return null;
        }
        int i = p3aVar.b - 1;
        Object objH = p3aVar.h(i);
        p3aVar.m(i);
        return objH;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [sr9] */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r39v0, types: [uu5] */
    /* JADX WARN: Type inference failed for: r6v4, types: [pr9] */
    public static final void d(final mx6 mx6Var, final g75 g75Var, final boolean z2, ml7 ml7Var, ea6 ea6Var, final gt5 gt5Var, final ut5 ut5Var, final ut5 ut5Var2, final gt5 gt5Var2, final gt5 gt5Var3, sr9 sr9Var, uu5 uu5Var, int i) {
        ?? r27;
        uu5Var.k0(942930920);
        int i2 = i | (uu5Var.i(mx6Var) ? 4 : 2) | (uu5Var.e(g75Var.ordinal()) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.g(ml7Var) ? 2048 : 1024) | (uu5Var.g(ea6Var) ? 16384 : 8192) | (uu5Var.i(gt5Var) ? 131072 : 65536) | (uu5Var.i(ut5Var) ? 1048576 : 524288) | (uu5Var.i(ut5Var2) ? 8388608 : 4194304) | (uu5Var.i(gt5Var2) ? 67108864 : 33554432) | (uu5Var.i(gt5Var3) ? 536870912 : 268435456);
        if (uu5Var.Y(i2 & 1, (i2 & 306783379) != 306783378)) {
            final a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            final int iE = v8k.e(uu5Var);
            v56 v56Var = new v56(iE);
            s1b s1bVar = new s1b(12.0f, 8.0f, 12.0f, 32.0f);
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            ee0 ee0Var2 = new ee0(12.0f, true, new ds());
            pr9 pr9Var = pr9.q;
            sr9 sr9VarL = n86.l(ttf.d(pr9Var, 1.0f), ea6Var, 0.0f, uu5Var);
            boolean zI = uu5Var.i(mx6Var) | uu5Var.e(iE) | ((i2 & 896) == 256) | ((i2 & 112) == 32) | uu5Var.i(a6aVar) | ((i2 & 3670016) == 1048576) | ((i2 & 29360128) == 8388608) | ((i2 & 234881024) == 67108864) | ((i2 & 1879048192) == 536870912) | ((i2 & 458752) == 131072);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new gt5() { // from class: w65
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        nk7 nk7Var = (nk7) obj;
                        nk7Var.getClass();
                        mx6 mx6Var2 = mx6Var;
                        if (((k0) mx6Var2).isEmpty()) {
                            nk7.s0(nk7Var, null, new ss(iE, (byte) 16), new cz2(743200854, true, new x65(z2, (Object) g75Var, (byte) 0)), 5);
                        }
                        fw4 fw4Var = new fw4((byte) 6);
                        nk7Var.t0(((k0) mx6Var2).b(), new g6(fw4Var, mx6Var2, (byte) 27), null, new h6(mx6Var2, (byte) 16), new cz2(-1117249557, true, new j93(mx6Var2, a6aVar, ut5Var, ut5Var2, gt5Var2, gt5Var3, gt5Var, (byte) 1)));
                        return woi.a;
                    }
                };
                uu5Var.t0(objT);
            }
            jn4.n(v56Var, sr9VarL, ml7Var, s1bVar, ee0Var2, ee0Var, null, false, null, null, (gt5) objT, uu5Var, ((i2 >> 3) & 896) | 1769472, 1936);
            r27 = pr9Var;
        } else {
            uu5Var.b0();
            r27 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new la2(mx6Var, g75Var, z2, ml7Var, ea6Var, gt5Var, ut5Var, ut5Var2, gt5Var2, gt5Var3, (sr9) r27, i);
        }
    }

    public static final p3a d0(p3a p3aVar, tof tofVar) {
        if (p3aVar.b > 1) {
            Comparable comparable = (Comparable) tofVar.j(p3aVar.h(0));
            int i = p3aVar.b;
            int i2 = 1;
            while (i2 < i) {
                Comparable comparable2 = (Comparable) tofVar.j(p3aVar.h(i2));
                if (comparable.compareTo(comparable2) > 0) {
                    p3a p3aVar2 = new p3a(p3aVar.b);
                    Object[] objArr = p3aVar.a;
                    int i3 = p3aVar.b;
                    for (int i4 = 0; i4 < i3; i4++) {
                        p3aVar2.b(objArr[i4]);
                    }
                    n3a n3aVar = p3aVar2.c;
                    if (n3aVar == null) {
                        n3aVar = new n3a(p3aVar2);
                        p3aVar2.c = n3aVar;
                    }
                    if (n3aVar.q.b > 1) {
                        ul2.w0(n3aVar, new s7(tofVar, (byte) 9));
                    }
                    return p3aVar2;
                }
                i2++;
                comparable = comparable2;
            }
        }
        return p3aVar;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0251 A[PHI: r5
      0x0251: PHI (r5v14 boolean) = (r5v13 boolean), (r5v13 boolean), (r5v15 boolean) binds: [B:56:0x0240, B:57:0x0242, B:53:0x0229] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void e(w35 w35Var, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        boolean z2;
        String strT;
        boolean z3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1345415082);
        int i2 = i | (uu5Var2.i(w35Var) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | (uu5Var2.i(et5Var2) ? 256 : 128) | (uu5Var2.g(sr9Var) ? 2048 : 1024);
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            Context context = (Context) uu5Var2.k(st.b);
            l76 l76Var = (l76) uu5Var2.k(x13.h);
            k3b k3bVarD0 = qgl.d0(0, 1, uu5Var2);
            c3a c3aVar = (c3a) k3bVarD0.q;
            sr9 sr9Var2 = (sr9) k3bVarD0.t;
            String str = w35Var.a;
            Integer num = w35Var.q;
            wh9 wh9Var = w35Var.c;
            kpe kpeVarA = fpe.a(str, null, uu5Var2, 0, 2);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9Var);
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
            sr9 sr9VarH = b3.h(8.0f, 8.0f, 8.0f, 8.0f, sr9Var2);
            tz6 tz6Var = (tz6) uu5Var2.k(pz6.a);
            boolean zI = uu5Var2.i(l76Var) | ((i2 & 896) == 256);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new vg0(l76Var, et5Var2, (byte) 4);
                uu5Var2.t0(objT);
            }
            et5 et5Var3 = (et5) objT;
            boolean zI2 = uu5Var2.i(kpeVarA) | ((i2 & 112) == 32);
            Object objT2 = uu5Var2.T();
            if (zI2 || objT2 == jy1Var) {
                objT2 = new mk4(kpeVarA, et5Var, (byte) 1);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarR = ayc.r(sr9VarH, c3aVar, tz6Var, false, null, null, et5Var3, (et5) objT2, 444);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarR);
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
            pr9 pr9Var = pr9.q;
            sr9 sr9VarK = d26.f(0.667f, ttf.f(pr9Var, 1.0f), false).K(kpeVarA.a);
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            zk4 zk4Var = sl8.a;
            gjg.a(sr9VarK, z3gVar, ((pl8) uu5Var2.k(zk4Var)).a.r, 0L, 0.0f, 0.0f, null, ul8.N(-1477171597, new v65(w35Var, context, (byte) 1), uu5Var2), uu5Var, 12582912, 120);
            r4h.b(w35Var.d, leg.J0(pr9Var, 0.0f, 6.0f, 0.0f, 0.0f, 13), ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, po5.y, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 1572912, 24960, 110520);
            uu5Var2 = uu5Var;
            int iOrdinal = wh9Var.ordinal();
            if (iOrdinal == 2) {
                z2 = false;
                uu5Var2.i0(-40619747);
                if (num == null) {
                    uu5Var2.i0(-40619748);
                    uu5Var2.r(false);
                    strT = null;
                } else {
                    uu5Var2.i0(-40619747);
                    strT = ez1.T(num.intValue(), uu5Var2);
                    uu5Var2.r(false);
                }
                uu5Var2.r(false);
            } else if (iOrdinal != 3) {
                uu5Var2.i0(-40209462);
                z2 = false;
                uu5Var2.r(false);
                Integer num2 = w35Var.e;
                if (num2 != null) {
                    strT = String.valueOf(num2.intValue());
                } else {
                    strT = null;
                }
            } else {
                z2 = false;
                uu5Var2.i0(-40550121);
                uu5Var2.r(false);
                Integer num3 = w35Var.r;
                if (num == null || num3 == null) {
                    strT = null;
                } else {
                    strT = lt4.x(num.intValue(), num3.intValue());
                }
            }
            if (strT == null) {
                uu5Var2.i0(-40159119);
                uu5Var2.r(z2);
                z3 = z2;
            } else {
                uu5Var2.i0(-40159118);
                z3 = z2;
                r4h.b(strT, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(z3);
            }
            uu5Var2.r(true);
            sr9 sr9VarG = tl8.G(leg.J0(yn1.a.a(pr9Var, xe8.w), 0.0f, 0.0f, 6.0f, 0.0f, 11), 0.0f, -2.0f, 1);
            int iOrdinal2 = wh9Var.ordinal();
            if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                uu5Var2.i0(627960787);
                r9g.d(w35Var.a, wh9Var == wh9.t ? true : z3, sr9VarG, null, false, uu5Var2, 0, 24);
                uu5Var2.r(z3);
            } else if (iOrdinal2 == 2 || iOrdinal2 == 3) {
                uu5Var2.i0(627974231);
                zr4.p(w35Var, sr9VarG, uu5Var2, i2 & 14);
                uu5Var2.r(z3);
            } else if (iOrdinal2 != 6) {
                uu5Var2.i0(-2007565412);
                uu5Var2.r(z3);
            } else {
                uu5Var2.i0(-2007846086);
                r9g.b(sr9VarG, w35Var.a, w35Var.b, uu5Var, 0, 0);
                uu5Var2 = uu5Var;
                uu5Var2.r(z3);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj(w35Var, et5Var, et5Var2, sr9Var, i);
        }
    }

    public static final void e0(a6a a6aVar, w35 w35Var, wh9 wh9Var) {
        rh9.a(a6aVar, w35Var.a, wh9Var, w35Var.d, false, w35Var.e, w35Var.f, w35Var.g, w35Var.j, w35Var.h, w35Var.i, null, null, null, null, null, w35Var.b, null, null, true, 228360);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:35:0x009b  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:45:0x0108 A[LOOP:1: B:44:0x0106->B:45:0x0108, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x0143  */
    /* JADX WARN: Code duplicated, block: B:52:0x014f  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void f(sr9 sr9Var, float f, uu5 uu5Var, int i, int i2) {
        sr9 sr9Var2;
        int i3;
        float f2;
        boolean z2;
        sr9 sr9Var3;
        float f3;
        f0d f0dVarW;
        pr9 pr9Var;
        int iE;
        boolean z3;
        za7 za7Var;
        int i4;
        int i5;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        uu5Var.k0(1366126662);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i3 = i | (uu5Var.g(sr9Var2) ? 4 : 2);
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                f2 = f;
                i3 |= uu5Var.d(f2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var.Y(i3 & 1, z2)) {
                pr9Var = pr9.q;
                if (i6 != 0) {
                    sr9Var2 = pr9Var;
                }
                if (i7 != 0) {
                    f2 = 12.0f;
                }
                iE = v8k.e(uu5Var);
                sr9 sr9VarG0 = leg.G0(ttf.d(sr9Var2, 1.0f), f2, 8.0f);
                bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var, 6);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
                u03.d.getClass();
                uu5Var.m0();
                z3 = uu5Var.T;
                za7Var = ci7.l0;
                if (z3) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, bo2VarA);
                tl8.P(e00Var3, uu5Var, scbVarM);
                tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF0);
                uu5Var.i0(1605452217);
                i4 = 0;
                for (int i8 = 2; i4 < i8; i8 = 2) {
                    ee0 ee0Var = new ee0(8.0f, true, new ds());
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    xhd xhdVarA = uhd.a(ee0Var, xe8.D, uu5Var, 6);
                    sr9 sr9Var4 = sr9Var2;
                    int iHashCode2 = Long.hashCode(uu5Var.U);
                    scb scbVarM2 = uu5Var.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var4, uu5Var, xhdVarA);
                    tl8.P(e00Var3, uu5Var, scbVarM2);
                    tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                    tl8.P(e00Var, uu5Var, sr9VarF1);
                    uu5Var.i0(-1841099837);
                    for (i5 = 0; i5 < iE; i5++) {
                        tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(8.0f, 8.0f, 8.0f, 8.0f, d26.f(0.667f, new xj7(1.0f, true), false))));
                    }
                    uu5Var.r(false);
                    uu5Var.r(true);
                    i4++;
                    sr9Var2 = sr9Var4;
                }
                uu5Var.r(false);
                uu5Var.r(true);
                sr9Var3 = sr9Var2;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
            }
            f3 = f2;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new t65(sr9Var3, f3, i, i2, (byte) 0);
            }
        }
        i3 |= 48;
        f2 = f;
        if ((i3 & 19) != 18) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (uu5Var.Y(i3 & 1, z2)) {
            pr9Var = pr9.q;
            if (i6 != 0) {
                sr9Var2 = pr9Var;
            }
            if (i7 != 0) {
                f2 = 12.0f;
            }
            iE = v8k.e(uu5Var);
            sr9 sr9VarG1 = leg.G0(ttf.d(sr9Var2, 1.0f), f2, 8.0f);
            bo2 bo2VarA2 = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarG1);
            u03.d.getClass();
            uu5Var.m0();
            z3 = uu5Var.T;
            za7Var = ci7.l0;
            if (z3) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA2);
            tl8.P(e00Var3, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF2);
            uu5Var.i0(1605452217);
            i4 = 0;
            while (i4 < i8) {
                ee0 ee0Var2 = new ee0(8.0f, true, new ds());
                sr9 sr9VarF3 = ttf.f(pr9Var, 1.0f);
                xhd xhdVarA2 = uhd.a(ee0Var2, xe8.D, uu5Var, 6);
                sr9 sr9Var5 = sr9Var2;
                int iHashCode4 = Long.hashCode(uu5Var.U);
                scb scbVarM4 = uu5Var.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarF3);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, xhdVarA2);
                tl8.P(e00Var3, uu5Var, scbVarM4);
                tb2.x(iHashCode4, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF4);
                uu5Var.i0(-1841099837);
                while (i5 < iE) {
                    tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(8.0f, 8.0f, 8.0f, 8.0f, d26.f(0.667f, new xj7(1.0f, true), false))));
                }
                uu5Var.r(false);
                uu5Var.r(true);
                i4++;
                sr9Var2 = sr9Var5;
            }
            uu5Var.r(false);
            uu5Var.r(true);
            sr9Var3 = sr9Var2;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
        }
        f3 = f2;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t65(sr9Var3, f3, i, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f0(ba0 ba0Var, ArrayList arrayList, la3 la3Var) {
        xg5 xg5Var;
        if (la3Var instanceof xg5) {
            xg5Var = (xg5) la3Var;
            int i = xg5Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xg5Var.x = i - Integer.MIN_VALUE;
            } else {
                xg5Var = new xg5(la3Var);
            }
        } else {
            xg5Var = new xg5(la3Var);
        }
        Object obj = xg5Var.w;
        int i2 = xg5Var.x;
        if (i2 != 0) {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ArrayList arrayList2 = xg5Var.v;
            d26.N(obj);
            return arrayList2;
        }
        d26.N(obj);
        sg5 m7Var = new m7(arrayList, (byte) 8);
        xg5Var.v = arrayList;
        xg5Var.x = 1;
        Object objA = ba0Var.a(m7Var, xg5Var);
        Object obj2 = jc3.q;
        return objA == obj2 ? obj2 : arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean, int] */
    public static final void g(ArrayList arrayList, h75 h75Var, String str, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        uu5 uu5Var2;
        pr9 pr9Var;
        ?? r5;
        uu5 uu5Var3;
        uu5 uu5Var4;
        String strE0;
        uu5 uu5Var5;
        uu5 uu5Var6;
        uu5Var.k0(-1543100637);
        int i2 = i | (uu5Var.g(arrayList) ? 4 : 2) | (uu5Var.g(h75Var) ? 32 : 16) | (uu5Var.g(str) ? 256 : 128) | 3072;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            long j = akd.n(uu5Var).s;
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var2, 1.0f), 16.0f, 8.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            et5 et5Var = ci7.l0;
            if (z2) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            if (arrayList.isEmpty()) {
                pr9Var = pr9Var2;
                uu5Var.i0(-1737415383);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1737744045);
                sr9 sr9VarH = ttf.h(ttf.f(pr9Var2, 1.0f), 140.0f);
                wa9 wa9VarC = tn1.c(xe8.y, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarH);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(et5Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, wa9VarC);
                tl8.P(e00Var2, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF1);
                wj7.o(arrayList, null, uu5Var, i2 & 14);
                pr9Var = pr9Var2;
                b3.t(uu5Var, true, pr9Var, 16.0f, uu5Var);
                uu5Var.r(false);
            }
            sr9Var2 = pr9Var;
            r4h.b(ual.d0(R.string.favourites, uu5Var), leg.H0(pr9Var, 4.0f, 0.0f, 2), akd.n(uu5Var).q, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, t5h.a(akd.o(uu5Var).g, 0L, 0L, po5.A, null, 0L, null, 0L, null, null, 0, 16777211), uu5Var, 48, 24960, 110584);
            uu5 uu5Var7 = uu5Var;
            ayc.k(uu5Var7, ttf.h(sr9Var2, 4.0f));
            qg1 qg1Var = xe8.E;
            sr9 sr9VarH0 = leg.H0(sr9Var2, 4.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var7, 48);
            int iHashCode3 = Long.hashCode(uu5Var7.U);
            scb scbVarM3 = uu5Var7.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var7, sr9VarH0);
            uu5Var7.m0();
            if (uu5Var7.T) {
                uu5Var7.l(et5Var);
            } else {
                uu5Var7.w0();
            }
            tl8.P(e00Var, uu5Var7, xhdVarA);
            tl8.P(e00Var2, uu5Var7, scbVarM3);
            tb2.x(iHashCode3, uu5Var7, e00Var3, uu5Var7);
            tl8.P(e00Var4, uu5Var7, sr9VarF2);
            boolean z3 = h75Var.l;
            int i3 = h75Var.k;
            int i4 = h75Var.j;
            if (z3 || str == null || str.length() == 0) {
                r5 = 0;
                uu5Var7.i0(537579525);
                uu5Var7.r(false);
                uu5Var3 = uu5Var7;
            } else {
                uu5Var7.i0(537202379);
                r5 = 0;
                r4h.b(ual.e0(R.string.by_user, new Object[]{str}, uu5Var7), new xj7(1.0f, false), ((hc2) uu5Var7.k(p6h.g)).i, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var7).l, uu5Var7, 0, 24960, 110584);
                uu5 uu5Var8 = uu5Var7;
                uu5Var8.r(false);
                uu5Var3 = uu5Var8;
            }
            if (i4 <= 0 || h75Var.x) {
                uu5Var3.i0(538232261);
                uu5Var3.r(r5);
                uu5Var4 = uu5Var3;
            } else {
                uu5Var3.i0(537742151);
                if (z3) {
                    uu5Var3.i0(537845381);
                    uu5Var3.r(r5);
                    uu5Var6 = uu5Var3;
                    if (i3 > 0) {
                        uu5Var3.i0(537930507);
                        strE0 = ual.e0(R.string.favourites_count, new Object[]{Integer.valueOf(i4), Integer.valueOf(i3)}, uu5Var3);
                        uu5Var3.r(r5);
                        uu5Var5 = uu5Var3;
                    }
                    uu5 uu5Var9 = uu5Var5;
                    r4h.b(strE0, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var5).l, uu5Var9, 0, 0, 131066);
                    uu5 uu5Var10 = uu5Var9;
                    uu5Var10.r(r5);
                    uu5Var4 = uu5Var10;
                } else {
                    uu5Var3.i0(537771384);
                    r4h.b(" · ", null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).l, uu5Var, 6, 0, 131066);
                    uu5 uu5Var11 = uu5Var;
                    uu5Var11.r(r5);
                    uu5Var6 = uu5Var11;
                }
                uu5Var6.i0(538055933);
                strE0 = ez1.H(i4, r5, uu5Var6);
                uu5Var6.r(r5);
                uu5Var5 = uu5Var6;
                uu5 uu5Var12 = uu5Var5;
                r4h.b(strE0, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var5).l, uu5Var12, 0, 0, 131066);
                uu5 uu5Var13 = uu5Var12;
                uu5Var13.r(r5);
                uu5Var4 = uu5Var13;
            }
            uu5Var4.r(true);
            uu5Var4.r(true);
            uu5Var2 = uu5Var4;
        } else {
            uu5 uu5Var14 = uu5Var;
            uu5Var14.b0();
            sr9Var2 = sr9Var;
            uu5Var2 = uu5Var14;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj((byte) 22, i, (Object) arrayList, (Object) h75Var, (Object) str, (Object) sr9Var2);
        }
    }

    public static final xr4 g0(yr4 yr4Var) {
        yr4Var.getClass();
        String str = yr4Var.q;
        boolean z2 = yr4Var.t;
        icb icbVarK0 = k0(yr4Var.v);
        Long lValueOf = Long.valueOf(yr4Var.w.getTime());
        Long lValueOf2 = Long.valueOf(yr4Var.x.getTime());
        Date date = yr4Var.y;
        Long lValueOf3 = date != null ? Long.valueOf(date.getTime()) : null;
        jag jagVarA0 = zsk.a0(yr4Var.z);
        Long lValueOf4 = null;
        String str2 = yr4Var.A;
        Date date2 = yr4Var.D;
        Long lValueOf5 = date2 != null ? Long.valueOf(date2.getTime()) : null;
        Date date3 = yr4Var.E;
        if (date3 != null) {
            lValueOf4 = Long.valueOf(date3.getTime());
        }
        return new xr4(str, z2, icbVarK0, lValueOf, lValueOf2, lValueOf3, jagVarA0, str2, lValueOf5, lValueOf4, j0(yr4Var.F), rn3.d0(yr4Var.H));
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00cd  */
    public static final void h(final g75 g75Var, final f75 f75Var, final boolean z2, final boolean z3, final k3b k3bVar, final ea6 ea6Var, final gt5 gt5Var, final ut5 ut5Var, final ut5 ut5Var2, final gt5 gt5Var2, final gt5 gt5Var3, uu5 uu5Var, final int i) {
        boolean z4;
        uu5Var.k0(1298409976);
        int i2 = i | (uu5Var.e(g75Var.ordinal()) ? 4 : 2) | (uu5Var.g(f75Var) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.h(z3) ? 2048 : 1024) | (uu5Var.g(k3bVar) ? 16384 : 8192) | (uu5Var.g(ea6Var) ? 131072 : 65536) | (uu5Var.i(gt5Var) ? 1048576 : 524288) | (uu5Var.i(ut5Var) ? 8388608 : 4194304) | (uu5Var.i(ut5Var2) ? 67108864 : 33554432) | (uu5Var.i(gt5Var2) ? 536870912 : 268435456);
        if (uu5Var.Y(i2 & 1, ((306783379 & i2) == 306783378 && ((uu5Var.i(gt5Var3) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            mx6 mx6Var = f75Var != null ? f75Var.a : null;
            if (mx6Var == null) {
                z4 = (f75Var != null ? f75Var.c : null) == null;
            }
            v76.d(Boolean.valueOf(z4), null, ayc.o0(300, 0, null, 6), "tabLoading", ul8.N(-2084879079, new l10(mx6Var, g75Var, k3bVar, z3, f75Var, gt5Var, z2, ea6Var, ut5Var, ut5Var2, gt5Var2, gt5Var3), uu5Var), uu5Var, 27648, 2);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(f75Var, z2, z3, k3bVar, ea6Var, gt5Var, ut5Var, ut5Var2, gt5Var2, gt5Var3, i) { // from class: s65
                public final /* synthetic */ ut5 A;
                public final /* synthetic */ gt5 B;
                public final /* synthetic */ gt5 C;
                public final /* synthetic */ f75 t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ k3b w;
                public final /* synthetic */ ea6 x;
                public final /* synthetic */ gt5 y;
                public final /* synthetic */ ut5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    cs4.h(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static Object h0(ba0 ba0Var, la3 la3Var) {
        return f0(ba0Var, new ArrayList(), la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x035a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0388  */
    /* JADX WARN: Code duplicated, block: B:126:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:129:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:132:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:136:0x03fa  */
    public static final void i(final h75 h75Var, final wj2 wj2Var, final ea6 ea6Var, final float f, final String str, final gt5 gt5Var, final ut5 ut5Var, final ut5 ut5Var2, final gt5 gt5Var2, final gt5 gt5Var3, uu5 uu5Var, final int i) {
        uu5 uu5Var2;
        hc3 hc3Var;
        byte b;
        qx3 qx3Var;
        s8a s8aVar;
        jy1 jy1Var;
        byte b2;
        boolean z2;
        boolean z3;
        gt5 gt5Var4;
        boolean z4;
        Object objT;
        boolean z5;
        boolean zG;
        Object objT2;
        uu5 uu5Var3 = uu5Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        uu5Var3.k0(1271870926);
        int i2 = i | (uu5Var3.g(h75Var) ? 4 : 2) | (uu5Var3.g(wj2Var) ? 32 : 16) | (uu5Var3.g(ea6Var) ? 256 : 128) | (uu5Var3.d(f) ? 2048 : 1024) | (uu5Var3.g(str) ? 16384 : 8192) | (uu5Var3.i(gt5Var) ? 131072 : 65536) | (uu5Var3.i(ut5Var) ? 1048576 : 524288) | (uu5Var3.i(ut5Var2) ? 8388608 : 4194304) | (uu5Var3.i(gt5Var2) ? 67108864 : 33554432) | (uu5Var3.i(gt5Var3) ? 536870912 : 268435456);
        if (uu5Var3.Y(i2 & 1, (i2 & 306783379) != 306783378)) {
            mx6 mx6Var = h75Var.b;
            g75 g75Var = h75Var.c;
            e4a e4aVarN = tl8.N(mx6Var, uu5Var3);
            int iIndexOf = ((mx6) e4aVarN.getValue()).indexOf(g75Var);
            if (iIndexOf < 0) {
                iIndexOf = 0;
            }
            boolean zG2 = uu5Var3.g(e4aVarN);
            Object objT3 = uu5Var3.T();
            jy1 jy1Var2 = a13.a;
            if (zG2 || objT3 == jy1Var2) {
                objT3 = new l94(e4aVarN, (byte) 21);
                uu5Var3.t0(objT3);
            }
            qx3 qx3VarB = w2b.b(iIndexOf, (et5) objT3, uu5Var3, 0, 2);
            Object objT4 = uu5Var3.T();
            if (objT4 == jy1Var2) {
                objT4 = jn4.B(uu5Var3);
                uu5Var3.t0(objT4);
            }
            hc3 hc3Var2 = (hc3) objT4;
            boolean zG3 = uu5Var3.g(qx3VarB) | uu5Var3.g(e4aVarN) | ((i2 & 458752) == 131072);
            Object objT5 = uu5Var3.T();
            if (zG3 || objT5 == jy1Var2) {
                objT5 = new a75(qx3VarB, e4aVarN, gt5Var, null);
                uu5Var3.t0(objT5);
            }
            jn4.h((ut5) objT5, uu5Var3, qx3VarB);
            mx6 mx6Var2 = h75Var.b;
            boolean zG4 = uu5Var3.g(e4aVarN) | ((i2 & 14) == 4) | uu5Var3.g(qx3VarB);
            Object objT6 = uu5Var3.T();
            if (zG4 || objT6 == jy1Var2) {
                hc3Var = hc3Var2;
                b = 2;
                objT6 = new xg3(h75Var, qx3VarB, e4aVarN, null, (byte) 11);
                qx3Var = qx3VarB;
                s8aVar = null;
                uu5Var3.t0(objT6);
            } else {
                qx3Var = qx3VarB;
                hc3Var = hc3Var2;
                b = 2;
                s8aVar = null;
            }
            jn4.i(g75Var, mx6Var2, (ut5) objT6, uu5Var3);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarL = e77.L(ttf.d(pr9Var, 1.0f), wj2Var, s8aVar);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarL);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z6 = uu5Var3.T;
            za7 za7Var = ci7.l0;
            if (z6) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, bo2VarA);
            tl8.P(e00Var3, uu5Var3, scbVarM);
            tb2.x(iHashCode, uu5Var3, e00Var2, uu5Var3);
            tl8.P(e00Var, uu5Var3, sr9VarF0);
            ayc.k(uu5Var3, ttf.h(pr9Var, f));
            wj2Var.getClass();
            sr9 sr9VarJ = qt.J(dtk.h(pr9Var), new t6((Object) wj2Var, (byte) 5));
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarJ);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, wa9VarC);
            tl8.P(e00Var3, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var2, uu5Var3);
            tl8.P(e00Var, uu5Var3, sr9VarF1);
            f75 f75Var = (f75) h75Var.a.get(g75.q);
            Iterable iterable = f75Var != null ? f75Var.a : null;
            if (iterable == null) {
                iterable = mp4.q;
            }
            List<w35> listQ1 = ql2.q1(iterable, 4);
            uu5Var3.i0(-941333914);
            ArrayList arrayList = new ArrayList(rl2.t0(listQ1, 10));
            for (w35 w35Var : listQ1) {
                uu5 uu5Var4 = uu5Var3;
                arrayList.add(e77.R(w35Var.c, w35Var.b, w35Var.f, w35Var.a, uu5Var4, 0));
                uu5Var3 = uu5Var4;
                qx3Var = qx3Var;
            }
            qx3 qx3Var2 = qx3Var;
            uu5 uu5Var5 = uu5Var3;
            uu5Var5.r(false);
            g(arrayList, h75Var, str, null, uu5Var5, ((i2 << 3) & 112) | ((i2 >> 6) & 896));
            uu5Var5.r(true);
            sr9 sr9VarH = ttf.h(leg.G0(ttf.f(pr9Var, 1.0f), 16.0f, 8.0f), 40.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var5, 48);
            int iHashCode3 = Long.hashCode(uu5Var5.U);
            scb scbVarM3 = uu5Var5.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var5, sr9VarH);
            u03.d.getClass();
            uu5Var5.m0();
            if (uu5Var5.T) {
                uu5Var5.l(za7Var);
            } else {
                uu5Var5.w0();
            }
            tl8.P(e00Var4, uu5Var5, xhdVarA);
            tl8.P(e00Var3, uu5Var5, scbVarM3);
            tb2.x(iHashCode3, uu5Var5, e00Var2, uu5Var5);
            tl8.P(e00Var, uu5Var5, sr9VarF2);
            mx6 mx6Var3 = h75Var.b;
            mx6 mx6Var4 = (mx6) e4aVarN.getValue();
            int iQ = qx3Var2.q();
            m2b m2bVar = qx3Var2.e;
            g75 g75Var2 = (g75) ql2.N0(iQ, mx6Var4);
            g75 g75Var3 = g75Var2 == null ? g75Var : g75Var2;
            hc3 hc3Var3 = hc3Var;
            boolean zI = uu5Var5.i(hc3Var3) | uu5Var5.g(qx3Var2) | uu5Var5.g(e4aVarN);
            Object objT7 = uu5Var5.T();
            if (zI) {
                jy1Var = jy1Var2;
            } else {
                jy1Var = jy1Var2;
                if (objT7 == jy1Var) {
                }
                b2 = b;
                mbc.d(mx6Var3, g75Var3, (gt5) objT7, new zz2((byte) 28), new xj7(1.0f, true), ((c4b) m2bVar.u).h(), ((b4b) m2bVar.v).h(), 0.0f, 0.0f, uu5Var5, 100663296, 544);
                z2 = h75Var.x;
                z3 = !z2;
                if (z2 || h75Var.b() || h75Var.c()) {
                    uu5Var5.i0(847233094);
                    ayc.k(uu5Var5, ttf.t(pr9Var, 8.0f));
                    gt5Var4 = gt5Var;
                    m26.f(null, ul8.N(-1054271545, new t31(h75Var, gt5Var4, z3, b2), uu5Var5), uu5Var5, 48, 1);
                    z4 = false;
                    uu5Var5.r(false);
                } else {
                    uu5Var5.i0(848286350);
                    z4 = false;
                    uu5Var5.r(false);
                    gt5Var4 = gt5Var;
                }
                uu5Var5.r(true);
                objT = uu5Var5.T();
                if (objT == jy1Var) {
                    objT = fk2.g(uu5Var5);
                }
                ck5 ck5Var = (ck5) objT;
                e1g e1gVar = (e1g) uu5Var5.k(x13.m);
                if (h75Var.y || !h75Var.c()) {
                    z5 = true;
                } else {
                    z4 = true;
                    z5 = true;
                }
                jy1 jy1Var3 = jy1Var;
                boolean z7 = z5;
                ul8.f(z4, null, null, null, null, ul8.N(-1905211584, new vh((Object) h75Var, (Object) gt5Var4, (Object) e1gVar, (Object) ck5Var, (byte) 13), uu5Var5), uu5Var5, 1572870, 30);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                sr9 sr9VarF = ttf.f(new xj7(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, z7), 1.0f);
                zG = uu5Var5.g(e4aVarN);
                objT2 = uu5Var5.T();
                if (zG || objT2 == jy1Var3) {
                    objT2 = new vj3(e4aVarN, (byte) 11);
                    uu5Var5.t0(objT2);
                }
                e77.d(qx3Var2, sr9VarF, null, null, 0, 0.0f, null, null, false, (gt5) objT2, null, null, null, null, ul8.N(152190136, new w31((Object) h75Var, (Object) ea6Var, (Object) gt5Var, (qt5) ut5Var, (qt5) ut5Var2, gt5Var2, gt5Var3, e4aVarN, (byte) 1), uu5Var), uu5Var, 0, 196608, 31740);
                uu5Var2 = uu5Var;
                uu5Var2.r(z7);
            }
            objT7 = new p65(hc3Var3, qx3Var2, e4aVarN, (byte) 0);
            uu5Var5.t0(objT7);
            b2 = b;
            mbc.d(mx6Var3, g75Var3, (gt5) objT7, new zz2((byte) 28), new xj7(1.0f, true), ((c4b) m2bVar.u).h(), ((b4b) m2bVar.v).h(), 0.0f, 0.0f, uu5Var5, 100663296, 544);
            z2 = h75Var.x;
            z3 = !z2;
            if (z2) {
                uu5Var5.i0(847233094);
                ayc.k(uu5Var5, ttf.t(pr9Var, 8.0f));
                gt5Var4 = gt5Var;
                m26.f(null, ul8.N(-1054271545, new t31(h75Var, gt5Var4, z3, b2), uu5Var5), uu5Var5, 48, 1);
                z4 = false;
                uu5Var5.r(false);
            } else {
                uu5Var5.i0(847233094);
                ayc.k(uu5Var5, ttf.t(pr9Var, 8.0f));
                gt5Var4 = gt5Var;
                m26.f(null, ul8.N(-1054271545, new t31(h75Var, gt5Var4, z3, b2), uu5Var5), uu5Var5, 48, 1);
                z4 = false;
                uu5Var5.r(false);
            }
            uu5Var5.r(true);
            objT = uu5Var5.T();
            if (objT == jy1Var) {
                objT = fk2.g(uu5Var5);
            }
            ck5 ck5Var2 = (ck5) objT;
            e1g e1gVar2 = (e1g) uu5Var5.k(x13.m);
            if (h75Var.y) {
                z5 = true;
            } else {
                z5 = true;
            }
            jy1 jy1Var4 = jy1Var;
            boolean z8 = z5;
            ul8.f(z4, null, null, null, null, ul8.N(-1905211584, new vh((Object) h75Var, (Object) gt5Var4, (Object) e1gVar2, (Object) ck5Var2, (byte) 13), uu5Var5), uu5Var5, 1572870, 30);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            sr9 sr9VarF3 = ttf.f(new xj7(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, z8), 1.0f);
            zG = uu5Var5.g(e4aVarN);
            objT2 = uu5Var5.T();
            if (zG) {
                objT2 = new vj3(e4aVarN, (byte) 11);
                uu5Var5.t0(objT2);
            } else {
                objT2 = new vj3(e4aVarN, (byte) 11);
                uu5Var5.t0(objT2);
            }
            e77.d(qx3Var2, sr9VarF3, null, null, 0, 0.0f, null, null, false, (gt5) objT2, null, null, null, null, ul8.N(152190136, new w31((Object) h75Var, (Object) ea6Var, (Object) gt5Var, (qt5) ut5Var, (qt5) ut5Var2, gt5Var2, gt5Var3, e4aVarN, (byte) 1), uu5Var), uu5Var, 0, 196608, 31740);
            uu5Var2 = uu5Var;
            uu5Var2.r(z8);
        } else {
            uu5Var2 = uu5Var3;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(wj2Var, ea6Var, f, str, gt5Var, ut5Var, ut5Var2, gt5Var2, gt5Var3, i) { // from class: r65
                public final /* synthetic */ gt5 A;
                public final /* synthetic */ gt5 B;
                public final /* synthetic */ wj2 t;
                public final /* synthetic */ ea6 u;
                public final /* synthetic */ float v;
                public final /* synthetic */ String w;
                public final /* synthetic */ gt5 x;
                public final /* synthetic */ ut5 y;
                public final /* synthetic */ ut5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    cs4.i(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final long i0(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    public static final void j(v2 v2Var, ea6 ea6Var, float f, ut5 ut5Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1942907154);
        int i2 = i | (uu5Var.i(v2Var) ? 4 : 2) | (uu5Var.g(ea6Var) ? 32 : 16) | (uu5Var.d(f) ? 256 : 128) | (uu5Var.i(ut5Var) ? 2048 : 1024);
        byte b = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            do7 do7VarA = fo7.a(0, 3, uu5Var);
            et5 et5VarB = f8d.b(uu5Var);
            boolean zG = uu5Var.g(et5VarB) | ((i2 & 7168) == 2048);
            Object objT = uu5Var.T();
            ja3 ja3Var = null;
            Object obj = a13.a;
            if (zG || objT == obj) {
                objT = new k93(et5VarB, ut5Var, ja3Var, b);
                uu5Var.t0(objT);
            }
            Object objG0 = q7b.g0(do7VarA, null, (wt5) objT, uu5Var, 14);
            sr9 sr9VarL = n86.l(ttf.d(pr9.q, 1.0f), ea6Var, 0.0f, uu5Var);
            s1b s1bVarM = leg.M(0.0f, 8.0f + f + 0.0f, 0.0f, 8.0f, 5);
            boolean zI = uu5Var.i(v2Var) | uu5Var.g(objG0);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == obj) {
                objT2 = new zh1(v2Var, objG0, (byte) 22);
                uu5Var.t0(objT2);
            }
            gk7.b(sr9VarL, do7VarA, s1bVarM, null, null, null, false, null, null, (gt5) objT2, uu5Var, 0, 0, 1016);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new da(v2Var, ea6Var, f, ut5Var, i, (byte) 2);
        }
    }

    public static final x0b j0(y0b y0bVar) {
        y0bVar.getClass();
        int i = bs4.b[y0bVar.ordinal()];
        if (i == 1) {
            return x0b.PURCHASED;
        }
        if (i == 2) {
            return x0b.FAMILY_SHARED;
        }
        if (i == 3) {
            return x0b.UNKNOWN;
        }
        if (i == 4) {
            return x0b.ASSIGNED;
        }
        qp3.c();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0211  */
    /* JADX WARN: Code duplicated, block: B:40:0x021a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0220  */
    /* JADX WARN: Code duplicated, block: B:46:0x0232  */
    /* JADX WARN: Code duplicated, block: B:48:0x0271  */
    /* JADX WARN: Code duplicated, block: B:51:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x02ae  */
    public static final void k(w35 w35Var, int i, sr9 sr9Var, sr9 sr9Var2, uu5 uu5Var, int i2) {
        sr9 sr9Var3;
        Object obj;
        za7 za7Var;
        int i3;
        int i4;
        String strL;
        StringBuilder sb;
        Integer num;
        String string;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1422861595);
        int i5 = i2 | (uu5Var2.i(w35Var) ? 4 : 2) | (uu5Var2.e(i) ? 32 : 16) | (uu5Var2.g(sr9Var) ? 256 : 128) | 3072;
        if (uu5Var2.Y(i5 & 1, (i5 & 1171) != 1170)) {
            Context context = (Context) uu5Var2.k(st.b);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 12.0f, 8.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var2 = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var2);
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
            r4h.b("#" + i, ttf.v(pr9Var, 32.0f, 0.0f, 2), akd.n(uu5Var2).s, null, 0L, null, po5.z, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, akd.o(uu5Var2).n, uu5Var, 1572912, 3072, 121784);
            ayc.k(uu5Var, ttf.t(pr9Var, 8.0f));
            gjg.a(ttf.q(pr9Var, 40.0f, 60.0f), khd.b(4.0f), akd.n(uu5Var).r, 0L, 0.0f, 0.0f, null, ul8.N(-1780910906, new v65(w35Var, context, (byte) 0), uu5Var), uu5Var, 12582918, 120);
            xj7 xj7VarH = fk2.h(pr9Var, 12.0f, uu5Var, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, xj7VarH);
            uu5Var.m0();
            if (uu5Var.T) {
                za7Var = za7Var2;
                uu5Var.l(za7Var);
            } else {
                za7Var = za7Var2;
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            za7 za7Var3 = za7Var;
            r4h.b(w35Var.d, null, akd.n(uu5Var).q, null, 0L, null, po5.y, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).k, uu5Var, 1572864, 24960, 110522);
            uu5Var2 = uu5Var;
            int iOrdinal = w35Var.c.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    uu5Var2.i0(1141078034);
                    uu5Var2.r(false);
                    strL = null;
                } else {
                    i3 = -1902855725;
                    i4 = R.string.media_type_show;
                }
                sb = new StringBuilder();
                num = w35Var.e;
                if (num != null) {
                    sb.append(num.intValue());
                }
                if (strL != null) {
                    if (sb.length() > 0) {
                        sb.append(" · ");
                    }
                    sb.append(strL);
                }
                string = sb.toString();
                if (string.length() > 0) {
                    uu5Var2.i0(1141407348);
                    r4h.b(string, null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).l, uu5Var, 0, 0, 131066);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(1141608631);
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                ayc.k(uu5Var2, ttf.t(pr9Var, 8.0f));
                sr9Var3 = sr9Var;
                sr9 sr9VarP = ttf.p(sr9Var3, 48.0f);
                wa9 wa9VarC = tn1.c(xe8.y, false);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarP);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var3);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC);
                tl8.P(e00Var2, uu5Var2, scbVarM3);
                tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF2);
                rs6.a(cz1.h0(), ual.d0(R.string.cd_drag_handle, uu5Var2), ttf.p(pr9Var, 24.0f), akd.n(uu5Var2).s, uu5Var2, 384, 0);
                uu5Var2.r(true);
                uu5Var2.r(true);
                obj = pr9Var;
            } else {
                i3 = -1902858156;
                i4 = R.string.media_type_movie;
            }
            strL = cg5.l(uu5Var2, i3, i4, uu5Var2, false);
            sb = new StringBuilder();
            num = w35Var.e;
            if (num != null) {
                sb.append(num.intValue());
            }
            if (strL != null) {
                if (sb.length() > 0) {
                    sb.append(" · ");
                }
                sb.append(strL);
            }
            string = sb.toString();
            if (string.length() > 0) {
                uu5Var2.i0(1141407348);
                r4h.b(string, null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).l, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1141608631);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            ayc.k(uu5Var2, ttf.t(pr9Var, 8.0f));
            sr9Var3 = sr9Var;
            sr9 sr9VarP2 = ttf.p(sr9Var3, 48.0f);
            wa9 wa9VarC2 = tn1.c(xe8.y, false);
            int iHashCode4 = Long.hashCode(uu5Var2.U);
            scb scbVarM4 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarP2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var3);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC2);
            tl8.P(e00Var2, uu5Var2, scbVarM4);
            tb2.x(iHashCode4, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            rs6.a(cz1.h0(), ual.d0(R.string.cd_drag_handle, uu5Var2), ttf.p(pr9Var, 24.0f), akd.n(uu5Var2).s, uu5Var2, 384, 0);
            uu5Var2.r(true);
            uu5Var2.r(true);
            obj = pr9Var;
        } else {
            sr9Var3 = sr9Var;
            uu5Var2.b0();
            obj = sr9Var2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((byte) 11, i, i2, (Object) w35Var, (Object) sr9Var3, obj);
        }
    }

    public static final icb k0(jcb jcbVar) {
        jcbVar.getClass();
        int i = bs4.a[jcbVar.ordinal()];
        if (i == 1) {
            return icb.NORMAL;
        }
        if (i == 2) {
            return icb.INTRO;
        }
        if (i == 3) {
            return icb.TRIAL;
        }
        if (i == 4) {
            return icb.PREPAID;
        }
        qp3.c();
        return null;
    }

    public static final void l(boolean z2, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        long j;
        uu5Var.k0(-1284152998);
        int i2 = i | (uu5Var.h(z2) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            sr9 sr9VarX = hoe.X(ttf.f(sr9Var, 1.0f));
            if (zBooleanValue) {
                uu5Var.i0(-1415403963);
                uu5Var.r(false);
                j = 0;
            } else {
                uu5Var.i0(-1415402591);
                long j2 = ((pl8) uu5Var.k(sl8.a)).a.p;
                uu5Var.r(false);
                j = j2;
            }
            gjg.a(sr9VarX, null, j, ((pl8) uu5Var.k(sl8.a)).a.q, 0.0f, 0.0f, null, ul8.N(-82678945, new m65(zBooleanValue, et5Var, et5Var2, z2), uu5Var), uu5Var, 12582912, 114);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9(z2, (Object) et5Var, (Object) et5Var2, (Object) sr9Var, i, (byte) 14);
        }
    }

    public static CharSequence l0(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v5 */
    public static final void m(et5 et5Var, final ut5 ut5Var, final ut5 ut5Var2, final gt5 gt5Var, final gt5 gt5Var2, final x75 x75Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        int i2;
        ?? r12;
        Object obj;
        String str;
        fu5 fu5Var;
        nj3 nj3Var;
        Object obj2;
        fj3 fj3Var;
        int i3;
        uu5 uu5Var3;
        fu5 fu5Var2;
        Object obj3;
        final e4a e4aVar;
        boolean z2;
        uu5 uu5Var4;
        et5Var.getClass();
        ut5Var.getClass();
        ut5Var2.getClass();
        gt5Var.getClass();
        gt5Var2.getClass();
        uu5Var.k0(-722868838);
        byte b = 4;
        int i4 = i | (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.i(ut5Var) ? 32 : 16) | (uu5Var.i(ut5Var2) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024) | (uu5Var.i(gt5Var2) ? 16384 : 8192) | (uu5Var.i(x75Var) ? 131072 : 65536);
        if (uu5Var.Y(i4 & 1, (i4 & 74899) != 74898)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            e4a e4aVarB = zsk.B(x75Var.l, uu5Var);
            boolean zG = uu5Var.g(x75Var);
            Object objT = uu5Var.T();
            Object obj4 = a13.a;
            if (zG || objT == obj4) {
                i2 = 1;
                r12 = 0;
                obj = obj4;
                Object unVar = new un(1, x75Var, x75.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/favourites/FavouritesAction;)V", 0, (byte) 20);
                uu5Var.t0(unVar);
                objT = unVar;
            } else {
                i2 = 1;
                r12 = 0;
                obj = obj4;
            }
            fu5 fu5Var3 = (fu5) objT;
            boolean z3 = ((h75) e4aVarB.getValue()).o;
            boolean zG2 = uu5Var.g(fu5Var3);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == obj) {
                objT2 = new l65(fu5Var3, r12);
                uu5Var.t0(objT2);
            }
            d26.a(r12, r12, (et5) objT2, uu5Var, z3);
            Context context = (Context) uu5Var.k(st.b);
            yd9 yd9Var = ((h75) e4aVarB.getValue()).i;
            nj3 nj3Var2 = null;
            boolean z4 = false;
            if (yd9Var == null) {
                uu5Var.i0(-18818891);
                uu5Var.r(r12);
                str = null;
            } else {
                uu5Var.i0(1107771596);
                String strT = ck7.T(yd9Var, uu5Var);
                uu5Var.r(r12);
                str = strT;
            }
            boolean zG3 = uu5Var.g(str) | uu5Var.i(context) | uu5Var.g(fu5Var3);
            Object objT3 = uu5Var.T();
            if (zG3 || objT3 == obj) {
                Object iw1Var = new iw1(str, context, fu5Var3, z4 ? 1 : 0, (byte) 6);
                fu5Var = fu5Var3;
                uu5Var.t0(iw1Var);
                objT3 = iw1Var;
            } else {
                fu5Var = fu5Var3;
            }
            jn4.h((ut5) objT3, uu5Var, str);
            wzi wziVarA = zl9.a(uu5Var);
            zk4 zk4Var = zl9.a;
            uu5 uu5Var5 = uu5Var;
            qnc qncVar = (qnc) d26.R(r1d.a(qnc.class), wziVarA, null, (szi) uu5Var.k(zk4Var), v76.I(wziVarA), uu5Var5);
            wzi wziVarA2 = zl9.a(uu5Var5);
            fj3 fj3Var2 = (fj3) d26.R(r1d.a(fj3.class), wziVarA2, null, (szi) uu5Var5.k(zk4Var), v76.I(wziVarA2), uu5Var5);
            snc sncVar = ((h75) e4aVarB.getValue()).n;
            if (sncVar == null) {
                uu5Var5.i0(-18390037);
                uu5Var5.r(r12);
                fj3Var = fj3Var2;
                obj2 = obj;
                uu5Var3 = uu5Var5;
                i3 = r12;
            } else {
                uu5Var5.i0(-18390036);
                boolean zG4 = uu5Var5.g(fu5Var);
                Object objT4 = uu5Var5.T();
                if (zG4 || objT4 == obj) {
                    objT4 = new l65(fu5Var, b);
                    uu5Var5.t0(objT4);
                }
                et5 et5Var2 = (et5) objT4;
                wh9 wh9Var = sncVar.b;
                Integer num = sncVar.e;
                String str2 = sncVar.c;
                String str3 = sncVar.a;
                int iOrdinal = wh9Var.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != i2) {
                        fj3Var2 = fj3Var2;
                    } else {
                        String str4 = sncVar.k;
                        String str5 = sncVar.j;
                        Double d = sncVar.f;
                        String str6 = sncVar.I;
                        String str7 = sncVar.r;
                        Integer num2 = sncVar.q;
                        String str8 = sncVar.s;
                        Integer num3 = sncVar.t;
                        str3.getClass();
                        str2.getClass();
                        nj3Var = new nj3(r48.t, str3, str2, num != null ? String.valueOf(num.intValue()) : null, str4, str5, d, str6, str7, num2, str8, num3, null, null, null, null, null, null, 258048);
                    }
                    obj2 = obj;
                    nj3 nj3Var3 = nj3Var2;
                    fj3Var = fj3Var2;
                    roc.a(sncVar, qncVar, et5Var2, null, null, null, fj3Var, nj3Var3, null, null, null, null, null, uu5Var, 0, 0, 7992);
                    uu5 uu5Var6 = uu5Var;
                    i3 = 0;
                    uu5Var6.r(false);
                    uu5Var3 = uu5Var6;
                } else {
                    String str9 = sncVar.k;
                    String str10 = sncVar.j;
                    Double d2 = sncVar.f;
                    String str11 = sncVar.I;
                    String str12 = sncVar.r;
                    Integer num4 = sncVar.q;
                    String str13 = sncVar.s;
                    str3.getClass();
                    str2.getClass();
                    nj3Var = new nj3(r48.q, str3, str2, num != null ? String.valueOf(num.intValue()) : null, str9, str10, d2, str11, str12, num4, str13, null, null, null, null, null, null, null, 260096);
                }
                nj3Var2 = nj3Var;
                obj2 = obj;
                nj3 nj3Var4 = nj3Var2;
                fj3Var = fj3Var2;
                roc.a(sncVar, qncVar, et5Var2, null, null, null, fj3Var, nj3Var4, null, null, null, null, null, uu5Var, 0, 0, 7992);
                uu5 uu5Var7 = uu5Var;
                i3 = 0;
                uu5Var7.r(false);
                uu5Var3 = uu5Var7;
            }
            tl8.b(fj3Var, uu5Var3, i3);
            byte b2 = 7;
            byte b3 = 6;
            if (((h75) e4aVarB.getValue()).m) {
                uu5Var3.i0(-17988741);
                e75 e75Var = ((h75) e4aVarB.getValue()).d;
                d75 d75Var = ((h75) e4aVarB.getValue()).e;
                fu5Var2 = fu5Var;
                boolean zG5 = uu5Var3.g(fu5Var2);
                Object objT5 = uu5Var3.T();
                obj3 = obj2;
                if (zG5 || objT5 == obj3) {
                    objT5 = new or4(fu5Var2, b2);
                    uu5Var3.t0(objT5);
                }
                gt5 gt5Var3 = (gt5) objT5;
                boolean zG6 = uu5Var3.g(fu5Var2);
                Object objT6 = uu5Var3.T();
                if (zG6 || objT6 == obj3) {
                    objT6 = new l65(fu5Var2, (byte) 5);
                    uu5Var3.t0(objT6);
                }
                et5 et5Var3 = (et5) objT6;
                boolean zG7 = uu5Var3.g(fu5Var2);
                Object objT7 = uu5Var3.T();
                if (zG7 || objT7 == obj3) {
                    objT7 = new l65(fu5Var2, b3);
                    uu5Var3.t0(objT7);
                }
                q(e75Var, d75Var, gt5Var3, et5Var3, (et5) objT7, uu5Var3, 0);
                uu5Var3.r(i3);
            } else {
                fu5Var2 = fu5Var;
                obj3 = obj2;
                uu5Var3.i0(-17607224);
                uu5Var3.r(i3);
            }
            final ea6 ea6VarQ = n86.q(uu5Var3);
            egc egcVar = sl8.a;
            long j = ((pl8) uu5Var3.k(egcVar)).a.p;
            long j2 = ((pl8) uu5Var3.k(egcVar)).a.a;
            WeakHashMap weakHashMap = mak.w;
            final float fD = nal.c(e9e.j(uu5Var3).f, uu5Var3).d();
            whc whcVarO0 = leg.O0(uu5Var3);
            Object[] objArr = new Object[i3];
            Object objT8 = uu5Var3.T();
            if (objT8 == obj3) {
                objT8 = new ee4((byte) 17);
                uu5Var3.t0(objT8);
            }
            final wj2 wj2Var = (wj2) bf3.Y(objArr, wj2.u, (et5) objT8, uu5Var3, 384);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            boolean z5 = ((h75) e4aVarB.getValue()).g;
            boolean z6 = (((h75) e4aVarB.getValue()).l || ((h75) e4aVarB.getValue()).o) ? i3 : 1;
            boolean zG8 = uu5Var3.g(fu5Var2);
            Object objT9 = uu5Var3.T();
            if (zG8 || objT9 == obj3) {
                objT9 = new l65(fu5Var2, b2);
                uu5Var3.t0(objT9);
            }
            sr9 sr9VarN0 = leg.N0(sr9VarD, z5, whcVarO0, z6, (et5) objT9, 8);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, i3);
            Object obj5 = obj3;
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarN0);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z7 = uu5Var3.T;
            et5 et5Var4 = ci7.l0;
            if (z7) {
                uu5Var3.l(et5Var4);
            } else {
                uu5Var3.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var3, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var3, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var3, numValueOf);
            tl8.K(uu5Var3);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var3, sr9VarF0);
            yn1 yn1Var = yn1.a;
            tn1.a(0, uu5Var3, v76.v(n86.l(yn1Var.b(pr9Var), ea6VarQ, -2.0f, uu5Var3), new fv7(bn1.O(new wl2(wl2.c(0.14f, j2)), new wl2(wl2.c(0.06f, j2)), new wl2(j), new wl2(j)), null, 0L, ((long) Float.floatToRawIntBits(1200.0f)) & 4294967295L), null, 6));
            if (((h75) e4aVarB.getValue()).o) {
                uu5Var3.i0(-952145558);
                v2 v2Var = ((h75) e4aVarB.getValue()).p;
                if (v2Var == null) {
                    v2Var = dvf.t;
                }
                float f = fD + 64.0f + 0.0f;
                boolean zG9 = uu5Var3.g(fu5Var2);
                Object objT10 = uu5Var3.T();
                if (zG9 || objT10 == obj5) {
                    objT10 = new f6(fu5Var2, (byte) 28);
                    uu5Var3.t0(objT10);
                }
                j(v2Var, ea6VarQ, f, (ut5) objT10, uu5Var, 0);
                boolean z8 = ((h75) e4aVarB.getValue()).q;
                boolean zG10 = uu5Var.g(fu5Var2);
                Object objT11 = uu5Var.T();
                if (zG10 || objT11 == obj5) {
                    objT11 = new l65(fu5Var2, (byte) 1);
                    uu5Var.t0(objT11);
                }
                et5 et5Var5 = (et5) objT11;
                boolean zG11 = uu5Var.g(fu5Var2);
                Object objT12 = uu5Var.T();
                if (zG11 || objT12 == obj5) {
                    objT12 = new l65(fu5Var2, (byte) 2);
                    uu5Var.t0(objT12);
                }
                l(z8, et5Var5, (et5) objT12, bn1.o0(pr9Var, 1.0f), uu5Var, 3072);
                uu5Var.r(false);
                uu5Var4 = uu5Var;
                e4aVar = e4aVarB;
            } else {
                uu5Var3.i0(-951415508);
                final fu5 fu5Var4 = fu5Var2;
                e4aVar = e4aVarB;
                v76.d(Boolean.valueOf(((h75) e4aVarB.getValue()).f), null, ayc.o0(300, 0, null, 6), "favouritesLoading", ul8.N(1537810900, new vt5() { // from class: o65
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.vt5
                    public final Object g(Object obj6, Object obj7, Object obj8) {
                        boolean zBooleanValue = ((Boolean) obj6).booleanValue();
                        uu5 uu5Var8 = (uu5) obj7;
                        int iIntValue = ((Integer) obj8).intValue();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= uu5Var8.h(zBooleanValue) ? 4 : 2;
                        }
                        if (uu5Var8.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                            float f2 = fD;
                            if (zBooleanValue) {
                                uu5Var8.i0(367527540);
                                cs4.n(f2 + 56.0f + 0.0f, 0, uu5Var8);
                                uu5Var8.r(false);
                            } else {
                                e4a e4aVar2 = e4aVar;
                                if (((h75) e4aVar2.getValue()).w) {
                                    uu5Var8.i0(367531504);
                                    sr9 sr9VarD2 = ttf.d(pr9.q, 1.0f);
                                    wa9 wa9VarC2 = tn1.c(xe8.y, false);
                                    int iHashCode2 = Long.hashCode(uu5Var8.U);
                                    scb scbVarM2 = uu5Var8.m();
                                    sr9 sr9VarF1 = v7h.f0(uu5Var8, sr9VarD2);
                                    u03.d.getClass();
                                    uu5Var8.m0();
                                    if (uu5Var8.T) {
                                        uu5Var8.l(ci7.l0);
                                    } else {
                                        uu5Var8.w0();
                                    }
                                    tl8.P(akd.y, uu5Var8, wa9VarC2);
                                    tl8.P(akd.x, uu5Var8, scbVarM2);
                                    tl8.P(akd.z, uu5Var8, Integer.valueOf(iHashCode2));
                                    tl8.K(uu5Var8);
                                    tl8.P(akd.w, uu5Var8, sr9VarF1);
                                    String strD0 = ual.d0(R.string.profile_section_hidden_by_user, uu5Var8);
                                    egc egcVar2 = sl8.a;
                                    r4h.b(strD0, null, ((pl8) uu5Var8.k(egcVar2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var8.k(egcVar2)).b.k, uu5Var8, 0, 0, 131066);
                                    uu5Var8.r(true);
                                    uu5Var8.r(false);
                                } else {
                                    yd9 yd9Var2 = ((h75) e4aVar2.getValue()).h;
                                    fu5 fu5Var5 = fu5Var4;
                                    if (yd9Var2 != null) {
                                        uu5Var8.i0(367546033);
                                        yd9 yd9Var3 = ((h75) e4aVar2.getValue()).h;
                                        boolean zG12 = uu5Var8.g(fu5Var5);
                                        Object objT13 = uu5Var8.T();
                                        if (zG12 || objT13 == a13.a) {
                                            objT13 = new l65(fu5Var5, (byte) 3);
                                            uu5Var8.t0(objT13);
                                        }
                                        dr4.c(yd9Var3, (et5) objT13, null, null, false, null, null, uu5Var8, 196608, 220);
                                        uu5Var8.r(false);
                                    } else {
                                        uu5Var8.i0(367554540);
                                        cs4.i((h75) e4aVar2.getValue(), wj2Var, ea6VarQ, f2 + 56.0f + 0.0f, x75Var.h, (gt5) fu5Var5, ut5Var, ut5Var2, gt5Var, gt5Var2, uu5Var8, 0);
                                        uu5Var8.r(false);
                                    }
                                }
                            }
                        } else {
                            uu5Var8.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, 27648, 2);
                boolean zG12 = uu5Var.g(wj2Var);
                Object objT13 = uu5Var.T();
                if (zG12 || objT13 == obj5) {
                    z2 = false;
                    objT13 = new q65(wj2Var, false ? 1 : 0);
                    uu5Var.t0(objT13);
                } else {
                    z2 = false;
                }
                r((et5) objT13, ea6VarQ, et5Var, bn1.o0(pr9Var, 1.0f), uu5Var, ((i4 << 6) & 896) | 3072);
                uu5 uu5Var8 = uu5Var;
                uu5Var8.r(z2);
                uu5Var4 = uu5Var8;
            }
            sr9 sr9VarJ0 = leg.J0(yn1Var.a(pr9Var, xe8.v), 0.0f, fD + 56.0f + 0.0f, 0.0f, 0.0f, 13);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var4.U);
            scb scbVarM2 = uu5Var4.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var4, sr9VarJ0);
            uu5Var4.m0();
            if (uu5Var4.T) {
                uu5Var4.l(et5Var4);
            } else {
                uu5Var4.w0();
            }
            tl8.P(e00Var, uu5Var4, wa9VarC2);
            tl8.P(e00Var2, uu5Var4, scbVarM2);
            tb2.x(iHashCode2, uu5Var4, e00Var3, uu5Var4);
            tl8.P(e00Var4, uu5Var4, sr9VarF1);
            mhc.a.a(whcVarO0, ((h75) e4aVar.getValue()).g, null, 0L, 0L, 0.0f, uu5Var, 1572864, 60);
            uu5 uu5Var9 = uu5Var;
            uu5Var9.r(true);
            uu5Var9.r(true);
            uu5Var2 = uu5Var9;
        } else {
            uu5 uu5Var10 = uu5Var;
            uu5Var10.b0();
            uu5Var2 = uu5Var10;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0((Object) et5Var, (Object) ut5Var, (Object) ut5Var2, (Object) gt5Var, (Object) gt5Var2, (Object) x75Var, i, (byte) 6);
        }
    }

    public static final void m0(sz3 sz3Var, gt5 gt5Var) {
        ick.H0(sz3Var, jw5.H, new u65(gt5Var, (byte) 3));
    }

    public static final void n(float f, int i, uu5 uu5Var) {
        uu5Var.k0(1759866545);
        int i2 = (uu5Var.d(f) ? 4 : 2) | i;
        byte b = 3;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(leg.J0(ttf.d(pr9Var, 1.0f), 0.0f, f, 0.0f, 0.0f, 13), 16.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            tn1.a(0, uu5Var, ere.g(uu5Var, dtk.g(ttf.h(ttf.f(leg.J0(pr9Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), 0.5f), 24.0f), khd.b(6.0f))));
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            uu5Var.i0(1683025565);
            for (int i3 = 0; i3 < 3; i3++) {
                tn1.a(0, uu5Var, ere.g(uu5Var, b3.h(16.0f, 16.0f, 16.0f, 16.0f, ttf.h(ttf.t(pr9Var, 72.0f), 32.0f))));
            }
            uu5Var.r(false);
            uu5Var.r(true);
            f(new xj7(1.0f, true), 0.0f, uu5Var, 48, 0);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pf0(f, i, b);
        }
    }

    public static final int n0(ea8 ea8Var, ArrayList arrayList, int i, int i2) {
        int iB = 0;
        int i3 = 3;
        ea8 ea8VarA = tl8.A(ea8Var, new zq3(iB, iB, i, i3));
        ea8 ea8VarA2 = tl8.A(ea8VarA, new zq3(iB, iB, i2 - 1, i3));
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            wu3 wu3Var = (wu3) obj;
            if (wu3Var.a.compareTo(ea8VarA2) >= 0 && wu3Var.a.compareTo(ea8VarA) <= 0) {
                arrayList2.add(obj);
            }
        }
        int size2 = arrayList2.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList2.get(i5);
            i5++;
            iB += ((wu3) obj2).b();
        }
        return iB;
    }

    public static final void o(e75 e75Var, boolean z2, d75 d75Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        cz2 cz2VarN;
        uu5Var.k0(864704136);
        byte b = 4;
        int i2 = i | (uu5Var.e(e75Var.ordinal()) ? 4 : 2) | (uu5Var.h(z2) ? 32 : 16) | (uu5Var.e(d75Var.ordinal()) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            String strD0 = ual.d0(dq4.p(e75Var), uu5Var);
            if (z2) {
                uu5Var.i0(-812561890);
                cz2VarN = ul8.N(2106277669, new kj4(d75Var, et5Var2, b), uu5Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-812343650);
                uu5Var.r(false);
                cz2VarN = null;
            }
            p7e.b(strD0, z2, et5Var, null, false, null, null, cz2VarN, uu5Var, (i2 & 112) | ((i2 >> 3) & 896), 120);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ob((Enum) e75Var, z2, (Enum) d75Var, et5Var, et5Var2, i, (byte) 12);
        }
    }

    public static final void q(e75 e75Var, d75 d75Var, gt5 gt5Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        uu5Var.k0(1009573966);
        int i2 = i | (uu5Var.e(e75Var.ordinal()) ? 4 : 2) | (uu5Var.e(d75Var.ordinal()) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            qf2.a(et5Var2, null, null, 0L, null, null, null, ul8.N(1700865173, new n65(e75Var, d75Var, gt5Var, et5Var, (byte) 0), uu5Var), uu5Var, ((i2 >> 12) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0(e75Var, d75Var, gt5Var, et5Var, et5Var2, i);
        }
    }

    public static final void r(et5 et5Var, ea6 ea6Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        uu5 uu5Var2;
        uu5Var.k0(1463686450);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(ea6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(et5Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            sr9 sr9VarH0 = leg.H0(ttf.h(hoe.X(ttf.f(sr9Var, 1.0f)), 56.0f), ((Boolean) uu5Var.k(n86.a)).booleanValue() ? 8.0f : 4.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            a18.b(et5Var2, ea6Var, pyk.y, uu5Var, ((i2 >> 6) & 14) | 384 | (i2 & 112));
            String strD0 = ual.d0(R.string.favourites, uu5Var);
            t5h t5hVar = ((pl8) uu5Var.k(sl8.a)).b.h;
            po5 po5Var = po5.z;
            sr9 sr9VarH1 = leg.H0(new xj7(1.0f, true), 8.0f, 0.0f, 2);
            boolean z2 = (i2 & 14) == 4;
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                objT = new qf(et5Var, (byte) 21);
                uu5Var.t0(objT);
            }
            r4h.b(strD0, ick.Z(sr9VarH1, (gt5) objT), 0L, null, 0L, null, po5Var, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, 1572864, 24960, 110524);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lm((Object) et5Var, (Object) ea6Var, (Object) et5Var2, sr9Var, i, (byte) 8);
        }
    }

    public static final void s(sk5 sk5Var, final et5 et5Var, sr9 sr9Var, final boolean z2, final boolean z3, et5 et5Var2, et5 et5Var3, et5 et5Var4, uu5 uu5Var, final int i, final int i2) {
        final et5 et5Var5;
        int i3;
        et5 et5Var6;
        int i4;
        et5 et5Var7;
        int i5;
        sk5 sk5Var2;
        sr9 sr9Var2;
        final et5 et5Var8;
        final et5 et5Var9;
        et5 et5Var10;
        et5 et5Var11;
        et5 et5Var12;
        et5 et5Var13;
        et5 et5Var14;
        et5 et5Var15;
        uu5 uu5Var2 = uu5Var;
        sk5Var.getClass();
        et5Var.getClass();
        uu5Var2.k0(-883595556);
        int i6 = i | (uu5Var2.g(sk5Var) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | 384 | (uu5Var2.h(z3) ? 16384 : 8192);
        int i7 = i2 & 32;
        if (i7 != 0) {
            i3 = i6 | 196608;
            et5Var5 = et5Var2;
        } else {
            et5Var5 = et5Var2;
            i3 = i6 | (uu5Var2.i(et5Var5) ? 131072 : 65536);
        }
        int i8 = i2 & 64;
        if (i8 != 0) {
            i4 = i3 | 1572864;
            et5Var6 = et5Var3;
        } else {
            et5Var6 = et5Var3;
            i4 = i3 | (uu5Var2.i(et5Var6) ? 1048576 : 524288);
        }
        int i9 = i2 & 128;
        if (i9 != 0) {
            i5 = i4 | 12582912;
            et5Var7 = et5Var4;
        } else {
            et5Var7 = et5Var4;
            i5 = i4 | (uu5Var2.i(et5Var7) ? 8388608 : 4194304);
        }
        if (uu5Var2.Y(i5 & 1, (4793491 & i5) != 4793490)) {
            et5 et5Var16 = i7 != 0 ? null : et5Var5;
            et5 et5Var17 = i8 != 0 ? null : et5Var6;
            et5 et5Var18 = i9 == 0 ? et5Var7 : null;
            Context context = (Context) uu5Var2.k(st.b);
            sui suiVar = sk5Var.c;
            long jC = wl2.c(0.3f, akd.n(uu5Var2).A);
            pr9 pr9Var = pr9.q;
            int i10 = i5;
            et5 et5Var19 = et5Var16;
            et5 et5Var20 = et5Var18;
            et5 et5Var21 = et5Var17;
            sr9 sr9VarG0 = leg.G0(ayc.q(ttf.f(pr9Var, 1.0f), false, null, null, et5Var, 15), 16.0f, 12.0f);
            qg1 qg1Var = xe8.E;
            ce0 ce0Var = jn4.a;
            xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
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
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            sr9 sr9VarP = ttf.p(pr9Var, 48.0f);
            jhd jhdVar = khd.a;
            sr9 sr9VarF1 = leg.F0(ual.d(sr9VarP, 1.0f, jC, jhdVar), 2.0f);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarF1);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            hv6 hv6Var = new hv6(context);
            String str = suiVar.c;
            if (str == null) {
                str = "https://i2.wp.com/walter-r2.trakt.tv/hotlink-ok/placeholders/medium/zoidberg.png";
            }
            hv6Var.c = str;
            pr9 pr9Var2 = pr9Var;
            qgl.a(hv6Var.a(), ual.d0(R.string.profile_picture, uu5Var2), v76.w(dtk.g(ttf.p(pr9Var, 44.0f), jhdVar), akd.n(uu5Var2).r, qt.e), s73.a, uu5Var2, 1572864, 1976);
            uu5Var2.r(true);
            ayc.k(uu5Var2, ttf.t(pr9Var2, 12.0f));
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.e, xe8.G, uu5Var2, 6);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, xj7Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var2, 48);
            int iHashCode4 = Long.hashCode(uu5Var2.U);
            scb scbVarM4 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, pr9Var2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM4);
            tb2.x(iHashCode4, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF4);
            r4h.b(suiVar.b, ttf.v(pr9Var2, 0.0f, 150.0f, 1), akd.n(uu5Var2).o, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var2).j, uu5Var, 1572912, 24960, 110520);
            uu5 uu5Var3 = uu5Var;
            if (suiVar.f) {
                b3.r(6.0f, 1178999234, uu5Var3, uu5Var3, pr9Var2);
                r4h.b(ual.d0(R.string.vip, uu5Var3), null, fcb.Z(uu5Var), null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).o, uu5Var, 1572864, 0, 131002);
                uu5Var3 = uu5Var;
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(1179343272);
                uu5Var3.r(false);
            }
            uu5Var3.r(true);
            r4h.b(bjb.p("@", suiVar.a), null, akd.n(uu5Var3).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var3).k, uu5Var, 0, 24960, 110586);
            sk5Var2 = sk5Var;
            uu5Var2 = uu5Var;
            String strV0 = cz1.v0(sk5Var2.b);
            if (strV0 == null) {
                strV0 = "";
            }
            if (strV0.length() > 0) {
                uu5Var2.i0(-668941270);
                r4h.b(ual.e0(R.string.requested_time_ago, new Object[]{strV0}, uu5Var2), null, wl2.c(0.7f, akd.n(uu5Var2).s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).l, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-668679444);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            ayc.k(uu5Var2, ttf.t(pr9Var2, 8.0f));
            if (z3) {
                uu5Var2.i0(-1358091794);
                r4c.a(ttf.p(pr9Var2, 24.0f), 0L, 2.0f, 0L, 0, 0.0f, uu5Var2, 390, 58);
                uu5Var2.r(false);
                et5Var10 = et5Var21;
                et5Var11 = et5Var19;
            } else {
                jy1 jy1Var = a13.a;
                if (z2) {
                    uu5Var2.i0(-1357888682);
                    xhd xhdVarA3 = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var2, 6);
                    int iHashCode5 = Long.hashCode(uu5Var2.U);
                    scb scbVarM5 = uu5Var2.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var2, pr9Var2);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, xhdVarA3);
                    tl8.P(e00Var2, uu5Var2, scbVarM5);
                    tb2.x(iHashCode5, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF5);
                    s1b s1bVar = new s1b(12.0f, 6.0f, 12.0f, 6.0f);
                    s1b s1bVar2 = qr1.a;
                    jq1 jq1VarB = qr1.b(akd.n(uu5Var2).a, akd.n(uu5Var2).b, 0L, 0L, uu5Var2, 12);
                    boolean z5 = (i10 & 458752) == 131072;
                    Object objT = uu5Var2.T();
                    if (z5 || objT == jy1Var) {
                        et5Var14 = et5Var19;
                        objT = new ga(et5Var14, (byte) 13);
                        uu5Var2.t0(objT);
                    } else {
                        et5Var14 = et5Var19;
                    }
                    et5Var11 = et5Var14;
                    rpe.j((et5) objT, null, false, null, jq1VarB, null, null, s1bVar, null, d77.B, uu5Var, 817889280, 366);
                    boolean z6 = (i10 & 3670016) == 1048576;
                    Object objT2 = uu5Var.T();
                    if (z6 || objT2 == jy1Var) {
                        et5Var15 = et5Var21;
                        objT2 = new ga(et5Var15, (byte) 14);
                        uu5Var.t0(objT2);
                    } else {
                        et5Var15 = et5Var21;
                    }
                    et5Var10 = et5Var15;
                    rpe.u((et5) objT2, null, false, null, null, null, new s1b(12.0f, 6.0f, 12.0f, 6.0f), null, d77.C, uu5Var, 817889280, 382);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(true);
                    uu5Var2.r(false);
                } else {
                    et5Var10 = et5Var21;
                    et5Var11 = et5Var19;
                    uu5Var2.i0(-1356658633);
                    boolean z7 = (i10 & 29360128) == 8388608;
                    Object objT3 = uu5Var2.T();
                    if (z7 || objT3 == jy1Var) {
                        et5Var12 = et5Var20;
                        objT3 = new ga(et5Var12, (byte) 15);
                        uu5Var2.t0(objT3);
                    } else {
                        et5Var12 = et5Var20;
                    }
                    et5Var13 = et5Var12;
                    rpe.u((et5) objT3, null, false, null, null, null, new s1b(12.0f, 6.0f, 12.0f, 6.0f), null, d77.D, uu5Var, 817889280, 382);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                et5Var5 = et5Var11;
                et5Var9 = et5Var13;
                et5Var8 = et5Var10;
                sr9Var2 = pr9Var2;
            }
            et5Var13 = et5Var20;
            uu5Var2.r(true);
            et5Var5 = et5Var11;
            et5Var9 = et5Var13;
            et5Var8 = et5Var10;
            sr9Var2 = pr9Var2;
        } else {
            sk5Var2 = sk5Var;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
            et5Var8 = et5Var6;
            et5Var9 = et5Var7;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final sk5 sk5Var3 = sk5Var2;
            final sr9 sr9Var3 = sr9Var2;
            f0dVarW.d = new ut5(et5Var, sr9Var3, z2, z3, et5Var5, et5Var8, et5Var9, i, i2) { // from class: tk5
                public final /* synthetic */ short A;
                public final /* synthetic */ et5 t;
                public final /* synthetic */ sr9 u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ et5 x;
                public final /* synthetic */ et5 y;
                public final /* synthetic */ et5 z;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.A = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(3073);
                    cs4.s(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, (uu5) obj, iK, this.A);
                    return woi.a;
                }
            };
        }
    }

    public static final void t(final et5 et5Var, final cz2 cz2Var, sr9 sr9Var, final cz2 cz2Var2, final cz2 cz2Var3, final cz2 cz2Var4, v64 v64Var, ea6 ea6Var, uu5 uu5Var, final int i, final int i2) {
        int i3;
        ea6 ea6Var2;
        final sr9 sr9Var2;
        final v64 v64Var2;
        final ea6 ea6Var3;
        sr9 sr9Var3;
        int i4;
        v64 v64Var3;
        sr9 sr9VarJ;
        long jE;
        et5Var.getClass();
        uu5Var.k0(-266473656);
        if ((i & 6) == 0) {
            i3 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 32 : 16;
        }
        int i5 = i3 | 384;
        if ((i & 3072) == 0) {
            i5 |= uu5Var.i(cz2Var2) ? 2048 : 1024;
        }
        int i6 = i5 | 24576;
        if ((196608 & i) == 0) {
            i6 |= uu5Var.i(cz2Var3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i6 |= uu5Var.i(cz2Var4) ? 1048576 : 524288;
        }
        int i7 = i6 | 12582912;
        if ((100663296 & i) == 0) {
            if ((i2 & 256) == 0) {
                ea6Var2 = ea6Var;
                int i8 = uu5Var.g(ea6Var2) ? 67108864 : 33554432;
                i7 |= i8;
            } else {
                ea6Var2 = ea6Var;
            }
            i7 |= i8;
        } else {
            ea6Var2 = ea6Var;
        }
        if (uu5Var.Y(i7 & 1, (38347923 & i7) != 38347922)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                v64 v64Var4 = new v64(true, true, true, true);
                int i9 = i2 & 256;
                sr9Var3 = pr9.q;
                if (i9 != 0) {
                    ea6Var2 = (ea6) uu5Var.k(n86.f);
                    i7 &= -234881025;
                }
                i4 = i7;
                v64Var3 = v64Var4;
            } else {
                uu5Var.b0();
                if ((i2 & 256) != 0) {
                    i7 &= -234881025;
                }
                sr9Var3 = sr9Var;
                v64Var3 = v64Var;
                i4 = i7;
            }
            uu5Var.s();
            if (ea6Var2 == null) {
                uu5Var.i0(-1416562252);
                uu5Var.r(false);
                sr9VarJ = null;
            } else {
                uu5Var.i0(-1416562251);
                jhd jhdVar = n86.g;
                sr9VarJ = n86.j(dtk.g(sr9Var3, jhdVar), ea6Var2, jhdVar, uu5Var, 0, 0);
                uu5Var.r(false);
            }
            sr9 sr9Var4 = sr9VarJ == null ? sr9Var3 : sr9VarJ;
            if (ea6Var2 != 0) {
                uu5Var.i0(1616880051);
                uu5Var.r(false);
                jE = 0;
            } else {
                uu5Var.i0(1616881238);
                jE = dn2.e(37, uu5Var);
                uu5Var.r(false);
            }
            rpe.c(et5Var, cz2Var, sr9Var4, cz2Var2, cz2Var3, cz2Var4, null, jE, 0L, 0L, 0L, v64Var3, uu5Var, i4 & 4193406, (i4 >> 12) & 7168);
            v64Var2 = v64Var3;
            ea6Var3 = ea6Var2;
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            v64Var2 = v64Var;
            ea6Var3 = ea6Var2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: fy5
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    cs4.t(et5Var, cz2Var, sr9Var2, cz2Var2, cz2Var3, cz2Var4, v64Var2, ea6Var3, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void u(bw6 bw6Var, pw7 pw7Var, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        bw6 bw6Var2;
        pw7Var.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(-1750644974);
        int i2 = i | (uu5Var.e(bw6Var.ordinal()) ? 4 : 2) | (uu5Var.g(pw7Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            bw6Var2 = bw6Var;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(1004984491, new aw6(bw6Var2, pw7Var, gt5Var), uu5Var), uu5Var, 12582918, 126);
        } else {
            bw6Var2 = bw6Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5((byte) 3, i, (Object) bw6Var2, (Object) pw7Var, (Object) et5Var, (Object) gt5Var);
        }
    }

    public static final void v(int i, et5 et5Var, uu5 uu5Var, jw6 jw6Var, String str, String str2, boolean z2) {
        long j;
        long j2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1278953697);
        int i2 = i | (uu5Var.g(jw6Var) ? 4 : 2) | (uu5Var2.g(str) ? 32 : 16) | (uu5Var2.h(z2) ? 256 : 128) | (uu5Var2.g(str2) ? 2048 : 1024) | (uu5Var2.i(et5Var) ? 16384 : 8192);
        if (uu5Var2.Y(i2 & 1, (i2 & 9363) != 9362)) {
            if (z2) {
                uu5Var2.i0(713861894);
                j = akd.n(uu5Var2).w;
            } else {
                uu5Var2.i0(713863082);
                j = akd.n(uu5Var2).q;
            }
            uu5Var2.r(false);
            long j3 = j;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(ttf.j(ayc.q(v76.w(ttf.f(pr9Var, 1.0f), qf2.g(akd.n(uu5Var2).G, uu5Var2), qt.e), false, null, new hgd(0), et5Var, 11), 56.0f, 0.0f, 2), 16.0f, 10.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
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
            if (z2) {
                uu5Var2.i0(-1855980533);
                uu5Var2.r(false);
                j2 = j3;
            } else {
                uu5Var2.i0(-1855979307);
                j2 = akd.n(uu5Var2).s;
                uu5Var2.r(false);
            }
            rs6.a(jw6Var, null, ttf.p(pr9Var, 22.0f), j2, uu5Var2, (i2 & 14) | 432, 0);
            ayc.k(uu5Var2, ttf.t(pr9Var, 14.0f));
            t5h t5hVar = akd.o(uu5Var2).j;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            r4h.b(str, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j3, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, (i2 >> 3) & 14, 0, 131064);
            uu5Var2 = uu5Var;
            if (str2 == null) {
                uu5Var2.i0(-1700559662);
                uu5Var2.r(false);
            } else {
                b3.r(12.0f, -1700559661, uu5Var2, uu5Var2, pr9Var);
                t5h t5hVar2 = akd.o(uu5Var2).k;
                long j4 = akd.n(uu5Var2).s;
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                r4h.b(str2, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j4, null, 0L, null, null, 0L, null, new xyg(6), 0L, 0, false, 0, 0, null, t5hVar2, uu5Var, 0, 0, 130040);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vk(jw6Var, str, z2, str2, et5Var, i);
        }
    }

    public static final long x(long j, CharSequence charSequence) {
        int i = h5h.c;
        int iCharCount = (int) (j >> 32);
        int iCharCount2 = (int) (4294967295L & j);
        int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(charSequence, iCharCount) : 10;
        int iCodePointAt = iCharCount2 < charSequence.length() ? Character.codePointAt(charSequence, iCharCount2) : 10;
        if (X(iCodePointBefore) && (W(iCodePointAt) || V(iCodePointAt))) {
            do {
                iCharCount -= Character.charCount(iCodePointBefore);
                if (iCharCount == 0) {
                    break;
                }
                iCodePointBefore = Character.codePointBefore(charSequence, iCharCount);
            } while (X(iCodePointBefore));
            return ual.c(iCharCount, iCharCount2);
        }
        if (!X(iCodePointAt)) {
            return j;
        }
        if (!W(iCodePointBefore) && !V(iCodePointBefore)) {
            return j;
        }
        do {
            iCharCount2 += Character.charCount(iCodePointAt);
            if (iCharCount2 == charSequence.length()) {
                break;
            }
            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
        } while (X(iCodePointAt));
        return ual.c(iCharCount, iCharCount2);
    }

    public static or5 y(SparseIntArray[] sparseIntArrayArr) {
        int i;
        int i2;
        SparseIntArray sparseIntArray;
        int i3 = 0;
        if (sparseIntArrayArr == null || (sparseIntArray = sparseIntArrayArr[0]) == null) {
            i = 0;
            i2 = 0;
        } else {
            int i4 = 0;
            i = 0;
            i2 = 0;
            while (i3 < sparseIntArray.size()) {
                int iKeyAt = sparseIntArray.keyAt(i3);
                int iValueAt = sparseIntArray.valueAt(i3);
                i4 += iValueAt;
                if (iKeyAt > 700) {
                    i2 += iValueAt;
                }
                if (iKeyAt > 16) {
                    i += iValueAt;
                }
                i3++;
            }
            i3 = i4;
        }
        return new or5(i3, i, i2);
    }

    public abstract int A(Object obj);

    public final boolean C(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return z(obj, obj2);
    }

    @Override // defpackage.s5e
    public final int F(int i) {
        return a0(i);
    }

    @Override // defpackage.s5e
    public final int G(int i) {
        return Z(i);
    }

    public abstract int Z(int i);

    public abstract int a0(int i);

    @Override // defpackage.s5e
    public final int c(int i) {
        int iZ = Z(i);
        if (iZ == -1 || Z(iZ) == -1) {
            return -1;
        }
        return iZ;
    }

    @Override // defpackage.s5e
    public final int p(int i) {
        int iA0 = a0(i);
        if (iA0 == -1 || a0(iA0) == -1) {
            return -1;
        }
        return iA0;
    }

    public abstract boolean z(Object obj, Object obj2);
}
