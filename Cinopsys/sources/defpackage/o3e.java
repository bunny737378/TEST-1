package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o3e extends ojg implements vt5 {
    public final /* synthetic */ z3e A;
    public final /* synthetic */ pe6 B;
    public int C;
    public sg5 w;
    public byte x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3e(ja3 ja3Var, z3e z3eVar, pe6 pe6Var) {
        super(3, ja3Var);
        this.A = z3eVar;
        this.B = pe6Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        o3e o3eVar = new o3e((ja3) obj3, this.A, this.B);
        o3eVar.y = (sg5) obj;
        o3eVar.z = obj2;
        return o3eVar.x(woi.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0057, code lost:
    
        if (defpackage.ual.y(r1, r2, r9) == r7) goto L15;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r10) {
        /*
            r9 = this;
            sg5 r0 = r9.y
            java.lang.Object r1 = r9.z
            byte r2 = r9.x
            pe6 r3 = r9.B
            r4 = 2
            r5 = 1
            r6 = 0
            jc3 r7 = defpackage.jc3.q
            if (r2 == 0) goto L25
            if (r2 == r5) goto L1d
            if (r2 != r4) goto L17
            defpackage.d26.N(r10)
            goto L5a
        L17:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r6
        L1d:
            int r0 = r9.C
            sg5 r1 = r9.w
            defpackage.d26.N(r10)
            goto L44
        L25:
            defpackage.d26.N(r10)
            java.lang.Number r1 = (java.lang.Number) r1
            int r10 = r1.intValue()
            r9.y = r6
            r9.z = r6
            r9.w = r0
            r9.C = r10
            r9.x = r5
            z3e r1 = r9.A
            java.lang.Object r1 = r1.s(r3, r10, r9)
            if (r1 == r7) goto L59
            r8 = r0
            r0 = r10
            r10 = r1
            r1 = r8
        L44:
            rg5 r10 = (defpackage.rg5) r10
            s3e r2 = new s3e
            r2.<init>(r10, r3, r0)
            r9.y = r6
            r9.z = r6
            r9.w = r6
            r9.x = r4
            java.lang.Object r9 = defpackage.ual.y(r1, r2, r9)
            if (r9 != r7) goto L5a
        L59:
            return r7
        L5a:
            woi r9 = defpackage.woi.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o3e.x(java.lang.Object):java.lang.Object");
    }
}
