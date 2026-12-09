package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ilg extends ojg implements ut5 {
    public byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ yz y;
    public final /* synthetic */ short z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ilg(yz yzVar, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = yzVar;
        this.z = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((ilg) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        ilg ilgVar = new ilg(this.y, this.z, ja3Var);
        ilgVar.x = obj;
        return ilgVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057 A[PHI: r14
      0x0057: PHI (r14v2 'this' ilg) = (r14v4 'this' ilg), (r14v0 'this' ilg A[IMMUTABLE_TYPE, THIS]) binds: [B:19:0x0055, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        if (defpackage.yz.a(r14.y, r8, r9, null, null, r12, 12) == r6) goto L22;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0076 -> B:23:0x0079). Please report as a decompilation issue!!! */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.x
            hc3 r0 = (defpackage.hc3) r0
            byte r1 = r14.w
            r2 = 0
            r3 = 1
            r4 = 2
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r4) goto L17
            defpackage.d26.N(r15)
            r12 = r14
            goto L79
        L17:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r14)
            return r5
        L1d:
            defpackage.d26.N(r15)
            goto L57
        L21:
            defpackage.d26.N(r15)
            yb3 r15 = r0.i()
            xe8 r0 = defpackage.xe8.S
            wb3 r15 = r15.R(r0)
            zs9 r15 = (defpackage.zs9) r15
            if (r15 == 0) goto L3c
            float r15 = r15.G()
            java.lang.Float r0 = new java.lang.Float
            r0.<init>(r15)
            goto L3d
        L3c:
            r0 = r5
        L3d:
            boolean r15 = defpackage.e77.h(r0, r2)
            if (r15 == 0) goto L46
            woi r14 = defpackage.woi.a
            return r14
        L46:
            java.lang.Float r15 = new java.lang.Float
            r15.<init>(r2)
            r14.x = r5
            r14.w = r3
            yz r0 = r14.y
            java.lang.Object r15 = r0.f(r14, r15)
            if (r15 == r6) goto L78
        L57:
            java.lang.Float r8 = new java.lang.Float
            r15 = 1065353216(0x3f800000, float:1.0)
            r8.<init>(r15)
            r15 = 0
            qp3 r0 = defpackage.ol4.d
            short r1 = r14.z
            tji r9 = defpackage.ayc.o0(r1, r15, r0, r4)
            r14.x = r5
            r14.w = r4
            yz r7 = r14.y
            r10 = 0
            r11 = 0
            r13 = 12
            r12 = r14
            java.lang.Object r14 = defpackage.yz.a(r7, r8, r9, r10, r11, r12, r13)
            if (r14 != r6) goto L79
        L78:
            return r6
        L79:
            r14 = r12
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ilg.x(java.lang.Object):java.lang.Object");
    }
}
