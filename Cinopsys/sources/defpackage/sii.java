package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sii implements sg5 {
    public final /* synthetic */ o1d q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ sg5 u;
    public final /* synthetic */ String[] v;
    public final /* synthetic */ int[] w;

    public sii(o1d o1dVar, boolean z, sg5 sg5Var, String[] strArr, int[] iArr) {
        this.q = o1dVar;
        this.t = z;
        this.u = sg5Var;
        this.v = strArr;
        this.w = iArr;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
    
        if (r9.m(r0, r3) == r10) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009c, code lost:
    
        if (r9.m(r0, r3) == r10) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009e, code lost:
    
        return r10;
     */
    @Override // defpackage.sg5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(int[] r17, defpackage.ja3 r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            boolean r3 = r2 instanceof defpackage.qii
            if (r3 == 0) goto L19
            r3 = r2
            qii r3 = (defpackage.qii) r3
            int r4 = r3.y
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.y = r4
            goto L1e
        L19:
            qii r3 = new qii
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.w
            int r4 = r3.y
            r5 = 0
            o1d r6 = r0.q
            r7 = 2
            r8 = 1
            if (r4 == 0) goto L39
            if (r4 == r8) goto L33
            if (r4 == r7) goto L33
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r5
        L33:
            int[] r0 = r3.v
            defpackage.d26.N(r2)
            goto La0
        L39:
            defpackage.d26.N(r2)
            java.lang.Object r2 = r6.q
            java.lang.String[] r4 = r0.v
            sg5 r9 = r0.u
            jc3 r10 = defpackage.jc3.q
            if (r2 != 0) goto L59
            boolean r0 = r0.t
            if (r0 == 0) goto L9f
            java.util.Set r0 = defpackage.ze0.f1(r4)
            r3.v = r1
            r3.y = r8
            java.lang.Object r0 = r9.m(r0, r3)
            if (r0 != r10) goto L9f
            goto L9e
        L59:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r8 = r4.length
            r11 = 0
            r12 = r11
        L61:
            if (r11 >= r8) goto L8a
            r13 = r4[r11]
            int r14 = r12 + 1
            java.lang.Object r15 = r6.q
            if (r15 == 0) goto L82
            int[] r15 = (int[]) r15
            r18 = r5
            int[] r5 = r0.w
            r5 = r5[r12]
            r12 = r15[r5]
            r5 = r1[r5]
            if (r12 == r5) goto L7c
            r2.add(r13)
        L7c:
            int r11 = r11 + 1
            r5 = r18
            r12 = r14
            goto L61
        L82:
            r18 = r5
            java.lang.String r0 = "Required value was null."
            defpackage.ds.r(r0)
            return r18
        L8a:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L9f
            java.util.Set r0 = defpackage.ql2.D1(r2)
            r3.v = r1
            r3.y = r7
            java.lang.Object r0 = r9.m(r0, r3)
            if (r0 != r10) goto L9f
        L9e:
            return r10
        L9f:
            r0 = r1
        La0:
            r6.q = r0
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sii.m(int[], ja3):java.lang.Object");
    }
}
