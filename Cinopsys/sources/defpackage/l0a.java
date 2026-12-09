package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class l0a extends pzi {
    public final Boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public final sv2 H;
    public final sv2 I;
    public k3b J;
    public final n5g K;
    public final oyc L;
    public final wv0 b;
    public final Map c;
    public final gw0 d;
    public final b2i e;
    public final ff9 f;
    public final x7j g;
    public final k65 h;
    public final ll2 i;
    public final lxc j;
    public final w6j k;
    public final vd6 l;
    public final cd9 m;
    public final kfa n;
    public final ph9 o;
    public final zsg p;
    public final nd3 q;
    public final hg7 r;
    public final iq2 s;
    public final bq2 t;
    public final jlb u;
    public final fy6 v;
    public final fpc w;
    public final m62 x;
    public final ce5 y;
    public final String z;

    /* JADX WARN: Code duplicated, block: B:12:0x00b4  */
    public l0a(wv0 wv0Var, tx9 tx9Var, Map map, gw0 gw0Var, rpf rpfVar, b2i b2iVar, ff9 ff9Var, x7j x7jVar, k65 k65Var, ll2 ll2Var, lxc lxcVar, w6j w6jVar, vd6 vd6Var, cd9 cd9Var, kfa kfaVar, ph9 ph9Var, zsg zsgVar, yb4 yb4Var, nd3 nd3Var, hg7 hg7Var, iq2 iq2Var, bq2 bq2Var, p57 p57Var, id idVar, jlb jlbVar, a6a a6aVar, fy6 fy6Var, fpc fpcVar, m62 m62Var, ce5 ce5Var, nma nmaVar, l0f l0fVar) {
        tdb tdbVar;
        Object obj;
        nv9 nv9VarD0;
        nz9 nz9Var;
        ja3 ja3Var;
        this.b = wv0Var;
        this.c = map;
        this.d = gw0Var;
        this.e = b2iVar;
        this.f = ff9Var;
        this.g = x7jVar;
        this.h = k65Var;
        this.i = ll2Var;
        this.j = lxcVar;
        this.k = w6jVar;
        this.l = vd6Var;
        this.m = cd9Var;
        this.n = kfaVar;
        this.o = ph9Var;
        this.p = zsgVar;
        this.q = nd3Var;
        this.r = hg7Var;
        this.s = iq2Var;
        this.t = bq2Var;
        this.u = jlbVar;
        this.v = fy6Var;
        this.w = fpcVar;
        this.x = m62Var;
        this.y = ce5Var;
        String str = tx9Var.a;
        this.z = str;
        Boolean bool = tx9Var.b;
        this.A = bool;
        this.H = e77.a();
        this.I = e77.a();
        str.getClass();
        AtomicReference atomicReference = (AtomicReference) a6aVar.b.q;
        do {
            tdbVar = (tdb) atomicReference.get();
            obj = tdbVar.get(str);
        } while (!ee6.w(atomicReference, tdbVar, tdbVar.e(str)));
        qh9 qh9Var = (qh9) obj;
        if (qh9Var == null) {
            nv9VarD0 = null;
        } else {
            qh9Var = qh9Var.b != wh9.t ? null : qh9Var;
            if (qh9Var != null) {
                nv9VarD0 = yg7.d0(qh9Var);
            } else {
                nv9VarD0 = null;
            }
        }
        if (nv9VarD0 != null) {
            nz9Var = new nz9(nv9VarD0, -11);
            ja3Var = null;
        } else {
            ja3Var = null;
            nz9Var = new nz9(null, -1);
        }
        n5g n5gVarA = o5g.a(nz9Var);
        this.K = n5gVarA;
        oyc oycVar = l0fVar.j;
        ny0 ny0Var = new ny0(this, ja3Var, (byte) 2);
        byte b = 1;
        this.L = rn3.W(new c83(n5gVarA, oycVar, ny0Var, (byte) 1), e9e.r(this), nqe.a, n5gVarA.getValue());
        ro roVar = a6aVar.f;
        a6aVar.f = null;
        if (roVar != null) {
            ce5Var.b(new wo(xo.t, str, roVar));
        }
        if (bool != null) {
            this.B = bool.booleanValue();
            if (bool.booleanValue()) {
                D();
            }
        }
        byte b2 = 17;
        ja3 ja3Var2 = null;
        int i = 3;
        i53.A(e9e.r(this), null, null, new qz9(this, ja3Var2, b2), 3);
        byte b3 = 0;
        if (nv9VarD0 != null) {
            i53.A(e9e.r(this), null, null, new it7(b2, ja3Var2, this, nv9VarD0), 3);
            i53.A(e9e.r(this), null, null, new zz9(this, ja3Var2, b), 3);
            if (nv9VarD0.f.isEmpty()) {
                i53.A(e9e.r(this), null, null, new cr(this, ja3Var2, (byte) 21), 3);
            }
        } else {
            i53.A(e9e.r(this), null, null, new zz9(this, ja3Var2, b3), 3);
            i53.A(e9e.r(this), null, null, new qz9(this, ja3Var2, (byte) 5), 3);
        }
        ual.Q(new kh5(di5.b(new ba0(ff9Var.a, (byte) 7), new oe9(ja3Var2, ff9Var, str, b3)), new oz9(this, ja3Var2, (byte) 8), (byte) 2), e9e.r(this));
        ual.Q(new kh5(w6jVar.w, new qz9(this, ja3Var2, (byte) 15), (byte) 2), e9e.r(this));
        sc6 sc6Var = vd6Var.b;
        de6 de6Var = de6.t;
        wh9 wh9Var = wh9.t;
        ual.Q(new kh5(sc6Var.n(de6Var, wh9Var, str, -1), new qz9(this, ja3Var2, (byte) 13), (byte) 2), e9e.r(this));
        ual.Q(new kh5(kfaVar.b.l(wh9Var, str), new oz9(this, ja3Var2, (byte) 7), (byte) 2), e9e.r(this));
        ual.Q(new kh5(ph9Var.a, new pz9(this, ja3Var2, b3), (byte) 2), e9e.r(this));
        ual.Q(new kh5(ph9Var.c, new pz9(this, ja3Var2, b), (byte) 2), e9e.r(this));
        ual.Q(new kh5(ph9Var.e, new pz9(this, ja3Var2, (byte) 2), (byte) 2), e9e.r(this));
        ual.Q(new kh5(bv3.p(yb4Var.b, yb4Var.f, yb4Var.j, new f0a(4, ja3Var2, b3)), new oz9(this, ja3Var2, (byte) 6), (byte) 2), e9e.r(this));
        ual.Q(new kh5(new c83(nd3Var.c, hg7Var.f, new e0a(i, ja3Var2, b3), (byte) 1), new oz9(this, ja3Var2, (byte) 5), (byte) 2), e9e.r(this));
        ual.Q(new kh5(ll2Var.f.d(wh9Var, str), new qz9(this, ja3Var2, (byte) 11), (byte) 2), e9e.r(this));
        ual.Q(new kh5(((m45) k65Var.a.t).h(wh9Var, str), new qz9(this, ja3Var2, (byte) 12), (byte) 2), e9e.r(this));
        ual.Q(new kh5(leg.a0(nmaVar.i(wh9Var, str)), new qz9(this, ja3Var2, (byte) 14), (byte) 2), e9e.r(this));
        ual.Q(new kh5(p57Var.b, new qz9(this, ja3Var2, b3), (byte) 2), e9e.r(this));
        ual.Q(new kh5(p57Var.c, new qz9(this, ja3Var2, b), (byte) 2), e9e.r(this));
        ual.Q(new kh5(p57Var.d, new qz9(this, ja3Var2, (byte) 2), (byte) 2), e9e.r(this));
        ual.Q(new kh5(new c83(idVar.b, idVar.c, new o93(i, ja3Var2, b), (byte) 1), new oz9(this, ja3Var2, b), (byte) 2), e9e.r(this));
        ual.Q(new kh5(new c83(new ba0(wv0Var, (byte) 7), rpfVar.p, new p18(i, ja3Var2, b), (byte) 1), new oz9(this, ja3Var2, b3), (byte) 2), e9e.r(this));
    }

    public static nv9 p(nv9 nv9Var, nv9 nv9Var2) {
        if (nv9Var2 == null) {
            return nv9Var;
        }
        String str = nv9Var2.e;
        if (str == null) {
            str = nv9Var.e;
        }
        String str2 = str;
        List list = nv9Var2.f;
        if (list.isEmpty()) {
            list = nv9Var.f;
        }
        return nv9.a(nv9Var, null, null, null, str2, list, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 268435407);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x035e A[Catch: Exception -> 0x046a, CancellationException -> 0x051c, TryCatch #2 {CancellationException -> 0x051c, Exception -> 0x046a, blocks: (B:12:0x002c, B:29:0x01ce, B:31:0x01d4, B:34:0x0285, B:36:0x0293, B:38:0x029b, B:41:0x02a3, B:43:0x02a7, B:45:0x02ad, B:48:0x035e, B:50:0x0362, B:52:0x036c, B:53:0x0373, B:55:0x037e, B:58:0x0386, B:59:0x0388, B:61:0x0395, B:64:0x039b, B:66:0x03a1, B:71:0x03b5, B:74:0x03c5, B:73:0x03c3, B:68:0x03af, B:63:0x0399, B:51:0x0367, B:24:0x019f), top: B:84:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0362 A[Catch: Exception -> 0x046a, CancellationException -> 0x051c, TryCatch #2 {CancellationException -> 0x051c, Exception -> 0x046a, blocks: (B:12:0x002c, B:29:0x01ce, B:31:0x01d4, B:34:0x0285, B:36:0x0293, B:38:0x029b, B:41:0x02a3, B:43:0x02a7, B:45:0x02ad, B:48:0x035e, B:50:0x0362, B:52:0x036c, B:53:0x0373, B:55:0x037e, B:58:0x0386, B:59:0x0388, B:61:0x0395, B:64:0x039b, B:66:0x03a1, B:71:0x03b5, B:74:0x03c5, B:73:0x03c3, B:68:0x03af, B:63:0x0399, B:51:0x0367, B:24:0x019f), top: B:84:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0367 A[Catch: Exception -> 0x046a, CancellationException -> 0x051c, TryCatch #2 {CancellationException -> 0x051c, Exception -> 0x046a, blocks: (B:12:0x002c, B:29:0x01ce, B:31:0x01d4, B:34:0x0285, B:36:0x0293, B:38:0x029b, B:41:0x02a3, B:43:0x02a7, B:45:0x02ad, B:48:0x035e, B:50:0x0362, B:52:0x036c, B:53:0x0373, B:55:0x037e, B:58:0x0386, B:59:0x0388, B:61:0x0395, B:64:0x039b, B:66:0x03a1, B:71:0x03b5, B:74:0x03c5, B:73:0x03c3, B:68:0x03af, B:63:0x0399, B:51:0x0367, B:24:0x019f), top: B:84:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x037e A[Catch: Exception -> 0x046a, CancellationException -> 0x051c, TryCatch #2 {CancellationException -> 0x051c, Exception -> 0x046a, blocks: (B:12:0x002c, B:29:0x01ce, B:31:0x01d4, B:34:0x0285, B:36:0x0293, B:38:0x029b, B:41:0x02a3, B:43:0x02a7, B:45:0x02ad, B:48:0x035e, B:50:0x0362, B:52:0x036c, B:53:0x0373, B:55:0x037e, B:58:0x0386, B:59:0x0388, B:61:0x0395, B:64:0x039b, B:66:0x03a1, B:71:0x03b5, B:74:0x03c5, B:73:0x03c3, B:68:0x03af, B:63:0x0399, B:51:0x0367, B:24:0x019f), top: B:84:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0383  */
    /* JADX WARN: Code duplicated, block: B:58:0x0386 A[Catch: Exception -> 0x046a, CancellationException -> 0x051c, TryCatch #2 {CancellationException -> 0x051c, Exception -> 0x046a, blocks: (B:12:0x002c, B:29:0x01ce, B:31:0x01d4, B:34:0x0285, B:36:0x0293, B:38:0x029b, B:41:0x02a3, B:43:0x02a7, B:45:0x02ad, B:48:0x035e, B:50:0x0362, B:52:0x036c, B:53:0x0373, B:55:0x037e, B:58:0x0386, B:59:0x0388, B:61:0x0395, B:64:0x039b, B:66:0x03a1, B:71:0x03b5, B:74:0x03c5, B:73:0x03c3, B:68:0x03af, B:63:0x0399, B:51:0x0367, B:24:0x019f), top: B:84:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0399 A[Catch: Exception -> 0x046a, CancellationException -> 0x051c, TryCatch #2 {CancellationException -> 0x051c, Exception -> 0x046a, blocks: (B:12:0x002c, B:29:0x01ce, B:31:0x01d4, B:34:0x0285, B:36:0x0293, B:38:0x029b, B:41:0x02a3, B:43:0x02a7, B:45:0x02ad, B:48:0x035e, B:50:0x0362, B:52:0x036c, B:53:0x0373, B:55:0x037e, B:58:0x0386, B:59:0x0388, B:61:0x0395, B:64:0x039b, B:66:0x03a1, B:71:0x03b5, B:74:0x03c5, B:73:0x03c3, B:68:0x03af, B:63:0x0399, B:51:0x0367, B:24:0x019f), top: B:84:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x03af A[Catch: Exception -> 0x046a, CancellationException -> 0x051c, TryCatch #2 {CancellationException -> 0x051c, Exception -> 0x046a, blocks: (B:12:0x002c, B:29:0x01ce, B:31:0x01d4, B:34:0x0285, B:36:0x0293, B:38:0x029b, B:41:0x02a3, B:43:0x02a7, B:45:0x02ad, B:48:0x035e, B:50:0x0362, B:52:0x036c, B:53:0x0373, B:55:0x037e, B:58:0x0386, B:59:0x0388, B:61:0x0395, B:64:0x039b, B:66:0x03a1, B:71:0x03b5, B:74:0x03c5, B:73:0x03c3, B:68:0x03af, B:63:0x0399, B:51:0x0367, B:24:0x019f), top: B:84:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x03c3 A[Catch: Exception -> 0x046a, CancellationException -> 0x051c, TryCatch #2 {CancellationException -> 0x051c, Exception -> 0x046a, blocks: (B:12:0x002c, B:29:0x01ce, B:31:0x01d4, B:34:0x0285, B:36:0x0293, B:38:0x029b, B:41:0x02a3, B:43:0x02a7, B:45:0x02ad, B:48:0x035e, B:50:0x0362, B:52:0x036c, B:53:0x0373, B:55:0x037e, B:58:0x0386, B:59:0x0388, B:61:0x0395, B:64:0x039b, B:66:0x03a1, B:71:0x03b5, B:74:0x03c5, B:73:0x03c3, B:68:0x03af, B:63:0x0399, B:51:0x0367, B:24:0x019f), top: B:84:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object A(Integer num, boolean z, la3 la3Var) {
        c0a c0aVar;
        Object value;
        String str;
        Object value2;
        Object value3;
        boh bohVar;
        c3j c3jVar;
        Object value4;
        nz9 nz9Var;
        nv9 nv9Var;
        nv9 nv9VarU;
        nv9 nv9Var2;
        v2 v2VarK0;
        String str2;
        amh amhVar;
        Iterable iterable;
        v2 v2VarK1;
        v2 v2VarK2;
        v2 v2Var;
        v2 v2VarK3;
        Object value5;
        Object value6;
        b2i b2iVar = this.e;
        if (la3Var instanceof c0a) {
            c0aVar = (c0a) la3Var;
            int i = c0aVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0aVar.y = i - Integer.MIN_VALUE;
            } else {
                c0aVar = new c0a(this, la3Var);
            }
        } else {
            c0aVar = new c0a(this, la3Var);
        }
        Object obj = c0aVar.w;
        int i2 = c0aVar.y;
        byte b = 1;
        n5g n5gVar = this.K;
        ja3 ja3Var = null;
        try {
            if (i2 == 0) {
                d26.N(obj);
                if (num == null) {
                    do {
                        value3 = n5gVar.getValue();
                    } while (!n5gVar.i(value3, nz9.a((nz9) value3, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1073741825, 4194303)));
                } else {
                    if (z) {
                        do {
                            value2 = n5gVar.getValue();
                        } while (!n5gVar.i(value2, nz9.a((nz9) value2, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, true, true, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1610612737, 4194303)));
                    }
                    String strX = v76.X(b2iVar.e, (String) b2iVar.d.b.q.getValue());
                    int iIntValue = num.intValue();
                    c0aVar.v = strX;
                    c0aVar.y = 1;
                    Object objT = i53.T(b2iVar.f, new a2i(b2iVar, iIntValue, ja3Var, b), c0aVar);
                    jc3 jc3Var = jc3.q;
                    if (objT == jc3Var) {
                        return jc3Var;
                    }
                    str = strX;
                    obj = objT;
                }
                return woi.a;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = c0aVar.v;
            d26.N(obj);
            vjh vjhVar = (vjh) obj;
            this.F = true;
            if (vjhVar == null) {
                do {
                    value6 = n5gVar.getValue();
                } while (!n5gVar.i(value6, nz9.a((nz9) value6, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1610612737, 4194303)));
            } else {
                ijh ijhVar = vjhVar.q;
                nv9 nv9Var3 = ((nz9) n5gVar.getValue()).d;
                if (this.B) {
                    if (o7g.r0(vjhVar.i(), nv9Var3 != null ? nv9Var3.c : null, vjhVar.b, nv9Var3 != null ? gk7.s(nv9Var3) : null)) {
                        bohVar = vjhVar.r;
                        if (bohVar != null) {
                            c3jVar = bohVar.a(str);
                        } else {
                            c3jVar = new c3j();
                        }
                        this.J = new k3b(vjhVar, str);
                        do {
                            value4 = n5gVar.getValue();
                            nz9Var = (nz9) value4;
                            nv9Var = nz9Var.d;
                            if (nv9Var != null) {
                                nv9VarU = c2i.u(nv9Var, vjhVar, str);
                            } else {
                                nv9VarU = null;
                            }
                            if (nv9VarU == null) {
                                nv9VarU = nz9Var.d;
                            }
                            nv9Var2 = nv9VarU;
                            v2VarK0 = ayc.k0(c3jVar.a);
                            str2 = c3jVar.b;
                            amhVar = vjhVar.o;
                            if (amhVar != null || (iterable = amhVar.a) == null) {
                                iterable = mp4.q;
                            }
                            v2VarK1 = ayc.k0(iterable);
                            if (ijhVar != null || (v2VarK2 = ayc.k0(F(ijhVar.a()))) == null) {
                                v2VarK2 = nz9Var.w;
                            }
                            v2Var = v2VarK2;
                            if (ijhVar != null || (v2VarK3 = ayc.k0(F(ijhVar.b()))) == null) {
                                v2VarK3 = nz9Var.x;
                            }
                        } while (!n5gVar.i(value4, nz9.a(nz9Var, false, false, null, nv9Var2, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, v2Var, v2VarK3, false, null, false, null, false, null, v2VarK0, str2, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, v2VarK1, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, 2134900727, -1879048194, 4194303)));
                    } else {
                        do {
                            value5 = n5gVar.getValue();
                        } while (!n5gVar.i(value5, nz9.a((nz9) value5, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1610612737, 4194303)));
                    }
                } else {
                    bohVar = vjhVar.r;
                    if (bohVar != null) {
                        c3jVar = bohVar.a(str);
                    } else {
                        c3jVar = new c3j();
                    }
                    this.J = new k3b(vjhVar, str);
                    do {
                        value4 = n5gVar.getValue();
                        nz9Var = (nz9) value4;
                        nv9Var = nz9Var.d;
                        if (nv9Var != null) {
                            nv9VarU = c2i.u(nv9Var, vjhVar, str);
                        } else {
                            nv9VarU = null;
                        }
                        if (nv9VarU == null) {
                            nv9VarU = nz9Var.d;
                        }
                        nv9Var2 = nv9VarU;
                        v2VarK0 = ayc.k0(c3jVar.a);
                        str2 = c3jVar.b;
                        amhVar = vjhVar.o;
                        if (amhVar != null) {
                            iterable = mp4.q;
                        } else {
                            iterable = mp4.q;
                        }
                        v2VarK1 = ayc.k0(iterable);
                        if (ijhVar != null) {
                            v2VarK2 = nz9Var.w;
                        } else {
                            v2VarK2 = nz9Var.w;
                        }
                        v2Var = v2VarK2;
                        if (ijhVar != null) {
                            v2VarK3 = nz9Var.x;
                        } else {
                            v2VarK3 = nz9Var.x;
                        }
                    } while (!n5gVar.i(value4, nz9.a(nz9Var, false, false, null, nv9Var2, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, v2Var, v2VarK3, false, null, false, null, false, null, v2VarK0, str2, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, v2VarK1, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, 2134900727, -1879048194, 4194303)));
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1610612737, 4194303)));
        }
        return woi.a;
    }

    public final void B() {
        nv9 nv9Var;
        Integer numB;
        nz9 nz9Var = (nz9) this.K.getValue();
        if (nz9Var.A || !nz9Var.z.isEmpty() || (nv9Var = nz9Var.d) == null || (numB = gk7.B(nv9Var)) == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new yz9(this, numB.intValue(), null, (byte) 2), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object C(boolean z, la3 la3Var) {
        d0a d0aVar;
        Object value;
        Object value2;
        if (la3Var instanceof d0a) {
            d0aVar = (d0a) la3Var;
            int i = d0aVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                d0aVar.x = i - Integer.MIN_VALUE;
            } else {
                d0aVar = new d0a(this, la3Var);
            }
        } else {
            d0aVar = new d0a(this, la3Var);
        }
        Object objE = d0aVar.v;
        int i2 = d0aVar.x;
        n5g n5gVar = this.K;
        try {
            if (i2 == 0) {
                d26.N(objE);
                w73 w73VarE = e();
                String str = this.z;
                wh9 wh9Var = wh9.t;
                d0aVar.x = 1;
                objE = w73VarE.e(str, wh9Var, z, d0aVar);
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
            } while (!n5gVar.i(value2, nz9.a((nz9) value2, false, false, null, null, null, null, null, null, null, ayc.k0(list), null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -12289, -1, 4194303)));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -8193, -1, 4194303)));
        }
        return woi.a;
    }

    public final void D() {
        n5g n5gVar;
        Object value;
        if (this.C) {
            return;
        }
        this.C = true;
        do {
            n5gVar = this.K;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -17, -1, 4194303)));
        ff9 ff9Var = this.f;
        String str = this.z;
        ja3 ja3Var = null;
        ual.Q(new kh5(ff9Var.c(str), new oz9(this, ja3Var, (byte) 2), (byte) 2), e9e.r(this));
        ual.Q(new kh5(this.n.v(str), new oz9(this, ja3Var, (byte) 3), (byte) 2), e9e.r(this));
        ual.Q(new kh5(this.k.v(1, str), new oz9(this, ja3Var, (byte) 4), (byte) 2), e9e.r(this));
    }

    public final void E(qx9 qx9Var) {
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
        ja3 ja3Var = null;
        byte b = 0;
        if (e77.i(qx9Var, yw9.a)) {
            i53.A(e9e.r(this), null, null, new zz9(this, ja3Var, b), 3);
            return;
        }
        if (e77.i(qx9Var, mw9.a)) {
            r();
            return;
        }
        if (e77.i(qx9Var, qw9.a)) {
            y();
            return;
        }
        if (e77.i(qx9Var, pw9.a)) {
            v();
            return;
        }
        if (e77.i(qx9Var, ow9.a)) {
            u();
            return;
        }
        if (e77.i(qx9Var, sw9.a)) {
            B();
            return;
        }
        if (e77.i(qx9Var, rw9.a)) {
            z();
            return;
        }
        if (e77.i(qx9Var, nw9.a)) {
            s();
            return;
        }
        if (e77.i(qx9Var, pv9.a)) {
            g();
            return;
        }
        if (e77.i(qx9Var, gx9.a)) {
            Q();
            return;
        }
        boolean zI = e77.i(qx9Var, jw9.a);
        n5g n5gVar = this.K;
        if (zI) {
            do {
                value14 = n5gVar.getValue();
            } while (!n5gVar.i(value14, nz9.a((nz9) value14, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -257, 4194303)));
            return;
        }
        if (qx9Var instanceof ww9) {
            I();
            return;
        }
        if (e77.i(qx9Var, dx9.a)) {
            do {
                value13 = n5gVar.getValue();
            } while (!n5gVar.i(value13, nz9.a((nz9) value13, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, true, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -513, 4194303)));
            return;
        }
        if (e77.i(qx9Var, ew9.a)) {
            do {
                value12 = n5gVar.getValue();
            } while (!n5gVar.i(value12, nz9.a((nz9) value12, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -513, 4194303)));
            return;
        }
        if (qx9Var instanceof lx9) {
            S(((lx9) qx9Var).a);
            return;
        }
        if (qx9Var instanceof xw9) {
            J();
            return;
        }
        if (e77.i(qx9Var, jx9.a)) {
            i53.A(e9e.r(this), null, null, new k0a(false, this, false, null), 3);
            return;
        }
        if (e77.i(qx9Var, lw9.a)) {
            do {
                value11 = n5gVar.getValue();
            } while (!n5gVar.i(value11, nz9.a((nz9) value11, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -106497, 4194303)));
            return;
        }
        if (qx9Var instanceof ov9) {
            f(((ov9) qx9Var).a);
            return;
        }
        if (e77.i(qx9Var, fx9.a)) {
            P();
            return;
        }
        if (e77.i(qx9Var, iw9.a)) {
            do {
                value10 = n5gVar.getValue();
            } while (!n5gVar.i(value10, nz9.a((nz9) value10, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -16385, 4194303)));
            return;
        }
        if (qx9Var instanceof uw9) {
            H(false);
            return;
        }
        if (e77.i(qx9Var, vw9.a)) {
            H(true);
            return;
        }
        if (e77.i(qx9Var, hx9.a)) {
            do {
                value9 = n5gVar.getValue();
            } while (!n5gVar.i(value9, nz9.a((nz9) value9, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, true, false, false, true, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -106497, 4194303)));
            return;
        }
        if (e77.i(qx9Var, kx9.a)) {
            i53.A(e9e.r(this), null, null, new k0a(false, this, true, null), 3);
            return;
        }
        if (qx9Var instanceof tw9) {
            i53.A(e9e.r(this), null, null, new k0a(true, this, ((tw9) qx9Var).a, null), 3);
            return;
        }
        if (qx9Var instanceof uv9) {
            i(((uv9) qx9Var).a);
            return;
        }
        if (e77.i(qx9Var, cw9.a)) {
            n();
            return;
        }
        if (e77.i(qx9Var, ix9.a)) {
            R();
            return;
        }
        if (e77.i(qx9Var, kw9.a)) {
            do {
                value8 = n5gVar.getValue();
            } while (!n5gVar.i(value8, nz9.a((nz9) value8, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -524289, 4194303)));
            return;
        }
        if (qx9Var instanceof ox9) {
            U();
            return;
        }
        if (e77.i(qx9Var, cx9.a)) {
            do {
                value7 = n5gVar.getValue();
            } while (!n5gVar.i(value7, nz9.a((nz9) value7, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, true, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -2097153, 4194303)));
            return;
        }
        if (e77.i(qx9Var, dw9.a)) {
            do {
                value6 = n5gVar.getValue();
            } while (!n5gVar.i(value6, nz9.a((nz9) value6, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -2097153, 4194303)));
            return;
        }
        if (qx9Var instanceof zw9) {
            L(((zw9) qx9Var).a);
            return;
        }
        if (e77.i(qx9Var, xv9.a)) {
            j();
            return;
        }
        if (e77.i(qx9Var, bx9.a)) {
            o();
            return;
        }
        boolean zI2 = e77.i(qx9Var, bw9.a);
        m62 m62Var = this.x;
        if (zI2) {
            m62Var.a(o52.a, e9e.r(this));
            return;
        }
        if (qx9Var instanceof px9) {
            m62Var.a(new t52(((px9) qx9Var).a), e9e.r(this));
            return;
        }
        if (e77.i(qx9Var, sv9.a)) {
            m62Var.a(s52.a, e9e.r(this));
            return;
        }
        if (e77.i(qx9Var, qv9.a)) {
            m62Var.a(k52.a, e9e.r(this));
            return;
        }
        if (e77.i(qx9Var, aw9.a)) {
            m62Var.a(p52.a, e9e.r(this));
            return;
        }
        if (e77.i(qx9Var, ax9.a)) {
            m62Var.a(r52.a, e9e.r(this));
            return;
        }
        if (e77.i(qx9Var, zv9.a)) {
            m62Var.a(n52.a, e9e.r(this));
            return;
        }
        if (e77.i(qx9Var, rv9.a)) {
            m62Var.a(l52.a, e9e.r(this));
            return;
        }
        if (e77.i(qx9Var, ex9.a)) {
            M();
            return;
        }
        if (e77.i(qx9Var, fw9.a)) {
            do {
                value5 = n5gVar.getValue();
            } while (!n5gVar.i(value5, nz9.a((nz9) value5, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, Integer.MAX_VALUE, 4194303)));
            return;
        }
        if (e77.i(qx9Var, tv9.a)) {
            h();
            return;
        }
        if (e77.i(qx9Var, mx9.a)) {
            N();
            return;
        }
        if (e77.i(qx9Var, gw9.a)) {
            do {
                value4 = n5gVar.getValue();
            } while (!n5gVar.i(value4, nz9.a((nz9) value4, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1, 4194299)));
            return;
        }
        if (e77.i(qx9Var, vv9.a)) {
            do {
                value3 = n5gVar.getValue();
            } while (!n5gVar.i(value3, nz9.a((nz9) value3, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1, 4194299)));
            i53.A(e9e.r(this), null, null, new qz9(this, ja3Var, (byte) 23), 3);
            return;
        }
        if (e77.i(qx9Var, yv9.a)) {
            l();
            return;
        }
        if (e77.i(qx9Var, nx9.a)) {
            O();
            return;
        }
        if (e77.i(qx9Var, hw9.a)) {
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, nz9.a((nz9) value2, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1, 4194271)));
        } else {
            if (!e77.i(qx9Var, wv9.a)) {
                qp3.c();
                return;
            }
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1, 4194271)));
            i53.A(e9e.r(this), null, null, new qz9(this, ja3Var, (byte) 24), 3);
        }
    }

    public final List F(List list) {
        Map map = b2d.a;
        return b2d.b(list, this.r, this.q);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object G(nv9 nv9Var, la3 la3Var) {
        g0a g0aVar;
        if (la3Var instanceof g0a) {
            g0aVar = (g0a) la3Var;
            int i = g0aVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                g0aVar.y = i - Integer.MIN_VALUE;
            } else {
                g0aVar = new g0a(this, la3Var);
            }
        } else {
            g0aVar = new g0a(this, la3Var);
        }
        Object objK = g0aVar.w;
        int i2 = g0aVar.y;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objK);
                if (!this.B) {
                    g0aVar.v = nv9Var;
                    g0aVar.y = 1;
                    objK = K(g0aVar);
                    if (objK != obj) {
                    }
                    return obj;
                }
                return woiVar;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    d26.N(objK);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nv9Var = g0aVar.v;
            d26.N(objK);
            if (!((Boolean) objK).booleanValue()) {
                w73 w73VarE = e();
                g0aVar.v = null;
                g0aVar.y = 2;
                if (w73VarE.N(nv9Var, g0aVar) == obj) {
                    return obj;
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return woiVar;
    }

    public final void H(boolean z) {
        n5g n5gVar;
        Object value;
        i53.A(e9e.r(this), null, null, new wz9(z, this, null), 3);
        do {
            n5gVar = this.K;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -16385, 4194303)));
    }

    public final void I() {
        n5g n5gVar;
        Object value;
        this.y.b(new so(to.v, xo.t, this.z));
        i53.A(e9e.r(this), null, null, new i0a(this, null, (byte) 0), 3);
        do {
            n5gVar = this.K;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -257, 4194303)));
    }

    public final void J() {
        n5g n5gVar;
        Object value;
        i53.A(e9e.r(this), null, null, new i0a(this, null, (byte) 1), 3);
        do {
            n5gVar = this.K;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -513, 4194303)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object K(la3 la3Var) {
        j0a j0aVar;
        if (la3Var instanceof j0a) {
            j0aVar = (j0a) la3Var;
            int i = j0aVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                j0aVar.x = i - Integer.MIN_VALUE;
            } else {
                j0aVar = new j0a(this, la3Var);
            }
        } else {
            j0aVar = new j0a(this, la3Var);
        }
        Object objA = j0aVar.v;
        int i2 = j0aVar.x;
        if (i2 == 0) {
            d26.N(objA);
            Boolean bool = this.A;
            if (bool != null) {
                return bool;
            }
            j0aVar.x = 1;
            objA = this.f.a(this.z, j0aVar);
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
        return Boolean.valueOf(e77.i(objA, Boolean.TRUE));
    }

    public final void L(String str) {
        this.y.b(new so(to.w, xo.t, this.z));
        nv9 nv9Var = ((nz9) this.K.getValue()).d;
        if (nv9Var == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new ii(this, str, nv9Var, null, (byte) 14), 3);
    }

    public final void M() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.K;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, true, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, Integer.MAX_VALUE, 4194303)));
    }

    public final void N() {
        i53.A(e9e.r(this), null, null, new qz9(this, null, (byte) 18), 3);
    }

    public final void O() {
        i53.A(e9e.r(this), null, null, new qz9(this, null, (byte) 19), 3);
    }

    public final void P() {
        i53.A(e9e.r(this), null, null, new qz9(this, null, (byte) 20), 3);
    }

    public final void Q() {
        i53.A(e9e.r(this), null, null, new qz9(this, null, (byte) 21), 3);
    }

    public final void R() {
        i53.A(e9e.r(this), null, null, new qz9(this, null, (byte) 22), 3);
    }

    public final void S(double d) {
        Object value;
        n5g n5gVar = this.K;
        nv9 nv9Var = ((nz9) n5gVar.getValue()).d;
        if (nv9Var != null) {
            int iQ = ul8.Q(d);
            Double dValueOf = d % 1.0d == 0.0d ? null : Double.valueOf(d);
            this.y.b(new dp(cp.t, iQ));
            i53.A(e9e.r(this), null, null, new bm1(this, iQ, nv9Var, dValueOf, null), 3);
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -513, 4194303)));
        }
    }

    public final String T(nv9 nv9Var) {
        String str = nv9Var.t;
        String str2 = nv9Var.b;
        if (str == null) {
            return (this.D || !this.B) ? str2 : "";
        }
        return str;
    }

    public final void U() {
        n5g n5gVar;
        Object value;
        i53.A(e9e.r(this), null, null, new qz9(this, null, (byte) 25), 3);
        do {
            n5gVar = this.K;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -524289, 4194303)));
    }

    public final void V() {
        n5g n5gVar;
        Object value;
        nz9 nz9Var;
        ArrayList arrayList;
        ph9 ph9Var = this.o;
        tdb tdbVar = (tdb) ph9Var.a.q.getValue();
        deb debVar = (deb) ph9Var.c.q.getValue();
        deb debVar2 = (deb) ph9Var.e.q.getValue();
        do {
            n5gVar = this.K;
            value = n5gVar.getValue();
            nz9Var = (nz9) value;
            ybe ybeVar = new ybe();
            if (nz9Var.e0) {
                ybeVar.add(jsh.v);
            }
            if (nz9Var.f0) {
                ybeVar.add(jsh.t);
            }
            ybe ybeVarF = ual.f(ybeVar);
            v2 v2Var = nz9Var.D;
            arrayList = new ArrayList();
            for (Object obj : v2Var) {
                String str = ((qh9) obj).a;
                if (!debVar.contains(str) && !ql2.E0(ybeVarF, tdbVar.get(str)) && (!nz9Var.g0 || !debVar2.contains(str))) {
                    arrayList.add(obj);
                }
            }
        } while (!n5gVar.i(value, nz9.a(nz9Var, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, ayc.k0(arrayList), null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -134217729, 4194303)));
    }

    public final w73 e() {
        Map map = this.c;
        wv0 wv0Var = this.b;
        w73 w73Var = (w73) map.get(wv0Var);
        if (w73Var != null) {
            return w73Var;
        }
        qp3.i("No ContentSource for backend ", wv0Var);
        return null;
    }

    public final void f(String str) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        n5g n5gVar = this.K;
        boolean z = ((nz9) n5gVar.getValue()).W;
        String str2 = this.z;
        ce5 ce5Var = this.y;
        ja3 ja3Var = null;
        if (z) {
            nv9 nv9Var = ((nz9) n5gVar.getValue()).d;
            if (nv9Var != null) {
                ce5Var.b(new yo(str2));
                if (!this.B) {
                    i53.A(e9e.r(this), null, null, new tz9(this, str, nv9Var, ja3Var, (byte) 2), 3);
                    do {
                        value3 = n5gVar.getValue();
                    } while (!n5gVar.i(value3, nz9.a((nz9) value3, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -73729, 4194303)));
                    return;
                } else {
                    i53.A(e9e.r(this), null, null, new ii(this, str, nv9Var, new ux9(this, (byte) 1), null, (byte) 13), 3);
                    do {
                        value4 = n5gVar.getValue();
                    } while (!n5gVar.i(value4, nz9.a((nz9) value4, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -73729, 4194303)));
                    return;
                }
            }
            return;
        }
        nv9 nv9Var2 = ((nz9) n5gVar.getValue()).d;
        if (nv9Var2 != null) {
            ce5Var.b(new yo(str2));
            if (!this.B) {
                i53.A(e9e.r(this), null, null, new tz9(this, str, nv9Var2, ja3Var, (byte) 0), 3);
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -8193, 4194303)));
            } else {
                i53.A(e9e.r(this), null, null, new ii(this, str, nv9Var2, new md9((byte) 21), null, (byte) 13), 3);
                k(nv9Var2);
                do {
                    value2 = n5gVar.getValue();
                } while (!n5gVar.i(value2, nz9.a((nz9) value2, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -8193, 4194303)));
            }
        }
    }

    public final void g() {
        nv9 nv9Var = ((nz9) this.K.getValue()).d;
        if (nv9Var == null) {
            return;
        }
        this.y.b(new so(to.u, xo.t, this.z));
        i53.A(e9e.r(this), null, null, new cr((byte) 20, null, this, nv9Var), 3);
    }

    public final void h() {
        nv9 nv9Var = ((nz9) this.K.getValue()).d;
        if (nv9Var == null) {
            return;
        }
        this.y.b(new so(to.x, xo.t, this.z));
        i53.A(e9e.r(this), null, null, new uz9(this, nv9Var, null, (byte) 0), 3);
    }

    public final void i(String str) {
        Object value;
        Object value2;
        n5g n5gVar = this.K;
        nv9 nv9Var = ((nz9) n5gVar.getValue()).d;
        if (nv9Var != null) {
            this.y.b(new yo(this.z));
            ja3 ja3Var = null;
            if (!this.B) {
                i53.A(e9e.r(this), null, null, new tz9(this, str, nv9Var, ja3Var, (byte) 1), 3);
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -40961, 4194303)));
            } else {
                i53.A(e9e.r(this), null, null, new ii(this, str, nv9Var, new md9((byte) 21), null, (byte) 13), 3);
                k(nv9Var);
                do {
                    value2 = n5gVar.getValue();
                } while (!n5gVar.i(value2, nz9.a((nz9) value2, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -40961, 4194303)));
            }
        }
    }

    public final void j() {
        i53.A(e9e.r(this), null, null, new l6((Object) this, (Object) ((nz9) this.K.getValue()).d, false, (ja3) null, (byte) 21), 3);
    }

    public final void k(nv9 nv9Var) {
        wh9 wh9Var = this.B ? wh9.u : wh9.t;
        String str = nv9Var.t;
        if (str == null) {
            str = nv9Var.b;
        }
        this.w.a(new gpc(wh9Var, str, this.z, nv9Var.e, null, null, null, nv9Var.c, gk7.B(nv9Var), gk7.s(nv9Var), null, 1136));
    }

    public final void l() {
        nv9 nv9Var = ((nz9) this.K.getValue()).d;
        if (nv9Var == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new uz9(this, nv9Var, null, (byte) 1), 3);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object m(String str, la3 la3Var) {
        vz9 vz9Var;
        nv9 nv9Var;
        if (la3Var instanceof vz9) {
            vz9Var = (vz9) la3Var;
            int i = vz9Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                vz9Var.x = i - Integer.MIN_VALUE;
            } else {
                vz9Var = new vz9(this, la3Var);
            }
        } else {
            vz9Var = new vz9(this, la3Var);
        }
        Object objJ = vz9Var.v;
        int i2 = vz9Var.x;
        woi woiVar = woi.a;
        try {
            if (i2 == 0) {
                d26.N(objJ);
                if (this.G || e().q() == wv0.u) {
                    this.G = true;
                    return woiVar;
                }
                b2i b2iVar = this.e;
                vz9Var.x = 1;
                objJ = b2iVar.j(str, vz9Var);
                jc3 jc3Var = jc3.q;
                if (objJ == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objJ);
            }
            lxh lxhVar = (lxh) objJ;
            this.G = true;
            if (lxhVar != null) {
                kf9 kf9VarQ = qqh.q(lxhVar);
                n5g n5gVar = this.K;
                while (true) {
                    Object value = n5gVar.getValue();
                    nz9 nz9Var = (nz9) value;
                    w73 w73VarE = e();
                    nv9 nv9Var2 = nz9Var.d;
                    s25 s25VarL = lt4.L(w73VarE, nv9Var2 != null ? nv9Var2.y : null, kf9VarQ.d);
                    if (s25VarL == null) {
                        nv9Var = nv9Var2;
                    } else {
                        nv9 nv9VarA = nv9Var2 != null ? nv9.a(nv9Var2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, s25VarL, null, 251658239) : null;
                        if (nv9VarA != null) {
                            nv9Var = nv9VarA;
                        } else {
                            nv9Var = nv9Var2;
                        }
                    }
                    kf9 kf9Var = kf9VarQ;
                    if (n5gVar.i(value, nz9.a(nz9Var, false, false, null, nv9Var, null, null, null, null, null, null, null, false, false, 0, false, null, false, kf9Var, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -2097161, -1, 4194303))) {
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

    public final void n() {
        nv9 nv9Var;
        if (this.B || (nv9Var = ((nz9) this.K.getValue()).d) == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new uz9(this, nv9Var, null, (byte) 2), 3);
    }

    public final void o() {
        nv9 nv9Var = ((nz9) this.K.getValue()).d;
        if (nv9Var == null) {
            return;
        }
        this.y.b(new so(to.t, xo.t, this.z));
        this.x.a(new q52(new t82(nv9Var.i, gk7.B(nv9Var), this.z, nv9Var.b, nv9Var.e, (String) ql2.M0(nv9Var.f))), e9e.r(this));
    }

    public final nv9 q(nv9 nv9Var, nv9 nv9Var2) {
        s25 s25Var;
        w73 w73VarE = e();
        s25 s25VarQ = nv9Var.y;
        s25 s25Var2 = nv9Var2 != null ? nv9Var2.y : null;
        if (s25VarQ == null) {
            s25Var = s25Var2;
        } else {
            if (s25Var2 != null && w73VarE.k(ty1.q0)) {
                s25VarQ = lt4.Q(s25VarQ, s25Var2);
            }
            s25Var = s25VarQ;
        }
        return nv9.a(nv9Var, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, s25Var, null, 251658239);
    }

    public final void r() {
        n5g n5gVar = this.K;
        if (!((nz9) n5gVar.getValue()).o.isEmpty() || ((nz9) n5gVar.getValue()).p) {
            return;
        }
        i53.A(e9e.r(this), null, null, new cr(this, null, (byte) 22), 3);
    }

    public final void s() {
        Object value;
        n5g n5gVar = this.K;
        nz9 nz9Var = (nz9) n5gVar.getValue();
        if (nz9Var.u0 && nz9Var.v0 == null && !nz9Var.w0) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, true, false, false, false, false, false, 0, false, false, false, false, null, -1, -1, 4193279)));
            i53.A(e9e.r(this), null, null, new qz9(this, null, (byte) 6), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object t(Integer num, la3 la3Var) {
        xz9 xz9Var;
        Object value;
        Object value2;
        Object value3;
        if (la3Var instanceof xz9) {
            xz9Var = (xz9) la3Var;
            int i = xz9Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xz9Var.x = i - Integer.MIN_VALUE;
            } else {
                xz9Var = new xz9(this, la3Var);
            }
        } else {
            xz9Var = new xz9(this, la3Var);
        }
        Object objA = xz9Var.v;
        int i2 = xz9Var.x;
        n5g n5gVar = this.K;
        try {
            if (i2 == 0) {
                d26.N(objA);
                w73 w73VarE = e();
                String str = this.z;
                wh9 wh9Var = wh9.t;
                xz9Var.x = 1;
                objA = w73VarE.A(xz9Var, wh9Var, num, str);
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
                this.E = true;
                do {
                    value3 = n5gVar.getValue();
                } while (!n5gVar.i(value3, nz9.a((nz9) value3, false, false, null, null, null, jd9Var.a, jd9Var.b, jd9Var.c, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -961, -1, 4194303)));
            } else {
                do {
                    value2 = n5gVar.getValue();
                } while (!n5gVar.i(value2, nz9.a((nz9) value2, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -513, -1, 4194303)));
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -513, -1, 4194303)));
        }
        return woi.a;
    }

    public final void u() {
        nv9 nv9Var;
        Integer numB;
        nz9 nz9Var = (nz9) this.K.getValue();
        if (nz9Var.y || !nz9Var.w.isEmpty() || !nz9Var.x.isEmpty() || (nv9Var = nz9Var.d) == null || (numB = gk7.B(nv9Var)) == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new yz9(this, numB.intValue(), null, (byte) 0), 3);
    }

    public final void v() {
        nz9 nz9Var = (nz9) this.K.getValue();
        if (!nz9Var.s || nz9Var.q) {
            return;
        }
        i53.A(e9e.r(this), null, null, new bm1((pzi) this, (Object) nz9Var, (ja3) null, (byte) 2), 3);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ac A[Catch: Exception -> 0x01ad, CancellationException -> 0x01b1, all -> 0x01b3, TryCatch #3 {CancellationException -> 0x01b1, Exception -> 0x01ad, blocks: (B:14:0x0038, B:19:0x0045, B:49:0x0187, B:51:0x0193, B:54:0x019c, B:22:0x004c, B:27:0x0068, B:28:0x006a, B:30:0x0073, B:32:0x0077, B:34:0x007b, B:38:0x00ae, B:41:0x015e, B:43:0x0168, B:46:0x0171, B:37:0x00ac, B:25:0x0054), top: B:66:0x002c, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0193 A[Catch: Exception -> 0x01ad, CancellationException -> 0x01b1, all -> 0x01b3, TryCatch #3 {CancellationException -> 0x01b1, Exception -> 0x01ad, blocks: (B:14:0x0038, B:19:0x0045, B:49:0x0187, B:51:0x0193, B:54:0x019c, B:22:0x004c, B:27:0x0068, B:28:0x006a, B:30:0x0073, B:32:0x0077, B:34:0x007b, B:38:0x00ae, B:41:0x015e, B:43:0x0168, B:46:0x0171, B:37:0x00ac, B:25:0x0054), top: B:66:0x002c, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0199  */
    /* JADX WARN: Code duplicated, block: B:54:0x019c A[Catch: Exception -> 0x01ad, CancellationException -> 0x01b1, all -> 0x01b3, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x01b1, Exception -> 0x01ad, blocks: (B:14:0x0038, B:19:0x0045, B:49:0x0187, B:51:0x0193, B:54:0x019c, B:22:0x004c, B:27:0x0068, B:28:0x006a, B:30:0x0073, B:32:0x0077, B:34:0x007b, B:38:0x00ae, B:41:0x015e, B:43:0x0168, B:46:0x0171, B:37:0x00ac, B:25:0x0054), top: B:66:0x002c, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01a6, code lost:
    
        if (m(r13, r3) == r11) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object w(java.lang.String r98, defpackage.la3 r99) {
        /*
            Method dump skipped, instruction units count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0a.w(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object x(la3 la3Var) {
        b0a b0aVar;
        Object value;
        Object value2;
        if (la3Var instanceof b0a) {
            b0aVar = (b0a) la3Var;
            int i = b0aVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                b0aVar.x = i - Integer.MIN_VALUE;
            } else {
                b0aVar = new b0a(this, la3Var);
            }
        } else {
            b0aVar = new b0a(this, la3Var);
        }
        Object objC = b0aVar.v;
        int i2 = b0aVar.x;
        n5g n5gVar = this.K;
        try {
            if (i2 == 0) {
                d26.N(objC);
                w73 w73VarE = e();
                String str = this.z;
                wh9 wh9Var = wh9.t;
                b0aVar.x = 1;
                objC = w73VarE.C(str, wh9Var, false, b0aVar);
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
            } while (!n5gVar.i(value2, nz9.a((nz9) value2, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, ayc.k0(list), null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1610612737, -1, 4194303)));
            V();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1073741825, -1, 4194303)));
        }
        return woi.a;
    }

    public final void y() {
        n5g n5gVar = this.K;
        if (((nz9) n5gVar.getValue()).t != null || ((nz9) n5gVar.getValue()).u) {
            return;
        }
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 0) {
            i53.A(e9e.r(this), null, null, new qz9(this, null, (byte) 10), 3);
        } else {
            if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return;
            }
            qp3.c();
        }
    }

    public final void z() {
        nv9 nv9Var;
        Integer numB;
        nz9 nz9Var = (nz9) this.K.getValue();
        if (nz9Var.C || nz9Var.B != null || (nv9Var = nz9Var.d) == null || (numB = gk7.B(nv9Var)) == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new yz9(this, numB.intValue(), null, (byte) 1), 3);
    }
}
