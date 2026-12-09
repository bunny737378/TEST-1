package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fye extends ojg implements ut5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ bze B;
    public final /* synthetic */ byte w;
    public cte x;
    public boolean y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fye(bze bzeVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.B = bzeVar;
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
        }
        return ((fye) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        bze bzeVar = this.B;
        switch (b) {
            case 0:
                fye fyeVar = new fye(bzeVar, ja3Var, (byte) 0);
                fyeVar.A = obj;
                return fyeVar;
            default:
                fye fyeVar2 = new fye(bzeVar, ja3Var, (byte) 1);
                fyeVar2.A = obj;
                return fyeVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03d8 A[Catch: Exception -> 0x05a0, TryCatch #9 {Exception -> 0x05a0, blocks: (B:83:0x0279, B:87:0x028b, B:97:0x03bf, B:98:0x03c1, B:100:0x03d8, B:103:0x03ea, B:105:0x04e5, B:88:0x0292, B:95:0x03a7, B:93:0x039d), top: B:151:0x026e }] */
    /* JADX WARN: Code duplicated, block: B:109:0x050d A[Catch: Exception -> 0x0591, TryCatch #8 {Exception -> 0x0591, blocks: (B:107:0x04f1, B:109:0x050d, B:111:0x0517), top: B:149:0x04f1 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0515  */
    /* JADX WARN: Code duplicated, block: B:115:0x0535  */
    /* JADX WARN: Code duplicated, block: B:118:0x0548 A[Catch: Exception -> 0x058f, TRY_LEAVE, TryCatch #1 {Exception -> 0x058f, blocks: (B:116:0x0537, B:118:0x0548, B:113:0x052f), top: B:135:0x052f }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0595 A[LOOP:2: B:98:0x03c1->B:124:0x0595, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:152:0x01a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x01d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x04e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x009d A[Catch: Exception -> 0x022a, TryCatch #3 {Exception -> 0x022a, blocks: (B:30:0x008d, B:32:0x009d, B:33:0x00a9), top: B:139:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:45:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:50:0x0201  */
    /* JADX WARN: Code duplicated, block: B:61:0x0224 A[LOOP:0: B:29:0x0086->B:61:0x0224, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x0251 A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [bze] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [cte] */
    /* JADX WARN: Type inference failed for: r1v24, types: [cte] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r4v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v20 */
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
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        n5g n5gVar;
        woi woiVar;
        Object value;
        Object objH0;
        boolean zBooleanValue;
        Object objJ;
        cte cteVar;
        Object value2;
        nxe nxeVar;
        cte cteVarA;
        k3b k3bVar;
        ff9 ff9Var;
        String str;
        Integer num;
        n5g n5gVar2;
        Integer numW;
        String strP;
        Integer numX;
        String str2;
        Boolean boolValueOf;
        ore oreVar;
        String str3;
        hc3 hc3Var;
        byte b;
        cte cteVar2;
        ja3 ja3Var;
        byte b2;
        ?? r1;
        Object objK;
        ?? r2;
        Object objH1;
        boolean zBooleanValue2;
        Object objJ2;
        cte cteVar3;
        n5g n5gVar3;
        Object value3;
        nxe nxeVar2;
        cte cteVarA2;
        k3b k3bVar2;
        byte b3;
        ff9 ff9Var2;
        String str4;
        Integer num2;
        Integer numW2;
        String strP2;
        Integer numX2;
        String str5;
        Boolean boolValueOf2;
        ore oreVar2;
        String str6;
        cte cteVar4;
        fye fyeVar = this;
        byte b4 = fyeVar.w;
        jc3 jc3Var = jc3.q;
        ?? r11 = fyeVar.B;
        woi woiVar2 = woi.a;
        boolean z = true;
        z = true;
        z = true;
        byte b5 = 4;
        ?? r4 = 0;
        cte cteVar5 = null;
        switch (b4) {
            case 0:
                sv2 sv2Var = r11.U;
                n5g n5gVar4 = r11.W;
                hc3 hc3Var2 = (hc3) fyeVar.A;
                byte b6 = fyeVar.z;
                try {
                    if (b6 != 0) {
                        if (b6 == 1) {
                            d26.N(obj);
                            objH0 = obj;
                        } else if (b6 == 2) {
                            zBooleanValue = fyeVar.y;
                            d26.N(obj);
                            objJ = obj;
                            cteVar = (cte) objJ;
                            while (true) {
                                value2 = n5gVar4.getValue();
                                nxeVar = (nxe) value2;
                                cteVarA = r11.A(bze.z(cteVar, nxeVar.d), nxeVar.d);
                                k3bVar = r11.V;
                                if (k3bVar != null) {
                                    cteVarA = pbi.c(cteVarA, (cnh) k3bVar.q, (String) k3bVar.t);
                                }
                                if (n5gVar4.i(value2, nxe.a(nxeVar, false, false, null, cteVarA, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -11, -1, -1, 67108863))) {
                                    r11.P = z;
                                    sv2Var.g0(woiVar2);
                                    ff9Var = r11.g;
                                    str = r11.F;
                                    num = cteVar.u;
                                    n5gVar2 = n5gVar4;
                                    try {
                                        numW = h7e.W(cteVar);
                                        strP = h7e.P(cteVar);
                                        numX = h7e.X(cteVar);
                                        str2 = cteVar.l;
                                        boolValueOf = Boolean.valueOf(cteVar.q);
                                        oreVar = cteVar.D;
                                        if (oreVar != null) {
                                            str3 = oreVar.c;
                                        } else {
                                            str3 = null;
                                        }
                                        fyeVar.A = hc3Var2;
                                        fyeVar.x = cteVar;
                                        fyeVar.y = zBooleanValue;
                                        fyeVar.z = (byte) 3;
                                        hc3Var = hc3Var2;
                                        n5gVar = n5gVar2;
                                        woiVar = woiVar2;
                                        b = 4;
                                        try {
                                            if (ff9Var.m(str, num, numW, strP, numX, str2, boolValueOf, str3, fyeVar) != jc3Var) {
                                                return jc3Var;
                                            }
                                            cteVar2 = cteVar;
                                        } catch (Exception e) {
                                            e = e;
                                            do {
                                                value = n5gVar.getValue();
                                            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, gk7.L(e), null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -7, -129, -1, 67108863)));
                                            woi woiVar3 = woiVar;
                                            sv2Var.g0(woiVar3);
                                            return woiVar3;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        n5gVar = n5gVar2;
                                        woiVar = woiVar2;
                                        do {
                                            value = n5gVar.getValue();
                                        } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, gk7.L(e), null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -7, -129, -1, 67108863)));
                                        woi woiVar4 = woiVar;
                                        sv2Var.g0(woiVar4);
                                        return woiVar4;
                                    }
                                } else {
                                    z = z ? 1 : 0;
                                    n5gVar4 = n5gVar4;
                                    hc3Var2 = hc3Var2;
                                    fyeVar = this;
                                }
                            }
                        } else {
                            if (b6 != 3) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            cteVar2 = fyeVar.x;
                            d26.N(obj);
                            n5gVar = n5gVar4;
                            hc3Var = hc3Var2;
                            woiVar = woiVar2;
                            b = 4;
                        }
                        ja3Var = null;
                        i53.A(hc3Var, null, null, new uxe(r11, cteVar2, ja3Var, (byte) 1), 3);
                        if (!r11.c.c) {
                            i53.A(hc3Var, null, null, new yxe(r11, cteVar2, ja3Var, b), 3);
                            i53.A(hc3Var, null, null, new yxe(r11, cteVar2, ja3Var, (byte) 5), 3);
                            i53.A(hc3Var, null, null, new pxe(r11, ja3Var, (byte) 14), 3);
                            i53.A(hc3Var, null, null, new pxe(r11, ja3Var, (byte) 15), 3);
                            i53.A(hc3Var, null, null, new yxe(r11, cteVar2, ja3Var, (byte) 6), 3);
                            i53.A(hc3Var, null, null, new pxe(r11, ja3Var, (byte) 16), 3);
                            i53.A(hc3Var, null, null, new pxe(r11, ja3Var, (byte) 13), 3);
                            break;
                        }
                        return woiVar;
                    }
                    d26.N(obj);
                    while (true) {
                        Object value4 = n5gVar4.getValue();
                        if (n5gVar4.i(value4, nxe.a((nxe) value4, false, true, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -7, -1, -1, 67108863))) {
                            fyeVar.A = hc3Var2;
                            fyeVar.z = z ? (byte) 1 : (byte) 0;
                            objH0 = r11.h0(fyeVar);
                            if (objH0 == jc3Var) {
                                return jc3Var;
                            }
                        } else {
                            z = z ? 1 : 0 ? 1 : 0;
                            n5gVar4 = n5gVar4;
                            hc3Var2 = hc3Var2;
                            fyeVar = this;
                        }
                    }
                    zBooleanValue = ((Boolean) objH0).booleanValue();
                    w73 w73VarE = r11.e();
                    String str7 = r11.F;
                    fyeVar.A = hc3Var2;
                    fyeVar.y = zBooleanValue;
                    fyeVar.z = (byte) 2;
                    objJ = w73.j(w73VarE, str7, zBooleanValue, fyeVar, 4);
                    if (objJ == jc3Var) {
                        return jc3Var;
                    }
                    cteVar = (cte) objJ;
                    while (true) {
                        value2 = n5gVar4.getValue();
                        nxeVar = (nxe) value2;
                        cteVarA = r11.A(bze.z(cteVar, nxeVar.d), nxeVar.d);
                        k3bVar = r11.V;
                        if (k3bVar != null) {
                            cteVarA = pbi.c(cteVarA, (cnh) k3bVar.q, (String) k3bVar.t);
                        }
                        if (n5gVar4.i(value2, nxe.a(nxeVar, false, false, null, cteVarA, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -11, -1, -1, 67108863))) {
                            r11.P = z;
                            sv2Var.g0(woiVar2);
                            ff9Var = r11.g;
                            str = r11.F;
                            num = cteVar.u;
                            n5gVar2 = n5gVar4;
                            numW = h7e.W(cteVar);
                            strP = h7e.P(cteVar);
                            numX = h7e.X(cteVar);
                            str2 = cteVar.l;
                            boolValueOf = Boolean.valueOf(cteVar.q);
                            oreVar = cteVar.D;
                            if (oreVar != null) {
                                str3 = oreVar.c;
                            } else {
                                str3 = null;
                            }
                            fyeVar.A = hc3Var2;
                            fyeVar.x = cteVar;
                            fyeVar.y = zBooleanValue;
                            fyeVar.z = (byte) 3;
                            hc3Var = hc3Var2;
                            n5gVar = n5gVar2;
                            woiVar = woiVar2;
                            b = 4;
                            if (ff9Var.m(str, num, numW, strP, numX, str2, boolValueOf, str3, fyeVar) != jc3Var) {
                                return jc3Var;
                            }
                            cteVar2 = cteVar;
                            ja3Var = null;
                            i53.A(hc3Var, null, null, new uxe(r11, cteVar2, ja3Var, (byte) 1), 3);
                            if (!r11.c.c) {
                                i53.A(hc3Var, null, null, new yxe(r11, cteVar2, ja3Var, b), 3);
                                i53.A(hc3Var, null, null, new yxe(r11, cteVar2, ja3Var, (byte) 5), 3);
                                i53.A(hc3Var, null, null, new pxe(r11, ja3Var, (byte) 14), 3);
                                i53.A(hc3Var, null, null, new pxe(r11, ja3Var, (byte) 15), 3);
                                i53.A(hc3Var, null, null, new yxe(r11, cteVar2, ja3Var, (byte) 6), 3);
                                i53.A(hc3Var, null, null, new pxe(r11, ja3Var, (byte) 16), 3);
                                i53.A(hc3Var, null, null, new pxe(r11, ja3Var, (byte) 13), 3);
                                break;
                            }
                            return woiVar;
                        }
                        z = z ? 1 : 0;
                        n5gVar4 = n5gVar4;
                        hc3Var2 = hc3Var2;
                        fyeVar = this;
                    }
                } catch (Exception e3) {
                    e = e3;
                    n5gVar = n5gVar4;
                }
                break;
            default:
                sv2 sv2Var2 = r11.U;
                hc3 hc3Var3 = (hc3) fyeVar.A;
                byte b7 = fyeVar.z;
                try {
                    try {
                        if (b7 != 0) {
                            if (b7 == 1) {
                                d26.N(obj);
                                objH1 = obj;
                            } else if (b7 == 2) {
                                zBooleanValue2 = fyeVar.y;
                                d26.N(obj);
                                objJ2 = obj;
                                cteVar3 = (cte) objJ2;
                                n5gVar3 = r11.W;
                                while (true) {
                                    value3 = n5gVar3.getValue();
                                    nxeVar2 = (nxe) value3;
                                    try {
                                        cteVarA2 = r11.A(bze.z(cteVar3, nxeVar2.d), nxeVar2.d);
                                        k3bVar2 = r11.V;
                                        if (k3bVar2 != null) {
                                            cteVarA2 = pbi.c(cteVarA2, (cnh) k3bVar2.q, (String) k3bVar2.t);
                                        }
                                        if (n5gVar3.i(value3, nxe.a(nxeVar2, false, false, null, cteVarA2, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -9, -1, -1, 67108863))) {
                                            try {
                                                r11.P = true;
                                                sv2Var2.g0(woiVar2);
                                                i53.A(hc3Var3, null, null, new pxe(r11, r4, (byte) 25), 3);
                                                try {
                                                    ff9Var2 = r11.g;
                                                    str4 = r11.F;
                                                    num2 = cteVar3.u;
                                                    try {
                                                        numW2 = h7e.W(cteVar3);
                                                        strP2 = h7e.P(cteVar3);
                                                        numX2 = h7e.X(cteVar3);
                                                        str5 = cteVar3.l;
                                                        boolValueOf2 = Boolean.valueOf(cteVar3.q);
                                                        try {
                                                            oreVar2 = cteVar3.D;
                                                            if (oreVar2 != null) {
                                                                try {
                                                                    str6 = oreVar2.c;
                                                                } catch (Exception unused) {
                                                                    r4 = cteVar3;
                                                                    sv2Var2 = sv2Var2;
                                                                    b2 = 4;
                                                                    cteVar5 = null;
                                                                    sv2Var2.g0(woiVar2);
                                                                    r1 = r4;
                                                                }
                                                            } else {
                                                                str6 = null;
                                                            }
                                                            try {
                                                                fyeVar.A = null;
                                                                fyeVar.x = cteVar3;
                                                                fyeVar.y = zBooleanValue2;
                                                                fyeVar.z = (byte) 3;
                                                                b3 = 4;
                                                                cteVar5 = null;
                                                                cteVar3 = cteVar3;
                                                                sv2Var2 = sv2Var2;
                                                                try {
                                                                    if (ff9Var2.m(str4, num2, numW2, strP2, numX2, str5, boolValueOf2, str6, fyeVar) != jc3Var) {
                                                                        return jc3Var;
                                                                    }
                                                                    cteVar4 = cteVar3;
                                                                    b2 = b3;
                                                                    r1 = cteVar4;
                                                                    fyeVar.A = cteVar5;
                                                                    fyeVar.x = r1;
                                                                    fyeVar.z = b2;
                                                                    objK = r11.K(fyeVar);
                                                                    r2 = r1;
                                                                    if (objK == jc3Var) {
                                                                        return jc3Var;
                                                                    }
                                                                    if (((Boolean) objK).booleanValue()) {
                                                                        fyeVar.A = cteVar5;
                                                                        fyeVar.x = cteVar5;
                                                                        fyeVar.z = (byte) 5;
                                                                        if (r11.Z(r2, fyeVar) == jc3Var) {
                                                                            return jc3Var;
                                                                        }
                                                                    }
                                                                } catch (Exception unused2) {
                                                                    r4 = cteVar3;
                                                                    b2 = b3;
                                                                    sv2Var2.g0(woiVar2);
                                                                    r1 = r4;
                                                                }
                                                            } catch (Exception unused3) {
                                                                cteVar5 = null;
                                                                sv2Var2 = sv2Var2;
                                                                b3 = 4;
                                                                r4 = cteVar3;
                                                                b2 = b3;
                                                                sv2Var2.g0(woiVar2);
                                                                r1 = r4;
                                                                fyeVar.A = cteVar5;
                                                                fyeVar.x = r1;
                                                                fyeVar.z = b2;
                                                                objK = r11.K(fyeVar);
                                                                r2 = r1;
                                                                if (objK == jc3Var) {
                                                                    return jc3Var;
                                                                }
                                                                if (((Boolean) objK).booleanValue()) {
                                                                    fyeVar.A = cteVar5;
                                                                    fyeVar.x = cteVar5;
                                                                    fyeVar.z = (byte) 5;
                                                                    if (r11.Z(r2, fyeVar) == jc3Var) {
                                                                        return jc3Var;
                                                                    }
                                                                }
                                                                return woiVar2;
                                                            }
                                                        } catch (Exception unused4) {
                                                            cteVar3 = cteVar3;
                                                            sv2Var2 = sv2Var2;
                                                            cteVar5 = null;
                                                            b3 = 4;
                                                            r4 = cteVar3;
                                                            b2 = b3;
                                                            sv2Var2.g0(woiVar2);
                                                            r1 = r4;
                                                            fyeVar.A = cteVar5;
                                                            fyeVar.x = r1;
                                                            fyeVar.z = b2;
                                                            objK = r11.K(fyeVar);
                                                            r2 = r1;
                                                            if (objK == jc3Var) {
                                                                return jc3Var;
                                                            }
                                                            if (((Boolean) objK).booleanValue()) {
                                                                fyeVar.A = cteVar5;
                                                                fyeVar.x = cteVar5;
                                                                fyeVar.z = (byte) 5;
                                                                if (r11.Z(r2, fyeVar) == jc3Var) {
                                                                    return jc3Var;
                                                                }
                                                            }
                                                            return woiVar2;
                                                        }
                                                    } catch (Exception unused5) {
                                                        cteVar5 = null;
                                                    }
                                                } catch (Exception unused6) {
                                                    sv2Var2 = sv2Var2;
                                                    cteVar5 = null;
                                                    b3 = 4;
                                                    r4 = cteVar3;
                                                    b2 = b3;
                                                    sv2Var2.g0(woiVar2);
                                                    r1 = r4;
                                                    fyeVar.A = cteVar5;
                                                    fyeVar.x = r1;
                                                    fyeVar.z = b2;
                                                    objK = r11.K(fyeVar);
                                                    r2 = r1;
                                                    if (objK == jc3Var) {
                                                        return jc3Var;
                                                    }
                                                    if (((Boolean) objK).booleanValue()) {
                                                        fyeVar.A = cteVar5;
                                                        fyeVar.x = cteVar5;
                                                        fyeVar.z = (byte) 5;
                                                        if (r11.Z(r2, fyeVar) == jc3Var) {
                                                            return jc3Var;
                                                        }
                                                    }
                                                    return woiVar2;
                                                }
                                            } catch (Exception unused7) {
                                                sv2Var2 = sv2Var2;
                                            }
                                        } else {
                                            b5 = 4;
                                        }
                                    } catch (Exception unused8) {
                                        b2 = 4;
                                        r4 = cteVar3;
                                        sv2Var2.g0(woiVar2);
                                        r1 = r4;
                                        fyeVar.A = cteVar5;
                                        fyeVar.x = r1;
                                        fyeVar.z = b2;
                                        objK = r11.K(fyeVar);
                                        r2 = r1;
                                        if (objK == jc3Var) {
                                            return jc3Var;
                                        }
                                        if (((Boolean) objK).booleanValue()) {
                                            fyeVar.A = cteVar5;
                                            fyeVar.x = cteVar5;
                                            fyeVar.z = (byte) 5;
                                            if (r11.Z(r2, fyeVar) == jc3Var) {
                                                return jc3Var;
                                            }
                                        }
                                        return woiVar2;
                                    }
                                    break;
                                }
                            } else if (b7 == 3) {
                                cte cteVar6 = fyeVar.x;
                                try {
                                    d26.N(obj);
                                    b3 = 4;
                                    cteVar5 = null;
                                    cteVar4 = cteVar6;
                                    b2 = b3;
                                    r1 = cteVar4;
                                } catch (Exception unused9) {
                                    sv2Var2 = sv2Var2;
                                    b2 = 4;
                                    cteVar5 = null;
                                    r4 = cteVar6;
                                    sv2Var2.g0(woiVar2);
                                    r1 = r4;
                                }
                                fyeVar.A = cteVar5;
                                fyeVar.x = r1;
                                fyeVar.z = b2;
                                objK = r11.K(fyeVar);
                                r2 = r1;
                                if (objK == jc3Var) {
                                    return jc3Var;
                                }
                                if (((Boolean) objK).booleanValue()) {
                                    fyeVar.A = cteVar5;
                                    fyeVar.x = cteVar5;
                                    fyeVar.z = (byte) 5;
                                    if (r11.Z(r2, fyeVar) == jc3Var) {
                                        return jc3Var;
                                    }
                                }
                            } else if (b7 == 4) {
                                cte cteVar7 = fyeVar.x;
                                d26.N(obj);
                                r2 = cteVar7;
                                cteVar5 = null;
                                objK = obj;
                                if (((Boolean) objK).booleanValue() && r2 != 0) {
                                    fyeVar.A = cteVar5;
                                    fyeVar.x = cteVar5;
                                    fyeVar.z = (byte) 5;
                                    if (r11.Z(r2, fyeVar) == jc3Var) {
                                        return jc3Var;
                                    }
                                }
                            } else {
                                if (b7 != 5) {
                                    ds.r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                d26.N(obj);
                            }
                            return woiVar2;
                        }
                        d26.N(obj);
                        fyeVar.A = hc3Var3;
                        fyeVar.z = (byte) 1;
                        objH1 = r11.h0(fyeVar);
                        if (objH1 == jc3Var) {
                            return jc3Var;
                        }
                        n5gVar3 = r11.W;
                        while (true) {
                            value3 = n5gVar3.getValue();
                            nxeVar2 = (nxe) value3;
                            cteVarA2 = r11.A(bze.z(cteVar3, nxeVar2.d), nxeVar2.d);
                            k3bVar2 = r11.V;
                            if (k3bVar2 != null) {
                                cteVarA2 = pbi.c(cteVarA2, (cnh) k3bVar2.q, (String) k3bVar2.t);
                            }
                            if (n5gVar3.i(value3, nxe.a(nxeVar2, false, false, null, cteVarA2, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -9, -1, -1, 67108863))) {
                                r11.P = true;
                                sv2Var2.g0(woiVar2);
                                i53.A(hc3Var3, null, null, new pxe(r11, r4, (byte) 25), 3);
                                ff9Var2 = r11.g;
                                str4 = r11.F;
                                num2 = cteVar3.u;
                                numW2 = h7e.W(cteVar3);
                                strP2 = h7e.P(cteVar3);
                                numX2 = h7e.X(cteVar3);
                                str5 = cteVar3.l;
                                boolValueOf2 = Boolean.valueOf(cteVar3.q);
                                oreVar2 = cteVar3.D;
                                if (oreVar2 != null) {
                                    str6 = oreVar2.c;
                                    break;
                                } else {
                                    str6 = null;
                                }
                                fyeVar.A = null;
                                fyeVar.x = cteVar3;
                                fyeVar.y = zBooleanValue2;
                                fyeVar.z = (byte) 3;
                                b3 = 4;
                                cteVar5 = null;
                                cteVar3 = cteVar3;
                                sv2Var2 = sv2Var2;
                                if (ff9Var2.m(str4, num2, numW2, strP2, numX2, str5, boolValueOf2, str6, fyeVar) != jc3Var) {
                                    return jc3Var;
                                }
                                cteVar4 = cteVar3;
                                b2 = b3;
                                r1 = cteVar4;
                                fyeVar.A = cteVar5;
                                fyeVar.x = r1;
                                fyeVar.z = b2;
                                objK = r11.K(fyeVar);
                                r2 = r1;
                                if (objK == jc3Var) {
                                    return jc3Var;
                                }
                                if (((Boolean) objK).booleanValue()) {
                                    fyeVar.A = cteVar5;
                                    fyeVar.x = cteVar5;
                                    fyeVar.z = (byte) 5;
                                    if (r11.Z(r2, fyeVar) == jc3Var) {
                                        return jc3Var;
                                    }
                                }
                                return woiVar2;
                            }
                            b5 = 4;
                        }
                    } catch (Exception unused10) {
                        b2 = b5;
                    }
                    zBooleanValue2 = ((Boolean) objH1).booleanValue();
                    w73 w73VarE2 = r11.e();
                    String str8 = r11.F;
                    fyeVar.A = hc3Var3;
                    fyeVar.y = zBooleanValue2;
                    fyeVar.z = (byte) 2;
                    objJ2 = w73.j(w73VarE2, str8, zBooleanValue2, fyeVar, 4);
                    if (objJ2 == jc3Var) {
                        return jc3Var;
                    }
                    cteVar3 = (cte) objJ2;
                } catch (Exception unused11) {
                    sv2Var2 = sv2Var2;
                    b2 = 4;
                    cteVar5 = null;
                }
                break;
        }
    }
}
