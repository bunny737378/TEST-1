package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class a4a extends ybd implements ut5 {
    public int A;
    public long B;
    public boolean C;
    public /* synthetic */ ja3 D;
    public final /* synthetic */ b4a E;
    public final /* synthetic */ t02 F;
    public t02 u;
    public b4a v;
    public long[] w;
    public int x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4a(b4a b4aVar, t02 t02Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.E = b4aVar;
        this.F = t02Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((a4a) v((ja3) obj2, (c9e) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        a4a a4aVar = new a4a(this.E, this.F, ja3Var);
        a4aVar.D = (ja3) obj;
        return a4aVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0099  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:22:0x009f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0051 -> B:14:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006d -> B:19:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            boolean r1 = r0.C
            r2 = 0
            r3 = 8
            r4 = 1
            if (r1 == 0) goto L2c
            if (r1 != r4) goto L25
            int r1 = r0.A
            int r5 = r0.z
            long r6 = r0.B
            int r8 = r0.y
            int r9 = r0.x
            long[] r10 = r0.w
            b4a r11 = r0.v
            t02 r12 = r0.u
            ja3 r13 = r0.D
            c9e r13 = (defpackage.c9e) r13
            defpackage.d26.N(r21)
            goto L94
        L25:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            r0 = 0
            return r0
        L2c:
            defpackage.d26.N(r21)
            ja3 r1 = r0.D
            c9e r1 = (defpackage.c9e) r1
            b4a r5 = r0.E
            z3a r6 = r5.t
            long[] r6 = r6.a
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto La4
            t02 r8 = r0.F
            r9 = r2
        L41:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L9f
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r1
            r1 = r2
            r18 = r10
            r11 = r5
            r10 = r6
            r5 = r12
            r12 = r8
            r8 = r9
            r9 = r7
            r6 = r18
        L64:
            if (r1 >= r5) goto L97
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r6
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L94
            int r2 = r8 << 3
            int r2 = r2 + r1
            r12.t = r2
            z3a r3 = r11.t
            java.lang.Object[] r3 = r3.b
            r2 = r3[r2]
            r0.D = r13
            r0.u = r12
            r0.v = r11
            r0.w = r10
            r0.x = r9
            r0.y = r8
            r0.B = r6
            r0.z = r5
            r0.A = r1
            r0.C = r4
            r13.d(r0, r2)
            jc3 r0 = defpackage.jc3.q
            return r0
        L94:
            long r6 = r6 >> r3
            int r1 = r1 + r4
            goto L64
        L97:
            if (r5 != r3) goto La4
            r7 = r9
            r6 = r10
            r5 = r11
            r1 = r13
            r9 = r8
            r8 = r12
        L9f:
            if (r9 == r7) goto La4
            int r9 = r9 + 1
            goto L41
        La4:
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a4a.x(java.lang.Object):java.lang.Object");
    }
}
