package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wmf {
    public final m6f a;
    public final ate b;
    public final mv9 c;
    public final ef8 d;
    public final i23 e;

    public wmf(m6f m6fVar, ate ateVar, mv9 mv9Var) {
        m6fVar.getClass();
        ateVar.getClass();
        mv9Var.getClass();
        this.a = m6fVar;
        this.b = ateVar;
        this.c = mv9Var;
        this.d = new ef8("SimklSeedIdVerifier");
        this.e = new i23();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        if (r11 == r1) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [i23] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r8v0, types: [wmf] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Enum a(defpackage.la3 r9, java.lang.String r10, boolean r11) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.smf
            if (r0 == 0) goto L13
            r0 = r9
            smf r0 = (defpackage.smf) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            smf r0 = new smf
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.x
            int r1 = r0.z
            r2 = 0
            qmf r3 = defpackage.qmf.u
            i23 r4 = r8.e
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L37
            if (r1 == r6) goto L2f
            if (r1 == r5) goto L2f
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r2
        L2f:
            java.lang.String r10 = r0.w
            java.lang.String r11 = r0.v
            defpackage.d26.N(r9)     // Catch: java.lang.Exception -> L75 java.util.concurrent.CancellationException -> L9a
            goto L72
        L37:
            defpackage.d26.N(r9)
            if (r11 == 0) goto L3f
            java.lang.String r9 = "m"
            goto L41
        L3f:
            java.lang.String r9 = "t"
        L41:
            java.lang.String r1 = ":"
            java.lang.String r9 = defpackage.lra.p(r9, r1, r10)
            java.lang.Object r1 = r4.c(r9)
            qmf r1 = (defpackage.qmf) r1
            if (r1 == 0) goto L50
            return r1
        L50:
            jc3 r1 = defpackage.jc3.q
            if (r11 == 0) goto L61
            r0.v = r10     // Catch: java.lang.Exception -> L7a java.util.concurrent.CancellationException -> L9a
            r0.w = r9     // Catch: java.lang.Exception -> L7a java.util.concurrent.CancellationException -> L9a
            r0.z = r6     // Catch: java.lang.Exception -> L7a java.util.concurrent.CancellationException -> L9a
            java.lang.Enum r11 = r8.c(r10, r0)     // Catch: java.lang.Exception -> L7a java.util.concurrent.CancellationException -> L9a
            if (r11 != r1) goto L6e
            goto L6d
        L61:
            r0.v = r10     // Catch: java.lang.Exception -> L7a java.util.concurrent.CancellationException -> L9a
            r0.w = r9     // Catch: java.lang.Exception -> L7a java.util.concurrent.CancellationException -> L9a
            r0.z = r5     // Catch: java.lang.Exception -> L7a java.util.concurrent.CancellationException -> L9a
            java.lang.Enum r11 = r8.d(r10, r0)     // Catch: java.lang.Exception -> L7a java.util.concurrent.CancellationException -> L9a
            if (r11 != r1) goto L6e
        L6d:
            return r1
        L6e:
            r7 = r10
            r10 = r9
            r9 = r11
            r11 = r7
        L72:
            qmf r9 = (defpackage.qmf) r9     // Catch: java.lang.Exception -> L75 java.util.concurrent.CancellationException -> L9a
            goto L94
        L75:
            r9 = move-exception
            r7 = r11
            r11 = r10
            r10 = r7
            goto L7e
        L7a:
            r11 = move-exception
            r7 = r11
            r11 = r9
            r9 = r7
        L7e:
            java.lang.String r9 = r9.getMessage()
            java.lang.String r0 = "Seed id verification failed for "
            java.lang.String r1 = ": "
            java.lang.String r9 = defpackage.cg5.n(r0, r10, r1, r9)
            ef8 r8 = r8.d
            java.lang.String r8 = r8.a
            r10 = 0
            defpackage.leg.X0(r8, r2, r9, r10)
            r10 = r11
            r9 = r3
        L94:
            if (r9 == r3) goto L99
            r4.g(r10, r9)
        L99:
            return r9
        L9a:
            r8 = move-exception
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wmf.a(la3, java.lang.String, boolean):java.lang.Enum");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ArrayList arrayList, la3 la3Var) {
        tmf tmfVar;
        i23 i23Var;
        if (la3Var instanceof tmf) {
            tmfVar = (tmf) la3Var;
            int i = tmfVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                tmfVar.z = i - Integer.MIN_VALUE;
            } else {
                tmfVar = new tmf(this, la3Var);
            }
        } else {
            tmfVar = new tmf(this, la3Var);
        }
        Object obj = tmfVar.x;
        int i2 = tmfVar.z;
        if (i2 == 0) {
            d26.N(obj);
            ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                vtg vtgVar = (vtg) obj2;
                arrayList2.add(new k3b(vtgVar.b(), Boolean.valueOf(vtgVar.j() == wh9.t)));
            }
            List listY1 = ql2.y1(ql2.C1(arrayList2));
            i23 i23Var2 = new i23();
            int i4 = r8e.a;
            gc1 gc1Var = new gc1((Object) listY1, (Object) new q8e(10), (Object) i23Var2, (Object) this, (ja3) null, (byte) 8);
            tmfVar.v = arrayList;
            tmfVar.w = i23Var2;
            tmfVar.z = 1;
            Object objQ = bv3.q(tmfVar, gc1Var);
            jc3 jc3Var = jc3.q;
            if (objQ == jc3Var) {
                return jc3Var;
            }
            i23Var = i23Var2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i23Var = tmfVar.w;
            arrayList = tmfVar.v;
            d26.N(obj);
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj3 = arrayList.get(i5);
            i5++;
            vtg vtgVar2 = (vtg) obj3;
            qmf qmfVar = (qmf) i23Var.c(new k3b(vtgVar2.b(), Boolean.valueOf(vtgVar2.j() == wh9.t)));
            int i6 = qmfVar == null ? -1 : rmf.a[qmfVar.ordinal()];
            if (i6 == 1) {
                arrayList3.add(vtgVar2);
            } else if (i6 == 2) {
                arrayList4.add(vtgVar2);
            }
        }
        return new pmf(arrayList3, arrayList4);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00da  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:55:0x010b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0119  */
    /* JADX WARN: Code duplicated, block: B:59:0x011c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Enum c(String str, la3 la3Var) {
        umf umfVar;
        jc3 jc3Var;
        Object objE;
        ngf ngfVar;
        Object objE2;
        String str2;
        q8f q8fVar;
        boolean z;
        Object objK;
        cze czeVar;
        n0a n0aVar;
        String str3;
        xaf xafVarA;
        boolean z2;
        String str4 = str;
        if (la3Var instanceof umf) {
            umfVar = (umf) la3Var;
            int i = umfVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                umfVar.B = i - Integer.MIN_VALUE;
            } else {
                umfVar = new umf(this, la3Var);
            }
        } else {
            umfVar = new umf(this, la3Var);
        }
        umf umfVar2 = umfVar;
        Object obj = umfVar2.z;
        int i2 = umfVar2.B;
        qmf qmfVar = qmf.t;
        String str5 = null;
        jc3 jc3Var2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            umfVar2.v = str4;
            umfVar2.B = 1;
            bm2 bm2Var = this.a.a;
            qo6 qo6Var = qo6.b;
            sq3 sq3Var = new sq3(str4, str5, (byte) 12);
            s69 s69Var = new s69(bm2Var, (byte) 24);
            jc3Var = jc3Var2;
            objE = bm2Var.e(qo6Var, "movies/{id}", sq3Var, s69Var, umfVar2);
            if (objE != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            str4 = umfVar2.v;
            d26.N(obj);
            objE = obj;
            jc3Var = jc3Var2;
        } else {
            if (i2 == 2) {
                q8fVar = umfVar2.x;
                ngfVar = umfVar2.w;
                String str6 = umfVar2.v;
                d26.N(obj);
                objE2 = obj;
                jc3Var = jc3Var2;
                str2 = str6;
                n0aVar = (n0a) objE2;
                if (n0aVar != null) {
                    str3 = n0aVar.d;
                } else {
                    str3 = null;
                }
                xafVarA = ngfVar.a();
                q8fVar.getClass();
                if (q8f.a(str3, xafVarA)) {
                    z = true;
                } else {
                    str4 = str2;
                    str2 = str4;
                    z = false;
                }
                if (!z) {
                    umfVar2.v = str2;
                    umfVar2.w = ngfVar;
                    umfVar2.x = null;
                    umfVar2.y = z;
                    umfVar2.B = 3;
                    objK = this.b.k(str2, umfVar2);
                    if (objK != jc3Var) {
                        obj = objK;
                    }
                    return jc3Var;
                }
                czeVar = null;
                if (czeVar != null) {
                    q8f q8fVar2 = q8f.a;
                    z2 = !q8f.c(str2, ngfVar.a(), ngfVar.f()) && q8f.a(czeVar.n(), ngfVar.a());
                }
                if (!z || z2) {
                    return qmf.q;
                }
                String strF = ngfVar.f();
                Long lD = ngfVar.a().d();
                String strB = ngfVar.a().b();
                StringBuilder sbT = tb2.t("Seed id rejected for movie ", str2, ": type=", strF, " simkl=");
                sbT.append(lD);
                sbT.append(" imdb=");
                sbT.append(strB);
                leg.X0(this.d.a, null, sbT.toString(), false);
                return qmfVar;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = umfVar2.y;
            ngfVar = umfVar2.w;
            str2 = umfVar2.v;
            d26.N(obj);
        }
        czeVar = (cze) obj;
        if (czeVar != null) {
            q8f q8fVar3 = q8f.a;
            if (q8f.c(str2, ngfVar.a(), ngfVar.f())) {
            }
        }
        if (z) {
        }
        return qmf.q;
        pbd pbdVar = (pbd) objE;
        if (!pbdVar.a()) {
            return pbdVar.a == 404 ? qmfVar : qmf.u;
        }
        ngfVar = (ngf) pbdVar.d;
        if (ngfVar == null) {
            return qmfVar;
        }
        q8f q8fVar4 = q8f.a;
        if (!q8f.b(str4, ngfVar.a(), ngfVar.f())) {
            str2 = str4;
            z = false;
            if (!z) {
                czeVar = null;
            } else {
                umfVar2.v = str2;
                umfVar2.w = ngfVar;
                umfVar2.x = null;
                umfVar2.y = z;
                umfVar2.B = 3;
                objK = this.b.k(str2, umfVar2);
                if (objK != jc3Var) {
                    obj = objK;
                    czeVar = (cze) obj;
                }
            }
            if (czeVar != null) {
                q8f q8fVar5 = q8f.a;
                if (q8f.c(str2, ngfVar.a(), ngfVar.f())) {
                }
            }
            if (z) {
            }
            return qmf.q;
        }
        umfVar2.v = str4;
        umfVar2.w = ngfVar;
        umfVar2.x = q8fVar4;
        umfVar2.B = 2;
        objE2 = this.c.e(str4, umfVar2);
        if (objE2 != jc3Var) {
            str2 = str4;
            q8fVar = q8fVar4;
            n0aVar = (n0a) objE2;
            if (n0aVar != null) {
                str3 = n0aVar.d;
            } else {
                str3 = null;
            }
            xafVarA = ngfVar.a();
            q8fVar.getClass();
            if (q8f.a(str3, xafVarA)) {
                z = true;
            } else {
                str4 = str2;
                str2 = str4;
                z = false;
            }
            if (!z) {
                czeVar = null;
            } else {
                umfVar2.v = str2;
                umfVar2.w = ngfVar;
                umfVar2.x = null;
                umfVar2.y = z;
                umfVar2.B = 3;
                objK = this.b.k(str2, umfVar2);
                if (objK != jc3Var) {
                    obj = objK;
                    czeVar = (cze) obj;
                }
            }
            if (czeVar != null) {
                q8f q8fVar6 = q8f.a;
                if (q8f.c(str2, ngfVar.a(), ngfVar.f())) {
                }
            }
            if (z) {
            }
            return qmf.q;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Enum d(String str, la3 la3Var) {
        vmf vmfVar;
        String str2;
        dnf dnfVar;
        cze czeVar;
        String strN;
        if (la3Var instanceof vmf) {
            vmfVar = (vmf) la3Var;
            int i = vmfVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                vmfVar.z = i - Integer.MIN_VALUE;
            } else {
                vmfVar = new vmf(this, la3Var);
            }
        } else {
            vmfVar = new vmf(this, la3Var);
        }
        vmf vmfVar2 = vmfVar;
        Object objE = vmfVar2.x;
        int i2 = vmfVar2.z;
        qmf qmfVar = qmf.t;
        String str3 = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objE);
            vmfVar2.v = str;
            vmfVar2.z = 1;
            bm2 bm2Var = this.a.a;
            objE = bm2Var.e(qo6.b, "tv/{id}", new sq3(str, str3, (byte) 17), new s69(bm2Var, (byte) 27), vmfVar2);
            if (objE != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            str = vmfVar2.v;
            d26.N(objE);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dnfVar = vmfVar2.w;
            str2 = vmfVar2.v;
            d26.N(objE);
        }
        czeVar = (cze) objE;
        if (czeVar != null) {
            strN = czeVar.n();
        } else {
            strN = null;
        }
        q8f q8fVar = q8f.a;
        if (!q8f.c(str2, dnfVar.d(), dnfVar.l()) && q8f.a(strN, dnfVar.d())) {
            return qmf.q;
        }
        String strL = dnfVar.l();
        Long lD = dnfVar.d().d();
        String strB = dnfVar.d().b();
        StringBuilder sbT = tb2.t("Seed id rejected for show ", str2, ": type=", strL, " simkl=");
        sbT.append(lD);
        sbT.append(" imdb=");
        sbT.append(strB);
        leg.X0(this.d.a, null, sbT.toString(), false);
        return qmfVar;
        pbd pbdVar = (pbd) objE;
        if (!pbdVar.a()) {
            return pbdVar.a == 404 ? qmfVar : qmf.u;
        }
        dnf dnfVar2 = (dnf) pbdVar.d;
        if (dnfVar2 == null) {
            return qmfVar;
        }
        vmfVar2.v = str;
        vmfVar2.w = dnfVar2;
        vmfVar2.z = 2;
        Object objK = this.b.k(str, vmfVar2);
        if (objK != jc3Var) {
            str2 = str;
            dnfVar = dnfVar2;
            objE = objK;
            czeVar = (cze) objE;
            if (czeVar != null) {
                strN = czeVar.n();
            } else {
                strN = null;
            }
            q8f q8fVar2 = q8f.a;
            if (!q8f.c(str2, dnfVar.d(), dnfVar.l())) {
            }
            String strL2 = dnfVar.l();
            Long lD2 = dnfVar.d().d();
            String strB2 = dnfVar.d().b();
            StringBuilder sbT2 = tb2.t("Seed id rejected for show ", str2, ": type=", strL2, " simkl=");
            sbT2.append(lD2);
            sbT2.append(" imdb=");
            sbT2.append(strB2);
            leg.X0(this.d.a, null, sbT2.toString(), false);
            return qmfVar;
        }
        return jc3Var;
    }
}
