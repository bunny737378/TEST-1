package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class bze extends pzi {
    public final fpc A;
    public final m62 B;
    public final ce5 C;
    public final bch D;
    public final hc3 E;
    public final String F;
    public final Boolean G;
    public p4g H;
    public p4g I;
    public p4g J;
    public p4g K;
    public final LinkedHashMap L;
    public final LinkedHashMap M;
    public final LinkedHashSet N;
    public int O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public final sv2 T;
    public final sv2 U;
    public k3b V;
    public final n5g W;
    public final oyc X;
    public final ef8 Y;
    public final iqh Z;
    public final wv0 b;
    public final owe c;
    public final Map d;
    public final gw0 e;
    public final obi f;
    public final ff9 g;
    public final x7j h;
    public final k65 i;
    public final ll2 j;
    public final lxc k;
    public final w6j l;
    public final vd6 m;
    public final cd9 n;
    public final kfa o;
    public final l0f p;
    public final q6c q;
    public final nd3 r;
    public final hg7 s;
    public final iq2 t;
    public final bq2 u;
    public final ph9 v;
    public final zsg w;
    public final jlb x;
    public final z6c y;
    public final fy6 z;

    /* JADX WARN: Code duplicated, block: B:18:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:22:0x0127  */
    /* JADX WARN: Code duplicated, block: B:24:0x012e  */
    /* JADX WARN: Code duplicated, block: B:27:0x014d  */
    /* JADX WARN: Code duplicated, block: B:32:0x017e  */
    public bze(wv0 wv0Var, owe oweVar, Map map, gw0 gw0Var, rpf rpfVar, obi obiVar, ff9 ff9Var, x7j x7jVar, k65 k65Var, ll2 ll2Var, lxc lxcVar, w6j w6jVar, vd6 vd6Var, cd9 cd9Var, kfa kfaVar, l0f l0fVar, q6c q6cVar, nd3 nd3Var, hg7 hg7Var, iq2 iq2Var, bq2 bq2Var, ph9 ph9Var, zsg zsgVar, yb4 yb4Var, p57 p57Var, id idVar, jlb jlbVar, z6c z6cVar, a6a a6aVar, fy6 fy6Var, fpc fpcVar, m62 m62Var, ce5 ce5Var, nma nmaVar, bch bchVar, hc3 hc3Var) {
        a6a a6aVar2;
        tdb tdbVar;
        Object obj;
        cte cteVarC0;
        nxe nxeVar;
        byte b;
        byte b2;
        ja3 ja3Var;
        byte b3;
        byte b4;
        byte b5;
        ro roVar;
        this.b = wv0Var;
        this.c = oweVar;
        this.d = map;
        this.e = gw0Var;
        this.f = obiVar;
        this.g = ff9Var;
        this.h = x7jVar;
        this.i = k65Var;
        this.j = ll2Var;
        this.k = lxcVar;
        this.l = w6jVar;
        this.m = vd6Var;
        this.n = cd9Var;
        this.o = kfaVar;
        this.p = l0fVar;
        this.q = q6cVar;
        this.r = nd3Var;
        this.s = hg7Var;
        this.t = iq2Var;
        this.u = bq2Var;
        this.v = ph9Var;
        this.w = zsgVar;
        this.x = jlbVar;
        this.y = z6cVar;
        this.z = fy6Var;
        this.A = fpcVar;
        this.B = m62Var;
        this.C = ce5Var;
        this.D = bchVar;
        this.E = hc3Var;
        String str = oweVar.a;
        this.F = str;
        this.G = oweVar.b;
        this.L = new LinkedHashMap();
        this.M = new LinkedHashMap();
        this.N = new LinkedHashSet();
        this.T = e77.a();
        this.U = e77.a();
        if (!oweVar.c) {
            str.getClass();
            a6aVar2 = a6aVar;
            AtomicReference atomicReference = (AtomicReference) a6aVar2.b.q;
            do {
                tdbVar = (tdb) atomicReference.get();
                obj = tdbVar.get(str);
            } while (!ee6.w(atomicReference, tdbVar, tdbVar.e(str)));
            qh9 qh9Var = (qh9) obj;
            if (qh9Var != null) {
                qh9Var = qh9Var.b != wh9.u ? null : qh9Var;
                cteVarC0 = qh9Var != null ? h6e.C0(qh9Var) : null;
            }
            if (cteVarC0 != null) {
                nxeVar = new nxe(cteVarC0, -11);
            } else {
                nxeVar = new nxe(null, -1);
            }
            n5g n5gVarA = o5g.a(nxeVar);
            this.W = n5gVarA;
            b = 3;
            b2 = 1;
            this.X = rn3.W(new c83(n5gVarA, l0fVar.j, new b9((int) b, (ja3) null, (byte) 9), (byte) 1), e9e.r(this), nqe.a, n5gVarA.getValue());
            this.Y = new ef8("ShowDetailViewModel");
            if (!oweVar.c) {
                roVar = a6aVar2.f;
                a6aVar2.f = null;
                if (roVar != null) {
                    ce5Var.b(new wo(xo.u, str, roVar));
                }
            }
            ja3Var = null;
            i53.A(e9e.r(this), null, null, new pxe(this, ja3Var, (byte) 28), 3);
            b3 = 8;
            b4 = 0;
            b5 = 2;
            if (cteVarC0 != null) {
                i53.A(e9e.r(this), null, null, new vxe(this, cteVarC0, ja3Var, b5), 3);
                i53.A(e9e.r(this), null, null, new fye(this, ja3Var, b2), 3);
                if (cteVarC0.f == null && cteVarC0.g.isEmpty()) {
                    i53.A(e9e.r(this), null, null, new pxe(this, ja3Var, b), 3);
                }
            } else {
                i53.A(e9e.r(this), null, null, new fye(this, ja3Var, b4), 3);
                i53.A(e9e.r(this), null, null, new pxe(this, ja3Var, b3), 3);
            }
            ual.Q(new kh5(ff9Var.c(str), new oxe(this, ja3Var, (byte) 7), (byte) 2), e9e.r(this));
            ual.Q(new kh5(di5.b(new ba0(lxcVar.a, (byte) 7), new rdc(b5, ja3Var, lxcVar, str)), new oxe(this, ja3Var, b5), (byte) 2), e9e.r(this));
            ual.Q(new kh5(w6jVar.w, new pxe(this, ja3Var, (byte) 23), (byte) 2), e9e.r(this));
            ual.Q(new kh5(new c83(nd3Var.c, hg7Var.f, new e0a(b, ja3Var, b2), (byte) 1), new oxe(this, ja3Var, b), (byte) 2), e9e.r(this));
            f42 f42VarB = di5.b(new ba0(ff9Var.a, (byte) 7), new oe9(ja3Var, ff9Var, str, b5));
            sc6 sc6Var = vd6Var.b;
            de6 de6Var = de6.u;
            sc6Var.getClass();
            c83 c83Var = new c83(f42VarB, jn4.D(sc6Var.a, new String[]{"hidden_items"}, new mc6(sc6Var, str, ja3Var, b2)), new b9(b, ja3Var, b3), (byte) 1);
            byte b6 = 6;
            ual.Q(new kh5(c83Var, new oxe(this, ja3Var, b6), (byte) 2), e9e.r(this));
            ual.Q(new kh5(l0fVar.b, new pxe(this, ja3Var, (byte) 21), (byte) 2), e9e.r(this));
            ual.Q(new kh5(l0fVar.e, new pxe(this, ja3Var, (byte) 24), (byte) 2), e9e.r(this));
            ual.Q(new kh5(new c83(vd6Var.m(de6.v, str), vd6Var.m(de6.t, str), new md6(vd6Var, null), (byte) 1), new pxe(this, ja3Var, (byte) 19), (byte) 2), e9e.r(this));
            ual.Q(new kh5(vd6Var.m(de6Var, str), new pxe(this, ja3Var, (byte) 20), (byte) 2), e9e.r(this));
            byte b7 = 5;
            ual.Q(new kh5(kfaVar.v(str), new oxe(this, ja3Var, b7), (byte) 2), e9e.r(this));
            ual.Q(new kh5(ph9Var.b, new poc(this, ja3Var, b2), (byte) 2), e9e.r(this));
            ual.Q(new kh5(ph9Var.d, new poc(this, ja3Var, b5), (byte) 2), e9e.r(this));
            ual.Q(new kh5(ph9Var.f, new poc(this, ja3Var, b), (byte) 2), e9e.r(this));
            byte b8 = 4;
            ual.Q(new kh5(bv3.p(yb4Var.c, yb4Var.g, yb4Var.k, new f0a(b8, ja3Var, b2)), new oxe(this, ja3Var, b8), (byte) 2), e9e.r(this));
            ok2 ok2Var = ll2Var.f;
            wh9 wh9Var = wh9.u;
            ual.Q(new kh5(ok2Var.d(wh9Var, str), new pxe(this, ja3Var, (byte) 17), (byte) 2), e9e.r(this));
            ual.Q(new kh5(((m45) k65Var.a.t).h(wh9Var, str), new pxe(this, ja3Var, (byte) 18), (byte) 2), e9e.r(this));
            ual.Q(new kh5(leg.a0(nmaVar.i(wh9Var, str)), new pxe(this, ja3Var, (byte) 22), (byte) 2), e9e.r(this));
            ual.Q(new kh5(p57Var.b, new pxe(this, ja3Var, b4), (byte) 2), e9e.r(this));
            ual.Q(new kh5(p57Var.c, new pxe(this, ja3Var, b2), (byte) 2), e9e.r(this));
            ual.Q(new kh5(p57Var.d, new pxe(this, ja3Var, b5), (byte) 2), e9e.r(this));
            ual.Q(new kh5(new c83(idVar.b, idVar.c, new o93(b, ja3Var, b), (byte) 1), new oxe(this, ja3Var, b2), (byte) 2), e9e.r(this));
            ual.Q(new kh5(new c83(new ba0(wv0Var, (byte) 7), rpfVar.p, new p18(b, ja3Var, b), (byte) 1), new oxe(this, ja3Var, b4), (byte) 2), e9e.r(this));
            ja3 ja3Var2 = null;
            ual.Q(new ih5(new kh5(leg.a0(bv3.p(leg.a0(new ca4(q6cVar.b, (byte) 6)), l0fVar.b, ff9Var.c(str), new kx5(b8, ja3Var2, b8))), new wxe(this, ja3Var2, b2), (byte) 2), new b9((Object) this, ja3Var2, (byte) 7), (byte) 1), e9e.r(this));
            this.Z = new iqh(e9e.r(this), zsgVar, new qwe(this, b5), new wxe(this, ja3Var2, b8), new wxe(this, ja3Var2, b7), new wxe(this, ja3Var2, b6));
        }
        a6aVar2 = a6aVar;
        if (cteVarC0 != null) {
            nxeVar = new nxe(cteVarC0, -11);
        } else {
            nxeVar = new nxe(null, -1);
        }
        n5g n5gVarA2 = o5g.a(nxeVar);
        this.W = n5gVarA2;
        b = 3;
        b2 = 1;
        this.X = rn3.W(new c83(n5gVarA2, l0fVar.j, new b9((int) b, (ja3) null, (byte) 9), (byte) 1), e9e.r(this), nqe.a, n5gVarA2.getValue());
        this.Y = new ef8("ShowDetailViewModel");
        if (!oweVar.c) {
            roVar = a6aVar2.f;
            a6aVar2.f = null;
            if (roVar != null) {
                ce5Var.b(new wo(xo.u, str, roVar));
            }
        }
        ja3Var = null;
        i53.A(e9e.r(this), null, null, new pxe(this, ja3Var, (byte) 28), 3);
        b3 = 8;
        b4 = 0;
        b5 = 2;
        if (cteVarC0 != null) {
            i53.A(e9e.r(this), null, null, new vxe(this, cteVarC0, ja3Var, b5), 3);
            i53.A(e9e.r(this), null, null, new fye(this, ja3Var, b2), 3);
            if (cteVarC0.f == null) {
                i53.A(e9e.r(this), null, null, new pxe(this, ja3Var, b), 3);
            }
        } else {
            i53.A(e9e.r(this), null, null, new fye(this, ja3Var, b4), 3);
            i53.A(e9e.r(this), null, null, new pxe(this, ja3Var, b3), 3);
        }
        ual.Q(new kh5(ff9Var.c(str), new oxe(this, ja3Var, (byte) 7), (byte) 2), e9e.r(this));
        ual.Q(new kh5(di5.b(new ba0(lxcVar.a, (byte) 7), new rdc(b5, ja3Var, lxcVar, str)), new oxe(this, ja3Var, b5), (byte) 2), e9e.r(this));
        ual.Q(new kh5(w6jVar.w, new pxe(this, ja3Var, (byte) 23), (byte) 2), e9e.r(this));
        ual.Q(new kh5(new c83(nd3Var.c, hg7Var.f, new e0a(b, ja3Var, b2), (byte) 1), new oxe(this, ja3Var, b), (byte) 2), e9e.r(this));
        f42 f42VarB2 = di5.b(new ba0(ff9Var.a, (byte) 7), new oe9(ja3Var, ff9Var, str, b5));
        sc6 sc6Var2 = vd6Var.b;
        de6 de6Var2 = de6.u;
        sc6Var2.getClass();
        c83 c83Var2 = new c83(f42VarB2, jn4.D(sc6Var2.a, new String[]{"hidden_items"}, new mc6(sc6Var2, str, ja3Var, b2)), new b9(b, ja3Var, b3), (byte) 1);
        byte b9 = 6;
        ual.Q(new kh5(c83Var2, new oxe(this, ja3Var, b9), (byte) 2), e9e.r(this));
        ual.Q(new kh5(l0fVar.b, new pxe(this, ja3Var, (byte) 21), (byte) 2), e9e.r(this));
        ual.Q(new kh5(l0fVar.e, new pxe(this, ja3Var, (byte) 24), (byte) 2), e9e.r(this));
        ual.Q(new kh5(new c83(vd6Var.m(de6.v, str), vd6Var.m(de6.t, str), new md6(vd6Var, null), (byte) 1), new pxe(this, ja3Var, (byte) 19), (byte) 2), e9e.r(this));
        ual.Q(new kh5(vd6Var.m(de6Var2, str), new pxe(this, ja3Var, (byte) 20), (byte) 2), e9e.r(this));
        byte b10 = 5;
        ual.Q(new kh5(kfaVar.v(str), new oxe(this, ja3Var, b10), (byte) 2), e9e.r(this));
        ual.Q(new kh5(ph9Var.b, new poc(this, ja3Var, b2), (byte) 2), e9e.r(this));
        ual.Q(new kh5(ph9Var.d, new poc(this, ja3Var, b5), (byte) 2), e9e.r(this));
        ual.Q(new kh5(ph9Var.f, new poc(this, ja3Var, b), (byte) 2), e9e.r(this));
        byte b11 = 4;
        ual.Q(new kh5(bv3.p(yb4Var.c, yb4Var.g, yb4Var.k, new f0a(b11, ja3Var, b2)), new oxe(this, ja3Var, b11), (byte) 2), e9e.r(this));
        ok2 ok2Var2 = ll2Var.f;
        wh9 wh9Var2 = wh9.u;
        ual.Q(new kh5(ok2Var2.d(wh9Var2, str), new pxe(this, ja3Var, (byte) 17), (byte) 2), e9e.r(this));
        ual.Q(new kh5(((m45) k65Var.a.t).h(wh9Var2, str), new pxe(this, ja3Var, (byte) 18), (byte) 2), e9e.r(this));
        ual.Q(new kh5(leg.a0(nmaVar.i(wh9Var2, str)), new pxe(this, ja3Var, (byte) 22), (byte) 2), e9e.r(this));
        ual.Q(new kh5(p57Var.b, new pxe(this, ja3Var, b4), (byte) 2), e9e.r(this));
        ual.Q(new kh5(p57Var.c, new pxe(this, ja3Var, b2), (byte) 2), e9e.r(this));
        ual.Q(new kh5(p57Var.d, new pxe(this, ja3Var, b5), (byte) 2), e9e.r(this));
        ual.Q(new kh5(new c83(idVar.b, idVar.c, new o93(b, ja3Var, b), (byte) 1), new oxe(this, ja3Var, b2), (byte) 2), e9e.r(this));
        ual.Q(new kh5(new c83(new ba0(wv0Var, (byte) 7), rpfVar.p, new p18(b, ja3Var, b), (byte) 1), new oxe(this, ja3Var, b4), (byte) 2), e9e.r(this));
        ja3 ja3Var3 = null;
        ual.Q(new ih5(new kh5(leg.a0(bv3.p(leg.a0(new ca4(q6cVar.b, (byte) 6)), l0fVar.b, ff9Var.c(str), new kx5(b11, ja3Var3, b11))), new wxe(this, ja3Var3, b2), (byte) 2), new b9((Object) this, ja3Var3, (byte) 7), (byte) 1), e9e.r(this));
        this.Z = new iqh(e9e.r(this), zsgVar, new qwe(this, b5), new wxe(this, ja3Var3, b11), new wxe(this, ja3Var3, b10), new wxe(this, ja3Var3, b9));
    }

    public static cte z(cte cteVar, cte cteVar2) {
        if (cteVar2 == null) {
            return cteVar;
        }
        String str = cteVar2.e;
        if (str == null) {
            str = cteVar.e;
        }
        String str2 = str;
        String str3 = cteVar2.f;
        if (str3 == null) {
            str3 = cteVar.f;
        }
        String str4 = str3;
        List list = cteVar2.g;
        if (list.isEmpty()) {
            list = cteVar.g;
        }
        return cte.a(cteVar, null, null, null, str2, str4, list, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -113, 31);
    }

    public final cte A(cte cteVar, cte cteVar2) {
        s25 s25Var;
        w73 w73VarE = e();
        s25 s25VarQ = cteVar.H;
        s25 s25Var2 = cteVar2 != null ? cteVar2.H : null;
        if (s25VarQ == null) {
            s25Var = s25Var2;
        } else {
            if (s25Var2 != null && w73VarE.k(ty1.q0)) {
                s25VarQ = lt4.Q(s25VarQ, s25Var2);
            }
            s25Var = s25VarQ;
        }
        return cte.a(cteVar, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, s25Var, null, -1, 29);
    }

    public final void A0(int i, int i2, boolean z) {
        i9c i9cVar;
        v2 v2Var;
        ja3 ja3Var;
        Object next;
        Object value;
        nxe nxeVar;
        w0f w0fVar;
        n5g n5gVar = this.W;
        w0f w0fVar2 = ((nxe) n5gVar.getValue()).s0;
        if (w0fVar2 == null || (i9cVar = (i9c) w0fVar2.a.get(Integer.valueOf(i))) == null || (v2Var = i9cVar.a) == null) {
            return;
        }
        Iterator<E> it = v2Var.iterator();
        do {
            ja3Var = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((nx4) next).a != i2);
        nx4 nx4Var = (nx4) next;
        if (nx4Var != null) {
            int iOrdinal = w0fVar2.a(nx4Var).ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1 || iOrdinal == 2) {
                    i53.A(e9e.r(this), null, null, new sj2(z, (Object) this, (Object) nx4Var, ja3Var, (byte) 12), 3);
                    return;
                } else {
                    if (iOrdinal != 3) {
                        qp3.c();
                        return;
                    }
                    return;
                }
            }
            if (z) {
                return;
            }
            do {
                value = n5gVar.getValue();
                nxeVar = (nxe) value;
                w0fVar = nxeVar.s0;
            } while (!n5gVar.i(value, nxe.a(nxeVar, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, w0fVar != null ? w0f.b(w0fVar, null, null, null, null, 7) : null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -65, 67108863)));
            this.Z.b(new tx4(nx4Var.e, nx4Var.a, this.F));
        }
    }

    public final void B() {
        n5g n5gVar = this.W;
        if (!((nxe) n5gVar.getValue()).q.isEmpty() || ((nxe) n5gVar.getValue()).r) {
            return;
        }
        i53.A(e9e.r(this), null, null, new epc(this, null, (byte) 6), 3);
    }

    public final void B0(int i) {
        Object value;
        nxe nxeVar;
        w0f w0fVar;
        n5g n5gVar = this.W;
        w0f w0fVar2 = ((nxe) n5gVar.getValue()).s0;
        if (w0fVar2 != null) {
            if (!w0fVar2.a.containsKey(Integer.valueOf(i))) {
                W(i);
                return;
            }
            u97 u97Var = (u97) this.L.remove(Integer.valueOf(i));
            if (u97Var != null) {
                u97Var.l(null);
            }
            do {
                value = n5gVar.getValue();
                nxeVar = (nxe) value;
                w0fVar = nxeVar.s0;
            } while (!n5gVar.i(value, nxe.a(nxeVar, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, w0fVar != null ? w0f.b(w0fVar, w0fVar.a.e(Integer.valueOf(i)), null, null, null, 14) : null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -65, 67108863)));
        }
    }

    public final void C() {
        Object value;
        n5g n5gVar = this.W;
        nxe nxeVar = (nxe) n5gVar.getValue();
        if (nxeVar.c1 && nxeVar.d1 == null && !nxeVar.e1) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, true, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67104767)));
            i53.A(e9e.r(this), null, null, new pxe(this, null, (byte) 9), 3);
        }
    }

    public final void C0() {
        i53.A(e9e.r(this), null, null, new tye(this, ((nxe) this.W.getValue()).H0, (ja3) null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object D(Integer num, la3 la3Var) {
        zxe zxeVar;
        Object value;
        Object value2;
        Object value3;
        if (la3Var instanceof zxe) {
            zxeVar = (zxe) la3Var;
            int i = zxeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                zxeVar.x = i - Integer.MIN_VALUE;
            } else {
                zxeVar = new zxe(this, la3Var);
            }
        } else {
            zxeVar = new zxe(this, la3Var);
        }
        Object objA = zxeVar.v;
        int i2 = zxeVar.x;
        n5g n5gVar = this.W;
        try {
            if (i2 == 0) {
                d26.N(objA);
                w73 w73VarE = e();
                String str = this.F;
                wh9 wh9Var = wh9.u;
                zxeVar.x = 1;
                objA = w73VarE.A(zxeVar, wh9Var, num, str);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objA);
            }
            jd9 jd9Var = (jd9) objA;
            if (jd9Var != null) {
                this.Q = true;
                do {
                    value3 = n5gVar.getValue();
                } while (!n5gVar.i(value3, nxe.a((nxe) value3, false, false, null, null, null, null, jd9Var.a, jd9Var.b, jd9Var.c, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -961, -1, -1, 67108863)));
            } else {
                do {
                    value2 = n5gVar.getValue();
                } while (!n5gVar.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -513, -1, -1, 67108863)));
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -513, -1, -1, 67108863)));
        }
        return woi.a;
    }

    public final void D0() {
        n5g n5gVar;
        Object value;
        i53.A(e9e.r(this), null, null, new xye(this, null, (byte) 5), 3);
        do {
            n5gVar = this.W;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -67108865, 67108863)));
    }

    public final void E() {
        cte cteVar;
        Integer numW;
        n5g n5gVar = this.W;
        nx4 nx4Var = ((nxe) n5gVar.getValue()).P;
        if (nx4Var == null || (cteVar = ((nxe) n5gVar.getValue()).d) == null || (numW = h7e.W(cteVar)) == null) {
            return;
        }
        int iIntValue = numW.intValue();
        if (((nxe) n5gVar.getValue()).W != null || ((nxe) n5gVar.getValue()).X) {
            return;
        }
        i53.A(e9e.r(this), null, null, new p12((Object) this, iIntValue, (Object) nx4Var, (ja3) null, (byte) 14), 3);
    }

    public final void E0(int i) {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.W;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -8388609, 67108863)));
        i53.A(e9e.r(this), null, null, new bye(this, i, null, (byte) 6), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object F(la3 la3Var) {
        aye ayeVar;
        n5g n5gVar;
        Object value;
        bze bzeVar = this;
        if (la3Var instanceof aye) {
            ayeVar = (aye) la3Var;
            int i = ayeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ayeVar.x = i - Integer.MIN_VALUE;
            } else {
                ayeVar = new aye(bzeVar, la3Var);
            }
        } else {
            ayeVar = new aye(bzeVar, la3Var);
        }
        Object obj = ayeVar.v;
        int i2 = ayeVar.x;
        ja3 ja3Var = null;
        try {
            if (i2 == 0) {
                d26.N(obj);
                pxe pxeVar = new pxe(bzeVar, ja3Var, (byte) 10);
                ayeVar.x = 1;
                Object objQ = bv3.q(ayeVar, pxeVar);
                jc3 jc3Var = jc3.q;
                bzeVar = objQ;
                if (objQ == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                bzeVar = bzeVar;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            do {
                n5gVar = bzeVar.W;
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -32769, -1, -1, 67108863)));
        }
        return woi.a;
    }

    public final void F0() {
        n5g n5gVar;
        Object value;
        nxe nxeVar;
        ArrayList arrayList;
        ph9 ph9Var = this.v;
        tdb tdbVar = (tdb) ph9Var.b.q.getValue();
        deb debVar = (deb) ph9Var.d.q.getValue();
        deb debVar2 = (deb) ph9Var.f.q.getValue();
        do {
            n5gVar = this.W;
            value = n5gVar.getValue();
            nxeVar = (nxe) value;
            ybe ybeVar = new ybe();
            if (nxeVar.N0) {
                ybeVar.add(jsh.v);
            }
            if (nxeVar.O0) {
                ybeVar.add(jsh.t);
            }
            ybe ybeVarF = ual.f(ybeVar);
            v2 v2Var = nxeVar.F;
            arrayList = new ArrayList();
            for (Object obj : v2Var) {
                String str = ((qh9) obj).a;
                if (!debVar.contains(str) && !ql2.E0(ybeVarF, tdbVar.get(str)) && (!nxeVar.P0 || !debVar2.contains(str))) {
                    arrayList.add(obj);
                }
            }
        } while (!n5gVar.i(value, nxe.a(nxeVar, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, ayc.k0(arrayList), null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1073741825, 67108863)));
    }

    public final void G() {
        cte cteVar;
        Integer numW;
        nxe nxeVar = (nxe) this.W.getValue();
        if (nxeVar.A || !nxeVar.y.isEmpty() || !nxeVar.z.isEmpty() || (cteVar = nxeVar.d) == null || (numW = h7e.W(cteVar)) == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new bye(this, numW.intValue(), null, (byte) 0), 3);
    }

    public final void H() {
        nxe nxeVar = (nxe) this.W.getValue();
        if (!nxeVar.u || nxeVar.s) {
            return;
        }
        i53.A(e9e.r(this), null, null, new bm1((pzi) this, (Object) nxeVar, (ja3) null, (byte) 8), 3);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b3 A[Catch: Exception -> 0x01fe, CancellationException -> 0x0202, all -> 0x0204, TryCatch #3 {CancellationException -> 0x0202, Exception -> 0x01fe, blocks: (B:14:0x0038, B:19:0x0045, B:49:0x01d8, B:51:0x01e4, B:54:0x01ed, B:22:0x004c, B:27:0x0068, B:28:0x006a, B:30:0x0073, B:32:0x0077, B:34:0x007b, B:38:0x00b5, B:41:0x01af, B:43:0x01b9, B:46:0x01c2, B:37:0x00b3, B:25:0x0054), top: B:66:0x002c, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x01e4 A[Catch: Exception -> 0x01fe, CancellationException -> 0x0202, all -> 0x0204, TryCatch #3 {CancellationException -> 0x0202, Exception -> 0x01fe, blocks: (B:14:0x0038, B:19:0x0045, B:49:0x01d8, B:51:0x01e4, B:54:0x01ed, B:22:0x004c, B:27:0x0068, B:28:0x006a, B:30:0x0073, B:32:0x0077, B:34:0x007b, B:38:0x00b5, B:41:0x01af, B:43:0x01b9, B:46:0x01c2, B:37:0x00b3, B:25:0x0054), top: B:66:0x002c, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ed A[Catch: Exception -> 0x01fe, CancellationException -> 0x0202, all -> 0x0204, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x0202, Exception -> 0x01fe, blocks: (B:14:0x0038, B:19:0x0045, B:49:0x01d8, B:51:0x01e4, B:54:0x01ed, B:22:0x004c, B:27:0x0068, B:28:0x006a, B:30:0x0073, B:32:0x0077, B:34:0x007b, B:38:0x00b5, B:41:0x01af, B:43:0x01b9, B:46:0x01c2, B:37:0x00b3, B:25:0x0054), top: B:66:0x002c, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01f7, code lost:
    
        if (s(r13, r3) == r11) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object I(java.lang.String r135, defpackage.la3 r136) {
        /*
            Method dump skipped, instruction units count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bze.I(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object J(la3 la3Var) {
        dye dyeVar;
        Object value;
        Object value2;
        if (la3Var instanceof dye) {
            dyeVar = (dye) la3Var;
            int i = dyeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                dyeVar.x = i - Integer.MIN_VALUE;
            } else {
                dyeVar = new dye(this, la3Var);
            }
        } else {
            dyeVar = new dye(this, la3Var);
        }
        Object objC = dyeVar.v;
        int i2 = dyeVar.x;
        n5g n5gVar = this.W;
        try {
            if (i2 == 0) {
                d26.N(objC);
                cte cteVar = ((nxe) n5gVar.getValue()).d;
                boolean z = cteVar != null ? cteVar.q : false;
                w73 w73VarE = e();
                String str = this.F;
                wh9 wh9Var = wh9.u;
                dyeVar.x = 1;
                objC = w73VarE.C(str, wh9Var, z, dyeVar);
                jc3 jc3Var = jc3.q;
                if (objC == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objC);
            }
            List list = (List) objC;
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, ayc.k0(list), null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, 2147467263, -1, -1, 67108863)));
            F0();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -16385, -1, -1, 67108863)));
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0269, code lost:
    
        if (r0 == r8) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K(defpackage.la3 r132) {
        /*
            Method dump skipped, instruction units count: 900
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bze.K(la3):java.lang.Object");
    }

    public final void L() {
        n5g n5gVar = this.W;
        if (((nxe) n5gVar.getValue()).v != null || ((nxe) n5gVar.getValue()).w) {
            return;
        }
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 0) {
            i53.A(e9e.r(this), null, null, new pxe(this, null, (byte) 12), 3);
        } else {
            if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return;
            }
            qp3.c();
        }
    }

    public final void M() {
        cte cteVar;
        Integer numW;
        nxe nxeVar = (nxe) this.W.getValue();
        if (nxeVar.E || nxeVar.D != null || (cteVar = nxeVar.d) == null || (numW = h7e.W(cteVar)) == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new bye(this, numW.intValue(), null, (byte) 1), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object N(Integer num, boolean z, la3 la3Var) {
        gye gyeVar;
        Object value;
        String str;
        Object value2;
        Object value3;
        Object value4;
        nxe nxeVar;
        cte cteVar;
        v2 v2VarK0;
        String str2;
        v2 v2VarK1;
        v2 v2Var;
        v2 v2VarK2;
        Object value5;
        obi obiVar = this.f;
        if (la3Var instanceof gye) {
            gyeVar = (gye) la3Var;
            int i = gyeVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                gyeVar.y = i - Integer.MIN_VALUE;
            } else {
                gyeVar = new gye(this, la3Var);
            }
        } else {
            gyeVar = new gye(this, la3Var);
        }
        Object obj = gyeVar.w;
        int i2 = gyeVar.y;
        byte b = 1;
        ja3 ja3Var = null;
        n5g n5gVar = this.W;
        try {
            if (i2 == 0) {
                d26.N(obj);
                if (num == null) {
                    do {
                        value3 = n5gVar.getValue();
                    } while (!n5gVar.i(value3, nxe.a((nxe) value3, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -5, -1, 67108863)));
                } else {
                    if (z) {
                        do {
                            value2 = n5gVar.getValue();
                        } while (!n5gVar.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, true, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -5, -1, 67108863)));
                    }
                    String strE = obiVar.e();
                    int iIntValue = num.intValue();
                    gyeVar.v = strE;
                    gyeVar.y = 1;
                    Object objT = i53.T(obiVar.f, new jbi(obiVar, iIntValue, ja3Var, b), gyeVar);
                    jc3 jc3Var = jc3.q;
                    if (objT == jc3Var) {
                        return jc3Var;
                    }
                    str = strE;
                    obj = objT;
                }
                return woi.a;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = gyeVar.v;
            d26.N(obj);
            cnh cnhVar = (cnh) obj;
            this.R = true;
            if (cnhVar == null) {
                do {
                    value5 = n5gVar.getValue();
                } while (!n5gVar.i(value5, nxe.a((nxe) value5, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -5, -1, 67108863)));
            } else {
                ijh ijhVar = cnhVar.v;
                boh bohVar = cnhVar.w;
                c3j c3jVarA = bohVar != null ? bohVar.a(str) : new c3j();
                this.V = new k3b(cnhVar, str);
                do {
                    value4 = n5gVar.getValue();
                    nxeVar = (nxe) value4;
                    cte cteVar2 = nxeVar.d;
                    cte cteVarC = cteVar2 != null ? pbi.c(cteVar2, cnhVar, str) : null;
                    if (cteVarC == null) {
                        cteVarC = nxeVar.d;
                    }
                    cteVar = cteVarC;
                    v2VarK0 = ayc.k0(c3jVarA.a);
                    str2 = c3jVarA.b;
                    if (ijhVar == null || (v2VarK1 = ayc.k0(Y(ijhVar.a()))) == null) {
                        v2VarK1 = nxeVar.y;
                    }
                    v2Var = v2VarK1;
                    if (ijhVar == null || (v2VarK2 = ayc.k0(Y(ijhVar.b()))) == null) {
                        v2VarK2 = nxeVar.z;
                    }
                } while (!n5gVar.i(value4, nxe.a(nxeVar, false, false, null, cteVar, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, v2Var, v2VarK2, false, null, false, null, false, null, v2VarK0, str2, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -50331657, -8, -1, 67108863)));
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -5, -1, 67108863)));
        }
        return woi.a;
    }

    public final void O() {
        cte cteVar;
        Integer numW;
        nxe nxeVar = (nxe) this.W.getValue();
        if (nxeVar.C || !nxeVar.B.isEmpty() || (cteVar = nxeVar.d) == null || (numW = h7e.W(cteVar)) == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new bye(this, numW.intValue(), null, (byte) 2), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object P(la3 la3Var) {
        hye hyeVar;
        Object value;
        Object value2;
        if (la3Var instanceof hye) {
            hyeVar = (hye) la3Var;
            int i = hyeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                hyeVar.x = i - Integer.MIN_VALUE;
            } else {
                hyeVar = new hye(this, la3Var);
            }
        } else {
            hyeVar = new hye(this, la3Var);
        }
        Object objE = hyeVar.v;
        int i2 = hyeVar.x;
        n5g n5gVar = this.W;
        try {
            if (i2 == 0) {
                d26.N(objE);
                w73 w73VarE = e();
                String str = this.F;
                wh9 wh9Var = wh9.u;
                hyeVar.x = 1;
                objE = w73VarE.e(str, wh9Var, false, hyeVar);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            List list = (List) objE;
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, ayc.k0(list), null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -12289, -1, -1, 67108863)));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -8193, -1, -1, 67108863)));
        }
        return woi.a;
    }

    public final p4g Q(nx4 nx4Var, String str, boolean z, qk8 qk8Var, boolean z2) {
        return i53.A(this.E, null, null, new n8(f(nx4Var, str, z2, qk8Var != null ? k9.t : k9.q), qk8Var, this, nx4Var, nx4Var.a, str, z, ((nxe) this.W.getValue()).d, null), 3);
    }

    public final void R(nx4 nx4Var, String str, boolean z, qk8 qk8Var) {
        bze bzeVar = this;
        nx4 nx4Var2 = nx4Var;
        k3b k3bVar = new k3b(Integer.valueOf(nx4Var2.e), Integer.valueOf(nx4Var2.a));
        if (!bzeVar.N.add(k3bVar)) {
            return;
        }
        int i = bzeVar.O + 1;
        bzeVar.O = i;
        while (true) {
            n5g n5gVar = bzeVar.W;
            Object value = n5gVar.getValue();
            nxe nxeVar = (nxe) value;
            w0f w0fVar = nxeVar.s0;
            if (n5gVar.i(value, nxe.a(nxeVar, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, w0fVar != null ? w0f.b(w0fVar, null, null, null, null, 7) : null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -65, 67108863))) {
                i53.A(e9e.r(bzeVar), null, null, new gzd(bzeVar, nx4Var2, str, z, qk8Var, i, k3bVar, (ja3) null), 3);
                return;
            } else {
                bzeVar = this;
                nx4Var2 = nx4Var;
            }
        }
    }

    public final void S(String str, boolean z) {
        n5g n5gVar;
        Object value;
        x();
        do {
            n5gVar = this.W;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, true, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -262657, 67108863)));
        i53.A(this.E, null, null, new txe(this, str, z, ((nxe) n5gVar.getValue()).d, null, (byte) 2), 3);
    }

    public final void T(int i, String str, boolean z) {
        int i2 = i;
        this.C.b(new ip(this.F, i2));
        while (true) {
            n5g n5gVar = this.W;
            Object value = n5gVar.getValue();
            if (n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, Integer.valueOf(i2), false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -4325377, 67108863))) {
                i53.A(this.E, null, null, new iye(this, i2, str, z, ((nxe) n5gVar.getValue()).d, null), 3);
                return;
            }
            i2 = i;
        }
    }

    public final void U() {
        euf eufVar;
        Object value;
        nxe nxeVar;
        w0f w0fVar;
        ja3 ja3Var;
        n5g n5gVar = this.W;
        w0f w0fVar2 = ((nxe) n5gVar.getValue()).s0;
        if (w0fVar2 == null || (eufVar = w0fVar2.d) == null) {
            return;
        }
        do {
            value = n5gVar.getValue();
            nxeVar = (nxe) value;
            w0fVar = nxeVar.s0;
            ja3Var = null;
        } while (!n5gVar.i(value, nxe.a(nxeVar, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, w0fVar != null ? w0f.b(w0fVar, null, null, null, null, 7) : null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -65, 67108863)));
        i53.A(this.E, null, null, new rzd((Object) this, (Object) eufVar, (Object) ((nxe) n5gVar.getValue()).d, ja3Var, (byte) 14), 3);
    }

    public final void V(lwe lweVar) {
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
        nxe nxeVar;
        w0f w0fVar;
        Object value14;
        Object value15;
        Object value16;
        Object value17;
        lweVar.getClass();
        byte b = 3;
        ja3 ja3Var = null;
        if (e77.i(lweVar, ive.a)) {
            i53.A(e9e.r(this), null, null, new fye(this, ja3Var, (byte) 0), 3);
            return;
        }
        if (e77.i(lweVar, fwe.a)) {
            C0();
            return;
        }
        if (e77.i(lweVar, nue.a)) {
            B();
            return;
        }
        if (e77.i(lweVar, sue.a)) {
            L();
            return;
        }
        if (e77.i(lweVar, rue.a)) {
            H();
            return;
        }
        if (e77.i(lweVar, que.a)) {
            G();
            return;
        }
        if (e77.i(lweVar, uue.a)) {
            O();
            return;
        }
        if (e77.i(lweVar, tue.a)) {
            M();
            return;
        }
        if (e77.i(lweVar, oue.a)) {
            C();
            return;
        }
        if (lweVar instanceof ove) {
            n0(((ove) lweVar).a);
            return;
        }
        if (e77.i(lweVar, zte.a)) {
            v();
            return;
        }
        if (e77.i(lweVar, pue.a)) {
            E();
            return;
        }
        if (e77.i(lweVar, ete.a)) {
            h();
            return;
        }
        if (e77.i(lweVar, sve.a)) {
            r0();
            return;
        }
        boolean zI = e77.i(lweVar, hue.a);
        n5g n5gVar = this.W;
        if (zI) {
            do {
                value17 = n5gVar.getValue();
            } while (!n5gVar.i(value17, nxe.a((nxe) value17, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, Integer.MAX_VALUE, -1, 67108863)));
            return;
        }
        if (lweVar instanceof fve) {
            e0();
            return;
        }
        if (e77.i(lweVar, qve.a)) {
            do {
                value16 = n5gVar.getValue();
            } while (!n5gVar.i(value16, nxe.a((nxe) value16, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, true, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -2, 67108863)));
            return;
        }
        if (e77.i(lweVar, due.a)) {
            do {
                value15 = n5gVar.getValue();
            } while (!n5gVar.i(value15, nxe.a((nxe) value15, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -2, 67108863)));
            return;
        }
        if (lweVar instanceof awe) {
            v0(((awe) lweVar).a);
            return;
        }
        if (lweVar instanceof gve) {
            f0();
            return;
        }
        if (lweVar instanceof zve) {
            zve zveVar = (zve) lweVar;
            u0(zveVar.a, zveVar.b);
            return;
        }
        if (e77.i(lweVar, bwe.a)) {
            y0();
            return;
        }
        if (e77.i(lweVar, zue.a)) {
            nx4 nx4Var = ((nxe) n5gVar.getValue()).P;
            if (nx4Var != null) {
                u(nx4Var.a, true);
                return;
            }
            return;
        }
        boolean zI2 = e77.i(lweVar, yte.a);
        iqh iqhVar = this.Z;
        if (zI2) {
            iqhVar.g = null;
            ((gt5) iqhVar.c).j(null);
            return;
        }
        boolean z = false;
        if (e77.i(lweVar, lte.a)) {
            tx4 tx4Var = (tx4) iqhVar.g;
            if (tx4Var != null) {
                iqhVar.g = null;
                ((gt5) iqhVar.c).j(null);
                i53.A((ri2) iqhVar.a, null, null, new sj2(z, (Object) iqhVar, (Object) tx4Var, ja3Var, (byte) 2), 3);
                return;
            }
            return;
        }
        if (e77.i(lweVar, mte.a)) {
            tx4 tx4Var2 = (tx4) iqhVar.g;
            if (tx4Var2 != null) {
                iqhVar.g = null;
                ((gt5) iqhVar.c).j(null);
                i53.A((ri2) iqhVar.a, null, null, new sj2(true, (Object) iqhVar, (Object) tx4Var2, ja3Var, (byte) 2), 3);
                return;
            }
            return;
        }
        if (e77.i(lweVar, aue.a)) {
            w();
            return;
        }
        if (lweVar instanceof kte) {
            kte kteVar = (kte) lweVar;
            m(kteVar.a, kteVar.b, kteVar.c);
            return;
        }
        if (e77.i(lweVar, vve.a)) {
            i53.A(e9e.r(this), null, null, new yye(false, this, false, false, null), 3);
            return;
        }
        if (e77.i(lweVar, mue.a)) {
            do {
                value14 = n5gVar.getValue();
            } while (!n5gVar.i(value14, nxe.a((nxe) value14, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -29185, 67108863)));
            return;
        }
        if (e77.i(lweVar, xve.a)) {
            i53.A(e9e.r(this), null, null, new yye(false, this, true, false, null), 3);
            return;
        }
        if (e77.i(lweVar, wve.a)) {
            i53.A(e9e.r(this), null, null, new yye(false, this, false, true, null), 3);
            return;
        }
        if (lweVar instanceof bve) {
            bve bveVar = (bve) lweVar;
            i53.A(e9e.r(this), null, null, new yye(true, this, bveVar.a, bveVar.b, null), 3);
            return;
        }
        if (e77.i(lweVar, yue.a)) {
            X();
            return;
        }
        if (e77.i(lweVar, cue.a)) {
            x();
            return;
        }
        if (lweVar instanceof tte) {
            tdb tdbVar = ((nxe) n5gVar.getValue()).C0;
            int i = ((tte) lweVar).a;
            if (a7e.N0((h0e) tdbVar.get(Integer.valueOf(i)))) {
                g0(i);
                return;
            }
            return;
        }
        if (lweVar instanceof ewe) {
            B0(((ewe) lweVar).a);
            return;
        }
        if (lweVar instanceof dwe) {
            dwe dweVar = (dwe) lweVar;
            A0(dweVar.a, dweVar.b, false);
            return;
        }
        if (lweVar instanceof ave) {
            ave aveVar = (ave) lweVar;
            A0(aveVar.a, aveVar.b, true);
            return;
        }
        if (e77.i(lweVar, xue.a)) {
            U();
            return;
        }
        if (e77.i(lweVar, rte.a)) {
            do {
                value13 = n5gVar.getValue();
                nxeVar = (nxe) value13;
                w0fVar = nxeVar.s0;
            } while (!n5gVar.i(value13, nxe.a(nxeVar, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, w0fVar != null ? w0f.b(w0fVar, null, null, null, null, 7) : null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -65, 67108863)));
            return;
        }
        if (lweVar instanceof dte) {
            dte dteVar = (dte) lweVar;
            g(dteVar.a, dteVar.b);
            return;
        }
        if (lweVar instanceof vue) {
            vue vueVar = (vue) lweVar;
            S(vueVar.a, vueVar.b);
            return;
        }
        if (e77.i(lweVar, rve.a)) {
            q0();
            return;
        }
        if (e77.i(lweVar, gue.a)) {
            do {
                value12 = n5gVar.getValue();
            } while (!n5gVar.i(value12, nxe.a((nxe) value12, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1025, 67108863)));
            return;
        }
        if (lweVar instanceof dve) {
            d0(false);
            return;
        }
        if (e77.i(lweVar, eve.a)) {
            d0(true);
            return;
        }
        if (lweVar instanceof jte) {
            jte jteVar = (jte) lweVar;
            l(jteVar.a, jteVar.b);
            return;
        }
        if (e77.i(lweVar, jue.a)) {
            do {
                value11 = n5gVar.getValue();
            } while (!n5gVar.i(value11, nxe.a((nxe) value11, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -4194305, 67108863)));
            return;
        }
        if (lweVar instanceof wue) {
            wue wueVar = (wue) lweVar;
            T(wueVar.a, wueVar.b, wueVar.c);
            return;
        }
        if (e77.i(lweVar, iue.a)) {
            do {
                value10 = n5gVar.getValue();
            } while (!n5gVar.i(value10, nxe.a((nxe) value10, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -8388609, 67108863)));
            return;
        }
        if (lweVar instanceof jwe) {
            E0(((jwe) lweVar).a);
            return;
        }
        if (e77.i(lweVar, kue.a)) {
            y();
            return;
        }
        if (e77.i(lweVar, cwe.a)) {
            z0();
            return;
        }
        if (e77.i(lweVar, uve.a)) {
            t0();
            return;
        }
        if (e77.i(lweVar, lue.a)) {
            do {
                value9 = n5gVar.getValue();
            } while (!n5gVar.i(value9, nxe.a((nxe) value9, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -67108865, 67108863)));
            return;
        }
        if (lweVar instanceof iwe) {
            D0();
            return;
        }
        if (e77.i(lweVar, tve.a)) {
            s0();
            return;
        }
        if (e77.i(lweVar, pve.a)) {
            do {
                value8 = n5gVar.getValue();
            } while (!n5gVar.i(value8, nxe.a((nxe) value8, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, true, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67108862)));
            return;
        }
        if (e77.i(lweVar, bue.a)) {
            do {
                value7 = n5gVar.getValue();
            } while (!n5gVar.i(value7, nxe.a((nxe) value7, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67108862)));
            return;
        }
        if (lweVar instanceof lve) {
            m0(((lve) lweVar).a);
            return;
        }
        if (e77.i(lweVar, qte.a)) {
            o();
            return;
        }
        if (e77.i(lweVar, nve.a)) {
            do {
                value6 = n5gVar.getValue();
            } while (!n5gVar.i(value6, nxe.a((nxe) value6, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, true, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -524289, -1, 67108863)));
            return;
        }
        if (e77.i(lweVar, xte.a)) {
            do {
                value5 = n5gVar.getValue();
            } while (!n5gVar.i(value5, nxe.a((nxe) value5, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -524289, -1, 67108863)));
            return;
        }
        if (lweVar instanceof kve) {
            l0(((kve) lweVar).a);
            return;
        }
        if (e77.i(lweVar, pte.a)) {
            n();
            return;
        }
        if (e77.i(lweVar, cve.a)) {
            a0();
            return;
        }
        if (e77.i(lweVar, hve.a)) {
            i0();
            return;
        }
        if (e77.i(lweVar, jve.a)) {
            k0();
            return;
        }
        if (e77.i(lweVar, hte.a)) {
            i();
            return;
        }
        boolean zI3 = e77.i(lweVar, wte.a);
        m62 m62Var = this.B;
        if (zI3) {
            m62Var.a(o52.a, e9e.r(this));
            return;
        }
        if (lweVar instanceof kwe) {
            m62Var.a(new t52(((kwe) lweVar).a), e9e.r(this));
            return;
        }
        if (e77.i(lweVar, yve.a)) {
            m62Var.a(s52.a, e9e.r(this));
            return;
        }
        if (e77.i(lweVar, fte.a)) {
            m62Var.a(k52.a, e9e.r(this));
            return;
        }
        if (e77.i(lweVar, vte.a)) {
            m62Var.a(p52.a, e9e.r(this));
            return;
        }
        if (e77.i(lweVar, mve.a)) {
            m62Var.a(r52.a, e9e.r(this));
            return;
        }
        if (e77.i(lweVar, ute.a)) {
            m62Var.a(n52.a, e9e.r(this));
            return;
        }
        if (e77.i(lweVar, gte.a)) {
            m62Var.a(l52.a, e9e.r(this));
            return;
        }
        if (e77.i(lweVar, ite.a)) {
            k();
            return;
        }
        if (e77.i(lweVar, gwe.a)) {
            o0();
            return;
        }
        if (e77.i(lweVar, eue.a)) {
            do {
                value4 = n5gVar.getValue();
            } while (!n5gVar.i(value4, nxe.a((nxe) value4, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67108847)));
            return;
        }
        if (e77.i(lweVar, nte.a)) {
            do {
                value3 = n5gVar.getValue();
            } while (!n5gVar.i(value3, nxe.a((nxe) value3, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67108847)));
            i53.A(e9e.r(this), null, null, new wxe(this, ja3Var, (byte) 2), 3);
            return;
        }
        if (e77.i(lweVar, ste.a)) {
            r();
            return;
        }
        if (e77.i(lweVar, hwe.a)) {
            p0();
            return;
        }
        if (e77.i(lweVar, fue.a)) {
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67108735)));
        } else {
            if (!e77.i(lweVar, ote.a)) {
                qp3.c();
                return;
            }
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67108735)));
            i53.A(e9e.r(this), null, null, new wxe(this, ja3Var, b), 3);
        }
    }

    public final void W(int i) {
        n5g n5gVar;
        Object value;
        nxe nxeVar;
        w0f w0fVar;
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = this.L;
        u97 u97Var = (u97) linkedHashMap.remove(numValueOf);
        if (u97Var != null) {
            u97Var.l(null);
        }
        do {
            n5gVar = this.W;
            value = n5gVar.getValue();
            nxeVar = (nxe) value;
            w0fVar = nxeVar.s0;
        } while (!n5gVar.i(value, nxe.a(nxeVar, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, w0fVar != null ? w0f.b(w0fVar, w0fVar.a.i(Integer.valueOf(i), new i9c(7, null)), null, null, null, 14) : null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -65, 67108863)));
        linkedHashMap.put(Integer.valueOf(i), i53.A(e9e.r(this), null, null, new oye(this, i, null), 3));
    }

    public final void X() {
        n5g n5gVar;
        Object value;
        vdb vdbVar;
        j();
        w();
        do {
            n5gVar = this.W;
            value = n5gVar.getValue();
            vdbVar = vdb.v;
            vdbVar.getClass();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, new w0f(vdbVar, null, null, null), null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -65, 67108863)));
        i53.A(e9e.r(this), null, null, new epc(this, null, (byte) 7), 3);
    }

    public final List Y(List list) {
        Map map = b2d.a;
        return b2d.b(list, this.s, this.r);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Z(cte cteVar, la3 la3Var) {
        pye pyeVar;
        if (la3Var instanceof pye) {
            pyeVar = (pye) la3Var;
            int i = pyeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                pyeVar.x = i - Integer.MIN_VALUE;
            } else {
                pyeVar = new pye(this, la3Var);
            }
        } else {
            pyeVar = new pye(this, la3Var);
        }
        Object obj = pyeVar.v;
        int i2 = pyeVar.x;
        try {
            if (i2 == 0) {
                d26.N(obj);
                w73 w73VarE = e();
                pyeVar.x = 1;
                Object objH = w73VarE.h(cteVar, pyeVar);
                jc3 jc3Var = jc3.q;
                if (objH == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return woi.a;
    }

    public final void a0() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.W;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, true, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -3073, -1, 67108863)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b0(int i, la3 la3Var) {
        qye qyeVar;
        Object next;
        List list;
        if (la3Var instanceof qye) {
            qyeVar = (qye) la3Var;
            int i2 = qyeVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qyeVar.y = i2 - Integer.MIN_VALUE;
            } else {
                qyeVar = new qye(this, la3Var);
            }
        } else {
            qyeVar = new qye(this, la3Var);
        }
        Object objW = qyeVar.w;
        int i3 = qyeVar.y;
        LinkedHashMap linkedHashMap = this.M;
        if (i3 == 0) {
            d26.N(objW);
            n5g n5gVar = this.W;
            Iterator<E> it = ((nxe) n5gVar.getValue()).M.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((d0e) next).a != i);
            d0e d0eVar = (d0e) next;
            if (d0eVar != null && (list = d0eVar.g) != null) {
                if (list.isEmpty()) {
                    list = null;
                }
                if (list != null) {
                    return list;
                }
            }
            List list2 = (List) cg5.i(i, linkedHashMap);
            if (list2 != null) {
                return list2;
            }
            w73 w73VarE = e();
            cte cteVar = ((nxe) n5gVar.getValue()).d;
            Integer numW = cteVar != null ? h7e.W(cteVar) : null;
            qyeVar.v = i;
            qyeVar.y = 1;
            objW = w73VarE.w(i, qyeVar, numW, this.F);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = qyeVar.v;
            d26.N(objW);
        }
        List list3 = (List) objW;
        if (!list3.isEmpty()) {
            linkedHashMap.put(new Integer(i), list3);
        }
        return objW;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if (r11 == r9) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable c0(defpackage.la3 r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof defpackage.rye
            if (r0 == 0) goto L14
            r0 = r11
            rye r0 = (defpackage.rye) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.y = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            rye r0 = new rye
            r0.<init>(r10, r11)
            goto L12
        L1a:
            java.lang.Object r11 = r6.w
            int r0 = r6.y
            r1 = 3
            r2 = 2
            r3 = 1
            r7 = 0
            java.lang.String r8 = r10.F
            jc3 r9 = defpackage.jc3.q
            if (r0 == 0) goto L42
            if (r0 == r3) goto L3e
            if (r0 == r2) goto L38
            if (r0 != r1) goto L32
            defpackage.d26.N(r11)     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            goto L7f
        L32:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            return r7
        L38:
            v4c r0 = r6.v
            defpackage.d26.N(r11)     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            goto L63
        L3e:
            defpackage.d26.N(r11)     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            goto L51
        L42:
            defpackage.d26.N(r11)
            q6c r11 = r10.q     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            ph5 r11 = r11.b     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            r6.y = r3     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            java.lang.Object r11 = defpackage.bf3.v(r11, r6)     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            if (r11 == r9) goto L7e
        L51:
            w4c r11 = (defpackage.w4c) r11     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            v4c r0 = r11.i0     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            l0f r11 = r10.p     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            oyc r11 = r11.b     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            r6.v = r0     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            r6.y = r2     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            java.lang.Object r11 = defpackage.bf3.v(r11, r6)     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            if (r11 == r9) goto L7e
        L63:
            r5 = r0
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            boolean r4 = r11.booleanValue()     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            z6c r11 = r10.y     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            java.util.List r3 = defpackage.bn1.N(r8)     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            r6.v = r7     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            r6.y = r1     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            qba r1 = r11.g     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            wu4 r2 = r11.d     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            java.lang.Object r11 = r1.a(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            if (r11 != r9) goto L7f
        L7e:
            return r9
        L7f:
            java.util.Map r11 = (java.util.Map) r11     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            java.lang.Object r11 = r11.get(r8)     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            lv4 r11 = (defpackage.lv4) r11     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            if (r11 == 0) goto L9d
            int r0 = r11.c     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            java.lang.Integer r1 = new java.lang.Integer     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            r1.<init>(r0)     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            int r11 = r11.d     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            java.lang.Integer r0 = new java.lang.Integer     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            r0.<init>(r11)     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            k3b r11 = new k3b     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            r11.<init>(r1, r0)     // Catch: java.lang.Exception -> L9e java.util.concurrent.CancellationException -> Lb5
            return r11
        L9d:
            return r7
        L9e:
            r0 = move-exception
            r11 = r0
            java.lang.String r11 = r11.getMessage()
            java.lang.String r0 = "progress sheet: next episode failed for "
            java.lang.String r1 = ": "
            java.lang.String r11 = defpackage.cg5.n(r0, r8, r1, r11)
            ef8 r10 = r10.Y
            java.lang.String r10 = r10.a
            r0 = 0
            defpackage.leg.X0(r10, r7, r11, r0)
            return r7
        Lb5:
            r0 = move-exception
            r10 = r0
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bze.c0(la3):java.io.Serializable");
    }

    public final void d0(boolean z) {
        n5g n5gVar;
        Object value;
        i53.A(e9e.r(this), null, null, new tye(z, this, (ja3) null), 3);
        do {
            n5gVar = this.W;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1025, 67108863)));
    }

    public final w73 e() {
        Map map = this.d;
        wv0 wv0Var = this.b;
        w73 w73Var = (w73) map.get(wv0Var);
        if (w73Var != null) {
            return w73Var;
        }
        qp3.i("No ContentSource for backend ", wv0Var);
        return null;
    }

    public final void e0() {
        n5g n5gVar;
        Object value;
        this.C.b(new so(to.v, xo.u, this.F));
        i53.A(e9e.r(this), null, null, new pxe(this, null, (byte) 26), 3);
        do {
            n5gVar = this.W;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, Integer.MAX_VALUE, -1, 67108863)));
    }

    public final p4g f(nx4 nx4Var, String str, boolean z, k9 k9Var) {
        this.C.b(new uo(this.F));
        return i53.A(this.E, null, null, new gzd(this, nx4Var, nx4Var.a, str, ((nxe) this.W.getValue()).d, k9Var, z, (ja3) null), 3);
    }

    public final void f0() {
        n5g n5gVar;
        Object value;
        i53.A(e9e.r(this), null, null, new pxe(this, null, (byte) 27), 3);
        do {
            n5gVar = this.W;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -2, 67108863)));
    }

    public final void g(String str, boolean z) {
        bze bzeVar = this;
        n5g n5gVar = bzeVar.W;
        if (((nxe) n5gVar.getValue()).A0) {
            j0(str);
            return;
        }
        bzeVar.C.b(new lp(bzeVar.F));
        while (true) {
            Object value = n5gVar.getValue();
            if (n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, true, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -262657, 67108863))) {
                i53.A(e9e.r(bzeVar), null, null, new txe(bzeVar, str, z, ((nxe) n5gVar.getValue()).d, null, (byte) 0), 3);
                return;
            }
            bzeVar = this;
        }
    }

    public final void g0(int i) {
        i53.A(e9e.r(this), null, null, new bye(this, i, null, (byte) 3), 3);
    }

    public final void h() {
        cte cteVar = ((nxe) this.W.getValue()).d;
        if (cteVar == null) {
            return;
        }
        this.C.b(new so(to.u, xo.u, this.F));
        i53.A(e9e.r(this), null, null, new uxe(this, cteVar, null, (byte) 0), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        if (r8 == r6) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h0(defpackage.la3 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.uye
            if (r0 == 0) goto L13
            r0 = r8
            uye r0 = (defpackage.uye) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            uye r0 = new uye
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.v
            int r1 = r0.x
            java.lang.String r2 = r7.F
            r3 = 2
            r4 = 1
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L37
            if (r1 == r4) goto L33
            if (r1 != r3) goto L2d
            defpackage.d26.N(r8)
            goto L5d
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r5
        L33:
            defpackage.d26.N(r8)
            goto L49
        L37:
            defpackage.d26.N(r8)
            java.lang.Boolean r8 = r7.G
            if (r8 == 0) goto L3f
            return r8
        L3f:
            r0.x = r4
            ff9 r8 = r7.g
            java.lang.Object r8 = r8.a(r2, r0)
            if (r8 == r6) goto L5c
        L49:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            if (r8 == 0) goto L4e
            return r8
        L4e:
            w73 r7 = r7.e()
            r0.x = r3
            zs6 r8 = defpackage.zs6.q
            java.lang.Object r8 = r7.b(r8, r2, r5, r0)
            if (r8 != r6) goto L5d
        L5c:
            return r6
        L5d:
            qh9 r8 = (defpackage.qh9) r8
            if (r8 == 0) goto L64
            boolean r7 = r8.i
            goto L65
        L64:
            r7 = 0
        L65:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bze.h0(la3):java.lang.Object");
    }

    public final void i() {
        String str;
        String str2;
        String str3;
        Integer num;
        Integer num2;
        n5g n5gVar = this.W;
        nx4 nx4Var = ((nxe) n5gVar.getValue()).P;
        if (nx4Var == null) {
            return;
        }
        String str4 = nx4Var.f;
        cte cteVar = ((nxe) n5gVar.getValue()).d;
        if (cteVar == null || (str = cteVar.b) == null) {
            str = "";
        }
        String strP = lra.p(str, " - ", lt4.x(nx4Var.e, nx4Var.a));
        if (cteVar != null) {
            str2 = cteVar.e;
            str3 = cteVar.f;
        } else {
            str2 = null;
            str3 = null;
        }
        Integer num3 = nx4Var.g;
        if (num3 != null) {
            num = num3;
            num2 = null;
        } else if (cteVar != null) {
            num3 = cteVar.j;
            num = num3;
            num2 = null;
        } else {
            num2 = null;
            num = null;
        }
        this.B.a(new q52(new s82(nx4Var.e, nx4Var.a, num, cteVar != null ? h7e.W(cteVar) : num2, str4, this.F, strP, str2, str3)), e9e.r(this));
    }

    public final void i0() {
        Object value;
        n5g n5gVar = this.W;
        if (((nxe) n5gVar.getValue()).R) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, true, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -3073, -1, 67108863)));
        }
    }

    public final void j() {
        LinkedHashMap linkedHashMap = this.L;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((u97) it.next()).l(null);
        }
        linkedHashMap.clear();
    }

    public final void j0(String str) {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.W;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, true, null, null, true, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -311809, 67108863)));
        i53.A(e9e.r(this), null, null, new epc((byte) 8, null, this, str), 3);
    }

    public final void k() {
        cte cteVar = ((nxe) this.W.getValue()).d;
        if (cteVar == null) {
            return;
        }
        this.C.b(new so(to.x, xo.u, this.F));
        i53.A(e9e.r(this), null, null, new vxe(this, cteVar, null, (byte) 0), 3);
    }

    public final void k0() {
        Object value;
        n5g n5gVar = this.W;
        nx4 nx4Var = ((nxe) n5gVar.getValue()).P;
        if (nx4Var == null) {
            return;
        }
        cte cteVar = ((nxe) n5gVar.getValue()).d;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, true, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -4194305, -1, 67108863)));
        i53.A(e9e.r(this), null, null, new vye(this, nx4Var, cteVar, null), 3);
    }

    public final void l(String str, boolean z) {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.W;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, true, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -262657, 67108863)));
        i53.A(e9e.r(this), null, null, new txe(this, str, z, ((nxe) n5gVar.getValue()).d, null, (byte) 1), 3);
    }

    public final void l0(String str) {
        nx4 nx4Var = ((nxe) this.W.getValue()).P;
        if (nx4Var == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new y7a((Object) this, (Object) nx4Var, str, (ja3) null, (byte) 15), 3);
    }

    public final void m(String str, boolean z, qk8 qk8Var) {
        n5g n5gVar = this.W;
        nx4 nx4Var = ((nxe) n5gVar.getValue()).P;
        if (nx4Var == null || ((nxe) n5gVar.getValue()).e0 == null) {
            return;
        }
        w();
        if (((nxe) n5gVar.getValue()).s0 != null) {
            R(nx4Var, str, z, qk8Var);
        } else {
            Q(nx4Var, str, z, qk8Var, true);
        }
    }

    public final void m0(String str) {
        this.C.b(new so(to.w, xo.u, this.F));
        cte cteVar = ((nxe) this.W.getValue()).d;
        if (cteVar == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new y7a((Object) this, str, (Object) cteVar, (ja3) null, (byte) 16), 3);
    }

    public final void n() {
        nx4 nx4Var = ((nxe) this.W.getValue()).P;
        if (nx4Var == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new rzd((byte) 12, (ja3) null, (Object) this, (Object) nx4Var), 3);
    }

    public final void n0(nx4 nx4Var) {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.W;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, nx4Var, true, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -325121, -1, 67108863)));
        p4g p4gVar = this.H;
        ja3 ja3Var = null;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        int i = nx4Var.e;
        int i2 = nx4Var.a;
        lxc lxcVar = this.k;
        lxcVar.getClass();
        String str = this.F;
        str.getClass();
        this.H = ual.Q(new kh5(di5.b(new ba0(lxcVar.a, (byte) 7), new nwc(null, lxcVar, str, i, i2, (byte) 0)), new oxe(this, ja3Var, (byte) 9), (byte) 2), e9e.r(this));
        p4g p4gVar2 = this.I;
        if (p4gVar2 != null) {
            p4gVar2.l(null);
        }
        w6j w6jVar = this.l;
        this.I = ual.Q(new kh5(w6jVar.v(i, str), new ryd((byte) 4, ja3Var, this, nx4Var), (byte) 2), e9e.r(this));
        p4g p4gVar3 = this.J;
        if (p4gVar3 != null) {
            p4gVar3.l(null);
        }
        this.J = ual.Q(new kh5(new c83(w6jVar.w(i, str), di5.b(new ba0(w6jVar.a, (byte) 7), new nwc(null, w6jVar, str, i, i2, (byte) 1)), new wye(nx4Var, null), (byte) 1), new oxe(this, ja3Var, (byte) 10), (byte) 2), e9e.r(this));
        p4g p4gVar4 = this.K;
        if (p4gVar4 != null) {
            p4gVar4.l(null);
        }
        kfa kfaVar = this.o;
        kfaVar.getClass();
        aea aeaVar = kfaVar.b;
        vh9 vh9Var = wh9.Companion;
        aeaVar.getClass();
        this.K = ual.Q(new kh5(jn4.D(aeaVar.a, new String[]{"notes"}, new wda(aeaVar, str, i, i2, null, (byte) 1)), new oxe(this, ja3Var, (byte) 11), (byte) 2), e9e.r(this));
    }

    public final void o() {
        i53.A(e9e.r(this), null, null, new wxe(this, null, (byte) 0), 3);
    }

    public final void o0() {
        i53.A(e9e.r(this), null, null, new pxe(this, null, (byte) 29), 3);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final void p(int i) {
        String str;
        String str2;
        Integer num;
        String str3;
        Integer numX;
        cte cteVar = ((nxe) this.W.getValue()).d;
        wh9 wh9Var = wh9.v;
        if (cteVar == null) {
            str = "";
        } else {
            str = cteVar.C;
            if (str == null) {
                str = cteVar.b;
            }
            if (str == null) {
                str = "";
            }
        }
        String str4 = str + " S" + i;
        if (cteVar != null) {
            String str5 = cteVar.e;
            Integer numW = h7e.W(cteVar);
            String strP = h7e.P(cteVar);
            numX = h7e.X(cteVar);
            num = numW;
            str3 = strP;
            str2 = str5;
        } else {
            str2 = null;
            num = null;
            str3 = null;
            numX = null;
        }
        Integer numValueOf = Integer.valueOf(i);
        String str6 = this.F;
        this.A.a(new gpc(wh9Var, str4, str6, str2, str6, numValueOf, null, null, num, str3, numX, 192));
    }

    public final void p0() {
        i53.A(e9e.r(this), null, null, new xye(this, null, (byte) 0), 3);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public final void q() {
        String str;
        Integer num;
        Integer num2;
        String str2;
        Integer numX;
        cte cteVar = ((nxe) this.W.getValue()).d;
        wh9 wh9Var = wh9.u;
        if (cteVar == null) {
            str = "";
        } else {
            str = cteVar.C;
            if (str == null) {
                str = cteVar.b;
            }
            if (str == null) {
                str = "";
            }
        }
        String str3 = str;
        String str4 = cteVar != null ? cteVar.e : null;
        if (cteVar != null) {
            Integer num3 = cteVar.c;
            Integer numW = h7e.W(cteVar);
            String strP = h7e.P(cteVar);
            numX = h7e.X(cteVar);
            num = num3;
            num2 = numW;
            str2 = strP;
        } else {
            num = null;
            num2 = null;
            str2 = null;
            numX = null;
        }
        this.A.a(new gpc(wh9Var, str3, this.F, str4, null, null, null, num, num2, str2, numX, 112));
    }

    public final void q0() {
        i53.A(e9e.r(this), null, null, new xye(this, null, (byte) 1), 3);
    }

    public final void r() {
        cte cteVar = ((nxe) this.W.getValue()).d;
        if (cteVar == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new vxe(this, cteVar, null, (byte) 1), 3);
    }

    public final void r0() {
        i53.A(e9e.r(this), null, null, new xye(this, null, (byte) 2), 3);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object s(String str, la3 la3Var) {
        xxe xxeVar;
        cte cteVar;
        if (la3Var instanceof xxe) {
            xxeVar = (xxe) la3Var;
            int i = xxeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xxeVar.x = i - Integer.MIN_VALUE;
            } else {
                xxeVar = new xxe(this, la3Var);
            }
        } else {
            xxeVar = new xxe(this, la3Var);
        }
        Object objK = xxeVar.v;
        int i2 = xxeVar.x;
        woi woiVar = woi.a;
        try {
            if (i2 == 0) {
                d26.N(objK);
                if (this.S || e().q() == wv0.u) {
                    this.S = true;
                    return woiVar;
                }
                obi obiVar = this.f;
                xxeVar.x = 1;
                objK = obiVar.k(str, xxeVar);
                jc3 jc3Var = jc3.q;
                if (objK == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objK);
            }
            lxh lxhVar = (lxh) objK;
            this.S = true;
            if (lxhVar != null) {
                kf9 kf9VarQ = qqh.q(lxhVar);
                n5g n5gVar = this.W;
                while (true) {
                    Object value = n5gVar.getValue();
                    nxe nxeVar = (nxe) value;
                    w73 w73VarE = e();
                    cte cteVar2 = nxeVar.d;
                    s25 s25VarL = lt4.L(w73VarE, cteVar2 != null ? cteVar2.H : null, kf9VarQ.d);
                    if (s25VarL == null) {
                        cteVar = cteVar2;
                    } else {
                        cte cteVarA = cteVar2 != null ? cte.a(cteVar2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, s25VarL, null, -1, 29) : null;
                        if (cteVarA != null) {
                            cteVar = cteVarA;
                        } else {
                            cteVar = cteVar2;
                        }
                    }
                    kf9 kf9Var = kf9VarQ;
                    if (n5gVar.i(value, nxe.a(nxeVar, false, false, null, cteVar, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, kf9Var, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -8388617, -1, -1, 67108863))) {
                        break;
                    }
                    kf9VarQ = kf9Var;
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return woiVar;
    }

    public final void s0() {
        i53.A(e9e.r(this), null, null, new xye(this, null, (byte) 3), 3);
    }

    public final oyc t() {
        return this.X;
    }

    public final void t0() {
        i53.A(e9e.r(this), null, null, new xye(this, null, (byte) 4), 3);
    }

    public final void u(int i, boolean z) {
        nx4 nx4Var = ((nxe) this.W.getValue()).P;
        if (nx4Var == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new ts3(z, this, nx4Var, i, (ja3) null), 3);
    }

    public final void u0(nx4 nx4Var, double d) {
        i53.A(e9e.r(this), null, null, new zye(this, nx4Var, d, ((nxe) this.W.getValue()).d, null), 3);
    }

    public final void v() {
        n5g n5gVar;
        Object value;
        p4g p4gVar = this.H;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        p4g p4gVar2 = this.I;
        if (p4gVar2 != null) {
            p4gVar2.l(null);
        }
        p4g p4gVar3 = this.J;
        if (p4gVar3 != null) {
            p4gVar3.l(null);
        }
        p4g p4gVar4 = this.K;
        if (p4gVar4 != null) {
            p4gVar4.l(null);
        }
        do {
            n5gVar = this.W;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -8387585, -1, 67108863)));
    }

    public final void v0(double d) {
        Object value;
        n5g n5gVar = this.W;
        cte cteVar = ((nxe) n5gVar.getValue()).d;
        if (cteVar != null) {
            int iQ = ul8.Q(d);
            this.C.b(new dp(cp.u, iQ));
            i53.A(e9e.r(this), null, null, new aze(this, iQ, cteVar, d, null), 3);
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -2, 67108863)));
        }
    }

    public final void w() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.W;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -58720257, -1, 67108863)));
    }

    public final String w0(cte cteVar) {
        String str = cteVar.C;
        String str2 = cteVar.b;
        if (str == null) {
            return (this.P || !cteVar.q) ? str2 : "";
        }
        return str;
    }

    public final void x() {
        n5g n5gVar;
        Object value;
        j();
        do {
            n5gVar = this.W;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -65, 67108863)));
        w();
    }

    public final String x0(cte cteVar) {
        String str = cteVar.C;
        String str2 = cteVar.b;
        if (str != null) {
            return str;
        }
        if (this.P || !cteVar.q) {
            return str2;
        }
        return null;
    }

    public final void y() {
        cte cteVar = ((nxe) this.W.getValue()).d;
        if (cteVar == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new yxe(this, cteVar, null, (byte) 0), 3);
    }

    public final void y0() {
        n5g n5gVar = this.W;
        nx4 nx4Var = ((nxe) n5gVar.getValue()).P;
        if (nx4Var == null) {
            return;
        }
        int i = nx4Var.a;
        if (!((nxe) n5gVar.getValue()).T) {
            u(i, false);
            return;
        }
        this.Z.b(new tx4(nx4Var.e, i, this.F));
    }

    public final void z0() {
        nxe nxeVar = (nxe) this.W.getValue();
        cte cteVar = nxeVar.d;
        if (cteVar == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new sec(nxeVar, this, cteVar, null, (byte) 9), 3);
    }
}
