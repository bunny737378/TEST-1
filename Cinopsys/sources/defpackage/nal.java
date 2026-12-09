package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.RenderEffect;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;
import android.view.View;
import com.cinopsys.movieshows.R;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class nal {
    public static UserManager a = null;
    public static volatile boolean b = false;
    public static final cz2 c = new cz2(641200809, false, new e00(17));
    public static final int[] d = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};
    public static final int[] e = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};
    public static final int[] f = {3, 6};
    public static final int[] g = {1, 2, 4, 5, 7, 8};
    public static final mw h = new mw(1000);
    public static final mw i;
    public static final mw j;
    public static final nf5 k;
    public static jw6 l;

    static {
        new mw(1007);
        i = new mw(1008);
        j = new mw(1002);
        k = new nf5();
    }

    public static final rq7 A(ha7 ha7Var, i9e i9eVar) {
        i9eVar.getClass();
        dtk dtkVarE = i9eVar.e();
        if (dtkVarE instanceof umb) {
            return rq7.POLY_OBJ;
        }
        if (e77.i(dtkVarE, idg.F)) {
            return rq7.LIST;
        }
        if (!e77.i(dtkVarE, idg.G)) {
            return rq7.OBJ;
        }
        i9e i9eVarF = f(ha7Var.b, i9eVar.j(0));
        dtk dtkVarE2 = i9eVarF.e();
        if ((dtkVarE2 instanceof zqb) || e77.i(dtkVarE2, n9e.E)) {
            return rq7.MAP;
        }
        throw zsk.d(i9eVarF);
    }

    public static final j27 B(CharSequence charSequence, String str, int i2, gt5 gt5Var) {
        char cCharAt = charSequence.charAt(i2);
        if (((Boolean) gt5Var.j(Character.valueOf(cCharAt))).booleanValue()) {
            return null;
        }
        return C(charSequence, "Expected " + str + ", but got '" + cCharAt + "' at position " + i2);
    }

    public static final j27 C(CharSequence charSequence, String str) {
        return new j27(charSequence, str + " when parsing an Instant from \"" + J(charSequence, 64) + '\"');
    }

    public static final int D(CharSequence charSequence, int i2) {
        return (charSequence.charAt(i2 + 1) - '0') + ((charSequence.charAt(i2) - '0') * 10);
    }

    public static final t32 F(rp1 rp1Var) {
        return new t32(rp1Var, false);
    }

    public static final Object[] G(int i2, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        ze0.D0(0, i2, 6, objArr, objArr2);
        ze0.z0(i2, i2 + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final Object[] H(int i2, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        ze0.D0(0, i2, 6, objArr, objArr2);
        ze0.z0(i2, i2 + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final long I(int i2, int i3) {
        long j2 = (((long) i2) * 12) + ((long) i3);
        long j3 = j2 / 12;
        if (-2147483648L <= j3 && j3 <= 2147483647L) {
            return j2;
        }
        ds.g(cg5.j(i2, i3, "The total number of years in ", " years and ", " months overflows an Int"));
        return 0L;
    }

    public static final String J(CharSequence charSequence, int i2) {
        if (charSequence.length() <= i2) {
            return charSequence.toString();
        }
        return charSequence.subSequence(0, i2).toString() + "...";
    }

    public static final int K(int i2) {
        int i3 = 306783378 & i2;
        int i4 = 613566756 & i2;
        return (i2 & (-920350135)) | (i4 >> 1) | i3 | ((i3 << 1) & i4);
    }

    public static void L(int i2, int i3) {
        String strM;
        if (i2 < 0 || i2 >= i3) {
            if (i2 < 0) {
                strM = xuh.M("%s (%s) must not be negative", "index", Integer.valueOf(i2));
            } else {
                if (i3 < 0) {
                    ds.i(bjb.s(new StringBuilder(String.valueOf(i3).length() + 15), "negative size: ", i3));
                    return;
                }
                strM = xuh.M("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i2), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strM);
        }
    }

    public static i1 M(Context context, Callable callable, Executor executor) {
        vmb vmbVar = new vmb((Object) callable, (byte) 20);
        if (P(context)) {
            nji njiVarR = nji.r(vmbVar);
            executor.execute(njiVarR);
            return njiVarR;
        }
        dce dceVarR = dce.r();
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        dal dalVar = new dal(atomicBoolean, context, dceVarR, vmbVar, executor);
        context.registerReceiver(dalVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        if (!P(context) || !atomicBoolean.compareAndSet(false, true)) {
            dceVarR.a(new n02(dceVarR, atomicBoolean, context, dalVar, false, (byte) 9), x74.q);
            return dceVarR;
        }
        try {
            context.unregisterReceiver(dalVar);
        } catch (IllegalArgumentException e2) {
            Log.w("DirectBootUtils", "Failed to unregister receiver", e2);
        }
        nji njiVarR2 = nji.r(vmbVar);
        executor.execute(njiVarR2);
        dceVarR.p(njiVarR2);
        return dceVarR;
    }

    public static void N(int i2, int i3, int i4) {
        String strO;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strO = O(i2, i4, "start index");
            } else {
                strO = (i3 < 0 || i3 > i4) ? O(i3, i4, "end index") : xuh.M("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strO);
        }
    }

    public static String O(int i2, int i3, String str) {
        if (i2 < 0) {
            return xuh.M("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return xuh.M("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        ds.i(bjb.s(new StringBuilder(String.valueOf(i3).length() + 15), "negative size: ", i3));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004c A[Catch: all -> 0x0052, TryCatch #0 {, blocks: (B:7:0x0009, B:9:0x000d, B:14:0x0015, B:16:0x0019, B:29:0x004c, B:30:0x004e, B:19:0x0027, B:21:0x002d, B:25:0x003a, B:27:0x0048), top: B:36:0x0009, inners: #1 }] */
    public static boolean P(Context context) {
        if (b) {
            return true;
        }
        synchronized (nal.class) {
            if (b) {
                return true;
            }
            int i2 = 1;
            while (true) {
                boolean z = false;
                if (i2 <= 2) {
                    UserManager userManager = a;
                    if (userManager == null) {
                        userManager = (UserManager) context.getSystemService(UserManager.class);
                        a = userManager;
                    }
                    if (userManager == null) {
                        z = true;
                    } else {
                        try {
                            if (userManager.isUserUnlocked() || !userManager.isUserRunning(Process.myUserHandle())) {
                                z = true;
                            }
                        } catch (NullPointerException e2) {
                            Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e2);
                            a = null;
                            i2++;
                        }
                    }
                    if (z) {
                        b = true;
                    }
                    return z;
                }
                if (z) {
                    a = null;
                }
                if (z) {
                    b = true;
                }
                return z;
            }
        }
    }

    public static final by4 a(kv6 kv6Var, Throwable th) {
        if (th instanceof zja) {
            kv6Var.getClass();
            iv6 iv6Var = kv6Var.r;
            iv6Var.getClass();
            iv6Var.getClass();
        } else {
            kv6Var.r.getClass();
        }
        return new by4(null, kv6Var, th);
    }

    public static final void b(oae oaeVar, uu5 uu5Var, int i2) {
        uu5Var.k0(17373214);
        int i3 = (uu5Var.i(oaeVar) ? 4 : 2) | i2;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            uu5Var.d0();
            if ((i2 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            e4a e4aVarB = zsk.B(oaeVar.d, uu5Var);
            Object obj = (Context) uu5Var.k(st.b);
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (objT == obj2) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            wv0 wv0Var = (wv0) e4aVarB.getValue();
            boolean zG = uu5Var.g(e4aVarB);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj2) {
                objT2 = new vi((byte) 17, null, e4aVarB, e4aVar);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, wv0Var);
            wv0 wv0Var2 = (wv0) e4aVarB.getValue();
            if (!((Boolean) e4aVar.getValue()).booleanValue() || wv0Var2 == null) {
                uu5Var.i0(-2124843836);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-2125122526);
                String strN = e77.n(wv0Var2, uu5Var);
                boolean zI = uu5Var.i(oaeVar);
                Object objT3 = uu5Var.T();
                if (zI || objT3 == obj2) {
                    objT3 = new qs7(oaeVar, (byte) 25);
                    uu5Var.t0(objT3);
                }
                et5 et5Var = (et5) objT3;
                boolean zI2 = uu5Var.i(obj) | uu5Var.i(oaeVar) | uu5Var.e(wv0Var2.ordinal());
                Object objT4 = uu5Var.T();
                if (zI2 || objT4 == obj2) {
                    objT4 = new ma0(obj, (Object) oaeVar, (Object) wv0Var2, (byte) 10);
                    uu5Var.t0(objT4);
                }
                h7e.n(strN, et5Var, (et5) objT4, uu5Var, 0);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new m0(oaeVar, i2, (byte) 9);
        }
    }

    public static final c37 c(e9k e9kVar, uu5 uu5Var) {
        return new c37(e9kVar, (w04) uu5Var.k(x13.e));
    }

    public static final h3b d(qt6 qt6Var, Context context) {
        if (qt6Var instanceof ti1) {
            return e9e.a(new hv(((ti1) qt6Var).a), 1);
        }
        if (!(qt6Var instanceof vh4)) {
            return new dv6(qt6Var);
        }
        Drawable drawableMutate = qgl.i(qt6Var, context.getResources()).mutate();
        drawableMutate.setFilterBitmap(true);
        return new xh4(drawableMutate);
    }

    public static long e(boolean z, int i2, k31 k31Var, long j2, long j3, int i3, boolean z2, long j4, long j5, long j6, long j7) {
        k31Var.getClass();
        if (j7 != Long.MAX_VALUE && z2) {
            if (i3 != 0) {
                long j8 = j3 + 900000;
                if (j7 < j8) {
                    return j8;
                }
            }
            return j7;
        }
        if (z) {
            long jScalb = k31Var == k31.t ? j2 * ((long) i2) : (long) Math.scalb(j2, i2 - 1);
            if (jScalb > 18000000) {
                jScalb = 18000000;
            }
            return j3 + jScalb;
        }
        if (z2) {
            long j9 = i3 == 0 ? j3 + j4 : j3 + j6;
            return (j5 == j6 || i3 != 0) ? j9 : (j6 - j5) + j9;
        }
        if (j3 == -1) {
            return Long.MAX_VALUE;
        }
        return j3 + j4;
    }

    public static final i9e f(bm2 bm2Var, i9e i9eVar) {
        i9e i9eVarF;
        i9eVar.getClass();
        bm2Var.getClass();
        if (e77.i(i9eVar.e(), m9e.E)) {
            i9e i9eVarR = sy1.R(bm2Var, i9eVar);
            if (i9eVarR != null && (i9eVarF = f(bm2Var, i9eVarR)) != null) {
                return i9eVarF;
            }
        } else if (i9eVar.h()) {
            return f(bm2Var, i9eVar.j(0));
        }
        return i9eVar;
    }

    public static final void g(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                gq4.G(th, th2);
            }
        }
    }

    public static e4a h() {
        return new f4b(woi.a, pp6.H);
    }

    public static final RenderEffect i(RenderEffect renderEffect, RenderEffect renderEffect2, float f2) {
        if (renderEffect2 == null || f2 <= 1.0E-4f) {
            return null;
        }
        if (f2 >= 0.9999f) {
            return renderEffect2;
        }
        float f3 = 1.0f - f2;
        try {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setScale(1.0f, 1.0f, 1.0f, f3);
            RenderEffect renderEffectD = ad4.d(new ColorMatrixColorFilter(colorMatrix), renderEffect);
            ColorMatrix colorMatrix2 = new ColorMatrix();
            colorMatrix2.setScale(1.0f, 1.0f, 1.0f, f2);
            return ad4.b(12, renderEffectD, ad4.d(new ColorMatrixColorFilter(colorMatrix2), renderEffect2));
        } catch (xid e2) {
            throw e2;
        } catch (RuntimeException e3) {
            throw new xid("Unable to construct a runtime shader render effect", e3);
        }
    }

    public static void k(ph4 ph4Var, u4h u4hVar, long j2, long j3, float f2, qh4 qh4Var, int i2) {
        long jE = (i2 & 2) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j2;
        float fA = (i2 & 8) != 0 ? Float.NaN : f2;
        qh4 qh4Var2 = (i2 & 64) != 0 ? null : qh4Var;
        f2g f2gVar = u4hVar.a.b.a;
        wie wieVar = f2gVar.o;
        j0h j0hVar = f2gVar.n;
        if (qh4Var2 == null) {
            qh4Var2 = f2gVar.q;
        }
        ai2 ai2VarE0 = ph4Var.E0();
        long jO = ai2VarE0.O();
        ai2VarE0.H().j();
        try {
            p26 p26Var = (p26) ai2VarE0.t;
            p26Var.E(Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)));
            boolean zF = u4hVar.f();
            q1a q1aVar = u4hVar.b;
            t4h t4hVar = u4hVar.a;
            if (zF && t4hVar.f != 3) {
                long j4 = u4hVar.c;
                p26.k(p26Var, (int) (j4 >> 32), (int) (j4 & 4294967295L), 16);
            }
            t5h t5hVar = t4hVar.b;
            xo1 xo1VarB = t5hVar.b();
            if (xo1VarB == null || jE != 16) {
                q1aVar.i(ph4Var.E0().H(), e9e.w(fA, jE != 16 ? jE : t5hVar.c()), wieVar, j0hVar, qh4Var2);
            } else {
                my1 my1VarH = ph4Var.E0().H();
                if (Float.isNaN(fA)) {
                    fA = t5hVar.a.b.a();
                }
                dbg.M(q1aVar, my1VarH, xo1VarB, fA, wieVar, j0hVar, qh4Var2);
            }
        } finally {
            lra.v(ai2VarE0, jO);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:27:0x006b A[Catch: all -> 0x008b, TRY_LEAVE, TryCatch #0 {all -> 0x008b, blocks: (B:13:0x002f, B:22:0x004f, B:25:0x0063, B:27:0x006b, B:18:0x0041, B:21:0x004b), top: B:41:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
    
        if (r1.m(r10, r0) == r5) goto L29;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x007d -> B:30:0x0080). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object l(defpackage.sg5 r7, defpackage.s32 r8, boolean r9, defpackage.ja3 r10) {
        /*
            boolean r0 = r10 instanceof defpackage.wg5
            if (r0 == 0) goto L13
            r0 = r10
            wg5 r0 = (defpackage.wg5) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            wg5 r0 = new wg5
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.z
            int r1 = r0.A
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L45
            if (r1 == r3) goto L39
            if (r1 != r2) goto L33
            boolean r9 = r0.y
            ip1 r7 = r0.x
            s32 r8 = r0.w
            sg5 r1 = r0.v
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> L8b
            goto L80
        L33:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r4
        L39:
            boolean r9 = r0.y
            ip1 r7 = r0.x
            s32 r8 = r0.w
            sg5 r1 = r0.v
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> L8b
            goto L63
        L45:
            defpackage.d26.N(r10)
            defpackage.s06.L(r7)
            ip1 r10 = r8.iterator()     // Catch: java.lang.Throwable -> L8b
        L4f:
            r0.v = r7     // Catch: java.lang.Throwable -> L8b
            r0.w = r8     // Catch: java.lang.Throwable -> L8b
            r0.x = r10     // Catch: java.lang.Throwable -> L8b
            r0.y = r9     // Catch: java.lang.Throwable -> L8b
            r0.A = r3     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r1 = r10.a(r0)     // Catch: java.lang.Throwable -> L8b
            if (r1 == r5) goto L7f
            r6 = r1
            r1 = r7
            r7 = r10
            r10 = r6
        L63:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L8b
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L8b
            if (r10 == 0) goto L83
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L8b
            r0.v = r1     // Catch: java.lang.Throwable -> L8b
            r0.w = r8     // Catch: java.lang.Throwable -> L8b
            r0.x = r7     // Catch: java.lang.Throwable -> L8b
            r0.y = r9     // Catch: java.lang.Throwable -> L8b
            r0.A = r2     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r10 = r1.m(r10, r0)     // Catch: java.lang.Throwable -> L8b
            if (r10 != r5) goto L80
        L7f:
            return r5
        L80:
            r10 = r7
            r7 = r1
            goto L4f
        L83:
            if (r9 == 0) goto L88
            r8.l(r4)
        L88:
            woi r7 = defpackage.woi.a
            return r7
        L8b:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L8d
        L8d:
            r10 = move-exception
            if (r9 == 0) goto L93
            defpackage.bv3.k(r8, r7)
        L93:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nal.l(sg5, s32, boolean, ja3):java.lang.Object");
    }

    public static final void m(ha7 ha7Var, n67 n67Var, id7 id7Var, Object obj) {
        id7Var.getClass();
        new vbg(new b13(n67Var), ha7Var, rq7.OBJ, new cb7[rq7.z.b()]).g(id7Var, obj);
    }

    public static final void n(StringBuilder sb, StringBuilder sb2, int i2) {
        if (i2 < 10) {
            sb.append('0');
        }
        sb2.append(i2);
    }

    public static final jw6 o() {
        jw6 jw6Var = l;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Bookmark", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(17.0f, 3.0f);
        q6bVar.f(7.0f);
        q6bVar.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        q6bVar.h(5.0f, 21.0f);
        q6bVar.i(7.0f, -3.0f);
        q6bVar.i(7.0f, 3.0f);
        q6bVar.n(5.0f);
        q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        l = jw6VarB;
        return jw6VarB;
    }

    public static final int p(jjd jjdVar, String str) {
        jjdVar.getClass();
        int iD = qgl.D(jjdVar, str);
        if (iD >= 0) {
            return iD;
        }
        int columnCount = jjdVar.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i2 = 0; i2 < columnCount; i2++) {
            arrayList.add(jjdVar.getColumnName(i2));
        }
        throw new IllegalArgumentException("Column '" + str + "' does not exist. Available columns: [" + ql2.R0(arrayList, null, null, null, null, 63) + ']');
    }

    public static Set q() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static ox1 r(mx1 mx1Var) {
        lx1 lx1Var = new lx1();
        lx1Var.c = new qad();
        ox1 ox1Var = new ox1(lx1Var);
        lx1Var.b = ox1Var;
        lx1Var.a = mx1Var.getClass();
        try {
            Object objB = mx1Var.b(lx1Var);
            if (objB != null) {
                lx1Var.a = objB;
            }
            return ox1Var;
        } catch (Exception e2) {
            ox1Var.t.l(e2);
            return ox1Var;
        }
    }

    public static final jnb s(View view) {
        jnb jnbVar = (jnb) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (jnbVar != null) {
            return jnbVar;
        }
        jnb jnbVar2 = new jnb();
        view.setTag(R.id.pooling_container_listener_holder_tag, jnbVar2);
        return jnbVar2;
    }

    public static String t(String str, String str2) {
        return cg5.n("https://console.firebase.google.com/project/", str, "/performance/app/android:", str2);
    }

    public static final int v(int i2, int i3) {
        return (i2 >> i3) & 31;
    }

    public static final Object[] w(Object[] objArr, int i2, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        ze0.D0(0, i2, 6, objArr, objArr2);
        ze0.z0(i2 + 2, i2, objArr.length, objArr, objArr2);
        objArr2[i2] = obj;
        objArr2[i2 + 1] = obj2;
        return objArr2;
    }

    public static final void x(e4a e4aVar) {
        e4aVar.setValue(woi.a);
    }

    public static final g2 y(Object[] objArr) {
        objArr.getClass();
        return new g2(objArr);
    }

    public static String z(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            ds.i("Invalid input received");
            return null;
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i2 = 0; i2 < str.length(); i2++) {
            sb.append(str.charAt(i2));
            if (str2.length() > i2) {
                sb.append(str2.charAt(i2));
            }
        }
        return sb.toString();
    }

    public abstract Object E(Intent intent, int i2);

    public abstract Intent j(Context context, Object obj);

    public mg u(Context context, Object obj) {
        return null;
    }
}
