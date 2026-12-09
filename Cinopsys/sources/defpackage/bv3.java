package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import com.cinopsys.movieshows.R;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public abstract class bv3 {
    public static final jy1 a = new jy1((byte) 16);
    public static final qqd b = new qqd();
    public static final iyk c = new iyk(11);

    public static final String A(int i, uu5 uu5Var) {
        uu5Var.k(st.a);
        return ((Resources) uu5Var.k(st.c)).getString(i);
    }

    public static sr9 B(sr9 sr9Var, j96 j96Var, o16 o16Var) {
        sr9Var.getClass();
        o16Var.getClass();
        ya6 ya6Var = ya6.A;
        lz5 lz5Var = new lz5(j96Var);
        rz5 rz5Var = new rz5(o16Var, o26.q, n26.q, h06.q, lz5Var, oz5.q);
        return e9e.s(sr9Var.K(new mz5(lz5Var, rz5Var)), ya6Var, j96Var, rz5Var);
    }

    public static final boolean C(hc3 hc3Var) {
        u97 u97Var = (u97) hc3Var.i().R(akd.H);
        if (u97Var != null) {
            return u97Var.c();
        }
        return true;
    }

    public static final boolean D(long j) {
        return !a57.b(j, -9223372034707292160L);
    }

    public static ox1 E(yb3 yb3Var, ut5 ut5Var) {
        yb3Var.getClass();
        return nal.r(new ne5(yb3Var, lc3.q, ut5Var, (byte) 2));
    }

    public static final Typeface F(ebd ebdVar, Context context) {
        int i = ebdVar.a;
        ThreadLocal threadLocal = mbd.a;
        Typeface typefaceA = context.isRestricted() ? null : mbd.a(context, i, new TypedValue(), 0, null, false);
        typefaceA.getClass();
        return typefaceA;
    }

    public static final long G(long j, long j2) {
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) + ((int) (j2 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)))) & 4294967295L);
    }

    public static final fsf H(List list, List list2, List list3) {
        fsf fsfVar;
        if (list2.size() > 0) {
            ((gsf) list2.get(0)).getClass();
            fsfVar = new fsf(((v5a) ql2.S0(list)).b, (v5a) ql2.S0(list), ql2.H0(list));
        } else {
            fsfVar = null;
        }
        if (fsfVar == null) {
            fsfVar = new fsf(((v5a) ql2.S0(list)).b, (v5a) ql2.S0(list), ql2.H0(list));
        }
        if (list3.size() <= 0) {
            return fsfVar;
        }
        list3.get(0).getClass();
        w46.o();
        return null;
    }

    public static Executor I(final Executor executor, final bj5 bj5Var) {
        executor.getClass();
        return executor == x74.q ? executor : new Executor() { // from class: ms9
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RejectedExecutionException e) {
                    bj5Var.o(e);
                }
            }
        };
    }

    public static final long J(long j) {
        return (((long) Math.round(Float.intBitsToFloat((int) (j >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L);
    }

    public static sr9 K(sr9 sr9Var, yqd yqdVar, dsa dsaVar, boolean z, boolean z2, c3a c3aVar) {
        return sr9Var.K(new pqd(yqdVar, dsaVar, z, z2, c3aVar));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object L(nrd nrdVar, long j, la3 la3Var) {
        rqd rqdVar;
        l1d l1dVar;
        nrd nrdVar2;
        if (la3Var instanceof rqd) {
            rqdVar = (rqd) la3Var;
            int i = rqdVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                rqdVar.y = i - Integer.MIN_VALUE;
            } else {
                rqdVar = new rqd(la3Var);
            }
        } else {
            rqdVar = new rqd(la3Var);
        }
        Object obj = rqdVar.x;
        int i2 = rqdVar.y;
        if (i2 == 0) {
            d26.N(obj);
            l1dVar = new l1d();
            av2 av2Var = new av2(nrdVar, j, l1dVar, (ja3) null);
            rqdVar.v = nrdVar;
            rqdVar.w = l1dVar;
            rqdVar.y = 1;
            Object objG = nrdVar.g(k4a.q, av2Var, rqdVar);
            jc3 jc3Var = jc3.q;
            if (objG == jc3Var) {
                return jc3Var;
            }
            nrdVar2 = nrdVar;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l1d l1dVar2 = rqdVar.w;
            nrd nrdVar3 = rqdVar.v;
            d26.N(obj);
            l1dVar = l1dVar2;
            nrdVar2 = nrdVar3;
        }
        return new rma(nrdVar2.i(l1dVar.q));
    }

    public static final void M(mra mraVar, int i, Object obj) {
        mraVar.v[(mraVar.w - mraVar.r[mraVar.s - 1].b) + i] = obj;
    }

    public static final void N(mra mraVar, int i, Object obj, int i2, Object obj2) {
        int i3 = mraVar.w - mraVar.r[mraVar.s - 1].b;
        Object[] objArr = mraVar.v;
        objArr[i + i3] = obj;
        objArr[i3 + i2] = obj2;
    }

    public static final void O(mra mraVar, Object obj, Object obj2, Object obj3) {
        int i = mraVar.w - mraVar.r[mraVar.s - 1].b;
        Object[] objArr = mraVar.v;
        objArr[i] = obj;
        objArr[i + 1] = obj2;
        objArr[i + 2] = obj3;
    }

    public static final Object P(nbh nbhVar, ut5 ut5Var) {
        ick.e0(nbhVar, new pd4(bf3.D(nbhVar.w.s()).g(nbhVar.x, nbhVar, nbhVar.v)));
        return jn4.f0(nbhVar, false, nbhVar, ut5Var);
    }

    public static final qpb Q(String str) {
        str.getClass();
        return new qpb(str);
    }

    public static final String R(ja3 ja3Var) {
        Object acdVar;
        if (ja3Var instanceof nc4) {
            return ((nc4) ja3Var).toString();
        }
        try {
            acdVar = ja3Var + '@' + x(ja3Var);
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        if (dcd.a(acdVar) != null) {
            acdVar = ja3Var.getClass().getName() + '@' + x(ja3Var);
        }
        return (String) acdVar;
    }

    public static String S(long j) {
        if (u(j, 12884901888L)) {
            return "Rgb";
        }
        if (u(j, 12884901889L)) {
            return "Xyz";
        }
        if (u(j, 12884901890L)) {
            return "Lab";
        }
        return u(j, 17179869187L) ? "Cmyk" : "Unknown";
    }

    public static final dli T(String str) {
        int i;
        jn4.y(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i = 0;
        }
        int i3 = 119304647;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compare(i2 ^ Integer.MIN_VALUE, i3 ^ Integer.MIN_VALUE) > 0) {
                if (i3 != 119304647) {
                    return null;
                }
                i3 = 429496729;
                if (Integer.compare(i2 ^ Integer.MIN_VALUE, 429496729 ^ Integer.MIN_VALUE) > 0) {
                    return null;
                }
            }
            int i4 = i2 * 10;
            int i5 = iDigit + i4;
            if (Integer.compare(i5 ^ Integer.MIN_VALUE, i4 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i++;
            i2 = i5;
        }
        return new dli(i2);
    }

    public static final ili U(String str) {
        str.getClass();
        int i = 10;
        jn4.y(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j = 0;
        long j2 = 512409557603043100L;
        while (i2 < length) {
            int iDigit = Character.digit((int) str.charAt(i2), i);
            if (iDigit < 0) {
                return null;
            }
            long j3 = j ^ Long.MIN_VALUE;
            int i3 = length;
            if (Long.compare(j3, j2 ^ Long.MIN_VALUE) > 0) {
                if (j2 != 512409557603043100L || Long.compare(j3, -7378697629483820647L) > 0) {
                    return null;
                }
                j2 = 1844674407370955161L;
            }
            long j4 = j * 10;
            long j5 = (((long) iDigit) & 4294967295L) + j4;
            if (Long.compare(j5 ^ Long.MIN_VALUE, j4 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i2++;
            j = j5;
            length = i3;
            i = 10;
        }
        return new ili(j);
    }

    public static final Object V(long j, ut5 ut5Var, la3 la3Var) {
        if (j > 0) {
            return P(new nbh(j, la3Var), ut5Var);
        }
        throw new lbh("Timed out immediately", null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object W(long j, ut5 ut5Var, ja3 ja3Var) {
        obh obhVar;
        o1d o1dVar;
        if (ja3Var instanceof obh) {
            obhVar = (obh) ja3Var;
            int i = obhVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                obhVar.x = i - Integer.MIN_VALUE;
            } else {
                obhVar = new obh(ja3Var);
            }
        } else {
            obhVar = new obh(ja3Var);
        }
        Object obj = obhVar.w;
        int i2 = obhVar.x;
        if (i2 == 0) {
            d26.N(obj);
            if (j > 0) {
                o1d o1dVar2 = new o1d();
                try {
                    obhVar.v = o1dVar2;
                    obhVar.x = 1;
                    nbh nbhVar = new nbh(j, obhVar);
                    o1dVar2.q = nbhVar;
                    Object objP = P(nbhVar, ut5Var);
                    jc3 jc3Var = jc3.q;
                    return objP == jc3Var ? jc3Var : objP;
                } catch (lbh e) {
                    e = e;
                    o1dVar = o1dVar2;
                }
            }
            return null;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        o1dVar = obhVar.v;
        try {
            d26.N(obj);
            return obj;
        } catch (lbh e2) {
            e = e2;
        }
        if (e.q != o1dVar.q) {
            throw e;
        }
        return null;
    }

    public static String X(String str) {
        if (str.length() > 23) {
            int i = -1;
            for (int length = str.length() - 1; length >= 0; length--) {
                char cCharAt = str.charAt(length);
                if (cCharAt == '.' || cCharAt == '$') {
                    i = length;
                    break;
                }
            }
            str = str.substring(i + 1);
        }
        String strConcat = "".concat(str);
        return strConcat.substring(0, Math.min(strConcat.length(), 23));
    }

    public static int Y(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue >= Level.SEVERE.intValue()) {
            return 6;
        }
        if (iIntValue >= Level.WARNING.intValue()) {
            return 5;
        }
        if (iIntValue >= Level.INFO.intValue()) {
            return 4;
        }
        return iIntValue >= Level.FINE.intValue() ? 3 : 2;
    }

    public static final da3 a(yb3 yb3Var) {
        if (yb3Var.R(akd.H) == null) {
            yb3Var = yb3Var.O(ick.i());
        }
        return new da3(yb3Var);
    }

    public static z04 b(float f) {
        return new z04(f, 1.0f);
    }

    public static final long c(int i, int i2) {
        return (((long) i) << 32) | (((long) i2) & 4294967295L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(final et5 et5Var, uu5 uu5Var, final int i) {
        f0d f0dVarW;
        ut5 ut5Var;
        bt5 bt5Var;
        uu5Var.k0(-2047119994);
        int i2 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        final byte b2 = 0;
        final byte b3 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            ct5 ct5Var = (ct5) uu5Var.k(ta8.a);
            Object obj = null;
            if (ct5Var == null) {
                uu5Var.i0(-571362883);
                View view = (View) uu5Var.k(st.f);
                view.getClass();
                while (true) {
                    if (view == null) {
                        ct5Var = null;
                        break;
                    }
                    Object tag = view.getTag(R.id.report_drawn);
                    ct5 ct5Var2 = tag instanceof ct5 ? (ct5) tag : null;
                    if (ct5Var2 != null) {
                        ct5Var = ct5Var2;
                        break;
                    } else {
                        ViewParent viewParentC = e77.C(view);
                        view = viewParentC instanceof View ? (View) viewParentC : null;
                    }
                }
            } else {
                uu5Var.i0(-571365177);
            }
            uu5Var.r(false);
            if (ct5Var == null) {
                uu5Var.i0(-571361040);
                for (Object baseContext = (Context) uu5Var.k(st.b); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                    if (baseContext instanceof ct5) {
                        obj = baseContext;
                        break;
                    }
                }
                ct5Var = (ct5) obj;
            } else {
                uu5Var.i0(-571365101);
            }
            uu5Var.r(false);
            if (ct5Var == null || (bt5Var = (bt5) ((pw2) ct5Var).y.getValue()) == null) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                } else {
                    ut5Var = new ut5(et5Var, i, b2) { // from class: s9d
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ et5 t;

                        {
                            this.q = b2;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj2, Object obj3) {
                            byte b4 = this.q;
                            woi woiVar = woi.a;
                            et5 et5Var2 = this.t;
                            uu5 uu5Var2 = (uu5) obj2;
                            ((Integer) obj3).getClass();
                            switch (b4) {
                                case 0:
                                    bv3.d(et5Var2, uu5Var2, nal.K(1));
                                    break;
                                default:
                                    bv3.d(et5Var2, uu5Var2, nal.K(1));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                }
            } else {
                boolean z = (uu5Var.i(bt5Var) ? 1 : 0) | ((i2 & 14) == 4 ? (byte) 1 : (byte) 0);
                Object objT = uu5Var.T();
                if (z != 0 || objT == a13.a) {
                    objT = new i2b(bt5Var, et5Var, (byte) 8);
                    uu5Var.t0(objT);
                }
                jn4.d(bt5Var, et5Var, (gt5) objT, uu5Var);
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            ut5Var = new ut5(et5Var, i, b3) { // from class: s9d
                public final /* synthetic */ byte q;
                public final /* synthetic */ et5 t;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    et5 et5Var2 = this.t;
                    uu5 uu5Var2 = (uu5) obj2;
                    ((Integer) obj3).getClass();
                    switch (b4) {
                        case 0:
                            bv3.d(et5Var2, uu5Var2, nal.K(1));
                            break;
                        default:
                            bv3.d(et5Var2, uu5Var2, nal.K(1));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static sr9 e(sr9 sr9Var, x3g x3gVar, int i) {
        if ((i & 1) != 0) {
            x3gVar = ayc.e0(0.0f, 400.0f, new a57(4294967297L), 1);
        }
        return dtk.h(sr9Var).K(new zsf(x3gVar));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(hqd hqdVar, float f, c30 c30Var, ev3 ev3Var, jyf jyfVar, la3 la3Var) {
        oyf oyfVar;
        float f2;
        l1d l1dVar;
        if (la3Var instanceof oyf) {
            oyfVar = (oyf) la3Var;
            int i = oyfVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                oyfVar.z = i - Integer.MIN_VALUE;
            } else {
                oyfVar = new oyf(la3Var);
            }
        } else {
            oyfVar = new oyf(la3Var);
        }
        Object obj = oyfVar.y;
        int i2 = oyfVar.z;
        if (i2 == 0) {
            d26.N(obj);
            l1d l1dVar2 = new l1d();
            boolean z = ((Number) c30Var.b()).floatValue() == 0.0f;
            tq tqVar = new tq(f, l1dVar2, hqdVar, jyfVar, (byte) 2);
            oyfVar.v = c30Var;
            oyfVar.w = l1dVar2;
            oyfVar.x = f;
            oyfVar.z = 1;
            Object objS = v76.s(c30Var, ev3Var, !z, tqVar, oyfVar);
            jc3 jc3Var = jc3.q;
            if (objS == jc3Var) {
                return jc3Var;
            }
            f2 = f;
            l1dVar = l1dVar2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f2 = oyfVar.x;
            l1dVar = oyfVar.w;
            c30Var = oyfVar.v;
            d26.N(obj);
        }
        return new y20(new Float(f2 - l1dVar.q), c30Var);
    }

    public static final void g(a30 a30Var, hqd hqdVar, jyf jyfVar, float f) {
        float fA;
        try {
            fA = hqdVar.a(f);
        } catch (CancellationException unused) {
            a30Var.a();
            fA = 0.0f;
        }
        jyfVar.j(Float.valueOf(fA));
        if (Math.abs(f - fA) > 0.5f) {
            a30Var.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static final Object h(hqd hqdVar, float f, float f2, c30 c30Var, id5 id5Var, gt5 gt5Var, la3 la3Var) {
        pyf pyfVar;
        float fFloatValue;
        c30 c30Var2;
        l1d l1dVar;
        float f3 = f;
        if (la3Var instanceof pyf) {
            pyfVar = (pyf) la3Var;
            int i = pyfVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                pyfVar.A = i - Integer.MIN_VALUE;
            } else {
                pyfVar = new pyf(la3Var);
            }
        } else {
            pyfVar = new pyf(la3Var);
        }
        pyf pyfVar2 = pyfVar;
        Object obj = pyfVar2.z;
        int i2 = pyfVar2.A;
        if (i2 == 0) {
            d26.N(obj);
            l1d l1dVar2 = new l1d();
            fFloatValue = ((Number) c30Var.b()).floatValue();
            Float f4 = new Float(f3);
            boolean z = ((Number) c30Var.b()).floatValue() == 0.0f;
            tq tqVar = new tq(f2, l1dVar2, hqdVar, gt5Var, (byte) 3);
            pyfVar2.v = c30Var;
            pyfVar2.w = l1dVar2;
            pyfVar2.x = f3;
            pyfVar2.y = fFloatValue;
            pyfVar2.A = 1;
            Object objT = v76.t(c30Var, f4, id5Var, !z, tqVar, pyfVar2);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
            c30Var2 = c30Var;
            l1dVar = l1dVar2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            float f5 = pyfVar2.y;
            float f6 = pyfVar2.x;
            l1dVar = pyfVar2.w;
            c30Var2 = pyfVar2.v;
            d26.N(obj);
            fFloatValue = f5;
            f3 = f6;
        }
        return new y20(new Float(f3 - l1dVar.q), leg.X(c30Var2, 0.0f, m(((Number) c30Var2.b()).floatValue(), fFloatValue), 29));
    }

    public static final ujc i(int i, String str) {
        wjc wjcVar;
        if (i != 12) {
            switch (i) {
                case -3:
                case -1:
                case 2:
                case 6:
                    wjcVar = wjc.StoreProblemError;
                    break;
                case -2:
                case 3:
                case 8:
                    wjcVar = wjc.PurchaseNotAllowedError;
                    break;
                case 0:
                    wjcVar = wjc.UnknownError;
                    break;
                case 1:
                    wjcVar = wjc.PurchaseCancelledError;
                    break;
                case 4:
                    wjcVar = wjc.ProductNotAvailableForPurchaseError;
                    break;
                case 5:
                    wjcVar = wjc.PurchaseInvalidError;
                    break;
                case 7:
                    wjcVar = wjc.ProductAlreadyPurchasedError;
                    break;
                default:
                    wjcVar = wjc.UnknownError;
                    break;
            }
        } else {
            wjcVar = wjc.NetworkError;
        }
        return new ujc(wjcVar, str);
    }

    public static final void j(hc3 hc3Var, CancellationException cancellationException) {
        u97 u97Var = (u97) hc3Var.i().R(akd.H);
        if (u97Var != null) {
            u97Var.l(cancellationException);
        } else {
            qp3.i("Scope cannot be cancelled because it does not have a job: ", hc3Var);
        }
    }

    public static final void k(s32 s32Var, Throwable th) {
        CancellationException cancellationExceptionB = th instanceof CancellationException ? (CancellationException) th : null;
        if (cancellationExceptionB == null) {
            cancellationExceptionB = v76.b("Channel was consumed, consumer had failed", th);
        }
        s32Var.l(cancellationExceptionB);
    }

    public static final void l(AutoCloseable autoCloseable, Throwable th) {
        boolean zIsTerminated;
        if (autoCloseable != null) {
            if (th != null) {
                try {
                    bjb.y(autoCloseable);
                    return;
                } catch (Throwable th2) {
                    gq4.G(th, th2);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                }
                if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                    return;
                } else if (autoCloseable instanceof MediaDrm) {
                    ((MediaDrm) autoCloseable).release();
                    return;
                } else {
                    vbd.q();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static final float m(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        return (f2 <= 0.0f ? f >= f2 : f <= f2) ? f : f2;
    }

    public static final ph5 n(rg5 rg5Var, rg5 rg5Var2, rg5 rg5Var3, rg5 rg5Var4, rg5 rg5Var5, yt5 yt5Var) {
        return new ph5(new rg5[]{rg5Var, rg5Var2, rg5Var3, rg5Var4, rg5Var5}, yt5Var, (byte) 4);
    }

    public static final ph5 o(rg5 rg5Var, rg5 rg5Var2, rg5 rg5Var3, rg5 rg5Var4, xt5 xt5Var) {
        return new ph5(new rg5[]{rg5Var, rg5Var2, rg5Var3, rg5Var4}, xt5Var, (byte) 3);
    }

    public static final ph5 p(rg5 rg5Var, rg5 rg5Var2, rg5 rg5Var3, wt5 wt5Var) {
        return new ph5(new rg5[]{rg5Var, rg5Var2, rg5Var3}, wt5Var, (byte) 2);
    }

    public static final Object q(ja3 ja3Var, ut5 ut5Var) {
        bpd bpdVar = new bpd(ja3Var, ja3Var.s());
        return jn4.f0(bpdVar, true, bpdVar, ut5Var);
    }

    public static final sr9 r(sr9 sr9Var, gt5 gt5Var) {
        return sr9Var.K(new jh4(gt5Var));
    }

    public static final sr9 s(sr9 sr9Var, gt5 gt5Var) {
        return sr9Var.K(new sh4(gt5Var));
    }

    public static final sr9 t(sr9 sr9Var, gt5 gt5Var) {
        return sr9Var.K(new th4(gt5Var));
    }

    public static final boolean u(long j, long j2) {
        return j == j2;
    }

    public static final long v(long j, boolean z, int i, float f) {
        int iH = ((z || i == 2 || i == 4 || i == 5) && g63.d(j)) ? g63.h(j) : Integer.MAX_VALUE;
        if (g63.j(j) != iH) {
            iH = zsk.u(ick.A(f), g63.j(j), iH);
        }
        return ual.A(0, iH, 0, g63.g(j));
    }

    public static tr0 w(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new tr0(p37.h(view));
        }
        return null;
    }

    public static final String x(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static Object y(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return i70.e(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static Parcelable[] z(String str, Bundle bundle) {
        return Build.VERSION.SDK_INT >= 34 ? (Parcelable[]) i70.f(str, bundle) : bundle.getParcelableArray(str);
    }
}
