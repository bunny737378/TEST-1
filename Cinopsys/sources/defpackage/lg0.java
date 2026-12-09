package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class lg0 extends ojg implements ut5 {
    public Object A;
    public Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w;
    public byte x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg0(yec yecVar, l1f l1fVar, oba obaVar, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 13;
        this.A = yecVar;
        this.B = l1fVar;
        this.C = obaVar;
        this.z = str;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        if (r0 == r8) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object A(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg0.A(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
    private final Object B(Object obj) throws Throwable {
        l8a l8aVar;
        q8e q8eVar;
        yk0 yk0Var;
        q8e q8eVar2;
        Object objS;
        n5g n5gVar;
        Object value;
        c8a c8aVar;
        tdb tdbVar;
        String str;
        Object pfgVar;
        qh9 qh9VarB;
        yk0 yk0Var2 = (yk0) this.C;
        l8a l8aVar2 = (l8a) this.B;
        byte b = this.x;
        List list = null;
        jc3 jc3Var = jc3.q;
        try {
            if (b == 0) {
                d26.N(obj);
                q8e q8eVar3 = l8aVar2.s;
                this.y = q8eVar3;
                this.z = l8aVar2;
                this.A = yk0Var2;
                this.x = (byte) 1;
                if (q8eVar3.a(this) != jc3Var) {
                    l8aVar = l8aVar2;
                    q8eVar = q8eVar3;
                    yk0Var = yk0Var2;
                }
                return jc3Var;
            }
            if (b != 1) {
                if (b != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q8eVar2 = (q8e) this.y;
                try {
                    d26.N(obj);
                    objS = obj;
                    list = (List) objS;
                    q8eVar = q8eVar2;
                    q8eVar.d();
                    n5gVar = l8aVar2.h;
                    do {
                        value = n5gVar.getValue();
                        c8aVar = (c8a) value;
                        tdbVar = c8aVar.c;
                        str = yk0Var2.a;
                        if (list != null) {
                            String str2 = yk0Var2.d;
                            Integer num = yk0Var2.e;
                            List list2 = r7a.a;
                            str2.getClass();
                            qh9VarB = r7a.b(list, str2, num);
                            if (qh9VarB != null || num == null) {
                                pfgVar = new pfg(list);
                            } else {
                                Integer num2 = qh9VarB.d;
                                int iIntValue = num.intValue();
                                if (num2 != null && num2.intValue() == iIntValue && edg.x0(qh9VarB.c, str2, true)) {
                                    pfgVar = new mfg(qh9VarB, list);
                                } else {
                                    pfgVar = new pfg(list);
                                }
                            }
                        } else {
                            pfgVar = nfg.a;
                        }
                    } while (!n5gVar.i(value, c8a.a(c8aVar, null, null, tdbVar.i(str, pfgVar), null, null, null, 0, 0, 251)));
                    return woi.a;
                } catch (Throwable th) {
                    th = th;
                    q8eVar2.d();
                    throw th;
                }
            }
            yk0Var = (yk0) this.A;
            l8aVar = (l8a) this.z;
            q8eVar = (q8e) this.y;
            d26.N(obj);
            if (l8aVar.o.contains(yk0Var.a)) {
                String str3 = yk0Var.d;
                boolean z = yk0Var.c;
                this.y = q8eVar;
                this.z = null;
                this.A = null;
                this.x = (byte) 2;
                objS = l8aVar.s(this, str3, z, false);
                if (objS != jc3Var) {
                    q8eVar2 = q8eVar;
                    list = (List) objS;
                    q8eVar = q8eVar2;
                }
                return jc3Var;
            }
            q8eVar.d();
            n5gVar = l8aVar2.h;
            do {
                value = n5gVar.getValue();
                c8aVar = (c8a) value;
                tdbVar = c8aVar.c;
                str = yk0Var2.a;
                if (list != null) {
                    String str4 = yk0Var2.d;
                    Integer num3 = yk0Var2.e;
                    List list3 = r7a.a;
                    str4.getClass();
                    qh9VarB = r7a.b(list, str4, num3);
                    if (qh9VarB != null) {
                        pfgVar = new pfg(list);
                    } else {
                        pfgVar = new pfg(list);
                    }
                } else {
                    pfgVar = nfg.a;
                }
            } while (!n5gVar.i(value, c8a.a(c8aVar, null, null, tdbVar.i(str, pfgVar), null, null, null, 0, 0, 251)));
            return woi.a;
        } catch (Throwable th2) {
            th = th2;
            q8eVar2 = q8eVar;
            q8eVar2.d();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        if (r0.A(r1, r0, r3, r11, r5, r29) == r10) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object C(java.lang.Object r30) {
        /*
            r29 = this;
            r6 = r29
            java.lang.Object r0 = r6.A
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r6.B
            r7 = r0
            igb r7 = (defpackage.igb) r7
            java.lang.Object r0 = r6.y
            hc3 r0 = (defpackage.hc3) r0
            byte r0 = r6.x
            woi r8 = defpackage.woi.a
            r2 = 2
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L27
            if (r0 == r3) goto L23
            if (r0 == r2) goto L23
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r4
        L23:
            defpackage.d26.N(r30)     // Catch: java.lang.Throwable -> L62
            goto L60
        L27:
            defpackage.d26.N(r30)
            java.lang.Object r0 = r6.z
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r5 = r6.C
            teb r5 = (defpackage.teb) r5
            boolean r9 = defpackage.xcg.X0(r0)     // Catch: java.lang.Throwable -> L62
            jc3 r10 = defpackage.jc3.q
            if (r9 == 0) goto L47
            kfa r0 = r7.d     // Catch: java.lang.Throwable -> L62
            r6.y = r4     // Catch: java.lang.Throwable -> L62
            r6.x = r3     // Catch: java.lang.Throwable -> L62
            java.lang.Object r0 = r0.j(r6, r1, r3)     // Catch: java.lang.Throwable -> L62
            if (r0 != r10) goto L60
            goto L5f
        L47:
            r3 = r0
            kfa r0 = r7.d     // Catch: java.lang.Throwable -> L62
            r9 = r3
            java.lang.String r3 = r5.b     // Catch: java.lang.Throwable -> L62
            java.lang.Integer r11 = defpackage.dbb.O(r5)     // Catch: java.lang.Throwable -> L62
            java.lang.String r5 = r5.k     // Catch: java.lang.Throwable -> L62
            r6.y = r4     // Catch: java.lang.Throwable -> L62
            r6.x = r2     // Catch: java.lang.Throwable -> L62
            r2 = r9
            r4 = r11
            java.lang.Object r0 = r0.A(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L62
            if (r0 != r10) goto L60
        L5f:
            return r10
        L60:
            r2 = r8
            goto L68
        L62:
            r0 = move-exception
            acd r2 = new acd
            r2.<init>(r0)
        L68:
            java.lang.Throwable r0 = defpackage.dcd.a(r2)
            if (r0 == 0) goto L7b
            ef8 r2 = r7.j
            java.lang.String r3 = "savePersonNote failed for "
            java.lang.String r1 = r3.concat(r1)
            java.lang.String r2 = r2.a
            defpackage.leg.g0(r2, r1, r0)
        L7b:
            n5g r0 = r7.m
        L7d:
            java.lang.Object r1 = r0.getValue()
            r9 = r1
            bgb r9 = (defpackage.bgb) r9
            r27 = 0
            r28 = 522239(0x7f7ff, float:7.31813E-40)
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            bgb r2 = defpackage.bgb.a(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            boolean r1 = r0.i(r1, r2)
            if (r1 == 0) goto L7d
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg0.C(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:63:0x0106  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        if (r0 != r9) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f7, code lost:
    
        if (r3.a(r4, r25) == r9) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object E(java.lang.Object r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg0.E(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        if (r1.A(r2, r12, r4, r5, r0, r11) == r10) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object F(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.A
            r2 = r0
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r0 = r11.B
            r8 = r0
            vgb r8 = (defpackage.vgb) r8
            java.lang.Object r0 = r11.y
            hc3 r0 = (defpackage.hc3) r0
            byte r0 = r11.x
            woi r9 = defpackage.woi.a
            r1 = 2
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L25
            if (r0 == r3) goto L21
            if (r0 == r1) goto L21
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r11)
            return r4
        L21:
            defpackage.d26.N(r12)     // Catch: java.lang.Throwable -> L62
            goto L60
        L25:
            defpackage.d26.N(r12)
            java.lang.Object r12 = r11.z
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r0 = r11.C
            teb r0 = (defpackage.teb) r0
            boolean r5 = defpackage.xcg.X0(r12)     // Catch: java.lang.Throwable -> L62
            jc3 r10 = defpackage.jc3.q
            if (r5 == 0) goto L45
            kfa r12 = r8.d     // Catch: java.lang.Throwable -> L62
            r11.y = r4     // Catch: java.lang.Throwable -> L62
            r11.x = r3     // Catch: java.lang.Throwable -> L62
            java.lang.Object r11 = r12.j(r11, r2, r3)     // Catch: java.lang.Throwable -> L62
            if (r11 != r10) goto L60
            goto L5f
        L45:
            r3 = r1
            kfa r1 = r8.d     // Catch: java.lang.Throwable -> L62
            r5 = r4
            java.lang.String r4 = r0.b     // Catch: java.lang.Throwable -> L62
            r6 = r5
            java.lang.Integer r5 = defpackage.dbb.O(r0)     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = r0.k     // Catch: java.lang.Throwable -> L62
            r11.y = r6     // Catch: java.lang.Throwable -> L62
            r11.x = r3     // Catch: java.lang.Throwable -> L62
            r7 = r11
            r3 = r12
            r6 = r0
            java.lang.Object r11 = r1.A(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L62
            if (r11 != r10) goto L60
        L5f:
            return r10
        L60:
            r12 = r9
            goto L69
        L62:
            r0 = move-exception
            r11 = r0
            acd r12 = new acd
            r12.<init>(r11)
        L69:
            java.lang.Throwable r11 = defpackage.dcd.a(r12)
            if (r11 == 0) goto L7c
            ef8 r12 = r8.j
            java.lang.String r0 = "savePersonNote failed for "
            java.lang.String r0 = r0.concat(r2)
            java.lang.String r12 = r12.a
            defpackage.leg.g0(r12, r0, r11)
        L7c:
            r8.e()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg0.F(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0205, code lost:
    
        if (defpackage.bf3.p(500, r5) == r0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object G(java.lang.Object r149) {
        /*
            Method dump skipped, instruction units count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg0.G(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0092 A[LOOP:2: B:23:0x008c->B:25:0x0092, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e0 A[Catch: Exception -> 0x01dc, CancellationException -> 0x01f3, TryCatch #2 {CancellationException -> 0x01f3, Exception -> 0x01dc, blocks: (B:8:0x0024, B:46:0x00fc, B:38:0x00da, B:40:0x00e0, B:42:0x00ec, B:43:0x00ef, B:13:0x0036), top: B:77:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ec A[Catch: Exception -> 0x01dc, CancellationException -> 0x01f3, TryCatch #2 {CancellationException -> 0x01f3, Exception -> 0x01dc, blocks: (B:8:0x0024, B:46:0x00fc, B:38:0x00da, B:40:0x00e0, B:42:0x00ec, B:43:0x00ef, B:13:0x0036), top: B:77:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0104 A[LOOP:0: B:49:0x0104->B:81:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:51:0x0115  */
    /* JADX WARN: Code duplicated, block: B:54:0x012c  */
    /* JADX WARN: Code duplicated, block: B:56:0x013c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0140  */
    /* JADX WARN: Code duplicated, block: B:61:0x0148  */
    /* JADX WARN: Code duplicated, block: B:64:0x0150  */
    /* JADX WARN: Code duplicated, block: B:84:0x015f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v1, types: [cd9] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00f9 -> B:46:0x00fc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object H(java.lang.Object r66) {
        /*
            Method dump skipped, instruction units count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg0.H(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00de  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:54:0x0104  */
    /* JADX WARN: Code duplicated, block: B:55:0x0106  */
    /* JADX WARN: Code duplicated, block: B:59:0x0114  */
    /* JADX WARN: Code duplicated, block: B:62:0x011f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0127  */
    /* JADX WARN: Code duplicated, block: B:68:0x0169  */
    private final Object I(Object obj) {
        v4a v4aVar;
        o5e o5eVar;
        Object objA0;
        f5e f5eVar;
        hxi hxiVar;
        f30 f30Var;
        long j;
        float f;
        f30 f30Var2;
        f30 f30Var3;
        qgi qgiVar = (qgi) this.C;
        Object obj2 = this.B;
        o5e o5eVar2 = (o5e) this.A;
        f4b f4bVar = o5eVar2.t;
        b4b b4bVar = o5eVar2.A;
        byte b = this.x;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        try {
            if (b == 0) {
                d26.N(obj);
                Object value = f4bVar.getValue();
                if (!e77.i(obj2, value)) {
                    o5eVar2.d0();
                    o5eVar2.i0(0.0f);
                    qgiVar.s(obj2);
                    qgiVar.o(0L);
                    o5eVar2.x(value);
                    f4bVar.setValue(obj2);
                }
                v4aVar = o5eVar2.C;
                this.y = v4aVar;
                this.z = o5eVar2;
                this.x = (byte) 1;
                if (v4aVar.c(this) != jc3Var) {
                    o5eVar = o5eVar2;
                }
            }
            if (b == 1) {
                o5eVar = (o5e) this.z;
                v4aVar = (v4a) this.y;
                d26.N(obj);
            } else {
                if (b == 2) {
                    d26.N(obj);
                    this.y = null;
                    this.x = (byte) 3;
                    if (o5eVar2.m0(this) != jc3Var) {
                        if (!e77.i(o5eVar2.u.getValue(), obj2)) {
                            if (b4bVar.h() < 1.0f) {
                                f5eVar = o5eVar2.G;
                                if (f5eVar == null) {
                                    hxiVar = null;
                                } else if (!e77.i(null, f5eVar.b)) {
                                    hxiVar = f5eVar.b;
                                }
                                f30Var = o5e.K;
                                if (hxiVar != null) {
                                    long j2 = f5eVar.a;
                                    f30 f30Var4 = f5eVar.e;
                                    f30Var2 = f5eVar.f;
                                    if (f30Var2 == null) {
                                        f30Var3 = f30Var;
                                    } else {
                                        f30Var3 = f30Var2;
                                    }
                                    f30Var = (f30) hxiVar.h(j2, f30Var4, o5e.L, f30Var3);
                                } else if (f5eVar != null) {
                                    j = f5eVar.g;
                                    if (j == Long.MIN_VALUE) {
                                        j = o5eVar2.x;
                                    }
                                    f = j / 1.0E9f;
                                    if (f > 0.0f) {
                                        f30Var = new f30(1.0f / f);
                                    }
                                }
                                if (f5eVar == null) {
                                    f5eVar = new f5e();
                                }
                                f30 f30Var5 = f5eVar.e;
                                f5eVar.b = null;
                                f5eVar.c = false;
                                f5eVar.d = b4bVar.h();
                                f30Var5.e(0, b4bVar.h());
                                long j3 = o5eVar2.x;
                                f5eVar.g = j3;
                                f5eVar.a = 0L;
                                f5eVar.f = f30Var;
                                f5eVar.h = ul8.S((1.0d - ((double) b4bVar.h())) * j3);
                                o5eVar2.G = f5eVar;
                            }
                            this.y = null;
                            this.z = null;
                            this.x = (byte) 4;
                            if (o5eVar2.f0(this) != jc3Var) {
                            }
                        }
                    }
                }
                if (b == 3) {
                    d26.N(obj);
                    if (!e77.i(o5eVar2.u.getValue(), obj2)) {
                        if (b4bVar.h() < 1.0f) {
                            f5eVar = o5eVar2.G;
                            if (f5eVar == null) {
                                if (!e77.i(null, f5eVar.b)) {
                                    hxiVar = f5eVar.b;
                                }
                            }
                            hxiVar = null;
                            f30Var = o5e.K;
                            if (hxiVar != null) {
                                long j4 = f5eVar.a;
                                f30 f30Var6 = f5eVar.e;
                                f30Var2 = f5eVar.f;
                                if (f30Var2 == null) {
                                    f30Var3 = f30Var;
                                } else {
                                    f30Var3 = f30Var2;
                                }
                                f30Var = (f30) hxiVar.h(j4, f30Var6, o5e.L, f30Var3);
                            } else if (f5eVar != null && f5eVar.a != 0) {
                                j = f5eVar.g;
                                if (j == Long.MIN_VALUE) {
                                    j = o5eVar2.x;
                                }
                                f = j / 1.0E9f;
                                if (f > 0.0f) {
                                    f30Var = new f30(1.0f / f);
                                }
                            }
                            if (f5eVar == null) {
                                f5eVar = new f5e();
                            }
                            f30 f30Var7 = f5eVar.e;
                            f5eVar.b = null;
                            f5eVar.c = false;
                            f5eVar.d = b4bVar.h();
                            f30Var7.e(0, b4bVar.h());
                            long j5 = o5eVar2.x;
                            f5eVar.g = j5;
                            f5eVar.a = 0L;
                            f5eVar.f = f30Var;
                            f5eVar.h = ul8.S((1.0d - ((double) b4bVar.h())) * j5);
                            o5eVar2.G = f5eVar;
                        }
                        this.y = null;
                        this.z = null;
                        this.x = (byte) 4;
                        if (o5eVar2.f0(this) != jc3Var) {
                        }
                    }
                }
                if (b != 4) {
                    if (b == 5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            o5eVar2.x(obj2);
            o5eVar2.i0(0.0f);
            qgiVar.j();
            this.y = null;
            this.x = (byte) 5;
            return o5eVar2.l0(this) == jc3Var ? jc3Var : woiVar;
            Object obj3 = o5eVar.v;
            v4aVar.g(null);
            if (e77.i(obj2, obj3)) {
                if (!e77.i(o5eVar2.u.getValue(), obj2)) {
                    if (b4bVar.h() < 1.0f) {
                        f5eVar = o5eVar2.G;
                        if (f5eVar == null) {
                            hxiVar = null;
                        } else if (!e77.i(null, f5eVar.b)) {
                            hxiVar = f5eVar.b;
                        }
                        f30Var = o5e.K;
                        if (hxiVar != null) {
                            long j6 = f5eVar.a;
                            f30 f30Var8 = f5eVar.e;
                            f30Var2 = f5eVar.f;
                            if (f30Var2 == null) {
                                f30Var3 = f30Var;
                            } else {
                                f30Var3 = f30Var2;
                            }
                            f30Var = (f30) hxiVar.h(j6, f30Var8, o5e.L, f30Var3);
                        } else if (f5eVar != null) {
                            j = f5eVar.g;
                            if (j == Long.MIN_VALUE) {
                                j = o5eVar2.x;
                            }
                            f = j / 1.0E9f;
                            if (f > 0.0f) {
                                f30Var = new f30(1.0f / f);
                            }
                        }
                        if (f5eVar == null) {
                            f5eVar = new f5e();
                        }
                        f30 f30Var9 = f5eVar.e;
                        f5eVar.b = null;
                        f5eVar.c = false;
                        f5eVar.d = b4bVar.h();
                        f30Var9.e(0, b4bVar.h());
                        long j7 = o5eVar2.x;
                        f5eVar.g = j7;
                        f5eVar.a = 0L;
                        f5eVar.f = f30Var;
                        f5eVar.h = ul8.S((1.0d - ((double) b4bVar.h())) * j7);
                        o5eVar2.G = f5eVar;
                    }
                    this.y = null;
                    this.z = null;
                    this.x = (byte) 4;
                    if (o5eVar2.f0(this) != jc3Var) {
                        o5eVar2.x(obj2);
                        o5eVar2.i0(0.0f);
                        qgiVar.j();
                        this.y = null;
                        this.x = (byte) 5;
                        if (o5eVar2.l0(this) == jc3Var) {
                        }
                    }
                }
            }
            this.y = null;
            this.z = null;
            this.x = (byte) 2;
            if (o5eVar2.E == Long.MIN_VALUE) {
                objA0 = rn3.B(s()).K(this, o5eVar2.H);
                if (objA0 != jc3Var) {
                    objA0 = woiVar;
                }
            } else {
                objA0 = o5eVar2.a0(this);
                if (objA0 != jc3Var) {
                    objA0 = woiVar;
                }
            }
            if (objA0 != jc3Var) {
                this.y = null;
                this.x = (byte) 3;
                if (o5eVar2.m0(this) != jc3Var) {
                    if (!e77.i(o5eVar2.u.getValue(), obj2)) {
                        if (b4bVar.h() < 1.0f) {
                            f5eVar = o5eVar2.G;
                            if (f5eVar == null) {
                                hxiVar = null;
                            } else if (!e77.i(null, f5eVar.b)) {
                                hxiVar = f5eVar.b;
                            }
                            f30Var = o5e.K;
                            if (hxiVar != null) {
                                long j8 = f5eVar.a;
                                f30 f30Var10 = f5eVar.e;
                                f30Var2 = f5eVar.f;
                                if (f30Var2 == null) {
                                    f30Var3 = f30Var;
                                } else {
                                    f30Var3 = f30Var2;
                                }
                                f30Var = (f30) hxiVar.h(j8, f30Var10, o5e.L, f30Var3);
                            } else if (f5eVar != null) {
                                j = f5eVar.g;
                                if (j == Long.MIN_VALUE) {
                                    j = o5eVar2.x;
                                }
                                f = j / 1.0E9f;
                                if (f > 0.0f) {
                                    f30Var = new f30(1.0f / f);
                                }
                            }
                            if (f5eVar == null) {
                                f5eVar = new f5e();
                            }
                            f30 f30Var11 = f5eVar.e;
                            f5eVar.b = null;
                            f5eVar.c = false;
                            f5eVar.d = b4bVar.h();
                            f30Var11.e(0, b4bVar.h());
                            long j9 = o5eVar2.x;
                            f5eVar.g = j9;
                            f5eVar.a = 0L;
                            f5eVar.f = f30Var;
                            f5eVar.h = ul8.S((1.0d - ((double) b4bVar.h())) * j9);
                            o5eVar2.G = f5eVar;
                        }
                        this.y = null;
                        this.z = null;
                        this.x = (byte) 4;
                        if (o5eVar2.f0(this) != jc3Var) {
                            o5eVar2.x(obj2);
                            o5eVar2.i0(0.0f);
                            qgiVar.j();
                            this.y = null;
                            this.x = (byte) 5;
                            if (o5eVar2.l0(this) == jc3Var) {
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            v4aVar.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0071  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    private final Object J(Object obj) throws Throwable {
        ebe ebeVar;
        ebe ebeVar2;
        Throwable th;
        ebe ebeVar3;
        Object objP;
        Object obj2;
        AtomicReference atomicReference = (AtomicReference) this.B;
        hc3 hc3Var = (hc3) this.z;
        byte b = this.x;
        jc3 jc3Var = jc3.q;
        try {
            if (b == 0) {
                d26.N(obj);
                ebeVar = new ebe(ick.X(hc3Var.i()), ((gt5) this.A).j(hc3Var));
                ebe ebeVar4 = (ebe) atomicReference.getAndSet(ebeVar);
                if (ebeVar4 != null) {
                    u97 u97Var = ebeVar4.a;
                    this.z = null;
                    this.y = ebeVar;
                    this.x = (byte) 1;
                    if (ick.y(u97Var, this) != jc3Var) {
                        ebeVar2 = ebeVar;
                    }
                } else {
                    ut5 ut5Var = (ut5) this.C;
                    Object obj3 = ebeVar.b;
                    this.z = null;
                    this.y = ebeVar;
                    this.x = (byte) 2;
                    objP = ut5Var.p(obj3, this);
                    if (objP != jc3Var) {
                        obj2 = objP;
                        ebeVar3 = ebeVar;
                        while (!atomicReference.compareAndSet(ebeVar3, null)) {
                        }
                        return obj2;
                    }
                }
                return jc3Var;
            }
            if (b != 1) {
                if (b != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ebeVar3 = (ebe) this.y;
                try {
                    d26.N(obj);
                    obj2 = obj;
                    while (!atomicReference.compareAndSet(ebeVar3, null) && atomicReference.get() == ebeVar3) {
                    }
                    return obj2;
                } catch (Throwable th2) {
                    th = th2;
                    while (!atomicReference.compareAndSet(ebeVar3, null)) {
                    }
                    throw th;
                }
            }
            ebeVar2 = (ebe) this.y;
            d26.N(obj);
            ut5 ut5Var2 = (ut5) this.C;
            Object obj4 = ebeVar.b;
            this.z = null;
            this.y = ebeVar;
            this.x = (byte) 2;
            objP = ut5Var2.p(obj4, this);
            if (objP != jc3Var) {
                obj2 = objP;
                ebeVar3 = ebeVar;
                while (!atomicReference.compareAndSet(ebeVar3, null)) {
                }
                return obj2;
            }
            return jc3Var;
        } catch (Throwable th3) {
            ebe ebeVar5 = ebeVar;
            th = th3;
            ebeVar3 = ebeVar5;
            while (!atomicReference.compareAndSet(ebeVar3, null) && atomicReference.get() == ebeVar3) {
            }
            throw th;
        }
        ebeVar = ebeVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00d5, code lost:
    
        if (r0 == r5) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0137, code lost:
    
        if (r0 == r5) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object z(java.lang.Object r80) {
        /*
            Method dump skipped, instruction units count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg0.z(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
        }
        return ((lg0) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        switch (b) {
            case 0:
                return new lg0((mg0) this.B, (dw6) obj2, (String) this.A, ja3Var);
            case 1:
                return new lg0((byte) 1, ja3Var, this.B, obj2);
            case 2:
                return new lg0((pzi) obj2, ja3Var, (byte) 2);
            case 3:
                lg0 lg0Var = new lg0((byte) 3, ja3Var, this.B, obj2);
                lg0Var.A = obj;
                return lg0Var;
            case 4:
                return new lg0((pzi) obj2, ja3Var, (byte) 4);
            case 5:
                return new lg0((zk) this.y, (cyf) this.B, (String) this.z, (String) this.A, (gl) obj2, ja3Var, (byte) 5);
            case 6:
                return new lg0((d28) this.y, (d18) this.B, (String) this.z, (String) this.A, (e28) obj2, ja3Var, (byte) 6);
            case 7:
                return new lg0((yk0) this.B, (w73) this.A, ja3Var, (l8a) obj2, (String) this.z);
            case 8:
                return new lg0((byte) 8, ja3Var, this.B, obj2);
            case 9:
                return new lg0((eub) this.B, (String) this.z, (qza) obj2, ja3Var);
            case 10:
                lg0 lg0Var2 = new lg0((igb) this.B, (String) this.z, (String) this.A, (teb) obj2, ja3Var, (byte) 10);
                lg0Var2.y = obj;
                return lg0Var2;
            case 11:
                lg0 lg0Var3 = new lg0((byte) 11, ja3Var, this.B, obj2);
                lg0Var3.A = obj;
                return lg0Var3;
            case 12:
                lg0 lg0Var4 = new lg0((vgb) this.B, (String) this.z, (String) this.A, (teb) obj2, ja3Var, (byte) 12);
                lg0Var4.y = obj;
                return lg0Var4;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new lg0((yec) this.A, (l1f) this.B, (oba) obj2, (String) this.z, ja3Var);
            case 14:
                return new lg0(this.A, this.B, obj2, ja3Var, (byte) 14);
            case 15:
                return new lg0(this.A, this.B, obj2, ja3Var, (byte) 15);
            case 16:
                lg0 lg0Var5 = new lg0(this.A, this.B, obj2, ja3Var, (byte) 16);
                lg0Var5.z = obj;
                return lg0Var5;
            default:
                lg0 lg0Var6 = new lg0((p5i) obj2, (String) this.z, ja3Var);
                lg0Var6.B = obj;
                return lg0Var6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:380:0x086a A[PHI: r1 r2 r3
      0x086a: PHI (r1v24 java.util.Iterator) = (r1v23 java.util.Iterator), (r1v25 java.util.Iterator) binds: [B:379:0x0864, B:396:0x08c7] A[DONT_GENERATE, DONT_INLINE]
      0x086a: PHI (r2v20 x01) = (r2v19 x01), (r2v21 x01) binds: [B:379:0x0864, B:396:0x08c7] A[DONT_GENERATE, DONT_INLINE]
      0x086a: PHI (r3v8 v2) = (r3v7 v2), (r3v9 v2) binds: [B:379:0x0864, B:396:0x08c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:382:0x0870  */
    /* JADX WARN: Code duplicated, block: B:385:0x0881  */
    /* JADX WARN: Code duplicated, block: B:389:0x088f  */
    /* JADX WARN: Code duplicated, block: B:395:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:397:0x08c9  */
    /* JADX WARN: Code duplicated, block: B:457:0x09d0  */
    /* JADX WARN: Code duplicated, block: B:464:0x09ea  */
    /* JADX WARN: Code duplicated, block: B:585:0x08cb A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r1v42, types: [byte] */
    /* JADX WARN: Type inference failed for: r1v43, types: [t4a] */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r20v17 */
    /* JADX WARN: Type inference failed for: r20v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v19 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v51, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v52, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:390:0x08b8 -> B:392:0x08bc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r35) {
        /*
            Method dump skipped, instruction units count: 2670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg0.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg0(mg0 mg0Var, dw6 dw6Var, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.B = mg0Var;
        this.C = dw6Var;
        this.A = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg0(yk0 yk0Var, w73 w73Var, ja3 ja3Var, l8a l8aVar, String str) {
        super(2, ja3Var);
        this.w = (byte) 7;
        this.A = w73Var;
        this.z = str;
        this.B = yk0Var;
        this.C = l8aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg0(eub eubVar, String str, qza qzaVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 9;
        this.B = eubVar;
        this.z = str;
        this.C = qzaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lg0(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.B = obj;
        this.C = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg0(p5i p5iVar, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 17;
        this.C = p5iVar;
        this.z = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lg0(pzi pziVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.C = pziVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lg0(pzi pziVar, String str, String str2, teb tebVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.B = pziVar;
        this.z = str;
        this.A = str2;
        this.C = tebVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lg0(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
        this.B = obj2;
        this.C = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lg0(Object obj, Object obj2, String str, String str2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.B = obj2;
        this.z = str;
        this.A = str2;
        this.C = obj3;
    }
}
