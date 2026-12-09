package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class p6h {
    public static final cn2 a = dn2.c(-219507188563968L, -4294967296L, -59341548789170176L, -4294967296L, -219507188563968L, -59341548789170176L, -4294967296L, -56233182172807168L, -4294967296L, -22323728176119808L, 0, -59341548789170176L, -4294967296L, -64710545671979008L, -4294967296L, -62449915405533184L, -4294967296L, -59341548789170176L, -22323728176119808L, 0, 0, 0, 0, 0, 0, 0, -62449915405533184L, -59341548789170176L, -56233182172807168L, -62449915405533184L, -64710545671979008L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1073218560, 65528);
    public static final cn2 b = dn2.f(-219507188563968L, -4294967296L, -5651579961081856L, -62449915405533184L, -219507188563968L, -5651579961081856L, -62449915405533184L, -9607682927362048L, -62449915405533184L, -40126191524380672L, 0, -5651579961081856L, -62449915405533184L, -4294967296L, -62449915405533184L, -2260634561413120L, -62449915405533184L, -5651579961081856L, -51711921639915520L, 0, 0, 0, 0, 0, 0, 0, -2260634561413120L, -5651579961081856L, -9607682927362048L, -2260634561413120L, -4294967296L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1073218560, 65528);
    public static final cn2 c = dn2.c(-219507188563968L, -4294967296L, -66406018371813376L, -4294967296L, -219507188563968L, -66406018371813376L, -4294967296L, -64710545671979008L, -4294967296L, -22323728176119808L, 0, -66406018371813376L, -4294967296L, -72057594037927936L, -4294967296L, -72057594037927936L, -4294967296L, -66406018371813376L, -22323728176119808L, -66406018371813376L, 0, 0, 0, 0, 0, -64710545671979008L, -69231806204870656L, -66406018371813376L, -64710545671979008L, -69231806204870656L, -72057594037927936L, -72057594037927936L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 535823360, 65520);
    public static final hc2 d;
    public static final hc2 e;
    public static final hc2 f;
    public static final zk4 g;
    public static final zk4 h;

    static {
        long jT = bf3.t(-219507188563968L, -62449915405533184L, true);
        long jT2 = bf3.t(-219507188563968L, -2260634561413120L, false);
        long jT3 = bf3.t(-219507188563968L, -72057594037927936L, true);
        d = new hc2(-4294967296L, -22323728176119808L, -59341548789170176L, -4294967296L, -62449915405533184L, -4294967296L, -22323728176119808L, -40126191524380672L, jT, bf3.s(-219507188563968L, jT, true), true);
        e = new hc2(-62449915405533184L, -40126191524380672L, -5651579961081856L, -62449915405533184L, -4294967296L, -62449915405533184L, -40126191524380672L, -27410146275622912L, jT2, bf3.s(-219507188563968L, jT2, false), false);
        f = new hc2(-4294967296L, -22323728176119808L, -66406018371813376L, -4294967296L, -62449915405533184L, -4294967296L, -22323728176119808L, -40126191524380672L, -219507188563968L, jT3, bf3.s(-219507188563968L, jT3, true), true, true);
        byte b2 = 1;
        g = new zk4(new w9e((byte) 23), b2);
        h = new zk4(new w9e((byte) 24), b2);
    }

    public static final void a(q6h q6hVar, i4 i4Var, wv0 wv0Var, j7a j7aVar, y95 y95Var, cz2 cz2Var, uu5 uu5Var, int i) {
        cz2 cz2Var2;
        q6h q6hVar2;
        k3b k3bVar;
        uu5Var.k0(-1862782718);
        int i2 = i | (uu5Var.e(q6hVar == null ? -1 : q6hVar.ordinal()) ? 4 : 2) | (uu5Var.e(i4Var == null ? -1 : i4Var.ordinal()) ? 32 : 16) | (uu5Var.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 256 : 128) | (uu5Var.e(j7aVar != null ? j7aVar.ordinal() : -1) ? 2048 : 1024) | (uu5Var.i(y95Var) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            q6h q6hVar3 = q6h.x;
            q6h q6hVar4 = q6h.u;
            if (q6hVar == q6hVar3) {
                uu5Var.i0(1112840210);
                q6hVar2 = (((Configuration) uu5Var.k(st.a)).uiMode & 48) == 32 ? q6h.v : q6hVar4;
                uu5Var.r(false);
            } else {
                uu5Var.i0(1112921895);
                uu5Var.r(false);
                q6hVar2 = q6hVar;
            }
            Context context = (Context) uu5Var.k(st.b);
            byte b2 = 1;
            boolean zE = uu5Var.e(q6hVar2.ordinal()) | ((i2 & 112) == 32) | ((i2 & 896) == 256) | uu5Var.g(context) | uu5Var.g(y95Var);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zE || objT == jy1Var) {
                boolean z = q6hVar2 != q6hVar4;
                boolean z2 = q6hVar2 == q6h.w;
                if (i4Var != i4.v || Build.VERSION.SDK_INT < 31) {
                    boolean z3 = z;
                    int iOrdinal = q6hVar2.ordinal();
                    if (iOrdinal != 0) {
                        k3bVar = iOrdinal != 2 ? new k3b(a, d) : new k3b(c, f);
                    } else {
                        k3bVar = new k3b(b, e);
                    }
                    cn2 cn2Var = (cn2) k3bVar.q;
                    hc2 hc2Var = (hc2) k3bVar.t;
                    ArrayList arrayList = j4.a;
                    i4Var.getClass();
                    wv0Var.getClass();
                    f4 f4VarH0 = gq4.h0(i4Var, wv0Var, z3, y95Var);
                    cn2 cn2VarA = cn2.a(cn2Var, f4VarH0.a << 32, f4VarH0.b << 32, -4, 65535);
                    long j = cn2VarA.a;
                    long jT = bf3.t(j, cn2VarA.p, z3);
                    long jR = bf3.r(j, cn2VarA.r, z3);
                    long jS = bf3.s(j, jT, z3);
                    long j2 = hc2Var.a;
                    long j3 = hc2Var.b;
                    long j4 = hc2Var.c;
                    long j5 = hc2Var.d;
                    long j6 = hc2Var.e;
                    long j7 = hc2Var.f;
                    long j8 = hc2Var.g;
                    long j9 = hc2Var.h;
                    if ((6399 & 512) != 0) {
                        jT = hc2Var.j;
                    }
                    long j10 = jT;
                    long j11 = (6399 & 1024) != 0 ? hc2Var.k : jS;
                    boolean z4 = hc2Var.l;
                    boolean z5 = hc2Var.m;
                    hc2Var.getClass();
                    objT = new k3b(cn2VarA, new hc2(j2, j3, j4, j5, j6, j7, j8, j9, jR, j10, j11, z4, z5));
                } else {
                    cn2 cn2VarX = z ? yy1.X(context) : yy1.Y(context);
                    if (z2) {
                        cn2VarX = cn2.a(cn2VarX, 0L, 0L, 536174591, 65520);
                    }
                    cn2 cn2Var2 = cn2VarX;
                    long j12 = cn2Var2.a;
                    ArrayList arrayList2 = j4.a;
                    long jT2 = bf3.t(j12, cn2Var2.p, z);
                    long j13 = cn2Var2.q;
                    long j14 = cn2Var2.s;
                    objT = new k3b(cn2Var2, new hc2(j13, j14, cn2Var2.r, j13, cn2Var2.p, j13, j14, wl2.c(0.6f, j14), bf3.r(j12, cn2Var2.r, z), jT2, bf3.s(j12, jT2, z), z, z2));
                }
                uu5Var.t0(objT);
            } else {
                jy1Var = jy1Var;
            }
            k3b k3bVar2 = (k3b) objT;
            cn2 cn2Var3 = (cn2) k3bVar2.q;
            hc2 hc2Var2 = (hc2) k3bVar2.t;
            View view = (View) uu5Var.k(st.f);
            Object objT2 = uu5Var.T();
            Object obj = jy1Var;
            if (objT2 == obj) {
                objT2 = new s9g();
                uu5Var.t0(objT2);
            }
            s9g s9gVar = (s9g) objT2;
            if (view.isInEditMode()) {
                uu5Var.i0(1114358528);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1113495550);
                boolean zI = uu5Var.i(view) | uu5Var.g(hc2Var2);
                Object objT3 = uu5Var.T();
                if (zI || objT3 == obj) {
                    objT3 = new ma0((Object) view, (Object) hc2Var2, (Object) s9gVar, (byte) 12);
                    uu5Var.t0(objT3);
                }
                jn4.p((et5) objT3, uu5Var);
                u9g.a(view, !hc2Var2.l, s9gVar, uu5Var, 384);
                uu5Var.r(false);
            }
            boolean zH = uu5Var.h(hc2Var2.l);
            Object objT4 = uu5Var.T();
            if (zH || objT4 == obj) {
                objT4 = new w16(hc2Var2.l);
                uu5Var.t0(objT4);
            }
            ggc[] ggcVarArr = {g.a(hc2Var2), x16.a.a((w16) objT4), u9g.a.a(s9gVar), h.a(y95Var)};
            cz2Var2 = cz2Var;
            ick.d(ggcVarArr, ul8.N(-287792062, new sl3(cn2Var3, j7aVar, cz2Var2, b2), uu5Var), uu5Var, 48);
        } else {
            cz2Var2 = cz2Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0((Object) q6hVar, (Object) i4Var, (Object) wv0Var, (Object) j7aVar, (Object) y95Var, (Object) cz2Var2, i, (byte) 29);
        }
    }
}
