package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ayg {
    public static final ah4 a = new ah4(3, null, 6);

    public static Object a(ujg ujgVar, ja3 ja3Var, int i) {
        return b(ujgVar, (i & 1) != 0, (i & 2) != 0 ? cmb.t : cmb.q, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0047 -> B:18:0x004a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(defpackage.ujg r5, boolean r6, defpackage.cmb r7, defpackage.ja3 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.rxg
            if (r0 == 0) goto L13
            r0 = r8
            rxg r0 = (defpackage.rxg) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            rxg r0 = new rxg
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.y
            int r1 = r0.z
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2f
            boolean r5 = r0.x
            cmb r6 = r0.w
            ujg r7 = r0.v
            defpackage.d26.N(r8)
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
            goto L4a
        L2f:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            r5 = 0
            return r5
        L36:
            defpackage.d26.N(r8)
        L39:
            r0.v = r5
            r0.w = r7
            r0.x = r6
            r0.z = r2
            java.lang.Object r8 = r5.d(r7, r0)
            jc3 r1 = defpackage.jc3.q
            if (r8 != r1) goto L4a
            return r1
        L4a:
            bmb r8 = (defpackage.bmb) r8
            boolean r1 = e(r8, r6)
            if (r1 == 0) goto L39
            java.util.List r5 = r8.a
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ayg.b(ujg, boolean, cmb, ja3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004a A[LOOP:0: B:19:0x0048->B:20:0x004a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0068 A[LOOP:1: B:22:0x005c->B:25:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003b -> B:18:0x003e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x005e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(defpackage.ujg r7, defpackage.la3 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.sxg
            if (r0 == 0) goto L13
            r0 = r8
            sxg r0 = (defpackage.sxg) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            sxg r0 = new sxg
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.w
            int r1 = r0.x
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            ujg r7 = r0.v
            defpackage.d26.N(r8)
            goto L3e
        L27:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            r7 = 0
            return r7
        L2e:
            defpackage.d26.N(r8)
        L31:
            r0.v = r7
            r0.x = r2
            java.lang.Object r8 = defpackage.ujg.e(r7, r0)
            jc3 r1 = defpackage.jc3.q
            if (r8 != r1) goto L3e
            return r1
        L3e:
            bmb r8 = (defpackage.bmb) r8
            java.util.List r1 = r8.a
            int r3 = r1.size()
            r4 = 0
            r5 = r4
        L48:
            if (r5 >= r3) goto L56
            java.lang.Object r6 = r1.get(r5)
            jmb r6 = (defpackage.jmb) r6
            r6.a()
            int r5 = r5 + 1
            goto L48
        L56:
            java.util.List r8 = r8.a
            int r1 = r8.size()
        L5c:
            if (r4 >= r1) goto L6b
            java.lang.Object r3 = r8.get(r4)
            jmb r3 = (defpackage.jmb) r3
            boolean r3 = r3.d
            if (r3 != 0) goto L31
            int r4 = r4 + 1
            goto L5c
        L6b:
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ayg.c(ujg, la3):java.lang.Object");
    }

    public static Object d(omb ombVar, gt5 gt5Var, mi2 mi2Var, gt5 gt5Var2, ja3 ja3Var, int i) {
        gt5 gt5Var3 = (i & 1) != 0 ? null : gt5Var;
        Object obj = mi2Var;
        if ((i & 4) != 0) {
            obj = a;
        }
        Object objQ = bv3.q(ja3Var, new ha(ombVar, gt5Var3, obj, (i & 8) != 0 ? null : gt5Var2, null, (byte) 24));
        return objQ == jc3.q ? objQ : woi.a;
    }

    public static final boolean e(bmb bmbVar, boolean z) {
        List list = bmbVar.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            jmb jmbVar = (jmb) list.get(i);
            if (!(z ? q7b.B(jmbVar) : q7b.C(jmbVar))) {
                return false;
            }
        }
        return true;
    }

    public static boolean f(bmb bmbVar) {
        return e(bmbVar, true);
    }

    public static p4g g(hc3 hc3Var, p4g p4gVar, ut5 ut5Var) {
        return i53.A(hc3Var, null, lc3.v, new sec((byte) 11, (ja3) null, (Object) p4gVar, (Object) ut5Var), 1);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x037e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0121  */
    /* JADX WARN: Code duplicated, block: B:26:0x013c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0142  */
    /* JADX WARN: Code duplicated, block: B:30:0x015e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0172  */
    /* JADX WARN: Code duplicated, block: B:34:0x018d  */
    /* JADX WARN: Code duplicated, block: B:37:0x019f  */
    /* JADX WARN: Code duplicated, block: B:39:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:42:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:44:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:45:0x01db  */
    /* JADX WARN: Code duplicated, block: B:47:0x01df  */
    /* JADX WARN: Code duplicated, block: B:50:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:51:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:53:0x020b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x020d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x020f  */
    /* JADX WARN: Code duplicated, block: B:57:0x021a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0249  */
    /* JADX WARN: Code duplicated, block: B:62:0x0256 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0258  */
    /* JADX WARN: Code duplicated, block: B:65:0x0263  */
    /* JADX WARN: Code duplicated, block: B:67:0x0274  */
    /* JADX WARN: Code duplicated, block: B:68:0x0290  */
    /* JADX WARN: Code duplicated, block: B:70:0x0296  */
    /* JADX WARN: Code duplicated, block: B:72:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:79:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x0326  */
    /* JADX WARN: Code duplicated, block: B:85:0x0332  */
    /* JADX WARN: Code duplicated, block: B:87:0x0336  */
    /* JADX WARN: Code duplicated, block: B:89:0x0341  */
    /* JADX WARN: Code duplicated, block: B:91:0x0345  */
    /* JADX WARN: Code duplicated, block: B:93:0x034c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0363  */
    /* JADX WARN: Code duplicated, block: B:97:0x036e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0379  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [ja3] */
    /* JADX WARN: Type inference failed for: r12v12, types: [gt5, jmb, p4g, ujg, vt5] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [ja3] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [gt5, jmb, p4g, ujg, vt5] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v19, types: [jmb] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r27v1, types: [ja3] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [ja3, yb3] */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static final Object h(ujg ujgVar, hc3 hc3Var, mqb mqbVar, gt5 gt5Var, vt5 vt5Var, gt5 gt5Var2, bd1 bd1Var) throws Throwable {
        xxg xxgVar;
        hc3 hc3Var2;
        mqb mqbVar2;
        gt5 gt5Var3;
        ?? r6;
        vt5 vt5Var2;
        gt5 gt5Var4;
        byte b;
        Object objA;
        gt5 gt5Var5;
        jmb jmbVar;
        p4g p4gVarA;
        vt5 vt5Var3;
        mqb mqbVar3;
        Object objI;
        ujg ujgVar2;
        p4g p4gVar;
        gt5 gt5Var6;
        gt5 gt5Var7;
        hc3 hc3Var3;
        gt5 gt5Var8;
        Object objJ;
        hc3 hc3Var4;
        gt5 gt5Var9;
        mqb mqbVar4;
        gt5 gt5Var10;
        vt5 vt5Var4;
        gt5 gt5Var11;
        jmb jmbVar2;
        vt5 vt5Var5;
        hc3 hc3Var5;
        mqb mqbVar5;
        p4g p4gVarG;
        p4g p4gVar2;
        Object objO;
        ujg ujgVar3;
        gt5 gt5Var12;
        hc3 hc3Var6;
        gt5 gt5Var13;
        gt5 gt5Var14;
        jmb jmbVar3;
        p4g p4gVar3;
        ag8 ag8Var;
        ja3 ja3Var;
        hc3 hc3Var7;
        jmb jmbVar4;
        ja3 ja3Var2;
        p4g p4gVarA2;
        ?? r12;
        mqb mqbVar6;
        Object objI2;
        gt5 gt5Var15;
        ujg ujgVar4;
        jmb jmbVar5;
        mqb mqbVar7;
        gt5 gt5Var16;
        p4g p4gVar4;
        jmb jmbVar6;
        p4g p4gVar5;
        gt5 gt5Var17;
        ?? r13;
        ?? r14;
        ?? r15;
        ?? r16;
        ag8 ag8Var2;
        ?? r17;
        p4g p4gVar6;
        hc3 hc3Var8;
        ?? r18;
        ujg ujgVar5 = ujgVar;
        if (bd1Var instanceof xxg) {
            xxgVar = (xxg) bd1Var;
            int i = xxgVar.I;
            if ((i & Integer.MIN_VALUE) != 0) {
                xxgVar.I = i - Integer.MIN_VALUE;
            } else {
                xxgVar = new xxg(bd1Var);
            }
        } else {
            xxgVar = new xxg(bd1Var);
        }
        Object objJ2 = xxgVar.H;
        int i2 = xxgVar.I;
        lc3 lc3Var = lc3.v;
        cmb cmbVar = cmb.t;
        zf8 zf8Var = zf8.a;
        ah4 ah4Var = a;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        switch (i2) {
            case 0:
                d26.N(objJ2);
                xxgVar.v = ujgVar5;
                hc3Var2 = hc3Var;
                xxgVar.w = hc3Var2;
                mqbVar2 = mqbVar;
                xxgVar.x = mqbVar2;
                gt5Var3 = gt5Var;
                xxgVar.y = gt5Var3;
                r6 = 0;
                xxgVar.z = null;
                vt5Var2 = vt5Var;
                xxgVar.A = vt5Var2;
                gt5Var4 = gt5Var2;
                xxgVar.B = gt5Var4;
                b = 1;
                xxgVar.I = 1;
                objA = a(ujgVar5, xxgVar, 3);
                if (objA != jc3Var) {
                    gt5Var5 = null;
                    jmb jmbVar7 = (jmb) objA;
                    jmbVar7.a();
                    jmbVar = jmbVar7;
                    p4gVarA = i53.A(hc3Var2, r6, lc3Var, new vxg(mqbVar2, r6, b), b);
                    if (vt5Var2 != ah4Var) {
                        mqb mqbVar8 = mqbVar2;
                        ?? r27 = r6;
                        vt5 vt5Var6 = vt5Var2;
                        vt5Var3 = vt5Var6;
                        mqbVar3 = mqbVar8;
                        g(hc3Var2, p4gVarA, new txg(vt5Var6, mqbVar8, jmbVar, r27, (byte) 1));
                    } else {
                        vt5Var3 = vt5Var2;
                        mqbVar3 = mqbVar2;
                    }
                    if (gt5Var5 == null) {
                        xxgVar.v = ujgVar5;
                        xxgVar.w = hc3Var2;
                        xxgVar.x = mqbVar3;
                        xxgVar.y = gt5Var3;
                        xxgVar.z = gt5Var5;
                        xxgVar.A = vt5Var3;
                        xxgVar.B = gt5Var4;
                        xxgVar.C = null;
                        xxgVar.D = p4gVarA;
                        xxgVar.I = 2;
                        objJ = j(ujgVar5, cmbVar, xxgVar);
                        if (objJ != jc3Var) {
                            hc3Var4 = hc3Var2;
                            objJ2 = objJ;
                            gt5Var9 = gt5Var4;
                            mqbVar4 = mqbVar3;
                            gt5Var10 = gt5Var3;
                            vt5Var4 = vt5Var3;
                            gt5Var11 = gt5Var5;
                            ujgVar2 = ujgVar5;
                            p4gVar = p4gVarA;
                            jmbVar2 = (jmb) objJ2;
                            mqb mqbVar9 = mqbVar4;
                            vt5Var5 = vt5Var4;
                            hc3Var5 = hc3Var4;
                            gt5Var8 = gt5Var11;
                            mqbVar5 = mqbVar9;
                            if (jmbVar2 == null) {
                                p4gVarG = g(hc3Var5, p4gVar, new uxg(mqbVar5, null, (byte) 3));
                            } else {
                                jmbVar2.a();
                                p4gVarG = g(hc3Var5, p4gVar, new uxg(mqbVar5, null, (byte) 4));
                            }
                            if (jmbVar2 != null) {
                                if (gt5Var10 == null) {
                                    xxgVar.v = ujgVar2;
                                    xxgVar.w = hc3Var5;
                                    xxgVar.x = mqbVar5;
                                    xxgVar.y = gt5Var10;
                                    xxgVar.z = gt5Var8;
                                    xxgVar.A = vt5Var5;
                                    xxgVar.B = gt5Var9;
                                    xxgVar.C = null;
                                    xxgVar.D = null;
                                    xxgVar.E = jmbVar2;
                                    xxgVar.F = p4gVarG;
                                    xxgVar.I = 5;
                                    p4gVar2 = p4gVarG;
                                    objO = ujgVar2.o(ujgVar2.k().a(), new g7e(jmbVar2, null), xxgVar);
                                    if (objO != jc3Var) {
                                        ujgVar3 = ujgVar2;
                                        gt5Var12 = gt5Var8;
                                        hc3Var6 = hc3Var5;
                                        gt5Var13 = gt5Var10;
                                        gt5Var14 = gt5Var9;
                                        jmbVar3 = jmbVar2;
                                        objJ2 = objO;
                                        p4gVar3 = p4gVar2;
                                        jmbVar4 = (jmb) objJ2;
                                        if (jmbVar4 != null) {
                                            ja3Var2 = null;
                                            p4gVarA2 = i53.A(hc3Var6, null, lc3Var, new epc((byte) 12, ja3Var2, p4gVar3, mqbVar5), 1);
                                            if (vt5Var5 != ah4Var) {
                                                mqb mqbVar10 = mqbVar5;
                                                txg txgVar = new txg(vt5Var5, mqbVar10, jmbVar4, ja3Var2, (byte) 2);
                                                mqbVar6 = mqbVar10;
                                                r12 = 0;
                                                g(hc3Var6, p4gVarA2, txgVar);
                                            } else {
                                                r12 = 0;
                                                mqbVar6 = mqbVar5;
                                            }
                                            if (gt5Var12 == null) {
                                                xxgVar.v = r12;
                                                xxgVar.w = hc3Var6;
                                                xxgVar.x = mqbVar6;
                                                xxgVar.y = gt5Var13;
                                                xxgVar.z = r12;
                                                xxgVar.A = r12;
                                                xxgVar.B = gt5Var14;
                                                xxgVar.C = r12;
                                                xxgVar.D = p4gVarA2;
                                                xxgVar.E = jmbVar3;
                                                xxgVar.F = r12;
                                                xxgVar.G = r12;
                                                xxgVar.I = 6;
                                                objJ2 = j(ujgVar3, cmbVar, xxgVar);
                                                if (objJ2 != jc3Var) {
                                                    jmb jmbVar8 = jmbVar3;
                                                    p4gVar5 = p4gVarA2;
                                                    jmbVar5 = jmbVar8;
                                                    gt5Var16 = gt5Var14;
                                                    hc3Var6 = hc3Var6;
                                                    gt5Var17 = gt5Var13;
                                                    r13 = r12;
                                                    r15 = r13;
                                                    r14 = (jmb) objJ2;
                                                    if (r14 != 0) {
                                                        r14.a();
                                                        g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 5));
                                                        gt5Var17.j(new rma(r14.c));
                                                        return woiVar;
                                                    }
                                                    g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 6));
                                                    if (gt5Var16 != null) {
                                                        gt5Var16.j(new rma(jmbVar5.c));
                                                        return woiVar;
                                                    }
                                                }
                                            } else {
                                                xxgVar.v = ujgVar3;
                                                xxgVar.w = hc3Var6;
                                                xxgVar.x = mqbVar6;
                                                xxgVar.y = gt5Var13;
                                                xxgVar.z = gt5Var12;
                                                xxgVar.A = r12;
                                                xxgVar.B = gt5Var14;
                                                xxgVar.C = r12;
                                                xxgVar.D = p4gVarA2;
                                                xxgVar.E = jmbVar3;
                                                xxgVar.F = r12;
                                                xxgVar.G = r26;
                                                xxgVar.I = 7;
                                                objI2 = i(ujgVar3, cmbVar, xxgVar);
                                                if (objI2 != jc3Var) {
                                                    gt5Var15 = gt5Var13;
                                                    ujgVar4 = ujgVar3;
                                                    jmbVar5 = jmbVar3;
                                                    mqbVar7 = mqbVar6;
                                                    gt5Var16 = gt5Var14;
                                                    p4gVar4 = p4gVarA2;
                                                    jmbVar6 = jmbVar4;
                                                    objJ2 = objI2;
                                                    r16 = r12;
                                                    ag8Var2 = (ag8) objJ2;
                                                    if (e77.i(ag8Var2, zf8Var)) {
                                                        gt5Var12.j(new rma(jmbVar6.c));
                                                        xxgVar.v = r16;
                                                        xxgVar.w = hc3Var6;
                                                        xxgVar.x = mqbVar7;
                                                        xxgVar.y = r16;
                                                        xxgVar.z = r16;
                                                        xxgVar.A = r16;
                                                        xxgVar.B = r16;
                                                        xxgVar.C = r16;
                                                        xxgVar.D = p4gVar4;
                                                        xxgVar.E = r16;
                                                        xxgVar.F = r16;
                                                        xxgVar.G = r16;
                                                        xxgVar.I = 8;
                                                        if (c(ujgVar4, xxgVar) != jc3Var) {
                                                            p4gVar6 = p4gVar4;
                                                            hc3Var8 = hc3Var6;
                                                            r18 = r16;
                                                            g(hc3Var8, p4gVar6, new uxg(mqbVar7, r18, (byte) 7));
                                                            return woiVar;
                                                        }
                                                    } else {
                                                        if (ag8Var2 instanceof yf8) {
                                                            r17 = ((yf8) ag8Var2).a;
                                                        } else {
                                                            if (ag8Var2 instanceof xf8) {
                                                                qp3.c();
                                                                return null;
                                                            }
                                                            r17 = r16;
                                                        }
                                                        mqbVar6 = mqbVar7;
                                                        p4gVar5 = p4gVar4;
                                                        gt5Var17 = gt5Var15;
                                                        r15 = r16;
                                                        r14 = r17;
                                                        if (r14 != 0) {
                                                            r14.a();
                                                            g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 5));
                                                            gt5Var17.j(new rma(r14.c));
                                                            return woiVar;
                                                        }
                                                        g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 6));
                                                        if (gt5Var16 != null) {
                                                            gt5Var16.j(new rma(jmbVar5.c));
                                                            return woiVar;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (gt5Var14 != null) {
                                            gt5Var14.j(new rma(jmbVar3.c));
                                            return woiVar;
                                        }
                                    }
                                } else if (gt5Var9 != null) {
                                    gt5Var9.j(new rma(jmbVar2.c));
                                    return woiVar;
                                }
                            }
                            return woiVar;
                        }
                    } else {
                        xxgVar.v = ujgVar5;
                        xxgVar.w = hc3Var2;
                        xxgVar.x = mqbVar3;
                        xxgVar.y = gt5Var3;
                        xxgVar.z = gt5Var5;
                        xxgVar.A = vt5Var3;
                        xxgVar.B = gt5Var4;
                        xxgVar.C = jmbVar;
                        xxgVar.D = p4gVarA;
                        xxgVar.I = 3;
                        objI = i(ujgVar5, cmbVar, xxgVar);
                        if (objI != jc3Var) {
                            gt5 gt5Var18 = gt5Var5;
                            ujgVar2 = ujgVar5;
                            p4gVar = p4gVarA;
                            gt5Var6 = gt5Var3;
                            gt5Var7 = gt5Var4;
                            hc3Var3 = hc3Var2;
                            objJ2 = objI;
                            gt5Var8 = gt5Var18;
                            ag8Var = (ag8) objJ2;
                            if (!e77.i(ag8Var, zf8Var)) {
                                if (ag8Var instanceof yf8) {
                                    jmbVar2 = ((yf8) ag8Var).a;
                                } else {
                                    if (!(ag8Var instanceof xf8)) {
                                        qp3.c();
                                        return null;
                                    }
                                    jmbVar2 = null;
                                }
                                gt5Var9 = gt5Var7;
                                hc3Var5 = hc3Var3;
                                vt5Var5 = vt5Var3;
                                mqbVar5 = mqbVar3;
                                gt5Var10 = gt5Var6;
                                if (jmbVar2 == null) {
                                    p4gVarG = g(hc3Var5, p4gVar, new uxg(mqbVar5, null, (byte) 3));
                                } else {
                                    jmbVar2.a();
                                    p4gVarG = g(hc3Var5, p4gVar, new uxg(mqbVar5, null, (byte) 4));
                                }
                                if (jmbVar2 != null) {
                                    if (gt5Var10 == null) {
                                        xxgVar.v = ujgVar2;
                                        xxgVar.w = hc3Var5;
                                        xxgVar.x = mqbVar5;
                                        xxgVar.y = gt5Var10;
                                        xxgVar.z = gt5Var8;
                                        xxgVar.A = vt5Var5;
                                        xxgVar.B = gt5Var9;
                                        xxgVar.C = null;
                                        xxgVar.D = null;
                                        xxgVar.E = jmbVar2;
                                        xxgVar.F = p4gVarG;
                                        xxgVar.I = 5;
                                        p4gVar2 = p4gVarG;
                                        objO = ujgVar2.o(ujgVar2.k().a(), new g7e(jmbVar2, null), xxgVar);
                                        if (objO != jc3Var) {
                                            ujgVar3 = ujgVar2;
                                            gt5Var12 = gt5Var8;
                                            hc3Var6 = hc3Var5;
                                            gt5Var13 = gt5Var10;
                                            gt5Var14 = gt5Var9;
                                            jmbVar3 = jmbVar2;
                                            objJ2 = objO;
                                            p4gVar3 = p4gVar2;
                                            jmbVar4 = (jmb) objJ2;
                                            if (jmbVar4 != null) {
                                                ja3Var2 = null;
                                                p4gVarA2 = i53.A(hc3Var6, null, lc3Var, new epc((byte) 12, ja3Var2, p4gVar3, mqbVar5), 1);
                                                if (vt5Var5 != ah4Var) {
                                                    mqb mqbVar11 = mqbVar5;
                                                    txg txgVar2 = new txg(vt5Var5, mqbVar11, jmbVar4, ja3Var2, (byte) 2);
                                                    mqbVar6 = mqbVar11;
                                                    r12 = 0;
                                                    g(hc3Var6, p4gVarA2, txgVar2);
                                                } else {
                                                    r12 = 0;
                                                    mqbVar6 = mqbVar5;
                                                }
                                                if (gt5Var12 == null) {
                                                    xxgVar.v = r12;
                                                    xxgVar.w = hc3Var6;
                                                    xxgVar.x = mqbVar6;
                                                    xxgVar.y = gt5Var13;
                                                    xxgVar.z = r12;
                                                    xxgVar.A = r12;
                                                    xxgVar.B = gt5Var14;
                                                    xxgVar.C = r12;
                                                    xxgVar.D = p4gVarA2;
                                                    xxgVar.E = jmbVar3;
                                                    xxgVar.F = r12;
                                                    xxgVar.G = r12;
                                                    xxgVar.I = 6;
                                                    objJ2 = j(ujgVar3, cmbVar, xxgVar);
                                                    if (objJ2 != jc3Var) {
                                                        jmb jmbVar9 = jmbVar3;
                                                        p4gVar5 = p4gVarA2;
                                                        jmbVar5 = jmbVar9;
                                                        gt5Var16 = gt5Var14;
                                                        hc3Var6 = hc3Var6;
                                                        gt5Var17 = gt5Var13;
                                                        r13 = r12;
                                                        r15 = r13;
                                                        r14 = (jmb) objJ2;
                                                        if (r14 != 0) {
                                                            r14.a();
                                                            g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 5));
                                                            gt5Var17.j(new rma(r14.c));
                                                            return woiVar;
                                                        }
                                                        g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 6));
                                                        if (gt5Var16 != null) {
                                                            gt5Var16.j(new rma(jmbVar5.c));
                                                            return woiVar;
                                                        }
                                                    }
                                                } else {
                                                    xxgVar.v = ujgVar3;
                                                    xxgVar.w = hc3Var6;
                                                    xxgVar.x = mqbVar6;
                                                    xxgVar.y = gt5Var13;
                                                    xxgVar.z = gt5Var12;
                                                    xxgVar.A = r12;
                                                    xxgVar.B = gt5Var14;
                                                    xxgVar.C = r12;
                                                    xxgVar.D = p4gVarA2;
                                                    xxgVar.E = jmbVar3;
                                                    xxgVar.F = r12;
                                                    xxgVar.G = r26;
                                                    xxgVar.I = 7;
                                                    objI2 = i(ujgVar3, cmbVar, xxgVar);
                                                    if (objI2 != jc3Var) {
                                                        gt5Var15 = gt5Var13;
                                                        ujgVar4 = ujgVar3;
                                                        jmbVar5 = jmbVar3;
                                                        mqbVar7 = mqbVar6;
                                                        gt5Var16 = gt5Var14;
                                                        p4gVar4 = p4gVarA2;
                                                        jmbVar6 = jmbVar4;
                                                        objJ2 = objI2;
                                                        r16 = r12;
                                                        ag8Var2 = (ag8) objJ2;
                                                        if (e77.i(ag8Var2, zf8Var)) {
                                                            gt5Var12.j(new rma(jmbVar6.c));
                                                            xxgVar.v = r16;
                                                            xxgVar.w = hc3Var6;
                                                            xxgVar.x = mqbVar7;
                                                            xxgVar.y = r16;
                                                            xxgVar.z = r16;
                                                            xxgVar.A = r16;
                                                            xxgVar.B = r16;
                                                            xxgVar.C = r16;
                                                            xxgVar.D = p4gVar4;
                                                            xxgVar.E = r16;
                                                            xxgVar.F = r16;
                                                            xxgVar.G = r16;
                                                            xxgVar.I = 8;
                                                            if (c(ujgVar4, xxgVar) != jc3Var) {
                                                                p4gVar6 = p4gVar4;
                                                                hc3Var8 = hc3Var6;
                                                                r18 = r16;
                                                                g(hc3Var8, p4gVar6, new uxg(mqbVar7, r18, (byte) 7));
                                                                return woiVar;
                                                            }
                                                        } else {
                                                            if (ag8Var2 instanceof yf8) {
                                                                r17 = ((yf8) ag8Var2).a;
                                                            } else {
                                                                if (ag8Var2 instanceof xf8) {
                                                                    qp3.c();
                                                                    return null;
                                                                }
                                                                r17 = r16;
                                                            }
                                                            mqbVar6 = mqbVar7;
                                                            p4gVar5 = p4gVar4;
                                                            gt5Var17 = gt5Var15;
                                                            r15 = r16;
                                                            r14 = r17;
                                                            if (r14 != 0) {
                                                                r14.a();
                                                                g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 5));
                                                                gt5Var17.j(new rma(r14.c));
                                                                return woiVar;
                                                            }
                                                            g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 6));
                                                            if (gt5Var16 != null) {
                                                                gt5Var16.j(new rma(jmbVar5.c));
                                                                return woiVar;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (gt5Var14 != null) {
                                                gt5Var14.j(new rma(jmbVar3.c));
                                                return woiVar;
                                            }
                                        }
                                    } else if (gt5Var9 != null) {
                                        gt5Var9.j(new rma(jmbVar2.c));
                                        return woiVar;
                                    }
                                }
                                return woiVar;
                            }
                            gt5Var8.j(new rma(jmbVar.c));
                            ja3Var = null;
                            xxgVar.v = null;
                            xxgVar.w = hc3Var3;
                            xxgVar.x = mqbVar3;
                            xxgVar.y = null;
                            xxgVar.z = null;
                            xxgVar.A = null;
                            xxgVar.B = null;
                            xxgVar.C = null;
                            xxgVar.D = p4gVar;
                            xxgVar.E = null;
                            xxgVar.I = 4;
                            if (c(ujgVar2, xxgVar) != jc3Var) {
                                hc3Var7 = hc3Var3;
                                g(hc3Var7, p4gVar, new uxg(mqbVar3, ja3Var, (byte) 2));
                                return woiVar;
                            }
                        }
                    }
                }
                return jc3Var;
            case 1:
                gt5 gt5Var19 = xxgVar.B;
                vt5 vt5Var7 = xxgVar.A;
                gt5 gt5Var20 = xxgVar.z;
                gt5 gt5Var21 = xxgVar.y;
                mqb mqbVar12 = xxgVar.x;
                hc3 hc3Var9 = xxgVar.w;
                ujg ujgVar6 = xxgVar.v;
                d26.N(objJ2);
                vt5Var2 = vt5Var7;
                mqbVar2 = mqbVar12;
                objA = objJ2;
                gt5Var5 = gt5Var20;
                gt5Var3 = gt5Var21;
                hc3Var2 = hc3Var9;
                r6 = 0;
                gt5Var4 = gt5Var19;
                ujgVar5 = ujgVar6;
                b = 1;
                jmb jmbVar10 = (jmb) objA;
                jmbVar10.a();
                jmbVar = jmbVar10;
                p4gVarA = i53.A(hc3Var2, r6, lc3Var, new vxg(mqbVar2, r6, b), b);
                if (vt5Var2 != ah4Var) {
                    mqb mqbVar13 = mqbVar2;
                    ?? r28 = r6;
                    vt5 vt5Var8 = vt5Var2;
                    vt5Var3 = vt5Var8;
                    mqbVar3 = mqbVar13;
                    g(hc3Var2, p4gVarA, new txg(vt5Var8, mqbVar13, jmbVar, r28, (byte) 1));
                } else {
                    vt5Var3 = vt5Var2;
                    mqbVar3 = mqbVar2;
                }
                if (gt5Var5 == null) {
                    xxgVar.v = ujgVar5;
                    xxgVar.w = hc3Var2;
                    xxgVar.x = mqbVar3;
                    xxgVar.y = gt5Var3;
                    xxgVar.z = gt5Var5;
                    xxgVar.A = vt5Var3;
                    xxgVar.B = gt5Var4;
                    xxgVar.C = null;
                    xxgVar.D = p4gVarA;
                    xxgVar.I = 2;
                    objJ = j(ujgVar5, cmbVar, xxgVar);
                    if (objJ != jc3Var) {
                        hc3Var4 = hc3Var2;
                        objJ2 = objJ;
                        gt5Var9 = gt5Var4;
                        mqbVar4 = mqbVar3;
                        gt5Var10 = gt5Var3;
                        vt5Var4 = vt5Var3;
                        gt5Var11 = gt5Var5;
                        ujgVar2 = ujgVar5;
                        p4gVar = p4gVarA;
                        jmbVar2 = (jmb) objJ2;
                        mqb mqbVar14 = mqbVar4;
                        vt5Var5 = vt5Var4;
                        hc3Var5 = hc3Var4;
                        gt5Var8 = gt5Var11;
                        mqbVar5 = mqbVar14;
                        if (jmbVar2 == null) {
                            p4gVarG = g(hc3Var5, p4gVar, new uxg(mqbVar5, null, (byte) 3));
                        } else {
                            jmbVar2.a();
                            p4gVarG = g(hc3Var5, p4gVar, new uxg(mqbVar5, null, (byte) 4));
                        }
                        if (jmbVar2 != null) {
                            if (gt5Var10 == null) {
                                xxgVar.v = ujgVar2;
                                xxgVar.w = hc3Var5;
                                xxgVar.x = mqbVar5;
                                xxgVar.y = gt5Var10;
                                xxgVar.z = gt5Var8;
                                xxgVar.A = vt5Var5;
                                xxgVar.B = gt5Var9;
                                xxgVar.C = null;
                                xxgVar.D = null;
                                xxgVar.E = jmbVar2;
                                xxgVar.F = p4gVarG;
                                xxgVar.I = 5;
                                p4gVar2 = p4gVarG;
                                objO = ujgVar2.o(ujgVar2.k().a(), new g7e(jmbVar2, null), xxgVar);
                                if (objO != jc3Var) {
                                    ujgVar3 = ujgVar2;
                                    gt5Var12 = gt5Var8;
                                    hc3Var6 = hc3Var5;
                                    gt5Var13 = gt5Var10;
                                    gt5Var14 = gt5Var9;
                                    jmbVar3 = jmbVar2;
                                    objJ2 = objO;
                                    p4gVar3 = p4gVar2;
                                    jmbVar4 = (jmb) objJ2;
                                    if (jmbVar4 != null) {
                                        ja3Var2 = null;
                                        p4gVarA2 = i53.A(hc3Var6, null, lc3Var, new epc((byte) 12, ja3Var2, p4gVar3, mqbVar5), 1);
                                        if (vt5Var5 != ah4Var) {
                                            mqb mqbVar15 = mqbVar5;
                                            txg txgVar3 = new txg(vt5Var5, mqbVar15, jmbVar4, ja3Var2, (byte) 2);
                                            mqbVar6 = mqbVar15;
                                            r12 = 0;
                                            g(hc3Var6, p4gVarA2, txgVar3);
                                        } else {
                                            r12 = 0;
                                            mqbVar6 = mqbVar5;
                                        }
                                        if (gt5Var12 == null) {
                                            xxgVar.v = r12;
                                            xxgVar.w = hc3Var6;
                                            xxgVar.x = mqbVar6;
                                            xxgVar.y = gt5Var13;
                                            xxgVar.z = r12;
                                            xxgVar.A = r12;
                                            xxgVar.B = gt5Var14;
                                            xxgVar.C = r12;
                                            xxgVar.D = p4gVarA2;
                                            xxgVar.E = jmbVar3;
                                            xxgVar.F = r12;
                                            xxgVar.G = r12;
                                            xxgVar.I = 6;
                                            objJ2 = j(ujgVar3, cmbVar, xxgVar);
                                            if (objJ2 != jc3Var) {
                                                jmb jmbVar11 = jmbVar3;
                                                p4gVar5 = p4gVarA2;
                                                jmbVar5 = jmbVar11;
                                                gt5Var16 = gt5Var14;
                                                hc3Var6 = hc3Var6;
                                                gt5Var17 = gt5Var13;
                                                r13 = r12;
                                                r15 = r13;
                                                r14 = (jmb) objJ2;
                                                if (r14 != 0) {
                                                    r14.a();
                                                    g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 5));
                                                    gt5Var17.j(new rma(r14.c));
                                                    return woiVar;
                                                }
                                                g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 6));
                                                if (gt5Var16 != null) {
                                                    gt5Var16.j(new rma(jmbVar5.c));
                                                    return woiVar;
                                                }
                                            }
                                        } else {
                                            xxgVar.v = ujgVar3;
                                            xxgVar.w = hc3Var6;
                                            xxgVar.x = mqbVar6;
                                            xxgVar.y = gt5Var13;
                                            xxgVar.z = gt5Var12;
                                            xxgVar.A = r12;
                                            xxgVar.B = gt5Var14;
                                            xxgVar.C = r12;
                                            xxgVar.D = p4gVarA2;
                                            xxgVar.E = jmbVar3;
                                            xxgVar.F = r12;
                                            xxgVar.G = r26;
                                            xxgVar.I = 7;
                                            objI2 = i(ujgVar3, cmbVar, xxgVar);
                                            if (objI2 != jc3Var) {
                                                gt5Var15 = gt5Var13;
                                                ujgVar4 = ujgVar3;
                                                jmbVar5 = jmbVar3;
                                                mqbVar7 = mqbVar6;
                                                gt5Var16 = gt5Var14;
                                                p4gVar4 = p4gVarA2;
                                                jmbVar6 = jmbVar4;
                                                objJ2 = objI2;
                                                r16 = r12;
                                                ag8Var2 = (ag8) objJ2;
                                                if (e77.i(ag8Var2, zf8Var)) {
                                                    gt5Var12.j(new rma(jmbVar6.c));
                                                    xxgVar.v = r16;
                                                    xxgVar.w = hc3Var6;
                                                    xxgVar.x = mqbVar7;
                                                    xxgVar.y = r16;
                                                    xxgVar.z = r16;
                                                    xxgVar.A = r16;
                                                    xxgVar.B = r16;
                                                    xxgVar.C = r16;
                                                    xxgVar.D = p4gVar4;
                                                    xxgVar.E = r16;
                                                    xxgVar.F = r16;
                                                    xxgVar.G = r16;
                                                    xxgVar.I = 8;
                                                    if (c(ujgVar4, xxgVar) != jc3Var) {
                                                        p4gVar6 = p4gVar4;
                                                        hc3Var8 = hc3Var6;
                                                        r18 = r16;
                                                        g(hc3Var8, p4gVar6, new uxg(mqbVar7, r18, (byte) 7));
                                                        return woiVar;
                                                    }
                                                } else {
                                                    if (ag8Var2 instanceof yf8) {
                                                        r17 = ((yf8) ag8Var2).a;
                                                    } else {
                                                        if (ag8Var2 instanceof xf8) {
                                                            qp3.c();
                                                            return null;
                                                        }
                                                        r17 = r16;
                                                    }
                                                    mqbVar6 = mqbVar7;
                                                    p4gVar5 = p4gVar4;
                                                    gt5Var17 = gt5Var15;
                                                    r15 = r16;
                                                    r14 = r17;
                                                    if (r14 != 0) {
                                                        r14.a();
                                                        g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 5));
                                                        gt5Var17.j(new rma(r14.c));
                                                        return woiVar;
                                                    }
                                                    g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 6));
                                                    if (gt5Var16 != null) {
                                                        gt5Var16.j(new rma(jmbVar5.c));
                                                        return woiVar;
                                                    }
                                                }
                                            }
                                        }
                                    } else if (gt5Var14 != null) {
                                        gt5Var14.j(new rma(jmbVar3.c));
                                        return woiVar;
                                    }
                                }
                            } else if (gt5Var9 != null) {
                                gt5Var9.j(new rma(jmbVar2.c));
                                return woiVar;
                            }
                        }
                        return woiVar;
                    }
                } else {
                    xxgVar.v = ujgVar5;
                    xxgVar.w = hc3Var2;
                    xxgVar.x = mqbVar3;
                    xxgVar.y = gt5Var3;
                    xxgVar.z = gt5Var5;
                    xxgVar.A = vt5Var3;
                    xxgVar.B = gt5Var4;
                    xxgVar.C = jmbVar;
                    xxgVar.D = p4gVarA;
                    xxgVar.I = 3;
                    objI = i(ujgVar5, cmbVar, xxgVar);
                    if (objI != jc3Var) {
                        gt5 gt5Var110 = gt5Var5;
                        ujgVar2 = ujgVar5;
                        p4gVar = p4gVarA;
                        gt5Var6 = gt5Var3;
                        gt5Var7 = gt5Var4;
                        hc3Var3 = hc3Var2;
                        objJ2 = objI;
                        gt5Var8 = gt5Var110;
                        ag8Var = (ag8) objJ2;
                        if (!e77.i(ag8Var, zf8Var)) {
                            if (ag8Var instanceof yf8) {
                                jmbVar2 = ((yf8) ag8Var).a;
                            } else {
                                if (!(ag8Var instanceof xf8)) {
                                    qp3.c();
                                    return null;
                                }
                                jmbVar2 = null;
                            }
                            gt5Var9 = gt5Var7;
                            hc3Var5 = hc3Var3;
                            vt5Var5 = vt5Var3;
                            mqbVar5 = mqbVar3;
                            gt5Var10 = gt5Var6;
                            if (jmbVar2 == null) {
                                p4gVarG = g(hc3Var5, p4gVar, new uxg(mqbVar5, null, (byte) 3));
                            } else {
                                jmbVar2.a();
                                p4gVarG = g(hc3Var5, p4gVar, new uxg(mqbVar5, null, (byte) 4));
                            }
                            if (jmbVar2 != null) {
                                if (gt5Var10 == null) {
                                    xxgVar.v = ujgVar2;
                                    xxgVar.w = hc3Var5;
                                    xxgVar.x = mqbVar5;
                                    xxgVar.y = gt5Var10;
                                    xxgVar.z = gt5Var8;
                                    xxgVar.A = vt5Var5;
                                    xxgVar.B = gt5Var9;
                                    xxgVar.C = null;
                                    xxgVar.D = null;
                                    xxgVar.E = jmbVar2;
                                    xxgVar.F = p4gVarG;
                                    xxgVar.I = 5;
                                    p4gVar2 = p4gVarG;
                                    objO = ujgVar2.o(ujgVar2.k().a(), new g7e(jmbVar2, null), xxgVar);
                                    if (objO != jc3Var) {
                                        ujgVar3 = ujgVar2;
                                        gt5Var12 = gt5Var8;
                                        hc3Var6 = hc3Var5;
                                        gt5Var13 = gt5Var10;
                                        gt5Var14 = gt5Var9;
                                        jmbVar3 = jmbVar2;
                                        objJ2 = objO;
                                        p4gVar3 = p4gVar2;
                                        jmbVar4 = (jmb) objJ2;
                                        if (jmbVar4 != null) {
                                            ja3Var2 = null;
                                            p4gVarA2 = i53.A(hc3Var6, null, lc3Var, new epc((byte) 12, ja3Var2, p4gVar3, mqbVar5), 1);
                                            if (vt5Var5 != ah4Var) {
                                                mqb mqbVar16 = mqbVar5;
                                                txg txgVar4 = new txg(vt5Var5, mqbVar16, jmbVar4, ja3Var2, (byte) 2);
                                                mqbVar6 = mqbVar16;
                                                r12 = 0;
                                                g(hc3Var6, p4gVarA2, txgVar4);
                                            } else {
                                                r12 = 0;
                                                mqbVar6 = mqbVar5;
                                            }
                                            if (gt5Var12 == null) {
                                                xxgVar.v = r12;
                                                xxgVar.w = hc3Var6;
                                                xxgVar.x = mqbVar6;
                                                xxgVar.y = gt5Var13;
                                                xxgVar.z = r12;
                                                xxgVar.A = r12;
                                                xxgVar.B = gt5Var14;
                                                xxgVar.C = r12;
                                                xxgVar.D = p4gVarA2;
                                                xxgVar.E = jmbVar3;
                                                xxgVar.F = r12;
                                                xxgVar.G = r12;
                                                xxgVar.I = 6;
                                                objJ2 = j(ujgVar3, cmbVar, xxgVar);
                                                if (objJ2 != jc3Var) {
                                                    jmb jmbVar12 = jmbVar3;
                                                    p4gVar5 = p4gVarA2;
                                                    jmbVar5 = jmbVar12;
                                                    gt5Var16 = gt5Var14;
                                                    hc3Var6 = hc3Var6;
                                                    gt5Var17 = gt5Var13;
                                                    r13 = r12;
                                                    r15 = r13;
                                                    r14 = (jmb) objJ2;
                                                    if (r14 != 0) {
                                                        r14.a();
                                                        g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 5));
                                                        gt5Var17.j(new rma(r14.c));
                                                        return woiVar;
                                                    }
                                                    g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 6));
                                                    if (gt5Var16 != null) {
                                                        gt5Var16.j(new rma(jmbVar5.c));
                                                        return woiVar;
                                                    }
                                                }
                                            } else {
                                                xxgVar.v = ujgVar3;
                                                xxgVar.w = hc3Var6;
                                                xxgVar.x = mqbVar6;
                                                xxgVar.y = gt5Var13;
                                                xxgVar.z = gt5Var12;
                                                xxgVar.A = r12;
                                                xxgVar.B = gt5Var14;
                                                xxgVar.C = r12;
                                                xxgVar.D = p4gVarA2;
                                                xxgVar.E = jmbVar3;
                                                xxgVar.F = r12;
                                                xxgVar.G = r26;
                                                xxgVar.I = 7;
                                                objI2 = i(ujgVar3, cmbVar, xxgVar);
                                                if (objI2 != jc3Var) {
                                                    gt5Var15 = gt5Var13;
                                                    ujgVar4 = ujgVar3;
                                                    jmbVar5 = jmbVar3;
                                                    mqbVar7 = mqbVar6;
                                                    gt5Var16 = gt5Var14;
                                                    p4gVar4 = p4gVarA2;
                                                    jmbVar6 = jmbVar4;
                                                    objJ2 = objI2;
                                                    r16 = r12;
                                                    ag8Var2 = (ag8) objJ2;
                                                    if (e77.i(ag8Var2, zf8Var)) {
                                                        gt5Var12.j(new rma(jmbVar6.c));
                                                        xxgVar.v = r16;
                                                        xxgVar.w = hc3Var6;
                                                        xxgVar.x = mqbVar7;
                                                        xxgVar.y = r16;
                                                        xxgVar.z = r16;
                                                        xxgVar.A = r16;
                                                        xxgVar.B = r16;
                                                        xxgVar.C = r16;
                                                        xxgVar.D = p4gVar4;
                                                        xxgVar.E = r16;
                                                        xxgVar.F = r16;
                                                        xxgVar.G = r16;
                                                        xxgVar.I = 8;
                                                        if (c(ujgVar4, xxgVar) != jc3Var) {
                                                            p4gVar6 = p4gVar4;
                                                            hc3Var8 = hc3Var6;
                                                            r18 = r16;
                                                            g(hc3Var8, p4gVar6, new uxg(mqbVar7, r18, (byte) 7));
                                                            return woiVar;
                                                        }
                                                    } else {
                                                        if (ag8Var2 instanceof yf8) {
                                                            r17 = ((yf8) ag8Var2).a;
                                                        } else {
                                                            if (ag8Var2 instanceof xf8) {
                                                                qp3.c();
                                                                return null;
                                                            }
                                                            r17 = r16;
                                                        }
                                                        mqbVar6 = mqbVar7;
                                                        p4gVar5 = p4gVar4;
                                                        gt5Var17 = gt5Var15;
                                                        r15 = r16;
                                                        r14 = r17;
                                                        if (r14 != 0) {
                                                            r14.a();
                                                            g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 5));
                                                            gt5Var17.j(new rma(r14.c));
                                                            return woiVar;
                                                        }
                                                        g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 6));
                                                        if (gt5Var16 != null) {
                                                            gt5Var16.j(new rma(jmbVar5.c));
                                                            return woiVar;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (gt5Var14 != null) {
                                            gt5Var14.j(new rma(jmbVar3.c));
                                            return woiVar;
                                        }
                                    }
                                } else if (gt5Var9 != null) {
                                    gt5Var9.j(new rma(jmbVar2.c));
                                    return woiVar;
                                }
                            }
                            return woiVar;
                        }
                        gt5Var8.j(new rma(jmbVar.c));
                        ja3Var = null;
                        xxgVar.v = null;
                        xxgVar.w = hc3Var3;
                        xxgVar.x = mqbVar3;
                        xxgVar.y = null;
                        xxgVar.z = null;
                        xxgVar.A = null;
                        xxgVar.B = null;
                        xxgVar.C = null;
                        xxgVar.D = p4gVar;
                        xxgVar.E = null;
                        xxgVar.I = 4;
                        if (c(ujgVar2, xxgVar) != jc3Var) {
                            hc3Var7 = hc3Var3;
                            g(hc3Var7, p4gVar, new uxg(mqbVar3, ja3Var, (byte) 2));
                            return woiVar;
                        }
                    }
                }
                return jc3Var;
            case 2:
                p4gVar = xxgVar.D;
                gt5Var9 = xxgVar.B;
                vt5Var4 = xxgVar.A;
                gt5Var11 = xxgVar.z;
                gt5Var10 = xxgVar.y;
                mqbVar4 = xxgVar.x;
                hc3Var4 = xxgVar.w;
                ujgVar2 = xxgVar.v;
                d26.N(objJ2);
                jmbVar2 = (jmb) objJ2;
                mqb mqbVar17 = mqbVar4;
                vt5Var5 = vt5Var4;
                hc3Var5 = hc3Var4;
                gt5Var8 = gt5Var11;
                mqbVar5 = mqbVar17;
                if (jmbVar2 == null) {
                    p4gVarG = g(hc3Var5, p4gVar, new uxg(mqbVar5, null, (byte) 3));
                } else {
                    jmbVar2.a();
                    p4gVarG = g(hc3Var5, p4gVar, new uxg(mqbVar5, null, (byte) 4));
                }
                if (jmbVar2 != null) {
                    if (gt5Var10 == null) {
                        xxgVar.v = ujgVar2;
                        xxgVar.w = hc3Var5;
                        xxgVar.x = mqbVar5;
                        xxgVar.y = gt5Var10;
                        xxgVar.z = gt5Var8;
                        xxgVar.A = vt5Var5;
                        xxgVar.B = gt5Var9;
                        xxgVar.C = null;
                        xxgVar.D = null;
                        xxgVar.E = jmbVar2;
                        xxgVar.F = p4gVarG;
                        xxgVar.I = 5;
                        p4gVar2 = p4gVarG;
                        objO = ujgVar2.o(ujgVar2.k().a(), new g7e(jmbVar2, null), xxgVar);
                        if (objO != jc3Var) {
                            ujgVar3 = ujgVar2;
                            gt5Var12 = gt5Var8;
                            hc3Var6 = hc3Var5;
                            gt5Var13 = gt5Var10;
                            gt5Var14 = gt5Var9;
                            jmbVar3 = jmbVar2;
                            objJ2 = objO;
                            p4gVar3 = p4gVar2;
                            jmbVar4 = (jmb) objJ2;
                            if (jmbVar4 != null) {
                                ja3Var2 = null;
                                p4gVarA2 = i53.A(hc3Var6, null, lc3Var, new epc((byte) 12, ja3Var2, p4gVar3, mqbVar5), 1);
                                if (vt5Var5 != ah4Var) {
                                    mqb mqbVar18 = mqbVar5;
                                    txg txgVar5 = new txg(vt5Var5, mqbVar18, jmbVar4, ja3Var2, (byte) 2);
                                    mqbVar6 = mqbVar18;
                                    r12 = 0;
                                    g(hc3Var6, p4gVarA2, txgVar5);
                                } else {
                                    r12 = 0;
                                    mqbVar6 = mqbVar5;
                                }
                                if (gt5Var12 == null) {
                                    xxgVar.v = r12;
                                    xxgVar.w = hc3Var6;
                                    xxgVar.x = mqbVar6;
                                    xxgVar.y = gt5Var13;
                                    xxgVar.z = r12;
                                    xxgVar.A = r12;
                                    xxgVar.B = gt5Var14;
                                    xxgVar.C = r12;
                                    xxgVar.D = p4gVarA2;
                                    xxgVar.E = jmbVar3;
                                    xxgVar.F = r12;
                                    xxgVar.G = r12;
                                    xxgVar.I = 6;
                                    objJ2 = j(ujgVar3, cmbVar, xxgVar);
                                    if (objJ2 != jc3Var) {
                                        jmb jmbVar13 = jmbVar3;
                                        p4gVar5 = p4gVarA2;
                                        jmbVar5 = jmbVar13;
                                        gt5Var16 = gt5Var14;
                                        hc3Var6 = hc3Var6;
                                        gt5Var17 = gt5Var13;
                                        r13 = r12;
                                        r15 = r13;
                                        r14 = (jmb) objJ2;
                                        if (r14 != 0) {
                                            r14.a();
                                            g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 5));
                                            gt5Var17.j(new rma(r14.c));
                                            return woiVar;
                                        }
                                        g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 6));
                                        if (gt5Var16 != null) {
                                            gt5Var16.j(new rma(jmbVar5.c));
                                            return woiVar;
                                        }
                                    }
                                } else {
                                    xxgVar.v = ujgVar3;
                                    xxgVar.w = hc3Var6;
                                    xxgVar.x = mqbVar6;
                                    xxgVar.y = gt5Var13;
                                    xxgVar.z = gt5Var12;
                                    xxgVar.A = r12;
                                    xxgVar.B = gt5Var14;
                                    xxgVar.C = r12;
                                    xxgVar.D = p4gVarA2;
                                    xxgVar.E = jmbVar3;
                                    xxgVar.F = r12;
                                    xxgVar.G = r26;
                                    xxgVar.I = 7;
                                    objI2 = i(ujgVar3, cmbVar, xxgVar);
                                    if (objI2 != jc3Var) {
                                        gt5Var15 = gt5Var13;
                                        ujgVar4 = ujgVar3;
                                        jmbVar5 = jmbVar3;
                                        mqbVar7 = mqbVar6;
                                        gt5Var16 = gt5Var14;
                                        p4gVar4 = p4gVarA2;
                                        jmbVar6 = jmbVar4;
                                        objJ2 = objI2;
                                        r16 = r12;
                                        ag8Var2 = (ag8) objJ2;
                                        if (e77.i(ag8Var2, zf8Var)) {
                                            gt5Var12.j(new rma(jmbVar6.c));
                                            xxgVar.v = r16;
                                            xxgVar.w = hc3Var6;
                                            xxgVar.x = mqbVar7;
                                            xxgVar.y = r16;
                                            xxgVar.z = r16;
                                            xxgVar.A = r16;
                                            xxgVar.B = r16;
                                            xxgVar.C = r16;
                                            xxgVar.D = p4gVar4;
                                            xxgVar.E = r16;
                                            xxgVar.F = r16;
                                            xxgVar.G = r16;
                                            xxgVar.I = 8;
                                            if (c(ujgVar4, xxgVar) != jc3Var) {
                                                p4gVar6 = p4gVar4;
                                                hc3Var8 = hc3Var6;
                                                r18 = r16;
                                                g(hc3Var8, p4gVar6, new uxg(mqbVar7, r18, (byte) 7));
                                                return woiVar;
                                            }
                                        } else {
                                            if (ag8Var2 instanceof yf8) {
                                                r17 = ((yf8) ag8Var2).a;
                                            } else {
                                                if (ag8Var2 instanceof xf8) {
                                                    qp3.c();
                                                    return null;
                                                }
                                                r17 = r16;
                                            }
                                            mqbVar6 = mqbVar7;
                                            p4gVar5 = p4gVar4;
                                            gt5Var17 = gt5Var15;
                                            r15 = r16;
                                            r14 = r17;
                                            if (r14 != 0) {
                                                r14.a();
                                                g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 5));
                                                gt5Var17.j(new rma(r14.c));
                                                return woiVar;
                                            }
                                            g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 6));
                                            if (gt5Var16 != null) {
                                                gt5Var16.j(new rma(jmbVar5.c));
                                                return woiVar;
                                            }
                                        }
                                    }
                                }
                            } else if (gt5Var14 != null) {
                                gt5Var14.j(new rma(jmbVar3.c));
                                return woiVar;
                            }
                        }
                        return jc3Var;
                    }
                    if (gt5Var9 != null) {
                        gt5Var9.j(new rma(jmbVar2.c));
                        return woiVar;
                    }
                }
                return woiVar;
            case 3:
                p4gVar = xxgVar.D;
                jmbVar = xxgVar.C;
                gt5Var7 = xxgVar.B;
                vt5Var3 = xxgVar.A;
                gt5Var8 = xxgVar.z;
                gt5Var6 = xxgVar.y;
                mqbVar3 = xxgVar.x;
                hc3Var3 = xxgVar.w;
                ujgVar2 = xxgVar.v;
                d26.N(objJ2);
                ag8Var = (ag8) objJ2;
                if (!e77.i(ag8Var, zf8Var)) {
                    if (ag8Var instanceof yf8) {
                        jmbVar2 = ((yf8) ag8Var).a;
                    } else {
                        if (!(ag8Var instanceof xf8)) {
                            qp3.c();
                            return null;
                        }
                        jmbVar2 = null;
                    }
                    gt5Var9 = gt5Var7;
                    hc3Var5 = hc3Var3;
                    vt5Var5 = vt5Var3;
                    mqbVar5 = mqbVar3;
                    gt5Var10 = gt5Var6;
                    if (jmbVar2 == null) {
                        p4gVarG = g(hc3Var5, p4gVar, new uxg(mqbVar5, null, (byte) 3));
                    } else {
                        jmbVar2.a();
                        p4gVarG = g(hc3Var5, p4gVar, new uxg(mqbVar5, null, (byte) 4));
                    }
                    if (jmbVar2 != null) {
                        if (gt5Var10 == null) {
                            xxgVar.v = ujgVar2;
                            xxgVar.w = hc3Var5;
                            xxgVar.x = mqbVar5;
                            xxgVar.y = gt5Var10;
                            xxgVar.z = gt5Var8;
                            xxgVar.A = vt5Var5;
                            xxgVar.B = gt5Var9;
                            xxgVar.C = null;
                            xxgVar.D = null;
                            xxgVar.E = jmbVar2;
                            xxgVar.F = p4gVarG;
                            xxgVar.I = 5;
                            p4gVar2 = p4gVarG;
                            objO = ujgVar2.o(ujgVar2.k().a(), new g7e(jmbVar2, null), xxgVar);
                            if (objO != jc3Var) {
                                ujgVar3 = ujgVar2;
                                gt5Var12 = gt5Var8;
                                hc3Var6 = hc3Var5;
                                gt5Var13 = gt5Var10;
                                gt5Var14 = gt5Var9;
                                jmbVar3 = jmbVar2;
                                objJ2 = objO;
                                p4gVar3 = p4gVar2;
                                jmbVar4 = (jmb) objJ2;
                                if (jmbVar4 != null) {
                                    ja3Var2 = null;
                                    p4gVarA2 = i53.A(hc3Var6, null, lc3Var, new epc((byte) 12, ja3Var2, p4gVar3, mqbVar5), 1);
                                    if (vt5Var5 != ah4Var) {
                                        mqb mqbVar19 = mqbVar5;
                                        txg txgVar6 = new txg(vt5Var5, mqbVar19, jmbVar4, ja3Var2, (byte) 2);
                                        mqbVar6 = mqbVar19;
                                        r12 = 0;
                                        g(hc3Var6, p4gVarA2, txgVar6);
                                    } else {
                                        r12 = 0;
                                        mqbVar6 = mqbVar5;
                                    }
                                    if (gt5Var12 == null) {
                                        xxgVar.v = r12;
                                        xxgVar.w = hc3Var6;
                                        xxgVar.x = mqbVar6;
                                        xxgVar.y = gt5Var13;
                                        xxgVar.z = r12;
                                        xxgVar.A = r12;
                                        xxgVar.B = gt5Var14;
                                        xxgVar.C = r12;
                                        xxgVar.D = p4gVarA2;
                                        xxgVar.E = jmbVar3;
                                        xxgVar.F = r12;
                                        xxgVar.G = r12;
                                        xxgVar.I = 6;
                                        objJ2 = j(ujgVar3, cmbVar, xxgVar);
                                        if (objJ2 != jc3Var) {
                                            jmb jmbVar14 = jmbVar3;
                                            p4gVar5 = p4gVarA2;
                                            jmbVar5 = jmbVar14;
                                            gt5Var16 = gt5Var14;
                                            hc3Var6 = hc3Var6;
                                            gt5Var17 = gt5Var13;
                                            r13 = r12;
                                            r15 = r13;
                                            r14 = (jmb) objJ2;
                                            if (r14 != 0) {
                                                r14.a();
                                                g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 5));
                                                gt5Var17.j(new rma(r14.c));
                                                return woiVar;
                                            }
                                            g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 6));
                                            if (gt5Var16 != null) {
                                                gt5Var16.j(new rma(jmbVar5.c));
                                                return woiVar;
                                            }
                                        }
                                    } else {
                                        xxgVar.v = ujgVar3;
                                        xxgVar.w = hc3Var6;
                                        xxgVar.x = mqbVar6;
                                        xxgVar.y = gt5Var13;
                                        xxgVar.z = gt5Var12;
                                        xxgVar.A = r12;
                                        xxgVar.B = gt5Var14;
                                        xxgVar.C = r12;
                                        xxgVar.D = p4gVarA2;
                                        xxgVar.E = jmbVar3;
                                        xxgVar.F = r12;
                                        xxgVar.G = r26;
                                        xxgVar.I = 7;
                                        objI2 = i(ujgVar3, cmbVar, xxgVar);
                                        if (objI2 != jc3Var) {
                                            gt5Var15 = gt5Var13;
                                            ujgVar4 = ujgVar3;
                                            jmbVar5 = jmbVar3;
                                            mqbVar7 = mqbVar6;
                                            gt5Var16 = gt5Var14;
                                            p4gVar4 = p4gVarA2;
                                            jmbVar6 = jmbVar4;
                                            objJ2 = objI2;
                                            r16 = r12;
                                            ag8Var2 = (ag8) objJ2;
                                            if (e77.i(ag8Var2, zf8Var)) {
                                                gt5Var12.j(new rma(jmbVar6.c));
                                                xxgVar.v = r16;
                                                xxgVar.w = hc3Var6;
                                                xxgVar.x = mqbVar7;
                                                xxgVar.y = r16;
                                                xxgVar.z = r16;
                                                xxgVar.A = r16;
                                                xxgVar.B = r16;
                                                xxgVar.C = r16;
                                                xxgVar.D = p4gVar4;
                                                xxgVar.E = r16;
                                                xxgVar.F = r16;
                                                xxgVar.G = r16;
                                                xxgVar.I = 8;
                                                if (c(ujgVar4, xxgVar) != jc3Var) {
                                                    p4gVar6 = p4gVar4;
                                                    hc3Var8 = hc3Var6;
                                                    r18 = r16;
                                                    g(hc3Var8, p4gVar6, new uxg(mqbVar7, r18, (byte) 7));
                                                    return woiVar;
                                                }
                                            } else {
                                                if (ag8Var2 instanceof yf8) {
                                                    r17 = ((yf8) ag8Var2).a;
                                                } else {
                                                    if (ag8Var2 instanceof xf8) {
                                                        qp3.c();
                                                        return null;
                                                    }
                                                    r17 = r16;
                                                }
                                                mqbVar6 = mqbVar7;
                                                p4gVar5 = p4gVar4;
                                                gt5Var17 = gt5Var15;
                                                r15 = r16;
                                                r14 = r17;
                                                if (r14 != 0) {
                                                    r14.a();
                                                    g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 5));
                                                    gt5Var17.j(new rma(r14.c));
                                                    return woiVar;
                                                }
                                                g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 6));
                                                if (gt5Var16 != null) {
                                                    gt5Var16.j(new rma(jmbVar5.c));
                                                    return woiVar;
                                                }
                                            }
                                        }
                                    }
                                } else if (gt5Var14 != null) {
                                    gt5Var14.j(new rma(jmbVar3.c));
                                    return woiVar;
                                }
                            }
                        } else if (gt5Var9 != null) {
                            gt5Var9.j(new rma(jmbVar2.c));
                            return woiVar;
                        }
                    }
                    return woiVar;
                }
                gt5Var8.j(new rma(jmbVar.c));
                ja3Var = null;
                xxgVar.v = null;
                xxgVar.w = hc3Var3;
                xxgVar.x = mqbVar3;
                xxgVar.y = null;
                xxgVar.z = null;
                xxgVar.A = null;
                xxgVar.B = null;
                xxgVar.C = null;
                xxgVar.D = p4gVar;
                xxgVar.E = null;
                xxgVar.I = 4;
                if (c(ujgVar2, xxgVar) != jc3Var) {
                    hc3Var7 = hc3Var3;
                    g(hc3Var7, p4gVar, new uxg(mqbVar3, ja3Var, (byte) 2));
                    return woiVar;
                }
                return jc3Var;
            case 4:
                p4gVar = xxgVar.D;
                mqb mqbVar20 = xxgVar.x;
                hc3Var7 = xxgVar.w;
                d26.N(objJ2);
                mqbVar3 = mqbVar20;
                ja3Var = null;
                g(hc3Var7, p4gVar, new uxg(mqbVar3, ja3Var, (byte) 2));
                return woiVar;
            case 5:
                p4gVar3 = xxgVar.F;
                jmbVar3 = xxgVar.E;
                gt5Var14 = xxgVar.B;
                vt5Var5 = xxgVar.A;
                gt5Var12 = xxgVar.z;
                gt5Var13 = xxgVar.y;
                mqbVar5 = xxgVar.x;
                hc3Var6 = xxgVar.w;
                ujgVar3 = xxgVar.v;
                d26.N(objJ2);
                cmbVar = cmbVar;
                zf8Var = zf8Var;
                jmbVar4 = (jmb) objJ2;
                if (jmbVar4 != null) {
                    ja3Var2 = null;
                    p4gVarA2 = i53.A(hc3Var6, null, lc3Var, new epc((byte) 12, ja3Var2, p4gVar3, mqbVar5), 1);
                    if (vt5Var5 != ah4Var) {
                        mqb mqbVar110 = mqbVar5;
                        txg txgVar7 = new txg(vt5Var5, mqbVar110, jmbVar4, ja3Var2, (byte) 2);
                        mqbVar6 = mqbVar110;
                        r12 = 0;
                        g(hc3Var6, p4gVarA2, txgVar7);
                    } else {
                        r12 = 0;
                        mqbVar6 = mqbVar5;
                    }
                    if (gt5Var12 == null) {
                        xxgVar.v = r12;
                        xxgVar.w = hc3Var6;
                        xxgVar.x = mqbVar6;
                        xxgVar.y = gt5Var13;
                        xxgVar.z = r12;
                        xxgVar.A = r12;
                        xxgVar.B = gt5Var14;
                        xxgVar.C = r12;
                        xxgVar.D = p4gVarA2;
                        xxgVar.E = jmbVar3;
                        xxgVar.F = r12;
                        xxgVar.G = r12;
                        xxgVar.I = 6;
                        objJ2 = j(ujgVar3, cmbVar, xxgVar);
                        if (objJ2 != jc3Var) {
                            jmb jmbVar15 = jmbVar3;
                            p4gVar5 = p4gVarA2;
                            jmbVar5 = jmbVar15;
                            gt5Var16 = gt5Var14;
                            hc3Var6 = hc3Var6;
                            gt5Var17 = gt5Var13;
                            r13 = r12;
                            r15 = r13;
                            r14 = (jmb) objJ2;
                            if (r14 != 0) {
                                r14.a();
                                g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 5));
                                gt5Var17.j(new rma(r14.c));
                                return woiVar;
                            }
                            g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 6));
                            if (gt5Var16 != null) {
                                gt5Var16.j(new rma(jmbVar5.c));
                                return woiVar;
                            }
                        }
                    } else {
                        xxgVar.v = ujgVar3;
                        xxgVar.w = hc3Var6;
                        xxgVar.x = mqbVar6;
                        xxgVar.y = gt5Var13;
                        xxgVar.z = gt5Var12;
                        xxgVar.A = r12;
                        xxgVar.B = gt5Var14;
                        xxgVar.C = r12;
                        xxgVar.D = p4gVarA2;
                        xxgVar.E = jmbVar3;
                        xxgVar.F = r12;
                        xxgVar.G = r26;
                        xxgVar.I = 7;
                        objI2 = i(ujgVar3, cmbVar, xxgVar);
                        if (objI2 != jc3Var) {
                            gt5Var15 = gt5Var13;
                            ujgVar4 = ujgVar3;
                            jmbVar5 = jmbVar3;
                            mqbVar7 = mqbVar6;
                            gt5Var16 = gt5Var14;
                            p4gVar4 = p4gVarA2;
                            jmbVar6 = jmbVar4;
                            objJ2 = objI2;
                            r16 = r12;
                            ag8Var2 = (ag8) objJ2;
                            if (e77.i(ag8Var2, zf8Var)) {
                                gt5Var12.j(new rma(jmbVar6.c));
                                xxgVar.v = r16;
                                xxgVar.w = hc3Var6;
                                xxgVar.x = mqbVar7;
                                xxgVar.y = r16;
                                xxgVar.z = r16;
                                xxgVar.A = r16;
                                xxgVar.B = r16;
                                xxgVar.C = r16;
                                xxgVar.D = p4gVar4;
                                xxgVar.E = r16;
                                xxgVar.F = r16;
                                xxgVar.G = r16;
                                xxgVar.I = 8;
                                if (c(ujgVar4, xxgVar) != jc3Var) {
                                    p4gVar6 = p4gVar4;
                                    hc3Var8 = hc3Var6;
                                    r18 = r16;
                                    g(hc3Var8, p4gVar6, new uxg(mqbVar7, r18, (byte) 7));
                                    return woiVar;
                                }
                            } else {
                                if (ag8Var2 instanceof yf8) {
                                    r17 = ((yf8) ag8Var2).a;
                                } else {
                                    if (ag8Var2 instanceof xf8) {
                                        qp3.c();
                                        return null;
                                    }
                                    r17 = r16;
                                }
                                mqbVar6 = mqbVar7;
                                p4gVar5 = p4gVar4;
                                gt5Var17 = gt5Var15;
                                r15 = r16;
                                r14 = r17;
                                if (r14 != 0) {
                                    r14.a();
                                    g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 5));
                                    gt5Var17.j(new rma(r14.c));
                                    return woiVar;
                                }
                                g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 6));
                                if (gt5Var16 != null) {
                                    gt5Var16.j(new rma(jmbVar5.c));
                                    return woiVar;
                                }
                            }
                        }
                    }
                    return jc3Var;
                }
                if (gt5Var14 != null) {
                    gt5Var14.j(new rma(jmbVar3.c));
                    return woiVar;
                }
                return woiVar;
            case 6:
                jmbVar5 = xxgVar.E;
                p4gVar5 = xxgVar.D;
                gt5Var16 = xxgVar.B;
                gt5Var17 = xxgVar.y;
                mqbVar6 = xxgVar.x;
                hc3Var6 = xxgVar.w;
                d26.N(objJ2);
                r13 = 0;
                r15 = r13;
                r14 = (jmb) objJ2;
                if (r14 != 0) {
                    r14.a();
                    g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 5));
                    gt5Var17.j(new rma(r14.c));
                    return woiVar;
                }
                g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 6));
                if (gt5Var16 != null) {
                    gt5Var16.j(new rma(jmbVar5.c));
                    return woiVar;
                }
                return woiVar;
            case 7:
                jmbVar6 = xxgVar.G;
                jmb jmbVar16 = xxgVar.E;
                p4gVar4 = xxgVar.D;
                gt5Var16 = xxgVar.B;
                gt5 gt5Var22 = xxgVar.z;
                gt5Var15 = xxgVar.y;
                mqb mqbVar21 = xxgVar.x;
                hc3 hc3Var10 = xxgVar.w;
                ujgVar4 = xxgVar.v;
                d26.N(objJ2);
                jmbVar5 = jmbVar16;
                mqbVar7 = mqbVar21;
                zf8Var = zf8Var;
                gt5Var12 = gt5Var22;
                hc3Var6 = hc3Var10;
                r16 = 0;
                ag8Var2 = (ag8) objJ2;
                if (e77.i(ag8Var2, zf8Var)) {
                    gt5Var12.j(new rma(jmbVar6.c));
                    xxgVar.v = r16;
                    xxgVar.w = hc3Var6;
                    xxgVar.x = mqbVar7;
                    xxgVar.y = r16;
                    xxgVar.z = r16;
                    xxgVar.A = r16;
                    xxgVar.B = r16;
                    xxgVar.C = r16;
                    xxgVar.D = p4gVar4;
                    xxgVar.E = r16;
                    xxgVar.F = r16;
                    xxgVar.G = r16;
                    xxgVar.I = 8;
                    if (c(ujgVar4, xxgVar) != jc3Var) {
                        p4gVar6 = p4gVar4;
                        hc3Var8 = hc3Var6;
                        r18 = r16;
                        g(hc3Var8, p4gVar6, new uxg(mqbVar7, r18, (byte) 7));
                        return woiVar;
                    }
                    return jc3Var;
                }
                if (ag8Var2 instanceof yf8) {
                    r17 = ((yf8) ag8Var2).a;
                } else {
                    if (ag8Var2 instanceof xf8) {
                        qp3.c();
                        return null;
                    }
                    r17 = r16;
                }
                mqbVar6 = mqbVar7;
                p4gVar5 = p4gVar4;
                gt5Var17 = gt5Var15;
                r15 = r16;
                r14 = r17;
                if (r14 != 0) {
                    r14.a();
                    g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 5));
                    gt5Var17.j(new rma(r14.c));
                    return woiVar;
                }
                g(hc3Var6, p4gVar5, new uxg(mqbVar6, r15, (byte) 6));
                if (gt5Var16 != null) {
                    gt5Var16.j(new rma(jmbVar5.c));
                    return woiVar;
                }
                return woiVar;
            case 8:
                p4gVar6 = xxgVar.D;
                mqbVar7 = xxgVar.x;
                hc3Var8 = xxgVar.w;
                d26.N(objJ2);
                r18 = 0;
                g(hc3Var8, p4gVar6, new uxg(mqbVar7, r18, (byte) 7));
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object i(ujg ujgVar, cmb cmbVar, la3 la3Var) throws Throwable {
        yxg yxgVar;
        o1d o1dVar;
        if (la3Var instanceof yxg) {
            yxgVar = (yxg) la3Var;
            int i = yxgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                yxgVar.x = i - Integer.MIN_VALUE;
            } else {
                yxgVar = new yxg(la3Var);
            }
        } else {
            yxgVar = new yxg(la3Var);
        }
        Object obj = yxgVar.w;
        int i2 = yxgVar.x;
        ja3 ja3Var = null;
        try {
            if (i2 == 0) {
                d26.N(obj);
                o1d o1dVar2 = new o1d();
                o1dVar2.q = xf8.a;
                long jC = ujgVar.k().c();
                ut5 xm1Var = new xm1((byte) 3, ja3Var, cmbVar, o1dVar2);
                yxgVar.v = o1dVar2;
                yxgVar.x = 1;
                Object objM = ujgVar.m(jC, xm1Var, yxgVar);
                Object obj2 = jc3.q;
                if (objM == obj2) {
                    return obj2;
                }
                o1dVar = o1dVar2;
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                o1dVar = yxgVar.v;
                d26.N(obj);
            }
            return o1dVar.q;
        } catch (dmb unused) {
            return zf8.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb A[LOOP:1: B:22:0x006d->B:42:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00ab -> B:13:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object j(defpackage.ujg r17, defpackage.cmb r18, defpackage.bd1 r19) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ayg.j(ujg, cmb, bd1):java.lang.Object");
    }
}
