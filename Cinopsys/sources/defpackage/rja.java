package defpackage;

import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;

/* JADX INFO: loaded from: classes.dex */
public final class rja extends pzi {
    public final csb b;
    public final l0f c;
    public final o72 d;
    public final yia e;
    public final cja f;
    public final n5g g;
    public final oyc h;
    public final ef8 i;

    public rja(csb csbVar, l0f l0fVar, o72 o72Var, yia yiaVar, cja cjaVar) {
        this.b = csbVar;
        this.c = l0fVar;
        this.d = o72Var;
        this.e = yiaVar;
        this.f = cjaVar;
        n5g n5gVarA = o5g.a(new mja());
        this.g = n5gVarA;
        this.h = rn3.s(n5gVarA);
        this.i = new ef8("NotificationSettingsVM");
        ja3 ja3Var = null;
        byte b = 1;
        ual.Q(new kh5(csbVar.d, new nja(this, ja3Var, b), (byte) 2), e9e.r(this));
        ual.Q(new kh5(csbVar.e, new oja(this, ja3Var, b), (byte) 2), e9e.r(this));
        ual.Q(new kh5(l0fVar.g, new nja(this, ja3Var, (byte) 2), (byte) 2), e9e.r(this));
        ual.Q(new kh5(l0fVar.h, new nja(this, ja3Var, (byte) 3), (byte) 2), e9e.r(this));
        ual.Q(new kh5(l0fVar.i, new nja(this, ja3Var, (byte) 4), (byte) 2), e9e.r(this));
        ual.Q(new kh5(o72Var.b, new nja(this, ja3Var, (byte) 5), (byte) 2), e9e.r(this));
        ual.Q(new kh5(yiaVar.e, new nja(this, ja3Var, (byte) 6), (byte) 2), e9e.r(this));
        ual.Q(new kh5(yiaVar.f, new nja(this, ja3Var, (byte) 7), (byte) 2), e9e.r(this));
        ual.Q(new kh5(yiaVar.g, new nja(this, ja3Var, (byte) 8), (byte) 2), e9e.r(this));
        byte b2 = 0;
        ual.Q(new kh5(yiaVar.h, new nja(this, ja3Var, b2), (byte) 2), e9e.r(this));
        ual.Q(new kh5(yiaVar.d, new oja(this, ja3Var, b2), (byte) 2), e9e.r(this));
    }

    public final void e() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.g;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, mja.a((mja) value, false, null, false, false, false, false, false, false, false, false, 0, false, false, false, false, 24575)));
    }

    public final void f() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.g;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, mja.a((mja) value, false, null, false, false, false, false, false, false, false, false, 0, false, false, false, false, 30719)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        if (r4.b(r2) == r7) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.la3 r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            boolean r2 = r1 instanceof defpackage.pja
            if (r2 == 0) goto L17
            r2 = r1
            pja r2 = (defpackage.pja) r2
            int r3 = r2.x
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.x = r3
            goto L1c
        L17:
            pja r2 = new pja
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.v
            int r3 = r2.x
            yia r4 = r0.e
            r5 = 2
            r6 = 1
            jc3 r7 = defpackage.jc3.q
            if (r3 == 0) goto L3b
            if (r3 == r6) goto L37
            if (r3 != r5) goto L30
            defpackage.d26.N(r1)
            goto L65
        L30:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            r0 = 0
            return r0
        L37:
            defpackage.d26.N(r1)
            goto L54
        L3b:
            defpackage.d26.N(r1)
            cja r1 = r0.f
            kck r1 = (defpackage.kck) r1
            android.content.Context r1 = r1.a
            boolean r1 = defpackage.ad4.a(r1)
            if (r1 != 0) goto L8c
            bg9 r1 = r4.i
            r2.x = r6
            java.lang.Object r1 = defpackage.bf3.v(r1, r2)
            if (r1 == r7) goto L64
        L54:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L8c
            r2.x = r5
            java.lang.Object r1 = r4.b(r2)
            if (r1 != r7) goto L65
        L64:
            return r7
        L65:
            n5g r1 = r0.g
            java.lang.Object r2 = r1.getValue()
            r3 = r2
            mja r3 = (defpackage.mja) r3
            r18 = 0
            r19 = 24575(0x5fff, float:3.4437E-41)
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 1
            mja r3 = defpackage.mja.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            boolean r1 = r1.i(r2, r3)
            if (r1 == 0) goto L65
        L8c:
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rja.g(la3):java.lang.Object");
    }

    public final void h(boolean z) {
        try {
            cja cjaVar = this.f;
            if (!z) {
                cjaVar.getClass();
                return;
            }
            kck kckVar = (kck) cjaVar;
            kckVar.getClass();
            ef8 ef8Var = NotificationCheckWorker.p;
            bki.Y(kckVar.a);
        } catch (Exception e) {
            leg.X0(this.i.a, e, "Failed to enqueue NotificationCheckWorker.runOnce", true);
        }
    }
}
