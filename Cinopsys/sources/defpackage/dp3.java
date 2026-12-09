package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class dp3 extends ojg implements gt5 {
    public final /* synthetic */ mp3 A;
    public final /* synthetic */ m1d B;
    public final /* synthetic */ ut5 C;
    public final /* synthetic */ boolean D;
    public Serializable w;
    public m1d x;
    public byte y;
    public final /* synthetic */ o1d z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp3(o1d o1dVar, mp3 mp3Var, m1d m1dVar, ut5 ut5Var, boolean z, ja3 ja3Var) {
        super(1, ja3Var);
        this.z = o1dVar;
        this.A = mp3Var;
        this.B = m1dVar;
        this.C = ut5Var;
        this.D = z;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((dp3) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new dp3(this.z, this.A, this.B, this.C, this.D, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
    
        if (r10 == r8) goto L27;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r10) {
        /*
            r9 = this;
            byte r0 = r9.y
            r1 = 0
            m1d r2 = r9.B
            mp3 r3 = r9.A
            o1d r4 = r9.z
            r5 = 3
            r6 = 2
            r7 = 1
            jc3 r8 = defpackage.jc3.q
            if (r0 == 0) goto L36
            if (r0 == r7) goto L2e
            if (r0 == r6) goto L26
            if (r0 != r5) goto L20
            m1d r2 = r9.x
            java.io.Serializable r9 = r9.w
            rc3 r9 = (defpackage.rc3) r9
            defpackage.d26.N(r10)
            goto L76
        L20:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r1
        L26:
            java.io.Serializable r0 = r9.w
            m1d r0 = (defpackage.m1d) r0
            defpackage.d26.N(r10)     // Catch: defpackage.rc3 -> L67
            goto L5e
        L2e:
            java.io.Serializable r0 = r9.w
            o1d r0 = (defpackage.o1d) r0
            defpackage.d26.N(r10)     // Catch: defpackage.rc3 -> L67
            goto L49
        L36:
            defpackage.d26.N(r10)
            r9.w = r4     // Catch: defpackage.rc3 -> L67
            r9.y = r7     // Catch: defpackage.rc3 -> L67
            wo3 r10 = new wo3     // Catch: defpackage.rc3 -> L67
            r10.<init>(r3, r1, r7)     // Catch: defpackage.rc3 -> L67
            java.lang.Object r10 = defpackage.dtk.H(r9, r10)     // Catch: defpackage.rc3 -> L67
            if (r10 == r8) goto L75
            r0 = r4
        L49:
            r0.q = r10     // Catch: defpackage.rc3 -> L67
            ut5 r10 = r9.C     // Catch: defpackage.rc3 -> L67
            boolean r0 = r9.D     // Catch: defpackage.rc3 -> L67
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: defpackage.rc3 -> L67
            r9.w = r2     // Catch: defpackage.rc3 -> L67
            r9.y = r6     // Catch: defpackage.rc3 -> L67
            java.lang.Object r10 = r10.p(r0, r9)     // Catch: defpackage.rc3 -> L67
            if (r10 == r8) goto L75
            r0 = r2
        L5e:
            java.lang.Number r10 = (java.lang.Number) r10     // Catch: defpackage.rc3 -> L67
            int r10 = r10.intValue()     // Catch: defpackage.rc3 -> L67
            r0.q = r10     // Catch: defpackage.rc3 -> L67
            goto L7e
        L67:
            java.lang.Object r10 = r4.q
            r9.w = r1
            r9.x = r2
            r9.y = r5
            java.lang.Object r10 = r3.j(r10, r7, r9)
            if (r10 != r8) goto L76
        L75:
            return r8
        L76:
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r2.q = r9
        L7e:
            woi r9 = defpackage.woi.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dp3.x(java.lang.Object):java.lang.Object");
    }
}
