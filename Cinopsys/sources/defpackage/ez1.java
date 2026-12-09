package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.widget.EdgeEffect;
import com.cinopsys.movieshows.R;
import j$.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ez1 {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static vpe d;
    public static jw6 e;
    public static jw6 f;
    public static jw6 g;
    public static jw6 h;

    public static final jw6 A() {
        jw6 jw6Var = h;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.EditNote", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(3.0f, 10.0f);
        q6bVar.g(11.0f);
        q6bVar.o(2.0f);
        q6bVar.f(3.0f);
        q6bVar.n(10.0f);
        q6bVar.c();
        q6bVar.j(3.0f, 8.0f);
        q6bVar.g(11.0f);
        q6bVar.n(6.0f);
        q6bVar.f(3.0f);
        q6bVar.n(8.0f);
        q6bVar.c();
        cg5.B(q6bVar, 3.0f, 16.0f, 7.0f, -2.0f);
        q6bVar.f(3.0f);
        q6bVar.n(16.0f);
        q6bVar.c();
        q6bVar.j(18.01f, 12.87f);
        q6bVar.i(0.71f, -0.71f);
        q6bVar.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        q6bVar.i(0.71f, 0.71f);
        q6bVar.e(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        bvc.t(q6bVar, -0.71f, 0.71f, 18.01f, 12.87f);
        q6bVar.j(17.3f, 13.58f);
        q6bVar.i(-5.3f, 5.3f);
        q6bVar.n(21.0f);
        q6bVar.g(2.12f);
        bvc.t(q6bVar, 5.3f, -5.3f, 17.3f, 13.58f);
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        h = jw6VarB;
        return jw6VarB;
    }

    public static final int B(mt0 mt0Var) {
        int i = mt0Var.a;
        if (dbg.e0(i) < 0.2f) {
            return dbg.f0(0.65f, i, -3879681);
        }
        return dbg.e0(i) > 0.8f ? dbg.f0(0.55f, i, -11559696) : i;
    }

    public static final int C(pu3 pu3Var) {
        pu3Var.getClass();
        return pu3Var.ordinal() + 1;
    }

    public static final int D(sc2 sc2Var) {
        sc2Var.getClass();
        ws4 ws4Var = wv0.z;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        int iN = 0;
        while (g2VarE.hasNext()) {
            gc2 gc2VarN = n(sc2Var, (wv0) g2VarE.next());
            iN += gc2VarN != null ? gc2VarN.n() : 0;
        }
        return iN;
    }

    public static final void E(BroadcastReceiver broadcastReceiver, ay3 ay3Var, ut5 ut5Var) {
        if (vo5.a.get()) {
            ds.r("goAsync must never be called when the AsyncRequestWorker is meant to be used");
            return;
        }
        da3 da3VarA = bv3.a(ay3Var);
        i53.A(da3VarA, null, null, new c0((Object) da3VarA, (Object) broadcastReceiver.goAsync(), (Object) ut5Var, (ja3) null, (byte) 29), 3);
    }

    public static final boolean F(ry1 ry1Var, String str, boolean z, euh euhVar) {
        str.getClass();
        if (!(ry1Var instanceof gp2)) {
            return false;
        }
        String string = xcg.y1(str).toString();
        yth ythVar = ((gp2) ry1Var).i;
        return e77.i(string, xcg.y1(ythVar.b).toString()) && z == ythVar.c && e77.i(euhVar, ythVar.n);
    }

    public static final String G(sc2 sc2Var) {
        return ql2.R0(wv0.z, null, null, null, new j0((Object) sc2Var, (byte) 17), 31);
    }

    public static final String H(int i, int i2, uu5 uu5Var) {
        return ual.V(R.plurals.items_plural, i, new Object[]{x7g.d(i)}, uu5Var);
    }

    public static final void I(float f2, int i, hod hodVar) {
        hod hodVar2;
        mt0 mt0Var = hodVar.a;
        float fC = k2g.C(f2, 0, 6);
        float fM = k2g.M(fC, 0.62f, 0.2f);
        float fB = ee6.b(fC, 0.6f, 0.3f, 0.0f, 1.0f);
        hodVar.r();
        hodVar.n(k2g.V(f2, 1, 4) * 2.4f, 50.0f, 112.0f);
        dbg.G(hodVar, new float[]{26.0f, 28.0f, 50.0f, 20.0f, 74.0f, 28.0f, 80.0f, 54.0f, 84.0f, 80.0f, 88.0f, 100.0f, 80.0f, 96.0f, 76.0f, 102.0f, 70.0f, 64.0f, 30.0f, 64.0f, 24.0f, 102.0f, 20.0f, 96.0f, 12.0f, 100.0f, 16.0f, 80.0f, 20.0f, 54.0f}, -5362109, 2.0f, 8);
        dbg.C(50.0f, -1951174, hodVar);
        hod.i(hodVar, -1951174, dbg.d0(-1951174), 1.3f, null, new w12((byte) 12), 24);
        hod.x(hodVar, -671156, 1.3f, 0.0f, null, new w12((byte) 14), 12);
        hod.g(hodVar, -671156, 0.0f, null, new w12((byte) 15), 6);
        hodVar.r();
        hodVar.n(k2g.U(f2, 0.15f, 1) * 1.8f, 50.0f, 76.0f);
        int iD0 = dbg.d0(-671156);
        hod.i(hodVar, -671156, iD0, 1.0f, null, new x12(f2, (byte) 10), 24);
        hod.i(hodVar, -5362109, dbg.d0(-5362109), 1.5f, null, new w12((byte) 16), 24);
        hod.g(hodVar, dbg.I(-5362109), 0.0f, null, new w12((byte) 17), 6);
        hod.x(hodVar, dbg.d0(-5362109), 1.0f, 0.8f, null, new w12((byte) 18), 8);
        hod.i(hodVar, -671156, iD0, 1.0f, null, new w12((byte) 19), 24);
        dbg.H(hodVar, 50.0f);
        boolean z = i == 0;
        dbg.F(hodVar, 50.0f, z ? 5 : i, f2, -14016215, 0, !z, false, null, 432);
        if (z) {
            hod.g(hodVar, dbg.f0(0.5f, dbg.X(mt0Var), -9756877), 0.0f, null, new w12((byte) 20), 6);
            hodVar2 = hodVar;
            hod.g(hodVar2, -1, 0.0f, null, new w12((byte) 21), 6);
        } else if (i == 1 || i == 6) {
            hodVar2 = hodVar;
            hod.g(hodVar2, -1, 0.0f, null, new w12((byte) 13), 6);
        } else {
            hodVar2 = hodVar;
        }
        dbg.G(hodVar2, new float[]{22.0f, 72.0f, 21.0f, 44.0f, 25.0f, 30.0f, 36.0f, 21.0f, 50.0f, 19.0f, 64.0f, 21.0f, 75.0f, 30.0f, 79.0f, 44.0f, 78.0f, 72.0f, 74.0f, 56.0f, 73.0f, 42.0f, 69.0f, 46.0f, 66.0f, 36.0f, 61.0f, 44.0f, 56.0f, 35.0f, 50.0f, 44.0f, 45.0f, 35.0f, 39.0f, 44.0f, 34.0f, 36.0f, 31.0f, 46.0f, 27.0f, 42.0f, 26.0f, 56.0f}, -5362109, 1.3f, 8);
        dbg.Z(50.0f, 46.0f, 22.0f, 212.0f, 300.0f, 0.85f, -2065778, 6, hodVar);
        u6e.c0(hodVar, 50.0f, 26.0f, i, f2);
        hodVar.m();
        int iB = B(mt0Var);
        float f3 = (fM * 1.5f) + 79.0f;
        float f4 = 82.0f - (fM * 2.0f);
        hod.i(hodVar, -1951174, dbg.d0(-1951174), 1.5f, null, new n30(f3, f4, (byte) 9), 24);
        float f5 = f4 - 4.0f;
        float f6 = (fM * 6.0f) + 13.0f;
        ht0 ht0VarH = hodVar.h(f3, f5, f6, 0.9f, iB);
        god godVar = new god(hodVar);
        godVar.f(f3, f5, f6, f6);
        hodVar.b.add(new du0(godVar.c(), iB, 0.0f, (fM * 0.35f) + 0.55f, ht0VarH));
        hod.x(hodVar, dbg.f0(0.45f, iB, -1), lra.c(1.0f, fB, 2.2f, 0.2f), k(fB) * 0.9f, null, new p30(f3, f4, fB, (byte) 15), 8);
        hodVar.r();
        hodVar.s(1.25f, 1.25f, f3, f4 + 6.0f);
        hod.i(hodVar, mt0Var.b, dbg.X(mt0Var), 1.1f, null, new n30(f3, f4, (byte) 10), 24);
        hodVar.m();
        hodVar.r();
        hodVar.n(k2g.C(f2, 2, 4) * (-360.0f), f3, f5);
        hod.x(hodVar, dbg.f0(0.55f, iB, -1), 1.4f, 0.9f, null, new n30(f3, f4, (byte) 11), 8);
        hodVar.m();
        hod.g(hodVar, dbg.f0(0.6f, iB, -1), fM, null, new p30(f3, f4, fM, (byte) 16), 4);
        hodVar.m();
    }

    public static final void J(float f2, int i, hod hodVar) {
        byte b2;
        hod hodVar2;
        mt0 mt0Var = hodVar.a;
        int iB = B(mt0Var);
        float fD = b3.d(f2, 0.12f, 0.3f, 2, 4);
        ht0 ht0VarH = hodVar.h(66.0f, 37.0f, 34.0f, 0.75f, iB);
        int i2 = iB;
        god godVar = new god(hodVar);
        godVar.f(66.0f, 37.0f, 34.0f, 34.0f);
        hodVar.b.add(new du0(godVar.c(), i2, 0.0f, fD, ht0VarH));
        int i3 = 0;
        while (true) {
            b2 = 9;
            if (i3 >= 3) {
                break;
            }
            float fB = k2g.B(f2, i3 / 3.0f, 2);
            int i4 = i2;
            hod.x(hodVar, i4, 2.8f - (1.6f * fB), k(fB), null, new x12((22.0f * fB) + 26.0f, b2), 8);
            i2 = i4;
            i3++;
        }
        dbg.C(51.0f, -2300172, hodVar);
        hod.i(hodVar, -2300172, dbg.d0(-2300172), 1.2f, null, new w12((byte) 8), 24);
        U(hodVar, 87.0f, 17.0f, 79.0f, 8.5f);
        float fV = k2g.V(f2, 2, 4) * 1.2f;
        float fU = k2g.U(f2, 0.2f, 1) * 1.2f;
        hodVar.r();
        hodVar.n(k2g.V(f2, 1, 4) * 1.4f, 50.0f, 77.0f);
        byte b3 = 10;
        byte b4 = 11;
        dbg.G(hodVar, new float[]{21.0f, 60.0f, 16.5f + fU, 63.0f, 19.5f, 53.0f, 18.0f, 42.0f, 23.0f, 27.0f, 36.0f, 19.0f, 52.0f, 17.0f, 67.0f, 21.0f, 77.0f, 30.0f, 82.0f, 43.0f, 80.5f, 53.0f, fU + 84.0f, 62.0f, 78.5f, 60.0f, 75.0f, 63.0f, 72.0f, 53.0f, 28.0f, 53.0f, 25.0f, 63.0f}, -731015, 1.6f, 8);
        dbg.H(hodVar, 51.0f);
        dbg.F(hodVar, 51.0f, i, f2, -13883340, 0, i != 0, false, null, 304);
        if (i == 0) {
            hodVar2 = hodVar;
            hod.g(hodVar2, dbg.f0(0.5f, dbg.X(mt0Var), -9756877), 0.0f, null, new w12(b2), 6);
            hod.g(hodVar2, -1, 0.0f, null, new w12(b3), 6);
        } else {
            hodVar2 = hodVar;
        }
        float f3 = 0.5f * fV;
        dbg.G(hodVar2, new float[]{f3 + 23.0f, 58.0f, 20.5f, 48.0f, 22.5f, 35.0f, 31.0f, 23.0f, 46.0f, 18.0f, 61.0f, 20.0f, 73.0f, 27.0f, 79.0f, 39.0f, 79.5f, 52.0f, f3 + 78.0f, 58.0f, 74.5f, 50.0f, 72.0f, 44.0f, fV + 69.0f, 54.0f, 65.0f, 42.0f, fV + 59.5f, 52.0f, 56.0f, 39.0f, 48.0f, 32.0f, 45.0f, 41.0f, 42.0f - fV, 50.0f, 38.5f, 40.0f, 33.0f - fV, 52.0f, 30.0f, 43.0f, 26.5f, 51.0f}, -731015, 1.3f, 8);
        hod.x(hodVar2, dbg.d0(-731015), 1.0f, 0.8f, null, new w12(b4), 8);
        dbg.Z(50.0f, 45.0f, 23.0f, 212.0f, 300.0f, 0.95f, -2350, 6, hodVar);
        u6e.c0(hodVar, 51.0f, 26.0f, i, f2);
        hodVar.m();
    }

    public static final w43 K(wd1 wd1Var) {
        return new w43(wd1Var, 0);
    }

    public static final w43 L(wd1 wd1Var) {
        return new w43(wd1Var);
    }

    public static final void M() {
        try {
            vpe vpeVar = d;
            if (vpeVar == null) {
                vpeVar = (vpe) ((vm3) ((ye5) nd5.c().b(ye5.class))).o.get();
                vpeVar.getClass();
                d = vpeVar;
            }
            if (vpeVar == null) {
                e77.X("sharedSessionRepository");
                throw null;
            }
            if (vpeVar.i) {
                if (vpeVar != null) {
                    vpeVar.a();
                } else {
                    e77.X("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object N(n61 n61Var, i41 i41Var, long j, ej4 ej4Var, la3 la3Var) {
        hj4 hj4Var;
        i41 i41Var2;
        n61 n61Var2;
        ej4 ej4Var2;
        long j2;
        long j3;
        if (la3Var instanceof hj4) {
            hj4Var = (hj4) la3Var;
            int i = hj4Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                hj4Var.A = i - Integer.MIN_VALUE;
            } else {
                hj4Var = new hj4(la3Var);
            }
        } else {
            hj4Var = new hj4(la3Var);
        }
        Object objV = hj4Var.z;
        int i2 = hj4Var.A;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            nj njVar = n61Var.o;
            hj4Var.v = n61Var;
            i41Var2 = i41Var;
            hj4Var.w = i41Var2;
            hj4Var.x = ej4Var;
            hj4Var.y = j;
            hj4Var.A = 1;
            objV = bf3.v(njVar, hj4Var);
            if (objV != jc3Var) {
                n61Var2 = n61Var;
                ej4Var2 = ej4Var;
                j2 = j;
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objV);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = hj4Var.y;
        ej4Var2 = hj4Var.x;
        i41Var2 = hj4Var.w;
        n61Var2 = hj4Var.v;
        d26.N(objV);
        long j4 = ((hi4) objV).d;
        i41Var2.getClass();
        if (j4 != 0) {
            long j5 = j2 - j4;
            int iOrdinal = i41Var2.ordinal();
            if (iOrdinal == 0) {
                j3 = 1;
            } else if (iOrdinal == 1) {
                j3 = 7;
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return null;
                }
                j3 = 30;
            }
            if (j5 >= j3 * 86400000) {
                ej4Var2.b();
                hj4Var.v = null;
                hj4Var.w = null;
                hj4Var.x = null;
                hj4Var.y = j2;
                hj4Var.A = 2;
                if (n61Var2.i(j2, hj4Var) == jc3Var) {
                    return jc3Var;
                }
            }
        } else {
            ej4Var2.b();
            hj4Var.v = null;
            hj4Var.w = null;
            hj4Var.x = null;
            hj4Var.y = j2;
            hj4Var.A = 2;
            if (n61Var2.i(j2, hj4Var) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    public static float O(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return ul4.c(edgeEffect, f2, f3);
        }
        edgeEffect.onPull(f2, f3);
        return f2;
    }

    public static final void P(Context context, String str) {
        context.getClass();
        str.getClass();
        try {
            oj8 oj8Var = new oj8((byte) 8);
            ((Intent) oj8Var.t).putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", 1);
            j27 j27VarH0 = oj8Var.h0();
            Uri uri = Uri.parse(str);
            Intent intent = (Intent) j27VarH0.t;
            intent.setData(uri);
            context.startActivity(intent, (Bundle) j27VarH0.u);
        } catch (Exception e2) {
            vc7 vc7Var = ef8.b;
            gjb.a.a(e2);
        }
    }

    public static final long Q(long j, uu5 uu5Var) {
        long jG = j;
        zk4 zk4Var = sl8.a;
        long j2 = ((pl8) uu5Var.k(zk4Var)).a.q;
        int i = 0;
        boolean z = rn3.I(((pl8) uu5Var.k(zk4Var)).a.p) < 0.5f;
        boolean zF = uu5Var.f(jG) | uu5Var.f(j2) | uu5Var.h(z);
        Object objT = uu5Var.T();
        if (zF || objT == a13.a) {
            float[] fArr = new float[3];
            Color.colorToHSV(rn3.Y(jG), fArr);
            float f2 = fArr[1];
            float f3 = 1.0f;
            if (f2 > 0.6f) {
                float fI = rn3.I(jG);
                float fPow = fI <= 0.0031308f ? fI * 12.92f : (((float) Math.pow(fI, 0.4166666567325592d)) * 1.055f) - 0.055f;
                jG = rn3.G(jG, rn3.g(fPow, fPow, fPow, null, 24), 1.0f - (0.6f / f2));
            }
            float f4 = 0.7f;
            if (((float) ick.D(bf3.e(rn3.G(jG, jG, 0.7f)), bf3.e(j2))) < 4.95f) {
                long j3 = z ? -64710545671979008L : -2825792128024576L;
                float f5 = 0.0f;
                while (i < 8) {
                    float f6 = (f5 + f3) / 2.0f;
                    if (((float) ick.D(bf3.e(rn3.G(jG, rn3.G(jG, j3, f6), f4)), bf3.e(j2))) >= 4.95f) {
                        f3 = f6;
                    } else {
                        f5 = f6;
                    }
                    i++;
                    f4 = 0.7f;
                }
                jG = rn3.G(jG, j3, f3);
            }
            objT = new wl2(jG);
            uu5Var.t0(objT);
        }
        return ((wl2) objT).a;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x02a2 A[LOOP:0: B:22:0x02a0->B:23:0x02a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x02f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:29:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:31:0x02ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0301  */
    /* JADX WARN: Code duplicated, block: B:34:0x0305  */
    /* JADX WARN: Code duplicated, block: B:35:0x0309  */
    /* JADX WARN: Code duplicated, block: B:37:0x030d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0311 A[LOOP:1: B:38:0x030f->B:39:0x0311, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x033a  */
    /* JADX WARN: Code duplicated, block: B:42:0x034f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0363  */
    /* JADX WARN: Code duplicated, block: B:44:0x037a  */
    /* JADX WARN: Code duplicated, block: B:48:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:53:0x03da  */
    /* JADX WARN: Code duplicated, block: B:55:0x03df  */
    /* JADX WARN: Code duplicated, block: B:56:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:59:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:67:0x0413  */
    public static final void R(float f2, final int i, hod hodVar) {
        float[] fArr;
        k3b k3bVar;
        k3b k3bVar2;
        final float f3;
        int i2;
        float[] fArr2;
        god godVar;
        int i3;
        byte b2;
        int i4;
        float f4;
        float f5;
        byte b3;
        byte b4;
        int i5;
        byte b5;
        byte b6;
        byte b7;
        hod hodVar2;
        int i6;
        byte b8;
        int i7;
        byte b9 = 0;
        byte b10 = 6;
        float fC = k2g.C(f2, 0, 6);
        float fB = ee6.b(fC, 0.5f, 0.28f, 0.0f, 1.0f);
        float fK = k(fB);
        float fV = k2g.V(f2, 1, 4) * 0.6f;
        mt0 mt0Var = hodVar.a;
        int iB = B(mt0Var);
        float f6 = fK * 0.85f;
        hod.g(hodVar, iB, f6, null, new w12((byte) 4), 4);
        hod.i(hodVar, -856348, dbg.d0(-856348), 1.6f, null, new w12((byte) 5), 24);
        hod.g(hodVar, dbg.I(-856348), 0.0f, null, new w12(b10), 6);
        hod.i(hodVar, -856348, dbg.d0(-856348), 1.3f, null, new w12((byte) 7), 24);
        U(hodVar, 89.0f, 22.0f, 78.0f, 10.0f);
        hodVar.r();
        hodVar.y(0.0f, fV);
        hodVar.n(k2g.U(f2, 0.25f, 1) * 1.2f, 50.0f, 77.0f);
        hod.i(hodVar, mt0Var.b, dbg.X(mt0Var), 1.2f, null, new w12((byte) 22), 24);
        w12 w12Var = new w12((byte) 23);
        hod.g(hodVar, mt0Var.b, 0.0f, null, w12Var, 6);
        hod.g(hodVar, dbg.W(mt0Var), 0.0f, null, new w12((byte) 24), 6);
        hod.x(hodVar, dbg.X(mt0Var), 1.5f, 0.0f, null, w12Var, 12);
        hod.x(hodVar, dbg.X(mt0Var), 1.0f, 0.55f, null, new w12((byte) 25), 8);
        dbg.G(hodVar, new float[]{23.5f, 48.0f, 20.5f, 35.0f, 26.0f, 23.0f, 38.0f, 16.5f, 54.0f, 15.5f, 68.0f, 20.0f, 77.5f, 30.0f, 79.5f, 43.0f, 77.0f, 49.0f, 74.5f, 41.0f, 69.0f, 36.0f, 64.0f, 37.0f, 60.0f, 33.5f, 50.0f, 33.0f, 42.0f, 30.0f, 39.5f, 34.5f, 33.0f, 36.5f, 27.5f, 40.0f}, -14540756, 2.4f, 8);
        hod.x(hodVar, dbg.d0(-14540756), 1.1f, 0.0f, null, new w12((byte) 26), 12);
        dbg.Z(50.0f, 47.0f, 26.0f, 228.0f, 300.0f, 0.9f, -10855818, 5, hodVar);
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        int i8 = 2;
        float[] fArr3 = {38.4f, 61.6f};
        if (i == 0 || i == 1 || i == 6 || i == 9) {
            fArr = fArr3;
            hod.g(hodVar, -33123, 0.4f, null, new w12((byte) 27), 4);
        } else {
            fArr = fArr3;
        }
        if (i == 3) {
            k3bVar = new k3b(Float.valueOf(-2.2f), Float.valueOf(-2.0f));
        } else {
            if (i != 4) {
                if (i == 7) {
                    k3bVar2 = new k3b(Float.valueOf(-1.8f), fValueOf2);
                } else if (i != 8) {
                    k3bVar2 = new k3b(fValueOf, Float.valueOf(0.2f));
                } else {
                    k3bVar = new k3b(Float.valueOf(2.2f), Float.valueOf(-0.8f));
                }
                final float fFloatValue = ((Number) k3bVar2.q).floatValue();
                final float fFloatValue2 = ((Number) k3bVar2.t).floatValue();
                f3 = 52.0f;
                final float[] fArr4 = fArr;
                i2 = i;
                fArr2 = fArr;
                hod.x(hodVar, -14540756, 2.3f, 0.0f, null, new gt5() { // from class: y12
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        god godVar2 = (god) obj;
                        godVar2.getClass();
                        int i9 = 0;
                        while (i9 < 2) {
                            float f7 = fArr4[i9];
                            float f8 = i9 == 0 ? -1.0f : 1.0f;
                            float f9 = 0.0f;
                            if (i == 5 && f8 > 0.0f) {
                                f9 = -1.8f;
                            }
                            float f10 = f3 - 9.6f;
                            float f11 = fFloatValue;
                            godVar2.e(f7 - (3.4f * f8), (f10 - 2.6f) + f11 + f9);
                            float f12 = fFloatValue2;
                            godVar2.h((0.6f * f8) + f7, ((f11 + f12) / 2.0f) + (f10 - 4.2f) + f9, (f8 * 4.4f) + f7, (f10 - 2.4f) + f12 + f9);
                            i9++;
                        }
                        return woi.a;
                    }
                }, 12);
                float fB2 = ee6.b(fC, 0.08f, 0.22f, 0.0f, 1.0f);
                float fK2 = k(fB2);
                byte b11 = 5;
                ht0 ht0VarJ = hodVar.j(30.0f, 42.4f, 48.0f, 61.6f, fValueOf, Integer.valueOf(dbg.f0((fK2 * 0.25f) + 0.75f, -3547662, -1)), Float.valueOf(0.55f), Integer.valueOf(dbg.f0((fK2 * 0.5f) + 0.2f, -3547662, -1)), fValueOf2, Integer.valueOf(dbg.f0((1.0f - fK2) * 0.35f, -3547662, -9464892)));
                godVar = new god(hodVar);
                for (i3 = 0; i3 < i8; i3++) {
                    godVar.f(fArr2[i3], 52.0f, 9.6f, 9.6f);
                }
                hodVar.b.add(new du0(godVar.c(), -3547662, 0.0f, 0.97f, ht0VarJ));
                hod.x(hodVar, -1, 2.4f, 0.85f, null, new z12(fArr2, f3, b9), 8);
                hod.x(hodVar, -1, 3.0f, fK2 * 0.95f, null, new jm1(fArr2, fB2, f3, i8), 8);
                if (i2 != 1) {
                    if (i2 != i8) {
                        i6 = 3;
                        if (i2 != 3) {
                            b8 = 4;
                            if (i2 != 4) {
                                i4 = i2;
                                b2 = 4;
                                hod.x(hodVar, -13748912, 1.5f, 0.7f, null, new z12(fArr2, f3, b2), 8);
                            } else if (i2 != 6) {
                                i7 = 0;
                                while (i7 < i8) {
                                    hod.v(hodVar, fArr2[i7] + 1.0f, 53.0f, ((k2g.V(f2, i6, b8) * 0.2f) + 0.85f) * 3.6f, -14020, 0.0f, null, 240);
                                    i7++;
                                    i2 = i;
                                    i6 = 3;
                                    b8 = 4;
                                }
                                i4 = i2;
                                b2 = b8;
                            } else if (i2 != 9) {
                                b2 = 4;
                                i4 = i2;
                            } else {
                                b2 = 4;
                            }
                        } else {
                            i4 = i2;
                            b2 = 4;
                            hod.g(hodVar, -13748912, 0.8f, null, new z12(fArr2, f3, (byte) 3), 4);
                        }
                    } else {
                        i4 = i2;
                        b2 = 4;
                        hod.x(hodVar, -13748912, 1.6f, 0.8f, null, new z12(fArr2, f3, (byte) i8), 8);
                    }
                    hod.x(hodVar, -14015437, 1.6f, 0.0f, null, new z12(fArr2, f3, b11), 12);
                    hod.g(hodVar, dbg.W(mt0Var), 0.0f, null, new x12(f3, (byte) 12), 6);
                    hod.x(hodVar, dbg.X(mt0Var), 1.0f, 0.8f, null, new x12(f3, (byte) 13), 8);
                    if (i4 == 0 && i4 != 1) {
                        switch (i4) {
                            case 6:
                            case 9:
                                f4 = -1.4f;
                                break;
                            case 7:
                            case 8:
                                f4 = 1.8f;
                                break;
                            default:
                                f4 = 0.0f;
                                break;
                        }
                    } else {
                        f4 = -1.4f;
                    }
                    if (i4 == 5) {
                        f5 = -1.8f;
                    } else {
                        f5 = f4;
                    }
                    hod.g(hodVar, -14540756, 0.0f, null, new p30(64.6f, f5, f4, (byte) 17), 6);
                    if (i4 == 1 && i4 != 3 && i4 != 6) {
                        b4 = 7;
                        b3 = 8;
                        if (i4 != 7 && i4 != 8) {
                            hodVar2 = hodVar;
                            b5 = 8;
                            b6 = b2;
                            b7 = 1;
                            i5 = i4;
                        }
                        u6e.c0(hodVar2, 47.0f, 28.0f, i5, f2);
                        hodVar2.m();
                        float f7 = 82.0f - (fK * 1.4f);
                        hod.i(hodVar, -856348, dbg.d0(-856348), 1.5f, null, new x12(f7, b6), 24);
                        hod.x(hodVar, dbg.d0(-856348), 1.1f, 0.8f, null, new x12(f7, b11), 8);
                        hod.i(hodVar, r27.b, dbg.X(r27), 1.3f, null, new x12(f7, b10), 24);
                        hod.g(hodVar, dbg.W(r27), 0.0f, null, new x12(f7, b4), 6);
                        float fZ = (k2g.z(fB) * 720.0f) - 35.0f;
                        hod.x(hodVar, dbg.f0(0.35f, B(r27), -1), 1.6f, f6, null, new n30(f7, fZ, b5), 8);
                        hodVar.r();
                        hodVar.n(fZ, 82.0f, f7 - 5.0f);
                        hod.i(hodVar, -13879984, -15460314, 0.9f, null, new x12(hodVar, f7, b5), 24);
                        hod.g(hodVar, -1512204, 0.0f, null, new x12(hodVar, f7, b7), 6);
                        hodVar.m();
                        hod.x(hodVar, dbg.X(mt0Var), 1.1f, 0.0f, null, new x12(f7, i8), 12);
                    }
                    b3 = 8;
                    b4 = 7;
                    i5 = i4;
                    b5 = b3;
                    b6 = b2;
                    b7 = 1;
                    u6e.d0(50.0f, 69.799995f, 2.6f, f2, i5, dbg.X(mt0Var), hodVar);
                    hodVar2 = hodVar;
                    u6e.c0(hodVar2, 47.0f, 28.0f, i5, f2);
                    hodVar2.m();
                    float f8 = 82.0f - (fK * 1.4f);
                    hod.i(hodVar, -856348, dbg.d0(-856348), 1.5f, null, new x12(f8, b6), 24);
                    hod.x(hodVar, dbg.d0(-856348), 1.1f, 0.8f, null, new x12(f8, b11), 8);
                    hod.i(hodVar, r27.b, dbg.X(r27), 1.3f, null, new x12(f8, b10), 24);
                    hod.g(hodVar, dbg.W(r27), 0.0f, null, new x12(f8, b4), 6);
                    float fZ2 = (k2g.z(fB) * 720.0f) - 35.0f;
                    hod.x(hodVar, dbg.f0(0.35f, B(r27), -1), 1.6f, f6, null, new n30(f8, fZ2, b5), 8);
                    hodVar.r();
                    hodVar.n(fZ2, 82.0f, f8 - 5.0f);
                    hod.i(hodVar, -13879984, -15460314, 0.9f, null, new x12(hodVar, f8, b5), 24);
                    hod.g(hodVar, -1512204, 0.0f, null, new x12(hodVar, f8, b7), 6);
                    hodVar.m();
                    hod.x(hodVar, dbg.X(mt0Var), 1.1f, 0.0f, null, new x12(f8, i8), 12);
                }
                b2 = 4;
                i4 = i2;
                hod.x(hodVar, -13748912, 1.6f, 0.8f, null, new z12(fArr2, f3, (byte) 1), 8);
                hod.x(hodVar, -14015437, 1.6f, 0.0f, null, new z12(fArr2, f3, b11), 12);
                hod.g(hodVar, dbg.W(mt0Var), 0.0f, null, new x12(f3, (byte) 12), 6);
                hod.x(hodVar, dbg.X(mt0Var), 1.0f, 0.8f, null, new x12(f3, (byte) 13), 8);
                if (i4 == 0) {
                    f4 = -1.4f;
                } else {
                    f4 = -1.4f;
                }
                if (i4 == 5) {
                    f5 = -1.8f;
                } else {
                    f5 = f4;
                }
                hod.g(hodVar, -14540756, 0.0f, null, new p30(64.6f, f5, f4, (byte) 17), 6);
                if (i4 == 1) {
                    b3 = 8;
                    b4 = 7;
                    i5 = i4;
                    b5 = b3;
                    b6 = b2;
                    b7 = 1;
                    u6e.d0(50.0f, 69.799995f, 2.6f, f2, i5, dbg.X(mt0Var), hodVar);
                    hodVar2 = hodVar;
                } else {
                    b3 = 8;
                    b4 = 7;
                    i5 = i4;
                    b5 = b3;
                    b6 = b2;
                    b7 = 1;
                    u6e.d0(50.0f, 69.799995f, 2.6f, f2, i5, dbg.X(mt0Var), hodVar);
                    hodVar2 = hodVar;
                }
                u6e.c0(hodVar2, 47.0f, 28.0f, i5, f2);
                hodVar2.m();
                float f9 = 82.0f - (fK * 1.4f);
                hod.i(hodVar, -856348, dbg.d0(-856348), 1.5f, null, new x12(f9, b6), 24);
                hod.x(hodVar, dbg.d0(-856348), 1.1f, 0.8f, null, new x12(f9, b11), 8);
                hod.i(hodVar, r27.b, dbg.X(r27), 1.3f, null, new x12(f9, b10), 24);
                hod.g(hodVar, dbg.W(r27), 0.0f, null, new x12(f9, b4), 6);
                float fZ3 = (k2g.z(fB) * 720.0f) - 35.0f;
                hod.x(hodVar, dbg.f0(0.35f, B(r27), -1), 1.6f, f6, null, new n30(f9, fZ3, b5), 8);
                hodVar.r();
                hodVar.n(fZ3, 82.0f, f9 - 5.0f);
                hod.i(hodVar, -13879984, -15460314, 0.9f, null, new x12(hodVar, f9, b5), 24);
                hod.g(hodVar, -1512204, 0.0f, null, new x12(hodVar, f9, b7), 6);
                hodVar.m();
                hod.x(hodVar, dbg.X(mt0Var), 1.1f, 0.0f, null, new x12(f9, i8), 12);
            }
            k3bVar = new k3b(Float.valueOf(0.6f), Float.valueOf(0.8f));
        }
        k3bVar2 = k3bVar;
        final float fFloatValue3 = ((Number) k3bVar2.q).floatValue();
        final float fFloatValue4 = ((Number) k3bVar2.t).floatValue();
        f3 = 52.0f;
        final float[] fArr5 = fArr;
        i2 = i;
        fArr2 = fArr;
        hod.x(hodVar, -14540756, 2.3f, 0.0f, null, new gt5() { // from class: y12
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                god godVar2 = (god) obj;
                godVar2.getClass();
                int i9 = 0;
                while (i9 < 2) {
                    float f10 = fArr5[i9];
                    float f11 = i9 == 0 ? -1.0f : 1.0f;
                    float f12 = 0.0f;
                    if (i == 5 && f11 > 0.0f) {
                        f12 = -1.8f;
                    }
                    float f13 = f3 - 9.6f;
                    float f14 = fFloatValue3;
                    godVar2.e(f10 - (3.4f * f11), (f13 - 2.6f) + f14 + f12);
                    float f15 = fFloatValue4;
                    godVar2.h((0.6f * f11) + f10, ((f14 + f15) / 2.0f) + (f13 - 4.2f) + f12, (f11 * 4.4f) + f10, (f13 - 2.4f) + f15 + f12);
                    i9++;
                }
                return woi.a;
            }
        }, 12);
        float fB3 = ee6.b(fC, 0.08f, 0.22f, 0.0f, 1.0f);
        float fK3 = k(fB3);
        byte b12 = 5;
        ht0 ht0VarJ2 = hodVar.j(30.0f, 42.4f, 48.0f, 61.6f, fValueOf, Integer.valueOf(dbg.f0((fK3 * 0.25f) + 0.75f, -3547662, -1)), Float.valueOf(0.55f), Integer.valueOf(dbg.f0((fK3 * 0.5f) + 0.2f, -3547662, -1)), fValueOf2, Integer.valueOf(dbg.f0((1.0f - fK3) * 0.35f, -3547662, -9464892)));
        godVar = new god(hodVar);
        while (i3 < i8) {
            godVar.f(fArr2[i3], 52.0f, 9.6f, 9.6f);
        }
        hodVar.b.add(new du0(godVar.c(), -3547662, 0.0f, 0.97f, ht0VarJ2));
        hod.x(hodVar, -1, 2.4f, 0.85f, null, new z12(fArr2, f3, b9), 8);
        hod.x(hodVar, -1, 3.0f, fK3 * 0.95f, null, new jm1(fArr2, fB3, f3, i8), 8);
        if (i2 != 1) {
            if (i2 != i8) {
                i6 = 3;
                if (i2 != 3) {
                    b8 = 4;
                    if (i2 != 4) {
                        i4 = i2;
                        b2 = 4;
                        hod.x(hodVar, -13748912, 1.5f, 0.7f, null, new z12(fArr2, f3, b2), 8);
                    } else if (i2 != 6) {
                        i7 = 0;
                        while (i7 < i8) {
                            hod.v(hodVar, fArr2[i7] + 1.0f, 53.0f, ((k2g.V(f2, i6, b8) * 0.2f) + 0.85f) * 3.6f, -14020, 0.0f, null, 240);
                            i7++;
                            i2 = i;
                            i6 = 3;
                            b8 = 4;
                        }
                        i4 = i2;
                        b2 = b8;
                    } else if (i2 != 9) {
                        b2 = 4;
                        i4 = i2;
                    } else {
                        b2 = 4;
                    }
                } else {
                    i4 = i2;
                    b2 = 4;
                    hod.g(hodVar, -13748912, 0.8f, null, new z12(fArr2, f3, (byte) 3), 4);
                }
            } else {
                i4 = i2;
                b2 = 4;
                hod.x(hodVar, -13748912, 1.6f, 0.8f, null, new z12(fArr2, f3, (byte) i8), 8);
            }
            hod.x(hodVar, -14015437, 1.6f, 0.0f, null, new z12(fArr2, f3, b12), 12);
            hod.g(hodVar, dbg.W(mt0Var), 0.0f, null, new x12(f3, (byte) 12), 6);
            hod.x(hodVar, dbg.X(mt0Var), 1.0f, 0.8f, null, new x12(f3, (byte) 13), 8);
            if (i4 == 0) {
                f4 = -1.4f;
            } else {
                f4 = -1.4f;
            }
            if (i4 == 5) {
                f5 = -1.8f;
            } else {
                f5 = f4;
            }
            hod.g(hodVar, -14540756, 0.0f, null, new p30(64.6f, f5, f4, (byte) 17), 6);
            if (i4 == 1) {
                b3 = 8;
                b4 = 7;
                i5 = i4;
                b5 = b3;
                b6 = b2;
                b7 = 1;
                u6e.d0(50.0f, 69.799995f, 2.6f, f2, i5, dbg.X(mt0Var), hodVar);
                hodVar2 = hodVar;
            } else {
                b3 = 8;
                b4 = 7;
                i5 = i4;
                b5 = b3;
                b6 = b2;
                b7 = 1;
                u6e.d0(50.0f, 69.799995f, 2.6f, f2, i5, dbg.X(mt0Var), hodVar);
                hodVar2 = hodVar;
            }
            u6e.c0(hodVar2, 47.0f, 28.0f, i5, f2);
            hodVar2.m();
            float f10 = 82.0f - (fK * 1.4f);
            hod.i(hodVar, -856348, dbg.d0(-856348), 1.5f, null, new x12(f10, b6), 24);
            hod.x(hodVar, dbg.d0(-856348), 1.1f, 0.8f, null, new x12(f10, b12), 8);
            hod.i(hodVar, r27.b, dbg.X(r27), 1.3f, null, new x12(f10, b10), 24);
            hod.g(hodVar, dbg.W(r27), 0.0f, null, new x12(f10, b4), 6);
            float fZ4 = (k2g.z(fB) * 720.0f) - 35.0f;
            hod.x(hodVar, dbg.f0(0.35f, B(r27), -1), 1.6f, f6, null, new n30(f10, fZ4, b5), 8);
            hodVar.r();
            hodVar.n(fZ4, 82.0f, f10 - 5.0f);
            hod.i(hodVar, -13879984, -15460314, 0.9f, null, new x12(hodVar, f10, b5), 24);
            hod.g(hodVar, -1512204, 0.0f, null, new x12(hodVar, f10, b7), 6);
            hodVar.m();
            hod.x(hodVar, dbg.X(mt0Var), 1.1f, 0.0f, null, new x12(f10, i8), 12);
        }
        b2 = 4;
        i4 = i2;
        hod.x(hodVar, -13748912, 1.6f, 0.8f, null, new z12(fArr2, f3, (byte) 1), 8);
        hod.x(hodVar, -14015437, 1.6f, 0.0f, null, new z12(fArr2, f3, b12), 12);
        hod.g(hodVar, dbg.W(mt0Var), 0.0f, null, new x12(f3, (byte) 12), 6);
        hod.x(hodVar, dbg.X(mt0Var), 1.0f, 0.8f, null, new x12(f3, (byte) 13), 8);
        if (i4 == 0) {
            f4 = -1.4f;
        } else {
            f4 = -1.4f;
        }
        if (i4 == 5) {
            f5 = -1.8f;
        } else {
            f5 = f4;
        }
        hod.g(hodVar, -14540756, 0.0f, null, new p30(64.6f, f5, f4, (byte) 17), 6);
        if (i4 == 1) {
            b3 = 8;
            b4 = 7;
            i5 = i4;
            b5 = b3;
            b6 = b2;
            b7 = 1;
            u6e.d0(50.0f, 69.799995f, 2.6f, f2, i5, dbg.X(mt0Var), hodVar);
            hodVar2 = hodVar;
        } else {
            b3 = 8;
            b4 = 7;
            i5 = i4;
            b5 = b3;
            b6 = b2;
            b7 = 1;
            u6e.d0(50.0f, 69.799995f, 2.6f, f2, i5, dbg.X(mt0Var), hodVar);
            hodVar2 = hodVar;
        }
        u6e.c0(hodVar2, 47.0f, 28.0f, i5, f2);
        hodVar2.m();
        float f11 = 82.0f - (fK * 1.4f);
        hod.i(hodVar, -856348, dbg.d0(-856348), 1.5f, null, new x12(f11, b6), 24);
        hod.x(hodVar, dbg.d0(-856348), 1.1f, 0.8f, null, new x12(f11, b12), 8);
        hod.i(hodVar, r27.b, dbg.X(r27), 1.3f, null, new x12(f11, b10), 24);
        hod.g(hodVar, dbg.W(r27), 0.0f, null, new x12(f11, b4), 6);
        float fZ5 = (k2g.z(fB) * 720.0f) - 35.0f;
        hod.x(hodVar, dbg.f0(0.35f, B(r27), -1), 1.6f, f6, null, new n30(f11, fZ5, b5), 8);
        hodVar.r();
        hodVar.n(fZ5, 82.0f, f11 - 5.0f);
        hod.i(hodVar, -13879984, -15460314, 0.9f, null, new x12(hodVar, f11, b5), 24);
        hod.g(hodVar, -1512204, 0.0f, null, new x12(hodVar, f11, b7), 6);
        hodVar.m();
        hod.x(hodVar, dbg.X(mt0Var), 1.1f, 0.0f, null, new x12(f11, i8), 12);
    }

    public static final void S(god godVar, float[] fArr) {
        int length = fArr.length / 2;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            int i3 = i << 1;
            float f2 = fArr[i3];
            float f3 = fArr[i3 + 1];
            int i4 = (((i + length) - 1) % length) << 1;
            float f4 = f2 - fArr[i4];
            float f5 = f3 - fArr[i4 + 1];
            int i5 = (i2 % length) << 1;
            float f6 = fArr[i5] - f2;
            float f7 = fArr[i5 + 1] - f3;
            float fSqrt = (float) Math.sqrt((f5 * f5) + (f4 * f4));
            if (fSqrt < 0.001f) {
                fSqrt = 0.001f;
            }
            float fSqrt2 = (float) Math.sqrt((f7 * f7) + (f6 * f6));
            float f8 = fSqrt2 >= 0.001f ? fSqrt2 : 0.001f;
            float fMin = Math.min(1.8f, fSqrt / 2.0f);
            float fMin2 = Math.min(1.8f, f8 / 2.0f);
            if (i == 0) {
                godVar.e(b3.B(f4, fSqrt, fMin, f2), b3.B(f5, fSqrt, fMin, f3));
            } else {
                godVar.d(b3.B(f4, fSqrt, fMin, f2), b3.B(f5, fSqrt, fMin, f3));
            }
            godVar.h(f2, f3, ((f6 / f8) * fMin2) + f2, ((f7 / f8) * fMin2) + f3);
            i = i2;
        }
        godVar.m();
    }

    public static final String T(int i, uu5 uu5Var) {
        Resources resources = (Resources) uu5Var.k(st.c);
        resources.getClass();
        if (i == 0) {
            String string = resources.getString(R.string.season_specials);
            string.getClass();
            return string;
        }
        String string2 = resources.getString(R.string.season_number_label, Integer.valueOf(i));
        string2.getClass();
        return string2;
    }

    public static final void U(hod hodVar, float f2, float f3, float f4, float f5) {
        int iD0 = dbg.d0(-12613026);
        hod.i(hodVar, -12613026, iD0, 1.3f, null, new it0(f3, f2, f5, f4, (byte) 4), 24);
        hod.i(hodVar, -12613026, iD0, 1.5f, null, new n30(f3, f2, (byte) 12), 24);
        hod.g(hodVar, dbg.I(-12613026), 0.0f, null, new n30(f3, f2, (byte) 13), 6);
        hod.x(hodVar, iD0, 0.9f, 0.75f, null, new n30(f3, f2, (byte) 14), 8);
    }

    public static final String V(Resources resources, String str, int i, int i2) {
        resources.getClass();
        str.getClass();
        return lra.p(str, " - ", lt4.x(i, i2));
    }

    public static final String W(Resources resources, String str, int i) {
        String string;
        resources.getClass();
        if (i == 0) {
            string = resources.getString(R.string.season_specials);
            string.getClass();
        } else {
            string = resources.getString(R.string.season_number_label, Integer.valueOf(i));
            string.getClass();
        }
        return lra.p(str, " - ", string);
    }

    public static String X(wv0 wv0Var, mr2 mr2Var) {
        if (mr2Var instanceof ir2) {
            String str = bne.a;
            return bne.f(wv0Var, null, ((ir2) mr2Var).a, false);
        }
        if (mr2Var instanceof kr2) {
            String str2 = bne.a;
            return bne.i(wv0Var, null, ((kr2) mr2Var).a, false);
        }
        if (mr2Var instanceof jr2) {
            String str3 = bne.a;
            return bne.i(wv0Var, null, ((jr2) mr2Var).a, false);
        }
        if (mr2Var instanceof hr2) {
            String str4 = bne.a;
            return bne.i(wv0Var, null, ((hr2) mr2Var).a, false);
        }
        if ((mr2Var instanceof lr2) || mr2Var == null) {
            return null;
        }
        qp3.c();
        return null;
    }

    public static final zr9 Y(Month month) {
        return (zr9) zr9.t.get(month.getValue() - 1);
    }

    public static final float Z(float f2) {
        return (f2 * 3.1415927f) / 180.0f;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0220  */
    /* JADX WARN: Code duplicated, block: B:104:0x0231  */
    /* JADX WARN: Code duplicated, block: B:105:0x0233  */
    /* JADX WARN: Code duplicated, block: B:109:0x023d  */
    /* JADX WARN: Code duplicated, block: B:112:0x024f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0251  */
    /* JADX WARN: Code duplicated, block: B:117:0x025b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0298  */
    /* JADX WARN: Code duplicated, block: B:123:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:41:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00be  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:72:0x010e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0120  */
    /* JADX WARN: Code duplicated, block: B:76:0x0122  */
    /* JADX WARN: Code duplicated, block: B:81:0x0132  */
    /* JADX WARN: Code duplicated, block: B:84:0x016d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0173  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:96:0x0214  */
    /* JADX WARN: Code duplicated, block: B:97:0x0216  */
    public static final void a(String str, final gt5 gt5Var, boolean z, sr9 sr9Var, sr9 sr9Var2, s0h s0hVar, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        s0h s0hVarK;
        int i3;
        int i4;
        cz2 cz2Var2;
        int i5;
        int i6;
        boolean z2;
        sr9 sr9Var3;
        s0h s0hVar2;
        cz2 cz2Var3;
        f0d f0dVarW;
        int i7;
        pr9 pr9Var;
        sr9 sr9Var4;
        int i8;
        s0h s0hVar3;
        cz2 cz2Var4;
        sr9 sr9Var5;
        boolean z3;
        Object objT;
        jy1 jy1Var;
        final e4a e4aVar;
        Object objT2;
        je0 je0Var;
        boolean z4;
        boolean z5;
        Object iw1Var;
        final je0 je0Var2;
        int i9;
        boolean z6;
        boolean zH;
        Object objT3;
        final byte b2;
        boolean z7;
        boolean z8;
        Object objT4;
        boolean z9;
        boolean z10;
        Object objT5;
        boolean z11;
        boolean z12;
        Object objT6;
        String str2 = str;
        uu5 uu5Var2 = uu5Var;
        str2.getClass();
        gt5Var.getClass();
        uu5Var2.k0(-606088367);
        int i10 = (uu5Var2.g(str2) ? 4 : 2) | i | (uu5Var2.i(gt5Var) ? 32 : 16) | (uu5Var2.h(z) ? 256 : 128);
        int i11 = i2 & 8;
        if (i11 != 0) {
            i10 |= 3072;
        } else if ((i & 3072) == 0) {
            i10 |= uu5Var2.g(sr9Var) ? 2048 : 1024;
        }
        if ((i2 & 32) == 0) {
            s0hVarK = s0hVar;
            int i12 = uu5Var2.g(s0hVarK) ? 131072 : 65536;
            i3 = i10 | i12;
            i4 = i2 & 64;
            if (i4 != 0) {
                i6 = i3 | 1572864;
                cz2Var2 = cz2Var;
            } else {
                cz2Var2 = cz2Var;
                if (uu5Var2.i(cz2Var2)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i6 = i3 | i5;
            }
            if ((599187 & i6) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var2.Y(i6 & 1, z2)) {
                uu5Var2.d0();
                i7 = i & 1;
                pr9Var = pr9.q;
                if (i7 != 0 || uu5Var2.D()) {
                    if (i11 != 0) {
                        sr9Var4 = pr9Var;
                    } else {
                        sr9Var4 = sr9Var;
                    }
                    if ((i2 & 32) != 0) {
                        s0hVarK = g.k(6, uu5Var2);
                        i6 &= -458753;
                    }
                    i8 = i6;
                    if (i4 != 0) {
                        sr9Var5 = sr9Var4;
                        s0hVar3 = s0hVarK;
                        cz2Var4 = null;
                    } else {
                        s0hVar3 = s0hVarK;
                        cz2Var4 = cz2Var2;
                        sr9Var5 = sr9Var4;
                    }
                } else {
                    uu5Var2.b0();
                    if ((i2 & 32) != 0) {
                        i6 &= -458753;
                    }
                    i8 = i6;
                    s0hVar3 = s0hVarK;
                    cz2Var4 = cz2Var2;
                    sr9Var5 = sr9Var;
                }
                uu5Var2.s();
                if (uu5Var2.k(op2.a) == mp2.t) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objT = uu5Var2.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    int length = str2.length();
                    objT = tl8.B(new c4h(4, ual.c(length, length), str2));
                    uu5Var2.t0(objT);
                }
                e4aVar = (e4a) objT;
                objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = new je0();
                    uu5Var2.t0(objT2);
                }
                je0Var = (je0) objT2;
                boolean zI = uu5Var2.i(je0Var);
                if ((i8 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = zI | z4;
                Object objT7 = uu5Var2.T();
                if (!z5 || objT7 == jy1Var) {
                    iw1Var = new iw1(je0Var, str, e4aVar, null, (byte) 2);
                    je0Var2 = je0Var;
                    str2 = str;
                    uu5Var2.t0(iw1Var);
                } else {
                    je0Var2 = je0Var;
                    iw1Var = objT7;
                }
                jn4.h((ut5) iw1Var, uu5Var2, str2);
                int i13 = i8 >> 9;
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9Var5);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, bo2VarA);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF0);
                c4h c4hVar = (c4h) e4aVar.getValue();
                sr9 sr9VarF = ttf.f(sr9Var2, 1.0f);
                z3g z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
                boolean zI2 = uu5Var2.i(je0Var2);
                i9 = i8 & 112;
                if (i9 == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zH = zI2 | z6 | uu5Var2.h(z3);
                objT3 = uu5Var2.T();
                if (zH || objT3 == jy1Var) {
                    objT3 = new mn(z3, e4aVar, je0Var2, gt5Var);
                    uu5Var2.t0(objT3);
                }
                sr9 sr9Var6 = sr9Var5;
                int i14 = i13 & 896;
                boolean z13 = z3;
                b2 = 0;
                wj7.m(c4hVar, (gt5) objT3, sr9VarF, z, null, wpa.o, false, null, null, null, 0, 0, z3gVar, s0hVar3, uu5Var, ((i8 << 3) & 7168) | 12582912, 0, i14, 2097008);
                s0h s0hVar4 = s0hVar3;
                uu5Var2 = uu5Var;
                boolean zI3 = uu5Var2.i(je0Var2);
                if (i9 == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = zI3 | z7;
                objT4 = uu5Var2.T();
                if (z8 || objT4 == jy1Var) {
                    objT4 = new gt5() { // from class: uo2
                        /* JADX WARN: Code duplicated, block: B:100:0x02f4  */
                        /* JADX WARN: Code duplicated, block: B:101:0x030f  */
                        /* JADX WARN: Code duplicated, block: B:117:0x016f A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:41:0x0149  */
                        /* JADX WARN: Code duplicated, block: B:43:0x0151  */
                        /* JADX WARN: Code duplicated, block: B:44:0x0156  */
                        /* JADX WARN: Code duplicated, block: B:46:0x015c  */
                        /* JADX WARN: Code duplicated, block: B:48:0x0162  */
                        /* JADX WARN: Code duplicated, block: B:49:0x016b  */
                        /* JADX WARN: Code duplicated, block: B:54:0x0182 A[LOOP:4: B:52:0x017c->B:54:0x0182, LOOP_END] */
                        /* JADX WARN: Code duplicated, block: B:57:0x01ae A[LOOP:5: B:56:0x01ac->B:57:0x01ae, LOOP_END] */
                        /* JADX WARN: Code duplicated, block: B:61:0x01c8 A[LOOP:6: B:59:0x01c2->B:61:0x01c8, LOOP_END] */
                        /* JADX WARN: Code duplicated, block: B:65:0x01f5  */
                        /* JADX WARN: Code duplicated, block: B:93:0x02e3 A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:94:0x02e5  */
                        /* JADX WARN: Code duplicated, block: B:95:0x02e8  */
                        /* JADX WARN: Code duplicated, block: B:97:0x02ed  */
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            int iMin;
                            int length2;
                            woi woiVar;
                            boolean z14;
                            ArrayList arrayList;
                            Iterator it;
                            int length3;
                            int length4;
                            int size;
                            int length5;
                            int i15;
                            Iterator it2;
                            int length6;
                            byte b3 = b2;
                            woi woiVar2 = woi.a;
                            gt5 gt5Var2 = gt5Var;
                            je0 je0Var3 = je0Var2;
                            e4a e4aVar2 = e4aVar;
                            boolean z15 = false;
                            switch (b3) {
                                case 0:
                                    r17 r17Var = (r17) obj;
                                    r17Var.getClass();
                                    c4h c4hVar2 = (c4h) e4aVar2.getValue();
                                    c4hVar2.getClass();
                                    so2 so2VarY = hz1.Y(c4hVar2);
                                    z1d z1dVar = xo2.a;
                                    int i16 = so2VarY.c;
                                    String str3 = so2VarY.a;
                                    int i17 = so2VarY.b;
                                    String str4 = r17Var.q;
                                    if (r17Var == r17.w) {
                                        k3b k3bVarA = xo2.a(so2VarY, i17);
                                        k3b k3bVarA2 = xo2.a(so2VarY, i16);
                                        if (k3bVarA != null) {
                                            if (k3bVarA.equals(k3bVarA2)) {
                                                int iIntValue = ((Number) k3bVarA.q).intValue();
                                                int iIntValue2 = ((Number) k3bVarA.t).intValue();
                                                so2VarY = new so2(Math.max(iIntValue, i17 - 9), Math.max(iIntValue, i16 - 9), xcg.g1(iIntValue, iIntValue + 9, xcg.g1(iIntValue2, iIntValue2 + 10, str3).toString()).toString());
                                            }
                                        } else if (k3bVarA2 == null) {
                                            so2VarY = xo2.b(so2VarY, "[spoiler]", "[/spoiler]", xo2.a.g(str3.substring(i17, i16), ""));
                                        }
                                    } else {
                                        String strSubstring = str3.substring(0, i17);
                                        int length7 = strSubstring.length();
                                        while (true) {
                                            length7--;
                                            if (-1 < length7) {
                                                if (strSubstring.charAt(length7) != '*') {
                                                    strSubstring = strSubstring.substring(length7 + 1);
                                                }
                                            }
                                        }
                                        int length8 = strSubstring.length();
                                        String strSubstring2 = str3.substring(i16);
                                        int length9 = strSubstring2.length();
                                        for (int i18 = 0; i18 < length9; i18++) {
                                            if (strSubstring2.charAt(i18) != '*') {
                                                strSubstring2 = strSubstring2.substring(0, i18);
                                                iMin = Math.min(length8, strSubstring2.length());
                                                if (r17Var == r17.u) {
                                                    if (iMin >= 2) {
                                                        z15 = true;
                                                    }
                                                } else if (iMin % 2 == 1) {
                                                    z15 = true;
                                                }
                                                length2 = str4.length();
                                                if (z15) {
                                                    int i19 = i17 - length2;
                                                    so2VarY = new so2(i19, i16 - length2, xcg.g1(i19, i17, xcg.g1(i16, i16 + length2, str3).toString()).toString());
                                                } else {
                                                    so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i17, i16));
                                                }
                                            }
                                        }
                                        iMin = Math.min(length8, strSubstring2.length());
                                        if (r17Var == r17.u) {
                                            if (iMin >= 2) {
                                                z15 = true;
                                            }
                                        } else if (iMin % 2 == 1) {
                                            z15 = true;
                                        }
                                        length2 = str4.length();
                                        if (z15) {
                                            int i110 = i17 - length2;
                                            so2VarY = new so2(i110, i16 - length2, xcg.g1(i110, i17, xcg.g1(i16, i16 + length2, str3).toString()).toString());
                                        } else {
                                            so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i17, i16));
                                        }
                                    }
                                    ez1.b(je0Var3, gt5Var2, e4aVar2, hz1.Q0(so2VarY));
                                    return woiVar2;
                                case 1:
                                    bv7 bv7Var = (bv7) obj;
                                    bv7Var.getClass();
                                    c4h c4hVar3 = (c4h) e4aVar2.getValue();
                                    c4hVar3.getClass();
                                    so2 so2VarY2 = hz1.Y(c4hVar3);
                                    z1d z1dVar2 = xo2.a;
                                    String str5 = so2VarY2.a;
                                    String str6 = bv7Var.q;
                                    int i20 = so2VarY2.b;
                                    int iZ0 = xcg.Z0(str5, '\n', i20 - 1, 4) + 1;
                                    int i21 = so2VarY2.c;
                                    int iT0 = xcg.T0(str5, '\n', i21, 4);
                                    if (iT0 < 0) {
                                        iT0 = str5.length();
                                    }
                                    List<String> listL1 = xcg.l1(str5.substring(iZ0, iT0), new char[]{'\n'}, 6);
                                    for (bv7 bv7Var2 : bv7.w) {
                                        if (bv7Var2 != bv7Var) {
                                            String str7 = bv7Var2.q;
                                            ArrayList arrayList2 = new ArrayList();
                                            for (Object obj2 : listL1) {
                                                if (((String) obj2).length() > 0) {
                                                    arrayList2.add(obj2);
                                                }
                                            }
                                            if (!arrayList2.isEmpty()) {
                                                if (!arrayList2.isEmpty()) {
                                                    int size2 = arrayList2.size();
                                                    int i22 = 0;
                                                    while (true) {
                                                        if (i22 < size2) {
                                                            Object obj3 = arrayList2.get(i22);
                                                            i22++;
                                                            woiVar = woiVar2;
                                                            if (edg.E0((String) obj3, str6, false)) {
                                                                woiVar2 = woiVar;
                                                            }
                                                        }
                                                    }
                                                }
                                                woiVar = woiVar2;
                                                z14 = true;
                                                arrayList = new ArrayList(rl2.t0(listL1, 10));
                                                for (String strConcat : listL1) {
                                                    if (z14) {
                                                        strConcat = xcg.f1(strConcat, str6);
                                                    } else if (edg.E0(strConcat, str6, false)) {
                                                        if (edg.E0(strConcat, str7, false)) {
                                                            strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                        } else {
                                                            strConcat = str6.concat(strConcat);
                                                        }
                                                    }
                                                    arrayList.add(strConcat);
                                                }
                                                it = ql2.H0(arrayList).iterator();
                                                length3 = 0;
                                                while (it.hasNext()) {
                                                    length3 += ((String) it.next()).length() + 1;
                                                }
                                                int i23 = length3 + iZ0;
                                                length4 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                                size = arrayList.size();
                                                length5 = 0;
                                                i15 = 0;
                                                while (i15 < size) {
                                                    Object obj4 = arrayList.get(i15);
                                                    i15++;
                                                    length5 = ((String) obj4).length() + length5;
                                                }
                                                it2 = listL1.iterator();
                                                length6 = 0;
                                                while (it2.hasNext()) {
                                                    length6 += ((String) it2.next()).length();
                                                }
                                                int i24 = length5 - length6;
                                                String strP = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                                if (i20 != i21 || i20 > iZ0) {
                                                    iZ0 = Math.max(iZ0, i20 + length4);
                                                }
                                                ez1.b(je0Var3, gt5Var2, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i23, i21 + i24)), strP));
                                                return woiVar;
                                            }
                                            woiVar = woiVar2;
                                            z14 = false;
                                            arrayList = new ArrayList(rl2.t0(listL1, 10));
                                            while (r13.hasNext()) {
                                                if (z14) {
                                                    strConcat = xcg.f1(strConcat, str6);
                                                } else if (edg.E0(strConcat, str6, false)) {
                                                    if (edg.E0(strConcat, str7, false)) {
                                                        strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                    } else {
                                                        strConcat = str6.concat(strConcat);
                                                    }
                                                }
                                                arrayList.add(strConcat);
                                            }
                                            it = ql2.H0(arrayList).iterator();
                                            length3 = 0;
                                            while (it.hasNext()) {
                                                length3 += ((String) it.next()).length() + 1;
                                            }
                                            int i25 = length3 + iZ0;
                                            length4 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                            size = arrayList.size();
                                            length5 = 0;
                                            i15 = 0;
                                            while (i15 < size) {
                                                Object obj5 = arrayList.get(i15);
                                                i15++;
                                                length5 = ((String) obj5).length() + length5;
                                            }
                                            it2 = listL1.iterator();
                                            length6 = 0;
                                            while (it2.hasNext()) {
                                                length6 += ((String) it2.next()).length();
                                            }
                                            int i26 = length5 - length6;
                                            String strP2 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                            if (i20 != i21) {
                                                iZ0 = Math.max(iZ0, i20 + length4);
                                            } else {
                                                iZ0 = Math.max(iZ0, i20 + length4);
                                            }
                                            ez1.b(je0Var3, gt5Var2, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i25, i21 + i26)), strP2));
                                            return woiVar;
                                        }
                                    }
                                    vbd.m("Collection contains no element matching the predicate.");
                                    return null;
                                default:
                                    zl6 zl6Var = (zl6) obj;
                                    zl6Var.getClass();
                                    c4h c4hVar4 = (c4h) e4aVar2.getValue();
                                    c4hVar4.getClass();
                                    so2 so2VarY3 = hz1.Y(c4hVar4);
                                    z1d z1dVar3 = xo2.a;
                                    String str8 = zl6Var.q;
                                    String strP3 = lra.p("<", str8, ">");
                                    String strP4 = lra.p("</", str8, ">");
                                    String str9 = so2VarY3.a;
                                    int i27 = so2VarY3.b;
                                    String strSubstring3 = str9.substring(0, i27);
                                    int i28 = so2VarY3.c;
                                    String strSubstring4 = str9.substring(i27, i28);
                                    String strSubstring5 = str9.substring(i28);
                                    ez1.b(je0Var3, gt5Var2, e4aVar2, hz1.Q0((edg.w0(strSubstring3, strP3, false) && edg.E0(strSubstring5, strP4, false)) ? new so2(i27 - strP3.length(), i28 - strP3.length(), lra.p(xcg.h1(strSubstring3, strP3), strSubstring4, xcg.f1(strSubstring5, strP4))) : new so2(strP3.length() + i27, strP3.length() + i28, bjb.q(strSubstring3, strP3, strSubstring4, strP4, strSubstring5))));
                                    return woiVar2;
                            }
                        }
                    };
                    uu5Var2.t0(objT4);
                }
                gt5 gt5Var2 = (gt5) objT4;
                boolean zI4 = uu5Var2.i(je0Var2);
                if (i9 == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = zI4 | z9;
                objT5 = uu5Var2.T();
                if (z10 || objT5 == jy1Var) {
                    final byte b3 = 1;
                    objT5 = new gt5() { // from class: uo2
                        /* JADX WARN: Code duplicated, block: B:100:0x02f4  */
                        /* JADX WARN: Code duplicated, block: B:101:0x030f  */
                        /* JADX WARN: Code duplicated, block: B:117:0x016f A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:41:0x0149  */
                        /* JADX WARN: Code duplicated, block: B:43:0x0151  */
                        /* JADX WARN: Code duplicated, block: B:44:0x0156  */
                        /* JADX WARN: Code duplicated, block: B:46:0x015c  */
                        /* JADX WARN: Code duplicated, block: B:48:0x0162  */
                        /* JADX WARN: Code duplicated, block: B:49:0x016b  */
                        /* JADX WARN: Code duplicated, block: B:54:0x0182 A[LOOP:4: B:52:0x017c->B:54:0x0182, LOOP_END] */
                        /* JADX WARN: Code duplicated, block: B:57:0x01ae A[LOOP:5: B:56:0x01ac->B:57:0x01ae, LOOP_END] */
                        /* JADX WARN: Code duplicated, block: B:61:0x01c8 A[LOOP:6: B:59:0x01c2->B:61:0x01c8, LOOP_END] */
                        /* JADX WARN: Code duplicated, block: B:65:0x01f5  */
                        /* JADX WARN: Code duplicated, block: B:93:0x02e3 A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:94:0x02e5  */
                        /* JADX WARN: Code duplicated, block: B:95:0x02e8  */
                        /* JADX WARN: Code duplicated, block: B:97:0x02ed  */
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            int iMin;
                            int length2;
                            woi woiVar;
                            boolean z14;
                            ArrayList arrayList;
                            Iterator it;
                            int length3;
                            int length4;
                            int size;
                            int length5;
                            int i15;
                            Iterator it2;
                            int length6;
                            byte b4 = b3;
                            woi woiVar2 = woi.a;
                            gt5 gt5Var3 = gt5Var;
                            je0 je0Var3 = je0Var2;
                            e4a e4aVar2 = e4aVar;
                            boolean z15 = false;
                            switch (b4) {
                                case 0:
                                    r17 r17Var = (r17) obj;
                                    r17Var.getClass();
                                    c4h c4hVar2 = (c4h) e4aVar2.getValue();
                                    c4hVar2.getClass();
                                    so2 so2VarY = hz1.Y(c4hVar2);
                                    z1d z1dVar = xo2.a;
                                    int i16 = so2VarY.c;
                                    String str3 = so2VarY.a;
                                    int i17 = so2VarY.b;
                                    String str4 = r17Var.q;
                                    if (r17Var == r17.w) {
                                        k3b k3bVarA = xo2.a(so2VarY, i17);
                                        k3b k3bVarA2 = xo2.a(so2VarY, i16);
                                        if (k3bVarA != null) {
                                            if (k3bVarA.equals(k3bVarA2)) {
                                                int iIntValue = ((Number) k3bVarA.q).intValue();
                                                int iIntValue2 = ((Number) k3bVarA.t).intValue();
                                                so2VarY = new so2(Math.max(iIntValue, i17 - 9), Math.max(iIntValue, i16 - 9), xcg.g1(iIntValue, iIntValue + 9, xcg.g1(iIntValue2, iIntValue2 + 10, str3).toString()).toString());
                                            }
                                        } else if (k3bVarA2 == null) {
                                            so2VarY = xo2.b(so2VarY, "[spoiler]", "[/spoiler]", xo2.a.g(str3.substring(i17, i16), ""));
                                        }
                                    } else {
                                        String strSubstring = str3.substring(0, i17);
                                        int length7 = strSubstring.length();
                                        while (true) {
                                            length7--;
                                            if (-1 < length7) {
                                                if (strSubstring.charAt(length7) != '*') {
                                                    strSubstring = strSubstring.substring(length7 + 1);
                                                }
                                            }
                                        }
                                        int length8 = strSubstring.length();
                                        String strSubstring2 = str3.substring(i16);
                                        int length9 = strSubstring2.length();
                                        for (int i18 = 0; i18 < length9; i18++) {
                                            if (strSubstring2.charAt(i18) != '*') {
                                                strSubstring2 = strSubstring2.substring(0, i18);
                                                iMin = Math.min(length8, strSubstring2.length());
                                                if (r17Var == r17.u) {
                                                    if (iMin >= 2) {
                                                        z15 = true;
                                                    }
                                                } else if (iMin % 2 == 1) {
                                                    z15 = true;
                                                }
                                                length2 = str4.length();
                                                if (z15) {
                                                    int i110 = i17 - length2;
                                                    so2VarY = new so2(i110, i16 - length2, xcg.g1(i110, i17, xcg.g1(i16, i16 + length2, str3).toString()).toString());
                                                } else {
                                                    so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i17, i16));
                                                }
                                            }
                                        }
                                        iMin = Math.min(length8, strSubstring2.length());
                                        if (r17Var == r17.u) {
                                            if (iMin >= 2) {
                                                z15 = true;
                                            }
                                        } else if (iMin % 2 == 1) {
                                            z15 = true;
                                        }
                                        length2 = str4.length();
                                        if (z15) {
                                            int i111 = i17 - length2;
                                            so2VarY = new so2(i111, i16 - length2, xcg.g1(i111, i17, xcg.g1(i16, i16 + length2, str3).toString()).toString());
                                        } else {
                                            so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i17, i16));
                                        }
                                    }
                                    ez1.b(je0Var3, gt5Var3, e4aVar2, hz1.Q0(so2VarY));
                                    return woiVar2;
                                case 1:
                                    bv7 bv7Var = (bv7) obj;
                                    bv7Var.getClass();
                                    c4h c4hVar3 = (c4h) e4aVar2.getValue();
                                    c4hVar3.getClass();
                                    so2 so2VarY2 = hz1.Y(c4hVar3);
                                    z1d z1dVar2 = xo2.a;
                                    String str5 = so2VarY2.a;
                                    String str6 = bv7Var.q;
                                    int i20 = so2VarY2.b;
                                    int iZ0 = xcg.Z0(str5, '\n', i20 - 1, 4) + 1;
                                    int i21 = so2VarY2.c;
                                    int iT0 = xcg.T0(str5, '\n', i21, 4);
                                    if (iT0 < 0) {
                                        iT0 = str5.length();
                                    }
                                    List<String> listL1 = xcg.l1(str5.substring(iZ0, iT0), new char[]{'\n'}, 6);
                                    for (bv7 bv7Var2 : bv7.w) {
                                        if (bv7Var2 != bv7Var) {
                                            String str7 = bv7Var2.q;
                                            ArrayList arrayList2 = new ArrayList();
                                            for (Object obj2 : listL1) {
                                                if (((String) obj2).length() > 0) {
                                                    arrayList2.add(obj2);
                                                }
                                            }
                                            if (!arrayList2.isEmpty()) {
                                                if (!arrayList2.isEmpty()) {
                                                    int size2 = arrayList2.size();
                                                    int i22 = 0;
                                                    while (true) {
                                                        if (i22 < size2) {
                                                            Object obj3 = arrayList2.get(i22);
                                                            i22++;
                                                            woiVar = woiVar2;
                                                            if (edg.E0((String) obj3, str6, false)) {
                                                                woiVar2 = woiVar;
                                                            }
                                                        }
                                                    }
                                                }
                                                woiVar = woiVar2;
                                                z14 = true;
                                                arrayList = new ArrayList(rl2.t0(listL1, 10));
                                                for (String strConcat : listL1) {
                                                    if (z14) {
                                                        strConcat = xcg.f1(strConcat, str6);
                                                    } else if (edg.E0(strConcat, str6, false)) {
                                                        if (edg.E0(strConcat, str7, false)) {
                                                            strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                        } else {
                                                            strConcat = str6.concat(strConcat);
                                                        }
                                                    }
                                                    arrayList.add(strConcat);
                                                }
                                                it = ql2.H0(arrayList).iterator();
                                                length3 = 0;
                                                while (it.hasNext()) {
                                                    length3 += ((String) it.next()).length() + 1;
                                                }
                                                int i25 = length3 + iZ0;
                                                length4 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                                size = arrayList.size();
                                                length5 = 0;
                                                i15 = 0;
                                                while (i15 < size) {
                                                    Object obj5 = arrayList.get(i15);
                                                    i15++;
                                                    length5 = ((String) obj5).length() + length5;
                                                }
                                                it2 = listL1.iterator();
                                                length6 = 0;
                                                while (it2.hasNext()) {
                                                    length6 += ((String) it2.next()).length();
                                                }
                                                int i26 = length5 - length6;
                                                String strP2 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                                if (i20 != i21 || i20 > iZ0) {
                                                    iZ0 = Math.max(iZ0, i20 + length4);
                                                }
                                                ez1.b(je0Var3, gt5Var3, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i25, i21 + i26)), strP2));
                                                return woiVar;
                                            }
                                            woiVar = woiVar2;
                                            z14 = false;
                                            arrayList = new ArrayList(rl2.t0(listL1, 10));
                                            while (r13.hasNext()) {
                                                if (z14) {
                                                    strConcat = xcg.f1(strConcat, str6);
                                                } else if (edg.E0(strConcat, str6, false)) {
                                                    if (edg.E0(strConcat, str7, false)) {
                                                        strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                    } else {
                                                        strConcat = str6.concat(strConcat);
                                                    }
                                                }
                                                arrayList.add(strConcat);
                                            }
                                            it = ql2.H0(arrayList).iterator();
                                            length3 = 0;
                                            while (it.hasNext()) {
                                                length3 += ((String) it.next()).length() + 1;
                                            }
                                            int i27 = length3 + iZ0;
                                            length4 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                            size = arrayList.size();
                                            length5 = 0;
                                            i15 = 0;
                                            while (i15 < size) {
                                                Object obj6 = arrayList.get(i15);
                                                i15++;
                                                length5 = ((String) obj6).length() + length5;
                                            }
                                            it2 = listL1.iterator();
                                            length6 = 0;
                                            while (it2.hasNext()) {
                                                length6 += ((String) it2.next()).length();
                                            }
                                            int i28 = length5 - length6;
                                            String strP3 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                            if (i20 != i21) {
                                                iZ0 = Math.max(iZ0, i20 + length4);
                                            } else {
                                                iZ0 = Math.max(iZ0, i20 + length4);
                                            }
                                            ez1.b(je0Var3, gt5Var3, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i27, i21 + i28)), strP3));
                                            return woiVar;
                                        }
                                    }
                                    vbd.m("Collection contains no element matching the predicate.");
                                    return null;
                                default:
                                    zl6 zl6Var = (zl6) obj;
                                    zl6Var.getClass();
                                    c4h c4hVar4 = (c4h) e4aVar2.getValue();
                                    c4hVar4.getClass();
                                    so2 so2VarY3 = hz1.Y(c4hVar4);
                                    z1d z1dVar3 = xo2.a;
                                    String str8 = zl6Var.q;
                                    String strP4 = lra.p("<", str8, ">");
                                    String strP5 = lra.p("</", str8, ">");
                                    String str9 = so2VarY3.a;
                                    int i29 = so2VarY3.b;
                                    String strSubstring3 = str9.substring(0, i29);
                                    int i210 = so2VarY3.c;
                                    String strSubstring4 = str9.substring(i29, i210);
                                    String strSubstring5 = str9.substring(i210);
                                    ez1.b(je0Var3, gt5Var3, e4aVar2, hz1.Q0((edg.w0(strSubstring3, strP4, false) && edg.E0(strSubstring5, strP5, false)) ? new so2(i29 - strP4.length(), i210 - strP4.length(), lra.p(xcg.h1(strSubstring3, strP4), strSubstring4, xcg.f1(strSubstring5, strP5))) : new so2(strP4.length() + i29, strP4.length() + i210, bjb.q(strSubstring3, strP4, strSubstring4, strP5, strSubstring5))));
                                    return woiVar2;
                            }
                        }
                    };
                    uu5Var2.t0(objT5);
                }
                gt5 gt5Var3 = (gt5) objT5;
                boolean zI5 = uu5Var2.i(je0Var2);
                if (i9 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zI5 | z11;
                objT6 = uu5Var2.T();
                if (z12 || objT6 == jy1Var) {
                    final byte b4 = 2;
                    objT6 = new gt5() { // from class: uo2
                        /* JADX WARN: Code duplicated, block: B:100:0x02f4  */
                        /* JADX WARN: Code duplicated, block: B:101:0x030f  */
                        /* JADX WARN: Code duplicated, block: B:117:0x016f A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:41:0x0149  */
                        /* JADX WARN: Code duplicated, block: B:43:0x0151  */
                        /* JADX WARN: Code duplicated, block: B:44:0x0156  */
                        /* JADX WARN: Code duplicated, block: B:46:0x015c  */
                        /* JADX WARN: Code duplicated, block: B:48:0x0162  */
                        /* JADX WARN: Code duplicated, block: B:49:0x016b  */
                        /* JADX WARN: Code duplicated, block: B:54:0x0182 A[LOOP:4: B:52:0x017c->B:54:0x0182, LOOP_END] */
                        /* JADX WARN: Code duplicated, block: B:57:0x01ae A[LOOP:5: B:56:0x01ac->B:57:0x01ae, LOOP_END] */
                        /* JADX WARN: Code duplicated, block: B:61:0x01c8 A[LOOP:6: B:59:0x01c2->B:61:0x01c8, LOOP_END] */
                        /* JADX WARN: Code duplicated, block: B:65:0x01f5  */
                        /* JADX WARN: Code duplicated, block: B:93:0x02e3 A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:94:0x02e5  */
                        /* JADX WARN: Code duplicated, block: B:95:0x02e8  */
                        /* JADX WARN: Code duplicated, block: B:97:0x02ed  */
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            int iMin;
                            int length2;
                            woi woiVar;
                            boolean z14;
                            ArrayList arrayList;
                            Iterator it;
                            int length3;
                            int length4;
                            int size;
                            int length5;
                            int i15;
                            Iterator it2;
                            int length6;
                            byte b5 = b4;
                            woi woiVar2 = woi.a;
                            gt5 gt5Var4 = gt5Var;
                            je0 je0Var3 = je0Var2;
                            e4a e4aVar2 = e4aVar;
                            boolean z15 = false;
                            switch (b5) {
                                case 0:
                                    r17 r17Var = (r17) obj;
                                    r17Var.getClass();
                                    c4h c4hVar2 = (c4h) e4aVar2.getValue();
                                    c4hVar2.getClass();
                                    so2 so2VarY = hz1.Y(c4hVar2);
                                    z1d z1dVar = xo2.a;
                                    int i16 = so2VarY.c;
                                    String str3 = so2VarY.a;
                                    int i17 = so2VarY.b;
                                    String str4 = r17Var.q;
                                    if (r17Var == r17.w) {
                                        k3b k3bVarA = xo2.a(so2VarY, i17);
                                        k3b k3bVarA2 = xo2.a(so2VarY, i16);
                                        if (k3bVarA != null) {
                                            if (k3bVarA.equals(k3bVarA2)) {
                                                int iIntValue = ((Number) k3bVarA.q).intValue();
                                                int iIntValue2 = ((Number) k3bVarA.t).intValue();
                                                so2VarY = new so2(Math.max(iIntValue, i17 - 9), Math.max(iIntValue, i16 - 9), xcg.g1(iIntValue, iIntValue + 9, xcg.g1(iIntValue2, iIntValue2 + 10, str3).toString()).toString());
                                            }
                                        } else if (k3bVarA2 == null) {
                                            so2VarY = xo2.b(so2VarY, "[spoiler]", "[/spoiler]", xo2.a.g(str3.substring(i17, i16), ""));
                                        }
                                    } else {
                                        String strSubstring = str3.substring(0, i17);
                                        int length7 = strSubstring.length();
                                        while (true) {
                                            length7--;
                                            if (-1 < length7) {
                                                if (strSubstring.charAt(length7) != '*') {
                                                    strSubstring = strSubstring.substring(length7 + 1);
                                                }
                                            }
                                        }
                                        int length8 = strSubstring.length();
                                        String strSubstring2 = str3.substring(i16);
                                        int length9 = strSubstring2.length();
                                        for (int i18 = 0; i18 < length9; i18++) {
                                            if (strSubstring2.charAt(i18) != '*') {
                                                strSubstring2 = strSubstring2.substring(0, i18);
                                                iMin = Math.min(length8, strSubstring2.length());
                                                if (r17Var == r17.u) {
                                                    if (iMin >= 2) {
                                                        z15 = true;
                                                    }
                                                } else if (iMin % 2 == 1) {
                                                    z15 = true;
                                                }
                                                length2 = str4.length();
                                                if (z15) {
                                                    int i111 = i17 - length2;
                                                    so2VarY = new so2(i111, i16 - length2, xcg.g1(i111, i17, xcg.g1(i16, i16 + length2, str3).toString()).toString());
                                                } else {
                                                    so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i17, i16));
                                                }
                                            }
                                        }
                                        iMin = Math.min(length8, strSubstring2.length());
                                        if (r17Var == r17.u) {
                                            if (iMin >= 2) {
                                                z15 = true;
                                            }
                                        } else if (iMin % 2 == 1) {
                                            z15 = true;
                                        }
                                        length2 = str4.length();
                                        if (z15) {
                                            int i112 = i17 - length2;
                                            so2VarY = new so2(i112, i16 - length2, xcg.g1(i112, i17, xcg.g1(i16, i16 + length2, str3).toString()).toString());
                                        } else {
                                            so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i17, i16));
                                        }
                                    }
                                    ez1.b(je0Var3, gt5Var4, e4aVar2, hz1.Q0(so2VarY));
                                    return woiVar2;
                                case 1:
                                    bv7 bv7Var = (bv7) obj;
                                    bv7Var.getClass();
                                    c4h c4hVar3 = (c4h) e4aVar2.getValue();
                                    c4hVar3.getClass();
                                    so2 so2VarY2 = hz1.Y(c4hVar3);
                                    z1d z1dVar2 = xo2.a;
                                    String str5 = so2VarY2.a;
                                    String str6 = bv7Var.q;
                                    int i20 = so2VarY2.b;
                                    int iZ0 = xcg.Z0(str5, '\n', i20 - 1, 4) + 1;
                                    int i21 = so2VarY2.c;
                                    int iT0 = xcg.T0(str5, '\n', i21, 4);
                                    if (iT0 < 0) {
                                        iT0 = str5.length();
                                    }
                                    List<String> listL1 = xcg.l1(str5.substring(iZ0, iT0), new char[]{'\n'}, 6);
                                    for (bv7 bv7Var2 : bv7.w) {
                                        if (bv7Var2 != bv7Var) {
                                            String str7 = bv7Var2.q;
                                            ArrayList arrayList2 = new ArrayList();
                                            for (Object obj2 : listL1) {
                                                if (((String) obj2).length() > 0) {
                                                    arrayList2.add(obj2);
                                                }
                                            }
                                            if (!arrayList2.isEmpty()) {
                                                if (!arrayList2.isEmpty()) {
                                                    int size2 = arrayList2.size();
                                                    int i22 = 0;
                                                    while (true) {
                                                        if (i22 < size2) {
                                                            Object obj3 = arrayList2.get(i22);
                                                            i22++;
                                                            woiVar = woiVar2;
                                                            if (edg.E0((String) obj3, str6, false)) {
                                                                woiVar2 = woiVar;
                                                            }
                                                        }
                                                    }
                                                }
                                                woiVar = woiVar2;
                                                z14 = true;
                                                arrayList = new ArrayList(rl2.t0(listL1, 10));
                                                for (String strConcat : listL1) {
                                                    if (z14) {
                                                        strConcat = xcg.f1(strConcat, str6);
                                                    } else if (edg.E0(strConcat, str6, false)) {
                                                        if (edg.E0(strConcat, str7, false)) {
                                                            strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                        } else {
                                                            strConcat = str6.concat(strConcat);
                                                        }
                                                    }
                                                    arrayList.add(strConcat);
                                                }
                                                it = ql2.H0(arrayList).iterator();
                                                length3 = 0;
                                                while (it.hasNext()) {
                                                    length3 += ((String) it.next()).length() + 1;
                                                }
                                                int i27 = length3 + iZ0;
                                                length4 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                                size = arrayList.size();
                                                length5 = 0;
                                                i15 = 0;
                                                while (i15 < size) {
                                                    Object obj6 = arrayList.get(i15);
                                                    i15++;
                                                    length5 = ((String) obj6).length() + length5;
                                                }
                                                it2 = listL1.iterator();
                                                length6 = 0;
                                                while (it2.hasNext()) {
                                                    length6 += ((String) it2.next()).length();
                                                }
                                                int i28 = length5 - length6;
                                                String strP3 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                                if (i20 != i21 || i20 > iZ0) {
                                                    iZ0 = Math.max(iZ0, i20 + length4);
                                                }
                                                ez1.b(je0Var3, gt5Var4, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i27, i21 + i28)), strP3));
                                                return woiVar;
                                            }
                                            woiVar = woiVar2;
                                            z14 = false;
                                            arrayList = new ArrayList(rl2.t0(listL1, 10));
                                            while (r13.hasNext()) {
                                                if (z14) {
                                                    strConcat = xcg.f1(strConcat, str6);
                                                } else if (edg.E0(strConcat, str6, false)) {
                                                    if (edg.E0(strConcat, str7, false)) {
                                                        strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                    } else {
                                                        strConcat = str6.concat(strConcat);
                                                    }
                                                }
                                                arrayList.add(strConcat);
                                            }
                                            it = ql2.H0(arrayList).iterator();
                                            length3 = 0;
                                            while (it.hasNext()) {
                                                length3 += ((String) it.next()).length() + 1;
                                            }
                                            int i29 = length3 + iZ0;
                                            length4 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                            size = arrayList.size();
                                            length5 = 0;
                                            i15 = 0;
                                            while (i15 < size) {
                                                Object obj7 = arrayList.get(i15);
                                                i15++;
                                                length5 = ((String) obj7).length() + length5;
                                            }
                                            it2 = listL1.iterator();
                                            length6 = 0;
                                            while (it2.hasNext()) {
                                                length6 += ((String) it2.next()).length();
                                            }
                                            int i210 = length5 - length6;
                                            String strP4 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                            if (i20 != i21) {
                                                iZ0 = Math.max(iZ0, i20 + length4);
                                            } else {
                                                iZ0 = Math.max(iZ0, i20 + length4);
                                            }
                                            ez1.b(je0Var3, gt5Var4, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i29, i21 + i210)), strP4));
                                            return woiVar;
                                        }
                                    }
                                    vbd.m("Collection contains no element matching the predicate.");
                                    return null;
                                default:
                                    zl6 zl6Var = (zl6) obj;
                                    zl6Var.getClass();
                                    c4h c4hVar4 = (c4h) e4aVar2.getValue();
                                    c4hVar4.getClass();
                                    so2 so2VarY3 = hz1.Y(c4hVar4);
                                    z1d z1dVar3 = xo2.a;
                                    String str8 = zl6Var.q;
                                    String strP5 = lra.p("<", str8, ">");
                                    String strP6 = lra.p("</", str8, ">");
                                    String str9 = so2VarY3.a;
                                    int i211 = so2VarY3.b;
                                    String strSubstring3 = str9.substring(0, i211);
                                    int i212 = so2VarY3.c;
                                    String strSubstring4 = str9.substring(i211, i212);
                                    String strSubstring5 = str9.substring(i212);
                                    ez1.b(je0Var3, gt5Var4, e4aVar2, hz1.Q0((edg.w0(strSubstring3, strP5, false) && edg.E0(strSubstring5, strP6, false)) ? new so2(i211 - strP5.length(), i212 - strP5.length(), lra.p(xcg.h1(strSubstring3, strP5), strSubstring4, xcg.f1(strSubstring5, strP6))) : new so2(strP5.length() + i211, strP5.length() + i212, bjb.q(strSubstring3, strP5, strSubstring4, strP6, strSubstring5))));
                                    return woiVar2;
                            }
                        }
                    };
                    uu5Var2.t0(objT6);
                }
                cz2Var2 = cz2Var4;
                f(z, z13, gt5Var2, gt5Var3, (gt5) objT6, cz2Var2, leg.J0(pr9Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), uu5Var2, ((i8 >> 6) & 14) | 1572864 | ((i8 >> 3) & 458752));
                uu5Var2.r(true);
                s0hVar2 = s0hVar4;
                sr9Var3 = sr9Var6;
            } else {
                uu5Var2.b0();
                sr9Var3 = sr9Var;
                s0hVar2 = s0hVarK;
            }
            cz2Var3 = cz2Var2;
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new vo2(str, gt5Var, z, sr9Var3, sr9Var2, s0hVar2, cz2Var3, i, i2);
            }
        }
        s0hVarK = s0hVar;
        i3 = i10 | i12;
        i4 = i2 & 64;
        if (i4 != 0) {
            i6 = i3 | 1572864;
            cz2Var2 = cz2Var;
        } else {
            cz2Var2 = cz2Var;
            if (uu5Var2.i(cz2Var2)) {
                i5 = 1048576;
            } else {
                i5 = 524288;
            }
            i6 = i3 | i5;
        }
        if ((599187 & i6) != 599186) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (uu5Var2.Y(i6 & 1, z2)) {
            uu5Var2.d0();
            i7 = i & 1;
            pr9Var = pr9.q;
            if (i7 != 0) {
                if (i11 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var;
                }
                if ((i2 & 32) != 0) {
                    s0hVarK = g.k(6, uu5Var2);
                    i6 &= -458753;
                }
                i8 = i6;
                if (i4 != 0) {
                    sr9Var5 = sr9Var4;
                    s0hVar3 = s0hVarK;
                    cz2Var4 = null;
                } else {
                    s0hVar3 = s0hVarK;
                    cz2Var4 = cz2Var2;
                    sr9Var5 = sr9Var4;
                }
            } else {
                if (i11 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var;
                }
                if ((i2 & 32) != 0) {
                    s0hVarK = g.k(6, uu5Var2);
                    i6 &= -458753;
                }
                i8 = i6;
                if (i4 != 0) {
                    sr9Var5 = sr9Var4;
                    s0hVar3 = s0hVarK;
                    cz2Var4 = null;
                } else {
                    s0hVar3 = s0hVarK;
                    cz2Var4 = cz2Var2;
                    sr9Var5 = sr9Var4;
                }
            }
            uu5Var2.s();
            if (uu5Var2.k(op2.a) == mp2.t) {
                z3 = true;
            } else {
                z3 = false;
            }
            objT = uu5Var2.T();
            jy1Var = a13.a;
            if (objT == jy1Var) {
                int length2 = str2.length();
                objT = tl8.B(new c4h(4, ual.c(length2, length2), str2));
                uu5Var2.t0(objT);
            }
            e4aVar = (e4a) objT;
            objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = new je0();
                uu5Var2.t0(objT2);
            }
            je0Var = (je0) objT2;
            boolean zI6 = uu5Var2.i(je0Var);
            if ((i8 & 14) == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = zI6 | z4;
            Object objT8 = uu5Var2.T();
            if (z5) {
                iw1Var = new iw1(je0Var, str, e4aVar, null, (byte) 2);
                je0Var2 = je0Var;
                str2 = str;
                uu5Var2.t0(iw1Var);
            } else {
                iw1Var = new iw1(je0Var, str, e4aVar, null, (byte) 2);
                je0Var2 = je0Var;
                str2 = str;
                uu5Var2.t0(iw1Var);
            }
            jn4.h((ut5) iw1Var, uu5Var2, str2);
            int i15 = i8 >> 9;
            bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9Var5);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, bo2VarA2);
            tl8.P(akd.x, uu5Var2, scbVarM2);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF1);
            c4h c4hVar2 = (c4h) e4aVar.getValue();
            sr9 sr9VarF2 = ttf.f(sr9Var2, 1.0f);
            z3g z3gVar2 = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
            boolean zI7 = uu5Var2.i(je0Var2);
            i9 = i8 & 112;
            if (i9 == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            zH = zI7 | z6 | uu5Var2.h(z3);
            objT3 = uu5Var2.T();
            if (zH) {
                objT3 = new mn(z3, e4aVar, je0Var2, gt5Var);
                uu5Var2.t0(objT3);
            } else {
                objT3 = new mn(z3, e4aVar, je0Var2, gt5Var);
                uu5Var2.t0(objT3);
            }
            sr9 sr9Var7 = sr9Var5;
            int i16 = i15 & 896;
            boolean z14 = z3;
            b2 = 0;
            wj7.m(c4hVar2, (gt5) objT3, sr9VarF2, z, null, wpa.o, false, null, null, null, 0, 0, z3gVar2, s0hVar3, uu5Var, ((i8 << 3) & 7168) | 12582912, 0, i16, 2097008);
            s0h s0hVar5 = s0hVar3;
            uu5Var2 = uu5Var;
            boolean zI8 = uu5Var2.i(je0Var2);
            if (i9 == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = zI8 | z7;
            objT4 = uu5Var2.T();
            if (z8) {
                objT4 = new gt5() { // from class: uo2
                    /* JADX WARN: Code duplicated, block: B:100:0x02f4  */
                    /* JADX WARN: Code duplicated, block: B:101:0x030f  */
                    /* JADX WARN: Code duplicated, block: B:117:0x016f A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:41:0x0149  */
                    /* JADX WARN: Code duplicated, block: B:43:0x0151  */
                    /* JADX WARN: Code duplicated, block: B:44:0x0156  */
                    /* JADX WARN: Code duplicated, block: B:46:0x015c  */
                    /* JADX WARN: Code duplicated, block: B:48:0x0162  */
                    /* JADX WARN: Code duplicated, block: B:49:0x016b  */
                    /* JADX WARN: Code duplicated, block: B:54:0x0182 A[LOOP:4: B:52:0x017c->B:54:0x0182, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:57:0x01ae A[LOOP:5: B:56:0x01ac->B:57:0x01ae, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:61:0x01c8 A[LOOP:6: B:59:0x01c2->B:61:0x01c8, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:65:0x01f5  */
                    /* JADX WARN: Code duplicated, block: B:93:0x02e3 A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:94:0x02e5  */
                    /* JADX WARN: Code duplicated, block: B:95:0x02e8  */
                    /* JADX WARN: Code duplicated, block: B:97:0x02ed  */
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        int iMin;
                        int length3;
                        woi woiVar;
                        boolean z15;
                        ArrayList arrayList;
                        Iterator it;
                        int length4;
                        int length5;
                        int size;
                        int length6;
                        int i17;
                        Iterator it2;
                        int length7;
                        byte b5 = b2;
                        woi woiVar2 = woi.a;
                        gt5 gt5Var4 = gt5Var;
                        je0 je0Var3 = je0Var2;
                        e4a e4aVar2 = e4aVar;
                        boolean z16 = false;
                        switch (b5) {
                            case 0:
                                r17 r17Var = (r17) obj;
                                r17Var.getClass();
                                c4h c4hVar3 = (c4h) e4aVar2.getValue();
                                c4hVar3.getClass();
                                so2 so2VarY = hz1.Y(c4hVar3);
                                z1d z1dVar = xo2.a;
                                int i18 = so2VarY.c;
                                String str3 = so2VarY.a;
                                int i19 = so2VarY.b;
                                String str4 = r17Var.q;
                                if (r17Var == r17.w) {
                                    k3b k3bVarA = xo2.a(so2VarY, i19);
                                    k3b k3bVarA2 = xo2.a(so2VarY, i18);
                                    if (k3bVarA != null) {
                                        if (k3bVarA.equals(k3bVarA2)) {
                                            int iIntValue = ((Number) k3bVarA.q).intValue();
                                            int iIntValue2 = ((Number) k3bVarA.t).intValue();
                                            so2VarY = new so2(Math.max(iIntValue, i19 - 9), Math.max(iIntValue, i18 - 9), xcg.g1(iIntValue, iIntValue + 9, xcg.g1(iIntValue2, iIntValue2 + 10, str3).toString()).toString());
                                        }
                                    } else if (k3bVarA2 == null) {
                                        so2VarY = xo2.b(so2VarY, "[spoiler]", "[/spoiler]", xo2.a.g(str3.substring(i19, i18), ""));
                                    }
                                } else {
                                    String strSubstring = str3.substring(0, i19);
                                    int length8 = strSubstring.length();
                                    while (true) {
                                        length8--;
                                        if (-1 < length8) {
                                            if (strSubstring.charAt(length8) != '*') {
                                                strSubstring = strSubstring.substring(length8 + 1);
                                            }
                                        }
                                    }
                                    int length9 = strSubstring.length();
                                    String strSubstring2 = str3.substring(i18);
                                    int length10 = strSubstring2.length();
                                    for (int i110 = 0; i110 < length10; i110++) {
                                        if (strSubstring2.charAt(i110) != '*') {
                                            strSubstring2 = strSubstring2.substring(0, i110);
                                            iMin = Math.min(length9, strSubstring2.length());
                                            if (r17Var == r17.u) {
                                                if (iMin >= 2) {
                                                    z16 = true;
                                                }
                                            } else if (iMin % 2 == 1) {
                                                z16 = true;
                                            }
                                            length3 = str4.length();
                                            if (z16) {
                                                int i112 = i19 - length3;
                                                so2VarY = new so2(i112, i18 - length3, xcg.g1(i112, i19, xcg.g1(i18, i18 + length3, str3).toString()).toString());
                                            } else {
                                                so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i19, i18));
                                            }
                                        }
                                    }
                                    iMin = Math.min(length9, strSubstring2.length());
                                    if (r17Var == r17.u) {
                                        if (iMin >= 2) {
                                            z16 = true;
                                        }
                                    } else if (iMin % 2 == 1) {
                                        z16 = true;
                                    }
                                    length3 = str4.length();
                                    if (z16) {
                                        int i113 = i19 - length3;
                                        so2VarY = new so2(i113, i18 - length3, xcg.g1(i113, i19, xcg.g1(i18, i18 + length3, str3).toString()).toString());
                                    } else {
                                        so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i19, i18));
                                    }
                                }
                                ez1.b(je0Var3, gt5Var4, e4aVar2, hz1.Q0(so2VarY));
                                return woiVar2;
                            case 1:
                                bv7 bv7Var = (bv7) obj;
                                bv7Var.getClass();
                                c4h c4hVar4 = (c4h) e4aVar2.getValue();
                                c4hVar4.getClass();
                                so2 so2VarY2 = hz1.Y(c4hVar4);
                                z1d z1dVar2 = xo2.a;
                                String str5 = so2VarY2.a;
                                String str6 = bv7Var.q;
                                int i20 = so2VarY2.b;
                                int iZ0 = xcg.Z0(str5, '\n', i20 - 1, 4) + 1;
                                int i21 = so2VarY2.c;
                                int iT0 = xcg.T0(str5, '\n', i21, 4);
                                if (iT0 < 0) {
                                    iT0 = str5.length();
                                }
                                List<String> listL1 = xcg.l1(str5.substring(iZ0, iT0), new char[]{'\n'}, 6);
                                for (bv7 bv7Var2 : bv7.w) {
                                    if (bv7Var2 != bv7Var) {
                                        String str7 = bv7Var2.q;
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj2 : listL1) {
                                            if (((String) obj2).length() > 0) {
                                                arrayList2.add(obj2);
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            if (!arrayList2.isEmpty()) {
                                                int size2 = arrayList2.size();
                                                int i22 = 0;
                                                while (true) {
                                                    if (i22 < size2) {
                                                        Object obj3 = arrayList2.get(i22);
                                                        i22++;
                                                        woiVar = woiVar2;
                                                        if (edg.E0((String) obj3, str6, false)) {
                                                            woiVar2 = woiVar;
                                                        }
                                                    }
                                                }
                                            }
                                            woiVar = woiVar2;
                                            z15 = true;
                                            arrayList = new ArrayList(rl2.t0(listL1, 10));
                                            for (String strConcat : listL1) {
                                                if (z15) {
                                                    strConcat = xcg.f1(strConcat, str6);
                                                } else if (edg.E0(strConcat, str6, false)) {
                                                    if (edg.E0(strConcat, str7, false)) {
                                                        strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                    } else {
                                                        strConcat = str6.concat(strConcat);
                                                    }
                                                }
                                                arrayList.add(strConcat);
                                            }
                                            it = ql2.H0(arrayList).iterator();
                                            length4 = 0;
                                            while (it.hasNext()) {
                                                length4 += ((String) it.next()).length() + 1;
                                            }
                                            int i29 = length4 + iZ0;
                                            length5 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                            size = arrayList.size();
                                            length6 = 0;
                                            i17 = 0;
                                            while (i17 < size) {
                                                Object obj7 = arrayList.get(i17);
                                                i17++;
                                                length6 = ((String) obj7).length() + length6;
                                            }
                                            it2 = listL1.iterator();
                                            length7 = 0;
                                            while (it2.hasNext()) {
                                                length7 += ((String) it2.next()).length();
                                            }
                                            int i210 = length6 - length7;
                                            String strP4 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                            if (i20 != i21 || i20 > iZ0) {
                                                iZ0 = Math.max(iZ0, i20 + length5);
                                            }
                                            ez1.b(je0Var3, gt5Var4, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i29, i21 + i210)), strP4));
                                            return woiVar;
                                        }
                                        woiVar = woiVar2;
                                        z15 = false;
                                        arrayList = new ArrayList(rl2.t0(listL1, 10));
                                        while (r13.hasNext()) {
                                            if (z15) {
                                                strConcat = xcg.f1(strConcat, str6);
                                            } else if (edg.E0(strConcat, str6, false)) {
                                                if (edg.E0(strConcat, str7, false)) {
                                                    strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                } else {
                                                    strConcat = str6.concat(strConcat);
                                                }
                                            }
                                            arrayList.add(strConcat);
                                        }
                                        it = ql2.H0(arrayList).iterator();
                                        length4 = 0;
                                        while (it.hasNext()) {
                                            length4 += ((String) it.next()).length() + 1;
                                        }
                                        int i211 = length4 + iZ0;
                                        length5 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                        size = arrayList.size();
                                        length6 = 0;
                                        i17 = 0;
                                        while (i17 < size) {
                                            Object obj8 = arrayList.get(i17);
                                            i17++;
                                            length6 = ((String) obj8).length() + length6;
                                        }
                                        it2 = listL1.iterator();
                                        length7 = 0;
                                        while (it2.hasNext()) {
                                            length7 += ((String) it2.next()).length();
                                        }
                                        int i212 = length6 - length7;
                                        String strP5 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                        if (i20 != i21) {
                                            iZ0 = Math.max(iZ0, i20 + length5);
                                        } else {
                                            iZ0 = Math.max(iZ0, i20 + length5);
                                        }
                                        ez1.b(je0Var3, gt5Var4, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i211, i21 + i212)), strP5));
                                        return woiVar;
                                    }
                                }
                                vbd.m("Collection contains no element matching the predicate.");
                                return null;
                            default:
                                zl6 zl6Var = (zl6) obj;
                                zl6Var.getClass();
                                c4h c4hVar5 = (c4h) e4aVar2.getValue();
                                c4hVar5.getClass();
                                so2 so2VarY3 = hz1.Y(c4hVar5);
                                z1d z1dVar3 = xo2.a;
                                String str8 = zl6Var.q;
                                String strP6 = lra.p("<", str8, ">");
                                String strP7 = lra.p("</", str8, ">");
                                String str9 = so2VarY3.a;
                                int i213 = so2VarY3.b;
                                String strSubstring3 = str9.substring(0, i213);
                                int i214 = so2VarY3.c;
                                String strSubstring4 = str9.substring(i213, i214);
                                String strSubstring5 = str9.substring(i214);
                                ez1.b(je0Var3, gt5Var4, e4aVar2, hz1.Q0((edg.w0(strSubstring3, strP6, false) && edg.E0(strSubstring5, strP7, false)) ? new so2(i213 - strP6.length(), i214 - strP6.length(), lra.p(xcg.h1(strSubstring3, strP6), strSubstring4, xcg.f1(strSubstring5, strP7))) : new so2(strP6.length() + i213, strP6.length() + i214, bjb.q(strSubstring3, strP6, strSubstring4, strP7, strSubstring5))));
                                return woiVar2;
                        }
                    }
                };
                uu5Var2.t0(objT4);
            } else {
                objT4 = new gt5() { // from class: uo2
                    /* JADX WARN: Code duplicated, block: B:100:0x02f4  */
                    /* JADX WARN: Code duplicated, block: B:101:0x030f  */
                    /* JADX WARN: Code duplicated, block: B:117:0x016f A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:41:0x0149  */
                    /* JADX WARN: Code duplicated, block: B:43:0x0151  */
                    /* JADX WARN: Code duplicated, block: B:44:0x0156  */
                    /* JADX WARN: Code duplicated, block: B:46:0x015c  */
                    /* JADX WARN: Code duplicated, block: B:48:0x0162  */
                    /* JADX WARN: Code duplicated, block: B:49:0x016b  */
                    /* JADX WARN: Code duplicated, block: B:54:0x0182 A[LOOP:4: B:52:0x017c->B:54:0x0182, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:57:0x01ae A[LOOP:5: B:56:0x01ac->B:57:0x01ae, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:61:0x01c8 A[LOOP:6: B:59:0x01c2->B:61:0x01c8, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:65:0x01f5  */
                    /* JADX WARN: Code duplicated, block: B:93:0x02e3 A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:94:0x02e5  */
                    /* JADX WARN: Code duplicated, block: B:95:0x02e8  */
                    /* JADX WARN: Code duplicated, block: B:97:0x02ed  */
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        int iMin;
                        int length3;
                        woi woiVar;
                        boolean z15;
                        ArrayList arrayList;
                        Iterator it;
                        int length4;
                        int length5;
                        int size;
                        int length6;
                        int i17;
                        Iterator it2;
                        int length7;
                        byte b5 = b2;
                        woi woiVar2 = woi.a;
                        gt5 gt5Var4 = gt5Var;
                        je0 je0Var3 = je0Var2;
                        e4a e4aVar2 = e4aVar;
                        boolean z16 = false;
                        switch (b5) {
                            case 0:
                                r17 r17Var = (r17) obj;
                                r17Var.getClass();
                                c4h c4hVar3 = (c4h) e4aVar2.getValue();
                                c4hVar3.getClass();
                                so2 so2VarY = hz1.Y(c4hVar3);
                                z1d z1dVar = xo2.a;
                                int i18 = so2VarY.c;
                                String str3 = so2VarY.a;
                                int i19 = so2VarY.b;
                                String str4 = r17Var.q;
                                if (r17Var == r17.w) {
                                    k3b k3bVarA = xo2.a(so2VarY, i19);
                                    k3b k3bVarA2 = xo2.a(so2VarY, i18);
                                    if (k3bVarA != null) {
                                        if (k3bVarA.equals(k3bVarA2)) {
                                            int iIntValue = ((Number) k3bVarA.q).intValue();
                                            int iIntValue2 = ((Number) k3bVarA.t).intValue();
                                            so2VarY = new so2(Math.max(iIntValue, i19 - 9), Math.max(iIntValue, i18 - 9), xcg.g1(iIntValue, iIntValue + 9, xcg.g1(iIntValue2, iIntValue2 + 10, str3).toString()).toString());
                                        }
                                    } else if (k3bVarA2 == null) {
                                        so2VarY = xo2.b(so2VarY, "[spoiler]", "[/spoiler]", xo2.a.g(str3.substring(i19, i18), ""));
                                    }
                                } else {
                                    String strSubstring = str3.substring(0, i19);
                                    int length8 = strSubstring.length();
                                    while (true) {
                                        length8--;
                                        if (-1 < length8) {
                                            if (strSubstring.charAt(length8) != '*') {
                                                strSubstring = strSubstring.substring(length8 + 1);
                                            }
                                        }
                                    }
                                    int length9 = strSubstring.length();
                                    String strSubstring2 = str3.substring(i18);
                                    int length10 = strSubstring2.length();
                                    for (int i110 = 0; i110 < length10; i110++) {
                                        if (strSubstring2.charAt(i110) != '*') {
                                            strSubstring2 = strSubstring2.substring(0, i110);
                                            iMin = Math.min(length9, strSubstring2.length());
                                            if (r17Var == r17.u) {
                                                if (iMin >= 2) {
                                                    z16 = true;
                                                }
                                            } else if (iMin % 2 == 1) {
                                                z16 = true;
                                            }
                                            length3 = str4.length();
                                            if (z16) {
                                                int i113 = i19 - length3;
                                                so2VarY = new so2(i113, i18 - length3, xcg.g1(i113, i19, xcg.g1(i18, i18 + length3, str3).toString()).toString());
                                            } else {
                                                so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i19, i18));
                                            }
                                        }
                                    }
                                    iMin = Math.min(length9, strSubstring2.length());
                                    if (r17Var == r17.u) {
                                        if (iMin >= 2) {
                                            z16 = true;
                                        }
                                    } else if (iMin % 2 == 1) {
                                        z16 = true;
                                    }
                                    length3 = str4.length();
                                    if (z16) {
                                        int i114 = i19 - length3;
                                        so2VarY = new so2(i114, i18 - length3, xcg.g1(i114, i19, xcg.g1(i18, i18 + length3, str3).toString()).toString());
                                    } else {
                                        so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i19, i18));
                                    }
                                }
                                ez1.b(je0Var3, gt5Var4, e4aVar2, hz1.Q0(so2VarY));
                                return woiVar2;
                            case 1:
                                bv7 bv7Var = (bv7) obj;
                                bv7Var.getClass();
                                c4h c4hVar4 = (c4h) e4aVar2.getValue();
                                c4hVar4.getClass();
                                so2 so2VarY2 = hz1.Y(c4hVar4);
                                z1d z1dVar2 = xo2.a;
                                String str5 = so2VarY2.a;
                                String str6 = bv7Var.q;
                                int i20 = so2VarY2.b;
                                int iZ0 = xcg.Z0(str5, '\n', i20 - 1, 4) + 1;
                                int i21 = so2VarY2.c;
                                int iT0 = xcg.T0(str5, '\n', i21, 4);
                                if (iT0 < 0) {
                                    iT0 = str5.length();
                                }
                                List<String> listL1 = xcg.l1(str5.substring(iZ0, iT0), new char[]{'\n'}, 6);
                                for (bv7 bv7Var2 : bv7.w) {
                                    if (bv7Var2 != bv7Var) {
                                        String str7 = bv7Var2.q;
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj2 : listL1) {
                                            if (((String) obj2).length() > 0) {
                                                arrayList2.add(obj2);
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            if (!arrayList2.isEmpty()) {
                                                int size2 = arrayList2.size();
                                                int i22 = 0;
                                                while (true) {
                                                    if (i22 < size2) {
                                                        Object obj3 = arrayList2.get(i22);
                                                        i22++;
                                                        woiVar = woiVar2;
                                                        if (edg.E0((String) obj3, str6, false)) {
                                                            woiVar2 = woiVar;
                                                        }
                                                    }
                                                }
                                            }
                                            woiVar = woiVar2;
                                            z15 = true;
                                            arrayList = new ArrayList(rl2.t0(listL1, 10));
                                            for (String strConcat : listL1) {
                                                if (z15) {
                                                    strConcat = xcg.f1(strConcat, str6);
                                                } else if (edg.E0(strConcat, str6, false)) {
                                                    if (edg.E0(strConcat, str7, false)) {
                                                        strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                    } else {
                                                        strConcat = str6.concat(strConcat);
                                                    }
                                                }
                                                arrayList.add(strConcat);
                                            }
                                            it = ql2.H0(arrayList).iterator();
                                            length4 = 0;
                                            while (it.hasNext()) {
                                                length4 += ((String) it.next()).length() + 1;
                                            }
                                            int i211 = length4 + iZ0;
                                            length5 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                            size = arrayList.size();
                                            length6 = 0;
                                            i17 = 0;
                                            while (i17 < size) {
                                                Object obj8 = arrayList.get(i17);
                                                i17++;
                                                length6 = ((String) obj8).length() + length6;
                                            }
                                            it2 = listL1.iterator();
                                            length7 = 0;
                                            while (it2.hasNext()) {
                                                length7 += ((String) it2.next()).length();
                                            }
                                            int i212 = length6 - length7;
                                            String strP5 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                            if (i20 != i21 || i20 > iZ0) {
                                                iZ0 = Math.max(iZ0, i20 + length5);
                                            }
                                            ez1.b(je0Var3, gt5Var4, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i211, i21 + i212)), strP5));
                                            return woiVar;
                                        }
                                        woiVar = woiVar2;
                                        z15 = false;
                                        arrayList = new ArrayList(rl2.t0(listL1, 10));
                                        while (r13.hasNext()) {
                                            if (z15) {
                                                strConcat = xcg.f1(strConcat, str6);
                                            } else if (edg.E0(strConcat, str6, false)) {
                                                if (edg.E0(strConcat, str7, false)) {
                                                    strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                } else {
                                                    strConcat = str6.concat(strConcat);
                                                }
                                            }
                                            arrayList.add(strConcat);
                                        }
                                        it = ql2.H0(arrayList).iterator();
                                        length4 = 0;
                                        while (it.hasNext()) {
                                            length4 += ((String) it.next()).length() + 1;
                                        }
                                        int i213 = length4 + iZ0;
                                        length5 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                        size = arrayList.size();
                                        length6 = 0;
                                        i17 = 0;
                                        while (i17 < size) {
                                            Object obj9 = arrayList.get(i17);
                                            i17++;
                                            length6 = ((String) obj9).length() + length6;
                                        }
                                        it2 = listL1.iterator();
                                        length7 = 0;
                                        while (it2.hasNext()) {
                                            length7 += ((String) it2.next()).length();
                                        }
                                        int i214 = length6 - length7;
                                        String strP6 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                        if (i20 != i21) {
                                            iZ0 = Math.max(iZ0, i20 + length5);
                                        } else {
                                            iZ0 = Math.max(iZ0, i20 + length5);
                                        }
                                        ez1.b(je0Var3, gt5Var4, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i213, i21 + i214)), strP6));
                                        return woiVar;
                                    }
                                }
                                vbd.m("Collection contains no element matching the predicate.");
                                return null;
                            default:
                                zl6 zl6Var = (zl6) obj;
                                zl6Var.getClass();
                                c4h c4hVar5 = (c4h) e4aVar2.getValue();
                                c4hVar5.getClass();
                                so2 so2VarY3 = hz1.Y(c4hVar5);
                                z1d z1dVar3 = xo2.a;
                                String str8 = zl6Var.q;
                                String strP7 = lra.p("<", str8, ">");
                                String strP8 = lra.p("</", str8, ">");
                                String str9 = so2VarY3.a;
                                int i215 = so2VarY3.b;
                                String strSubstring3 = str9.substring(0, i215);
                                int i216 = so2VarY3.c;
                                String strSubstring4 = str9.substring(i215, i216);
                                String strSubstring5 = str9.substring(i216);
                                ez1.b(je0Var3, gt5Var4, e4aVar2, hz1.Q0((edg.w0(strSubstring3, strP7, false) && edg.E0(strSubstring5, strP8, false)) ? new so2(i215 - strP7.length(), i216 - strP7.length(), lra.p(xcg.h1(strSubstring3, strP7), strSubstring4, xcg.f1(strSubstring5, strP8))) : new so2(strP7.length() + i215, strP7.length() + i216, bjb.q(strSubstring3, strP7, strSubstring4, strP8, strSubstring5))));
                                return woiVar2;
                        }
                    }
                };
                uu5Var2.t0(objT4);
            }
            gt5 gt5Var4 = (gt5) objT4;
            boolean zI9 = uu5Var2.i(je0Var2);
            if (i9 == 32) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = zI9 | z9;
            objT5 = uu5Var2.T();
            if (z10) {
                final byte b5 = 1;
                objT5 = new gt5() { // from class: uo2
                    /* JADX WARN: Code duplicated, block: B:100:0x02f4  */
                    /* JADX WARN: Code duplicated, block: B:101:0x030f  */
                    /* JADX WARN: Code duplicated, block: B:117:0x016f A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:41:0x0149  */
                    /* JADX WARN: Code duplicated, block: B:43:0x0151  */
                    /* JADX WARN: Code duplicated, block: B:44:0x0156  */
                    /* JADX WARN: Code duplicated, block: B:46:0x015c  */
                    /* JADX WARN: Code duplicated, block: B:48:0x0162  */
                    /* JADX WARN: Code duplicated, block: B:49:0x016b  */
                    /* JADX WARN: Code duplicated, block: B:54:0x0182 A[LOOP:4: B:52:0x017c->B:54:0x0182, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:57:0x01ae A[LOOP:5: B:56:0x01ac->B:57:0x01ae, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:61:0x01c8 A[LOOP:6: B:59:0x01c2->B:61:0x01c8, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:65:0x01f5  */
                    /* JADX WARN: Code duplicated, block: B:93:0x02e3 A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:94:0x02e5  */
                    /* JADX WARN: Code duplicated, block: B:95:0x02e8  */
                    /* JADX WARN: Code duplicated, block: B:97:0x02ed  */
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        int iMin;
                        int length3;
                        woi woiVar;
                        boolean z15;
                        ArrayList arrayList;
                        Iterator it;
                        int length4;
                        int length5;
                        int size;
                        int length6;
                        int i17;
                        Iterator it2;
                        int length7;
                        byte b6 = b5;
                        woi woiVar2 = woi.a;
                        gt5 gt5Var5 = gt5Var;
                        je0 je0Var3 = je0Var2;
                        e4a e4aVar2 = e4aVar;
                        boolean z16 = false;
                        switch (b6) {
                            case 0:
                                r17 r17Var = (r17) obj;
                                r17Var.getClass();
                                c4h c4hVar3 = (c4h) e4aVar2.getValue();
                                c4hVar3.getClass();
                                so2 so2VarY = hz1.Y(c4hVar3);
                                z1d z1dVar = xo2.a;
                                int i18 = so2VarY.c;
                                String str3 = so2VarY.a;
                                int i19 = so2VarY.b;
                                String str4 = r17Var.q;
                                if (r17Var == r17.w) {
                                    k3b k3bVarA = xo2.a(so2VarY, i19);
                                    k3b k3bVarA2 = xo2.a(so2VarY, i18);
                                    if (k3bVarA != null) {
                                        if (k3bVarA.equals(k3bVarA2)) {
                                            int iIntValue = ((Number) k3bVarA.q).intValue();
                                            int iIntValue2 = ((Number) k3bVarA.t).intValue();
                                            so2VarY = new so2(Math.max(iIntValue, i19 - 9), Math.max(iIntValue, i18 - 9), xcg.g1(iIntValue, iIntValue + 9, xcg.g1(iIntValue2, iIntValue2 + 10, str3).toString()).toString());
                                        }
                                    } else if (k3bVarA2 == null) {
                                        so2VarY = xo2.b(so2VarY, "[spoiler]", "[/spoiler]", xo2.a.g(str3.substring(i19, i18), ""));
                                    }
                                } else {
                                    String strSubstring = str3.substring(0, i19);
                                    int length8 = strSubstring.length();
                                    while (true) {
                                        length8--;
                                        if (-1 < length8) {
                                            if (strSubstring.charAt(length8) != '*') {
                                                strSubstring = strSubstring.substring(length8 + 1);
                                            }
                                        }
                                    }
                                    int length9 = strSubstring.length();
                                    String strSubstring2 = str3.substring(i18);
                                    int length10 = strSubstring2.length();
                                    for (int i110 = 0; i110 < length10; i110++) {
                                        if (strSubstring2.charAt(i110) != '*') {
                                            strSubstring2 = strSubstring2.substring(0, i110);
                                            iMin = Math.min(length9, strSubstring2.length());
                                            if (r17Var == r17.u) {
                                                if (iMin >= 2) {
                                                    z16 = true;
                                                }
                                            } else if (iMin % 2 == 1) {
                                                z16 = true;
                                            }
                                            length3 = str4.length();
                                            if (z16) {
                                                int i114 = i19 - length3;
                                                so2VarY = new so2(i114, i18 - length3, xcg.g1(i114, i19, xcg.g1(i18, i18 + length3, str3).toString()).toString());
                                            } else {
                                                so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i19, i18));
                                            }
                                        }
                                    }
                                    iMin = Math.min(length9, strSubstring2.length());
                                    if (r17Var == r17.u) {
                                        if (iMin >= 2) {
                                            z16 = true;
                                        }
                                    } else if (iMin % 2 == 1) {
                                        z16 = true;
                                    }
                                    length3 = str4.length();
                                    if (z16) {
                                        int i115 = i19 - length3;
                                        so2VarY = new so2(i115, i18 - length3, xcg.g1(i115, i19, xcg.g1(i18, i18 + length3, str3).toString()).toString());
                                    } else {
                                        so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i19, i18));
                                    }
                                }
                                ez1.b(je0Var3, gt5Var5, e4aVar2, hz1.Q0(so2VarY));
                                return woiVar2;
                            case 1:
                                bv7 bv7Var = (bv7) obj;
                                bv7Var.getClass();
                                c4h c4hVar4 = (c4h) e4aVar2.getValue();
                                c4hVar4.getClass();
                                so2 so2VarY2 = hz1.Y(c4hVar4);
                                z1d z1dVar2 = xo2.a;
                                String str5 = so2VarY2.a;
                                String str6 = bv7Var.q;
                                int i20 = so2VarY2.b;
                                int iZ0 = xcg.Z0(str5, '\n', i20 - 1, 4) + 1;
                                int i21 = so2VarY2.c;
                                int iT0 = xcg.T0(str5, '\n', i21, 4);
                                if (iT0 < 0) {
                                    iT0 = str5.length();
                                }
                                List<String> listL1 = xcg.l1(str5.substring(iZ0, iT0), new char[]{'\n'}, 6);
                                for (bv7 bv7Var2 : bv7.w) {
                                    if (bv7Var2 != bv7Var) {
                                        String str7 = bv7Var2.q;
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj2 : listL1) {
                                            if (((String) obj2).length() > 0) {
                                                arrayList2.add(obj2);
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            if (!arrayList2.isEmpty()) {
                                                int size2 = arrayList2.size();
                                                int i22 = 0;
                                                while (true) {
                                                    if (i22 < size2) {
                                                        Object obj3 = arrayList2.get(i22);
                                                        i22++;
                                                        woiVar = woiVar2;
                                                        if (edg.E0((String) obj3, str6, false)) {
                                                            woiVar2 = woiVar;
                                                        }
                                                    }
                                                }
                                            }
                                            woiVar = woiVar2;
                                            z15 = true;
                                            arrayList = new ArrayList(rl2.t0(listL1, 10));
                                            for (String strConcat : listL1) {
                                                if (z15) {
                                                    strConcat = xcg.f1(strConcat, str6);
                                                } else if (edg.E0(strConcat, str6, false)) {
                                                    if (edg.E0(strConcat, str7, false)) {
                                                        strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                    } else {
                                                        strConcat = str6.concat(strConcat);
                                                    }
                                                }
                                                arrayList.add(strConcat);
                                            }
                                            it = ql2.H0(arrayList).iterator();
                                            length4 = 0;
                                            while (it.hasNext()) {
                                                length4 += ((String) it.next()).length() + 1;
                                            }
                                            int i213 = length4 + iZ0;
                                            length5 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                            size = arrayList.size();
                                            length6 = 0;
                                            i17 = 0;
                                            while (i17 < size) {
                                                Object obj9 = arrayList.get(i17);
                                                i17++;
                                                length6 = ((String) obj9).length() + length6;
                                            }
                                            it2 = listL1.iterator();
                                            length7 = 0;
                                            while (it2.hasNext()) {
                                                length7 += ((String) it2.next()).length();
                                            }
                                            int i214 = length6 - length7;
                                            String strP6 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                            if (i20 != i21 || i20 > iZ0) {
                                                iZ0 = Math.max(iZ0, i20 + length5);
                                            }
                                            ez1.b(je0Var3, gt5Var5, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i213, i21 + i214)), strP6));
                                            return woiVar;
                                        }
                                        woiVar = woiVar2;
                                        z15 = false;
                                        arrayList = new ArrayList(rl2.t0(listL1, 10));
                                        while (r13.hasNext()) {
                                            if (z15) {
                                                strConcat = xcg.f1(strConcat, str6);
                                            } else if (edg.E0(strConcat, str6, false)) {
                                                if (edg.E0(strConcat, str7, false)) {
                                                    strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                } else {
                                                    strConcat = str6.concat(strConcat);
                                                }
                                            }
                                            arrayList.add(strConcat);
                                        }
                                        it = ql2.H0(arrayList).iterator();
                                        length4 = 0;
                                        while (it.hasNext()) {
                                            length4 += ((String) it.next()).length() + 1;
                                        }
                                        int i215 = length4 + iZ0;
                                        length5 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                        size = arrayList.size();
                                        length6 = 0;
                                        i17 = 0;
                                        while (i17 < size) {
                                            Object obj10 = arrayList.get(i17);
                                            i17++;
                                            length6 = ((String) obj10).length() + length6;
                                        }
                                        it2 = listL1.iterator();
                                        length7 = 0;
                                        while (it2.hasNext()) {
                                            length7 += ((String) it2.next()).length();
                                        }
                                        int i216 = length6 - length7;
                                        String strP7 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                        if (i20 != i21) {
                                            iZ0 = Math.max(iZ0, i20 + length5);
                                        } else {
                                            iZ0 = Math.max(iZ0, i20 + length5);
                                        }
                                        ez1.b(je0Var3, gt5Var5, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i215, i21 + i216)), strP7));
                                        return woiVar;
                                    }
                                }
                                vbd.m("Collection contains no element matching the predicate.");
                                return null;
                            default:
                                zl6 zl6Var = (zl6) obj;
                                zl6Var.getClass();
                                c4h c4hVar5 = (c4h) e4aVar2.getValue();
                                c4hVar5.getClass();
                                so2 so2VarY3 = hz1.Y(c4hVar5);
                                z1d z1dVar3 = xo2.a;
                                String str8 = zl6Var.q;
                                String strP8 = lra.p("<", str8, ">");
                                String strP9 = lra.p("</", str8, ">");
                                String str9 = so2VarY3.a;
                                int i217 = so2VarY3.b;
                                String strSubstring3 = str9.substring(0, i217);
                                int i218 = so2VarY3.c;
                                String strSubstring4 = str9.substring(i217, i218);
                                String strSubstring5 = str9.substring(i218);
                                ez1.b(je0Var3, gt5Var5, e4aVar2, hz1.Q0((edg.w0(strSubstring3, strP8, false) && edg.E0(strSubstring5, strP9, false)) ? new so2(i217 - strP8.length(), i218 - strP8.length(), lra.p(xcg.h1(strSubstring3, strP8), strSubstring4, xcg.f1(strSubstring5, strP9))) : new so2(strP8.length() + i217, strP8.length() + i218, bjb.q(strSubstring3, strP8, strSubstring4, strP9, strSubstring5))));
                                return woiVar2;
                        }
                    }
                };
                uu5Var2.t0(objT5);
            } else {
                final byte b6 = 1;
                objT5 = new gt5() { // from class: uo2
                    /* JADX WARN: Code duplicated, block: B:100:0x02f4  */
                    /* JADX WARN: Code duplicated, block: B:101:0x030f  */
                    /* JADX WARN: Code duplicated, block: B:117:0x016f A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:41:0x0149  */
                    /* JADX WARN: Code duplicated, block: B:43:0x0151  */
                    /* JADX WARN: Code duplicated, block: B:44:0x0156  */
                    /* JADX WARN: Code duplicated, block: B:46:0x015c  */
                    /* JADX WARN: Code duplicated, block: B:48:0x0162  */
                    /* JADX WARN: Code duplicated, block: B:49:0x016b  */
                    /* JADX WARN: Code duplicated, block: B:54:0x0182 A[LOOP:4: B:52:0x017c->B:54:0x0182, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:57:0x01ae A[LOOP:5: B:56:0x01ac->B:57:0x01ae, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:61:0x01c8 A[LOOP:6: B:59:0x01c2->B:61:0x01c8, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:65:0x01f5  */
                    /* JADX WARN: Code duplicated, block: B:93:0x02e3 A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:94:0x02e5  */
                    /* JADX WARN: Code duplicated, block: B:95:0x02e8  */
                    /* JADX WARN: Code duplicated, block: B:97:0x02ed  */
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        int iMin;
                        int length3;
                        woi woiVar;
                        boolean z15;
                        ArrayList arrayList;
                        Iterator it;
                        int length4;
                        int length5;
                        int size;
                        int length6;
                        int i17;
                        Iterator it2;
                        int length7;
                        byte b7 = b6;
                        woi woiVar2 = woi.a;
                        gt5 gt5Var5 = gt5Var;
                        je0 je0Var3 = je0Var2;
                        e4a e4aVar2 = e4aVar;
                        boolean z16 = false;
                        switch (b7) {
                            case 0:
                                r17 r17Var = (r17) obj;
                                r17Var.getClass();
                                c4h c4hVar3 = (c4h) e4aVar2.getValue();
                                c4hVar3.getClass();
                                so2 so2VarY = hz1.Y(c4hVar3);
                                z1d z1dVar = xo2.a;
                                int i18 = so2VarY.c;
                                String str3 = so2VarY.a;
                                int i19 = so2VarY.b;
                                String str4 = r17Var.q;
                                if (r17Var == r17.w) {
                                    k3b k3bVarA = xo2.a(so2VarY, i19);
                                    k3b k3bVarA2 = xo2.a(so2VarY, i18);
                                    if (k3bVarA != null) {
                                        if (k3bVarA.equals(k3bVarA2)) {
                                            int iIntValue = ((Number) k3bVarA.q).intValue();
                                            int iIntValue2 = ((Number) k3bVarA.t).intValue();
                                            so2VarY = new so2(Math.max(iIntValue, i19 - 9), Math.max(iIntValue, i18 - 9), xcg.g1(iIntValue, iIntValue + 9, xcg.g1(iIntValue2, iIntValue2 + 10, str3).toString()).toString());
                                        }
                                    } else if (k3bVarA2 == null) {
                                        so2VarY = xo2.b(so2VarY, "[spoiler]", "[/spoiler]", xo2.a.g(str3.substring(i19, i18), ""));
                                    }
                                } else {
                                    String strSubstring = str3.substring(0, i19);
                                    int length8 = strSubstring.length();
                                    while (true) {
                                        length8--;
                                        if (-1 < length8) {
                                            if (strSubstring.charAt(length8) != '*') {
                                                strSubstring = strSubstring.substring(length8 + 1);
                                            }
                                        }
                                    }
                                    int length9 = strSubstring.length();
                                    String strSubstring2 = str3.substring(i18);
                                    int length10 = strSubstring2.length();
                                    for (int i110 = 0; i110 < length10; i110++) {
                                        if (strSubstring2.charAt(i110) != '*') {
                                            strSubstring2 = strSubstring2.substring(0, i110);
                                            iMin = Math.min(length9, strSubstring2.length());
                                            if (r17Var == r17.u) {
                                                if (iMin >= 2) {
                                                    z16 = true;
                                                }
                                            } else if (iMin % 2 == 1) {
                                                z16 = true;
                                            }
                                            length3 = str4.length();
                                            if (z16) {
                                                int i115 = i19 - length3;
                                                so2VarY = new so2(i115, i18 - length3, xcg.g1(i115, i19, xcg.g1(i18, i18 + length3, str3).toString()).toString());
                                            } else {
                                                so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i19, i18));
                                            }
                                        }
                                    }
                                    iMin = Math.min(length9, strSubstring2.length());
                                    if (r17Var == r17.u) {
                                        if (iMin >= 2) {
                                            z16 = true;
                                        }
                                    } else if (iMin % 2 == 1) {
                                        z16 = true;
                                    }
                                    length3 = str4.length();
                                    if (z16) {
                                        int i116 = i19 - length3;
                                        so2VarY = new so2(i116, i18 - length3, xcg.g1(i116, i19, xcg.g1(i18, i18 + length3, str3).toString()).toString());
                                    } else {
                                        so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i19, i18));
                                    }
                                }
                                ez1.b(je0Var3, gt5Var5, e4aVar2, hz1.Q0(so2VarY));
                                return woiVar2;
                            case 1:
                                bv7 bv7Var = (bv7) obj;
                                bv7Var.getClass();
                                c4h c4hVar4 = (c4h) e4aVar2.getValue();
                                c4hVar4.getClass();
                                so2 so2VarY2 = hz1.Y(c4hVar4);
                                z1d z1dVar2 = xo2.a;
                                String str5 = so2VarY2.a;
                                String str6 = bv7Var.q;
                                int i20 = so2VarY2.b;
                                int iZ0 = xcg.Z0(str5, '\n', i20 - 1, 4) + 1;
                                int i21 = so2VarY2.c;
                                int iT0 = xcg.T0(str5, '\n', i21, 4);
                                if (iT0 < 0) {
                                    iT0 = str5.length();
                                }
                                List<String> listL1 = xcg.l1(str5.substring(iZ0, iT0), new char[]{'\n'}, 6);
                                for (bv7 bv7Var2 : bv7.w) {
                                    if (bv7Var2 != bv7Var) {
                                        String str7 = bv7Var2.q;
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj2 : listL1) {
                                            if (((String) obj2).length() > 0) {
                                                arrayList2.add(obj2);
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            if (!arrayList2.isEmpty()) {
                                                int size2 = arrayList2.size();
                                                int i22 = 0;
                                                while (true) {
                                                    if (i22 < size2) {
                                                        Object obj3 = arrayList2.get(i22);
                                                        i22++;
                                                        woiVar = woiVar2;
                                                        if (edg.E0((String) obj3, str6, false)) {
                                                            woiVar2 = woiVar;
                                                        }
                                                    }
                                                }
                                            }
                                            woiVar = woiVar2;
                                            z15 = true;
                                            arrayList = new ArrayList(rl2.t0(listL1, 10));
                                            for (String strConcat : listL1) {
                                                if (z15) {
                                                    strConcat = xcg.f1(strConcat, str6);
                                                } else if (edg.E0(strConcat, str6, false)) {
                                                    if (edg.E0(strConcat, str7, false)) {
                                                        strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                    } else {
                                                        strConcat = str6.concat(strConcat);
                                                    }
                                                }
                                                arrayList.add(strConcat);
                                            }
                                            it = ql2.H0(arrayList).iterator();
                                            length4 = 0;
                                            while (it.hasNext()) {
                                                length4 += ((String) it.next()).length() + 1;
                                            }
                                            int i215 = length4 + iZ0;
                                            length5 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                            size = arrayList.size();
                                            length6 = 0;
                                            i17 = 0;
                                            while (i17 < size) {
                                                Object obj10 = arrayList.get(i17);
                                                i17++;
                                                length6 = ((String) obj10).length() + length6;
                                            }
                                            it2 = listL1.iterator();
                                            length7 = 0;
                                            while (it2.hasNext()) {
                                                length7 += ((String) it2.next()).length();
                                            }
                                            int i216 = length6 - length7;
                                            String strP7 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                            if (i20 != i21 || i20 > iZ0) {
                                                iZ0 = Math.max(iZ0, i20 + length5);
                                            }
                                            ez1.b(je0Var3, gt5Var5, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i215, i21 + i216)), strP7));
                                            return woiVar;
                                        }
                                        woiVar = woiVar2;
                                        z15 = false;
                                        arrayList = new ArrayList(rl2.t0(listL1, 10));
                                        while (r13.hasNext()) {
                                            if (z15) {
                                                strConcat = xcg.f1(strConcat, str6);
                                            } else if (edg.E0(strConcat, str6, false)) {
                                                if (edg.E0(strConcat, str7, false)) {
                                                    strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                } else {
                                                    strConcat = str6.concat(strConcat);
                                                }
                                            }
                                            arrayList.add(strConcat);
                                        }
                                        it = ql2.H0(arrayList).iterator();
                                        length4 = 0;
                                        while (it.hasNext()) {
                                            length4 += ((String) it.next()).length() + 1;
                                        }
                                        int i217 = length4 + iZ0;
                                        length5 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                        size = arrayList.size();
                                        length6 = 0;
                                        i17 = 0;
                                        while (i17 < size) {
                                            Object obj11 = arrayList.get(i17);
                                            i17++;
                                            length6 = ((String) obj11).length() + length6;
                                        }
                                        it2 = listL1.iterator();
                                        length7 = 0;
                                        while (it2.hasNext()) {
                                            length7 += ((String) it2.next()).length();
                                        }
                                        int i218 = length6 - length7;
                                        String strP8 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                        if (i20 != i21) {
                                            iZ0 = Math.max(iZ0, i20 + length5);
                                        } else {
                                            iZ0 = Math.max(iZ0, i20 + length5);
                                        }
                                        ez1.b(je0Var3, gt5Var5, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i217, i21 + i218)), strP8));
                                        return woiVar;
                                    }
                                }
                                vbd.m("Collection contains no element matching the predicate.");
                                return null;
                            default:
                                zl6 zl6Var = (zl6) obj;
                                zl6Var.getClass();
                                c4h c4hVar5 = (c4h) e4aVar2.getValue();
                                c4hVar5.getClass();
                                so2 so2VarY3 = hz1.Y(c4hVar5);
                                z1d z1dVar3 = xo2.a;
                                String str8 = zl6Var.q;
                                String strP9 = lra.p("<", str8, ">");
                                String strP10 = lra.p("</", str8, ">");
                                String str9 = so2VarY3.a;
                                int i219 = so2VarY3.b;
                                String strSubstring3 = str9.substring(0, i219);
                                int i2110 = so2VarY3.c;
                                String strSubstring4 = str9.substring(i219, i2110);
                                String strSubstring5 = str9.substring(i2110);
                                ez1.b(je0Var3, gt5Var5, e4aVar2, hz1.Q0((edg.w0(strSubstring3, strP9, false) && edg.E0(strSubstring5, strP10, false)) ? new so2(i219 - strP9.length(), i2110 - strP9.length(), lra.p(xcg.h1(strSubstring3, strP9), strSubstring4, xcg.f1(strSubstring5, strP10))) : new so2(strP9.length() + i219, strP9.length() + i2110, bjb.q(strSubstring3, strP9, strSubstring4, strP10, strSubstring5))));
                                return woiVar2;
                        }
                    }
                };
                uu5Var2.t0(objT5);
            }
            gt5 gt5Var5 = (gt5) objT5;
            boolean zI10 = uu5Var2.i(je0Var2);
            if (i9 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = zI10 | z11;
            objT6 = uu5Var2.T();
            if (z12) {
                final byte b7 = 2;
                objT6 = new gt5() { // from class: uo2
                    /* JADX WARN: Code duplicated, block: B:100:0x02f4  */
                    /* JADX WARN: Code duplicated, block: B:101:0x030f  */
                    /* JADX WARN: Code duplicated, block: B:117:0x016f A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:41:0x0149  */
                    /* JADX WARN: Code duplicated, block: B:43:0x0151  */
                    /* JADX WARN: Code duplicated, block: B:44:0x0156  */
                    /* JADX WARN: Code duplicated, block: B:46:0x015c  */
                    /* JADX WARN: Code duplicated, block: B:48:0x0162  */
                    /* JADX WARN: Code duplicated, block: B:49:0x016b  */
                    /* JADX WARN: Code duplicated, block: B:54:0x0182 A[LOOP:4: B:52:0x017c->B:54:0x0182, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:57:0x01ae A[LOOP:5: B:56:0x01ac->B:57:0x01ae, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:61:0x01c8 A[LOOP:6: B:59:0x01c2->B:61:0x01c8, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:65:0x01f5  */
                    /* JADX WARN: Code duplicated, block: B:93:0x02e3 A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:94:0x02e5  */
                    /* JADX WARN: Code duplicated, block: B:95:0x02e8  */
                    /* JADX WARN: Code duplicated, block: B:97:0x02ed  */
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        int iMin;
                        int length3;
                        woi woiVar;
                        boolean z15;
                        ArrayList arrayList;
                        Iterator it;
                        int length4;
                        int length5;
                        int size;
                        int length6;
                        int i17;
                        Iterator it2;
                        int length7;
                        byte b8 = b7;
                        woi woiVar2 = woi.a;
                        gt5 gt5Var6 = gt5Var;
                        je0 je0Var3 = je0Var2;
                        e4a e4aVar2 = e4aVar;
                        boolean z16 = false;
                        switch (b8) {
                            case 0:
                                r17 r17Var = (r17) obj;
                                r17Var.getClass();
                                c4h c4hVar3 = (c4h) e4aVar2.getValue();
                                c4hVar3.getClass();
                                so2 so2VarY = hz1.Y(c4hVar3);
                                z1d z1dVar = xo2.a;
                                int i18 = so2VarY.c;
                                String str3 = so2VarY.a;
                                int i19 = so2VarY.b;
                                String str4 = r17Var.q;
                                if (r17Var == r17.w) {
                                    k3b k3bVarA = xo2.a(so2VarY, i19);
                                    k3b k3bVarA2 = xo2.a(so2VarY, i18);
                                    if (k3bVarA != null) {
                                        if (k3bVarA.equals(k3bVarA2)) {
                                            int iIntValue = ((Number) k3bVarA.q).intValue();
                                            int iIntValue2 = ((Number) k3bVarA.t).intValue();
                                            so2VarY = new so2(Math.max(iIntValue, i19 - 9), Math.max(iIntValue, i18 - 9), xcg.g1(iIntValue, iIntValue + 9, xcg.g1(iIntValue2, iIntValue2 + 10, str3).toString()).toString());
                                        }
                                    } else if (k3bVarA2 == null) {
                                        so2VarY = xo2.b(so2VarY, "[spoiler]", "[/spoiler]", xo2.a.g(str3.substring(i19, i18), ""));
                                    }
                                } else {
                                    String strSubstring = str3.substring(0, i19);
                                    int length8 = strSubstring.length();
                                    while (true) {
                                        length8--;
                                        if (-1 < length8) {
                                            if (strSubstring.charAt(length8) != '*') {
                                                strSubstring = strSubstring.substring(length8 + 1);
                                            }
                                        }
                                    }
                                    int length9 = strSubstring.length();
                                    String strSubstring2 = str3.substring(i18);
                                    int length10 = strSubstring2.length();
                                    for (int i110 = 0; i110 < length10; i110++) {
                                        if (strSubstring2.charAt(i110) != '*') {
                                            strSubstring2 = strSubstring2.substring(0, i110);
                                            iMin = Math.min(length9, strSubstring2.length());
                                            if (r17Var == r17.u) {
                                                if (iMin >= 2) {
                                                    z16 = true;
                                                }
                                            } else if (iMin % 2 == 1) {
                                                z16 = true;
                                            }
                                            length3 = str4.length();
                                            if (z16) {
                                                int i116 = i19 - length3;
                                                so2VarY = new so2(i116, i18 - length3, xcg.g1(i116, i19, xcg.g1(i18, i18 + length3, str3).toString()).toString());
                                            } else {
                                                so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i19, i18));
                                            }
                                        }
                                    }
                                    iMin = Math.min(length9, strSubstring2.length());
                                    if (r17Var == r17.u) {
                                        if (iMin >= 2) {
                                            z16 = true;
                                        }
                                    } else if (iMin % 2 == 1) {
                                        z16 = true;
                                    }
                                    length3 = str4.length();
                                    if (z16) {
                                        int i117 = i19 - length3;
                                        so2VarY = new so2(i117, i18 - length3, xcg.g1(i117, i19, xcg.g1(i18, i18 + length3, str3).toString()).toString());
                                    } else {
                                        so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i19, i18));
                                    }
                                }
                                ez1.b(je0Var3, gt5Var6, e4aVar2, hz1.Q0(so2VarY));
                                return woiVar2;
                            case 1:
                                bv7 bv7Var = (bv7) obj;
                                bv7Var.getClass();
                                c4h c4hVar4 = (c4h) e4aVar2.getValue();
                                c4hVar4.getClass();
                                so2 so2VarY2 = hz1.Y(c4hVar4);
                                z1d z1dVar2 = xo2.a;
                                String str5 = so2VarY2.a;
                                String str6 = bv7Var.q;
                                int i20 = so2VarY2.b;
                                int iZ0 = xcg.Z0(str5, '\n', i20 - 1, 4) + 1;
                                int i21 = so2VarY2.c;
                                int iT0 = xcg.T0(str5, '\n', i21, 4);
                                if (iT0 < 0) {
                                    iT0 = str5.length();
                                }
                                List<String> listL1 = xcg.l1(str5.substring(iZ0, iT0), new char[]{'\n'}, 6);
                                for (bv7 bv7Var2 : bv7.w) {
                                    if (bv7Var2 != bv7Var) {
                                        String str7 = bv7Var2.q;
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj2 : listL1) {
                                            if (((String) obj2).length() > 0) {
                                                arrayList2.add(obj2);
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            if (!arrayList2.isEmpty()) {
                                                int size2 = arrayList2.size();
                                                int i22 = 0;
                                                while (true) {
                                                    if (i22 < size2) {
                                                        Object obj3 = arrayList2.get(i22);
                                                        i22++;
                                                        woiVar = woiVar2;
                                                        if (edg.E0((String) obj3, str6, false)) {
                                                            woiVar2 = woiVar;
                                                        }
                                                    }
                                                }
                                            }
                                            woiVar = woiVar2;
                                            z15 = true;
                                            arrayList = new ArrayList(rl2.t0(listL1, 10));
                                            for (String strConcat : listL1) {
                                                if (z15) {
                                                    strConcat = xcg.f1(strConcat, str6);
                                                } else if (edg.E0(strConcat, str6, false)) {
                                                    if (edg.E0(strConcat, str7, false)) {
                                                        strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                    } else {
                                                        strConcat = str6.concat(strConcat);
                                                    }
                                                }
                                                arrayList.add(strConcat);
                                            }
                                            it = ql2.H0(arrayList).iterator();
                                            length4 = 0;
                                            while (it.hasNext()) {
                                                length4 += ((String) it.next()).length() + 1;
                                            }
                                            int i217 = length4 + iZ0;
                                            length5 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                            size = arrayList.size();
                                            length6 = 0;
                                            i17 = 0;
                                            while (i17 < size) {
                                                Object obj11 = arrayList.get(i17);
                                                i17++;
                                                length6 = ((String) obj11).length() + length6;
                                            }
                                            it2 = listL1.iterator();
                                            length7 = 0;
                                            while (it2.hasNext()) {
                                                length7 += ((String) it2.next()).length();
                                            }
                                            int i218 = length6 - length7;
                                            String strP8 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                            if (i20 != i21 || i20 > iZ0) {
                                                iZ0 = Math.max(iZ0, i20 + length5);
                                            }
                                            ez1.b(je0Var3, gt5Var6, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i217, i21 + i218)), strP8));
                                            return woiVar;
                                        }
                                        woiVar = woiVar2;
                                        z15 = false;
                                        arrayList = new ArrayList(rl2.t0(listL1, 10));
                                        while (r13.hasNext()) {
                                            if (z15) {
                                                strConcat = xcg.f1(strConcat, str6);
                                            } else if (edg.E0(strConcat, str6, false)) {
                                                if (edg.E0(strConcat, str7, false)) {
                                                    strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                } else {
                                                    strConcat = str6.concat(strConcat);
                                                }
                                            }
                                            arrayList.add(strConcat);
                                        }
                                        it = ql2.H0(arrayList).iterator();
                                        length4 = 0;
                                        while (it.hasNext()) {
                                            length4 += ((String) it.next()).length() + 1;
                                        }
                                        int i219 = length4 + iZ0;
                                        length5 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                        size = arrayList.size();
                                        length6 = 0;
                                        i17 = 0;
                                        while (i17 < size) {
                                            Object obj12 = arrayList.get(i17);
                                            i17++;
                                            length6 = ((String) obj12).length() + length6;
                                        }
                                        it2 = listL1.iterator();
                                        length7 = 0;
                                        while (it2.hasNext()) {
                                            length7 += ((String) it2.next()).length();
                                        }
                                        int i2110 = length6 - length7;
                                        String strP9 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                        if (i20 != i21) {
                                            iZ0 = Math.max(iZ0, i20 + length5);
                                        } else {
                                            iZ0 = Math.max(iZ0, i20 + length5);
                                        }
                                        ez1.b(je0Var3, gt5Var6, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i219, i21 + i2110)), strP9));
                                        return woiVar;
                                    }
                                }
                                vbd.m("Collection contains no element matching the predicate.");
                                return null;
                            default:
                                zl6 zl6Var = (zl6) obj;
                                zl6Var.getClass();
                                c4h c4hVar5 = (c4h) e4aVar2.getValue();
                                c4hVar5.getClass();
                                so2 so2VarY3 = hz1.Y(c4hVar5);
                                z1d z1dVar3 = xo2.a;
                                String str8 = zl6Var.q;
                                String strP10 = lra.p("<", str8, ">");
                                String strP11 = lra.p("</", str8, ">");
                                String str9 = so2VarY3.a;
                                int i2111 = so2VarY3.b;
                                String strSubstring3 = str9.substring(0, i2111);
                                int i2112 = so2VarY3.c;
                                String strSubstring4 = str9.substring(i2111, i2112);
                                String strSubstring5 = str9.substring(i2112);
                                ez1.b(je0Var3, gt5Var6, e4aVar2, hz1.Q0((edg.w0(strSubstring3, strP10, false) && edg.E0(strSubstring5, strP11, false)) ? new so2(i2111 - strP10.length(), i2112 - strP10.length(), lra.p(xcg.h1(strSubstring3, strP10), strSubstring4, xcg.f1(strSubstring5, strP11))) : new so2(strP10.length() + i2111, strP10.length() + i2112, bjb.q(strSubstring3, strP10, strSubstring4, strP11, strSubstring5))));
                                return woiVar2;
                        }
                    }
                };
                uu5Var2.t0(objT6);
            } else {
                final byte b8 = 2;
                objT6 = new gt5() { // from class: uo2
                    /* JADX WARN: Code duplicated, block: B:100:0x02f4  */
                    /* JADX WARN: Code duplicated, block: B:101:0x030f  */
                    /* JADX WARN: Code duplicated, block: B:117:0x016f A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:41:0x0149  */
                    /* JADX WARN: Code duplicated, block: B:43:0x0151  */
                    /* JADX WARN: Code duplicated, block: B:44:0x0156  */
                    /* JADX WARN: Code duplicated, block: B:46:0x015c  */
                    /* JADX WARN: Code duplicated, block: B:48:0x0162  */
                    /* JADX WARN: Code duplicated, block: B:49:0x016b  */
                    /* JADX WARN: Code duplicated, block: B:54:0x0182 A[LOOP:4: B:52:0x017c->B:54:0x0182, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:57:0x01ae A[LOOP:5: B:56:0x01ac->B:57:0x01ae, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:61:0x01c8 A[LOOP:6: B:59:0x01c2->B:61:0x01c8, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:65:0x01f5  */
                    /* JADX WARN: Code duplicated, block: B:93:0x02e3 A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:94:0x02e5  */
                    /* JADX WARN: Code duplicated, block: B:95:0x02e8  */
                    /* JADX WARN: Code duplicated, block: B:97:0x02ed  */
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        int iMin;
                        int length3;
                        woi woiVar;
                        boolean z15;
                        ArrayList arrayList;
                        Iterator it;
                        int length4;
                        int length5;
                        int size;
                        int length6;
                        int i17;
                        Iterator it2;
                        int length7;
                        byte b9 = b8;
                        woi woiVar2 = woi.a;
                        gt5 gt5Var6 = gt5Var;
                        je0 je0Var3 = je0Var2;
                        e4a e4aVar2 = e4aVar;
                        boolean z16 = false;
                        switch (b9) {
                            case 0:
                                r17 r17Var = (r17) obj;
                                r17Var.getClass();
                                c4h c4hVar3 = (c4h) e4aVar2.getValue();
                                c4hVar3.getClass();
                                so2 so2VarY = hz1.Y(c4hVar3);
                                z1d z1dVar = xo2.a;
                                int i18 = so2VarY.c;
                                String str3 = so2VarY.a;
                                int i19 = so2VarY.b;
                                String str4 = r17Var.q;
                                if (r17Var == r17.w) {
                                    k3b k3bVarA = xo2.a(so2VarY, i19);
                                    k3b k3bVarA2 = xo2.a(so2VarY, i18);
                                    if (k3bVarA != null) {
                                        if (k3bVarA.equals(k3bVarA2)) {
                                            int iIntValue = ((Number) k3bVarA.q).intValue();
                                            int iIntValue2 = ((Number) k3bVarA.t).intValue();
                                            so2VarY = new so2(Math.max(iIntValue, i19 - 9), Math.max(iIntValue, i18 - 9), xcg.g1(iIntValue, iIntValue + 9, xcg.g1(iIntValue2, iIntValue2 + 10, str3).toString()).toString());
                                        }
                                    } else if (k3bVarA2 == null) {
                                        so2VarY = xo2.b(so2VarY, "[spoiler]", "[/spoiler]", xo2.a.g(str3.substring(i19, i18), ""));
                                    }
                                } else {
                                    String strSubstring = str3.substring(0, i19);
                                    int length8 = strSubstring.length();
                                    while (true) {
                                        length8--;
                                        if (-1 < length8) {
                                            if (strSubstring.charAt(length8) != '*') {
                                                strSubstring = strSubstring.substring(length8 + 1);
                                            }
                                        }
                                    }
                                    int length9 = strSubstring.length();
                                    String strSubstring2 = str3.substring(i18);
                                    int length10 = strSubstring2.length();
                                    for (int i110 = 0; i110 < length10; i110++) {
                                        if (strSubstring2.charAt(i110) != '*') {
                                            strSubstring2 = strSubstring2.substring(0, i110);
                                            iMin = Math.min(length9, strSubstring2.length());
                                            if (r17Var == r17.u) {
                                                if (iMin >= 2) {
                                                    z16 = true;
                                                }
                                            } else if (iMin % 2 == 1) {
                                                z16 = true;
                                            }
                                            length3 = str4.length();
                                            if (z16) {
                                                int i117 = i19 - length3;
                                                so2VarY = new so2(i117, i18 - length3, xcg.g1(i117, i19, xcg.g1(i18, i18 + length3, str3).toString()).toString());
                                            } else {
                                                so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i19, i18));
                                            }
                                        }
                                    }
                                    iMin = Math.min(length9, strSubstring2.length());
                                    if (r17Var == r17.u) {
                                        if (iMin >= 2) {
                                            z16 = true;
                                        }
                                    } else if (iMin % 2 == 1) {
                                        z16 = true;
                                    }
                                    length3 = str4.length();
                                    if (z16) {
                                        int i118 = i19 - length3;
                                        so2VarY = new so2(i118, i18 - length3, xcg.g1(i118, i19, xcg.g1(i18, i18 + length3, str3).toString()).toString());
                                    } else {
                                        so2VarY = xo2.b(so2VarY, str4, r17Var.t, str3.substring(i19, i18));
                                    }
                                }
                                ez1.b(je0Var3, gt5Var6, e4aVar2, hz1.Q0(so2VarY));
                                return woiVar2;
                            case 1:
                                bv7 bv7Var = (bv7) obj;
                                bv7Var.getClass();
                                c4h c4hVar4 = (c4h) e4aVar2.getValue();
                                c4hVar4.getClass();
                                so2 so2VarY2 = hz1.Y(c4hVar4);
                                z1d z1dVar2 = xo2.a;
                                String str5 = so2VarY2.a;
                                String str6 = bv7Var.q;
                                int i20 = so2VarY2.b;
                                int iZ0 = xcg.Z0(str5, '\n', i20 - 1, 4) + 1;
                                int i21 = so2VarY2.c;
                                int iT0 = xcg.T0(str5, '\n', i21, 4);
                                if (iT0 < 0) {
                                    iT0 = str5.length();
                                }
                                List<String> listL1 = xcg.l1(str5.substring(iZ0, iT0), new char[]{'\n'}, 6);
                                for (bv7 bv7Var2 : bv7.w) {
                                    if (bv7Var2 != bv7Var) {
                                        String str7 = bv7Var2.q;
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj2 : listL1) {
                                            if (((String) obj2).length() > 0) {
                                                arrayList2.add(obj2);
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            if (!arrayList2.isEmpty()) {
                                                int size2 = arrayList2.size();
                                                int i22 = 0;
                                                while (true) {
                                                    if (i22 < size2) {
                                                        Object obj3 = arrayList2.get(i22);
                                                        i22++;
                                                        woiVar = woiVar2;
                                                        if (edg.E0((String) obj3, str6, false)) {
                                                            woiVar2 = woiVar;
                                                        }
                                                    }
                                                }
                                            }
                                            woiVar = woiVar2;
                                            z15 = true;
                                            arrayList = new ArrayList(rl2.t0(listL1, 10));
                                            for (String strConcat : listL1) {
                                                if (z15) {
                                                    strConcat = xcg.f1(strConcat, str6);
                                                } else if (edg.E0(strConcat, str6, false)) {
                                                    if (edg.E0(strConcat, str7, false)) {
                                                        strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                    } else {
                                                        strConcat = str6.concat(strConcat);
                                                    }
                                                }
                                                arrayList.add(strConcat);
                                            }
                                            it = ql2.H0(arrayList).iterator();
                                            length4 = 0;
                                            while (it.hasNext()) {
                                                length4 += ((String) it.next()).length() + 1;
                                            }
                                            int i219 = length4 + iZ0;
                                            length5 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                            size = arrayList.size();
                                            length6 = 0;
                                            i17 = 0;
                                            while (i17 < size) {
                                                Object obj12 = arrayList.get(i17);
                                                i17++;
                                                length6 = ((String) obj12).length() + length6;
                                            }
                                            it2 = listL1.iterator();
                                            length7 = 0;
                                            while (it2.hasNext()) {
                                                length7 += ((String) it2.next()).length();
                                            }
                                            int i2110 = length6 - length7;
                                            String strP9 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                            if (i20 != i21 || i20 > iZ0) {
                                                iZ0 = Math.max(iZ0, i20 + length5);
                                            }
                                            ez1.b(je0Var3, gt5Var6, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i219, i21 + i2110)), strP9));
                                            return woiVar;
                                        }
                                        woiVar = woiVar2;
                                        z15 = false;
                                        arrayList = new ArrayList(rl2.t0(listL1, 10));
                                        while (r13.hasNext()) {
                                            if (z15) {
                                                strConcat = xcg.f1(strConcat, str6);
                                            } else if (edg.E0(strConcat, str6, false)) {
                                                if (edg.E0(strConcat, str7, false)) {
                                                    strConcat = str6.concat(xcg.f1(strConcat, str7));
                                                } else {
                                                    strConcat = str6.concat(strConcat);
                                                }
                                            }
                                            arrayList.add(strConcat);
                                        }
                                        it = ql2.H0(arrayList).iterator();
                                        length4 = 0;
                                        while (it.hasNext()) {
                                            length4 += ((String) it.next()).length() + 1;
                                        }
                                        int i2111 = length4 + iZ0;
                                        length5 = ((String) ql2.K0(arrayList)).length() - ((String) ql2.K0(listL1)).length();
                                        size = arrayList.size();
                                        length6 = 0;
                                        i17 = 0;
                                        while (i17 < size) {
                                            Object obj13 = arrayList.get(i17);
                                            i17++;
                                            length6 = ((String) obj13).length() + length6;
                                        }
                                        it2 = listL1.iterator();
                                        length7 = 0;
                                        while (it2.hasNext()) {
                                            length7 += ((String) it2.next()).length();
                                        }
                                        int i2112 = length6 - length7;
                                        String strP10 = lra.p(str5.substring(0, iZ0), ql2.R0(arrayList, "\n", null, null, null, 62), str5.substring(iT0));
                                        if (i20 != i21) {
                                            iZ0 = Math.max(iZ0, i20 + length5);
                                        } else {
                                            iZ0 = Math.max(iZ0, i20 + length5);
                                        }
                                        ez1.b(je0Var3, gt5Var6, e4aVar2, new c4h(4, ual.c(iZ0, Math.max(i2111, i21 + i2112)), strP10));
                                        return woiVar;
                                    }
                                }
                                vbd.m("Collection contains no element matching the predicate.");
                                return null;
                            default:
                                zl6 zl6Var = (zl6) obj;
                                zl6Var.getClass();
                                c4h c4hVar5 = (c4h) e4aVar2.getValue();
                                c4hVar5.getClass();
                                so2 so2VarY3 = hz1.Y(c4hVar5);
                                z1d z1dVar3 = xo2.a;
                                String str8 = zl6Var.q;
                                String strP11 = lra.p("<", str8, ">");
                                String strP12 = lra.p("</", str8, ">");
                                String str9 = so2VarY3.a;
                                int i2113 = so2VarY3.b;
                                String strSubstring3 = str9.substring(0, i2113);
                                int i2114 = so2VarY3.c;
                                String strSubstring4 = str9.substring(i2113, i2114);
                                String strSubstring5 = str9.substring(i2114);
                                ez1.b(je0Var3, gt5Var6, e4aVar2, hz1.Q0((edg.w0(strSubstring3, strP11, false) && edg.E0(strSubstring5, strP12, false)) ? new so2(i2113 - strP11.length(), i2114 - strP11.length(), lra.p(xcg.h1(strSubstring3, strP11), strSubstring4, xcg.f1(strSubstring5, strP12))) : new so2(strP11.length() + i2113, strP11.length() + i2114, bjb.q(strSubstring3, strP11, strSubstring4, strP12, strSubstring5))));
                                return woiVar2;
                        }
                    }
                };
                uu5Var2.t0(objT6);
            }
            cz2Var2 = cz2Var4;
            f(z, z14, gt5Var4, gt5Var5, (gt5) objT6, cz2Var2, leg.J0(pr9Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), uu5Var2, ((i8 >> 6) & 14) | 1572864 | ((i8 >> 3) & 458752));
            uu5Var2.r(true);
            s0hVar2 = s0hVar5;
            sr9Var3 = sr9Var7;
        } else {
            uu5Var2.b0();
            sr9Var3 = sr9Var;
            s0hVar2 = s0hVarK;
        }
        cz2Var3 = cz2Var2;
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vo2(str, gt5Var, z, sr9Var3, sr9Var2, s0hVar2, cz2Var3, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a0(yb3 yb3Var, Object obj, Object obj2, ut5 ut5Var, ja3 ja3Var) throws Throwable {
        w32 w32Var;
        Object objC;
        Object objP;
        if (ja3Var instanceof w32) {
            w32Var = (w32) ja3Var;
            int i = w32Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                w32Var.z = i - Integer.MIN_VALUE;
            } else {
                w32Var = new w32(ja3Var);
            }
        } else {
            w32Var = new w32(ja3Var);
        }
        Object obj3 = w32Var.y;
        int i2 = w32Var.z;
        if (i2 != 0) {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj4 = w32Var.x;
            yb3 yb3Var2 = w32Var.w;
            try {
                d26.N(obj3);
                objC = obj4;
                yb3Var = yb3Var2;
                w7h.a(yb3Var, objC);
                return obj3;
            } catch (Throwable th) {
                objC = obj4;
                yb3Var = yb3Var2;
                th = th;
                w7h.a(yb3Var, objC);
                throw th;
            }
        }
        d26.N(obj3);
        objC = w7h.c(yb3Var, obj2);
        try {
            w32Var.v = obj;
            w32Var.w = yb3Var;
            w32Var.x = objC;
            w32Var.z = 1;
            g4g g4gVar = new g4g(w32Var, yb3Var);
            if (ut5Var == null) {
                objP = ayc.q0(ut5Var, obj, g4gVar);
            } else {
                bki.h(2, ut5Var);
                objP = ut5Var.p(obj, g4gVar);
            }
            obj3 = objP;
            Object obj5 = jc3.q;
            if (obj3 == obj5) {
                return obj5;
            }
            w7h.a(yb3Var, objC);
            return obj3;
        } catch (Throwable th2) {
            th = th2;
            w7h.a(yb3Var, objC);
            throw th;
        }
    }

    public static final void b(je0 je0Var, gt5 gt5Var, e4a e4aVar, c4h c4hVar) {
        b40 b40Var = c4hVar.a;
        if (!e77.i(b40Var.t, ((c4h) e4aVar.getValue()).a.t)) {
            je0Var.addLast(b40Var.t);
        }
        e4aVar.setValue(c4hVar);
        gt5Var.j(b40Var.t);
    }

    public static final rh3 c(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        return new rh3(new float[]{f2, f3, f4, f5, f6, f7, f8, f9});
    }

    public static final pu3 d(int i) {
        if (1 <= i && i < 8) {
            return (pu3) pu3.t.get(i - 1);
        }
        ds.g(bjb.C(i, "Expected ISO day-of-week number in 1..7, got "));
        return null;
    }

    public static final void e(o54 o54Var, et5 et5Var, gt5 gt5Var, ut5 ut5Var, ut5 ut5Var2, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        o54Var.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(1495824343);
        int i2 = i | (uu5Var.i(o54Var) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(ut5Var) ? 2048 : 1024) | (uu5Var.i(ut5Var2) ? 16384 : 8192) | (uu5Var.i(et5Var2) ? 131072 : 65536) | 1572864;
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            e4a e4aVarB = zsk.B(o54Var.p, uu5Var);
            boolean z = ((i2 & 112) == 32) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | ((57344 & i2) == 16384) | ((i2 & 458752) == 131072);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                l8g l8gVar = new l8g(et5Var, gt5Var, ut5Var, ut5Var2, et5Var2);
                uu5Var.t0(l8gVar);
                objT = l8gVar;
            }
            l8g l8gVar2 = (l8g) objT;
            x44 x44Var = (x44) e4aVarB.getValue();
            boolean zI = uu5Var.i(o54Var);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                un unVar = new un(1, o54Var, o54.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/profile/stats/DetailedStatsAction;)V", 0, (byte) 17);
                uu5Var.t0(unVar);
                objT2 = unVar;
            }
            pr9 pr9Var = pr9.q;
            c44.a(x44Var, (gt5) ((fu5) objT2), l8gVar2, pr9Var, uu5Var, 3072);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t34(o54Var, et5Var, gt5Var, ut5Var, ut5Var2, et5Var2, sr9Var2, i);
        }
    }

    public static final void f(final boolean z, boolean z2, gt5 gt5Var, final gt5 gt5Var2, final gt5 gt5Var3, cz2 cz2Var, final sr9 sr9Var, uu5 uu5Var, final int i) {
        int i2;
        final boolean z3;
        final gt5 gt5Var4;
        boolean z4;
        int i3;
        final cz2 cz2Var2 = cz2Var;
        uu5Var.k0(434071910);
        if ((i & 6) == 0) {
            i2 = (uu5Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(gt5Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(gt5Var3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.i(cz2Var2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 1048576 : 524288;
        }
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            qg1 qg1Var = xe8.E;
            ce0 ce0Var = jn4.a;
            xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarF);
            u03.d.getClass();
            uu5Var.m0();
            boolean z5 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z5) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            sr9 sr9VarC0 = bf3.c0(bvc.h(uu5Var, sr9VarF0, e00Var4, 1.0f, true), bf3.a0(uu5Var), false);
            xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var, 48);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarC0);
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
            jw6 jw6VarB = cs4.w;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Outlined.FormatBold", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVarI = tb2.i(15.6f, 10.79f);
                q6bVarI.e(0.97f, -0.67f, 1.65f, -1.77f, 1.65f, -2.79f);
                q6bVarI.e(0.0f, -2.26f, -1.75f, -4.0f, -4.0f, -4.0f);
                q6bVarI.h(7.0f, 4.0f);
                q6bVarI.o(14.0f);
                q6bVarI.g(7.04f);
                q6bVarI.e(2.09f, 0.0f, 3.71f, -1.7f, 3.71f, -3.79f);
                q6bVarI.e(0.0f, -1.52f, -0.86f, -2.82f, -2.15f, -3.42f);
                q6bVarI.c();
                q6bVarI.j(10.0f, 6.5f);
                q6bVarI.g(3.0f);
                q6bVarI.e(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
                q6bVarI.m(-0.67f, 1.5f, -1.5f, 1.5f);
                q6bVarI.g(-3.0f);
                q6bVarI.o(-3.0f);
                q6bVarI.c();
                q6bVarI.j(13.5f, 15.5f);
                q6bVarI.h(10.0f, 15.5f);
                q6bVarI.o(-3.0f);
                q6bVarI.g(3.5f);
                q6bVarI.e(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
                q6bVarI.m(-0.67f, 1.5f, -1.5f, 1.5f);
                q6bVarI.c();
                iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                cs4.w = jw6VarB;
            }
            jw6 jw6Var = jw6VarB;
            int i4 = i2 & 112;
            int i5 = 57344 & i2;
            int i6 = i2 & 896;
            boolean z6 = (i4 == 32) | (i5 == 16384) | (i6 == 256);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z6 || objT == jy1Var) {
                z3 = z2;
                gt5Var4 = gt5Var;
                final byte b2 = 0;
                objT = new et5() { // from class: wo2
                    @Override // defpackage.et5
                    public final Object b() {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        gt5 gt5Var5 = gt5Var4;
                        gt5 gt5Var6 = gt5Var3;
                        boolean z7 = z3;
                        switch (b3) {
                            case 0:
                                if (!z7) {
                                    gt5Var5.j(r17.u);
                                } else {
                                    gt5Var6.j(zl6.t);
                                }
                                break;
                            case 1:
                                if (!z7) {
                                    gt5Var5.j(r17.v);
                                } else {
                                    gt5Var6.j(zl6.u);
                                }
                                break;
                            default:
                                if (!z7) {
                                    gt5Var5.j(bv7.u);
                                } else {
                                    gt5Var6.j(zl6.v);
                                }
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var.t0(objT);
            } else {
                z3 = z2;
                gt5Var4 = gt5Var;
            }
            int i7 = (i2 << 6) & 896;
            g(jw6Var, R.string.comment_format_bold, z, (et5) objT, uu5Var, i7);
            jw6 jw6VarB2 = lt4.f;
            if (jw6VarB2 != null) {
                z4 = false;
            } else {
                iw6 iw6Var2 = new iw6("Outlined.FormatItalic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar2 = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(10.0f, 4.0f);
                q6bVar.o(3.0f);
                q6bVar.g(2.21f);
                q6bVar.i(-3.42f, 8.0f);
                q6bVar.f(6.0f);
                q6bVar.o(3.0f);
                q6bVar.g(8.0f);
                q6bVar.o(-3.0f);
                q6bVar.g(-2.21f);
                q6bVar.i(3.42f, -8.0f);
                q6bVar.f(18.0f);
                q6bVar.n(4.0f);
                q6bVar.g(-8.0f);
                q6bVar.c();
                z4 = false;
                iw6.a(iw6Var2, q6bVar.a, 0, h1gVar2);
                jw6VarB2 = iw6Var2.b();
                lt4.f = jw6VarB2;
            }
            boolean z7 = (i4 == 32 ? true : z4) | (i5 == 16384 ? true : z4) | (i6 == 256);
            Object objT2 = uu5Var.T();
            if (z7 || objT2 == jy1Var) {
                final byte b3 = 1;
                objT2 = new et5() { // from class: wo2
                    @Override // defpackage.et5
                    public final Object b() {
                        byte b4 = b3;
                        woi woiVar = woi.a;
                        gt5 gt5Var5 = gt5Var4;
                        gt5 gt5Var6 = gt5Var3;
                        boolean z8 = z3;
                        switch (b4) {
                            case 0:
                                if (!z8) {
                                    gt5Var5.j(r17.u);
                                } else {
                                    gt5Var6.j(zl6.t);
                                }
                                break;
                            case 1:
                                if (!z8) {
                                    gt5Var5.j(r17.v);
                                } else {
                                    gt5Var6.j(zl6.u);
                                }
                                break;
                            default:
                                if (!z8) {
                                    gt5Var5.j(bv7.u);
                                } else {
                                    gt5Var6.j(zl6.v);
                                }
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var.t0(objT2);
            }
            g(jw6VarB2, R.string.comment_format_italic, z, (et5) objT2, uu5Var, i7);
            h(0, uu5Var);
            jw6 jw6VarJ = nsh.j();
            boolean z8 = i6 == 256;
            Object objT3 = uu5Var.T();
            if (z8 || objT3 == jy1Var) {
                objT3 = new ab0(gt5Var4, (byte) 8);
                uu5Var.t0(objT3);
            }
            g(jw6VarJ, R.string.comment_format_spoiler, z, (et5) objT3, uu5Var, i7);
            h(0, uu5Var);
            if (z3) {
                i3 = 2048;
                uu5Var.i0(658625268);
                uu5Var.r(false);
            } else {
                uu5Var.i0(658397511);
                jw6 jw6VarB3 = dq4.e;
                if (jw6VarB3 == null) {
                    iw6 iw6Var3 = new iw6("AutoMirrored.Outlined.FormatListBulleted", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                    h1g h1gVar3 = new h1g(-72057594037927936L);
                    q6b q6bVarI2 = tb2.i(4.0f, 10.5f);
                    q6bVarI2.e(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
                    q6bVarI2.m(0.67f, 1.5f, 1.5f, 1.5f);
                    q6bVarI2.m(1.5f, -0.67f, 1.5f, -1.5f);
                    q6bVarI2.m(-0.67f, -1.5f, -1.5f, -1.5f);
                    q6bVarI2.c();
                    q6bVarI2.j(4.0f, 4.5f);
                    q6bVarI2.e(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
                    q6bVarI2.l(3.17f, 7.5f, 4.0f, 7.5f);
                    q6bVarI2.l(5.5f, 6.83f, 5.5f, 6.0f);
                    q6bVarI2.l(4.83f, 4.5f, 4.0f, 4.5f);
                    q6bVarI2.c();
                    q6bVarI2.j(4.0f, 16.5f);
                    q6bVarI2.e(-0.83f, 0.0f, -1.5f, 0.68f, -1.5f, 1.5f);
                    q6bVarI2.m(0.68f, 1.5f, 1.5f, 1.5f);
                    q6bVarI2.m(1.5f, -0.68f, 1.5f, -1.5f);
                    q6bVarI2.m(-0.67f, -1.5f, -1.5f, -1.5f);
                    q6bVarI2.c();
                    q6bVarI2.j(7.0f, 19.0f);
                    q6bVarI2.g(14.0f);
                    q6bVarI2.o(-2.0f);
                    ee6.o(q6bVarI2, 7.0f, 17.0f, 2.0f);
                    cg5.B(q6bVarI2, 7.0f, 13.0f, 14.0f, -2.0f);
                    ee6.o(q6bVarI2, 7.0f, 11.0f, 2.0f);
                    q6bVarI2.j(7.0f, 5.0f);
                    q6bVarI2.o(2.0f);
                    q6bVarI2.g(14.0f);
                    cg5.x(q6bVarI2, 21.0f, 5.0f, 7.0f, 5.0f);
                    iw6.a(iw6Var3, q6bVarI2.a, 0, h1gVar3);
                    jw6VarB3 = iw6Var3.b();
                    dq4.e = jw6VarB3;
                }
                jw6 jw6Var2 = jw6VarB3;
                i3 = 2048;
                boolean z9 = (i2 & 7168) == 2048;
                Object objT4 = uu5Var.T();
                if (z9 || objT4 == jy1Var) {
                    objT4 = new ab0(gt5Var2, (byte) 9);
                    uu5Var.t0(objT4);
                }
                i7 = i7;
                g(jw6Var2, R.string.comment_format_bullets, z, (et5) objT4, uu5Var, i7);
                uu5Var.r(false);
            }
            jw6 jw6VarT = gq4.T();
            boolean z10 = (i4 == 32) | (i5 == 16384) | ((i2 & 7168) == i3);
            Object objT5 = uu5Var.T();
            if (z10 || objT5 == jy1Var) {
                final byte b4 = 2;
                objT5 = new et5() { // from class: wo2
                    @Override // defpackage.et5
                    public final Object b() {
                        byte b5 = b4;
                        woi woiVar = woi.a;
                        gt5 gt5Var5 = gt5Var2;
                        gt5 gt5Var6 = gt5Var3;
                        boolean z11 = z3;
                        switch (b5) {
                            case 0:
                                if (!z11) {
                                    gt5Var5.j(r17.u);
                                } else {
                                    gt5Var6.j(zl6.t);
                                }
                                break;
                            case 1:
                                if (!z11) {
                                    gt5Var5.j(r17.v);
                                } else {
                                    gt5Var6.j(zl6.u);
                                }
                                break;
                            default:
                                if (!z11) {
                                    gt5Var5.j(bv7.u);
                                } else {
                                    gt5Var6.j(zl6.v);
                                }
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var.t0(objT5);
            }
            g(jw6VarT, R.string.comment_format_quote, z, (et5) objT5, uu5Var, i7);
            uu5Var.r(true);
            if (cz2Var == null) {
                uu5Var.i0(-1600852977);
                uu5Var.r(false);
                cz2Var2 = cz2Var;
            } else {
                uu5Var.i0(641096242);
                cz2Var2 = cz2Var;
                fk2.t((i2 >> 15) & 14, cz2Var2, uu5Var, false);
            }
            uu5Var.r(true);
        } else {
            z3 = z2;
            gt5Var4 = gt5Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final boolean z11 = z3;
            final gt5 gt5Var5 = gt5Var4;
            f0dVarW.d = new ut5() { // from class: to2
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ez1.f(z, z11, gt5Var5, gt5Var2, gt5Var3, cz2Var2, sr9Var, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void g(jw6 jw6Var, int i, boolean z, et5 et5Var, uu5 uu5Var, int i2) {
        int i3;
        uu5Var.k0(1428044753);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.g(jw6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.e(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.i(et5Var) ? 2048 : 1024;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            ick.g(et5Var, null, z, null, null, null, ul8.N(-1505876877, new a50(jw6Var, i, z), uu5Var), uu5Var, ((i3 >> 9) & 14) | 1572864 | (i3 & 896), 58);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new dk0(jw6Var, i, z, et5Var, i2, (byte) 1);
        }
    }

    public static final void h(int i, uu5 uu5Var) {
        uu5Var.k0(1507659477);
        byte b2 = 2;
        if (uu5Var.Y(i & 1, i != 0)) {
            tn1.a(0, uu5Var, v76.w(ttf.h(ttf.t(leg.H0(pr9.q, 4.0f, 0.0f, 2), 1.0f), 20.0f), ((pl8) uu5Var.k(sl8.a)).a.B, qt.e));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new oo2(i, b2);
        }
    }

    public static final sg5 i(sg5 sg5Var, yb3 yb3Var) {
        return ((sg5Var instanceof x8e) || (sg5Var instanceof xca)) ? sg5Var : new xq(sg5Var, yb3Var);
    }

    public static final void j(god godVar, float f2, float f3, float f4, float f5, float f6) {
        godVar.e((((float) Math.cos(Z(f5))) * f4) + f2, (((float) Math.sin(Z(f5))) * f4) + f3);
        godVar.a(f2, f3, f4, f5, f6);
    }

    public static final float k(float f2) {
        float fSin = (float) Math.sin(zsk.t(f2, 0.0f, 1.0f) * 3.1415927f);
        if (fSin < 0.0f) {
            return 0.0f;
        }
        return fSin;
    }

    public static final float l(float f2) {
        float fSin = (float) Math.sin(zsk.t(f2, 0.0f, 1.0f) * 3.1415927f);
        if (fSin < 0.0f) {
            return 0.0f;
        }
        return fSin;
    }

    public static final long m(rt6 rt6Var) {
        rt6Var.getClass();
        int i = 1;
        int[] iArr = new int[1];
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        int i2 = 0;
        while (i2 < 8) {
            int i3 = 0;
            while (i3 < 8) {
                Bitmap bitmap = ((hv) rt6Var).a;
                rt6.a(rt6Var, iArr, (bitmap.getWidth() * ((i3 << 1) + i)) / 16, (bitmap.getHeight() * ((i2 << 1) + 1)) / 16, 96);
                int i4 = iArr[0];
                j += (long) ((i4 >> 16) & 255);
                j2 += (long) ((i4 >> 8) & 255);
                j3 += (long) (i4 & 255);
                i3++;
                i = 1;
            }
            i2++;
            i = 1;
        }
        return (((long) ((int) (j / 64))) << 16) | 4278190080L | (((long) ((int) (j2 / 64))) << 8) | ((long) ((int) (j3 / 64)));
    }

    public static final gc2 n(sc2 sc2Var, wv0 wv0Var) {
        sc2Var.getClass();
        wv0Var.getClass();
        int iOrdinal = wv0Var.ordinal();
        if (iOrdinal == 0) {
            return sc2Var.d;
        }
        if (iOrdinal == 1) {
            return sc2Var.e;
        }
        if (iOrdinal == 2) {
            return sc2Var.f;
        }
        if (iOrdinal == 3) {
            return sc2Var.g;
        }
        qp3.c();
        return null;
    }

    public static final e4a o(c3a c3aVar, uu5 uu5Var) {
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = tl8.B(Boolean.FALSE);
            uu5Var.t0(objT);
        }
        e4a e4aVar = (e4a) objT;
        boolean zG = uu5Var.g(c3aVar);
        Object objT2 = uu5Var.T();
        if (zG || objT2 == jy1Var) {
            objT2 = new vg4(c3aVar, e4aVar, null, (byte) 0);
            uu5Var.t0(objT2);
        }
        jn4.h((ut5) objT2, uu5Var, c3aVar);
        return e4aVar;
    }

    /* JADX WARN: Failed to calculate best type for var: r57v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r57v0 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r57v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r57v0 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:820)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r57v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r57v0 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v10 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v10 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v10 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v10 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:820)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v10 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v24 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v24 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v24 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v24 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:820)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v24 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v25 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v25 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:820)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v25 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v27 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v27 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v27 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v27 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:820)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v27 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v36 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v36 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v36 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v36 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v36 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v36 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v36 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v36 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:820)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v36 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v36 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v38 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v38 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v38 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v38 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v39 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v39 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v39 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v39 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v40 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v40 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v40 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v40 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v41 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v41 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v41 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v41 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v8 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v8 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v8 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v8 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:820)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v8 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v9 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v9 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v9 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v9 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:820)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v9 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r57v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r57v0 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r57v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r57v0 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:820)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r57v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r57v0 ??, new type: hod
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v6, types: [byte] */
    /* JADX WARN: Type inference failed for: r41v0 */
    /* JADX WARN: Type inference failed for: r41v2 */
    /* JADX WARN: Type inference failed for: r41v3 */
    /* JADX WARN: Type inference failed for: r41v4 */
    /* JADX WARN: Type inference failed for: r57v0, types: [hod] */
    /* JADX WARN: Type inference failed for: r5v10, types: [hod] */
    /* JADX WARN: Type inference failed for: r5v24, types: [hod] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v27, types: [hod] */
    /* JADX WARN: Type inference failed for: r5v36, types: [hod] */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v8, types: [hod] */
    /* JADX WARN: Type inference failed for: r5v9, types: [hod] */
    public static final void p(float f2, int i, hod hodVar) {
        float f3;
        char c2;
        byte b2;
        int i2;
        int i3;
        int i4;
        ?? r41;
        ?? r5;
        float f4;
        float f5;
        Float fValueOf = Float.valueOf(1.0f);
        ArrayList arrayList = hodVar.b;
        Float fValueOf2 = Float.valueOf(0.0f);
        byte b3 = 0;
        float fC = k2g.C(f2, 0, 6);
        mt0 mt0Var = hodVar.a;
        int iB = B(mt0Var);
        int iF0 = dbg.f0(0.55f, iB, -1);
        float fZ = fC < 0.78f ? k2g.z(fC / 0.78f) : 1.0f - k2g.z((fC - 0.78f) / 0.14f);
        float fM = k2g.M(fC, 0.82f, 0.12f);
        float fD = b3.d(f2, 0.5f, 0.5f, 3, 4);
        int i5 = -1;
        hod.i(hodVar, -12960182, dbg.d0(-12960182), 1.6f, null, new a12((byte) 29), 24);
        hod.g(hodVar, dbg.I(-12960182), 0.0f, null, new w12((byte) 28), 6);
        hod.x(hodVar, -15395300, 0.9f, 0.8f, null, new w12(b3), 8);
        hod.i(hodVar, -14539732, -15724266, 1.2f, null, new w12((hod) hodVar), 24);
        byte b4 = 0;
        hod.x(hodVar, -10854288, 1.0f, 0.0f, null, new w12((byte) 2), 12);
        float f6 = (2.0f * fD) + 12.0f;
        ?? r6 = hodVar;
        ht0 ht0VarH = r6.h(50.0f, 91.0f, f6, 1.0f, iB);
        god godVar = new god(r6);
        godVar.f(50.0f, 91.0f, f6, f6);
        arrayList.add(new du0(godVar.c(), iB, 0.0f, (fD * 0.4f) + 0.6f, ht0VarH));
        int i6 = 2;
        byte b5 = 3;
        byte b6 = 4;
        float f7 = 50.0f;
        hod.i(r6, -14013130, -15724266, 1.2f, null, new w12((byte) 3), 24);
        int i7 = 1;
        byte b7 = 5;
        float f8 = 4.2f;
        ht0 ht0VarL = r6.l(50.0f, 91.0f, 4.2f, fValueOf2, -1, Float.valueOf(0.5f), Integer.valueOf(iF0), fValueOf, Integer.valueOf(iB));
        god godVar2 = new god(r6);
        godVar2.f(50.0f, 91.0f, 4.2f, 4.2f);
        arrayList.add(new du0(godVar2.c(), iF0, 0.0f, (fD * 0.25f) + 0.75f, ht0VarL));
        int[] iArr = {-1, 1};
        int i8 = 0;
        ?? r7 = r6;
        while (i8 < i6) {
            int i9 = iArr[i8];
            float f9 = (i9 * 30.0f) + f7;
            byte b8 = b7;
            float f10 = f8;
            int i10 = i7;
            int i11 = i8;
            int[] iArr2 = iArr;
            hod.i(r7, -9538170, dbg.d0(-9538170), 1.5f, null, new r30(f9, i9, b6), 24);
            if (i9 == i10) {
                hod.g(hodVar, dbg.I(-9538170), 0.0f, null, new x12(f9, b4), 6);
            } else {
                hod.g(hodVar, dbg.B(-1, 0.35f), 0.0f, null, new x12(f9, b5), 6);
            }
            hod.x(hodVar, dbg.d0(-9538170), 0.9f, 0.85f, null, new r30(f9, i9, b8), 8);
            ?? r8 = hodVar;
            hod.x(r8, dbg.f0(0.3f, iB, -1), 1.3f, (fD * 0.5f) + 0.45f, null, new r30(f9, i9, (byte) 6), 8);
            b7 = b8;
            i7 = i10;
            iArr = iArr2;
            f8 = f10;
            f7 = 50.0f;
            b4 = 0;
            b5 = 3;
            b6 = 4;
            i6 = 2;
            i8 = i11 + 1;
            r7 = r8;
        }
        byte b9 = b7;
        float f11 = f8;
        int i12 = i7;
        r7.r();
        r7.n(k2g.V(f2, i12, 4) * 0.8f, 50.0f, 76.0f);
        int i13 = -601017;
        int i14 = 8;
        dbg.G(r7, new float[]{22.0f, 56.0f, 14.0f, 44.0f, 20.0f, 38.0f, 11.0f, 26.0f, 25.0f, 25.0f, 21.0f, 10.0f, 36.0f, 19.0f, 40.0f, 3.0f, 50.0f, 17.0f, 60.0f, 3.0f, 64.0f, 19.0f, 79.0f, 10.0f, 75.0f, 25.0f, 89.0f, 26.0f, 80.0f, 38.0f, 86.0f, 44.0f, 78.0f, 56.0f, 72.0f, 42.0f, 28.0f, 42.0f}, -601017, 1.0f, 8);
        dbg.H(r7, 50.0f);
        float fH = k2g.H(f2);
        float fU = 1.0f - (k2g.u(f2) * 0.94f);
        int[] iArr3 = {-1, i12};
        int i15 = 0;
        ?? r9 = r7;
        ?? r13 = i12;
        while (i15 < 2) {
            int i16 = iArr3[i15];
            float f12 = (i16 * 11.5f) + 50.0f;
            if (i == r13 || i == 9 || (i == 2 && i16 == r13)) {
                b2 = b9;
                i2 = i14;
                i3 = i13;
                i4 = i15;
                r41 = r13;
                r5 = hodVar;
                hod.x(r5, -15988208, 1.9f, 0.0f, null, new x12(f12, (byte) 11), 12);
            } else {
                if (i != 4) {
                    f4 = (i == b9 || i == i14) ? 0.62f : 1.0f;
                } else {
                    f4 = 0.45f;
                }
                if (i != 3) {
                    f5 = i != 6 ? 1.0f : 1.06f;
                } else {
                    f5 = 1.1f;
                }
                b2 = b9;
                float f13 = (1.3f * fH) + f12;
                r9.r();
                r9.s(1.0f, f4 * fU, f12, (6.0f * f5) + 54.0f);
                float f14 = f5;
                i2 = 8;
                hod.g(r9, -15461864, 0.0f, null, new z02(f12, i16, f5, (byte) r13), 6);
                Integer numValueOf = Integer.valueOf(dbg.f0(0.55f, -15846, i5));
                Float fValueOf3 = Float.valueOf(0.55f);
                Integer numValueOf2 = Integer.valueOf(dbg.f0(0.5f, -15846, -5226486));
                Number[] numberArr = new Number[6];
                numberArr[0] = fValueOf2;
                numberArr[r13] = numValueOf;
                numberArr[2] = fValueOf3;
                numberArr[3] = -15846;
                numberArr[4] = fValueOf;
                numberArr[b2] = numValueOf2;
                ht0 ht0VarL2 = r9.l(f13, 55.2f, f14 * f11, numberArr);
                god godVar3 = new god(r9);
                godVar3.f(f13, (f14 * 1.2f) + 54.0f, 3.8f * f14, 4.8f * f14);
                arrayList.add(new du0(godVar3.c(), -15846, 0.0f, 0.9f, ht0VarL2));
                i4 = i15;
                r41 = r13 == true ? 1 : 0;
                i3 = -601017;
                hod.e(r9, f13, (f14 * 1.4f) + 54.0f, 1.5f * f14, f14 * 2.4f, -15594488, 0.0f, null, 96);
                if (i == 6) {
                    hod.v(hodVar, f13 - 0.4f, 54.6f, ((k2g.V(f2, 3, 4) * 0.25f) + 0.85f) * 2.4f, -1, 0.0f, null, 240);
                } else {
                    hod.b(hodVar, f13 - 1.4f, 52.8f, 1.1f, -1, 0.95f, null, 32);
                }
                r5 = hodVar;
                hod.g(r5, -15988208, 0.0f, null, new z02(f12, i16, f14, (byte) 2), 6);
                hodVar.m();
            }
            i15 = i4 + 1;
            fValueOf = fValueOf;
            r13 = r41;
            b9 = b2;
            i14 = i2;
            fH = fH;
            i13 = i3;
            i5 = -1;
            r9 = r5;
        }
        byte b10 = b9;
        float f15 = fH;
        int i17 = i13;
        ?? r42 = r13;
        Float f16 = fValueOf;
        dbg.D(45.0f, f2, i == 0 ? i14 : i, -4679126, r9);
        float f17 = f15 * 0.5f;
        r9.k(f17 + 52.0f, 60.8f, f17 + 51.0f, 62.0f, 0.9f, 0.8f, dbg.X(mt0Var));
        if (i == 0) {
            hodVar.k(47.0f, 67.0f, 53.0f, 67.0f, 1.1f, 1.0f, dbg.X(mt0Var));
            c2 = 3;
            f3 = 50.0f;
        } else {
            f3 = 50.0f;
            c2 = 3;
            u6e.d0((f15 * 0.6f) + 50.0f, 66.5f, 3.2f, f2, i, dbg.X(mt0Var), hodVar);
        }
        float[] fArr = {78.0f, 52.0f, 73.0f, 44.0f, 70.0f, 52.0f, 66.0f, 38.0f, 60.0f, 47.0f, 56.0f, 36.0f, 50.0f, 49.0f, 45.0f, 36.0f, 40.0f, 47.0f, 34.0f, 38.0f, 30.0f, 52.0f, 27.0f, 44.0f, 22.0f, 52.0f};
        float[] fArrCopyOf = Arrays.copyOf(new float[]{22.0f, 38.0f, 30.0f, 22.0f, 50.0f, 16.0f, 70.0f, 22.0f, 78.0f, 38.0f}, 36);
        System.arraycopy(fArr, r33, fArrCopyOf, 10, 26);
        hod.p(hodVar, fArrCopyOf, 0.8f, i17, 0.0f, null, 24);
        hod.x(hodVar, dbg.d0(i17), 1.6f, 0.0f, null, new y02(fArr, (byte) 12), 12);
        dbg.Z(50.0f, 44.0f, 21.0f, 212.0f, 300.0f, 0.9f, -1832, 6, hodVar);
        u6e.c0(hodVar, f3, 26.0f, i, f2);
        hodVar.m();
        float f18 = (1.6f * fM) + 80.0f;
        hod.i(hodVar, -12960182, dbg.d0(-12960182), 1.5f, null, new x12(f18, (byte) 14), 24);
        float f19 = f18 - 3.0f;
        float f20 = (6.0f * fM) + (9.0f * fZ) + 10.0f;
        ht0 ht0VarH2 = hodVar.h(82.0f, f19, f20, 1.0f, iB);
        god godVar4 = new god(hodVar);
        godVar4.f(82.0f, f19, f20, f20);
        arrayList.add(new du0(godVar4.c(), iB, 0.0f, (0.45f * fZ) + 0.55f, ht0VarH2));
        hodVar.r();
        hodVar.s(1.3f, r42, 82.0f, 7.0f + f18);
        hod.i(hodVar, -13618370, -15855852, 1.1f, null, new x12(f18, (byte) 15), 24);
        hod.x(hodVar, -8617068, 0.8f, 0.9f, null, new x12(f18, (byte) 16), 8);
        float f21 = f18 - r29;
        float f22 = fZ + 3.4f;
        Float fValueOf4 = Float.valueOf(0.6f);
        Integer numValueOf3 = Integer.valueOf(iF0);
        Integer numValueOf4 = Integer.valueOf(iB);
        Number[] numberArr2 = new Number[6];
        numberArr2[0] = fValueOf2;
        numberArr2[r42 == true ? 1 : 0] = -1;
        numberArr2[2] = fValueOf4;
        numberArr2[c2] = numValueOf3;
        numberArr2[4] = f16;
        numberArr2[b10] = numValueOf4;
        ht0 ht0VarL3 = hodVar.l(82.0f, f21, f22, numberArr2);
        god godVar5 = new god(hodVar);
        godVar5.f(82.0f, f21, f22, f22);
        arrayList.add(new du0(godVar5.c(), iF0, 0.0f, (0.4f * fZ) + 0.6f, ht0VarL3));
        hodVar.m();
        hod.x(hodVar, dbg.f0(0.5f, iB, -1), 1.2f, fM * 0.9f, null, new x12(f18, (byte) 17), 8);
    }

    public static int q(Editable editable, int i, int i2) {
        int length = editable.length();
        if (i < 0 || length < i || i2 < 0) {
            return -1;
        }
        while (true) {
            boolean z = false;
            while (i2 != 0) {
                i--;
                if (i < 0) {
                    return !z ? 0 : -1;
                }
                char cCharAt = editable.charAt(i);
                if (z) {
                    if (!Character.isHighSurrogate(cCharAt)) {
                        return -1;
                    }
                    i2--;
                } else if (!Character.isSurrogate(cCharAt)) {
                    i2--;
                } else {
                    if (Character.isHighSurrogate(cCharAt)) {
                        return -1;
                    }
                    z = true;
                }
            }
            return i;
        }
    }

    public static int r(Editable editable, int i, int i2) {
        int length = editable.length();
        if (i < 0 || length < i || i2 < 0) {
            return -1;
        }
        while (true) {
            boolean z = false;
            while (i2 != 0) {
                if (i >= length) {
                    if (z) {
                        return -1;
                    }
                    return length;
                }
                char cCharAt = editable.charAt(i);
                if (z) {
                    if (!Character.isLowSurrogate(cCharAt)) {
                        return -1;
                    }
                    i2--;
                    i++;
                } else if (!Character.isSurrogate(cCharAt)) {
                    i2--;
                    i++;
                } else {
                    if (Character.isLowSurrogate(cCharAt)) {
                        return -1;
                    }
                    i++;
                    z = true;
                }
            }
            return i;
        }
    }

    public static j14 s(a14 a14Var) {
        return new j14(0L, a14Var.z(d26.P(0L)));
    }

    public static final jw6 t() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(9.0f, 16.17f));
        arrayList.add(new w6b(4.83f, 12.0f));
        arrayList.add(new e7b(-1.42f, 1.41f));
        arrayList.add(new w6b(9.0f, 19.0f));
        arrayList.add(new w6b(21.0f, 7.0f));
        arrayList.add(new e7b(-1.41f, -1.41f));
        arrayList.add(t6b.c);
        iw6.a(iw6Var, arrayList, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 u() {
        jw6 jw6Var = a;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.CheckCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 2.0f);
        q6bVarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        q6bVarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        q6bVarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        q6bVarI.l(17.52f, 2.0f, 12.0f, 2.0f);
        q6bVarI.c();
        q6bVarI.j(10.0f, 17.0f);
        q6bVarI.i(-5.0f, -5.0f);
        q6bVarI.i(1.41f, -1.41f);
        q6bVarI.h(10.0f, 14.17f);
        q6bVarI.i(7.59f, -7.59f);
        q6bVarI.h(19.0f, 8.0f);
        q6bVarI.i(-9.0f, 9.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        a = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 v() {
        jw6 jw6Var = c;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Cloud", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 6.0f);
        q6bVarI.e(2.62f, 0.0f, 4.88f, 1.86f, 5.39f, 4.43f);
        q6bVarI.i(0.3f, 1.5f);
        q6bVarI.i(1.53f, 0.11f);
        q6bVarI.e(1.56f, 0.1f, 2.78f, 1.41f, 2.78f, 2.96f);
        q6bVarI.e(0.0f, 1.65f, -1.35f, 3.0f, -3.0f, 3.0f);
        q6bVarI.f(6.0f);
        q6bVarI.e(-2.21f, 0.0f, -4.0f, -1.79f, -4.0f, -4.0f);
        q6bVarI.e(0.0f, -2.05f, 1.53f, -3.76f, 3.56f, -3.97f);
        q6bVarI.i(1.07f, -0.11f);
        q6bVarI.i(0.5f, -0.95f);
        q6bVarI.d(8.08f, 7.14f, 9.94f, 6.0f, 12.0f, 6.0f);
        q6bVarI.k(0.0f, -2.0f);
        q6bVarI.d(9.11f, 4.0f, 6.6f, 5.64f, 5.35f, 8.04f);
        q6bVarI.d(2.34f, 8.36f, 0.0f, 10.91f, 0.0f, 14.0f);
        q6bVarI.e(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        q6bVarI.g(13.0f);
        q6bVarI.e(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        q6bVarI.e(0.0f, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f);
        q6bVarI.d(18.67f, 6.59f, 15.64f, 4.0f, 12.0f, 4.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        c = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 w() {
        jw6 jw6Var = e;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.DataUsage", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(13.0f, 2.05f);
        q6bVar.o(3.03f);
        q6bVar.e(3.39f, 0.49f, 6.0f, 3.39f, 6.0f, 6.92f);
        q6bVar.e(0.0f, 0.9f, -0.18f, 1.75f, -0.48f, 2.54f);
        q6bVar.i(2.6f, 1.53f);
        q6bVar.e(0.56f, -1.24f, 0.88f, -2.62f, 0.88f, -4.07f);
        q6bVar.e(0.0f, -5.18f, -3.95f, -9.45f, -9.0f, -9.95f);
        q6bVar.c();
        q6bVar.j(12.0f, 19.0f);
        q6bVar.e(-3.87f, 0.0f, -7.0f, -3.13f, -7.0f, -7.0f);
        q6bVar.e(0.0f, -3.53f, 2.61f, -6.43f, 6.0f, -6.92f);
        q6bVar.n(2.05f);
        q6bVar.e(-5.06f, 0.5f, -9.0f, 4.76f, -9.0f, 9.95f);
        q6bVar.e(0.0f, 5.52f, 4.47f, 10.0f, 9.99f, 10.0f);
        q6bVar.e(3.31f, 0.0f, 6.24f, -1.61f, 8.06f, -4.09f);
        q6bVar.i(-2.6f, -1.53f);
        q6bVar.d(16.17f, 17.98f, 14.21f, 19.0f, 12.0f, 19.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        e = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 x() {
        jw6 jw6Var = f;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Delete", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(16.0f, 9.0f);
        q6bVar.o(10.0f);
        q6bVar.f(8.0f);
        q6bVar.n(9.0f);
        q6bVar.g(8.0f);
        q6bVar.k(-1.5f, -6.0f);
        q6bVar.g(-5.0f);
        q6bVar.i(-1.0f, 1.0f);
        q6bVar.f(5.0f);
        q6bVar.o(2.0f);
        q6bVar.g(14.0f);
        q6bVar.n(4.0f);
        q6bVar.g(-3.5f);
        q6bVar.i(-1.0f, -1.0f);
        q6bVar.c();
        q6bVar.j(18.0f, 7.0f);
        q6bVar.f(6.0f);
        q6bVar.o(12.0f);
        q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVar.g(8.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVar.n(7.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        f = jw6VarB;
        return jw6VarB;
    }

    public static float y(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return ul4.b(edgeEffect);
        }
        return 0.0f;
    }

    public static final jw6 z() {
        jw6 jw6Var = g;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Download", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(19.0f, 9.0f);
        q6bVar.g(-4.0f);
        q6bVar.h(15.0f, 3.0f);
        q6bVar.h(9.0f, 3.0f);
        q6bVar.o(6.0f);
        q6bVar.h(5.0f, 9.0f);
        tb2.B(q6bVar, 7.0f, 7.0f, 7.0f, -7.0f);
        q6bVar.j(11.0f, 11.0f);
        q6bVar.h(11.0f, 5.0f);
        q6bVar.g(2.0f);
        q6bVar.o(6.0f);
        q6bVar.g(1.17f);
        q6bVar.h(12.0f, 13.17f);
        cg5.x(q6bVar, 9.83f, 11.0f, 11.0f, 11.0f);
        cg5.B(q6bVar, 5.0f, 18.0f, 14.0f, 2.0f);
        q6bVar.h(5.0f, 20.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        g = jw6VarB;
        return jw6VarB;
    }
}
