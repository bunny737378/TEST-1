package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class vgb extends pzi {
    public final wv0 b;
    public final Map c;
    public final kfa d;
    public final k65 e;
    public final zsg f;
    public final yia g;
    public final gw0 h;
    public final jbb i;
    public final ef8 j = new ef8("PersonQuickMenuViewModel");
    public final n5g k;
    public final oyc l;
    public p4g m;
    public p4g n;
    public p4g o;
    public p4g p;
    public String q;
    public Integer r;
    public String s;
    public pgb t;

    public vgb(wv0 wv0Var, Map map, kfa kfaVar, k65 k65Var, zsg zsgVar, yia yiaVar, gw0 gw0Var, jbb jbbVar) {
        this.b = wv0Var;
        this.c = map;
        this.d = kfaVar;
        this.e = k65Var;
        this.f = zsgVar;
        this.g = yiaVar;
        this.h = gw0Var;
        this.i = jbbVar;
        n5g n5gVarA = o5g.a(new rgb());
        this.k = n5gVarA;
        this.l = rn3.s(n5gVarA);
        ual.Q(new kh5(new ba0(wv0Var, (byte) 7), new qgb(this, null, (byte) 0), (byte) 2), e9e.r(this));
    }

    public final void e() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.k;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, rgb.a((rgb) value, null, false, null, false, null, null, false, false, false, false, false, false, null, 8127)));
    }

    public final void f(String str) {
        if (e77.i(this.s, str)) {
            return;
        }
        this.s = str;
        p4g p4gVar = this.p;
        ja3 ja3Var = null;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        k65 k65Var = this.e;
        k65Var.getClass();
        str.getClass();
        this.p = ual.Q(new kh5(((m45) k65Var.a.t).h(wh9.z, str), new sgb(this, ja3Var, (byte) 0), (byte) 2), e9e.r(this));
    }

    public final void g(String str) {
        if (e77.i(this.q, str)) {
            return;
        }
        this.q = str;
        p4g p4gVar = this.n;
        ja3 ja3Var = null;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        kfa kfaVar = this.d;
        kfaVar.getClass();
        str.getClass();
        this.n = ual.Q(new kh5(kfaVar.b.l(wh9.z, str), new qgb(this, ja3Var, (byte) 1), (byte) 2), e9e.r(this));
    }

    public final void h(int i) {
        Integer num = this.r;
        if (num == null || num.intValue() != i) {
            this.r = Integer.valueOf(i);
            p4g p4gVar = this.o;
            ja3 ja3Var = null;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            this.o = ual.Q(new kh5(new uha(this.g.b, i), new sgb(this, ja3Var, (byte) 1), (byte) 2), e9e.r(this));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        if (r8 != r5) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if (r8 == null) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.pgb r7, defpackage.la3 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.tgb
            if (r0 == 0) goto L13
            r0 = r8
            tgb r0 = (defpackage.tgb) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            tgb r0 = new tgb
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.w
            int r1 = r0.y
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L37
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.d26.N(r8)
            return r8
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r4
        L31:
            w73 r6 = r0.v
            defpackage.d26.N(r8)
            goto L60
        L37:
            defpackage.d26.N(r8)
            java.util.Map r8 = r6.c
            wv0 r6 = r6.b
            java.lang.Object r6 = r8.get(r6)
            w73 r6 = (defpackage.w73) r6
            if (r6 == 0) goto L66
            java.lang.String r8 = r7.a()
            if (r8 != 0) goto L67
            java.lang.Integer r7 = r7.b()
            if (r7 == 0) goto L63
            int r7 = r7.intValue()
            r0.v = r6
            r0.y = r3
            java.lang.Object r8 = r6.F(r7, r0)
            if (r8 == r5) goto L71
        L60:
            java.lang.String r8 = (java.lang.String) r8
            goto L64
        L63:
            r8 = r4
        L64:
            if (r8 != 0) goto L67
        L66:
            return r4
        L67:
            r0.v = r4
            r0.y = r2
            java.lang.Object r6 = r6.y(r8, r0)
            if (r6 != r5) goto L72
        L71:
            return r5
        L72:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vgb.i(pgb, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:12:0x002c, B:34:0x008b, B:17:0x003a, B:25:0x0061, B:29:0x0069, B:31:0x006f, B:20:0x0041, B:22:0x0047), top: B:65:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:41:0x009d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:52:0x00be  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
    
        if (r0 == r8) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.pgb r21, defpackage.la3 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vgb.j(pgb, la3):java.lang.Object");
    }
}
