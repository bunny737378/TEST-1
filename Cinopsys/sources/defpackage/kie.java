package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class kie extends pzi {
    public final ew0 A;
    public final gw0 B;
    public final fz6 C;
    public final odi D;
    public final ce5 E;
    public final cd9 F;
    public final hhi G;
    public final vgl H;
    public final h4d I;
    public final p57 J;
    public final q6c K;
    public final mi4 L;
    public final s98 M;
    public final l98 N;
    public final n61 O;
    public final gui P;
    public final m45 Q;
    public final ya8 R;
    public final mv9 S;
    public final ate T;
    public final eu7 U;
    public final bjg V;
    public final fc0 W;
    public final hri X;
    public final hc3 Y;
    public final hc3 Z;
    public final nck a0;
    public final wv0 b;
    public final ock b0;
    public final gbb c;
    public final qz c0;
    public final uy0 d;
    public final ld8 d0;
    public final l0f e;
    public final akd e0;
    public final l7h f;
    public final fck f0;
    public final ia5 g;
    public final ef8 g0 = new ef8("SettingsVM");
    public final zj h;
    public final n5g h0;
    public final hg7 i;
    public final oyc i0;
    public final nd3 j;
    public final oyc j0;
    public final pd3 k;
    public final n5g k0;
    public final zsg l;
    public final rp1 l0;
    public final csb m;
    public final t32 m0;
    public final z6a n;
    public final rp1 n0;
    public final yb4 o;
    public final t32 o0;
    public final ca1 p;
    public final xrb p0;
    public final pe8 q;
    public final g87 q0;
    public final Map r;
    public final Map s;
    public final ir7 t;
    public final utg u;
    public final i29 v;
    public final mkf w;
    public final lxj x;
    public final v8e y;
    public final uw0 z;

    public kie(wv0 wv0Var, gbb gbbVar, uy0 uy0Var, l0f l0fVar, l7h l7hVar, ia5 ia5Var, zj zjVar, hg7 hg7Var, nd3 nd3Var, pd3 pd3Var, zsg zsgVar, csb csbVar, z6a z6aVar, yb4 yb4Var, ca1 ca1Var, pe8 pe8Var, Map map, Map map2, ir7 ir7Var, utg utgVar, i29 i29Var, mkf mkfVar, lxj lxjVar, v8e v8eVar, uw0 uw0Var, ew0 ew0Var, gw0 gw0Var, fz6 fz6Var, odi odiVar, ce5 ce5Var, cd9 cd9Var, hhi hhiVar, vgl vglVar, h4d h4dVar, p57 p57Var, q6c q6cVar, mi4 mi4Var, s98 s98Var, l98 l98Var, n61 n61Var, gui guiVar, m45 m45Var, ya8 ya8Var, mv9 mv9Var, ate ateVar, eu7 eu7Var, bjg bjgVar, fc0 fc0Var, hri hriVar, hc3 hc3Var, hc3 hc3Var2, nck nckVar, ock ockVar, qz qzVar, ld8 ld8Var, akd akdVar, fck fckVar) {
        wb1 wb1Var;
        Object value;
        this.b = wv0Var;
        this.c = gbbVar;
        this.d = uy0Var;
        this.e = l0fVar;
        this.f = l7hVar;
        this.g = ia5Var;
        this.h = zjVar;
        this.i = hg7Var;
        this.j = nd3Var;
        this.k = pd3Var;
        this.l = zsgVar;
        this.m = csbVar;
        this.n = z6aVar;
        this.o = yb4Var;
        this.p = ca1Var;
        this.q = pe8Var;
        this.r = map;
        this.s = map2;
        this.t = ir7Var;
        this.u = utgVar;
        this.v = i29Var;
        this.w = mkfVar;
        this.x = lxjVar;
        this.y = v8eVar;
        this.z = uw0Var;
        this.A = ew0Var;
        this.B = gw0Var;
        this.C = fz6Var;
        this.D = odiVar;
        this.E = ce5Var;
        this.F = cd9Var;
        this.G = hhiVar;
        this.H = vglVar;
        this.I = h4dVar;
        this.J = p57Var;
        this.K = q6cVar;
        this.L = mi4Var;
        this.M = s98Var;
        this.N = l98Var;
        this.O = n61Var;
        this.P = guiVar;
        this.Q = m45Var;
        this.R = ya8Var;
        this.S = mv9Var;
        this.T = ateVar;
        this.U = eu7Var;
        this.V = bjgVar;
        this.W = fc0Var;
        this.X = hriVar;
        this.Y = hc3Var;
        this.Z = hc3Var2;
        this.a0 = nckVar;
        this.b0 = ockVar;
        this.c0 = qzVar;
        this.d0 = ld8Var;
        this.e0 = akdVar;
        this.f0 = fckVar;
        String strG = h4dVar.a.g("settings_banner");
        if (xcg.X0(strG)) {
            wb1Var = new wb1();
        } else {
            try {
                wb1Var = (wb1) h4dVar.c.b(wb1.Companion.serializer(), strG);
            } catch (Exception e) {
                vc7 vc7Var = ef8.b;
                leg.g0("RemoteConfigManager", "Failed to parse banner config: ".concat(strG), e);
                wb1Var = new wb1();
            }
        }
        wb1 wb1Var2 = wb1Var;
        a9g a9gVarE = this.I.e();
        v4c.q.getClass();
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        q95 q95Var = new q95();
        wv0.Companion.getClass();
        wv0 wv0Var2 = wv0.q;
        v4c v4cVar = v4c.t;
        v30 v30Var = v30.u;
        q6h q6hVar = q6h.x;
        i4 i4Var = i4.u;
        dvf dvfVar = dvf.t;
        j7a j7aVar = j7a.u;
        kb0 kb0Var = kb0.ENGLISH;
        tl9 tl9Var = tl9.u;
        ws3 ws3Var = ws3.v;
        lw3 lw3Var = lw3.t;
        mx3 mx3Var = mx3.t;
        mp4 mp4Var = mp4.q;
        i41 i41Var = i41.v;
        n5g n5gVarA = o5g.a(new lhe(wb1Var2, false, false, false, false, false, v4cVar, false, v30Var, q6hVar, i4Var, false, vdbVar, dvfVar, j7aVar, kb0Var, true, tl9Var, ws3Var, false, true, q95Var, lw3Var, mx3Var, mp4Var, null, false, true, true, true, true, true, true, true, true, true, true, false, true, true, true, false, false, false, false, false, false, false, false, false, false, false, false, true, false, wv0Var2, 0, false, null, 0, null, false, false, null, false, false, a9gVarE, false, false, false, false, false, i41Var, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, i41Var, null, "", false, 0L, 0L, false, false, false, false, null, null, false, false, false, dvfVar, false, null, null, false, false));
        this.h0 = n5gVarA;
        this.i0 = rn3.s(n5gVarA);
        f42 f42VarB = di5.b(new ba0(this.b, (byte) 7), new yhe((byte) 3, null, this));
        l0f l0fVar2 = this.e;
        oyc oycVar = l0fVar2.b;
        l7h l7hVar2 = this.f;
        oyc oycVar2 = l7hVar2.c;
        oyc oycVar3 = l7hVar2.d;
        zsg zsgVar2 = this.l;
        ual.Q(new kh5(bv3.n(oycVar, oycVar2, oycVar3, f42VarB, zsgVar2.c, new eie(null)), new aie((byte) 9, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(new c83(l7hVar2.b, this.z.e, new g72(this, null, (byte) 1), (byte) 1), new aie((byte) 10, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(new c83(l7hVar2.f, this.g.c(), new mo3(3, null, (byte) 5), (byte) 1), new aie((byte) 11, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(l0fVar2.j, new aie((byte) 12, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(l7hVar2.e, new aie((byte) 13, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(l0fVar2.c, new zhe((byte) 14, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(l0fVar2.d, new zhe((byte) 13, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(zsgVar2.d, new aie((byte) 8, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(zsgVar2.e, new uhe((byte) 1, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(this.h.g, new uhe((byte) 2, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(this.i.f, new aie((byte) 5, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(this.j.c, new aie((byte) 1, null, this), (byte) 2), e9e.r(this));
        csb csbVar2 = this.m;
        ual.Q(new kh5(new c83(csbVar2.b, csbVar2.c, new yv0(3, null, (byte) 1), (byte) 1), new aie((byte) 14, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(this.n.c, new aie((byte) 7, null, this), (byte) 2), e9e.r(this));
        yb4 yb4Var2 = this.o;
        ual.Q(new kh5(new nw0(new rg5[]{yb4Var2.b, yb4Var2.c, yb4Var2.h, yb4Var2.d, yb4Var2.e, yb4Var2.f, yb4Var2.g, yb4Var2.i, yb4Var2.j, yb4Var2.k, yb4Var2.l}, (byte) 4), new aie((byte) 2, null, this), (byte) 2), e9e.r(this));
        ca1 ca1Var2 = this.p;
        ual.Q(new kh5(ca1Var2.c, new aie((byte) 0, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(ca1Var2.b, new zhe((byte) 3, null, this), (byte) 2), e9e.r(this));
        ja3 ja3Var = null;
        i53.A(e9e.r(this), null, null, new zhe((byte) 5, ja3Var, this), 3);
        i53.A(e9e.r(this), null, null, new zhe((byte) 1, ja3Var, this), 3);
        i53.A(e9e.r(this), null, null, new zhe((byte) 2, ja3Var, this), 3);
        i53.A(e9e.r(this), null, null, new zhe((byte) 11, ja3Var, this), 3);
        i53.A(e9e.r(this), null, null, new zhe((byte) 12, ja3Var, this), 3);
        i53.A(e9e.r(this), null, null, new zhe((byte) 4, ja3Var, this), 3);
        i53.A(e9e.r(this), null, null, new zhe((byte) 15, ja3Var, this), 3);
        i53.A(e9e.r(this), null, null, new zhe((byte) 0, ja3Var, this), 3);
        bjg bjgVar2 = this.V;
        ual.Q(new kh5(new c83(bjgVar2.b, bjgVar2.c, new yv0(3, null, (byte) 2), (byte) 1), new aie((byte) 16, null, this), (byte) 2), e9e.r(this));
        p57 p57Var2 = this.J;
        ual.Q(new kh5(p57Var2.b, new zhe((byte) 6, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(p57Var2.c, new zhe((byte) 7, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(p57Var2.d, new zhe((byte) 8, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(p57Var2.e, new zhe((byte) 9, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(this.K.b, new aie((byte) 15, null, this), (byte) 2), e9e.r(this));
        n61 n61Var2 = this.O;
        ual.Q(new kh5(bv3.n(n61Var2.c, n61Var2.d, n61Var2.n, n61Var2.e, n61Var2.f, new cie(null, (byte) 0)), new aie((byte) 4, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(this.O.o, new aie((byte) 3, null, this), (byte) 2), e9e.r(this));
        ual.Q(di5.b(((c46) this.L).j, new ci5((Object) new die((byte) 0, null, this), (ja3) null, (byte) 0)), e9e.r(this));
        n61 n61Var3 = this.O;
        ual.Q(new kh5(bv3.n(n61Var3.g, n61Var3.h, n61Var3.i, n61Var3.j, n61Var3.k, new cie(null, (byte) 1)), new aie((byte) 6, null, this), (byte) 2), e9e.r(this));
        ual.Q(new kh5(n61Var3.l, new zhe((byte) 10, null, this), (byte) 2), e9e.r(this));
        ual.Q(di5.b(this.M.f, new ci5((Object) new die((byte) 1, null, this), (ja3) null, (byte) 0)), e9e.r(this));
        this.k.getClass();
        List list = pd3.a;
        do {
            value = n5gVarA.getValue();
        } while (!n5gVarA.i(value, lhe.a((lhe) value, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, list, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -16777217, -1, -1, 16777215)));
        c83 c83Var = this.z.f;
        ba0 ba0Var = new ba0(this.b, (byte) 7);
        ew0 ew0Var2 = this.A;
        this.j0 = rn3.W(bv3.o(c83Var, ba0Var, ew0Var2.s, ew0Var2.l, new w01(5, null, (byte) 1)), e9e.r(this), new a5g(5000L), new rkg(this.z.a(), this.b));
        this.k0 = this.c.e;
        rp1 rp1VarD = rn3.d(-2, 6, null);
        this.l0 = rp1VarD;
        this.m0 = nal.F(rp1VarD);
        rp1 rp1VarD2 = rn3.d(-2, 6, null);
        this.n0 = rp1VarD2;
        this.o0 = nal.F(rp1VarD2);
        this.p0 = this.l.o;
        ws4 ws4Var = wv0.z;
        ArrayList arrayList = new ArrayList(rl2.t0(ws4Var, 10));
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            wv0 wv0Var3 = (wv0) g2Var.next();
            arrayList.add(new my0(this.l.m(wv0Var3), wv0Var3, (byte) 22));
        }
        this.q0 = new g87((rg5[]) ql2.y1(arrayList).toArray(new rg5[0]), (byte) 4);
    }

    public final void e() {
        i53.A(e9e.r(this), null, null, new k62(this, null, (byte) 13), 3);
    }

    public final void f() {
        nck.b(this.a0, 18);
    }

    public final void g(String str, gt5 gt5Var) {
        i53.A(this.Y, null, null, new sec(gt5Var, this, str, null, (byte) 7), 3);
    }

    public final void h(pfe pfeVar) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        Object value7;
        Object value8;
        Object value9;
        Object value10;
        Object value11;
        Object value12;
        Object value13;
        Object value14;
        Object value15;
        Object value16;
        Object value17;
        Object value18;
        Object value19;
        Object value20;
        Object value21;
        Object value22;
        Object value23;
        Object value24;
        Object value25;
        pfeVar.getClass();
        byte b = 6;
        byte b2 = 3;
        ja3 ja3Var = null;
        if (pfeVar instanceof mee) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b), 3);
            return;
        }
        byte b3 = 17;
        if (pfeVar instanceof rde) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b3), 3);
            return;
        }
        if (pfeVar instanceof tee) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, (byte) 28), 3);
            return;
        }
        if (pfeVar instanceof aee) {
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, b), 3);
            return;
        }
        byte b4 = 10;
        if (pfeVar instanceof jfe) {
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, b4), 3);
            return;
        }
        byte b5 = 13;
        if (pfeVar instanceof pde) {
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, b5), 3);
            return;
        }
        byte b6 = 16;
        if (pfeVar instanceof ode) {
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, b6), 3);
            return;
        }
        if (pfeVar instanceof yee) {
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, b3), 3);
            return;
        }
        if (pfeVar instanceof mde) {
            i53.A(e9e.r(this), null, null, new uhe(b2, ja3Var, this), 3);
            return;
        }
        byte b7 = 0;
        if (pfeVar instanceof zde) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b7), 3);
            return;
        }
        byte b8 = 1;
        if (pfeVar instanceof see) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b8), 3);
            return;
        }
        byte b9 = 2;
        if (pfeVar instanceof sde) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b9), 3);
            return;
        }
        boolean z = pfeVar instanceof tde;
        n5g n5gVar = this.h0;
        if (z) {
            i53.A(e9e.r(this), null, null, new epc(b2, ja3Var, this, pfeVar), 3);
            do {
                value25 = n5gVar.getValue();
            } while (!n5gVar.i(value25, lhe.a((lhe) value25, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -67108865, -1, -1, 16777215)));
            return;
        }
        if (pfeVar instanceof ofe) {
            do {
                value24 = n5gVar.getValue();
            } while (!n5gVar.i(value24, lhe.a((lhe) value24, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -67108865, -1, -1, 16777215)));
            return;
        }
        if (pfeVar instanceof cde) {
            do {
                value23 = n5gVar.getValue();
            } while (!n5gVar.i(value23, lhe.a((lhe) value23, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -67108865, -1, -1, 16777215)));
            return;
        }
        if (pfeVar instanceof nee) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b2), 3);
            return;
        }
        byte b10 = 4;
        if (pfeVar instanceof ree) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b10), 3);
            return;
        }
        byte b11 = 5;
        if (pfeVar instanceof vde) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b11), 3);
            return;
        }
        byte b12 = 7;
        if (pfeVar instanceof oee) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b12), 3);
            return;
        }
        byte b13 = 8;
        if (pfeVar instanceof kfe) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b13), 3);
            return;
        }
        byte b14 = 9;
        if (pfeVar instanceof wde) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b14), 3);
            return;
        }
        if (pfeVar instanceof xde) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b4), 3);
            return;
        }
        byte b15 = 11;
        if (pfeVar instanceof ude) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b15), 3);
            return;
        }
        byte b16 = 12;
        if (pfeVar instanceof qde) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b16), 3);
            return;
        }
        if (pfeVar instanceof fee) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b5), 3);
            return;
        }
        byte b17 = 14;
        if (pfeVar instanceof gee) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b17), 3);
            return;
        }
        byte b18 = 15;
        if (pfeVar instanceof eee) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b18), 3);
            return;
        }
        if (pfeVar instanceof iee) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, b6), 3);
            return;
        }
        if (pfeVar instanceof hee) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, (byte) 18), 3);
            return;
        }
        if (pfeVar instanceof kee) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, (byte) 19), 3);
            return;
        }
        if (pfeVar instanceof lee) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, (byte) 20), 3);
            return;
        }
        if (pfeVar instanceof jee) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, (byte) 21), 3);
            return;
        }
        if (pfeVar instanceof cee) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, (byte) 22), 3);
            return;
        }
        if (pfeVar instanceof dee) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, (byte) 23), 3);
            return;
        }
        if (pfeVar instanceof bee) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, (byte) 24), 3);
            return;
        }
        if (pfeVar instanceof hfe) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, (byte) 25), 3);
            return;
        }
        if (pfeVar instanceof gfe) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, (byte) 26), 3);
            return;
        }
        if (pfeVar instanceof ffe) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, (byte) 27), 3);
            return;
        }
        if (pfeVar instanceof zee) {
            i53.A(e9e.r(this), null, null, new fie(this, pfeVar, ja3Var, (byte) 29), 3);
            return;
        }
        if (pfeVar instanceof bfe) {
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, b7), 3);
            return;
        }
        if (pfeVar instanceof cfe) {
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, b8), 3);
            return;
        }
        if (pfeVar instanceof afe) {
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, b9), 3);
            return;
        }
        if (pfeVar instanceof efe) {
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, b2), 3);
            return;
        }
        if (pfeVar instanceof dfe) {
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, b10), 3);
            return;
        }
        if (pfeVar instanceof dde) {
            f();
            return;
        }
        if (pfeVar instanceof pce) {
            e();
            return;
        }
        boolean z2 = pfeVar instanceof oce;
        ce5 ce5Var = this.E;
        if (z2) {
            String strA = ((oce) pfeVar).a();
            String lowerCase = ((lhe) n5gVar.getValue()).a.b.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            ce5Var.b(new jp(strA, lowerCase));
            return;
        }
        if (pfeVar instanceof vce) {
            String str = ((lhe) n5gVar.getValue()).a.b;
            ce5Var.b(new kp(str));
            i53.A(e9e.r(this), null, null, new sbe(b2, ja3Var, this, str), 3);
            return;
        }
        if (pfeVar instanceof hde) {
            ce5Var.b(ep.a);
            do {
                value22 = n5gVar.getValue();
            } while (!n5gVar.i(value22, lhe.a((lhe) value22, false, true, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -5, -1, -1, 16777215)));
            return;
        }
        if (pfeVar instanceof ide) {
            do {
                value21 = n5gVar.getValue();
            } while (!n5gVar.i(value21, lhe.a((lhe) value21, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -5, -1, -1, 16777215)));
            return;
        }
        if (pfeVar instanceof ife) {
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, b11), 3);
            return;
        }
        if (pfeVar instanceof uee) {
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, b12), 3);
            return;
        }
        if (pfeVar instanceof vee) {
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, (byte) 8), 3);
            return;
        }
        if (pfeVar instanceof wee) {
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, b14), 3);
            return;
        }
        if (pfeVar instanceof ede) {
            i53.A(e9e.r(this), null, null, new rzd((byte) 6, ja3Var, (Object) this, (Object) pfeVar), 3);
            return;
        }
        if (pfeVar instanceof uce) {
            do {
                value20 = n5gVar.getValue();
            } while (!n5gVar.i(value20, lhe.a((lhe) value20, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, true, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -1073741825, 16777215)));
            return;
        }
        boolean z3 = pfeVar instanceof qce;
        mi4 mi4Var = this.L;
        if (z3) {
            do {
                value19 = n5gVar.getValue();
            } while (!n5gVar.i(value19, lhe.a((lhe) value19, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -1073741825, 16777215)));
            if (((qce) pfeVar).a()) {
                ((c46) mi4Var).h();
            } else {
                ((c46) mi4Var).g();
            }
            this.f0.a();
            return;
        }
        if (pfeVar instanceof wce) {
            do {
                value18 = n5gVar.getValue();
            } while (!n5gVar.i(value18, lhe.a((lhe) value18, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -1073741825, 16777215)));
            return;
        }
        if (pfeVar instanceof nce) {
            ((c46) mi4Var).q();
            return;
        }
        if (pfeVar instanceof xee) {
            do {
                value17 = n5gVar.getValue();
            } while (!n5gVar.i(value17, lhe.a((lhe) value17, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, ((xee) pfeVar).a(), false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -1, 16777214)));
            return;
        }
        if (pfeVar instanceof mfe) {
            do {
                value16 = n5gVar.getValue();
            } while (!n5gVar.i(value16, lhe.a((lhe) value16, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, true, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -939524097, 16777214)));
            ((c46) mi4Var).j(new q31(this, b11));
            return;
        }
        if (pfeVar instanceof yce) {
            do {
                value15 = n5gVar.getValue();
            } while (!n5gVar.i(value15, lhe.a((lhe) value15, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -134217729, 16777214)));
            return;
        }
        if (pfeVar instanceof rce) {
            boolean z4 = ((lhe) n5gVar.getValue()).Q0;
            do {
                value14 = n5gVar.getValue();
            } while (!n5gVar.i(value14, lhe.a((lhe) value14, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, 2013265919, 16777214)));
            ((c46) mi4Var).s(z4);
            return;
        }
        if (pfeVar instanceof yde) {
            do {
                value13 = n5gVar.getValue();
            } while (!n5gVar.i(value13, lhe.a((lhe) value13, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -1, 16777213)));
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, (byte) 11), 3);
            return;
        }
        if (pfeVar instanceof lfe) {
            do {
                value12 = n5gVar.getValue();
            } while (!n5gVar.i(value12, lhe.a((lhe) value12, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, true, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -1, 16777213)));
            return;
        }
        if (pfeVar instanceof xce) {
            do {
                value11 = n5gVar.getValue();
            } while (!n5gVar.i(value11, lhe.a((lhe) value11, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -1, 16777213)));
            return;
        }
        if (pfeVar instanceof nde) {
            do {
                value10 = n5gVar.getValue();
            } while (!n5gVar.i(value10, lhe.a((lhe) value10, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -805306369, 16777215)));
            ((c46) mi4Var).j(new q31(this, (byte) 6));
            return;
        }
        boolean z5 = pfeVar instanceof gde;
        s98 s98Var = this.M;
        if (z5) {
            s98Var.g(((gde) pfeVar).a());
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, b16), 3);
            return;
        }
        if (pfeVar instanceof pee) {
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, (byte) 14), 3);
            return;
        }
        if (pfeVar instanceof qee) {
            do {
                value9 = n5gVar.getValue();
            } while (!n5gVar.i(value9, lhe.a((lhe) value9, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -1, 16252927)));
            i53.A(e9e.r(this), null, null, new gie(this, pfeVar, ja3Var, b18), 3);
            return;
        }
        if (pfeVar instanceof nfe) {
            do {
                value8 = n5gVar.getValue();
            } while (!n5gVar.i(value8, lhe.a((lhe) value8, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, true, null, null, false, false, -1, -1, -1, 16252927)));
            return;
        }
        if (pfeVar instanceof ade) {
            do {
                value7 = n5gVar.getValue();
            } while (!n5gVar.i(value7, lhe.a((lhe) value7, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -1, 16252927)));
            return;
        }
        if (pfeVar instanceof fde) {
            String str2 = ((lhe) n5gVar.getValue()).U0;
            if (str2 != null) {
                i53.A(e9e.r(this), null, null, new epc(b10, ja3Var, this, str2), 3);
                return;
            }
            return;
        }
        if (pfeVar instanceof jde) {
            j();
            return;
        }
        if (pfeVar instanceof lde) {
            do {
                value6 = n5gVar.getValue();
            } while (!n5gVar.i(value6, lhe.a((lhe) value6, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, ((lde) pfeVar).a(), null, false, false, -1, -1, -1, 15728638)));
            return;
        }
        if (pfeVar instanceof tce) {
            Uri uri = ((lhe) n5gVar.getValue()).k1;
            boolean z6 = ((lhe) n5gVar.getValue()).Q0;
            do {
                value5 = n5gVar.getValue();
            } while (!n5gVar.i(value5, lhe.a((lhe) value5, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -1, 15728638)));
            if (uri != null) {
                i53.A(this.Z, null, null, new sj2((pzi) this, (Object) uri, z6, ja3Var, (byte) 11), 3);
                return;
            }
            return;
        }
        if (pfeVar instanceof bde) {
            if (((lhe) n5gVar.getValue()).k1 != null) {
                s98Var.getClass();
            }
            do {
                value4 = n5gVar.getValue();
            } while (!n5gVar.i(value4, lhe.a((lhe) value4, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -1, 15728638)));
            return;
        }
        if (pfeVar instanceof kde) {
            do {
                value3 = n5gVar.getValue();
            } while (!n5gVar.i(value3, lhe.a((lhe) value3, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, ((kde) pfeVar).a(), false, false, -1, -1, -1, 14680063)));
            return;
        }
        if (!(pfeVar instanceof sce)) {
            if (!(pfeVar instanceof zce)) {
                qp3.c();
                return;
            } else {
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, lhe.a((lhe) value, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -1, 14680063)));
                return;
            }
        }
        Uri uri2 = ((lhe) n5gVar.getValue()).l1;
        do {
            value2 = n5gVar.getValue();
        } while (!n5gVar.i(value2, lhe.a((lhe) value2, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -1, 6291455)));
        if (uri2 != null) {
            i53.A(e9e.r(this), null, null, new epc(b11, ja3Var, this, uri2), 3);
        }
    }

    public final void i(boolean z) {
        n5g n5gVar;
        Object value;
        ja3 ja3Var = null;
        if (!z) {
            do {
                n5gVar = this.h0;
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, lhe.a((lhe) value, false, false, false, false, false, null, false, null, null, null, false, null, null, null, null, false, null, null, false, false, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, 0, false, null, 0, null, false, false, null, false, false, false, false, false, false, false, null, null, 0L, 0L, false, false, false, false, false, false, false, false, false, true, null, null, null, null, false, null, false, false, false, false, false, null, null, null, false, 0L, 0L, false, false, false, false, null, null, false, false, false, null, false, null, null, false, false, -1, -1, -4194305, 16777215)));
            i53.A(e9e.r(this), null, null, new uhe((byte) 4, ja3Var, this), 3);
            return;
        }
        i53.A(e9e.r(this), null, null, new y31((byte) 1, ja3Var, this), 3);
        c46 c46Var = (c46) this.L;
        da3 da3Var = c46Var.c;
        ay3 ay3Var = xc4.a;
        i53.A(da3Var, gx3.u, null, new cr(c46Var, ja3Var, (byte) 13), 2);
        c46Var.j(new q31(this, (byte) 7));
    }

    public final void j() {
        String str = ((lhe) this.h0.getValue()).U0;
        if (str == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new rzd((byte) 7, (ja3) null, (Object) this, (Object) str), 3);
    }

    public final void k(wv0 wv0Var) {
        wv0Var.getClass();
        if (this.A.d(wv0Var) || wv0Var == this.b) {
            return;
        }
        g("switch to " + wv0Var, new il2((byte) 8, null, this, wv0Var));
    }
}
