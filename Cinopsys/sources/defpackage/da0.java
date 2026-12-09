package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.core.database.db.CinopsysDatabase;
import com.cinopsys.movieshows.core.database.db.ModerationDatabase;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class da0 implements jgc {
    public final /* synthetic */ byte q = 0;
    public short t;
    public Object u;

    /* JADX WARN: Multi-variable type inference failed */
    public da0(fa0 fa0Var, int i) {
        fa0Var.getClass();
        this.u = fa0Var;
        this.t = i;
    }

    private final Object a() {
        Object w44Var;
        Object ph9Var;
        ea0 ea0Var = (ea0) this.u;
        wv0 wv0Var = ea0Var.b;
        fa0 fa0Var = ea0Var.a;
        short s = this.t;
        switch (s / 25) {
            case 0:
                return c();
            case 1:
                return f();
            case 2:
                short s2 = this.t;
                ea0 ea0Var2 = (ea0) this.u;
                da3 da3Var = ea0Var2.d;
                wv0 wv0Var2 = ea0Var2.b;
                fa0 fa0Var2 = ea0Var2.a;
                switch (s2) {
                    case 50:
                        w44Var = new w44(ea0Var2.b, (mv9) ea0Var2.j.b(), (wu4) ea0Var2.h.b(), (ate) ea0Var2.k.b(), (ew5) ea0Var2.u.b(), (yg3) ea0Var2.t.b(), (stb) ea0Var2.w.b(), (w1j) ea0Var2.y.b(), (gw0) fa0Var2.J0.getValue(), (ac3) ea0Var2.z.b());
                        return w44Var;
                    case 51:
                        return new a6a((hg7) fa0Var2.E.getValue());
                    case 52:
                        return new vv3(wv0Var2, (Map) ea0Var2.h0.b());
                    case 53:
                        return new of9((ph9) ea0Var2.e2.getValue(), da3Var);
                    case 54:
                        ph9Var = new ph9((ff9) ea0Var2.R.getValue(), (vd6) ea0Var2.H.getValue(), (ok2) ea0Var2.l.b(), (m45) ea0Var2.m.b(), (aea) ea0Var2.n.b(), (ob8) ea0Var2.v.b(), (jbb) ea0Var2.F.b(), (mv9) ea0Var2.j.b(), (ate) ea0Var2.k.b(), (wu4) ea0Var2.h.b(), (yia) fa0Var2.J.getValue(), (ca0) fa0Var2.G3.getValue(), ea0Var2.d);
                        return ph9Var;
                    case 55:
                        Context context = (Context) fa0Var2.c.b();
                        da3 da3Var2 = ea0Var2.d;
                        n61 n61Var = (n61) fa0Var2.r.getValue();
                        s77 s77Var = (s77) fa0Var2.D.getValue();
                        n61Var.getClass();
                        s77Var.getClass();
                        pe8 pe8Var = new pe8();
                        pe8Var.q = n61Var;
                        pe8Var.t = s77Var;
                        w44Var = new f41(context, da3Var2, pe8Var, (hri) fa0Var2.j3.getValue(), (l98) ea0Var2.y0.getValue(), (s98) ea0Var2.x0.getValue(), (ce5) fa0Var2.h3.getValue());
                        return w44Var;
                    case 56:
                        return new yr2((gr2) ea0Var2.b2.getValue());
                    case 57:
                        w44Var = new gr2(ea0Var2.b, (dvh) ea0Var2.X1.getValue(), (hyh) ea0Var2.Y1.getValue(), (qn8) fa0Var2.G2.getValue(), (dfh) fa0Var2.H2.getValue(), (fih) fa0Var2.I2.getValue(), (oej) ea0Var2.Z1.getValue(), (z2k) ea0Var2.a2.getValue(), (doi) fa0Var2.J2.getValue(), (bq2) fa0Var2.g2.getValue());
                        return w44Var;
                    case 58:
                        return new z2k((rcj) fa0Var2.z1.getValue());
                    case 59:
                        w44Var = new oej((vdj) fa0Var2.C1.getValue(), (rcj) fa0Var2.z1.getValue(), (b4k) ea0Var2.b0.getValue(), (mbj) fa0Var2.b0.getValue(), (CinopsysDatabase) fa0Var2.l.getValue());
                        return w44Var;
                    case 60:
                        dvh dvhVar = (dvh) ea0Var2.X1.getValue();
                        ne4 ne4Var = fa0Var2.k1;
                        ne4Var.getClass();
                        return new hyh(dvhVar, ne4Var);
                    case 61:
                        return new dvh((b2i) ea0Var2.e0.b(), (obi) ea0Var2.K.b(), (wuh) ea0Var2.W1.getValue(), (i9a) fa0Var2.m0.getValue());
                    case 62:
                        wv0 wv0Var3 = ea0Var2.b;
                        ne4 ne4Var2 = fa0Var2.n1;
                        ne4Var2.getClass();
                        ne4 ne4Var3 = fa0Var2.k1;
                        ne4Var3.getClass();
                        w44Var = new wuh(wv0Var3, ne4Var2, ne4Var3, (jq2) ea0Var2.c1.b(), (utg) ea0Var2.r.b(), (rud) ea0Var2.o.b(), (wu4) ea0Var2.h.b(), (pti) ea0Var2.U0.b(), (mv9) ea0Var2.j.b(), (ate) ea0Var2.k.b(), (bug) ea0Var2.D.getValue(), (jph) fa0Var2.i1.getValue(), (lth) fa0Var2.a0.getValue(), (qb9) ea0Var2.I.b(), (ha7) fa0Var2.o0.getValue());
                        return w44Var;
                    case 63:
                        return new i8k((ibg) ea0Var2.U1.b());
                    case 64:
                        return new ibg((w1j) ea0Var2.y.b(), (l0f) fa0Var2.U.getValue(), (ac3) ea0Var2.z.b());
                    case 65:
                        return new g7k((w6j) ea0Var2.n0.getValue());
                    case 66:
                        return new m62(ea0Var2.b, (d82) ea0Var2.R1.getValue(), (o72) fa0Var2.u.getValue(), (gui) ea0Var2.i1.b(), (ew0) fa0Var2.W0.getValue());
                    case 67:
                        ph9Var = new d82(ea0Var2.b, ea0Var2.H1.q, (o72) fa0Var2.u.getValue(), (bug) ea0Var2.D.getValue(), (gw0) fa0Var2.J0.getValue(), (ate) ea0Var2.k.b(), (mv9) ea0Var2.j.b(), (v2j) ea0Var2.m0.getValue());
                        return ph9Var;
                    case 68:
                        w44Var = new w62(ea0Var2.b, (Context) fa0Var2.c.b(), (o72) fa0Var2.u.getValue(), (bzc) fa0Var2.n.getValue(), (jk3) ea0Var2.g.b(), (hg7) fa0Var2.E.getValue());
                        return w44Var;
                    case 69:
                        return new x7k((Context) fa0Var2.c.b(), da3Var, (bsh) fa0Var2.d3.getValue(), (wb0) ea0Var2.O1.getValue());
                    case 70:
                        return new wb0((Context) fa0Var2.c.b(), (sb0) ea0Var2.N1.getValue());
                    case 71:
                        return new sb0(wv0Var2, (z6c) ea0Var2.M1.getValue());
                    case 72:
                        w44Var = new z6c(ea0Var2.b, (mv9) ea0Var2.j.b(), (ate) ea0Var2.k.b(), (wu4) ea0Var2.h.b(), (sc6) ea0Var2.i.b(), (l0f) fa0Var2.U.getValue(), (qba) fa0Var2.d0.getValue());
                        return w44Var;
                    case 73:
                        return new ig7(wv0Var2, da3Var, (hg7) fa0Var2.E.getValue(), (cd9) ea0Var2.J.getValue());
                    case 74:
                        w44Var = new z37(ea0Var2.b, new pe8((Context) fa0Var2.c.b(), (byte) 2), ea0Var2.d, (v8e) ea0Var2.J1.getValue(), (zsg) fa0Var2.g.getValue(), ea0Var2.H1.q, (gw0) fa0Var2.J0.getValue());
                        return w44Var;
                    default:
                        ds.r(bjb.n("Unexpected SwitchingProvider id: ", s2));
                        return null;
                }
            case 3:
                return k();
            case 4:
                return l();
            case 5:
                switch (s) {
                    case 125:
                        CinopsysDatabase cinopsysDatabase = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase.getClass();
                        return cinopsysDatabase.r();
                    case 126:
                        return new jjj((n2k) fa0Var.G1.getValue(), (yy0) ea0Var.M.getValue(), (zsg) fa0Var.g.getValue(), (q0b) ea0Var.l0.getValue(), (mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (m45) ea0Var.m.b(), (xqj) ea0Var.G0.getValue(), (jbb) ea0Var.F.b(), (rcj) fa0Var.z1.getValue());
                    case 127:
                        return new nhj((n2k) fa0Var.G1.getValue(), (mlj) ea0Var.H0.getValue(), (xqj) ea0Var.G0.getValue(), (l6k) fa0Var.c3.getValue(), (ha7) fa0Var.o0.getValue());
                    case 128:
                        return new mlj((rkj) ea0Var.F0.getValue(), (xqj) ea0Var.G0.getValue(), (yy0) ea0Var.M.getValue(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (mv9) ea0Var.j.b(), (sc6) ea0Var.i.b(), (aea) ea0Var.n.b(), (m45) ea0Var.m.b(), (w1j) ea0Var.y.b(), (zsg) fa0Var.g.getValue(), (ikj) ea0Var.E0.getValue());
                    case 129:
                        return new xqj((n2k) fa0Var.G1.getValue(), (v2k) fa0Var.b3.getValue(), (yy0) ea0Var.M.getValue(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (mv9) ea0Var.j.b(), (sc6) ea0Var.i.b(), (aea) ea0Var.n.b());
                    case 130:
                        return new rkj((n2k) fa0Var.G1.getValue(), (v2k) fa0Var.b3.getValue(), (l6k) fa0Var.c3.getValue(), (yy0) ea0Var.M.getValue(), (ikj) ea0Var.E0.getValue(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (mv9) ea0Var.j.b(), (w1j) ea0Var.y.b());
                    case 131:
                        return new ikj((utg) ea0Var.r.b(), (l6k) fa0Var.c3.getValue());
                    case 132:
                        CinopsysDatabase cinopsysDatabase2 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase2.getClass();
                        return cinopsysDatabase2.w();
                    case 133:
                        return new d5e((ate) ea0Var.k.b(), (mv9) ea0Var.j.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (ok2) ea0Var.l.b(), (m45) ea0Var.m.b(), (sc6) ea0Var.i.b(), (w1j) ea0Var.y.b(), (ob8) ea0Var.v.b(), (utg) ea0Var.r.b(), (bug) ea0Var.D.getValue(), (j4e) fa0Var.W2.getValue(), (wmf) ea0Var.B0.getValue(), (gw0) fa0Var.J0.getValue(), (t4f) fa0Var.V.getValue(), (rza) fa0Var.U2.getValue());
                    case 134:
                        return new wmf((m6f) fa0Var.M0.getValue(), (ate) ea0Var.k.b(), (mv9) ea0Var.j.b());
                    case 135:
                        return new uva(ea0Var.b, new vp9((CinopsysDatabase) ea0Var.f.b()), (mmg) ea0Var.z0.b(), (wu4) ea0Var.h.b(), (mua) fa0Var.X1.getValue(), (zsg) fa0Var.g.getValue(), (k9f) ea0Var.q.getValue(), (jt8) fa0Var.e.getValue());
                    case 136:
                        CinopsysDatabase cinopsysDatabase3 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase3.getClass();
                        return cinopsysDatabase3.O();
                    case 137:
                        return new l98((Context) fa0Var.c.b(), (n61) fa0Var.r.getValue(), (s98) ea0Var.x0.getValue());
                    case 138:
                        return new s98(wv0Var, (Context) fa0Var.c.b(), (g71) ea0Var.w0.getValue(), (n61) fa0Var.r.getValue());
                    case 139:
                        return new g71((CinopsysDatabase) ea0Var.f.b(), (Map) fa0Var.V1.b(), (bl3) ea0Var.t0.b(), (vc8) fa0Var.F.getValue(), (d98) ea0Var.s0.b(), (wfe) fa0Var.S.getValue(), (zsg) fa0Var.g.getValue(), (fc0) fa0Var.b2.getValue(), (p41) fa0Var.J1.getValue(), (nck) ea0Var.v0.b(), (ock) fa0Var.U0.getValue());
                    case 140:
                        return new nck((Context) fa0Var.c.b());
                    case 141:
                        return new ui3(wv0Var, (bl3) ea0Var.t0.b(), (ate) ea0Var.k.b(), ea0Var.d);
                    case 142:
                        return new d98((Context) fa0Var.c.b(), (vc8) fa0Var.F.getValue(), (pub) fa0Var.M.getValue());
                    case 143:
                        return new xl0((mth) fa0Var.e1.getValue(), (jph) fa0Var.i1.getValue(), (i8j) ea0Var.q0.getValue(), (pae) fa0Var.t0.getValue(), (i9a) fa0Var.m0.getValue(), (gbb) fa0Var.H1.getValue());
                    case 144:
                        zsg zsgVar = (zsg) fa0Var.g.getValue();
                        CinopsysDatabase cinopsysDatabase4 = (CinopsysDatabase) fa0Var.k.getValue();
                        cinopsysDatabase4.getClass();
                        mmg mmgVarO = cinopsysDatabase4.O();
                        CinopsysDatabase cinopsysDatabase5 = (CinopsysDatabase) fa0Var.l.getValue();
                        cinopsysDatabase5.getClass();
                        return new i8j(zsgVar, mmgVarO, cinopsysDatabase5.O(), (cof) fa0Var.f.getValue(), (jt8) fa0Var.e.getValue(), (fr7) fa0Var.t2.getValue(), (j4e) fa0Var.W2.getValue());
                    case 145:
                        return new ap9(ea0Var.b, (Map) ea0Var.h0.b(), (mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (sc6) ea0Var.i.b(), (wu4) ea0Var.h.b(), (rud) ea0Var.o.b(), (lxc) ea0Var.k0.getValue(), (x7j) ea0Var.o0.getValue(), (w6j) ea0Var.n0.getValue(), (q0e) ea0Var.P.getValue(), (k9f) ea0Var.q.getValue(), (nv4) ea0Var.p.b(), (v2j) ea0Var.m0.getValue(), (ll2) ea0Var.E.getValue(), (k65) ea0Var.G.getValue(), (vd6) ea0Var.H.getValue(), (ok2) ea0Var.l.b(), (m45) ea0Var.m.b(), (gw0) fa0Var.J0.getValue(), (kfa) ea0Var.i0.getValue(), (aea) ea0Var.n.b(), (t4f) fa0Var.V.getValue());
                    case 146:
                        wv0 wv0Var4 = ea0Var.b;
                        mv9 mv9Var = (mv9) ea0Var.j.b();
                        ate ateVar = (ate) ea0Var.k.b();
                        utg utgVar = (utg) ea0Var.r.b();
                        bug bugVar = (bug) ea0Var.D.getValue();
                        ne4 ne4Var4 = ea0Var.j0;
                        ne4Var4.getClass();
                        ahd ahdVar = (ahd) ea0Var.s.b();
                        jhh jhhVar = (jhh) ea0Var.C.getValue();
                        bsh bshVar = (bsh) fa0Var.d3.getValue();
                        q0e q0eVar = (q0e) ea0Var.P.getValue();
                        ne4 ne4Var5 = ea0Var.R;
                        ne4Var5.getClass();
                        return new x7j(wv0Var4, mv9Var, ateVar, utgVar, bugVar, ne4Var4, ahdVar, jhhVar, bshVar, q0eVar, ne4Var5, (mua) fa0Var.X1.getValue());
                    case 147:
                        wv0 wv0Var5 = ea0Var.b;
                        mv9 mv9Var2 = (mv9) ea0Var.j.b();
                        ate ateVar2 = (ate) ea0Var.k.b();
                        rud rudVar = (rud) ea0Var.o.b();
                        wu4 wu4Var = (wu4) ea0Var.h.b();
                        sc6 sc6Var = (sc6) ea0Var.i.b();
                        utg utgVar2 = (utg) ea0Var.r.b();
                        bug bugVar2 = (bug) ea0Var.D.getValue();
                        ew0 ew0Var = (ew0) fa0Var.W0.getValue();
                        gw0 gw0Var = (gw0) fa0Var.J0.getValue();
                        ne4 ne4Var6 = ea0Var.j0;
                        ne4Var6.getClass();
                        jgc jgcVar = ea0Var.K;
                        jgcVar.getClass();
                        zj7 ne4Var7 = jgcVar instanceof zj7 ? (zj7) jgcVar : new ne4(jgcVar);
                        ahd ahdVar2 = (ahd) ea0Var.s.b();
                        l0f l0fVar = (l0f) fa0Var.U.getValue();
                        jhh jhhVar2 = (jhh) ea0Var.C.getValue();
                        v2j v2jVar = (v2j) ea0Var.m0.getValue();
                        vd6 vd6Var = (vd6) ea0Var.H.getValue();
                        q0e q0eVar2 = (q0e) ea0Var.P.getValue();
                        bsh bshVar2 = (bsh) fa0Var.d3.getValue();
                        ne4 ne4Var8 = ea0Var.R;
                        ne4Var8.getClass();
                        ne4 ne4Var9 = ea0Var.c0;
                        ne4Var9.getClass();
                        return new w6j(wv0Var5, mv9Var2, ateVar2, rudVar, wu4Var, sc6Var, utgVar2, bugVar2, ew0Var, gw0Var, ne4Var6, ne4Var7, ahdVar2, l0fVar, jhhVar2, v2jVar, vd6Var, q0eVar2, bshVar2, ne4Var8, ne4Var9, (mua) fa0Var.X1.getValue(), (w7) ea0Var.B.getValue());
                    case 148:
                        return new v2j(ea0Var.b, (ydi) fa0Var.n1.getValue(), (w1j) ea0Var.y.b(), (mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (wu4) ea0Var.h.b(), (rud) ea0Var.o.b(), (utg) ea0Var.r.b(), (ahd) ea0Var.s.b(), (h4d) fa0Var.l2.getValue(), (zsg) fa0Var.g.getValue(), (q0b) ea0Var.l0.getValue(), (t0d) fa0Var.V2.getValue(), (ac3) ea0Var.z.b());
                    case 149:
                        return new q0b((utg) ea0Var.r.b(), (w1j) ea0Var.y.b(), (rza) fa0Var.U2.getValue(), ea0Var.b, (zsg) fa0Var.g.getValue());
                    default:
                        ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                        return null;
                }
            case 6:
                return t();
            case 7:
                switch (s) {
                    case 175:
                        return new obi((x9i) fa0Var.k1.getValue(), (zmh) fa0Var.a1.getValue(), (hhi) fa0Var.r2.getValue(), (nd3) fa0Var.y.getValue(), (ld8) fa0Var.Q1.getValue(), (ac3) ea0Var.z.b(), (wu4) ea0Var.h.b(), (ha7) fa0Var.o0.getValue());
                    case 176:
                        return new cd9(ea0Var.b, (qb9) ea0Var.I.b(), (mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (zmh) fa0Var.a1.getValue(), (ydi) fa0Var.n1.getValue(), (hg7) fa0Var.E.getValue(), (nd3) fa0Var.y.getValue(), (ld8) fa0Var.Q1.getValue(), (zsg) fa0Var.g.getValue(), (bsh) fa0Var.d3.getValue(), (gw0) fa0Var.J0.getValue(), (ac3) fa0Var.m.getValue());
                    case 177:
                        CinopsysDatabase cinopsysDatabase6 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase6.getClass();
                        return cinopsysDatabase6.y();
                    case 178:
                        return new vd6(ea0Var.b, (sc6) ea0Var.i.b(), (utg) ea0Var.r.b(), (mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (bug) ea0Var.D.getValue(), (ydi) fa0Var.n1.getValue(), (gw0) fa0Var.J0.getValue(), new bg2((byte) 7), (ac3) ea0Var.z.b(), (bsh) fa0Var.d3.getValue(), (mua) fa0Var.X1.getValue(), (w7) ea0Var.B.getValue());
                    case 179:
                        return new k65(ea0Var.b, (m45) ea0Var.m.b(), (mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (jbb) ea0Var.F.b(), (x9i) fa0Var.k1.getValue(), (utg) ea0Var.r.b(), (bug) ea0Var.D.getValue(), (gw0) fa0Var.J0.getValue(), (ahd) ea0Var.s.b(), (bsh) fa0Var.d3.getValue(), (h4d) fa0Var.l2.getValue(), (mua) fa0Var.X1.getValue());
                    case 180:
                        CinopsysDatabase cinopsysDatabase7 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase7.getClass();
                        return cinopsysDatabase7.D();
                    case 181:
                        return new ll2(ea0Var.b, (mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (wu4) ea0Var.h.b(), (utg) ea0Var.r.b(), (ok2) ea0Var.l.b(), (bug) ea0Var.D.getValue(), (gw0) fa0Var.J0.getValue(), (ahd) ea0Var.s.b(), (jhh) ea0Var.C.getValue(), (bsh) fa0Var.d3.getValue(), (mua) fa0Var.X1.getValue());
                    case 182:
                        return new bug(ea0Var.b, (utg) ea0Var.r.b(), (ew0) fa0Var.W0.getValue(), (gw0) fa0Var.J0.getValue(), (zsg) fa0Var.g.getValue());
                    case 183:
                        zmh zmhVar = (zmh) fa0Var.a1.getValue();
                        y2j y2jVar = (y2j) ea0Var.x.b();
                        yg3 yg3Var = (yg3) ea0Var.t.b();
                        ew5 ew5Var = (ew5) ea0Var.u.b();
                        stb stbVar = (stb) ea0Var.w.b();
                        ahd ahdVar3 = (ahd) ea0Var.s.b();
                        ate ateVar3 = (ate) ea0Var.k.b();
                        mv9 mv9Var3 = (mv9) ea0Var.j.b();
                        CinopsysDatabase cinopsysDatabase8 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase8.getClass();
                        t0a t0aVarB = cinopsysDatabase8.B();
                        CinopsysDatabase cinopsysDatabase9 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase9.getClass();
                        return new jhh(zmhVar, y2jVar, yg3Var, ew5Var, stbVar, ahdVar3, ateVar3, mv9Var3, t0aVarB, cinopsysDatabase9.Q(), (ob8) ea0Var.v.b(), (nd3) fa0Var.y.getValue(), (h4d) fa0Var.l2.getValue(), (ld8) fa0Var.Q1.getValue(), ea0Var.d, (w7) ea0Var.B.getValue());
                    case 184:
                        return new w7((t8) ea0Var.A.b(), (l0f) fa0Var.U.getValue(), ea0Var.d, (mpi) fa0Var.i3.getValue(), (ce5) fa0Var.h3.getValue(), (csb) fa0Var.L.getValue());
                    case 185:
                        mv9 mv9Var4 = (mv9) ea0Var.j.b();
                        wu4 wu4Var2 = (wu4) ea0Var.h.b();
                        ate ateVar4 = (ate) ea0Var.k.b();
                        w1j w1jVar = (w1j) ea0Var.y.b();
                        CinopsysDatabase cinopsysDatabase10 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase10.getClass();
                        return new t8(mv9Var4, wu4Var2, ateVar4, w1jVar, cinopsysDatabase10.j(), (l0f) fa0Var.U.getValue(), (ac3) ea0Var.z.b());
                    case 186:
                        ay3 ay3Var = xc4.a;
                        return gx3.u;
                    case 187:
                        CinopsysDatabase cinopsysDatabase11 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase11.getClass();
                        return cinopsysDatabase11.U();
                    case 188:
                        CinopsysDatabase cinopsysDatabase12 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase12.getClass();
                        return cinopsysDatabase12.V();
                    case 189:
                        CinopsysDatabase cinopsysDatabase13 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase13.getClass();
                        return cinopsysDatabase13.F();
                    case 190:
                        CinopsysDatabase cinopsysDatabase14 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase14.getClass();
                        return cinopsysDatabase14.x();
                    case 191:
                        CinopsysDatabase cinopsysDatabase15 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase15.getClass();
                        return cinopsysDatabase15.t();
                    case 192:
                        CinopsysDatabase cinopsysDatabase16 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase16.getClass();
                        return cinopsysDatabase16.n();
                    case 193:
                        CinopsysDatabase cinopsysDatabase17 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase17.getClass();
                        return new ahd(cinopsysDatabase17);
                    case 194:
                        CinopsysDatabase cinopsysDatabase18 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase18.getClass();
                        return cinopsysDatabase18.P();
                    case 195:
                        return new k9f((m6f) fa0Var.M0.getValue());
                    case 196:
                        return new nv4((zmh) fa0Var.a1.getValue());
                    case 197:
                        CinopsysDatabase cinopsysDatabase19 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase19.getClass();
                        return cinopsysDatabase19.I();
                    case 198:
                        CinopsysDatabase cinopsysDatabase20 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase20.getClass();
                        return cinopsysDatabase20.C();
                    case 199:
                        CinopsysDatabase cinopsysDatabase21 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase21.getClass();
                        return cinopsysDatabase21.q();
                    default:
                        ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                        return null;
                }
            case 8:
                switch (s) {
                    case 200:
                        CinopsysDatabase cinopsysDatabase22 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase22.getClass();
                        return cinopsysDatabase22.l();
                    case 201:
                        CinopsysDatabase cinopsysDatabase23 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase23.getClass();
                        return cinopsysDatabase23.K();
                    case 202:
                        CinopsysDatabase cinopsysDatabase24 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase24.getClass();
                        return cinopsysDatabase24.A();
                    case 203:
                        CinopsysDatabase cinopsysDatabase25 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase25.getClass();
                        return cinopsysDatabase25.u();
                    case 204:
                        CinopsysDatabase cinopsysDatabase26 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase26.getClass();
                        return cinopsysDatabase26.p();
                    case 205:
                        CinopsysDatabase cinopsysDatabase27 = (CinopsysDatabase) ea0Var.f.b();
                        cinopsysDatabase27.getClass();
                        return cinopsysDatabase27.o();
                    case 206:
                        Map map = (Map) fa0Var.V1.b();
                        wv0Var.getClass();
                        return (CinopsysDatabase) jk8.R(wv0Var, map);
                    default:
                        ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                        return null;
                }
            default:
                ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                return null;
        }
    }

    @Override // defpackage.et5
    public final Object b() {
        Object cn3Var;
        Object doiVar;
        switch (this.q) {
            case 0:
                return a();
            default:
                short s = this.t;
                int i = s / 25;
                byte b = 10;
                byte b2 = 2;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                byte b3 = 3;
                final byte b4 = 1;
                final byte b5 = 0;
                byte b6 = 23;
                switch (i) {
                    case 0:
                        return e();
                    case 1:
                        return h();
                    case 2:
                        short s2 = this.t;
                        fa0 fa0Var = (fa0) this.u;
                        switch (s2) {
                            case 50:
                                cn3Var = new cn3((eo3) fa0Var.d.getValue());
                                break;
                            case 51:
                                cn3Var = new iy0((Map) fa0Var.V1.b());
                                break;
                            case 52:
                                doiVar = new doi();
                                return doiVar;
                            case 53:
                                dfh dfhVar = (dfh) fa0Var.H2.getValue();
                                ne4 ne4Var = fa0Var.k1;
                                ne4Var.getClass();
                                cn3Var = new fih(dfhVar, ne4Var);
                                break;
                            case 54:
                                cn3Var = new dfh((zmh) fa0Var.a1.getValue());
                                break;
                            case 55:
                                cn3Var = new qn8((br8) fa0Var.F2.getValue(), (jm8) fa0Var.H.getValue());
                                break;
                            case 56:
                                jn6 jn6Var = (jn6) fa0Var.v0.getValue();
                                ha7 ha7Var = (ha7) fa0Var.o0.getValue();
                                jn6Var.getClass();
                                ha7Var.getClass();
                                doiVar = new br8(new bm2(jn6Var, "https://api.mdblist.com/", ha7Var, (vk1) null, (o83) null, 24));
                                return doiVar;
                            case 57:
                                cn3Var = new hs8((tzj) fa0Var.F1.getValue());
                                break;
                            case 58:
                                x9i x9iVar = (x9i) fa0Var.k1.getValue();
                                ew0 ew0Var = (ew0) fa0Var.W0.getValue();
                                ay3 ay3Var = xc4.a;
                                cn3Var = new lei(x9iVar, ew0Var, gx3.u);
                                break;
                            case 59:
                                cn3Var = new x7i((x9i) fa0Var.k1.getValue());
                                break;
                            case 60:
                                cn3Var = new vwh((x9i) fa0Var.k1.getValue(), (ki6) fa0Var.s2.getValue());
                                break;
                            case 61:
                                cn3Var = new jlb((wlb) fa0Var.z2.getValue());
                                break;
                            case 62:
                                jn6 jn6Var2 = (jn6) fa0Var.y2.getValue();
                                ha7 ha7Var2 = (ha7) fa0Var.o0.getValue();
                                jn6Var2.getClass();
                                ha7Var2.getClass();
                                doiVar = new wlb(new bm2(jn6Var2, "https://discover.provider.plex.tv/", ha7Var2, (vk1) null, (o83) null, 24));
                                return doiVar;
                            case 63:
                                hna hnaVar = (hna) fa0Var.x2.getValue();
                                hnaVar.getClass();
                                doiVar = ul8.b0(hnaVar, null, 3);
                                return doiVar;
                            case 64:
                                no6 no6Var = (no6) fa0Var.k0.getValue();
                                no6Var.getClass();
                                gna gnaVar = new gna();
                                gnaVar.c.add(no6Var);
                                gnaVar.a(10L, timeUnit);
                                gnaVar.y = ohk.b(10L, timeUnit);
                                doiVar = new hna(gnaVar);
                                return doiVar;
                            case 65:
                                cn3Var = new d49((ao8) fa0Var.w0.getValue());
                                break;
                            case 66:
                                cn3Var = new hs8((ao8) fa0Var.w0.getValue());
                                break;
                            case 67:
                                cn3Var = new wp8((x9i) fa0Var.k1.getValue());
                                break;
                            case 68:
                                return new fr7((CinopsysDatabase) fa0Var.k.getValue(), (CinopsysDatabase) fa0Var.j.getValue(), (CinopsysDatabase) fa0Var.i.getValue(), (CinopsysDatabase) fa0Var.l.getValue(), (zsg) fa0Var.g.getValue(), (gw0) fa0Var.J0.getValue());
                            case 69:
                                cn3Var = new ki6((x9i) fa0Var.k1.getValue(), (hhi) fa0Var.r2.getValue());
                                break;
                            case 70:
                                cn3Var = new hhi((zmh) fa0Var.a1.getValue(), (hg7) fa0Var.E.getValue());
                                break;
                            case 71:
                                cn3Var = new gx5((hf7) fa0Var.p2.getValue(), (i9a) fa0Var.m0.getValue(), (hg7) fa0Var.E.getValue());
                                break;
                            case 72:
                                jn6 jn6Var3 = (jn6) fa0Var.o2.getValue();
                                ha7 ha7Var3 = (ha7) fa0Var.o0.getValue();
                                jn6Var3.getClass();
                                ha7Var3.getClass();
                                doiVar = new hf7(new bm2(jn6Var3, "https://api.klipy.com/api/v1/", ha7Var3, (vk1) null, (o83) null, 24));
                                return doiVar;
                            case 73:
                                hna hnaVar2 = (hna) fa0Var.n2.getValue();
                                hnaVar2.getClass();
                                doiVar = ul8.b0(hnaVar2, null, 3);
                                return doiVar;
                            case 74:
                                no6 no6Var2 = (no6) fa0Var.k0.getValue();
                                no6Var2.getClass();
                                gna gnaVar2 = new gna();
                                gnaVar2.c.add(no6Var2);
                                gnaVar2.a(10L, timeUnit);
                                gnaVar2.y = ohk.b(10L, timeUnit);
                                doiVar = new hna(gnaVar2);
                                return doiVar;
                            default:
                                ds.r(bjb.n("Unexpected SwitchingProvider id: ", s2));
                                return null;
                        }
                        break;
                    case 3:
                        fa0 fa0Var2 = (fa0) this.u;
                        switch (s) {
                            case 75:
                                return new pd3();
                            case 76:
                                return new h4d((oe5) fa0Var2.R1.getValue(), (ia5) fa0Var2.S1.getValue());
                            case 77:
                                return new wvj((mbj) fa0Var2.b0.getValue(), (tzj) fa0Var2.F1.getValue(), (vdj) fa0Var2.C1.getValue());
                            case 78:
                                return new j6h((zmh) fa0Var2.a1.getValue());
                            case 79:
                                return new lhf((t4f) fa0Var2.V.getValue());
                            case 80:
                                return new qz8((jm8) fa0Var2.H.getValue(), (ao8) fa0Var2.w0.getValue());
                            case 81:
                                zq9 zq9Var = (zq9) fa0Var2.a2.getValue();
                                ModerationDatabase moderationDatabase = (ModerationDatabase) fa0Var2.Z1.getValue();
                                moderationDatabase.getClass();
                                return new bq2(zq9Var, moderationDatabase.j(), (mr9) fa0Var2.f2.getValue());
                            case 82:
                                return new mr9((jr9) fa0Var2.e2.getValue(), (zq9) fa0Var2.a2.getValue(), (fc0) fa0Var2.b2.getValue(), (ha7) fa0Var2.o0.getValue());
                            case 83:
                                jn6 jn6Var4 = (jn6) fa0Var2.d2.getValue();
                                ha7 ha7Var4 = (ha7) fa0Var2.o0.getValue();
                                jn6Var4.getClass();
                                ha7Var4.getClass();
                                return new jr9(new bm2(jn6Var4, "https://cinopsys-moderation-reports.cinopsys.workers.dev/", ha7Var4, (vk1) null, (o83) null, 24), !xcg.X0("https://cinopsys-moderation-reports.cinopsys.workers.dev/"));
                            case 84:
                                hna hnaVar3 = (hna) fa0Var2.c2.getValue();
                                hnaVar3.getClass();
                                return ul8.b0(hnaVar3, null, 3);
                            case 85:
                                no6 no6Var3 = (no6) fa0Var2.k0.getValue();
                                no6Var3.getClass();
                                gna gnaVar3 = new gna();
                                gnaVar3.c.add(no6Var3);
                                gnaVar3.a(10L, timeUnit);
                                gnaVar3.y = ohk.b(10L, timeUnit);
                                return new hna(gnaVar3);
                            case 86:
                                return new fc0();
                            case 87:
                                return new zq9((eo3) fa0Var2.d.getValue());
                            case 88:
                                Context context = (Context) fa0Var2.c.b();
                                context.getClass();
                                ogd ogdVarK = tl8.k(context, ModerationDatabase.class, "cinopsys_moderation_db");
                                ogdVarK.n = new xe8(b6);
                                return (ModerationDatabase) ogdVarK.b();
                            case 89:
                                return new oua((hn9) fa0Var2.T1.getValue(), (jck) fa0Var2.U1.b());
                            case 90:
                                cn3Var = new mua((ew0) fa0Var2.W0.getValue(), (zsg) fa0Var2.g.getValue(), (hn9) fa0Var2.T1.getValue(), (uqi) fa0Var2.W1.getValue(), (jck) fa0Var2.U1.b());
                                break;
                            case 91:
                                return new uqi((Map) fa0Var2.V1.b());
                            case 92:
                                return new jck((Context) fa0Var2.c.b());
                            case 93:
                                Context context2 = (Context) fa0Var2.c.b();
                                context2.getClass();
                                String str = p6b.t;
                                File filesDir = context2.getFilesDir();
                                filesDir.getClass();
                                return new hn9(bg2.o(filesDir).e("mirror_outbox"));
                            case 94:
                                cn3Var = new ia5(new vjk((oe5) fa0Var2.R1.getValue()), (l7h) fa0Var2.Z.getValue(), (ld8) fa0Var2.Q1.getValue(), (nd3) fa0Var2.y.getValue(), (hg7) fa0Var2.E.getValue(), (hc3) fa0Var2.b.getValue());
                                break;
                            case 95:
                                oe5 oe5VarB = ((o3d) nd5.c().b(o3d.class)).b("firebase");
                                oe5VarB.getClass();
                                return oe5VarB;
                            case 96:
                                Context context3 = (Context) fa0Var2.c.b();
                                context3.getClass();
                                return new ld8(context3);
                            case 97:
                                return new rw8((ao8) fa0Var2.w0.getValue());
                            case 98:
                                return new eq8((ao8) fa0Var2.w0.getValue());
                            case 99:
                                return new fff((l0f) fa0Var2.U.getValue());
                            default:
                                ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                                return null;
                        }
                        break;
                    case 4:
                        return m();
                    case 5:
                        return s();
                    case 6:
                        fa0 fa0Var3 = (fa0) this.u;
                        switch (s) {
                            case 150:
                                jn6 jn6Var5 = (jn6) fa0Var3.L0.getValue();
                                ha7 ha7Var5 = (ha7) fa0Var3.o0.getValue();
                                jn6Var5.getClass();
                                ha7Var5.getClass();
                                return new eff(new bm2(jn6Var5, "https://api.simkl.com/", ha7Var5, (vk1) null, (o83) null, 24));
                            case 151:
                                jn6 jn6Var6 = (jn6) fa0Var3.L0.getValue();
                                ha7 ha7Var6 = (ha7) fa0Var3.o0.getValue();
                                jn6Var6.getClass();
                                ha7Var6.getClass();
                                return new m6f(new bm2(jn6Var6, "https://api.simkl.com/", ha7Var6, vk1.t, (o83) null, 16));
                            case 152:
                                hna hnaVar4 = (hna) fa0Var3.H0.getValue();
                                i9a i9aVar = (i9a) fa0Var3.m0.getValue();
                                ne4 ne4Var2 = fa0Var3.K0;
                                ne4Var2.getClass();
                                eaf eafVar = (eaf) fa0Var3.h0.getValue();
                                p8f p8fVar = (p8f) fa0Var3.I0.getValue();
                                oqc oqcVar = (oqc) fa0Var3.g0.getValue();
                                hnaVar4.getClass();
                                i9aVar.getClass();
                                eafVar.getClass();
                                p8fVar.getClass();
                                oqcVar.getClass();
                                return ul8.a0(hnaVar4, "Cinopsys/2.2.114", new ah((Object) i9aVar, (Object) eafVar, (Object) p8fVar, (Object) oqcVar, (Object) ne4Var2, (byte) 2));
                            case 153:
                                t4f t4fVar = (t4f) fa0Var3.V.getValue();
                                ne4 ne4Var3 = fa0Var3.A0;
                                ne4Var3.getClass();
                                ne4 ne4Var4 = fa0Var3.t0;
                                ne4Var4.getClass();
                                cn3Var = new rpf(t4fVar, ne4Var3, ne4Var4, (hc3) fa0Var3.b.getValue(), (i9a) fa0Var3.m0.getValue(), (gw0) fa0Var3.J0.getValue());
                                break;
                            case 154:
                                gw0 gw0Var = new gw0();
                                gw0Var.a = true;
                                return gw0Var;
                            case 155:
                                return new p8f();
                            case 156:
                                hu1 hu1Var = (hu1) fa0Var3.G0.getValue();
                                no6 no6Var4 = (no6) fa0Var3.k0.getValue();
                                hu1Var.getClass();
                                no6Var4.getClass();
                                gna gnaVar4 = new gna();
                                rc4 rc4Var = new rc4();
                                rc4Var.d(64);
                                rc4Var.e(16);
                                gnaVar4.a = rc4Var;
                                gnaVar4.c.add(no6Var4);
                                gnaVar4.a(30L, timeUnit);
                                gnaVar4.y = ohk.b(60L, timeUnit);
                                gnaVar4.l = hu1Var;
                                return new hna(gnaVar4);
                            case 157:
                                Context context4 = (Context) fa0Var3.c.b();
                                context4.getClass();
                                return new hu1(new File(context4.getCacheDir(), "simkl"), 10485760L);
                            case 158:
                                jn6 jn6Var7 = (jn6) fa0Var3.D0.getValue();
                                ha7 ha7Var7 = (ha7) fa0Var3.o0.getValue();
                                jn6Var7.getClass();
                                ha7Var7.getClass();
                                return new u5f(new bm2(jn6Var7, "https://data.simkl.in/", ha7Var7, (vk1) null, (o83) null, 24));
                            case 159:
                                jn6 jn6Var8 = (jn6) fa0Var3.D0.getValue();
                                ha7 ha7Var8 = (ha7) fa0Var3.o0.getValue();
                                jn6Var8.getClass();
                                ha7Var8.getClass();
                                return new s5f(new bm2(jn6Var8, "https://data.simkl.in/", ha7Var8, (vk1) null, (o83) null, 24));
                            case 160:
                                hna hnaVar5 = (hna) fa0Var3.C0.getValue();
                                final i9a i9aVar2 = (i9a) fa0Var3.m0.getValue();
                                final eaf eafVar2 = (eaf) fa0Var3.h0.getValue();
                                final oqc oqcVar2 = (oqc) fa0Var3.g0.getValue();
                                hnaVar5.getClass();
                                i9aVar2.getClass();
                                eafVar2.getClass();
                                oqcVar2.getClass();
                                return ul8.a0(hnaVar5, "Cinopsys/2.2.114", new gt5() { // from class: x9a
                                    @Override // defpackage.gt5
                                    public final Object j(Object obj) {
                                        byte b7 = b5;
                                        woi woiVar = woi.a;
                                        oqc oqcVar3 = oqcVar2;
                                        eaf eafVar3 = eafVar2;
                                        i9a i9aVar3 = i9aVar2;
                                        nn6 nn6Var = (nn6) obj;
                                        switch (b7) {
                                            case 0:
                                                nn6Var.getClass();
                                                nn6Var.a(ihf.a, new wgf(eafVar3, oqcVar3, (byte) 1));
                                                nn6Var.a(ihf.e, new xgf(i9aVar3, (byte) 2));
                                                break;
                                            default:
                                                nn6Var.getClass();
                                                nn6Var.a(ihf.a, new wgf(eafVar3, oqcVar3, (byte) 0));
                                                nn6Var.a(ihf.c, new xgf(i9aVar3, (byte) 1));
                                                nn6Var.a(v4i.d, new qz4((byte) 29));
                                                break;
                                        }
                                        return woiVar;
                                    }
                                });
                            case 161:
                                Context context5 = (Context) fa0Var3.c.b();
                                no6 no6Var5 = (no6) fa0Var3.k0.getValue();
                                p5f p5fVar = (p5f) fa0Var3.B0.getValue();
                                context5.getClass();
                                no6Var5.getClass();
                                p5fVar.getClass();
                                gna gnaVar5 = new gna();
                                gnaVar5.l = new hu1(new File(context5.getCacheDir(), "simkl_cdn"), 20971520L);
                                gnaVar5.c.add(no6Var5);
                                gnaVar5.d.add(p5fVar);
                                gnaVar5.a(15L, timeUnit);
                                gnaVar5.y = ohk.b(30L, timeUnit);
                                return new hna(gnaVar5);
                            case 162:
                                return new p5f();
                            case 163:
                                jn6 jn6Var9 = (jn6) fa0Var3.z0.getValue();
                                ha7 ha7Var9 = (ha7) fa0Var3.o0.getValue();
                                jn6Var9.getClass();
                                ha7Var9.getClass();
                                return new c5f(new bm2(jn6Var9, "https://api.simkl.com/", ha7Var9, (vk1) null, (o83) null, 24));
                            case 164:
                                hna hnaVar6 = (hna) fa0Var3.y0.getValue();
                                final i9a i9aVar3 = (i9a) fa0Var3.m0.getValue();
                                final eaf eafVar3 = (eaf) fa0Var3.h0.getValue();
                                final oqc oqcVar3 = (oqc) fa0Var3.g0.getValue();
                                hnaVar6.getClass();
                                i9aVar3.getClass();
                                eafVar3.getClass();
                                oqcVar3.getClass();
                                return ul8.a0(hnaVar6, "Cinopsys/2.2.114", new gt5() { // from class: x9a
                                    @Override // defpackage.gt5
                                    public final Object j(Object obj) {
                                        byte b7 = b4;
                                        woi woiVar = woi.a;
                                        oqc oqcVar4 = oqcVar3;
                                        eaf eafVar4 = eafVar3;
                                        i9a i9aVar4 = i9aVar3;
                                        nn6 nn6Var = (nn6) obj;
                                        switch (b7) {
                                            case 0:
                                                nn6Var.getClass();
                                                nn6Var.a(ihf.a, new wgf(eafVar4, oqcVar4, (byte) 1));
                                                nn6Var.a(ihf.e, new xgf(i9aVar4, (byte) 2));
                                                break;
                                            default:
                                                nn6Var.getClass();
                                                nn6Var.a(ihf.a, new wgf(eafVar4, oqcVar4, (byte) 0));
                                                nn6Var.a(ihf.c, new xgf(i9aVar4, (byte) 1));
                                                nn6Var.a(v4i.d, new qz4((byte) 29));
                                                break;
                                        }
                                        return woiVar;
                                    }
                                });
                            case 165:
                                no6 no6Var6 = (no6) fa0Var3.k0.getValue();
                                no6Var6.getClass();
                                gna gnaVar6 = new gna();
                                gnaVar6.c.add(no6Var6);
                                gnaVar6.a(30L, timeUnit);
                                gnaVar6.y = ohk.b(30L, timeUnit);
                                gnaVar6.f = false;
                                return new hna(gnaVar6);
                            case 166:
                                jn6 jn6Var10 = (jn6) fa0Var3.v0.getValue();
                                ha7 ha7Var10 = (ha7) fa0Var3.o0.getValue();
                                jn6Var10.getClass();
                                ha7Var10.getClass();
                                return new t69(new bm2(jn6Var10, "https://api.mdblist.com/", ha7Var10, (vk1) null, (o83) null, 24));
                            case 167:
                                jn6 jn6Var11 = (jn6) fa0Var3.v0.getValue();
                                ha7 ha7Var11 = (ha7) fa0Var3.o0.getValue();
                                jn6Var11.getClass();
                                ha7Var11.getClass();
                                return new ao8(new bm2(jn6Var11, "https://api.mdblist.com/", ha7Var11, (vk1) null, (o83) null, 24));
                            case 168:
                                hna hnaVar7 = (hna) fa0Var3.q0.getValue();
                                i9a i9aVar4 = (i9a) fa0Var3.m0.getValue();
                                ne4 ne4Var5 = fa0Var3.u0;
                                ne4Var5.getClass();
                                q29 q29Var = (q29) fa0Var3.f0.getValue();
                                hp8 hp8Var = (hp8) fa0Var3.s0.getValue();
                                hnaVar7.getClass();
                                i9aVar4.getClass();
                                q29Var.getClass();
                                hp8Var.getClass();
                                return ul8.a0(hnaVar7, "Cinopsys/2.2.114", new yh1(q29Var, hp8Var, ne4Var5, b));
                            case 169:
                                jm8 jm8Var = (jm8) fa0Var3.H.getValue();
                                ne4 ne4Var6 = fa0Var3.p0;
                                ne4Var6.getClass();
                                ne4 ne4Var7 = fa0Var3.t0;
                                ne4Var7.getClass();
                                return new h79(jm8Var, ne4Var6, ne4Var7, (hc3) fa0Var3.b.getValue(), (i9a) fa0Var3.m0.getValue());
                            case 170:
                                return new pae((zsg) fa0Var3.g.getValue(), (hc3) fa0Var3.b.getValue());
                            case 171:
                                return new hp8((m29) fa0Var3.r0.getValue(), (hc3) fa0Var3.b.getValue());
                            case 172:
                                return new m29((eo3) fa0Var3.d.getValue());
                            case 173:
                                no6 no6Var7 = (no6) fa0Var3.k0.getValue();
                                no6Var7.getClass();
                                gna gnaVar7 = new gna();
                                gnaVar7.c.add(no6Var7);
                                gnaVar7.a(30L, timeUnit);
                                gnaVar7.y = ohk.b(60L, timeUnit);
                                return new hna(gnaVar7);
                            case 174:
                                jn6 jn6Var12 = (jn6) fa0Var3.n0.getValue();
                                ha7 ha7Var12 = (ha7) fa0Var3.o0.getValue();
                                jn6Var12.getClass();
                                ha7Var12.getClass();
                                return new pm8(new bm2(jn6Var12, "https://api.mdblist.com/", ha7Var12, (vk1) null, (o83) null, 24));
                            default:
                                ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                                return null;
                        }
                        break;
                    case 7:
                        fa0 fa0Var4 = (fa0) this.u;
                        switch (s) {
                            case 175:
                                return dtk.b(new mn6(b));
                            case 176:
                                hna hnaVar8 = (hna) fa0Var4.l0.getValue();
                                i9a i9aVar5 = (i9a) fa0Var4.m0.getValue();
                                hnaVar8.getClass();
                                i9aVar5.getClass();
                                return ul8.b0(hnaVar8, null, 2);
                            case 177:
                                return new i9a();
                            case 178:
                                no6 no6Var8 = (no6) fa0Var4.k0.getValue();
                                no6Var8.getClass();
                                gna gnaVar8 = new gna();
                                gnaVar8.c.add(no6Var8);
                                gnaVar8.a(30L, timeUnit);
                                gnaVar8.y = ohk.b(30L, timeUnit);
                                gnaVar8.f = false;
                                return new hna(gnaVar8);
                            case 179:
                                boolean zBooleanValue = ((Boolean) fa0Var4.j0.b()).booleanValue();
                                no6 no6Var9 = new no6(pp6.E);
                                no6Var9.c = zBooleanValue ? mo6.u : mo6.q;
                                return no6Var9;
                            case 180:
                                return Boolean.FALSE;
                            case 181:
                                return new pxj((hc3) fa0Var4.b.getValue());
                            case 182:
                                return new eaf((hc3) fa0Var4.b.getValue());
                            case 183:
                                return new oqc();
                            case 184:
                                return new q29((hc3) fa0Var4.b.getValue());
                            case 185:
                                return new y90((eo3) fa0Var4.d.getValue());
                            case 186:
                                return new qba();
                            case 187:
                                return new u7k((eo3) fa0Var4.d.getValue());
                            case 188:
                                return new mbj((eo3) fa0Var4.G.getValue());
                            case 189:
                                return new lth((eo3) fa0Var4.G.getValue());
                            case 190:
                                return new l7h((hc3) fa0Var4.b.getValue(), (eo3) fa0Var4.d.getValue());
                            case 191:
                                return new bjg((eo3) fa0Var4.d.getValue());
                            case 192:
                                return new i3g((eo3) fa0Var4.d.getValue());
                            case 193:
                                return new qwf((hc3) fa0Var4.b.getValue(), (eo3) fa0Var4.d.getValue());
                            case 194:
                                return new t4f((eo3) fa0Var4.G.getValue());
                            case 195:
                                return new l0f((hc3) fa0Var4.b.getValue(), (eo3) fa0Var4.d.getValue());
                            case 196:
                                return new gle((eo3) fa0Var4.d.getValue());
                            case 197:
                                return new wfe((eo3) fa0Var4.d.getValue());
                            case 198:
                                return new rsd((eo3) fa0Var4.d.getValue());
                            case 199:
                                return new nuc((hc3) fa0Var4.b.getValue(), (eo3) fa0Var4.d.getValue());
                            default:
                                ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                                return null;
                        }
                    case 8:
                        fa0 fa0Var5 = (fa0) this.u;
                        switch (s) {
                            case 200:
                                return new jcc((hc3) fa0Var5.b.getValue(), (eo3) fa0Var5.d.getValue());
                            case 201:
                                return new q6c((eo3) fa0Var5.d.getValue());
                            case 202:
                                return new jwb((hc3) fa0Var5.b.getValue(), (eo3) fa0Var5.d.getValue());
                            case 203:
                                return new pub((eo3) fa0Var5.d.getValue());
                            case 204:
                                return new csb((eo3) fa0Var5.d.getValue());
                            case 205:
                                return new bbb((eo3) fa0Var5.d.getValue());
                            case 206:
                                return new yia((eo3) fa0Var5.d.getValue());
                            case 207:
                                return new z6a((hc3) fa0Var5.b.getValue(), (eo3) fa0Var5.d.getValue());
                            case 208:
                                return new jm8((eo3) fa0Var5.G.getValue());
                            case 209:
                                eo3 eo3Var = (eo3) fa0Var5.d.getValue();
                                eo3Var.getClass();
                                return eo3Var;
                            case 210:
                                return new vc8((eo3) fa0Var5.d.getValue());
                            case 211:
                                return new hg7((hc3) fa0Var5.b.getValue(), (eo3) fa0Var5.d.getValue(), (zsg) fa0Var5.g.getValue());
                            case 212:
                                return new s77((eo3) fa0Var5.d.getValue());
                            case 213:
                                return new p57((hc3) fa0Var5.b.getValue(), (eo3) fa0Var5.d.getValue());
                            case 214:
                                return new yh6((eo3) fa0Var5.d.getValue());
                            case 215:
                                return new yb4((hc3) fa0Var5.b.getValue(), (eo3) fa0Var5.d.getValue());
                            case ModuleDescriptor.MODULE_VERSION /* 216 */:
                                return new s24((hc3) fa0Var5.b.getValue(), (eo3) fa0Var5.d.getValue());
                            case 217:
                                return new nd3((hc3) fa0Var5.b.getValue(), (eo3) fa0Var5.d.getValue());
                            case 218:
                                return new fr2((eo3) fa0Var5.d.getValue());
                            case 219:
                                return new iq2((eo3) fa0Var5.d.getValue());
                            case 220:
                                return new rj2((hc3) fa0Var5.b.getValue(), (eo3) fa0Var5.d.getValue());
                            case 221:
                                return new o72((hc3) fa0Var5.b.getValue(), (eo3) fa0Var5.d.getValue(), (zsg) fa0Var5.g.getValue());
                            case 222:
                                return new tw1((eo3) fa0Var5.d.getValue());
                            case 223:
                                return new ca1((hc3) fa0Var5.b.getValue(), (eo3) fa0Var5.d.getValue());
                            case 224:
                                return new n61((eo3) fa0Var5.d.getValue());
                            default:
                                ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                                return null;
                        }
                    case 9:
                        fa0 fa0Var6 = (fa0) this.u;
                        switch (s) {
                            case 225:
                                return new ya0((eo3) fa0Var6.d.getValue());
                            case 226:
                                return new zj((eo3) fa0Var6.d.getValue());
                            case 227:
                                return new id((hc3) fa0Var6.b.getValue(), (eo3) fa0Var6.d.getValue());
                            case 228:
                                Context context6 = (Context) fa0Var6.c.b();
                                context6.getClass();
                                return nsf.a(context6);
                            case 229:
                                ay3 ay3Var2 = xc4.a;
                                return gx3.u.i0(8);
                            case 230:
                                Context context7 = (Context) fa0Var6.c.b();
                                vp3 vp3Var = (vp3) fa0Var6.h.getValue();
                                context7.getClass();
                                vp3Var.getClass();
                                ogd ogdVarK2 = tl8.k(context7, CinopsysDatabase.class, CinopsysDatabase.m);
                                ogdVarK2.n = new xe8(b6);
                                am9[] am9VarArr = hm9.b;
                                ogdVarK2.a((am9[]) Arrays.copyOf(am9VarArr, am9VarArr.length));
                                ogdVarK2.k = false;
                                ogdVarK2.l = true;
                                ogdVarK2.m = true;
                                ogdVarK2.d.add(new yp3(vp3Var, b3));
                                return (CinopsysDatabase) ogdVarK2.b();
                            case 231:
                                Context context8 = (Context) fa0Var6.c.b();
                                vp3 vp3Var2 = (vp3) fa0Var6.h.getValue();
                                context8.getClass();
                                vp3Var2.getClass();
                                ogd ogdVarK3 = tl8.k(context8, CinopsysDatabase.class, CinopsysDatabase.j);
                                ogdVarK3.n = new xe8(b6);
                                am9[] am9VarArr2 = hm9.a;
                                ogdVarK3.a((am9[]) Arrays.copyOf(am9VarArr2, am9VarArr2.length));
                                ogdVarK3.k = false;
                                ogdVarK3.l = true;
                                ogdVarK3.m = true;
                                ogdVarK3.d.add(new yp3(vp3Var2, b2));
                                return (CinopsysDatabase) ogdVarK3.b();
                            case 232:
                                Context context9 = (Context) fa0Var6.c.b();
                                vp3 vp3Var3 = (vp3) fa0Var6.h.getValue();
                                context9.getClass();
                                vp3Var3.getClass();
                                ogd ogdVarK4 = tl8.k(context9, CinopsysDatabase.class, CinopsysDatabase.k);
                                ogdVarK4.n = new xe8(b6);
                                am9[] am9VarArr3 = hm9.a;
                                ogdVarK4.a((am9[]) Arrays.copyOf(am9VarArr3, am9VarArr3.length));
                                ogdVarK4.k = false;
                                ogdVarK4.l = true;
                                ogdVarK4.m = true;
                                ogdVarK4.d.add(new yp3(vp3Var3, b4));
                                return (CinopsysDatabase) ogdVarK4.b();
                            case 233:
                                Context context10 = (Context) fa0Var6.c.b();
                                vp3 vp3Var4 = (vp3) fa0Var6.h.getValue();
                                context10.getClass();
                                vp3Var4.getClass();
                                ogd ogdVarK5 = tl8.k(context10, CinopsysDatabase.class, CinopsysDatabase.l);
                                ogdVarK5.n = new xe8(b6);
                                am9[] am9VarArr4 = hm9.a;
                                ogdVarK5.a((am9[]) Arrays.copyOf(am9VarArr4, am9VarArr4.length));
                                ogdVarK5.k = false;
                                ogdVarK5.l = true;
                                ogdVarK5.m = true;
                                ogdVarK5.d.add(new yp3(vp3Var4, b5));
                                return (CinopsysDatabase) ogdVarK5.b();
                            case 234:
                                return new vp3((zsg) fa0Var6.g.getValue(), (cof) fa0Var6.f.getValue(), (jt8) fa0Var6.e.getValue(), (hc3) fa0Var6.b.getValue());
                            case 235:
                                return new zsg((hc3) fa0Var6.b.getValue(), (eo3) fa0Var6.d.getValue());
                            case 236:
                                return new cof((eo3) fa0Var6.d.getValue());
                            case 237:
                                return new jt8((eo3) fa0Var6.d.getValue());
                            case 238:
                                Context context11 = (Context) fa0Var6.c.b();
                                context11.getClass();
                                return np3.b.a(context11, np3.a[0]);
                            case 239:
                                return fa0Var6.a;
                            case 240:
                                return bv3.a(i53.G(jn4.q(), xc4.a).O(new ic3(ya6.w, b5)));
                            default:
                                ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                                return null;
                        }
                    default:
                        ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                        return null;
                }
                return cn3Var;
        }
    }

    public final Object c() {
        short s = this.t;
        ea0 ea0Var = (ea0) this.u;
        wv0 wv0Var = ea0Var.b;
        fa0 fa0Var = ea0Var.a;
        switch (s) {
            case 0:
                jk3 jk3Var = (jk3) ea0Var.g.b();
                ne4 ne4Var = ea0Var.u0;
                ne4Var.getClass();
                return new bl3(wv0Var, jk3Var, ne4Var, (bsh) fa0Var.d3.getValue());
            case 1:
                return new g3j((w1j) ea0Var.y.b(), (ac3) ea0Var.z.b());
            case 2:
                return new cr7((ate) ea0Var.k.b(), (mv9) ea0Var.j.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (ok2) ea0Var.l.b(), (m45) ea0Var.m.b(), (sc6) ea0Var.i.b(), (utg) ea0Var.r.b(), (ahd) ea0Var.s.b(), (zsg) fa0Var.g.getValue(), (gw0) fa0Var.J0.getValue());
            case 3:
                return new jm5((yia) fa0Var.J.getValue(), (jbb) ea0Var.F.b(), (zmh) fa0Var.a1.getValue());
            case 4:
                return new fhb((ehb) ea0Var.h3.getValue(), (Context) fa0Var.c.b());
            case 5:
                r1f r1fVar = (r1f) ea0Var.f3.b();
                CinopsysDatabase cinopsysDatabase = (CinopsysDatabase) ea0Var.f.b();
                cinopsysDatabase.getClass();
                return new ehb(r1fVar, cinopsysDatabase.E(), (ate) ea0Var.k.b(), (mv9) ea0Var.j.b(), (yia) fa0Var.J.getValue(), (zmh) fa0Var.a1.getValue(), (hhi) fa0Var.r2.getValue());
            case 6:
                return new jha((r1f) ea0Var.f3.b(), (mmg) ea0Var.z0.b(), (yia) fa0Var.J.getValue());
            case 7:
                CinopsysDatabase cinopsysDatabase2 = (CinopsysDatabase) ea0Var.f.b();
                cinopsysDatabase2.getClass();
                return cinopsysDatabase2.L();
            case 8:
                return new jga((mv9) ea0Var.j.b(), (wu4) ea0Var.h.b(), (sc6) ea0Var.i.b(), (csb) fa0Var.L.getValue(), (l0f) fa0Var.U.getValue(), (hg7) fa0Var.E.getValue());
            case 9:
                return new ms0(wv0Var, (is0) ea0Var.b3.getValue(), (fha) ea0Var.c3.getValue(), (Context) fa0Var.c.b());
            case 10:
                return new fha(ea0Var.b, (zmh) fa0Var.a1.getValue(), (qb9) ea0Var.I.b(), (gw0) fa0Var.J0.getValue(), (i3g) fa0Var.X.getValue());
            case 11:
                wv0 wv0Var2 = ea0Var.b;
                mv9 mv9Var = (mv9) ea0Var.j.b();
                ate ateVar = (ate) ea0Var.k.b();
                y2j y2jVar = (y2j) ea0Var.x.b();
                CinopsysDatabase cinopsysDatabase3 = (CinopsysDatabase) ea0Var.f.b();
                cinopsysDatabase3.getClass();
                return new is0(wv0Var2, mv9Var, ateVar, y2jVar, cinopsysDatabase3.k(), (yia) fa0Var.J.getValue(), (l0f) fa0Var.U.getValue(), (jhh) ea0Var.C.getValue(), (gw0) fa0Var.J0.getValue());
            case 12:
                return new gc0(ea0Var.U2.q, (rsf) ea0Var.V2.t, ea0Var.Z2.q);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new th((ya8) ea0Var.D0.b(), (ob8) ea0Var.v.b(), (mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (nma) ea0Var.k2.getValue(), (cpe) ea0Var.O2.getValue(), (g38) ea0Var.R2.getValue());
            case 14:
                return new iih((b2i) ea0Var.e0.b(), (zmh) fa0Var.a1.getValue(), (obi) ea0Var.K.b(), (nd3) fa0Var.y.getValue(), (hg7) fa0Var.E.getValue());
            case 15:
                return new jw7();
            case 16:
                return new bpc(ea0Var.b, ea0Var.d, (rpf) fa0Var.K0.getValue(), (ph9) ea0Var.e2.getValue(), (zsg) fa0Var.g.getValue(), (p57) fa0Var.C.getValue(), (id) fa0Var.o.getValue(), (vd6) ea0Var.H.getValue(), (mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (gui) ea0Var.i1.b(), (ew0) fa0Var.W0.getValue(), (gw0) fa0Var.J0.getValue());
            case 17:
                return new fx4(ea0Var.b, (Map) ea0Var.h0.b(), (w6j) ea0Var.n0.getValue(), (lxc) ea0Var.k0.getValue(), (kfa) ea0Var.i0.getValue(), (obi) ea0Var.K.b(), (zsg) fa0Var.g.getValue(), (ce5) fa0Var.h3.getValue(), (fpc) ea0Var.B2.getValue(), (m62) ea0Var.S1.getValue());
            case 18:
                wv0 wv0Var3 = ea0Var.b;
                nma nmaVar = (nma) ea0Var.k2.getValue();
                zi8 zi8Var = new zi8(4);
                wv0 wv0Var4 = wv0.v;
                zi8Var.put(wv0Var4, ea0Var.P2.getValue());
                wv0 wv0Var5 = wv0.x;
                zi8Var.put(wv0Var5, ea0Var.Q2.getValue());
                wv0 wv0Var6 = wv0.u;
                zi8Var.put(wv0Var6, fa0Var.C2.getValue());
                wv0 wv0Var7 = wv0.w;
                zi8Var.put(wv0Var7, fa0Var.w2.getValue());
                zi8 zi8VarB = zi8Var.b();
                ya8 ya8Var = (ya8) ea0Var.D0.b();
                ob8 ob8Var = (ob8) ea0Var.v.b();
                jt7 jt7Var = (jt7) ea0Var.L0.b();
                am5 am5Var = (am5) ea0Var.K0.b();
                utg utgVar = (utg) ea0Var.r.b();
                qb9 qb9Var = (qb9) ea0Var.I.b();
                bug bugVar = (bug) ea0Var.D.getValue();
                gw0 gw0Var = (gw0) fa0Var.J0.getValue();
                mt7 mt7Var = (mt7) ea0Var.e1.getValue();
                zi8 zi8Var2 = new zi8(4);
                zi8Var2.put(wv0Var4, ea0Var.q1.getValue());
                zi8Var2.put(wv0Var5, ea0Var.T0.getValue());
                zi8Var2.put(wv0Var6, ea0Var.a1.getValue());
                zi8Var2.put(wv0Var7, ea0Var.C1.getValue());
                return new g38(wv0Var3, nmaVar, zi8VarB, ya8Var, ob8Var, jt7Var, am5Var, utgVar, qb9Var, bugVar, gw0Var, mt7Var, zi8Var2.b(), (ha7) fa0Var.o0.getValue());
            case 19:
                return new lyj((rcj) fa0Var.z1.getValue(), (erj) fa0Var.D1.getValue(), (ya8) ea0Var.D0.b(), (am5) ea0Var.K0.b(), (cpe) ea0Var.O2.getValue());
            case 20:
                return new d49((eff) fa0Var.N0.getValue(), (ya8) ea0Var.D0.b(), (cpe) ea0Var.O2.getValue());
            case 21:
                wv0 wv0Var8 = ea0Var.b;
                zi8 zi8Var3 = new zi8(4);
                zi8Var3.put(wv0.u, ea0Var.K2.getValue());
                zi8Var3.put(wv0.w, ea0Var.L2.getValue());
                zi8Var3.put(wv0.v, ea0Var.M2.getValue());
                zi8Var3.put(wv0.x, ea0Var.N2.getValue());
                return new cpe(wv0Var8, zi8Var3.b(), (gw0) fa0Var.J0.getValue(), (ew0) fa0Var.W0.getValue(), ea0Var.d);
            case 22:
                return new pzj((erj) fa0Var.D1.getValue());
            case 23:
                return new s49((eff) fa0Var.N0.getValue(), (rpf) fa0Var.K0.getValue());
            case 24:
                return new s49((t69) fa0Var.x0.getValue(), (jm8) fa0Var.H.getValue());
            default:
                ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                return null;
        }
    }

    public final Object e() {
        short s = this.t;
        fa0 fa0Var = (fa0) this.u;
        switch (s) {
            case 0:
                return new bja((cja) fa0Var.T0.b(), (hc3) fa0Var.b.getValue(), (bsh) fa0Var.d3.getValue());
            case 1:
                return new f8j((zsg) fa0Var.g.getValue(), (Map) fa0Var.V0.b());
            case 2:
                return new j37((Context) fa0Var.c.b());
            case 3:
                return new ca0((hc3) fa0Var.b.getValue());
            case 4:
                return new k01();
            case 5:
                return new m7j((ew0) fa0Var.W0.getValue(), (hc3) fa0Var.b.getValue());
            case 6:
                return new ny6((Context) fa0Var.c.b(), (iy6) fa0Var.C3.getValue());
            case 7:
                return new iy6((h4d) fa0Var.l2.getValue(), (fc0) fa0Var.b2.getValue());
            case 8:
                return new ey6((Context) fa0Var.c.b(), (by6) fa0Var.A3.getValue(), (y90) fa0Var.e0.getValue(), (fc0) fa0Var.b2.getValue());
            case 9:
                return new by6((h4d) fa0Var.l2.getValue(), (y90) fa0Var.e0.getValue(), (fc0) fa0Var.b2.getValue());
            case 10:
                return new hdd((odd) fa0Var.w3.getValue(), (bjg) fa0Var.Y.getValue(), (h4d) fa0Var.l2.getValue(), (us6) fa0Var.y3.getValue(), (hc3) fa0Var.b.getValue());
            case 11:
                return new us6((os6) fa0Var.x3.getValue(), (hc3) fa0Var.b.getValue());
            case 12:
                return new os6((bjg) fa0Var.Y.getValue(), (ya0) fa0Var.q.getValue(), (vr) fa0Var.k3.getValue());
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new odd();
            case 14:
                return new bch((rch) fa0Var.t3.getValue(), new z23((ew0) fa0Var.W0.getValue(), (n61) fa0Var.r.getValue(), (yia) fa0Var.J.getValue(), (v7k) fa0Var.u3.getValue(), (i3g) fa0Var.X.getValue(), (p57) fa0Var.C.getValue(), (zsg) fa0Var.g.getValue(), (gw0) fa0Var.J0.getValue()), (kfc) fa0Var.r3.getValue(), (ce5) fa0Var.h3.getValue(), (hc3) fa0Var.b.getValue());
            case 15:
                return new v7k();
            case 16:
                return new rch((eo3) fa0Var.d.getValue());
            case 17:
                return new mgg((kgg) fa0Var.q3.getValue(), (y90) fa0Var.e0.getValue(), (ce5) fa0Var.h3.getValue(), (kfc) fa0Var.r3.getValue());
            case 18:
                return new kfc((hri) fa0Var.j3.getValue());
            case 19:
                return new kgg((h4d) fa0Var.l2.getValue(), (y90) fa0Var.e0.getValue(), (bjg) fa0Var.Y.getValue());
            case 20:
                return new eu7();
            case 21:
                return new dba((aba) fa0Var.m3.getValue(), (ob0) fa0Var.n3.getValue(), (ce5) fa0Var.h3.getValue(), (hc3) fa0Var.b.getValue());
            case 22:
                return new ob0((vr) fa0Var.k3.getValue());
            case 23:
                return new aba((eo3) fa0Var.d.getValue());
            case 24:
                return new la0((ya0) fa0Var.q.getValue(), (s77) fa0Var.D.getValue(), (hri) fa0Var.j3.getValue(), (pae) fa0Var.t0.getValue(), (hc3) fa0Var.b.getValue());
            default:
                ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                return null;
        }
    }

    public final Object f() {
        short s = this.t;
        ea0 ea0Var = (ea0) this.u;
        da3 da3Var = ea0Var.d;
        fa0 fa0Var = ea0Var.a;
        switch (s) {
            case 25:
                return new bai((x9i) fa0Var.k1.getValue(), (ydi) fa0Var.n1.getValue(), (aq1) ea0Var.Y0.b());
            case 26:
                ne4 ne4Var = ea0Var.I2;
                ne4Var.getClass();
                return new xwf(ne4Var, da3Var);
            case 27:
                return new qxf((rvf) ea0Var.d1.b(), (utg) ea0Var.r.b(), (ha7) fa0Var.o0.getValue(), (x9i) fa0Var.k1.getValue(), (ac3) fa0Var.m.getValue());
            case 28:
                ne4 ne4Var2 = ea0Var.G2;
                ne4Var2.getClass();
                return new fmd(ne4Var2, da3Var);
            case 29:
                CinopsysDatabase cinopsysDatabase = (CinopsysDatabase) ea0Var.f.b();
                cinopsysDatabase.getClass();
                return new mmd(cinopsysDatabase.H(), (ha7) fa0Var.o0.getValue(), (x9i) fa0Var.k1.getValue(), (ac3) fa0Var.m.getValue());
            case 30:
                return new ubj((vbj) fa0Var.t1.getValue(), (b3k) fa0Var.u1.getValue(), (i8j) ea0Var.q0.getValue(), (pae) fa0Var.t0.getValue(), (i9a) fa0Var.m0.getValue(), (ehj) fa0Var.q1.getValue(), (pxj) fa0Var.i0.getValue(), (gbb) fa0Var.H1.getValue(), (guj) ea0Var.P0.getValue());
            case 31:
                return new om8((pm8) fa0Var.p0.getValue(), (h79) fa0Var.u0.getValue(), (i8j) ea0Var.q0.getValue(), (pae) fa0Var.t0.getValue(), (hp8) fa0Var.s0.getValue(), (q29) fa0Var.f0.getValue(), (qn8) fa0Var.G2.getValue(), (jt8) fa0Var.e.getValue(), (l99) ea0Var.A1.getValue(), (i9a) fa0Var.m0.getValue(), (gbb) fa0Var.H1.getValue());
            case 32:
                return new fck((Context) fa0Var.c.b());
            case 33:
                return new fpc(ea0Var.b, ea0Var.d, (mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (wu4) ea0Var.h.b(), (p57) fa0Var.C.getValue(), (gw0) fa0Var.J0.getValue());
            case 34:
                zmh zmhVar = (zmh) fa0Var.a1.getValue();
                CinopsysDatabase cinopsysDatabase2 = (CinopsysDatabase) ea0Var.f.b();
                cinopsysDatabase2.getClass();
                return new pgc(zmhVar, cinopsysDatabase2.G());
            case 35:
                return new fy6((ey6) fa0Var.B3.getValue());
            case 36:
                return new c46(ea0Var.b, (Context) fa0Var.c.b(), ea0Var.d, (g71) ea0Var.w0.getValue(), (d46) fa0Var.K1.getValue(), (n61) fa0Var.r.getValue(), (ew0) fa0Var.W0.getValue(), (fc0) fa0Var.b2.getValue());
            case 37:
                return new qz((Context) fa0Var.c.b());
            case 38:
                return new or7((mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (ya8) ea0Var.D0.b(), (ob8) ea0Var.v.b(), (jt7) ea0Var.L0.b(), (qb9) ea0Var.I.b(), (l0f) fa0Var.U.getValue());
            case 39:
                return new x8f((s5f) fa0Var.E0.getValue(), (w7f) ea0Var.X.getValue(), (l0f) fa0Var.U.getValue());
            case 40:
                return new rhj((rcj) fa0Var.z1.getValue(), (wgj) ea0Var.d0.getValue());
            case 41:
                return new cme(ea0Var.b, (pti) ea0Var.U0.b(), (gui) ea0Var.i1.b(), (w1j) ea0Var.y.b(), (kfa) ea0Var.i0.getValue(), (w44) ea0Var.i2.b(), (v2j) ea0Var.m0.getValue(), (ixb) ea0Var.m2.getValue(), (zmh) fa0Var.a1.getValue(), (nd3) fa0Var.y.getValue(), (k65) ea0Var.G.getValue(), (ew0) fa0Var.W0.getValue(), (b2i) ea0Var.e0.b(), (obi) ea0Var.K.b(), (Map) ea0Var.h0.b(), (Map) fa0Var.V0.b(), (l0f) fa0Var.U.getValue(), (bjg) fa0Var.Y.getValue(), (h4d) fa0Var.l2.getValue(), (fc0) fa0Var.b2.getValue());
            case 42:
                x9i x9iVar = (x9i) fa0Var.k1.getValue();
                sci sciVar = (sci) ea0Var.h1.getValue();
                w0g w0gVar = (w0g) ea0Var.g1.b();
                CinopsysDatabase cinopsysDatabase3 = (CinopsysDatabase) ea0Var.f.b();
                cinopsysDatabase3.getClass();
                return new os5(x9iVar, sciVar, w0gVar, cinopsysDatabase3.s(), (lth) fa0Var.a0.getValue(), (ha7) fa0Var.o0.getValue(), (ock) fa0Var.U0.getValue(), ea0Var.d, (ac3) ea0Var.z.b());
            case 43:
                return new k0k(da3Var, (tzj) fa0Var.F1.getValue(), (w0g) ea0Var.g1.b());
            case 44:
                return new uw0((ew0) fa0Var.W0.getValue(), (zsg) fa0Var.g.getValue(), (Map) fa0Var.V0.b(), (iy0) fa0Var.K2.getValue(), (vc8) fa0Var.F.getValue(), (uqi) fa0Var.W1.getValue());
            case 45:
                return new c78((ob8) ea0Var.v.b(), (ph9) ea0Var.e2.getValue(), da3Var);
            case 46:
                wv0 wv0Var = ea0Var.b;
                z6c z6cVar = (z6c) ea0Var.M1.getValue();
                cd9 cd9Var = (cd9) ea0Var.J.getValue();
                l0f l0fVar = (l0f) fa0Var.U.getValue();
                vc8 vc8Var = (vc8) fa0Var.F.getValue();
                mv9 mv9Var = (mv9) ea0Var.j.b();
                ate ateVar = (ate) ea0Var.k.b();
                wu4 wu4Var = (wu4) ea0Var.h.b();
                ok2 ok2Var = (ok2) ea0Var.l.b();
                qb9 qb9Var = (qb9) ea0Var.I.b();
                gui guiVar = (gui) ea0Var.i1.b();
                zi8 zi8Var = new zi8(4);
                zi8Var.put(wv0.v, fa0Var.i2.getValue());
                zi8Var.put(wv0.w, fa0Var.h2.getValue());
                zi8Var.put(wv0.u, ea0Var.l2.getValue());
                zi8Var.put(wv0.x, fa0Var.k2.getValue());
                return new ixb(wv0Var, z6cVar, cd9Var, l0fVar, vc8Var, mv9Var, ateVar, wu4Var, ok2Var, qb9Var, guiVar, zi8Var.b(), (ew0) fa0Var.W0.getValue());
            case 47:
                return new p5i((xl0) ea0Var.r0.getValue(), (x9i) fa0Var.k1.getValue(), (ydi) fa0Var.n1.getValue(), (d82) ea0Var.R1.getValue(), (ac3) ea0Var.z.b());
            case 48:
                return new nma(ea0Var.b, (ahd) ea0Var.s.b(), (ya8) ea0Var.D0.b(), (ob8) ea0Var.v.b(), (utg) ea0Var.r.b(), (ate) ea0Var.k.b(), (gui) ea0Var.i1.b(), (bug) ea0Var.D.getValue(), (mbj) fa0Var.b0.getValue(), (guj) ea0Var.P0.getValue(), (cd9) ea0Var.J.getValue());
            case 49:
                return new ui9((w1j) ea0Var.y.b(), (mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (m45) ea0Var.m.b(), (ac3) ea0Var.z.b());
            default:
                ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                return null;
        }
    }

    public final Object h() {
        short s = this.t;
        fa0 fa0Var = (fa0) this.u;
        switch (s) {
            case 25:
                return new vr((Context) fa0Var.c.b());
            case 26:
                return new hri((s77) fa0Var.D.getValue(), (ce5) fa0Var.h3.getValue(), (hc3) fa0Var.b.getValue(), (fc0) fa0Var.b2.getValue());
            case 27:
                return new mpi((zj) fa0Var.p.getValue(), (ce5) fa0Var.h3.getValue(), (hc3) fa0Var.b.getValue());
            case 28:
                return new ce5((hc3) fa0Var.b.getValue(), (FirebaseAnalytics) fa0Var.f3.getValue(), (od5) fa0Var.g3.getValue(), (csb) fa0Var.L.getValue(), (Map) fa0Var.V0.b(), (ew0) fa0Var.W0.getValue());
            case 29:
                return od5.a();
            case 30:
                Context context = (Context) fa0Var.c.b();
                context.getClass();
                FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
                firebaseAnalytics.getClass();
                return firebaseAnalytics;
            case 31:
                return new qck((Context) fa0Var.c.b());
            case 32:
                return new bsh();
            case 33:
                CinopsysDatabase cinopsysDatabase = (CinopsysDatabase) fa0Var.l.getValue();
                cinopsysDatabase.getClass();
                return new l6k(cinopsysDatabase.O());
            case 34:
                return new v2k((rcj) fa0Var.z1.getValue());
            case 35:
                return new lxj((ew0) fa0Var.W0.getValue(), (ehj) fa0Var.q1.getValue());
            case 36:
                return new mkf((ew0) fa0Var.W0.getValue(), (p8f) fa0Var.I0.getValue());
            case 37:
                return new mhf((ha7) fa0Var.o0.getValue());
            case 38:
                return new vgf();
            case 39:
                return new j4e((zsg) fa0Var.g.getValue(), (Map) fa0Var.V1.b());
            case 40:
                return new t0d((zsg) fa0Var.g.getValue());
            case 41:
                return new rza();
            case 42:
                return new ql9((zsg) fa0Var.g.getValue());
            case 43:
                return new j49();
            case 44:
                return new i29((ew0) fa0Var.W0.getValue(), (hp8) fa0Var.s0.getValue());
            case 45:
                return new tz8((ha7) fa0Var.o0.getValue());
            case 46:
                return new x58();
            case 47:
                return new ir7((zsg) fa0Var.g.getValue(), (ur7) fa0Var.N2.getValue());
            case 48:
                return new ur7((Map) fa0Var.V1.b());
            case 49:
                return new uy0((p8f) fa0Var.I0.getValue(), (ehj) fa0Var.q1.getValue(), (hp8) fa0Var.s0.getValue(), (cn3) fa0Var.L2.getValue());
            default:
                ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                return null;
        }
    }

    public final Object k() {
        short s = this.t;
        ea0 ea0Var = (ea0) this.u;
        fa0 fa0Var = ea0Var.a;
        switch (s) {
            case 75:
                return new v8e((utg) ea0Var.r.b());
            case 76:
                return new e31(ea0Var.b, ea0Var.H1.q, (d5e) ea0Var.C0.getValue(), (zsg) fa0Var.g.getValue(), (w7) ea0Var.B.getValue(), (uva) ea0Var.A0.b());
            case 77:
                return new m69((jm8) fa0Var.H.getValue(), (t69) fa0Var.x0.getValue(), (e29) ea0Var.E1.getValue(), (wu4) ea0Var.h.b(), (p09) ea0Var.z1.getValue(), (w59) ea0Var.N.getValue(), (jt8) fa0Var.e.getValue(), (sp8) ea0Var.B1.getValue(), (l99) ea0Var.A1.getValue(), (hth) ea0Var.F1.getValue(), (gw8) ea0Var.C1.getValue(), (zsg) fa0Var.g.getValue(), (xx8) ea0Var.Z.getValue(), (my8) ea0Var.D1.getValue(), (i59) ea0Var.w1.getValue(), (qgh) ea0Var.Y.getValue());
            case 78:
                return new hth((ydi) fa0Var.n1.getValue(), (ha7) fa0Var.o0.getValue(), (ate) ea0Var.k.b(), (wu4) ea0Var.h.b());
            case 79:
                return new e29((t69) fa0Var.x0.getValue(), (j49) fa0Var.S2.getValue(), (utg) ea0Var.r.b(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (mv9) ea0Var.j.b(), (ok2) ea0Var.l.b(), (sc6) ea0Var.i.b(), (rza) fa0Var.U2.getValue(), (j4e) fa0Var.W2.getValue(), (w1j) ea0Var.y.b());
            case 80:
                return new my8((t69) fa0Var.x0.getValue(), (w1j) ea0Var.y.b(), (mv9) ea0Var.j.b(), (wu4) ea0Var.h.b(), (ate) ea0Var.k.b(), (tz8) fa0Var.Q2.getValue(), (y39) ea0Var.y1.getValue(), (rza) fa0Var.U2.getValue());
            case 81:
                return new gw8((t69) fa0Var.x0.getValue(), (utg) ea0Var.r.b(), (ya8) ea0Var.D0.b(), (ob8) ea0Var.v.b(), (jt7) ea0Var.L0.b(), (ahd) ea0Var.s.b(), (x58) fa0Var.P2.getValue());
            case 82:
                return new sp8((t69) fa0Var.x0.getValue(), (l99) ea0Var.A1.getValue(), (au8) ea0Var.x1.getValue(), (p09) ea0Var.z1.getValue(), (jt8) fa0Var.e.getValue(), (zsg) fa0Var.g.getValue());
            case 83:
                return new l99((mmg) ea0Var.z0.b());
            case 84:
                return new p09((t69) fa0Var.x0.getValue(), (tz8) fa0Var.Q2.getValue(), (yy0) ea0Var.M.getValue(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (mv9) ea0Var.j.b(), (w1j) ea0Var.y.b(), (ok2) ea0Var.l.b(), (sc6) ea0Var.i.b(), (q0b) ea0Var.l0.getValue(), (y39) ea0Var.y1.getValue(), (jt8) fa0Var.e.getValue());
            case 85:
                return new y39();
            case 86:
                return new au8((t69) fa0Var.x0.getValue(), (yy0) ea0Var.M.getValue(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (mv9) ea0Var.j.b());
            case 87:
                return new i59(ea0Var.d, (ao8) fa0Var.w0.getValue(), (w0g) ea0Var.g1.b());
            case 88:
                return new rof((vof) fa0Var.R0.getValue(), (gjf) ea0Var.r1.getValue(), (jkf) ea0Var.t1.getValue(), (kgf) ea0Var.V.getValue(), (lpf) ea0Var.U.getValue(), (cof) fa0Var.f.getValue(), (zsg) fa0Var.g.getValue(), (rpf) fa0Var.K0.getValue(), (a5f) ea0Var.o1.getValue(), (xof) ea0Var.u1.getValue(), (qef) ea0Var.q1.getValue(), (oqc) fa0Var.g0.getValue(), (qgh) ea0Var.Y.getValue());
            case 89:
                return new xof((mv9) ea0Var.j.b(), (wu4) ea0Var.h.b(), (w1j) ea0Var.y.b(), (zsg) fa0Var.g.getValue());
            case 90:
                return new jkf((vof) fa0Var.R0.getValue(), (eff) fa0Var.N0.getValue(), (ylf) ea0Var.s1.getValue(), (utg) ea0Var.r.b(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (mv9) ea0Var.j.b(), (w1j) ea0Var.y.b(), (sc6) ea0Var.i.b(), (m45) ea0Var.m.b(), (vgf) fa0Var.X2.getValue(), (rza) fa0Var.U2.getValue(), (j4e) fa0Var.W2.getValue());
            case 91:
                return new ylf((sc6) ea0Var.i.b());
            case 92:
                return new gjf((vof) fa0Var.R0.getValue(), (mhf) fa0Var.Y2.getValue(), (cof) fa0Var.f.getValue(), (yy0) ea0Var.M.getValue(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (mv9) ea0Var.j.b(), (sc6) ea0Var.i.b(), (qb9) ea0Var.I.b(), (aea) ea0Var.n.b(), (w1j) ea0Var.y.b(), (utg) ea0Var.r.b(), (vgf) fa0Var.X2.getValue(), (q0b) ea0Var.l0.getValue(), (v2j) ea0Var.m0.getValue());
            case 93:
                return new qef((eff) fa0Var.N0.getValue(), (rpf) fa0Var.K0.getValue(), (utg) ea0Var.r.b(), (ya8) ea0Var.D0.b(), (ob8) ea0Var.v.b(), (ahd) ea0Var.s.b(), (cof) fa0Var.f.getValue(), (daf) ea0Var.p1.getValue(), (x58) fa0Var.P2.getValue());
            case 94:
                return new daf((q0b) ea0Var.l0.getValue(), (mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (m45) ea0Var.m.b(), (mmg) ea0Var.z0.b(), (ahd) ea0Var.s.b());
            case 95:
                return new a5f((c5f) fa0Var.A0.getValue(), (rpf) fa0Var.K0.getValue(), (i8j) ea0Var.q0.getValue(), (pae) fa0Var.t0.getValue(), (p8f) fa0Var.I0.getValue(), (eaf) fa0Var.h0.getValue(), (i9a) fa0Var.m0.getValue(), (gbb) fa0Var.H1.getValue());
            case 96:
                fz6 fz6Var = (fz6) ea0Var.k1.getValue();
                kmg kmgVar = (kmg) ea0Var.l1.getValue();
                jph jphVar = (jph) fa0Var.i1.getValue();
                ne4 ne4Var = fa0Var.n1;
                ne4Var.getClass();
                return new kdi(fz6Var, kmgVar, jphVar, ne4Var, (odi) ea0Var.j1.getValue(), (utg) ea0Var.r.b(), (ct4) ea0Var.m1.getValue(), (zsg) fa0Var.g.getValue(), (qgh) ea0Var.Y.getValue());
            case 97:
                return new ct4((yy0) ea0Var.M.getValue(), (wu4) ea0Var.h.b());
            case 98:
                byte b = 27;
                return new kmg((utg) ea0Var.r.b(), (ydi) fa0Var.n1.getValue(), (ih2) ea0Var.j0.getValue(), (jq2) ea0Var.c1.b(), (sc6) ea0Var.i.b(), (ate) ea0Var.k.b(), (mv9) ea0Var.j.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (ok2) ea0Var.l.b(), (m45) ea0Var.m.b(), (ahd) ea0Var.s.b(), (rza) fa0Var.U2.getValue(), (u68) ea0Var.a1.getValue(), (kfa) ea0Var.i0.getValue(), new hi2((Object) new bg2((byte) 13), (byte) 22), new xw2((byte) 8), new akd(b), new xe8(b), (b76) ea0Var.Z0.b(), new hi2((byte) 8), (o72) fa0Var.u.getValue(), (j4e) fa0Var.W2.getValue(), (ha7) fa0Var.o0.getValue(), (w1j) ea0Var.y.b());
            case 99:
                return new fz6((odi) ea0Var.j1.getValue(), (f7i) ea0Var.f1.getValue(), (f1i) ea0Var.b1.getValue(), (u68) ea0Var.a1.getValue(), (kfa) ea0Var.i0.getValue(), (sci) ea0Var.h1.getValue(), (zsg) fa0Var.g.getValue(), (oqc) fa0Var.g0.getValue(), (jhh) ea0Var.C.getValue(), (v2j) ea0Var.m0.getValue(), (utg) ea0Var.r.b(), ea0Var.b, (ac3) fa0Var.m.getValue());
            default:
                ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                return null;
        }
    }

    public final Object l() {
        short s = this.t;
        ea0 ea0Var = (ea0) this.u;
        fa0 fa0Var = ea0Var.a;
        switch (s) {
            case 100:
                return new odi((ydi) fa0Var.n1.getValue(), (gui) ea0Var.i1.b(), (mmg) ea0Var.z0.b(), (ok2) ea0Var.l.b(), (m45) ea0Var.m.b(), new ya6(), (lth) fa0Var.a0.getValue(), (ac3) fa0Var.m.getValue());
            case 101:
                CinopsysDatabase cinopsysDatabase = (CinopsysDatabase) ea0Var.f.b();
                cinopsysDatabase.getClass();
                return cinopsysDatabase.T();
            case 102:
                return new sci(ea0Var.b, ea0Var.d, (x9i) fa0Var.k1.getValue(), (ew0) fa0Var.W0.getValue(), (w0g) ea0Var.g1.b(), (h4d) fa0Var.l2.getValue());
            case 103:
                CinopsysDatabase cinopsysDatabase2 = (CinopsysDatabase) ea0Var.f.b();
                cinopsysDatabase2.getClass();
                return cinopsysDatabase2.N();
            case 104:
                return new f7i((ahd) ea0Var.s.b(), (ydi) fa0Var.n1.getValue(), (mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (jq2) ea0Var.c1.b(), (pti) ea0Var.U0.b(), (sc6) ea0Var.i.b(), (jt7) ea0Var.L0.b(), (ok2) ea0Var.l.b(), (m45) ea0Var.m.b(), (utg) ea0Var.r.b(), (w1j) ea0Var.y.b(), (rvf) ea0Var.d1.b(), (h4d) fa0Var.l2.getValue(), (mt7) ea0Var.e1.getValue(), (q0b) ea0Var.l0.getValue(), (v2j) ea0Var.m0.getValue(), (ac3) fa0Var.m.getValue());
            case 105:
                return new mt7();
            case 106:
                CinopsysDatabase cinopsysDatabase3 = (CinopsysDatabase) ea0Var.f.b();
                cinopsysDatabase3.getClass();
                return cinopsysDatabase3.M();
            case 107:
                CinopsysDatabase cinopsysDatabase4 = (CinopsysDatabase) ea0Var.f.b();
                cinopsysDatabase4.getClass();
                return cinopsysDatabase4.m();
            case 108:
                return new f1i((ahd) ea0Var.s.b(), (ydi) fa0Var.n1.getValue(), (mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (ya8) ea0Var.D0.b(), (ob8) ea0Var.v.b(), (mmg) ea0Var.z0.b(), (w1j) ea0Var.y.b(), (jhh) ea0Var.C.getValue(), (h4d) fa0Var.l2.getValue(), (yia) fa0Var.J.getValue(), (h1f) ea0Var.Q.getValue(), (ql9) fa0Var.T2.getValue(), (ac3) fa0Var.m.getValue());
            case 109:
                return new u68(ea0Var.b, (utg) ea0Var.r.b(), (ya8) ea0Var.D0.b(), (ob8) ea0Var.v.b(), (m45) ea0Var.m.b(), (ahd) ea0Var.s.b(), (mmg) ea0Var.z0.b(), (ydi) fa0Var.n1.getValue(), (lth) fa0Var.a0.getValue(), (b76) ea0Var.Z0.b(), (bug) ea0Var.D.getValue(), (j4e) fa0Var.W2.getValue(), new bg2((byte) 10), (aq1) ea0Var.Y0.b(), (h4d) fa0Var.l2.getValue(), (x58) fa0Var.P2.getValue());
            case 110:
                return new b76();
            case 111:
                return new aq1();
            case 112:
                return new k2k((mbj) fa0Var.b0.getValue(), (n2k) fa0Var.G1.getValue(), (t9j) fa0Var.w1.getValue(), (l6k) fa0Var.c3.getValue(), (rkj) ea0Var.F0.getValue(), (xqj) ea0Var.G0.getValue(), (nhj) ea0Var.I0.getValue(), (qyj) ea0Var.W0.getValue(), (ixj) ea0Var.N0.getValue(), (qrj) ea0Var.T0.getValue(), (utj) ea0Var.V0.getValue(), (jjj) ea0Var.J0.getValue(), (fzj) fa0Var.E1.getValue(), (qck) fa0Var.e3.getValue(), (guj) ea0Var.P0.getValue(), (etj) ea0Var.c0.getValue(), (zsg) fa0Var.g.getValue(), (w1j) ea0Var.y.b(), (ya8) ea0Var.D0.b(), (fc0) fa0Var.b2.getValue(), (qgh) ea0Var.Y.getValue());
            case 113:
                return new qyj((mlj) ea0Var.H0.getValue(), (yy0) ea0Var.M.getValue(), (q0b) ea0Var.l0.getValue(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (mv9) ea0Var.j.b(), (sc6) ea0Var.i.b(), (w1j) ea0Var.y.b());
            case 114:
                return new utj((n2k) fa0Var.G1.getValue(), (yy0) ea0Var.M.getValue(), (zsg) fa0Var.g.getValue(), (pti) ea0Var.U0.b());
            case 115:
                CinopsysDatabase cinopsysDatabase5 = (CinopsysDatabase) ea0Var.f.b();
                cinopsysDatabase5.getClass();
                return cinopsysDatabase5.S();
            case 116:
                return new qrj((poj) ea0Var.R0.getValue(), (rnj) ea0Var.Q0.getValue(), (gqj) ea0Var.M0.getValue(), (zqj) ea0Var.S0.getValue(), (utg) ea0Var.r.b(), (zsg) fa0Var.g.getValue());
            case 117:
                return new zqj((mrj) ea0Var.O0.getValue(), (l6k) fa0Var.c3.getValue(), (j4e) fa0Var.W2.getValue(), (bug) ea0Var.D.getValue(), (ya8) ea0Var.D0.b());
            case 118:
                return new poj((erj) fa0Var.D1.getValue(), (mrj) ea0Var.O0.getValue(), (j4e) fa0Var.W2.getValue(), (ixj) ea0Var.N0.getValue(), (x58) fa0Var.P2.getValue(), (guj) ea0Var.P0.getValue(), (ya8) ea0Var.D0.b(), (am5) ea0Var.K0.b());
            case 119:
                return new rnj((erj) fa0Var.D1.getValue(), (mrj) ea0Var.O0.getValue(), (gqj) ea0Var.M0.getValue(), (j4e) fa0Var.W2.getValue(), (x58) fa0Var.P2.getValue(), (guj) ea0Var.P0.getValue(), (ya8) ea0Var.D0.b(), (ob8) ea0Var.v.b());
            case 120:
                return new guj((t9j) fa0Var.w1.getValue(), (mbj) fa0Var.b0.getValue());
            case 121:
                return new mrj((ha7) fa0Var.o0.getValue(), (utg) ea0Var.r.b(), (l6k) fa0Var.c3.getValue(), (ixj) ea0Var.N0.getValue());
            case 122:
                return new ixj((n2k) fa0Var.G1.getValue(), (fzj) fa0Var.E1.getValue(), (ha7) fa0Var.o0.getValue(), (j4e) fa0Var.W2.getValue(), (mbj) fa0Var.b0.getValue(), (rza) fa0Var.U2.getValue(), (utg) ea0Var.r.b(), (ate) ea0Var.k.b(), (mv9) ea0Var.j.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (sc6) ea0Var.i.b(), (m45) ea0Var.m.b(), (w1j) ea0Var.y.b(), (ikj) ea0Var.E0.getValue());
            case 123:
                return new gqj((erj) fa0Var.D1.getValue(), (l6k) fa0Var.c3.getValue(), (utg) ea0Var.r.b(), (ya8) ea0Var.D0.b(), (ob8) ea0Var.v.b(), (jt7) ea0Var.L0.b(), (am5) ea0Var.K0.b(), (ahd) ea0Var.s.b());
            case 124:
                CinopsysDatabase cinopsysDatabase6 = (CinopsysDatabase) ea0Var.f.b();
                cinopsysDatabase6.getClass();
                return cinopsysDatabase6.v();
            default:
                ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                return null;
        }
    }

    public final Object m() {
        mo6 mo6Var = mo6.q;
        mo6 mo6Var2 = mo6.t;
        pp6 pp6Var = pp6.E;
        ya6 ya6Var = ya6.N;
        short s = this.t;
        fa0 fa0Var = (fa0) this.u;
        byte b = 0;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        switch (s) {
            case 100:
                return new i83((z83) fa0Var.L1.getValue(), (gw0) fa0Var.J0.getValue(), (ew0) fa0Var.W0.getValue());
            case 101:
                return new z83((eo3) fa0Var.d.getValue());
            case 102:
                return new d46();
            case 103:
                return new p41();
            case 104:
                return new nph((rpf) fa0Var.K0.getValue(), (h79) fa0Var.u0.getValue(), (b3k) fa0Var.u1.getValue());
            case 105:
                return new gbb();
            case 106:
                jn6 jn6Var = (jn6) fa0Var.v1.getValue();
                ha7 ha7Var = (ha7) fa0Var.o0.getValue();
                jn6Var.getClass();
                ha7Var.getClass();
                return new n2k(new bm2(jn6Var, "https://api.wetrakr.com/", ha7Var, (vk1) null, k83.a, 8));
            case 107:
                jn6 jn6Var2 = (jn6) fa0Var.B1.getValue();
                ha7 ha7Var2 = (ha7) fa0Var.o0.getValue();
                jn6Var2.getClass();
                ha7Var2.getClass();
                return new tzj(new bm2(jn6Var2, "https://api.wetrakr.com/", ha7Var2, (vk1) null, k83.a, 8));
            case 108:
                jn6 jn6Var3 = (jn6) fa0Var.B1.getValue();
                ha7 ha7Var3 = (ha7) fa0Var.o0.getValue();
                jn6Var3.getClass();
                ha7Var3.getClass();
                return new fzj(new bm2(jn6Var3, "https://api.wetrakr.com/", ha7Var3, (vk1) null, k83.a, 8));
            case 109:
                jn6 jn6Var4 = (jn6) fa0Var.v1.getValue();
                ha7 ha7Var4 = (ha7) fa0Var.o0.getValue();
                jn6Var4.getClass();
                ha7Var4.getClass();
                return new erj(new bm2(jn6Var4, "https://api.wetrakr.com/", ha7Var4, (vk1) null, k83.a, 8));
            case 110:
                jn6 jn6Var5 = (jn6) fa0Var.B1.getValue();
                ha7 ha7Var5 = (ha7) fa0Var.o0.getValue();
                jn6Var5.getClass();
                ha7Var5.getClass();
                return new vdj(new bm2(jn6Var5, "https://api.wetrakr.com/", ha7Var5, (vk1) null, k83.a, 8));
            case 111:
                hna hnaVar = (hna) fa0Var.A1.getValue();
                i9a i9aVar = (i9a) fa0Var.m0.getValue();
                dyj dyjVar = (dyj) fa0Var.p1.getValue();
                ne4 ne4Var = fa0Var.u1;
                ne4Var.getClass();
                pxj pxjVar = (pxj) fa0Var.i0.getValue();
                ehj ehjVar = (ehj) fa0Var.q1.getValue();
                hnaVar.getClass();
                i9aVar.getClass();
                dyjVar.getClass();
                pxjVar.getClass();
                ehjVar.getClass();
                return ul8.a0(hnaVar, "Cinopsys/2.2.114", new ah(i9aVar, dyjVar, pxjVar, ehjVar, k60.q, ne4Var));
            case 112:
                return ya6Var.e("ui", ((Boolean) fa0Var.j0.b()).booleanValue());
            case 113:
                jn6 jn6Var6 = (jn6) fa0Var.y1.getValue();
                ha7 ha7Var6 = (ha7) fa0Var.o0.getValue();
                jn6Var6.getClass();
                ha7Var6.getClass();
                return new rcj(new bm2(jn6Var6, "https://api.wetrakr.com/", ha7Var6, (vk1) null, k83.a, 8));
            case 114:
                hna hnaVar2 = (hna) fa0Var.x1.getValue();
                i9a i9aVar2 = (i9a) fa0Var.m0.getValue();
                dyj dyjVar2 = (dyj) fa0Var.p1.getValue();
                hnaVar2.getClass();
                i9aVar2.getClass();
                dyjVar2.getClass();
                return ul8.a0(hnaVar2, "Cinopsys/2.2.114", new itj(i9aVar2, dyjVar2, b));
            case 115:
                Context context = (Context) fa0Var.c.b();
                boolean zBooleanValue = ((Boolean) fa0Var.j0.b()).booleanValue();
                ll9 ll9Var = (ll9) fa0Var.g1.getValue();
                context.getClass();
                ll9Var.getClass();
                gna gnaVar = new gna();
                no6 no6Var = new no6(pp6Var);
                if (zBooleanValue) {
                    mo6Var = mo6Var2;
                }
                no6Var.c = mo6Var;
                no6Var.c("Authorization");
                no6Var.c("wetrakr-api-key");
                gnaVar.c.add(no6Var);
                gnaVar.a(30L, timeUnit);
                gnaVar.y = ohk.b(60L, timeUnit);
                gnaVar.l = new hu1(new File(context.getCacheDir(), "wetrakr_catalog"), 20971520L);
                gnaVar.d.add(ll9Var);
                if (zBooleanValue) {
                    gnaVar.d.add(new skj("catalog"));
                }
                return new hna(gnaVar);
            case 116:
                jn6 jn6Var7 = (jn6) fa0Var.v1.getValue();
                ha7 ha7Var7 = (ha7) fa0Var.o0.getValue();
                jn6Var7.getClass();
                ha7Var7.getClass();
                return new t9j(new bm2(jn6Var7, "https://api.wetrakr.com/", ha7Var7, (vk1) null, k83.a, 8));
            case 117:
                hna hnaVar3 = (hna) fa0Var.o1.getValue();
                i9a i9aVar3 = (i9a) fa0Var.m0.getValue();
                dyj dyjVar3 = (dyj) fa0Var.p1.getValue();
                ne4 ne4Var2 = fa0Var.u1;
                ne4Var2.getClass();
                pxj pxjVar2 = (pxj) fa0Var.i0.getValue();
                ehj ehjVar2 = (ehj) fa0Var.q1.getValue();
                hnaVar3.getClass();
                i9aVar3.getClass();
                dyjVar3.getClass();
                pxjVar2.getClass();
                ehjVar2.getClass();
                return ul8.a0(hnaVar3, "Cinopsys/2.2.114", new ah(i9aVar3, dyjVar3, pxjVar2, ehjVar2, k60.t, ne4Var2));
            case 118:
                mbj mbjVar = (mbj) fa0Var.b0.getValue();
                ne4 ne4Var3 = fa0Var.t1;
                ne4Var3.getClass();
                ne4 ne4Var4 = fa0Var.t0;
                ne4Var4.getClass();
                return new b3k(mbjVar, ne4Var3, ne4Var4, (hc3) fa0Var.b.getValue());
            case 119:
                jn6 jn6Var8 = (jn6) fa0Var.s1.getValue();
                ha7 ha7Var8 = (ha7) fa0Var.o0.getValue();
                jn6Var8.getClass();
                ha7Var8.getClass();
                return new vbj(new bm2(jn6Var8, "https://api.wetrakr.com/", ha7Var8, (vk1) null, k83.a, 8));
            case 120:
                hna hnaVar4 = (hna) fa0Var.r1.getValue();
                i9a i9aVar4 = (i9a) fa0Var.m0.getValue();
                dyj dyjVar4 = (dyj) fa0Var.p1.getValue();
                hnaVar4.getClass();
                i9aVar4.getClass();
                dyjVar4.getClass();
                return ul8.a0(hnaVar4, "Cinopsys/2.2.114", new itj(i9aVar4, dyjVar4, (byte) 1));
            case 121:
                boolean zBooleanValue2 = ((Boolean) fa0Var.j0.b()).booleanValue();
                gna gnaVar2 = new gna();
                no6 no6Var2 = new no6(pp6Var);
                if (zBooleanValue2) {
                    mo6Var = mo6Var2;
                }
                no6Var2.c = mo6Var;
                no6Var2.c("Authorization");
                no6Var2.c("wetrakr-api-key");
                gnaVar2.c.add(no6Var2);
                gnaVar2.a(30L, timeUnit);
                gnaVar2.y = ohk.b(30L, timeUnit);
                gnaVar2.f = false;
                if (zBooleanValue2) {
                    gnaVar2.d.add(new skj("auth"));
                }
                return new hna(gnaVar2);
            case 122:
                return new ehj();
            case 123:
                final nd3 nd3Var = (nd3) fa0Var.y.getValue();
                final Context context2 = (Context) fa0Var.c.b();
                nd3Var.getClass();
                context2.getClass();
                return new dyj() { // from class: h9a
                    @Override // defpackage.dyj
                    public final String a() {
                        String strO = (String) nd3Var.b.q.getValue();
                        if (strO == null) {
                            strO = pp6.o(context2);
                        }
                        String upperCase = strO.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        return upperCase;
                    }
                };
            case 124:
                return ya6Var.e("sync", ((Boolean) fa0Var.j0.b()).booleanValue());
            default:
                ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                return null;
        }
    }

    public final Object s() {
        short s = this.t;
        fa0 fa0Var = (fa0) this.u;
        vk1 vk1Var = vk1.u;
        ja3 ja3Var = null;
        byte b = 0;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        switch (s) {
            case 125:
                jn6 jn6Var = (jn6) fa0Var.m1.getValue();
                ha7 ha7Var = (ha7) fa0Var.o0.getValue();
                jn6Var.getClass();
                ha7Var.getClass();
                return new ydi(new bm2(jn6Var, "https://api.trakt.tv/", ha7Var, vk1Var, (o83) null, 16));
            case 126:
                hna hnaVar = (hna) fa0Var.l1.getValue();
                i9a i9aVar = (i9a) fa0Var.m0.getValue();
                ne4 ne4Var = fa0Var.i1;
                ne4Var.getClass();
                ryh ryhVar = (ryh) fa0Var.c1.getValue();
                oqc oqcVar = (oqc) fa0Var.g0.getValue();
                hnaVar.getClass();
                i9aVar.getClass();
                ryhVar.getClass();
                oqcVar.getClass();
                return ul8.a0(hnaVar, "Cinopsys/2.2.114", new sz(ne4Var, i9aVar, ryhVar, oqcVar, k60.t));
            case 127:
                hu1 hu1Var = (hu1) fa0Var.f1.getValue();
                no6 no6Var = (no6) fa0Var.k0.getValue();
                ll9 ll9Var = (ll9) fa0Var.g1.getValue();
                hu1Var.getClass();
                no6Var.getClass();
                ll9Var.getClass();
                gna gnaVar = new gna();
                gnaVar.c.add(no6Var);
                gnaVar.a(30L, timeUnit);
                gnaVar.y = ohk.b(60L, timeUnit);
                gnaVar.l = hu1Var;
                gnaVar.d.add(ll9Var);
                return new hna(gnaVar);
            case 128:
                jn6 jn6Var2 = (jn6) fa0Var.j1.getValue();
                ha7 ha7Var2 = (ha7) fa0Var.o0.getValue();
                jn6Var2.getClass();
                ha7Var2.getClass();
                return new x9i(new bm2(jn6Var2, "https://api.trakt.tv/", ha7Var2, vk1Var, (o83) null, 16));
            case 129:
                hna hnaVar2 = (hna) fa0Var.h1.getValue();
                i9a i9aVar2 = (i9a) fa0Var.m0.getValue();
                ne4 ne4Var2 = fa0Var.i1;
                ne4Var2.getClass();
                ryh ryhVar2 = (ryh) fa0Var.c1.getValue();
                oqc oqcVar2 = (oqc) fa0Var.g0.getValue();
                hnaVar2.getClass();
                i9aVar2.getClass();
                ryhVar2.getClass();
                oqcVar2.getClass();
                return ul8.a0(hnaVar2, "Cinopsys/2.2.114", new sz(ne4Var2, i9aVar2, ryhVar2, oqcVar2, k60.q));
            case 130:
                lth lthVar = (lth) fa0Var.a0.getValue();
                ne4 ne4Var3 = fa0Var.e1;
                ne4Var3.getClass();
                i9a i9aVar3 = (i9a) fa0Var.m0.getValue();
                ne4 ne4Var4 = fa0Var.t0;
                ne4Var4.getClass();
                return new jph(lthVar, ne4Var3, i9aVar3, ne4Var4);
            case 131:
                hu1 hu1Var2 = (hu1) fa0Var.f1.getValue();
                no6 no6Var2 = (no6) fa0Var.k0.getValue();
                ll9 ll9Var2 = (ll9) fa0Var.g1.getValue();
                hu1Var2.getClass();
                no6Var2.getClass();
                ll9Var2.getClass();
                gna gnaVar2 = new gna();
                gnaVar2.c.add(no6Var2);
                gnaVar2.a(30L, timeUnit);
                gnaVar2.y = ohk.b(60L, timeUnit);
                gnaVar2.l = hu1Var2;
                gnaVar2.d.add(ll9Var2);
                return new hna(gnaVar2);
            case 132:
                return new ll9();
            case 133:
                Context context = (Context) fa0Var.c.b();
                context.getClass();
                return new hu1(new File(context.getCacheDir(), "trakt"), 10485760L);
            case 134:
                jn6 jn6Var3 = (jn6) fa0Var.d1.getValue();
                ha7 ha7Var3 = (ha7) fa0Var.o0.getValue();
                jn6Var3.getClass();
                ha7Var3.getClass();
                return new mth(new bm2(jn6Var3, "https://api.trakt.tv/", ha7Var3, (vk1) null, (o83) null, 24));
            case 135:
                hna hnaVar3 = (hna) fa0Var.b1.getValue();
                i9a i9aVar4 = (i9a) fa0Var.m0.getValue();
                ryh ryhVar3 = (ryh) fa0Var.c1.getValue();
                oqc oqcVar3 = (oqc) fa0Var.g0.getValue();
                hnaVar3.getClass();
                i9aVar4.getClass();
                ryhVar3.getClass();
                oqcVar3.getClass();
                return ul8.a0(hnaVar3, "Cinopsys/2.2.114", new y9a(ryhVar3, oqcVar3));
            case 136:
                return new ryh((hc3) fa0Var.b.getValue());
            case 137:
                no6 no6Var3 = (no6) fa0Var.k0.getValue();
                no6Var3.getClass();
                gna gnaVar3 = new gna();
                gnaVar3.c.add(no6Var3);
                gnaVar3.a(30L, timeUnit);
                gnaVar3.y = ohk.b(30L, timeUnit);
                gnaVar3.f = false;
                return new hna(gnaVar3);
            case 138:
                jn6 jn6Var4 = (jn6) fa0Var.Z0.getValue();
                ha7 ha7Var4 = (ha7) fa0Var.o0.getValue();
                jn6Var4.getClass();
                ha7Var4.getClass();
                return new zmh(new bm2(jn6Var4, "https://api.themoviedb.org/3/", ha7Var4, (vk1) null, (o83) null, 24));
            case 139:
                hna hnaVar4 = (hna) fa0Var.S0.getValue();
                i9a i9aVar5 = (i9a) fa0Var.m0.getValue();
                ulh ulhVar = (ulh) fa0Var.Y0.getValue();
                ui uiVar = (ui) fa0Var.X0.getValue();
                hnaVar4.getClass();
                i9aVar5.getClass();
                ulhVar.getClass();
                uiVar.getClass();
                return ul8.b0(hnaVar4, new ju0(i9aVar5, ulhVar, uiVar), 1);
            case 140:
                return new ulh();
            case 141:
                zsg zsgVar = (zsg) fa0Var.g.getValue();
                ew0 ew0Var = (ew0) fa0Var.W0.getValue();
                hc3 hc3Var = (hc3) fa0Var.b.getValue();
                zsgVar.getClass();
                ew0Var.getClass();
                hc3Var.getClass();
                xi xiVar = new xi();
                ual.Q(new kh5(di5.b(ew0Var.m, new wi(ja3Var, zsgVar, b)), new vi(xiVar, ja3Var, b), (byte) 2), hc3Var);
                return xiVar;
            case 142:
                return new ew0((zsg) fa0Var.g.getValue(), (Map) fa0Var.V0.b(), (hc3) fa0Var.b.getValue(), new az0(fa0Var), (pae) fa0Var.t0.getValue(), (ock) fa0Var.U0.getValue(), new fsc(new nck((Context) fa0Var.c.b()), (cja) fa0Var.T0.b(), new qz((Context) fa0Var.c.b())));
            case 143:
                return new ock((Context) fa0Var.c.b());
            case 144:
                return new kck((Context) fa0Var.c.b());
            case 145:
                Context context2 = (Context) fa0Var.c.b();
                no6 no6Var4 = (no6) fa0Var.k0.getValue();
                context2.getClass();
                no6Var4.getClass();
                hu1 hu1Var3 = new hu1(new File(context2.getCacheDir(), "tmdb"), 10485760L);
                rc4 rc4Var = new rc4();
                rc4Var.d(10);
                rc4Var.e(10);
                gna gnaVar4 = new gna();
                gnaVar4.a = rc4Var;
                ArrayList arrayList = gnaVar4.c;
                arrayList.add(no6Var4);
                arrayList.add(su1.b);
                gnaVar4.a(15L, timeUnit);
                gnaVar4.y = ohk.b(15L, timeUnit);
                gnaVar4.l = hu1Var3;
                return new hna(gnaVar4);
            case 146:
                jn6 jn6Var5 = (jn6) fa0Var.L0.getValue();
                ha7 ha7Var5 = (ha7) fa0Var.o0.getValue();
                jn6Var5.getClass();
                ha7Var5.getClass();
                return new vof(new bm2(jn6Var5, "https://api.simkl.com/", ha7Var5, vk1.t, (o83) null, 16));
            case 147:
                jn6 jn6Var6 = (jn6) fa0Var.P0.getValue();
                ha7 ha7Var6 = (ha7) fa0Var.o0.getValue();
                jn6Var6.getClass();
                ha7Var6.getClass();
                return new klf(new bm2(jn6Var6, "https://api.simkl.com/", ha7Var6, (vk1) null, (o83) null, 24));
            case 148:
                hna hnaVar5 = (hna) fa0Var.O0.getValue();
                i9a i9aVar6 = (i9a) fa0Var.m0.getValue();
                ne4 ne4Var5 = fa0Var.K0;
                ne4Var5.getClass();
                eaf eafVar = (eaf) fa0Var.h0.getValue();
                p8f p8fVar = (p8f) fa0Var.I0.getValue();
                oqc oqcVar4 = (oqc) fa0Var.g0.getValue();
                hnaVar5.getClass();
                i9aVar6.getClass();
                eafVar.getClass();
                p8fVar.getClass();
                oqcVar4.getClass();
                return ul8.a0(hnaVar5, "Cinopsys/2.2.114", new ah((Object) i9aVar6, (Object) eafVar, (Object) p8fVar, (Object) oqcVar4, (Object) ne4Var5, (byte) 2));
            case 149:
                hna hnaVar6 = (hna) fa0Var.H0.getValue();
                hnaVar6.getClass();
                gna gnaVarA = hnaVar6.a();
                gnaVarA.i = false;
                return new hna(gnaVarA);
            default:
                ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                return null;
        }
    }

    public final Object t() {
        short s = this.t;
        ea0 ea0Var = (ea0) this.u;
        fa0 fa0Var = ea0Var.a;
        switch (s) {
            case 150:
                wv0 wv0Var = ea0Var.b;
                x9i x9iVar = (x9i) fa0Var.k1.getValue();
                wvj wvjVar = (wvj) fa0Var.k2.getValue();
                qz8 qz8Var = (qz8) fa0Var.h2.getValue();
                mv9 mv9Var = (mv9) ea0Var.j.b();
                ate ateVar = (ate) ea0Var.k.b();
                rud rudVar = (rud) ea0Var.o.b();
                wu4 wu4Var = (wu4) ea0Var.h.b();
                qb9 qb9Var = (qb9) ea0Var.I.b();
                utg utgVar = (utg) ea0Var.r.b();
                sc6 sc6Var = (sc6) ea0Var.i.b();
                cd9 cd9Var = (cd9) ea0Var.J.getValue();
                bug bugVar = (bug) ea0Var.D.getValue();
                ne4 ne4Var = ea0Var.j0;
                ne4Var.getClass();
                jhh jhhVar = (jhh) ea0Var.C.getValue();
                bsh bshVar = (bsh) fa0Var.d3.getValue();
                mua muaVar = (mua) fa0Var.X1.getValue();
                ne4 ne4Var2 = ea0Var.P;
                ne4Var2.getClass();
                jgc jgcVar = ea0Var.h0;
                jgcVar.getClass();
                return new lxc(wv0Var, x9iVar, wvjVar, qz8Var, mv9Var, ateVar, rudVar, wu4Var, qb9Var, utgVar, sc6Var, cd9Var, bugVar, ne4Var, jhhVar, bshVar, muaVar, ne4Var2, jgcVar instanceof zj7 ? (zj7) jgcVar : new ne4(jgcVar), (ac3) ea0Var.z.b(), (w7) ea0Var.B.getValue());
            case 151:
                return new ih2((mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (utg) ea0Var.r.b(), (cd9) ea0Var.J.getValue(), new jy1((byte) 7));
            case 152:
                wv0 wv0Var2 = ea0Var.b;
                aea aeaVar = (aea) ea0Var.n.b();
                jbb jbbVar = (jbb) ea0Var.F.b();
                utg utgVar2 = (utg) ea0Var.r.b();
                rud rudVar2 = (rud) ea0Var.o.b();
                wu4 wu4Var2 = (wu4) ea0Var.h.b();
                mv9 mv9Var2 = (mv9) ea0Var.j.b();
                ate ateVar2 = (ate) ea0Var.k.b();
                bug bugVar2 = (bug) ea0Var.D.getValue();
                x9i x9iVar2 = (x9i) fa0Var.k1.getValue();
                gw0 gw0Var = (gw0) fa0Var.J0.getValue();
                cd9 cd9Var2 = (cd9) ea0Var.J.getValue();
                jgc jgcVar2 = ea0Var.h0;
                jgcVar2.getClass();
                zj7 ne4Var3 = jgcVar2 instanceof zj7 ? (zj7) jgcVar2 : new ne4(jgcVar2);
                mua muaVar2 = (mua) fa0Var.X1.getValue();
                ne4 ne4Var4 = ea0Var.P;
                ne4Var4.getClass();
                return new kfa(wv0Var2, aeaVar, jbbVar, utgVar2, rudVar2, wu4Var2, mv9Var2, ateVar2, bugVar2, x9iVar2, gw0Var, cd9Var2, ne4Var3, muaVar2, ne4Var4);
            case 153:
                gw0 gw0Var2 = (gw0) fa0Var.J0.getValue();
                ki6 ki6Var = (ki6) fa0Var.s2.getValue();
                j8i j8iVar = (j8i) ea0Var.f0.b();
                b2i b2iVar = (b2i) ea0Var.e0.b();
                obi obiVar = (obi) ea0Var.K.b();
                ne4 ne4Var5 = ea0Var.R;
                ne4Var5.getClass();
                return new gwh(gw0Var2, ki6Var, j8iVar, b2iVar, obiVar, ne4Var5, (x9i) fa0Var.k1.getValue(), (hhi) fa0Var.r2.getValue());
            case 154:
                return new j8i((x9i) fa0Var.k1.getValue());
            case 155:
                return new b2i((x9i) fa0Var.k1.getValue(), (zmh) fa0Var.a1.getValue(), (hhi) fa0Var.r2.getValue(), (nd3) fa0Var.y.getValue(), (ld8) fa0Var.Q1.getValue(), (ac3) ea0Var.z.b());
            case 156:
                gw0 gw0Var3 = (gw0) fa0Var.J0.getValue();
                rcj rcjVar = (rcj) fa0Var.z1.getValue();
                zmh zmhVar = (zmh) fa0Var.a1.getValue();
                hhi hhiVar = (hhi) fa0Var.r2.getValue();
                b4k b4kVar = (b4k) ea0Var.b0.getValue();
                yy0 yy0Var = (yy0) ea0Var.M.getValue();
                ate ateVar3 = (ate) ea0Var.k.b();
                mv9 mv9Var3 = (mv9) ea0Var.j.b();
                ne4 ne4Var6 = ea0Var.c0;
                ne4Var6.getClass();
                return new wgj(gw0Var3, rcjVar, zmhVar, hhiVar, b4kVar, yy0Var, ateVar3, mv9Var3, ne4Var6, (nd3) fa0Var.y.getValue(), (ld8) fa0Var.Q1.getValue());
            case 157:
                return new etj((zmh) fa0Var.a1.getValue(), (rcj) fa0Var.z1.getValue(), (h1k) ea0Var.O.getValue(), (qgh) ea0Var.Y.getValue(), (yy0) ea0Var.M.getValue(), (ql9) fa0Var.T2.getValue(), (h4d) fa0Var.l2.getValue(), (ate) ea0Var.k.b(), (mv9) ea0Var.j.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (w1j) ea0Var.y.b(), (ob8) ea0Var.v.b(), (nd3) fa0Var.y.getValue(), (ld8) fa0Var.Q1.getValue());
            case 158:
                return new b4k((h1k) ea0Var.O.getValue(), (zmh) fa0Var.a1.getValue(), (hhi) fa0Var.r2.getValue());
            case 159:
                gw0 gw0Var4 = (gw0) fa0Var.J0.getValue();
                zmh zmhVar2 = (zmh) fa0Var.a1.getValue();
                x9i x9iVar3 = (x9i) fa0Var.k1.getValue();
                rw8 rw8Var = (rw8) fa0Var.P1.getValue();
                eq8 eq8Var = (eq8) fa0Var.O1.getValue();
                hhi hhiVar2 = (hhi) fa0Var.r2.getValue();
                nd3 nd3Var = (nd3) fa0Var.y.getValue();
                ld8 ld8Var = (ld8) fa0Var.Q1.getValue();
                yy0 yy0Var2 = (yy0) ea0Var.M.getValue();
                ate ateVar4 = (ate) ea0Var.k.b();
                rud rudVar3 = (rud) ea0Var.o.b();
                wu4 wu4Var3 = (wu4) ea0Var.h.b();
                ne4 ne4Var7 = ea0Var.N;
                ne4Var7.getClass();
                ne4 ne4Var8 = ea0Var.Z;
                ne4Var8.getClass();
                return new ep8(gw0Var4, zmhVar2, x9iVar3, rw8Var, eq8Var, hhiVar2, nd3Var, ld8Var, yy0Var2, ateVar4, rudVar3, wu4Var3, ne4Var7, ne4Var8);
            case 160:
                return new xx8((t69) fa0Var.x0.getValue(), (zmh) fa0Var.a1.getValue(), (w59) ea0Var.N.getValue(), (qgh) ea0Var.Y.getValue(), (yy0) ea0Var.M.getValue(), (ql9) fa0Var.T2.getValue(), (h4d) fa0Var.l2.getValue(), (ate) ea0Var.k.b(), (mv9) ea0Var.j.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (w1j) ea0Var.y.b());
            case 161:
                return new qgh((jhh) ea0Var.C.getValue(), (h4d) fa0Var.l2.getValue(), (yia) fa0Var.J.getValue(), (ate) ea0Var.k.b(), (mv9) ea0Var.j.b(), (ob8) ea0Var.v.b());
            case 162:
                m6f m6fVar = (m6f) fa0Var.M0.getValue();
                klf klfVar = (klf) fa0Var.Q0.getValue();
                u5f u5fVar = (u5f) fa0Var.F0.getValue();
                fff fffVar = (fff) fa0Var.N1.getValue();
                gw0 gw0Var5 = (gw0) fa0Var.J0.getValue();
                i9a i9aVar = (i9a) fa0Var.m0.getValue();
                ate ateVar5 = (ate) ea0Var.k.b();
                mv9 mv9Var4 = (mv9) ea0Var.j.b();
                zmh zmhVar3 = (zmh) fa0Var.a1.getValue();
                hhi hhiVar3 = (hhi) fa0Var.r2.getValue();
                gnf gnfVar = (gnf) ea0Var.L.getValue();
                inf infVar = (inf) ea0Var.S.getValue();
                cqf cqfVar = (cqf) ea0Var.W.getValue();
                yy0 yy0Var3 = (yy0) ea0Var.M.getValue();
                ne4 ne4Var9 = ea0Var.R;
                ne4Var9.getClass();
                ne4 ne4Var10 = ea0Var.V;
                ne4Var10.getClass();
                return new w7f(m6fVar, klfVar, u5fVar, fffVar, gw0Var5, i9aVar, ateVar5, mv9Var4, zmhVar3, hhiVar3, gnfVar, infVar, cqfVar, yy0Var3, ne4Var9, ne4Var10);
            case 163:
                return new cqf((yy0) ea0Var.M.getValue(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b());
            case 164:
                return new kgf((m6f) fa0Var.M0.getValue(), (zmh) fa0Var.a1.getValue(), (yy0) ea0Var.M.getValue(), (ate) ea0Var.k.b(), (mv9) ea0Var.j.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (qb9) ea0Var.I.b(), (w1j) ea0Var.y.b(), (cd9) ea0Var.J.getValue(), (gnf) ea0Var.L.getValue(), (zsg) fa0Var.g.getValue(), (h4d) fa0Var.l2.getValue(), (ql9) fa0Var.T2.getValue(), (inf) ea0Var.S.getValue(), (lpf) ea0Var.U.getValue());
            case 165:
                return new lpf((jhh) ea0Var.C.getValue(), (ajh) ea0Var.T.getValue(), (ate) ea0Var.k.b(), (mv9) ea0Var.j.b(), (h4d) fa0Var.l2.getValue(), (yia) fa0Var.J.getValue());
            case 166:
                return new ajh((zmh) fa0Var.a1.getValue(), (jhh) ea0Var.C.getValue(), (ate) ea0Var.k.b(), (mv9) ea0Var.j.b(), (qb9) ea0Var.I.b(), (ahd) ea0Var.s.b());
            case 167:
                return new inf((wu4) ea0Var.h.b(), (rud) ea0Var.o.b());
            case 168:
                return new ff9(ea0Var.b, (mv9) ea0Var.j.b(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (utg) ea0Var.r.b(), (w1j) ea0Var.y.b(), (l0f) fa0Var.U.getValue(), new pp6((byte) 29), (h1f) ea0Var.Q.getValue());
            case 169:
                return new h1f((ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (w1j) ea0Var.y.b(), (aea) ea0Var.n.b(), (sc6) ea0Var.i.b(), (ahd) ea0Var.s.b());
            case 170:
                wv0 wv0Var3 = ea0Var.b;
                jgc jgcVar3 = ea0Var.K;
                jgcVar3.getClass();
                zj7 ne4Var11 = jgcVar3 instanceof zj7 ? (zj7) jgcVar3 : new ne4(jgcVar3);
                m6f m6fVar2 = (m6f) fa0Var.M0.getValue();
                gnf gnfVar2 = (gnf) ea0Var.L.getValue();
                ate ateVar6 = (ate) ea0Var.k.b();
                rud rudVar4 = (rud) ea0Var.o.b();
                wu4 wu4Var4 = (wu4) ea0Var.h.b();
                ne4 ne4Var12 = ea0Var.N;
                ne4Var12.getClass();
                ne4 ne4Var13 = ea0Var.O;
                ne4Var13.getClass();
                return new q0e(wv0Var3, ne4Var11, m6fVar2, gnfVar2, ateVar6, rudVar4, wu4Var4, ne4Var12, ne4Var13, (zmh) fa0Var.a1.getValue());
            case 171:
                return new h1k((rcj) fa0Var.z1.getValue(), (yy0) ea0Var.M.getValue(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (w1j) ea0Var.y.b());
            case 172:
                return new w59((t69) fa0Var.x0.getValue(), (zmh) fa0Var.a1.getValue(), (ydi) fa0Var.n1.getValue(), (ha7) fa0Var.o0.getValue(), (tz8) fa0Var.Q2.getValue(), (yy0) ea0Var.M.getValue(), (ate) ea0Var.k.b(), (rud) ea0Var.o.b(), (wu4) ea0Var.h.b(), (w1j) ea0Var.y.b());
            case 173:
                return new yy0(ea0Var.b, (ahd) ea0Var.s.b());
            case 174:
                return new gnf((wu4) ea0Var.h.b(), (rud) ea0Var.o.b());
            default:
                ds.r(bjb.n("Unexpected SwitchingProvider id: ", s));
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public da0(ea0 ea0Var, int i) {
        this.u = ea0Var;
        this.t = i;
    }

    public /* synthetic */ da0() {
    }
}
