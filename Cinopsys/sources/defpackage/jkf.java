package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class jkf {
    public final vof a;
    public final eff b;
    public final ylf c;
    public final utg d;
    public final ate e;
    public final rud f;
    public final wu4 g;
    public final mv9 h;
    public final w1j i;
    public final sc6 j;
    public final m45 k;
    public final vgf l;
    public final rza m;
    public final j4e n;
    public final ef8 o;
    public final v4a p;

    public jkf(vof vofVar, eff effVar, ylf ylfVar, utg utgVar, ate ateVar, rud rudVar, wu4 wu4Var, mv9 mv9Var, w1j w1jVar, sc6 sc6Var, m45 m45Var, vgf vgfVar, rza rzaVar, j4e j4eVar) {
        vofVar.getClass();
        effVar.getClass();
        ylfVar.getClass();
        utgVar.getClass();
        ateVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        mv9Var.getClass();
        w1jVar.getClass();
        sc6Var.getClass();
        m45Var.getClass();
        vgfVar.getClass();
        rzaVar.getClass();
        j4eVar.getClass();
        this.a = vofVar;
        this.b = effVar;
        this.c = ylfVar;
        this.d = utgVar;
        this.e = ateVar;
        this.f = rudVar;
        this.g = wu4Var;
        this.h = mv9Var;
        this.i = w1jVar;
        this.j = sc6Var;
        this.k = m45Var;
        this.l = vgfVar;
        this.m = rzaVar;
        this.n = j4eVar;
        this.o = new ef8("SimklPushProcessor");
        this.p = new v4a();
    }

    public static hjf c(hjf hjfVar, hjf hjfVar2) {
        if (hjfVar == null) {
            hjfVar = new hjf(0, 0);
        }
        if (hjfVar2 == null) {
            hjfVar2 = new hjf(0, 0);
        }
        return new hjf(hjfVar2.c() + hjfVar.c(), hjfVar2.a() + hjfVar.a(), hjfVar.b() || hjfVar2.b());
    }

    public static Object h(jkf jkfVar, pbd pbdVar, List list, la3 la3Var, int i) {
        dlc dlcVar = (i & 4) != 0 ? null : dlc.t;
        jkfVar.getClass();
        int i2 = pbdVar.a;
        boolean zA = pbdVar.a();
        erf erfVar = (erf) pbdVar.d;
        return jkfVar.f(i2, zA, erfVar != null ? erfVar.b() : null, list, dlcVar, null, la3Var);
    }

    public static final List m(ArrayList arrayList, wh9 wh9Var) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((fmc) obj).a().j() == wh9Var) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            arrayList3.add(((fmc) obj2).a().b());
        }
        return ql2.y1(ql2.C1(arrayList3));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:58:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:61:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:64:0x0218  */
    /* JADX WARN: Code duplicated, block: B:67:0x0229  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00fb -> B:31:0x00fd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x014b -> B:66:0x0227). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0218 -> B:65:0x0225). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object A(java.util.List r25, defpackage.la3 r26) {
        /*
            Method dump skipped, instruction units count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkf.A(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:35:0x0109  */
    /* JADX WARN: Code duplicated, block: B:36:0x010c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0111  */
    /* JADX WARN: Code duplicated, block: B:41:0x0132  */
    /* JADX WARN: Code duplicated, block: B:44:0x013f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0149  */
    /* JADX WARN: Code duplicated, block: B:51:0x015c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0164  */
    /* JADX WARN: Code duplicated, block: B:55:0x016a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0176  */
    /* JADX WARN: Code duplicated, block: B:61:0x017b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0197  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r11v7, types: [rza] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v28, types: [java.lang.Object, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v43, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r6v0, types: [mv9] */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x027f -> B:103:0x0282). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00de -> B:47:0x014d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0149 -> B:46:0x014b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0171 -> B:74:0x01b9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0197 -> B:64:0x0198). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x024c -> B:103:0x0282). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x0255 -> B:103:0x0282). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object B(java.util.ArrayList r18, java.util.Map r19, defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkf.B(java.util.ArrayList, java.util.Map, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0394  */
    /* JADX WARN: Code duplicated, block: B:103:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:109:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:110:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:112:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x01ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:58:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:62:0x020c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0239  */
    /* JADX WARN: Code duplicated, block: B:66:0x023c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0261  */
    /* JADX WARN: Code duplicated, block: B:72:0x028e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0293  */
    /* JADX WARN: Code duplicated, block: B:79:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:80:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:82:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:86:0x0305  */
    /* JADX WARN: Code duplicated, block: B:89:0x0323  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:94:0x036a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    public final Object C(fmc fmcVar, String str, la3 la3Var) {
        hkf hkfVar;
        jc3 jc3Var;
        ja3 ja3Var;
        fmc fmcVar2;
        int iIntValue;
        boolean zJ0;
        jc3 jc3Var2;
        int i;
        int i2;
        Object objM0;
        Integer num;
        int iIntValue2;
        String strB;
        int iIntValue3;
        ja3 ja3Var2;
        int i3;
        int i4;
        Object objM1;
        fmc fmcVar3;
        int i5;
        boolean z;
        int i6;
        int i7;
        String strB2;
        String strB3;
        String strB4;
        ja3 ja3Var3;
        Object objM2;
        String strB5;
        rud rudVar;
        Object objK;
        fmc fmcVar4;
        String str2;
        int i8;
        Integer num2;
        int iIntValue4;
        String strB6;
        ?? r10;
        int i9;
        boolean z2;
        int i10;
        int i11;
        fmc fmcVar5;
        ?? r11;
        String strB7;
        ?? r12;
        fmc fmcVar6 = fmcVar;
        if (la3Var instanceof hkf) {
            hkfVar = (hkf) la3Var;
            int i12 = hkfVar.F;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                hkfVar.F = i12 - Integer.MIN_VALUE;
            } else {
                hkfVar = new hkf(this, la3Var);
            }
        } else {
            hkfVar = new hkf(this, la3Var);
        }
        hkf hkfVar2 = hkfVar;
        Object objM3 = hkfVar2.D;
        int i13 = hkfVar2.F;
        mv9 mv9Var = this.h;
        ate ateVar = this.e;
        wu4 wu4Var = this.g;
        woi woiVar = woi.a;
        ja3 ja3Var4 = null;
        jc3 jc3Var3 = jc3.q;
        switch (i13) {
            case 0:
                d26.N(objM3);
                int iOrdinal = fmcVar6.a().j().ordinal();
                byte b = 24;
                w1j w1jVar = this.i;
                if (iOrdinal == 0) {
                    jc3Var = jc3Var3;
                    ja3Var = null;
                    String strB8 = fmcVar6.a().b();
                    hkfVar2.v = fmcVar6;
                    hkfVar2.F = 1;
                    objM3 = leg.M0(hkfVar2, new y7a(b, ja3Var, strB8, str), w1jVar.a, false, true);
                    if (objM3 == jc3Var) {
                        return jc3Var;
                    }
                    fmcVar2 = fmcVar6;
                    if (((Number) objM3).intValue() != 0) {
                        String strB9 = fmcVar2.a().b();
                        hkfVar2.v = fmcVar2;
                        hkfVar2.F = 2;
                        i2 = 0;
                        objM0 = leg.M0(hkfVar2, new kb8(strB9, ja3Var, (byte) 10), mv9Var.a, false, true);
                        if (objM0 != jc3Var) {
                            objM0 = woiVar;
                        }
                        if (objM0 == jc3Var) {
                            return jc3Var;
                        }
                        String strB10 = fmcVar2.a().b();
                        hkfVar2.v = fmcVar2;
                        hkfVar2.F = 3;
                        objM3 = mv9Var.i(strB10, hkfVar2);
                        if (objM3 == jc3Var) {
                            return jc3Var;
                        }
                        num = (Integer) objM3;
                        if (num != null) {
                            iIntValue2 = num.intValue();
                        } else {
                            iIntValue2 = i2;
                        }
                        if (iIntValue2 > 0) {
                            strB = fmcVar2.a().b();
                            hkfVar2.v = fmcVar2;
                            hkfVar2.F = 4;
                            if (mv9Var.p(strB, hkfVar2) == jc3Var) {
                                return jc3Var;
                            }
                        }
                        fmcVar2.a().getClass();
                        return woiVar;
                    }
                    return woiVar;
                }
                if (iOrdinal == 3) {
                    Integer numQ = fmcVar6.a().q();
                    if (numQ != null) {
                        iIntValue = numQ.intValue();
                        Integer numE = fmcVar6.a().e();
                        if (numE != null) {
                            int iIntValue5 = numE.intValue();
                            cze czeVarD = fmcVar6.d();
                            String strF = czeVarD != null ? czeVarD.f() : null;
                            cze czeVarD2 = fmcVar6.d();
                            zJ0 = o7g.j0(czeVarD2 != null ? czeVarD2.b() : null, strF);
                            if (zJ0) {
                                String strB11 = fmcVar6.a().b();
                                hkfVar2.v = fmcVar6;
                                hkfVar2.y = iIntValue;
                                hkfVar2.z = iIntValue5;
                                hkfVar2.C = zJ0;
                                hkfVar2.F = 5;
                                Object objM4 = leg.M0(hkfVar2, new y7a(b, ja3Var4, strB11, str), w1jVar.a, false, true);
                                if (objM4 == jc3Var3) {
                                    return jc3Var3;
                                }
                                objM3 = objM4;
                                i = iIntValue5;
                                iIntValue3 = ((Number) objM3).intValue();
                                jc3Var2 = jc3Var3;
                                if (iIntValue3 != 0) {
                                    if (zJ0) {
                                        strB2 = fmcVar6.a().b();
                                        hkfVar2.v = fmcVar6;
                                        hkfVar2.y = iIntValue;
                                        hkfVar2.z = i;
                                        hkfVar2.C = zJ0;
                                        hkfVar2.A = iIntValue3;
                                        hkfVar2.F = 7;
                                        if (wu4Var.d(iIntValue, i, hkfVar2, strB2) != jc3Var2) {
                                            return jc3Var2;
                                        }
                                        fmcVar3 = fmcVar6;
                                        i5 = iIntValue3;
                                        i6 = iIntValue;
                                        i7 = i;
                                        z = zJ0;
                                        strB3 = fmcVar3.a().b();
                                        hkfVar2.v = fmcVar3;
                                        hkfVar2.y = i6;
                                        hkfVar2.z = i7;
                                        hkfVar2.C = z;
                                        hkfVar2.A = i5;
                                        hkfVar2.F = 8;
                                        if (ateVar.f(1, hkfVar2, strB3) == jc3Var2) {
                                            return jc3Var2;
                                        }
                                        ja3Var2 = null;
                                        if (z) {
                                            String strB12 = fmcVar3.a().b();
                                            hkfVar2.v = fmcVar3;
                                            hkfVar2.y = i6;
                                            hkfVar2.z = i7;
                                            hkfVar2.C = z;
                                            hkfVar2.A = i5;
                                            hkfVar2.F = 11;
                                            ja3Var3 = ja3Var2;
                                            objM2 = leg.M0(hkfVar2, new du4(strB12, i6, i7, ja3Var2, (byte) 12), wu4Var.a, false, true);
                                            if (objM2 != jc3Var2) {
                                                objM2 = woiVar;
                                            }
                                            if (objM2 == jc3Var2) {
                                                return jc3Var2;
                                            }
                                        } else {
                                            ja3Var3 = ja3Var2;
                                            String strB13 = fmcVar3.a().b();
                                            hkfVar2.v = fmcVar3;
                                            hkfVar2.y = i6;
                                            hkfVar2.z = i7;
                                            hkfVar2.C = z;
                                            hkfVar2.A = i5;
                                            hkfVar2.F = 12;
                                            objM3 = wu4Var.m(i6, i7, hkfVar2, strB13);
                                            if (objM3 == jc3Var2) {
                                                return jc3Var2;
                                            }
                                            num2 = (Integer) objM3;
                                            if (num2 != null) {
                                                iIntValue4 = num2.intValue();
                                            } else {
                                                iIntValue4 = 0;
                                            }
                                            if (iIntValue4 > 0) {
                                                strB6 = fmcVar3.a().b();
                                                hkfVar2.v = fmcVar3;
                                                hkfVar2.y = i6;
                                                hkfVar2.z = i7;
                                                hkfVar2.C = z;
                                                hkfVar2.A = i5;
                                                hkfVar2.F = 13;
                                                if (wu4Var.w(i6, i7, hkfVar2, strB6) == jc3Var2) {
                                                    return jc3Var2;
                                                }
                                            }
                                        }
                                        strB5 = fmcVar3.a().b();
                                        String strB14 = fmcVar3.a().b();
                                        hkfVar2.v = fmcVar3;
                                        rudVar = this.f;
                                        hkfVar2.w = rudVar;
                                        hkfVar2.x = strB5;
                                        hkfVar2.y = i6;
                                        hkfVar2.z = i7;
                                        hkfVar2.C = z;
                                        hkfVar2.A = i5;
                                        hkfVar2.B = i6;
                                        hkfVar2.F = 14;
                                        objK = wu4Var.k(i6, hkfVar2, strB14);
                                        if (objK == jc3Var2) {
                                            return jc3Var2;
                                        }
                                        fmcVar4 = fmcVar3;
                                        str2 = strB5;
                                        objM3 = objK;
                                        i8 = i6;
                                        r10 = ja3Var3;
                                        hkfVar2.v = fmcVar4;
                                        hkfVar2.w = r10;
                                        hkfVar2.x = r10;
                                        hkfVar2.y = i6;
                                        hkfVar2.z = i7;
                                        hkfVar2.C = z;
                                        hkfVar2.A = i5;
                                        hkfVar2.F = 15;
                                        if (rudVar.s(i8, hkfVar2, str2, (String) objM3) != jc3Var2) {
                                            return jc3Var2;
                                        }
                                        i9 = i5;
                                        z2 = z;
                                        i10 = i7;
                                        i11 = i6;
                                        fmcVar5 = fmcVar4;
                                        r11 = r10;
                                        strB7 = fmcVar5.a().b();
                                        String strB15 = fmcVar5.a().b();
                                        hkfVar2.v = fmcVar5;
                                        hkfVar2.w = ateVar;
                                        hkfVar2.x = strB7;
                                        hkfVar2.y = i11;
                                        hkfVar2.z = i10;
                                        hkfVar2.C = z2;
                                        hkfVar2.A = i9;
                                        hkfVar2.F = 16;
                                        objM3 = wu4Var.l(strB15, hkfVar2);
                                        r12 = r11;
                                        if (objM3 == jc3Var2) {
                                            return jc3Var2;
                                        }
                                        hkfVar2.v = fmcVar5;
                                        hkfVar2.w = r12;
                                        hkfVar2.x = r12;
                                        hkfVar2.y = i11;
                                        hkfVar2.z = i10;
                                        hkfVar2.C = z2;
                                        hkfVar2.A = i9;
                                        hkfVar2.F = 17;
                                        if (ateVar.P(strB7, (String) objM3, hkfVar2) != jc3Var2) {
                                            return jc3Var2;
                                        }
                                        fmcVar2 = fmcVar5;
                                    } else {
                                        String strB16 = fmcVar6.a().b();
                                        hkfVar2.v = fmcVar6;
                                        hkfVar2.y = iIntValue;
                                        hkfVar2.z = i;
                                        hkfVar2.C = zJ0;
                                        hkfVar2.A = iIntValue3;
                                        hkfVar2.F = 9;
                                        ja3Var2 = null;
                                        i3 = i;
                                        i4 = iIntValue;
                                        objM1 = leg.M0(hkfVar2, new du4(strB16, i4, i3, ja3Var2, (byte) 1), wu4Var.a, false, true);
                                        if (objM1 != jc3Var2) {
                                            objM1 = woiVar;
                                        }
                                        if (objM1 != jc3Var2) {
                                            return jc3Var2;
                                        }
                                        fmcVar3 = fmcVar6;
                                        i5 = iIntValue3;
                                        z = zJ0;
                                        i6 = i4;
                                        i7 = i3;
                                        strB4 = fmcVar3.a().b();
                                        hkfVar2.v = fmcVar3;
                                        hkfVar2.y = i6;
                                        hkfVar2.z = i7;
                                        hkfVar2.C = z;
                                        hkfVar2.A = i5;
                                        hkfVar2.F = 10;
                                        if (ateVar.x(strB4, hkfVar2) == jc3Var2) {
                                            return jc3Var2;
                                        }
                                        if (z) {
                                            String strB17 = fmcVar3.a().b();
                                            hkfVar2.v = fmcVar3;
                                            hkfVar2.y = i6;
                                            hkfVar2.z = i7;
                                            hkfVar2.C = z;
                                            hkfVar2.A = i5;
                                            hkfVar2.F = 11;
                                            ja3Var3 = ja3Var2;
                                            objM2 = leg.M0(hkfVar2, new du4(strB17, i6, i7, ja3Var2, (byte) 12), wu4Var.a, false, true);
                                            if (objM2 != jc3Var2) {
                                                objM2 = woiVar;
                                            }
                                            if (objM2 == jc3Var2) {
                                                return jc3Var2;
                                            }
                                        } else {
                                            ja3Var3 = ja3Var2;
                                            String strB18 = fmcVar3.a().b();
                                            hkfVar2.v = fmcVar3;
                                            hkfVar2.y = i6;
                                            hkfVar2.z = i7;
                                            hkfVar2.C = z;
                                            hkfVar2.A = i5;
                                            hkfVar2.F = 12;
                                            objM3 = wu4Var.m(i6, i7, hkfVar2, strB18);
                                            if (objM3 == jc3Var2) {
                                                return jc3Var2;
                                            }
                                            num2 = (Integer) objM3;
                                            if (num2 != null) {
                                                iIntValue4 = num2.intValue();
                                            } else {
                                                iIntValue4 = 0;
                                            }
                                            if (iIntValue4 > 0) {
                                                strB6 = fmcVar3.a().b();
                                                hkfVar2.v = fmcVar3;
                                                hkfVar2.y = i6;
                                                hkfVar2.z = i7;
                                                hkfVar2.C = z;
                                                hkfVar2.A = i5;
                                                hkfVar2.F = 13;
                                                if (wu4Var.w(i6, i7, hkfVar2, strB6) == jc3Var2) {
                                                    return jc3Var2;
                                                }
                                            }
                                        }
                                        strB5 = fmcVar3.a().b();
                                        String strB19 = fmcVar3.a().b();
                                        hkfVar2.v = fmcVar3;
                                        rudVar = this.f;
                                        hkfVar2.w = rudVar;
                                        hkfVar2.x = strB5;
                                        hkfVar2.y = i6;
                                        hkfVar2.z = i7;
                                        hkfVar2.C = z;
                                        hkfVar2.A = i5;
                                        hkfVar2.B = i6;
                                        hkfVar2.F = 14;
                                        objK = wu4Var.k(i6, hkfVar2, strB19);
                                        if (objK == jc3Var2) {
                                            return jc3Var2;
                                        }
                                        fmcVar4 = fmcVar3;
                                        str2 = strB5;
                                        objM3 = objK;
                                        i8 = i6;
                                        r10 = ja3Var3;
                                        hkfVar2.v = fmcVar4;
                                        hkfVar2.w = r10;
                                        hkfVar2.x = r10;
                                        hkfVar2.y = i6;
                                        hkfVar2.z = i7;
                                        hkfVar2.C = z;
                                        hkfVar2.A = i5;
                                        hkfVar2.F = 15;
                                        if (rudVar.s(i8, hkfVar2, str2, (String) objM3) != jc3Var2) {
                                            return jc3Var2;
                                        }
                                        i9 = i5;
                                        z2 = z;
                                        i10 = i7;
                                        i11 = i6;
                                        fmcVar5 = fmcVar4;
                                        r11 = r10;
                                        strB7 = fmcVar5.a().b();
                                        String strB110 = fmcVar5.a().b();
                                        hkfVar2.v = fmcVar5;
                                        hkfVar2.w = ateVar;
                                        hkfVar2.x = strB7;
                                        hkfVar2.y = i11;
                                        hkfVar2.z = i10;
                                        hkfVar2.C = z2;
                                        hkfVar2.A = i9;
                                        hkfVar2.F = 16;
                                        objM3 = wu4Var.l(strB110, hkfVar2);
                                        r12 = r11;
                                        if (objM3 == jc3Var2) {
                                            return jc3Var2;
                                        }
                                        hkfVar2.v = fmcVar5;
                                        hkfVar2.w = r12;
                                        hkfVar2.x = r12;
                                        hkfVar2.y = i11;
                                        hkfVar2.z = i10;
                                        hkfVar2.C = z2;
                                        hkfVar2.A = i9;
                                        hkfVar2.F = 17;
                                        if (ateVar.P(strB7, (String) objM3, hkfVar2) != jc3Var2) {
                                            return jc3Var2;
                                        }
                                        fmcVar2 = fmcVar5;
                                    }
                                }
                            } else {
                                String strB20 = fmcVar6.a().b();
                                hkfVar2.v = fmcVar6;
                                hkfVar2.y = iIntValue;
                                hkfVar2.z = iIntValue5;
                                hkfVar2.C = zJ0;
                                hkfVar2.F = 6;
                                jc3Var2 = jc3Var3;
                                objM3 = leg.M0(hkfVar2, new s44(iIntValue, strB20, str, iIntValue5, null), w1jVar.a, false, true);
                                if (objM3 == jc3Var2) {
                                    return jc3Var2;
                                }
                                iIntValue = iIntValue;
                                i = iIntValue5;
                                iIntValue3 = ((Number) objM3).intValue();
                                if (iIntValue3 != 0) {
                                    if (zJ0) {
                                        strB2 = fmcVar6.a().b();
                                        hkfVar2.v = fmcVar6;
                                        hkfVar2.y = iIntValue;
                                        hkfVar2.z = i;
                                        hkfVar2.C = zJ0;
                                        hkfVar2.A = iIntValue3;
                                        hkfVar2.F = 7;
                                        if (wu4Var.d(iIntValue, i, hkfVar2, strB2) != jc3Var2) {
                                            return jc3Var2;
                                        }
                                        fmcVar3 = fmcVar6;
                                        i5 = iIntValue3;
                                        i6 = iIntValue;
                                        i7 = i;
                                        z = zJ0;
                                        strB3 = fmcVar3.a().b();
                                        hkfVar2.v = fmcVar3;
                                        hkfVar2.y = i6;
                                        hkfVar2.z = i7;
                                        hkfVar2.C = z;
                                        hkfVar2.A = i5;
                                        hkfVar2.F = 8;
                                        if (ateVar.f(1, hkfVar2, strB3) == jc3Var2) {
                                            return jc3Var2;
                                        }
                                        ja3Var2 = null;
                                        if (z) {
                                            String strB111 = fmcVar3.a().b();
                                            hkfVar2.v = fmcVar3;
                                            hkfVar2.y = i6;
                                            hkfVar2.z = i7;
                                            hkfVar2.C = z;
                                            hkfVar2.A = i5;
                                            hkfVar2.F = 11;
                                            ja3Var3 = ja3Var2;
                                            objM2 = leg.M0(hkfVar2, new du4(strB111, i6, i7, ja3Var2, (byte) 12), wu4Var.a, false, true);
                                            if (objM2 != jc3Var2) {
                                                objM2 = woiVar;
                                            }
                                            if (objM2 == jc3Var2) {
                                                return jc3Var2;
                                            }
                                        } else {
                                            ja3Var3 = ja3Var2;
                                            String strB112 = fmcVar3.a().b();
                                            hkfVar2.v = fmcVar3;
                                            hkfVar2.y = i6;
                                            hkfVar2.z = i7;
                                            hkfVar2.C = z;
                                            hkfVar2.A = i5;
                                            hkfVar2.F = 12;
                                            objM3 = wu4Var.m(i6, i7, hkfVar2, strB112);
                                            if (objM3 == jc3Var2) {
                                                return jc3Var2;
                                            }
                                            num2 = (Integer) objM3;
                                            if (num2 != null) {
                                                iIntValue4 = num2.intValue();
                                            } else {
                                                iIntValue4 = 0;
                                            }
                                            if (iIntValue4 > 0) {
                                                strB6 = fmcVar3.a().b();
                                                hkfVar2.v = fmcVar3;
                                                hkfVar2.y = i6;
                                                hkfVar2.z = i7;
                                                hkfVar2.C = z;
                                                hkfVar2.A = i5;
                                                hkfVar2.F = 13;
                                                if (wu4Var.w(i6, i7, hkfVar2, strB6) == jc3Var2) {
                                                    return jc3Var2;
                                                }
                                            }
                                        }
                                        strB5 = fmcVar3.a().b();
                                        String strB113 = fmcVar3.a().b();
                                        hkfVar2.v = fmcVar3;
                                        rudVar = this.f;
                                        hkfVar2.w = rudVar;
                                        hkfVar2.x = strB5;
                                        hkfVar2.y = i6;
                                        hkfVar2.z = i7;
                                        hkfVar2.C = z;
                                        hkfVar2.A = i5;
                                        hkfVar2.B = i6;
                                        hkfVar2.F = 14;
                                        objK = wu4Var.k(i6, hkfVar2, strB113);
                                        if (objK == jc3Var2) {
                                            return jc3Var2;
                                        }
                                        fmcVar4 = fmcVar3;
                                        str2 = strB5;
                                        objM3 = objK;
                                        i8 = i6;
                                        r10 = ja3Var3;
                                        hkfVar2.v = fmcVar4;
                                        hkfVar2.w = r10;
                                        hkfVar2.x = r10;
                                        hkfVar2.y = i6;
                                        hkfVar2.z = i7;
                                        hkfVar2.C = z;
                                        hkfVar2.A = i5;
                                        hkfVar2.F = 15;
                                        if (rudVar.s(i8, hkfVar2, str2, (String) objM3) != jc3Var2) {
                                            return jc3Var2;
                                        }
                                        i9 = i5;
                                        z2 = z;
                                        i10 = i7;
                                        i11 = i6;
                                        fmcVar5 = fmcVar4;
                                        r11 = r10;
                                        strB7 = fmcVar5.a().b();
                                        String strB114 = fmcVar5.a().b();
                                        hkfVar2.v = fmcVar5;
                                        hkfVar2.w = ateVar;
                                        hkfVar2.x = strB7;
                                        hkfVar2.y = i11;
                                        hkfVar2.z = i10;
                                        hkfVar2.C = z2;
                                        hkfVar2.A = i9;
                                        hkfVar2.F = 16;
                                        objM3 = wu4Var.l(strB114, hkfVar2);
                                        r12 = r11;
                                        if (objM3 == jc3Var2) {
                                            return jc3Var2;
                                        }
                                        hkfVar2.v = fmcVar5;
                                        hkfVar2.w = r12;
                                        hkfVar2.x = r12;
                                        hkfVar2.y = i11;
                                        hkfVar2.z = i10;
                                        hkfVar2.C = z2;
                                        hkfVar2.A = i9;
                                        hkfVar2.F = 17;
                                        if (ateVar.P(strB7, (String) objM3, hkfVar2) != jc3Var2) {
                                            return jc3Var2;
                                        }
                                        fmcVar2 = fmcVar5;
                                    } else {
                                        String strB115 = fmcVar6.a().b();
                                        hkfVar2.v = fmcVar6;
                                        hkfVar2.y = iIntValue;
                                        hkfVar2.z = i;
                                        hkfVar2.C = zJ0;
                                        hkfVar2.A = iIntValue3;
                                        hkfVar2.F = 9;
                                        ja3Var2 = null;
                                        i3 = i;
                                        i4 = iIntValue;
                                        objM1 = leg.M0(hkfVar2, new du4(strB115, i4, i3, ja3Var2, (byte) 1), wu4Var.a, false, true);
                                        if (objM1 != jc3Var2) {
                                            objM1 = woiVar;
                                        }
                                        if (objM1 != jc3Var2) {
                                            return jc3Var2;
                                        }
                                        fmcVar3 = fmcVar6;
                                        i5 = iIntValue3;
                                        z = zJ0;
                                        i6 = i4;
                                        i7 = i3;
                                        strB4 = fmcVar3.a().b();
                                        hkfVar2.v = fmcVar3;
                                        hkfVar2.y = i6;
                                        hkfVar2.z = i7;
                                        hkfVar2.C = z;
                                        hkfVar2.A = i5;
                                        hkfVar2.F = 10;
                                        if (ateVar.x(strB4, hkfVar2) == jc3Var2) {
                                            return jc3Var2;
                                        }
                                        if (z) {
                                            String strB116 = fmcVar3.a().b();
                                            hkfVar2.v = fmcVar3;
                                            hkfVar2.y = i6;
                                            hkfVar2.z = i7;
                                            hkfVar2.C = z;
                                            hkfVar2.A = i5;
                                            hkfVar2.F = 11;
                                            ja3Var3 = ja3Var2;
                                            objM2 = leg.M0(hkfVar2, new du4(strB116, i6, i7, ja3Var2, (byte) 12), wu4Var.a, false, true);
                                            if (objM2 != jc3Var2) {
                                                objM2 = woiVar;
                                            }
                                            if (objM2 == jc3Var2) {
                                                return jc3Var2;
                                            }
                                        } else {
                                            ja3Var3 = ja3Var2;
                                            String strB117 = fmcVar3.a().b();
                                            hkfVar2.v = fmcVar3;
                                            hkfVar2.y = i6;
                                            hkfVar2.z = i7;
                                            hkfVar2.C = z;
                                            hkfVar2.A = i5;
                                            hkfVar2.F = 12;
                                            objM3 = wu4Var.m(i6, i7, hkfVar2, strB117);
                                            if (objM3 == jc3Var2) {
                                                return jc3Var2;
                                            }
                                            num2 = (Integer) objM3;
                                            if (num2 != null) {
                                                iIntValue4 = num2.intValue();
                                            } else {
                                                iIntValue4 = 0;
                                            }
                                            if (iIntValue4 > 0) {
                                                strB6 = fmcVar3.a().b();
                                                hkfVar2.v = fmcVar3;
                                                hkfVar2.y = i6;
                                                hkfVar2.z = i7;
                                                hkfVar2.C = z;
                                                hkfVar2.A = i5;
                                                hkfVar2.F = 13;
                                                if (wu4Var.w(i6, i7, hkfVar2, strB6) == jc3Var2) {
                                                    return jc3Var2;
                                                }
                                            }
                                        }
                                        strB5 = fmcVar3.a().b();
                                        String strB118 = fmcVar3.a().b();
                                        hkfVar2.v = fmcVar3;
                                        rudVar = this.f;
                                        hkfVar2.w = rudVar;
                                        hkfVar2.x = strB5;
                                        hkfVar2.y = i6;
                                        hkfVar2.z = i7;
                                        hkfVar2.C = z;
                                        hkfVar2.A = i5;
                                        hkfVar2.B = i6;
                                        hkfVar2.F = 14;
                                        objK = wu4Var.k(i6, hkfVar2, strB118);
                                        if (objK == jc3Var2) {
                                            return jc3Var2;
                                        }
                                        fmcVar4 = fmcVar3;
                                        str2 = strB5;
                                        objM3 = objK;
                                        i8 = i6;
                                        r10 = ja3Var3;
                                        hkfVar2.v = fmcVar4;
                                        hkfVar2.w = r10;
                                        hkfVar2.x = r10;
                                        hkfVar2.y = i6;
                                        hkfVar2.z = i7;
                                        hkfVar2.C = z;
                                        hkfVar2.A = i5;
                                        hkfVar2.F = 15;
                                        if (rudVar.s(i8, hkfVar2, str2, (String) objM3) != jc3Var2) {
                                            return jc3Var2;
                                        }
                                        i9 = i5;
                                        z2 = z;
                                        i10 = i7;
                                        i11 = i6;
                                        fmcVar5 = fmcVar4;
                                        r11 = r10;
                                        strB7 = fmcVar5.a().b();
                                        String strB119 = fmcVar5.a().b();
                                        hkfVar2.v = fmcVar5;
                                        hkfVar2.w = ateVar;
                                        hkfVar2.x = strB7;
                                        hkfVar2.y = i11;
                                        hkfVar2.z = i10;
                                        hkfVar2.C = z2;
                                        hkfVar2.A = i9;
                                        hkfVar2.F = 16;
                                        objM3 = wu4Var.l(strB119, hkfVar2);
                                        r12 = r11;
                                        if (objM3 == jc3Var2) {
                                            return jc3Var2;
                                        }
                                        hkfVar2.v = fmcVar5;
                                        hkfVar2.w = r12;
                                        hkfVar2.x = r12;
                                        hkfVar2.y = i11;
                                        hkfVar2.z = i10;
                                        hkfVar2.C = z2;
                                        hkfVar2.A = i9;
                                        hkfVar2.F = 17;
                                        if (ateVar.P(strB7, (String) objM3, hkfVar2) != jc3Var2) {
                                            return jc3Var2;
                                        }
                                        fmcVar2 = fmcVar5;
                                    }
                                }
                            }
                        }
                    }
                    return woiVar;
                }
                fmcVar2 = fmcVar6;
                fmcVar2.a().getClass();
                return woiVar;
            case 1:
                fmcVar2 = hkfVar2.v;
                d26.N(objM3);
                jc3Var = jc3Var3;
                ja3Var = null;
                if (((Number) objM3).intValue() != 0) {
                    String strB21 = fmcVar2.a().b();
                    hkfVar2.v = fmcVar2;
                    hkfVar2.F = 2;
                    i2 = 0;
                    objM0 = leg.M0(hkfVar2, new kb8(strB21, ja3Var, (byte) 10), mv9Var.a, false, true);
                    if (objM0 != jc3Var) {
                        objM0 = woiVar;
                    }
                    if (objM0 == jc3Var) {
                        return jc3Var;
                    }
                    String strB120 = fmcVar2.a().b();
                    hkfVar2.v = fmcVar2;
                    hkfVar2.F = 3;
                    objM3 = mv9Var.i(strB120, hkfVar2);
                    if (objM3 == jc3Var) {
                        return jc3Var;
                    }
                    num = (Integer) objM3;
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = i2;
                    }
                    if (iIntValue2 > 0) {
                        strB = fmcVar2.a().b();
                        hkfVar2.v = fmcVar2;
                        hkfVar2.F = 4;
                        if (mv9Var.p(strB, hkfVar2) == jc3Var) {
                            return jc3Var;
                        }
                    }
                    fmcVar2.a().getClass();
                    return woiVar;
                }
                return woiVar;
            case 2:
                fmcVar2 = hkfVar2.v;
                d26.N(objM3);
                jc3Var = jc3Var3;
                i2 = 0;
                String strB121 = fmcVar2.a().b();
                hkfVar2.v = fmcVar2;
                hkfVar2.F = 3;
                objM3 = mv9Var.i(strB121, hkfVar2);
                if (objM3 == jc3Var) {
                    return jc3Var;
                }
                num = (Integer) objM3;
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = i2;
                }
                if (iIntValue2 > 0) {
                    strB = fmcVar2.a().b();
                    hkfVar2.v = fmcVar2;
                    hkfVar2.F = 4;
                    if (mv9Var.p(strB, hkfVar2) == jc3Var) {
                        return jc3Var;
                    }
                }
                fmcVar2.a().getClass();
                return woiVar;
            case 3:
                fmcVar2 = hkfVar2.v;
                d26.N(objM3);
                jc3Var = jc3Var3;
                i2 = 0;
                num = (Integer) objM3;
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = i2;
                }
                if (iIntValue2 > 0) {
                    strB = fmcVar2.a().b();
                    hkfVar2.v = fmcVar2;
                    hkfVar2.F = 4;
                    if (mv9Var.p(strB, hkfVar2) == jc3Var) {
                        return jc3Var;
                    }
                }
                fmcVar2.a().getClass();
                return woiVar;
            case 4:
            case 17:
                fmcVar2 = hkfVar2.v;
                d26.N(objM3);
                fmcVar2.a().getClass();
                return woiVar;
            case 5:
                boolean z3 = hkfVar2.C;
                i = hkfVar2.z;
                iIntValue = hkfVar2.y;
                fmc fmcVar7 = hkfVar2.v;
                d26.N(objM3);
                zJ0 = z3;
                fmcVar6 = fmcVar7;
                iIntValue3 = ((Number) objM3).intValue();
                jc3Var2 = jc3Var3;
                if (iIntValue3 != 0) {
                    if (zJ0) {
                        strB2 = fmcVar6.a().b();
                        hkfVar2.v = fmcVar6;
                        hkfVar2.y = iIntValue;
                        hkfVar2.z = i;
                        hkfVar2.C = zJ0;
                        hkfVar2.A = iIntValue3;
                        hkfVar2.F = 7;
                        if (wu4Var.d(iIntValue, i, hkfVar2, strB2) != jc3Var2) {
                            return jc3Var2;
                        }
                        fmcVar3 = fmcVar6;
                        i5 = iIntValue3;
                        i6 = iIntValue;
                        i7 = i;
                        z = zJ0;
                        strB3 = fmcVar3.a().b();
                        hkfVar2.v = fmcVar3;
                        hkfVar2.y = i6;
                        hkfVar2.z = i7;
                        hkfVar2.C = z;
                        hkfVar2.A = i5;
                        hkfVar2.F = 8;
                        if (ateVar.f(1, hkfVar2, strB3) == jc3Var2) {
                            return jc3Var2;
                        }
                        ja3Var2 = null;
                        if (z) {
                            String strB1110 = fmcVar3.a().b();
                            hkfVar2.v = fmcVar3;
                            hkfVar2.y = i6;
                            hkfVar2.z = i7;
                            hkfVar2.C = z;
                            hkfVar2.A = i5;
                            hkfVar2.F = 11;
                            ja3Var3 = ja3Var2;
                            objM2 = leg.M0(hkfVar2, new du4(strB1110, i6, i7, ja3Var2, (byte) 12), wu4Var.a, false, true);
                            if (objM2 != jc3Var2) {
                                objM2 = woiVar;
                            }
                            if (objM2 == jc3Var2) {
                                return jc3Var2;
                            }
                        } else {
                            ja3Var3 = ja3Var2;
                            String strB1111 = fmcVar3.a().b();
                            hkfVar2.v = fmcVar3;
                            hkfVar2.y = i6;
                            hkfVar2.z = i7;
                            hkfVar2.C = z;
                            hkfVar2.A = i5;
                            hkfVar2.F = 12;
                            objM3 = wu4Var.m(i6, i7, hkfVar2, strB1111);
                            if (objM3 == jc3Var2) {
                                return jc3Var2;
                            }
                            num2 = (Integer) objM3;
                            if (num2 != null) {
                                iIntValue4 = num2.intValue();
                            } else {
                                iIntValue4 = 0;
                            }
                            if (iIntValue4 > 0) {
                                strB6 = fmcVar3.a().b();
                                hkfVar2.v = fmcVar3;
                                hkfVar2.y = i6;
                                hkfVar2.z = i7;
                                hkfVar2.C = z;
                                hkfVar2.A = i5;
                                hkfVar2.F = 13;
                                if (wu4Var.w(i6, i7, hkfVar2, strB6) == jc3Var2) {
                                    return jc3Var2;
                                }
                            }
                        }
                        strB5 = fmcVar3.a().b();
                        String strB1112 = fmcVar3.a().b();
                        hkfVar2.v = fmcVar3;
                        rudVar = this.f;
                        hkfVar2.w = rudVar;
                        hkfVar2.x = strB5;
                        hkfVar2.y = i6;
                        hkfVar2.z = i7;
                        hkfVar2.C = z;
                        hkfVar2.A = i5;
                        hkfVar2.B = i6;
                        hkfVar2.F = 14;
                        objK = wu4Var.k(i6, hkfVar2, strB1112);
                        if (objK == jc3Var2) {
                            return jc3Var2;
                        }
                        fmcVar4 = fmcVar3;
                        str2 = strB5;
                        objM3 = objK;
                        i8 = i6;
                        r10 = ja3Var3;
                        hkfVar2.v = fmcVar4;
                        hkfVar2.w = r10;
                        hkfVar2.x = r10;
                        hkfVar2.y = i6;
                        hkfVar2.z = i7;
                        hkfVar2.C = z;
                        hkfVar2.A = i5;
                        hkfVar2.F = 15;
                        if (rudVar.s(i8, hkfVar2, str2, (String) objM3) != jc3Var2) {
                            return jc3Var2;
                        }
                        i9 = i5;
                        z2 = z;
                        i10 = i7;
                        i11 = i6;
                        fmcVar5 = fmcVar4;
                        r11 = r10;
                        strB7 = fmcVar5.a().b();
                        String strB1113 = fmcVar5.a().b();
                        hkfVar2.v = fmcVar5;
                        hkfVar2.w = ateVar;
                        hkfVar2.x = strB7;
                        hkfVar2.y = i11;
                        hkfVar2.z = i10;
                        hkfVar2.C = z2;
                        hkfVar2.A = i9;
                        hkfVar2.F = 16;
                        objM3 = wu4Var.l(strB1113, hkfVar2);
                        r12 = r11;
                        if (objM3 == jc3Var2) {
                            return jc3Var2;
                        }
                        hkfVar2.v = fmcVar5;
                        hkfVar2.w = r12;
                        hkfVar2.x = r12;
                        hkfVar2.y = i11;
                        hkfVar2.z = i10;
                        hkfVar2.C = z2;
                        hkfVar2.A = i9;
                        hkfVar2.F = 17;
                        if (ateVar.P(strB7, (String) objM3, hkfVar2) != jc3Var2) {
                            return jc3Var2;
                        }
                        fmcVar2 = fmcVar5;
                        fmcVar2.a().getClass();
                        return woiVar;
                    }
                    String strB1114 = fmcVar6.a().b();
                    hkfVar2.v = fmcVar6;
                    hkfVar2.y = iIntValue;
                    hkfVar2.z = i;
                    hkfVar2.C = zJ0;
                    hkfVar2.A = iIntValue3;
                    hkfVar2.F = 9;
                    ja3Var2 = null;
                    i3 = i;
                    i4 = iIntValue;
                    objM1 = leg.M0(hkfVar2, new du4(strB1114, i4, i3, ja3Var2, (byte) 1), wu4Var.a, false, true);
                    if (objM1 != jc3Var2) {
                        objM1 = woiVar;
                    }
                    if (objM1 != jc3Var2) {
                        return jc3Var2;
                    }
                    fmcVar3 = fmcVar6;
                    i5 = iIntValue3;
                    z = zJ0;
                    i6 = i4;
                    i7 = i3;
                    strB4 = fmcVar3.a().b();
                    hkfVar2.v = fmcVar3;
                    hkfVar2.y = i6;
                    hkfVar2.z = i7;
                    hkfVar2.C = z;
                    hkfVar2.A = i5;
                    hkfVar2.F = 10;
                    if (ateVar.x(strB4, hkfVar2) == jc3Var2) {
                        return jc3Var2;
                    }
                    if (z) {
                        String strB1115 = fmcVar3.a().b();
                        hkfVar2.v = fmcVar3;
                        hkfVar2.y = i6;
                        hkfVar2.z = i7;
                        hkfVar2.C = z;
                        hkfVar2.A = i5;
                        hkfVar2.F = 11;
                        ja3Var3 = ja3Var2;
                        objM2 = leg.M0(hkfVar2, new du4(strB1115, i6, i7, ja3Var2, (byte) 12), wu4Var.a, false, true);
                        if (objM2 != jc3Var2) {
                            objM2 = woiVar;
                        }
                        if (objM2 == jc3Var2) {
                            return jc3Var2;
                        }
                    } else {
                        ja3Var3 = ja3Var2;
                        String strB1116 = fmcVar3.a().b();
                        hkfVar2.v = fmcVar3;
                        hkfVar2.y = i6;
                        hkfVar2.z = i7;
                        hkfVar2.C = z;
                        hkfVar2.A = i5;
                        hkfVar2.F = 12;
                        objM3 = wu4Var.m(i6, i7, hkfVar2, strB1116);
                        if (objM3 == jc3Var2) {
                            return jc3Var2;
                        }
                        num2 = (Integer) objM3;
                        if (num2 != null) {
                            iIntValue4 = num2.intValue();
                        } else {
                            iIntValue4 = 0;
                        }
                        if (iIntValue4 > 0) {
                            strB6 = fmcVar3.a().b();
                            hkfVar2.v = fmcVar3;
                            hkfVar2.y = i6;
                            hkfVar2.z = i7;
                            hkfVar2.C = z;
                            hkfVar2.A = i5;
                            hkfVar2.F = 13;
                            if (wu4Var.w(i6, i7, hkfVar2, strB6) == jc3Var2) {
                                return jc3Var2;
                            }
                        }
                    }
                    strB5 = fmcVar3.a().b();
                    String strB1117 = fmcVar3.a().b();
                    hkfVar2.v = fmcVar3;
                    rudVar = this.f;
                    hkfVar2.w = rudVar;
                    hkfVar2.x = strB5;
                    hkfVar2.y = i6;
                    hkfVar2.z = i7;
                    hkfVar2.C = z;
                    hkfVar2.A = i5;
                    hkfVar2.B = i6;
                    hkfVar2.F = 14;
                    objK = wu4Var.k(i6, hkfVar2, strB1117);
                    if (objK == jc3Var2) {
                        return jc3Var2;
                    }
                    fmcVar4 = fmcVar3;
                    str2 = strB5;
                    objM3 = objK;
                    i8 = i6;
                    r10 = ja3Var3;
                    hkfVar2.v = fmcVar4;
                    hkfVar2.w = r10;
                    hkfVar2.x = r10;
                    hkfVar2.y = i6;
                    hkfVar2.z = i7;
                    hkfVar2.C = z;
                    hkfVar2.A = i5;
                    hkfVar2.F = 15;
                    if (rudVar.s(i8, hkfVar2, str2, (String) objM3) != jc3Var2) {
                        return jc3Var2;
                    }
                    i9 = i5;
                    z2 = z;
                    i10 = i7;
                    i11 = i6;
                    fmcVar5 = fmcVar4;
                    r11 = r10;
                    strB7 = fmcVar5.a().b();
                    String strB1118 = fmcVar5.a().b();
                    hkfVar2.v = fmcVar5;
                    hkfVar2.w = ateVar;
                    hkfVar2.x = strB7;
                    hkfVar2.y = i11;
                    hkfVar2.z = i10;
                    hkfVar2.C = z2;
                    hkfVar2.A = i9;
                    hkfVar2.F = 16;
                    objM3 = wu4Var.l(strB1118, hkfVar2);
                    r12 = r11;
                    if (objM3 == jc3Var2) {
                        return jc3Var2;
                    }
                    hkfVar2.v = fmcVar5;
                    hkfVar2.w = r12;
                    hkfVar2.x = r12;
                    hkfVar2.y = i11;
                    hkfVar2.z = i10;
                    hkfVar2.C = z2;
                    hkfVar2.A = i9;
                    hkfVar2.F = 17;
                    if (ateVar.P(strB7, (String) objM3, hkfVar2) != jc3Var2) {
                        return jc3Var2;
                    }
                    fmcVar2 = fmcVar5;
                    fmcVar2.a().getClass();
                    return woiVar;
                }
                return woiVar;
            case 6:
                boolean z4 = hkfVar2.C;
                i = hkfVar2.z;
                iIntValue = hkfVar2.y;
                fmc fmcVar8 = hkfVar2.v;
                d26.N(objM3);
                zJ0 = z4;
                fmcVar6 = fmcVar8;
                jc3Var2 = jc3Var3;
                iIntValue3 = ((Number) objM3).intValue();
                if (iIntValue3 != 0) {
                    if (zJ0) {
                        strB2 = fmcVar6.a().b();
                        hkfVar2.v = fmcVar6;
                        hkfVar2.y = iIntValue;
                        hkfVar2.z = i;
                        hkfVar2.C = zJ0;
                        hkfVar2.A = iIntValue3;
                        hkfVar2.F = 7;
                        if (wu4Var.d(iIntValue, i, hkfVar2, strB2) != jc3Var2) {
                            return jc3Var2;
                        }
                        fmcVar3 = fmcVar6;
                        i5 = iIntValue3;
                        i6 = iIntValue;
                        i7 = i;
                        z = zJ0;
                        strB3 = fmcVar3.a().b();
                        hkfVar2.v = fmcVar3;
                        hkfVar2.y = i6;
                        hkfVar2.z = i7;
                        hkfVar2.C = z;
                        hkfVar2.A = i5;
                        hkfVar2.F = 8;
                        if (ateVar.f(1, hkfVar2, strB3) == jc3Var2) {
                            return jc3Var2;
                        }
                        ja3Var2 = null;
                        if (z) {
                            String strB1119 = fmcVar3.a().b();
                            hkfVar2.v = fmcVar3;
                            hkfVar2.y = i6;
                            hkfVar2.z = i7;
                            hkfVar2.C = z;
                            hkfVar2.A = i5;
                            hkfVar2.F = 11;
                            ja3Var3 = ja3Var2;
                            objM2 = leg.M0(hkfVar2, new du4(strB1119, i6, i7, ja3Var2, (byte) 12), wu4Var.a, false, true);
                            if (objM2 != jc3Var2) {
                                objM2 = woiVar;
                            }
                            if (objM2 == jc3Var2) {
                                return jc3Var2;
                            }
                        } else {
                            ja3Var3 = ja3Var2;
                            String strB11110 = fmcVar3.a().b();
                            hkfVar2.v = fmcVar3;
                            hkfVar2.y = i6;
                            hkfVar2.z = i7;
                            hkfVar2.C = z;
                            hkfVar2.A = i5;
                            hkfVar2.F = 12;
                            objM3 = wu4Var.m(i6, i7, hkfVar2, strB11110);
                            if (objM3 == jc3Var2) {
                                return jc3Var2;
                            }
                            num2 = (Integer) objM3;
                            if (num2 != null) {
                                iIntValue4 = num2.intValue();
                            } else {
                                iIntValue4 = 0;
                            }
                            if (iIntValue4 > 0) {
                                strB6 = fmcVar3.a().b();
                                hkfVar2.v = fmcVar3;
                                hkfVar2.y = i6;
                                hkfVar2.z = i7;
                                hkfVar2.C = z;
                                hkfVar2.A = i5;
                                hkfVar2.F = 13;
                                if (wu4Var.w(i6, i7, hkfVar2, strB6) == jc3Var2) {
                                    return jc3Var2;
                                }
                            }
                        }
                        strB5 = fmcVar3.a().b();
                        String strB11111 = fmcVar3.a().b();
                        hkfVar2.v = fmcVar3;
                        rudVar = this.f;
                        hkfVar2.w = rudVar;
                        hkfVar2.x = strB5;
                        hkfVar2.y = i6;
                        hkfVar2.z = i7;
                        hkfVar2.C = z;
                        hkfVar2.A = i5;
                        hkfVar2.B = i6;
                        hkfVar2.F = 14;
                        objK = wu4Var.k(i6, hkfVar2, strB11111);
                        if (objK == jc3Var2) {
                            return jc3Var2;
                        }
                        fmcVar4 = fmcVar3;
                        str2 = strB5;
                        objM3 = objK;
                        i8 = i6;
                        r10 = ja3Var3;
                        hkfVar2.v = fmcVar4;
                        hkfVar2.w = r10;
                        hkfVar2.x = r10;
                        hkfVar2.y = i6;
                        hkfVar2.z = i7;
                        hkfVar2.C = z;
                        hkfVar2.A = i5;
                        hkfVar2.F = 15;
                        if (rudVar.s(i8, hkfVar2, str2, (String) objM3) != jc3Var2) {
                            return jc3Var2;
                        }
                        i9 = i5;
                        z2 = z;
                        i10 = i7;
                        i11 = i6;
                        fmcVar5 = fmcVar4;
                        r11 = r10;
                        strB7 = fmcVar5.a().b();
                        String strB11112 = fmcVar5.a().b();
                        hkfVar2.v = fmcVar5;
                        hkfVar2.w = ateVar;
                        hkfVar2.x = strB7;
                        hkfVar2.y = i11;
                        hkfVar2.z = i10;
                        hkfVar2.C = z2;
                        hkfVar2.A = i9;
                        hkfVar2.F = 16;
                        objM3 = wu4Var.l(strB11112, hkfVar2);
                        r12 = r11;
                        if (objM3 == jc3Var2) {
                            return jc3Var2;
                        }
                        hkfVar2.v = fmcVar5;
                        hkfVar2.w = r12;
                        hkfVar2.x = r12;
                        hkfVar2.y = i11;
                        hkfVar2.z = i10;
                        hkfVar2.C = z2;
                        hkfVar2.A = i9;
                        hkfVar2.F = 17;
                        if (ateVar.P(strB7, (String) objM3, hkfVar2) != jc3Var2) {
                            return jc3Var2;
                        }
                        fmcVar2 = fmcVar5;
                        fmcVar2.a().getClass();
                        return woiVar;
                    }
                    String strB11113 = fmcVar6.a().b();
                    hkfVar2.v = fmcVar6;
                    hkfVar2.y = iIntValue;
                    hkfVar2.z = i;
                    hkfVar2.C = zJ0;
                    hkfVar2.A = iIntValue3;
                    hkfVar2.F = 9;
                    ja3Var2 = null;
                    i3 = i;
                    i4 = iIntValue;
                    objM1 = leg.M0(hkfVar2, new du4(strB11113, i4, i3, ja3Var2, (byte) 1), wu4Var.a, false, true);
                    if (objM1 != jc3Var2) {
                        objM1 = woiVar;
                    }
                    if (objM1 != jc3Var2) {
                        return jc3Var2;
                    }
                    fmcVar3 = fmcVar6;
                    i5 = iIntValue3;
                    z = zJ0;
                    i6 = i4;
                    i7 = i3;
                    strB4 = fmcVar3.a().b();
                    hkfVar2.v = fmcVar3;
                    hkfVar2.y = i6;
                    hkfVar2.z = i7;
                    hkfVar2.C = z;
                    hkfVar2.A = i5;
                    hkfVar2.F = 10;
                    if (ateVar.x(strB4, hkfVar2) == jc3Var2) {
                        return jc3Var2;
                    }
                    if (z) {
                        String strB11114 = fmcVar3.a().b();
                        hkfVar2.v = fmcVar3;
                        hkfVar2.y = i6;
                        hkfVar2.z = i7;
                        hkfVar2.C = z;
                        hkfVar2.A = i5;
                        hkfVar2.F = 11;
                        ja3Var3 = ja3Var2;
                        objM2 = leg.M0(hkfVar2, new du4(strB11114, i6, i7, ja3Var2, (byte) 12), wu4Var.a, false, true);
                        if (objM2 != jc3Var2) {
                            objM2 = woiVar;
                        }
                        if (objM2 == jc3Var2) {
                            return jc3Var2;
                        }
                    } else {
                        ja3Var3 = ja3Var2;
                        String strB11115 = fmcVar3.a().b();
                        hkfVar2.v = fmcVar3;
                        hkfVar2.y = i6;
                        hkfVar2.z = i7;
                        hkfVar2.C = z;
                        hkfVar2.A = i5;
                        hkfVar2.F = 12;
                        objM3 = wu4Var.m(i6, i7, hkfVar2, strB11115);
                        if (objM3 == jc3Var2) {
                            return jc3Var2;
                        }
                        num2 = (Integer) objM3;
                        if (num2 != null) {
                            iIntValue4 = num2.intValue();
                        } else {
                            iIntValue4 = 0;
                        }
                        if (iIntValue4 > 0) {
                            strB6 = fmcVar3.a().b();
                            hkfVar2.v = fmcVar3;
                            hkfVar2.y = i6;
                            hkfVar2.z = i7;
                            hkfVar2.C = z;
                            hkfVar2.A = i5;
                            hkfVar2.F = 13;
                            if (wu4Var.w(i6, i7, hkfVar2, strB6) == jc3Var2) {
                                return jc3Var2;
                            }
                        }
                    }
                    strB5 = fmcVar3.a().b();
                    String strB11116 = fmcVar3.a().b();
                    hkfVar2.v = fmcVar3;
                    rudVar = this.f;
                    hkfVar2.w = rudVar;
                    hkfVar2.x = strB5;
                    hkfVar2.y = i6;
                    hkfVar2.z = i7;
                    hkfVar2.C = z;
                    hkfVar2.A = i5;
                    hkfVar2.B = i6;
                    hkfVar2.F = 14;
                    objK = wu4Var.k(i6, hkfVar2, strB11116);
                    if (objK == jc3Var2) {
                        return jc3Var2;
                    }
                    fmcVar4 = fmcVar3;
                    str2 = strB5;
                    objM3 = objK;
                    i8 = i6;
                    r10 = ja3Var3;
                    hkfVar2.v = fmcVar4;
                    hkfVar2.w = r10;
                    hkfVar2.x = r10;
                    hkfVar2.y = i6;
                    hkfVar2.z = i7;
                    hkfVar2.C = z;
                    hkfVar2.A = i5;
                    hkfVar2.F = 15;
                    if (rudVar.s(i8, hkfVar2, str2, (String) objM3) != jc3Var2) {
                        return jc3Var2;
                    }
                    i9 = i5;
                    z2 = z;
                    i10 = i7;
                    i11 = i6;
                    fmcVar5 = fmcVar4;
                    r11 = r10;
                    strB7 = fmcVar5.a().b();
                    String strB11117 = fmcVar5.a().b();
                    hkfVar2.v = fmcVar5;
                    hkfVar2.w = ateVar;
                    hkfVar2.x = strB7;
                    hkfVar2.y = i11;
                    hkfVar2.z = i10;
                    hkfVar2.C = z2;
                    hkfVar2.A = i9;
                    hkfVar2.F = 16;
                    objM3 = wu4Var.l(strB11117, hkfVar2);
                    r12 = r11;
                    if (objM3 == jc3Var2) {
                        return jc3Var2;
                    }
                    hkfVar2.v = fmcVar5;
                    hkfVar2.w = r12;
                    hkfVar2.x = r12;
                    hkfVar2.y = i11;
                    hkfVar2.z = i10;
                    hkfVar2.C = z2;
                    hkfVar2.A = i9;
                    hkfVar2.F = 17;
                    if (ateVar.P(strB7, (String) objM3, hkfVar2) != jc3Var2) {
                        return jc3Var2;
                    }
                    fmcVar2 = fmcVar5;
                    fmcVar2.a().getClass();
                    return woiVar;
                }
                return woiVar;
            case 7:
                i5 = hkfVar2.A;
                z = hkfVar2.C;
                i7 = hkfVar2.z;
                i6 = hkfVar2.y;
                fmcVar3 = hkfVar2.v;
                d26.N(objM3);
                jc3Var2 = jc3Var3;
                strB3 = fmcVar3.a().b();
                hkfVar2.v = fmcVar3;
                hkfVar2.y = i6;
                hkfVar2.z = i7;
                hkfVar2.C = z;
                hkfVar2.A = i5;
                hkfVar2.F = 8;
                if (ateVar.f(1, hkfVar2, strB3) == jc3Var2) {
                    return jc3Var2;
                }
                ja3Var2 = null;
                if (z) {
                    String strB11118 = fmcVar3.a().b();
                    hkfVar2.v = fmcVar3;
                    hkfVar2.y = i6;
                    hkfVar2.z = i7;
                    hkfVar2.C = z;
                    hkfVar2.A = i5;
                    hkfVar2.F = 11;
                    ja3Var3 = ja3Var2;
                    objM2 = leg.M0(hkfVar2, new du4(strB11118, i6, i7, ja3Var2, (byte) 12), wu4Var.a, false, true);
                    if (objM2 != jc3Var2) {
                        objM2 = woiVar;
                    }
                    if (objM2 == jc3Var2) {
                        return jc3Var2;
                    }
                } else {
                    ja3Var3 = ja3Var2;
                    String strB11119 = fmcVar3.a().b();
                    hkfVar2.v = fmcVar3;
                    hkfVar2.y = i6;
                    hkfVar2.z = i7;
                    hkfVar2.C = z;
                    hkfVar2.A = i5;
                    hkfVar2.F = 12;
                    objM3 = wu4Var.m(i6, i7, hkfVar2, strB11119);
                    if (objM3 == jc3Var2) {
                        return jc3Var2;
                    }
                    num2 = (Integer) objM3;
                    if (num2 != null) {
                        iIntValue4 = num2.intValue();
                    } else {
                        iIntValue4 = 0;
                    }
                    if (iIntValue4 > 0) {
                        strB6 = fmcVar3.a().b();
                        hkfVar2.v = fmcVar3;
                        hkfVar2.y = i6;
                        hkfVar2.z = i7;
                        hkfVar2.C = z;
                        hkfVar2.A = i5;
                        hkfVar2.F = 13;
                        if (wu4Var.w(i6, i7, hkfVar2, strB6) == jc3Var2) {
                            return jc3Var2;
                        }
                    }
                }
                strB5 = fmcVar3.a().b();
                String strB111110 = fmcVar3.a().b();
                hkfVar2.v = fmcVar3;
                rudVar = this.f;
                hkfVar2.w = rudVar;
                hkfVar2.x = strB5;
                hkfVar2.y = i6;
                hkfVar2.z = i7;
                hkfVar2.C = z;
                hkfVar2.A = i5;
                hkfVar2.B = i6;
                hkfVar2.F = 14;
                objK = wu4Var.k(i6, hkfVar2, strB111110);
                if (objK == jc3Var2) {
                    return jc3Var2;
                }
                fmcVar4 = fmcVar3;
                str2 = strB5;
                objM3 = objK;
                i8 = i6;
                r10 = ja3Var3;
                hkfVar2.v = fmcVar4;
                hkfVar2.w = r10;
                hkfVar2.x = r10;
                hkfVar2.y = i6;
                hkfVar2.z = i7;
                hkfVar2.C = z;
                hkfVar2.A = i5;
                hkfVar2.F = 15;
                if (rudVar.s(i8, hkfVar2, str2, (String) objM3) != jc3Var2) {
                    return jc3Var2;
                }
                i9 = i5;
                z2 = z;
                i10 = i7;
                i11 = i6;
                fmcVar5 = fmcVar4;
                r11 = r10;
                strB7 = fmcVar5.a().b();
                String strB111111 = fmcVar5.a().b();
                hkfVar2.v = fmcVar5;
                hkfVar2.w = ateVar;
                hkfVar2.x = strB7;
                hkfVar2.y = i11;
                hkfVar2.z = i10;
                hkfVar2.C = z2;
                hkfVar2.A = i9;
                hkfVar2.F = 16;
                objM3 = wu4Var.l(strB111111, hkfVar2);
                r12 = r11;
                if (objM3 == jc3Var2) {
                    return jc3Var2;
                }
                hkfVar2.v = fmcVar5;
                hkfVar2.w = r12;
                hkfVar2.x = r12;
                hkfVar2.y = i11;
                hkfVar2.z = i10;
                hkfVar2.C = z2;
                hkfVar2.A = i9;
                hkfVar2.F = 17;
                if (ateVar.P(strB7, (String) objM3, hkfVar2) != jc3Var2) {
                    return jc3Var2;
                }
                fmcVar2 = fmcVar5;
                fmcVar2.a().getClass();
                return woiVar;
            case 8:
            case 10:
                i5 = hkfVar2.A;
                z = hkfVar2.C;
                i7 = hkfVar2.z;
                i6 = hkfVar2.y;
                fmcVar3 = hkfVar2.v;
                d26.N(objM3);
                jc3Var2 = jc3Var3;
                ja3Var2 = null;
                if (z) {
                    String strB111112 = fmcVar3.a().b();
                    hkfVar2.v = fmcVar3;
                    hkfVar2.y = i6;
                    hkfVar2.z = i7;
                    hkfVar2.C = z;
                    hkfVar2.A = i5;
                    hkfVar2.F = 11;
                    ja3Var3 = ja3Var2;
                    objM2 = leg.M0(hkfVar2, new du4(strB111112, i6, i7, ja3Var2, (byte) 12), wu4Var.a, false, true);
                    if (objM2 != jc3Var2) {
                        objM2 = woiVar;
                    }
                    if (objM2 == jc3Var2) {
                        return jc3Var2;
                    }
                } else {
                    ja3Var3 = ja3Var2;
                    String strB111113 = fmcVar3.a().b();
                    hkfVar2.v = fmcVar3;
                    hkfVar2.y = i6;
                    hkfVar2.z = i7;
                    hkfVar2.C = z;
                    hkfVar2.A = i5;
                    hkfVar2.F = 12;
                    objM3 = wu4Var.m(i6, i7, hkfVar2, strB111113);
                    if (objM3 == jc3Var2) {
                        return jc3Var2;
                    }
                    num2 = (Integer) objM3;
                    if (num2 != null) {
                        iIntValue4 = num2.intValue();
                    } else {
                        iIntValue4 = 0;
                    }
                    if (iIntValue4 > 0) {
                        strB6 = fmcVar3.a().b();
                        hkfVar2.v = fmcVar3;
                        hkfVar2.y = i6;
                        hkfVar2.z = i7;
                        hkfVar2.C = z;
                        hkfVar2.A = i5;
                        hkfVar2.F = 13;
                        if (wu4Var.w(i6, i7, hkfVar2, strB6) == jc3Var2) {
                            return jc3Var2;
                        }
                    }
                }
                strB5 = fmcVar3.a().b();
                String strB111114 = fmcVar3.a().b();
                hkfVar2.v = fmcVar3;
                rudVar = this.f;
                hkfVar2.w = rudVar;
                hkfVar2.x = strB5;
                hkfVar2.y = i6;
                hkfVar2.z = i7;
                hkfVar2.C = z;
                hkfVar2.A = i5;
                hkfVar2.B = i6;
                hkfVar2.F = 14;
                objK = wu4Var.k(i6, hkfVar2, strB111114);
                if (objK == jc3Var2) {
                    return jc3Var2;
                }
                fmcVar4 = fmcVar3;
                str2 = strB5;
                objM3 = objK;
                i8 = i6;
                r10 = ja3Var3;
                hkfVar2.v = fmcVar4;
                hkfVar2.w = r10;
                hkfVar2.x = r10;
                hkfVar2.y = i6;
                hkfVar2.z = i7;
                hkfVar2.C = z;
                hkfVar2.A = i5;
                hkfVar2.F = 15;
                if (rudVar.s(i8, hkfVar2, str2, (String) objM3) != jc3Var2) {
                    return jc3Var2;
                }
                i9 = i5;
                z2 = z;
                i10 = i7;
                i11 = i6;
                fmcVar5 = fmcVar4;
                r11 = r10;
                strB7 = fmcVar5.a().b();
                String strB111115 = fmcVar5.a().b();
                hkfVar2.v = fmcVar5;
                hkfVar2.w = ateVar;
                hkfVar2.x = strB7;
                hkfVar2.y = i11;
                hkfVar2.z = i10;
                hkfVar2.C = z2;
                hkfVar2.A = i9;
                hkfVar2.F = 16;
                objM3 = wu4Var.l(strB111115, hkfVar2);
                r12 = r11;
                if (objM3 == jc3Var2) {
                    return jc3Var2;
                }
                hkfVar2.v = fmcVar5;
                hkfVar2.w = r12;
                hkfVar2.x = r12;
                hkfVar2.y = i11;
                hkfVar2.z = i10;
                hkfVar2.C = z2;
                hkfVar2.A = i9;
                hkfVar2.F = 17;
                if (ateVar.P(strB7, (String) objM3, hkfVar2) != jc3Var2) {
                    return jc3Var2;
                }
                fmcVar2 = fmcVar5;
                fmcVar2.a().getClass();
                return woiVar;
            case 9:
                i5 = hkfVar2.A;
                z = hkfVar2.C;
                i7 = hkfVar2.z;
                i6 = hkfVar2.y;
                fmcVar3 = hkfVar2.v;
                d26.N(objM3);
                jc3Var2 = jc3Var3;
                ja3Var2 = null;
                strB4 = fmcVar3.a().b();
                hkfVar2.v = fmcVar3;
                hkfVar2.y = i6;
                hkfVar2.z = i7;
                hkfVar2.C = z;
                hkfVar2.A = i5;
                hkfVar2.F = 10;
                if (ateVar.x(strB4, hkfVar2) == jc3Var2) {
                    return jc3Var2;
                }
                if (z) {
                    String strB111116 = fmcVar3.a().b();
                    hkfVar2.v = fmcVar3;
                    hkfVar2.y = i6;
                    hkfVar2.z = i7;
                    hkfVar2.C = z;
                    hkfVar2.A = i5;
                    hkfVar2.F = 11;
                    ja3Var3 = ja3Var2;
                    objM2 = leg.M0(hkfVar2, new du4(strB111116, i6, i7, ja3Var2, (byte) 12), wu4Var.a, false, true);
                    if (objM2 != jc3Var2) {
                        objM2 = woiVar;
                    }
                    if (objM2 == jc3Var2) {
                        return jc3Var2;
                    }
                } else {
                    ja3Var3 = ja3Var2;
                    String strB111117 = fmcVar3.a().b();
                    hkfVar2.v = fmcVar3;
                    hkfVar2.y = i6;
                    hkfVar2.z = i7;
                    hkfVar2.C = z;
                    hkfVar2.A = i5;
                    hkfVar2.F = 12;
                    objM3 = wu4Var.m(i6, i7, hkfVar2, strB111117);
                    if (objM3 == jc3Var2) {
                        return jc3Var2;
                    }
                    num2 = (Integer) objM3;
                    if (num2 != null) {
                        iIntValue4 = num2.intValue();
                    } else {
                        iIntValue4 = 0;
                    }
                    if (iIntValue4 > 0) {
                        strB6 = fmcVar3.a().b();
                        hkfVar2.v = fmcVar3;
                        hkfVar2.y = i6;
                        hkfVar2.z = i7;
                        hkfVar2.C = z;
                        hkfVar2.A = i5;
                        hkfVar2.F = 13;
                        if (wu4Var.w(i6, i7, hkfVar2, strB6) == jc3Var2) {
                            return jc3Var2;
                        }
                    }
                }
                strB5 = fmcVar3.a().b();
                String strB111118 = fmcVar3.a().b();
                hkfVar2.v = fmcVar3;
                rudVar = this.f;
                hkfVar2.w = rudVar;
                hkfVar2.x = strB5;
                hkfVar2.y = i6;
                hkfVar2.z = i7;
                hkfVar2.C = z;
                hkfVar2.A = i5;
                hkfVar2.B = i6;
                hkfVar2.F = 14;
                objK = wu4Var.k(i6, hkfVar2, strB111118);
                if (objK == jc3Var2) {
                    return jc3Var2;
                }
                fmcVar4 = fmcVar3;
                str2 = strB5;
                objM3 = objK;
                i8 = i6;
                r10 = ja3Var3;
                hkfVar2.v = fmcVar4;
                hkfVar2.w = r10;
                hkfVar2.x = r10;
                hkfVar2.y = i6;
                hkfVar2.z = i7;
                hkfVar2.C = z;
                hkfVar2.A = i5;
                hkfVar2.F = 15;
                if (rudVar.s(i8, hkfVar2, str2, (String) objM3) != jc3Var2) {
                    return jc3Var2;
                }
                i9 = i5;
                z2 = z;
                i10 = i7;
                i11 = i6;
                fmcVar5 = fmcVar4;
                r11 = r10;
                strB7 = fmcVar5.a().b();
                String strB111119 = fmcVar5.a().b();
                hkfVar2.v = fmcVar5;
                hkfVar2.w = ateVar;
                hkfVar2.x = strB7;
                hkfVar2.y = i11;
                hkfVar2.z = i10;
                hkfVar2.C = z2;
                hkfVar2.A = i9;
                hkfVar2.F = 16;
                objM3 = wu4Var.l(strB111119, hkfVar2);
                r12 = r11;
                if (objM3 == jc3Var2) {
                    return jc3Var2;
                }
                hkfVar2.v = fmcVar5;
                hkfVar2.w = r12;
                hkfVar2.x = r12;
                hkfVar2.y = i11;
                hkfVar2.z = i10;
                hkfVar2.C = z2;
                hkfVar2.A = i9;
                hkfVar2.F = 17;
                if (ateVar.P(strB7, (String) objM3, hkfVar2) != jc3Var2) {
                    return jc3Var2;
                }
                fmcVar2 = fmcVar5;
                fmcVar2.a().getClass();
                return woiVar;
            case 11:
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                i5 = hkfVar2.A;
                z = hkfVar2.C;
                i7 = hkfVar2.z;
                i6 = hkfVar2.y;
                fmcVar3 = hkfVar2.v;
                d26.N(objM3);
                jc3Var2 = jc3Var3;
                ja3Var3 = null;
                strB5 = fmcVar3.a().b();
                String strB1111110 = fmcVar3.a().b();
                hkfVar2.v = fmcVar3;
                rudVar = this.f;
                hkfVar2.w = rudVar;
                hkfVar2.x = strB5;
                hkfVar2.y = i6;
                hkfVar2.z = i7;
                hkfVar2.C = z;
                hkfVar2.A = i5;
                hkfVar2.B = i6;
                hkfVar2.F = 14;
                objK = wu4Var.k(i6, hkfVar2, strB1111110);
                if (objK == jc3Var2) {
                    return jc3Var2;
                }
                fmcVar4 = fmcVar3;
                str2 = strB5;
                objM3 = objK;
                i8 = i6;
                r10 = ja3Var3;
                hkfVar2.v = fmcVar4;
                hkfVar2.w = r10;
                hkfVar2.x = r10;
                hkfVar2.y = i6;
                hkfVar2.z = i7;
                hkfVar2.C = z;
                hkfVar2.A = i5;
                hkfVar2.F = 15;
                if (rudVar.s(i8, hkfVar2, str2, (String) objM3) != jc3Var2) {
                    return jc3Var2;
                }
                i9 = i5;
                z2 = z;
                i10 = i7;
                i11 = i6;
                fmcVar5 = fmcVar4;
                r11 = r10;
                strB7 = fmcVar5.a().b();
                String strB1111111 = fmcVar5.a().b();
                hkfVar2.v = fmcVar5;
                hkfVar2.w = ateVar;
                hkfVar2.x = strB7;
                hkfVar2.y = i11;
                hkfVar2.z = i10;
                hkfVar2.C = z2;
                hkfVar2.A = i9;
                hkfVar2.F = 16;
                objM3 = wu4Var.l(strB1111111, hkfVar2);
                r12 = r11;
                if (objM3 == jc3Var2) {
                    return jc3Var2;
                }
                hkfVar2.v = fmcVar5;
                hkfVar2.w = r12;
                hkfVar2.x = r12;
                hkfVar2.y = i11;
                hkfVar2.z = i10;
                hkfVar2.C = z2;
                hkfVar2.A = i9;
                hkfVar2.F = 17;
                if (ateVar.P(strB7, (String) objM3, hkfVar2) != jc3Var2) {
                    return jc3Var2;
                }
                fmcVar2 = fmcVar5;
                fmcVar2.a().getClass();
                return woiVar;
            case 12:
                i5 = hkfVar2.A;
                z = hkfVar2.C;
                i7 = hkfVar2.z;
                i6 = hkfVar2.y;
                fmcVar3 = hkfVar2.v;
                d26.N(objM3);
                jc3Var2 = jc3Var3;
                ja3Var3 = null;
                num2 = (Integer) objM3;
                if (num2 != null) {
                    iIntValue4 = num2.intValue();
                } else {
                    iIntValue4 = 0;
                }
                if (iIntValue4 > 0) {
                    strB6 = fmcVar3.a().b();
                    hkfVar2.v = fmcVar3;
                    hkfVar2.y = i6;
                    hkfVar2.z = i7;
                    hkfVar2.C = z;
                    hkfVar2.A = i5;
                    hkfVar2.F = 13;
                    if (wu4Var.w(i6, i7, hkfVar2, strB6) == jc3Var2) {
                        return jc3Var2;
                    }
                }
                strB5 = fmcVar3.a().b();
                String strB1111112 = fmcVar3.a().b();
                hkfVar2.v = fmcVar3;
                rudVar = this.f;
                hkfVar2.w = rudVar;
                hkfVar2.x = strB5;
                hkfVar2.y = i6;
                hkfVar2.z = i7;
                hkfVar2.C = z;
                hkfVar2.A = i5;
                hkfVar2.B = i6;
                hkfVar2.F = 14;
                objK = wu4Var.k(i6, hkfVar2, strB1111112);
                if (objK == jc3Var2) {
                    return jc3Var2;
                }
                fmcVar4 = fmcVar3;
                str2 = strB5;
                objM3 = objK;
                i8 = i6;
                r10 = ja3Var3;
                hkfVar2.v = fmcVar4;
                hkfVar2.w = r10;
                hkfVar2.x = r10;
                hkfVar2.y = i6;
                hkfVar2.z = i7;
                hkfVar2.C = z;
                hkfVar2.A = i5;
                hkfVar2.F = 15;
                if (rudVar.s(i8, hkfVar2, str2, (String) objM3) != jc3Var2) {
                    return jc3Var2;
                }
                i9 = i5;
                z2 = z;
                i10 = i7;
                i11 = i6;
                fmcVar5 = fmcVar4;
                r11 = r10;
                strB7 = fmcVar5.a().b();
                String strB1111113 = fmcVar5.a().b();
                hkfVar2.v = fmcVar5;
                hkfVar2.w = ateVar;
                hkfVar2.x = strB7;
                hkfVar2.y = i11;
                hkfVar2.z = i10;
                hkfVar2.C = z2;
                hkfVar2.A = i9;
                hkfVar2.F = 16;
                objM3 = wu4Var.l(strB1111113, hkfVar2);
                r12 = r11;
                if (objM3 == jc3Var2) {
                    return jc3Var2;
                }
                hkfVar2.v = fmcVar5;
                hkfVar2.w = r12;
                hkfVar2.x = r12;
                hkfVar2.y = i11;
                hkfVar2.z = i10;
                hkfVar2.C = z2;
                hkfVar2.A = i9;
                hkfVar2.F = 17;
                if (ateVar.P(strB7, (String) objM3, hkfVar2) != jc3Var2) {
                    return jc3Var2;
                }
                fmcVar2 = fmcVar5;
                fmcVar2.a().getClass();
                return woiVar;
            case 14:
                i8 = hkfVar2.B;
                i5 = hkfVar2.A;
                z = hkfVar2.C;
                i7 = hkfVar2.z;
                i6 = hkfVar2.y;
                str2 = hkfVar2.x;
                rudVar = (rud) hkfVar2.w;
                fmc fmcVar9 = hkfVar2.v;
                d26.N(objM3);
                jc3Var2 = jc3Var3;
                fmcVar4 = fmcVar9;
                r10 = 0;
                hkfVar2.v = fmcVar4;
                hkfVar2.w = r10;
                hkfVar2.x = r10;
                hkfVar2.y = i6;
                hkfVar2.z = i7;
                hkfVar2.C = z;
                hkfVar2.A = i5;
                hkfVar2.F = 15;
                if (rudVar.s(i8, hkfVar2, str2, (String) objM3) != jc3Var2) {
                    return jc3Var2;
                }
                i9 = i5;
                z2 = z;
                i10 = i7;
                i11 = i6;
                fmcVar5 = fmcVar4;
                r11 = r10;
                strB7 = fmcVar5.a().b();
                String strB1111114 = fmcVar5.a().b();
                hkfVar2.v = fmcVar5;
                hkfVar2.w = ateVar;
                hkfVar2.x = strB7;
                hkfVar2.y = i11;
                hkfVar2.z = i10;
                hkfVar2.C = z2;
                hkfVar2.A = i9;
                hkfVar2.F = 16;
                objM3 = wu4Var.l(strB1111114, hkfVar2);
                r12 = r11;
                if (objM3 == jc3Var2) {
                    return jc3Var2;
                }
                hkfVar2.v = fmcVar5;
                hkfVar2.w = r12;
                hkfVar2.x = r12;
                hkfVar2.y = i11;
                hkfVar2.z = i10;
                hkfVar2.C = z2;
                hkfVar2.A = i9;
                hkfVar2.F = 17;
                if (ateVar.P(strB7, (String) objM3, hkfVar2) != jc3Var2) {
                    return jc3Var2;
                }
                fmcVar2 = fmcVar5;
                fmcVar2.a().getClass();
                return woiVar;
            case 15:
                i9 = hkfVar2.A;
                z2 = hkfVar2.C;
                i10 = hkfVar2.z;
                i11 = hkfVar2.y;
                fmc fmcVar10 = hkfVar2.v;
                d26.N(objM3);
                fmcVar5 = fmcVar10;
                jc3Var2 = jc3Var3;
                r11 = 0;
                strB7 = fmcVar5.a().b();
                String strB1111115 = fmcVar5.a().b();
                hkfVar2.v = fmcVar5;
                hkfVar2.w = ateVar;
                hkfVar2.x = strB7;
                hkfVar2.y = i11;
                hkfVar2.z = i10;
                hkfVar2.C = z2;
                hkfVar2.A = i9;
                hkfVar2.F = 16;
                objM3 = wu4Var.l(strB1111115, hkfVar2);
                r12 = r11;
                if (objM3 == jc3Var2) {
                    return jc3Var2;
                }
                hkfVar2.v = fmcVar5;
                hkfVar2.w = r12;
                hkfVar2.x = r12;
                hkfVar2.y = i11;
                hkfVar2.z = i10;
                hkfVar2.C = z2;
                hkfVar2.A = i9;
                hkfVar2.F = 17;
                if (ateVar.P(strB7, (String) objM3, hkfVar2) != jc3Var2) {
                    return jc3Var2;
                }
                fmcVar2 = fmcVar5;
                fmcVar2.a().getClass();
                return woiVar;
            case 16:
                i9 = hkfVar2.A;
                z2 = hkfVar2.C;
                i10 = hkfVar2.z;
                i11 = hkfVar2.y;
                strB7 = hkfVar2.x;
                ateVar = (ate) hkfVar2.w;
                fmcVar5 = hkfVar2.v;
                d26.N(objM3);
                jc3Var2 = jc3Var3;
                r12 = 0;
                hkfVar2.v = fmcVar5;
                hkfVar2.w = r12;
                hkfVar2.x = r12;
                hkfVar2.y = i11;
                hkfVar2.z = i10;
                hkfVar2.C = z2;
                hkfVar2.A = i9;
                hkfVar2.F = 17;
                if (ateVar.P(strB7, (String) objM3, hkfVar2) != jc3Var2) {
                    return jc3Var2;
                }
                fmcVar2 = fmcVar5;
                fmcVar2.a().getClass();
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0120  */
    /* JADX WARN: Code duplicated, block: B:52:0x015c  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a7 A[EDGE_INSN: B:56:0x01a7->B:57:0x01b0 BREAK  A[LOOP:0: B:43:0x011a->B:75:0x011a]] */
    /* JADX WARN: Code duplicated, block: B:59:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:61:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:66:0x0200  */
    /* JADX WARN: Code duplicated, block: B:70:0x021f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x016a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v9, types: [fmc, java.util.ArrayList, java.util.Iterator, java.util.List, java.util.Set] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [fmc, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r30v0, types: [jkf] */
    /* JADX WARN: Type inference failed for: r8v0, types: [w1j] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x01eb -> B:62:0x01ec). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:72:0x0152
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object D(java.util.List r31, long r32, defpackage.la3 r34) {
        /*
            Method dump skipped, instruction units count: 545
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkf.D(java.util.List, long, la3):java.lang.Object");
    }

    public final Object a(List list, la3 la3Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fmc fmcVar = (fmc) it.next();
            String str = fmcVar.a().j() == wh9.t ? "movie" : "show";
            Long lJ0 = edg.J0(fmcVar.a().b());
            yqf yqfVar = lJ0 != null ? new yqf(str, lJ0.longValue()) : null;
            if (yqfVar != null) {
                arrayList.add(yqfVar);
            }
        }
        bm2 bm2Var = this.a.a;
        return bm2Var.e(qo6.c, "sync/watched", new nu(arrayList, (byte) 11), new dff(bm2Var, (byte) 13), la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:46:0x0115  */
    /* JADX WARN: Code duplicated, block: B:53:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:? A[LOOP:0: B:44:0x010f->B:55:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00f0 -> B:44:0x010f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(java.util.List r12, defpackage.la3 r13) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkf.b(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ghe gheVar, la3 la3Var) throws Throwable {
        ljf ljfVar;
        ghe gheVar2;
        v4a v4aVar;
        Throwable th;
        v4a v4aVar2;
        if (la3Var instanceof ljf) {
            ljfVar = (ljf) la3Var;
            int i = ljfVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ljfVar.z = i - Integer.MIN_VALUE;
            } else {
                ljfVar = new ljf(this, la3Var);
            }
        } else {
            ljfVar = new ljf(this, la3Var);
        }
        Object objE = ljfVar.x;
        int i2 = ljfVar.z;
        Object obj = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objE);
                ljfVar.v = gheVar;
                v4a v4aVar3 = this.p;
                ljfVar.w = v4aVar3;
                ljfVar.z = 1;
                if (v4aVar3.c(ljfVar) != obj) {
                    gheVar2 = gheVar;
                    v4aVar = v4aVar3;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v4aVar2 = ljfVar.w;
                try {
                    d26.N(objE);
                    ijf ijfVar = (ijf) objE;
                    v4aVar2.g(null);
                    return ijfVar;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            v4aVar = ljfVar.w;
            gheVar2 = ljfVar.v;
            d26.N(objE);
            ljfVar.v = null;
            ljfVar.w = v4aVar;
            ljfVar.z = 2;
            objE = e(gheVar2, ljfVar);
            if (objE != obj) {
                v4aVar2 = v4aVar;
                ijf ijfVar2 = (ijf) objE;
                v4aVar2.g(null);
                return ijfVar2;
            }
            return obj;
        } catch (Throwable th3) {
            v4a v4aVar4 = v4aVar;
            th = th3;
            v4aVar2 = v4aVar4;
            v4aVar2.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:77:0x0212  */
    /* JADX WARN: Code duplicated, block: B:79:0x0226  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x01be -> B:69:0x01c7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x01f1 -> B:75:0x01f6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(defpackage.ghe r26, defpackage.la3 r27) {
        /*
            Method dump skipped, instruction units count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkf.e(ghe, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:160:0x0450 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:? A[LOOP:3: B:99:0x02d7->B:162:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:98:0x02ae  */
    /* JADX WARN: Type inference failed for: r8v12, types: [de6, dlc, java.util.Iterator, java.util.Set] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x012e -> B:36:0x0130). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x02ae -> B:99:0x02d7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(int r21, boolean r22, defpackage.nrf r23, java.util.List r24, defpackage.dlc r25, defpackage.de6 r26, defpackage.la3 r27) {
        /*
            Method dump skipped, instruction units count: 1117
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkf.f(int, boolean, nrf, java.util.List, dlc, de6, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01db  */
    /* JADX WARN: Code duplicated, block: B:103:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:105:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:108:0x0208  */
    /* JADX WARN: Code duplicated, block: B:113:0x0225  */
    /* JADX WARN: Code duplicated, block: B:115:0x0232  */
    /* JADX WARN: Code duplicated, block: B:116:0x0237  */
    /* JADX WARN: Code duplicated, block: B:119:0x0250  */
    /* JADX WARN: Code duplicated, block: B:121:0x0259  */
    /* JADX WARN: Code duplicated, block: B:124:0x0268  */
    /* JADX WARN: Code duplicated, block: B:125:0x026d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0270  */
    /* JADX WARN: Code duplicated, block: B:128:0x0275  */
    /* JADX WARN: Code duplicated, block: B:130:0x0278  */
    /* JADX WARN: Code duplicated, block: B:132:0x027b  */
    /* JADX WARN: Code duplicated, block: B:133:0x0280  */
    /* JADX WARN: Code duplicated, block: B:135:0x0283  */
    /* JADX WARN: Code duplicated, block: B:138:0x028a  */
    /* JADX WARN: Code duplicated, block: B:139:0x028f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0292  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:150:0x02dd A[LOOP:4: B:149:0x02db->B:150:0x02dd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:154:0x0304  */
    /* JADX WARN: Code duplicated, block: B:159:0x0328  */
    /* JADX WARN: Code duplicated, block: B:161:0x0337  */
    /* JADX WARN: Code duplicated, block: B:164:0x034c A[LOOP:2: B:162:0x0346->B:164:0x034c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:168:0x036e  */
    /* JADX WARN: Code duplicated, block: B:173:0x0396  */
    /* JADX WARN: Code duplicated, block: B:181:0x038f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[LOOP:0: B:166:0x0368->B:183:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x038f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:? A[LOOP:1: B:152:0x02fe->B:187:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x02c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x02c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x021b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0119 A[PHI: r0 r2
      0x0119: PHI (r0v1 pbd) = (r0v0 pbd), (r0v0 pbd), (r0v11 pbd) binds: [B:23:0x008f, B:51:0x0117, B:21:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0119: PHI (r2v1 java.util.List) = (r2v0 java.util.List), (r2v0 java.util.List), (r2v6 java.util.List) binds: [B:23:0x008f, B:51:0x0117, B:21:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x012a  */
    /* JADX WARN: Code duplicated, block: B:60:0x014c  */
    /* JADX WARN: Code duplicated, block: B:76:0x018e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0196  */
    /* JADX WARN: Code duplicated, block: B:79:0x0198  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:92:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d6  */
    public final Object g(pbd pbdVar, List list, la3 la3Var) {
        ojf ojfVar;
        Set setI;
        nrf nrfVarB;
        List list2;
        pbd pbdVar2;
        ArrayList arrayList;
        j1d j1dVar;
        pbd pbdVar3;
        j1d j1dVar2;
        List list3;
        Object acdVar;
        j1d j1dVar3;
        boolean z;
        pbd pbdVar4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        jc3 jc3Var;
        hjf hjfVar;
        erf erfVar;
        nrf nrfVarB2;
        j1d j1dVar4;
        ArrayList arrayList4;
        pbd pbdVar5;
        erf erfVar2;
        nrf nrfVarB3;
        Object objF;
        j1d j1dVar5;
        Object obj;
        pbd pbdVar6;
        boolean z2;
        boolean z3;
        erf erfVar3;
        nrf nrfVarB4;
        List listC;
        List listB;
        List listA;
        Set setI2;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int size;
        int i;
        ArrayList arrayList7;
        int size2;
        int i2;
        Iterator it;
        hjf hjfVar2;
        List list4;
        j1d j1dVar6;
        Object obj2;
        ArrayList arrayList8;
        Iterator it2;
        Iterator it3;
        List list5;
        List list6;
        jkf jkfVar = this;
        pbd pbdVar7 = pbdVar;
        List list7 = list;
        if (la3Var instanceof ojf) {
            ojfVar = (ojf) la3Var;
            int i3 = ojfVar.F;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ojfVar.F = i3 - Integer.MIN_VALUE;
            } else {
                ojfVar = new ojf(jkfVar, la3Var);
            }
        } else {
            ojfVar = new ojf(jkfVar, la3Var);
        }
        ojf ojfVar2 = ojfVar;
        Object objF2 = ojfVar2.D;
        int i4 = ojfVar2.F;
        utg utgVar = jkfVar.d;
        List list8 = mp4.q;
        jc3 jc3Var2 = jc3.q;
        switch (i4) {
            case 0:
                d26.N(objF2);
                if (pbdVar7.a()) {
                    erf erfVar4 = (erf) pbdVar7.d;
                    if (erfVar4 == null || (nrfVarB = erfVar4.b()) == null) {
                        setI = null;
                    } else {
                        List listC2 = nrfVarB.c();
                        if (listC2 == null) {
                            listC2 = list8;
                        }
                        List listB2 = nrfVarB.b();
                        if (listB2 == null) {
                            listB2 = list8;
                        }
                        ArrayList arrayListF1 = ql2.f1(listC2, listB2);
                        List listA2 = nrfVarB.a();
                        if (listA2 == null) {
                            listA2 = list8;
                        }
                        setI = z6e.I(ql2.f1(arrayListF1, listA2));
                    }
                    if (setI == null) {
                        setI = tp4.q;
                    }
                    ArrayList arrayList9 = new ArrayList(rl2.t0(list7, 10));
                    Iterator it4 = list7.iterator();
                    while (it4.hasNext()) {
                        arrayList9.add(((fmc) it4.next()).a());
                    }
                    ArrayList arrayList10 = new ArrayList();
                    int size3 = arrayList9.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList9.get(i5);
                        i5++;
                        if (!setI.contains(((vtg) obj3).b())) {
                            arrayList10.add(obj3);
                        }
                    }
                    ojfVar2.v = pbdVar7;
                    ojfVar2.w = list7;
                    ojfVar2.x = null;
                    ojfVar2.F = 1;
                    if (q7b.Y(jkfVar.i, arrayList10, ojfVar2) != jc3Var2) {
                        list2 = list7;
                        pbdVar2 = pbdVar7;
                        arrayList = new ArrayList();
                        for (Object obj4 : list2) {
                            if (((fmc) obj4).a().j() == wh9.t) {
                                arrayList.add(obj4);
                            }
                        }
                        j1dVar = new j1d();
                        if (pbdVar2.a()) {
                        }
                        j1dVar3 = j1dVar;
                        z = false;
                        list3 = list2;
                        pbdVar4 = pbdVar2;
                        arrayList2 = arrayList;
                        if (!z) {
                            int i6 = pbdVar4.a;
                            boolean zA = pbdVar4.a();
                            erfVar2 = (erf) pbdVar4.d;
                            if (erfVar2 != null) {
                                nrfVarB3 = erfVar2.b();
                            } else {
                                nrfVarB3 = null;
                            }
                            ojfVar2.v = null;
                            ojfVar2.w = null;
                            ojfVar2.x = null;
                            ojfVar2.y = null;
                            ojfVar2.C = z;
                            ojfVar2.F = 3;
                            objF = jkfVar.f(i6, zA, nrfVarB3, list3, null, null, ojfVar2);
                            if (objF == jc3Var2) {
                                return jc3Var2;
                            }
                            return objF;
                        }
                        arrayList3 = new ArrayList();
                        for (Object obj5 : list3) {
                            if (((fmc) obj5).a().j() != wh9.t) {
                                arrayList3.add(obj5);
                            }
                        }
                        if (arrayList3.isEmpty()) {
                            jc3Var = jc3Var2;
                            jkfVar = this;
                            hjfVar = new hjf(0, 0);
                        } else {
                            int i7 = pbdVar4.a;
                            boolean zA2 = pbdVar4.a();
                            erfVar = (erf) pbdVar4.d;
                            if (erfVar != null) {
                                nrfVarB2 = erfVar.b();
                            } else {
                                nrfVarB2 = null;
                            }
                            ojfVar2.v = pbdVar4;
                            ojfVar2.w = null;
                            ojfVar2.x = arrayList2;
                            ojfVar2.y = j1dVar3;
                            ojfVar2.C = z;
                            ojfVar2.F = 4;
                            jc3Var = jc3Var2;
                            jkfVar = this;
                            objF2 = jkfVar.f(i7, zA2, nrfVarB2, arrayList3, null, null, ojfVar2);
                            if (objF2 != jc3Var) {
                                return jc3Var;
                            }
                            j1dVar4 = j1dVar3;
                            arrayList4 = arrayList2;
                            pbdVar5 = pbdVar4;
                            hjfVar = (hjf) objF2;
                            j1dVar3 = j1dVar4;
                            arrayList2 = arrayList4;
                            pbdVar4 = pbdVar5;
                        }
                        erfVar3 = (erf) pbdVar4.d;
                        if (erfVar3 != null) {
                            nrfVarB4 = erfVar3.b();
                        } else {
                            nrfVarB4 = null;
                        }
                        if (nrfVarB4 != null) {
                            listC = nrfVarB4.c();
                        } else {
                            listC = null;
                        }
                        if (listC == null) {
                            listC = list8;
                        }
                        if (nrfVarB4 != null) {
                            listB = nrfVarB4.b();
                        } else {
                            listB = null;
                        }
                        if (listB == null) {
                            listB = list8;
                        }
                        ArrayList arrayListF2 = ql2.f1(listC, listB);
                        if (nrfVarB4 != null) {
                            listA = nrfVarB4.a();
                        } else {
                            listA = null;
                        }
                        if (listA != null) {
                            list8 = listA;
                        }
                        setI2 = z6e.I(ql2.f1(arrayListF2, list8));
                        arrayList5 = new ArrayList();
                        arrayList6 = new ArrayList();
                        size = arrayList2.size();
                        i = 0;
                        while (i < size) {
                            obj2 = arrayList2.get(i);
                            i++;
                            if (setI2.contains(((fmc) obj2).a().b())) {
                                arrayList5.add(obj2);
                            } else {
                                arrayList6.add(obj2);
                            }
                        }
                        arrayList7 = new ArrayList(rl2.t0(arrayList5, 10));
                        size2 = arrayList5.size();
                        i2 = 0;
                        while (i2 < size2) {
                            Object obj6 = arrayList5.get(i2);
                            i2++;
                            bjb.x(((fmc) obj6).a().g(), arrayList7);
                        }
                        it = ql2.D0(arrayList7, 900).iterator();
                        hjfVar2 = hjfVar;
                        list4 = arrayList6;
                        j1dVar6 = j1dVar3;
                        while (it.hasNext()) {
                            list5 = (List) it.next();
                            ojfVar2.v = null;
                            ojfVar2.w = null;
                            ojfVar2.x = null;
                            ojfVar2.y = j1dVar6;
                            ojfVar2.z = hjfVar2;
                            ojfVar2.A = list4;
                            ojfVar2.B = it;
                            ojfVar2.C = z;
                            ojfVar2.F = 5;
                            if (utgVar.e(list5, ojfVar2) == jc3Var) {
                                return jc3Var;
                            }
                        }
                        if (j1dVar6.q) {
                            return new hjf(hjfVar2.c(), hjfVar2.a(), true);
                        }
                        arrayList8 = new ArrayList(rl2.t0(list4, 10));
                        it2 = list4.iterator();
                        while (it2.hasNext()) {
                            bjb.x(((fmc) it2.next()).a().g(), arrayList8);
                        }
                        it3 = ql2.D0(arrayList8, 900).iterator();
                    }
                    return jc3Var2;
                }
                list2 = list7;
                pbdVar2 = pbdVar7;
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (((fmc) obj4).a().j() == wh9.t) {
                        arrayList.add(obj4);
                    }
                }
                j1dVar = new j1d();
                if (pbdVar2.a() || arrayList.isEmpty()) {
                    j1dVar3 = j1dVar;
                    z = false;
                    list3 = list2;
                } else {
                    try {
                        vof vofVar = jkfVar.a;
                        jkfVar.c.getClass();
                        l3f l3fVarB = ylf.b("completed", arrayList);
                        ojfVar2.v = pbdVar2;
                        ojfVar2.w = list2;
                        ojfVar2.x = arrayList;
                        ojfVar2.y = j1dVar;
                        ojfVar2.F = 2;
                        Object objA = vofVar.a(l3fVarB, ojfVar2);
                        if (objA != jc3Var2) {
                            pbdVar3 = pbdVar2;
                            j1dVar2 = j1dVar;
                            list3 = list2;
                            objF2 = objA;
                            acdVar = (pbd) objF2;
                            j1dVar5 = j1dVar2;
                            pbdVar2 = pbdVar3;
                            if (!(acdVar instanceof acd)) {
                                pbdVar6 = (pbd) acdVar;
                                if (pbdVar6.a == 429) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                j1dVar5.q = z2;
                                if (!pbdVar6.a() || pbdVar6.a == 404) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                acdVar = Boolean.valueOf(z3);
                            }
                            obj = Boolean.TRUE;
                            if (acdVar instanceof acd) {
                                acdVar = obj;
                            }
                            if (((Boolean) acdVar).booleanValue()) {
                                j1dVar3 = j1dVar5;
                                z = true;
                            } else {
                                list2 = list3;
                                j1dVar = j1dVar5;
                                j1dVar3 = j1dVar;
                                z = false;
                                list3 = list2;
                            }
                        }
                        return jc3Var2;
                    } catch (Throwable th) {
                        th = th;
                        pbdVar3 = pbdVar2;
                        j1dVar2 = j1dVar;
                        list3 = list2;
                        acdVar = new acd(th);
                    }
                }
                pbdVar4 = pbdVar2;
                arrayList2 = arrayList;
                if (!z) {
                    int i8 = pbdVar4.a;
                    boolean zA3 = pbdVar4.a();
                    erfVar2 = (erf) pbdVar4.d;
                    if (erfVar2 != null) {
                        nrfVarB3 = erfVar2.b();
                    } else {
                        nrfVarB3 = null;
                    }
                    ojfVar2.v = null;
                    ojfVar2.w = null;
                    ojfVar2.x = null;
                    ojfVar2.y = null;
                    ojfVar2.C = z;
                    ojfVar2.F = 3;
                    objF = jkfVar.f(i8, zA3, nrfVarB3, list3, null, null, ojfVar2);
                    if (objF == jc3Var2) {
                        return jc3Var2;
                    }
                    return objF;
                }
                arrayList3 = new ArrayList();
                while (r3.hasNext()) {
                    if (((fmc) obj5).a().j() != wh9.t) {
                        arrayList3.add(obj5);
                    }
                }
                if (arrayList3.isEmpty()) {
                    int i9 = pbdVar4.a;
                    boolean zA4 = pbdVar4.a();
                    erfVar = (erf) pbdVar4.d;
                    if (erfVar != null) {
                        nrfVarB2 = erfVar.b();
                    } else {
                        nrfVarB2 = null;
                    }
                    ojfVar2.v = pbdVar4;
                    ojfVar2.w = null;
                    ojfVar2.x = arrayList2;
                    ojfVar2.y = j1dVar3;
                    ojfVar2.C = z;
                    ojfVar2.F = 4;
                    jc3Var = jc3Var2;
                    jkfVar = this;
                    objF2 = jkfVar.f(i9, zA4, nrfVarB2, arrayList3, null, null, ojfVar2);
                    if (objF2 != jc3Var) {
                        return jc3Var;
                    }
                    j1dVar4 = j1dVar3;
                    arrayList4 = arrayList2;
                    pbdVar5 = pbdVar4;
                    hjfVar = (hjf) objF2;
                    j1dVar3 = j1dVar4;
                    arrayList2 = arrayList4;
                    pbdVar4 = pbdVar5;
                } else {
                    jc3Var = jc3Var2;
                    jkfVar = this;
                    hjfVar = new hjf(0, 0);
                }
                erfVar3 = (erf) pbdVar4.d;
                if (erfVar3 != null) {
                    nrfVarB4 = erfVar3.b();
                } else {
                    nrfVarB4 = null;
                }
                if (nrfVarB4 != null) {
                    listC = nrfVarB4.c();
                } else {
                    listC = null;
                }
                if (listC == null) {
                    listC = list8;
                }
                if (nrfVarB4 != null) {
                    listB = nrfVarB4.b();
                } else {
                    listB = null;
                }
                if (listB == null) {
                    listB = list8;
                }
                ArrayList arrayListF3 = ql2.f1(listC, listB);
                if (nrfVarB4 != null) {
                    listA = nrfVarB4.a();
                } else {
                    listA = null;
                }
                if (listA != null) {
                    list8 = listA;
                }
                setI2 = z6e.I(ql2.f1(arrayListF3, list8));
                arrayList5 = new ArrayList();
                arrayList6 = new ArrayList();
                size = arrayList2.size();
                i = 0;
                while (i < size) {
                    obj2 = arrayList2.get(i);
                    i++;
                    if (setI2.contains(((fmc) obj2).a().b())) {
                        arrayList5.add(obj2);
                    } else {
                        arrayList6.add(obj2);
                    }
                }
                arrayList7 = new ArrayList(rl2.t0(arrayList5, 10));
                size2 = arrayList5.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj7 = arrayList5.get(i2);
                    i2++;
                    bjb.x(((fmc) obj7).a().g(), arrayList7);
                }
                it = ql2.D0(arrayList7, 900).iterator();
                hjfVar2 = hjfVar;
                list4 = arrayList6;
                j1dVar6 = j1dVar3;
                while (it.hasNext()) {
                    list5 = (List) it.next();
                    ojfVar2.v = null;
                    ojfVar2.w = null;
                    ojfVar2.x = null;
                    ojfVar2.y = j1dVar6;
                    ojfVar2.z = hjfVar2;
                    ojfVar2.A = list4;
                    ojfVar2.B = it;
                    ojfVar2.C = z;
                    ojfVar2.F = 5;
                    if (utgVar.e(list5, ojfVar2) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (j1dVar6.q) {
                    return new hjf(hjfVar2.c(), hjfVar2.a(), true);
                }
                arrayList8 = new ArrayList(rl2.t0(list4, 10));
                it2 = list4.iterator();
                while (it2.hasNext()) {
                    bjb.x(((fmc) it2.next()).a().g(), arrayList8);
                }
                it3 = ql2.D0(arrayList8, 900).iterator();
                while (it3.hasNext()) {
                    list6 = (List) it3.next();
                    ojfVar2.v = null;
                    ojfVar2.w = null;
                    ojfVar2.x = null;
                    ojfVar2.y = null;
                    ojfVar2.z = hjfVar2;
                    ojfVar2.A = list4;
                    ojfVar2.B = it3;
                    ojfVar2.C = z;
                    ojfVar2.F = 6;
                    if (utgVar.w(ojfVar2, "Simkl completed transition failed", list6) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (!list4.isEmpty()) {
                    leg.X0(jkfVar.o.a, null, tb2.k(list4.size(), "Movie completed transition failed — re-queued ", " entries for retry"), false);
                }
                return new hjf(hjfVar2.c(), list4.size() + hjfVar2.a());
            case 1:
                List list9 = ojfVar2.w;
                pbd pbdVar8 = ojfVar2.v;
                d26.N(objF2);
                list7 = list9;
                pbdVar7 = pbdVar8;
                list2 = list7;
                pbdVar2 = pbdVar7;
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (((fmc) obj4).a().j() == wh9.t) {
                        arrayList.add(obj4);
                    }
                }
                j1dVar = new j1d();
                if (pbdVar2.a()) {
                    break;
                }
                j1dVar3 = j1dVar;
                z = false;
                list3 = list2;
                pbdVar4 = pbdVar2;
                arrayList2 = arrayList;
                if (!z) {
                    int i10 = pbdVar4.a;
                    boolean zA5 = pbdVar4.a();
                    erfVar2 = (erf) pbdVar4.d;
                    if (erfVar2 != null) {
                        nrfVarB3 = erfVar2.b();
                    } else {
                        nrfVarB3 = null;
                    }
                    ojfVar2.v = null;
                    ojfVar2.w = null;
                    ojfVar2.x = null;
                    ojfVar2.y = null;
                    ojfVar2.C = z;
                    ojfVar2.F = 3;
                    objF = jkfVar.f(i10, zA5, nrfVarB3, list3, null, null, ojfVar2);
                    if (objF == jc3Var2) {
                        return jc3Var2;
                    }
                    return objF;
                }
                arrayList3 = new ArrayList();
                while (r3.hasNext()) {
                    if (((fmc) obj5).a().j() != wh9.t) {
                        arrayList3.add(obj5);
                    }
                }
                if (arrayList3.isEmpty()) {
                    int i11 = pbdVar4.a;
                    boolean zA6 = pbdVar4.a();
                    erfVar = (erf) pbdVar4.d;
                    if (erfVar != null) {
                        nrfVarB2 = erfVar.b();
                    } else {
                        nrfVarB2 = null;
                    }
                    ojfVar2.v = pbdVar4;
                    ojfVar2.w = null;
                    ojfVar2.x = arrayList2;
                    ojfVar2.y = j1dVar3;
                    ojfVar2.C = z;
                    ojfVar2.F = 4;
                    jc3Var = jc3Var2;
                    jkfVar = this;
                    objF2 = jkfVar.f(i11, zA6, nrfVarB2, arrayList3, null, null, ojfVar2);
                    if (objF2 != jc3Var) {
                        return jc3Var;
                    }
                    j1dVar4 = j1dVar3;
                    arrayList4 = arrayList2;
                    pbdVar5 = pbdVar4;
                    hjfVar = (hjf) objF2;
                    j1dVar3 = j1dVar4;
                    arrayList2 = arrayList4;
                    pbdVar4 = pbdVar5;
                } else {
                    jc3Var = jc3Var2;
                    jkfVar = this;
                    hjfVar = new hjf(0, 0);
                }
                erfVar3 = (erf) pbdVar4.d;
                if (erfVar3 != null) {
                    nrfVarB4 = erfVar3.b();
                } else {
                    nrfVarB4 = null;
                }
                if (nrfVarB4 != null) {
                    listC = nrfVarB4.c();
                } else {
                    listC = null;
                }
                if (listC == null) {
                    listC = list8;
                }
                if (nrfVarB4 != null) {
                    listB = nrfVarB4.b();
                } else {
                    listB = null;
                }
                if (listB == null) {
                    listB = list8;
                }
                ArrayList arrayListF4 = ql2.f1(listC, listB);
                if (nrfVarB4 != null) {
                    listA = nrfVarB4.a();
                } else {
                    listA = null;
                }
                if (listA != null) {
                    list8 = listA;
                }
                setI2 = z6e.I(ql2.f1(arrayListF4, list8));
                arrayList5 = new ArrayList();
                arrayList6 = new ArrayList();
                size = arrayList2.size();
                i = 0;
                while (i < size) {
                    obj2 = arrayList2.get(i);
                    i++;
                    if (setI2.contains(((fmc) obj2).a().b())) {
                        arrayList5.add(obj2);
                    } else {
                        arrayList6.add(obj2);
                    }
                }
                arrayList7 = new ArrayList(rl2.t0(arrayList5, 10));
                size2 = arrayList5.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj8 = arrayList5.get(i2);
                    i2++;
                    bjb.x(((fmc) obj8).a().g(), arrayList7);
                }
                it = ql2.D0(arrayList7, 900).iterator();
                hjfVar2 = hjfVar;
                list4 = arrayList6;
                j1dVar6 = j1dVar3;
                while (it.hasNext()) {
                    list5 = (List) it.next();
                    ojfVar2.v = null;
                    ojfVar2.w = null;
                    ojfVar2.x = null;
                    ojfVar2.y = j1dVar6;
                    ojfVar2.z = hjfVar2;
                    ojfVar2.A = list4;
                    ojfVar2.B = it;
                    ojfVar2.C = z;
                    ojfVar2.F = 5;
                    if (utgVar.e(list5, ojfVar2) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (j1dVar6.q) {
                    return new hjf(hjfVar2.c(), hjfVar2.a(), true);
                }
                arrayList8 = new ArrayList(rl2.t0(list4, 10));
                it2 = list4.iterator();
                while (it2.hasNext()) {
                    bjb.x(((fmc) it2.next()).a().g(), arrayList8);
                }
                it3 = ql2.D0(arrayList8, 900).iterator();
                while (it3.hasNext()) {
                    list6 = (List) it3.next();
                    ojfVar2.v = null;
                    ojfVar2.w = null;
                    ojfVar2.x = null;
                    ojfVar2.y = null;
                    ojfVar2.z = hjfVar2;
                    ojfVar2.A = list4;
                    ojfVar2.B = it3;
                    ojfVar2.C = z;
                    ojfVar2.F = 6;
                    if (utgVar.w(ojfVar2, "Simkl completed transition failed", list6) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (!list4.isEmpty()) {
                    leg.X0(jkfVar.o.a, null, tb2.k(list4.size(), "Movie completed transition failed — re-queued ", " entries for retry"), false);
                }
                return new hjf(hjfVar2.c(), list4.size() + hjfVar2.a());
            case 2:
                j1dVar2 = ojfVar2.y;
                arrayList = ojfVar2.x;
                list3 = ojfVar2.w;
                pbdVar3 = ojfVar2.v;
                try {
                    d26.N(objF2);
                    acdVar = (pbd) objF2;
                    break;
                } catch (Throwable th2) {
                    th = th2;
                    acdVar = new acd(th);
                }
                j1dVar5 = j1dVar2;
                pbdVar2 = pbdVar3;
                if (!(acdVar instanceof acd)) {
                    pbdVar6 = (pbd) acdVar;
                    if (pbdVar6.a == 429) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    j1dVar5.q = z2;
                    if (pbdVar6.a()) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    acdVar = Boolean.valueOf(z3);
                }
                obj = Boolean.TRUE;
                if (acdVar instanceof acd) {
                    acdVar = obj;
                }
                if (((Boolean) acdVar).booleanValue()) {
                    j1dVar3 = j1dVar5;
                    z = true;
                } else {
                    list2 = list3;
                    j1dVar = j1dVar5;
                    j1dVar3 = j1dVar;
                    z = false;
                    list3 = list2;
                }
                pbdVar4 = pbdVar2;
                arrayList2 = arrayList;
                if (!z) {
                    int i12 = pbdVar4.a;
                    boolean zA7 = pbdVar4.a();
                    erfVar2 = (erf) pbdVar4.d;
                    if (erfVar2 != null) {
                        nrfVarB3 = erfVar2.b();
                    } else {
                        nrfVarB3 = null;
                    }
                    ojfVar2.v = null;
                    ojfVar2.w = null;
                    ojfVar2.x = null;
                    ojfVar2.y = null;
                    ojfVar2.C = z;
                    ojfVar2.F = 3;
                    objF = jkfVar.f(i12, zA7, nrfVarB3, list3, null, null, ojfVar2);
                    if (objF == jc3Var2) {
                        return jc3Var2;
                    }
                    return objF;
                }
                arrayList3 = new ArrayList();
                while (r3.hasNext()) {
                    if (((fmc) obj5).a().j() != wh9.t) {
                        arrayList3.add(obj5);
                    }
                }
                if (arrayList3.isEmpty()) {
                    int i13 = pbdVar4.a;
                    boolean zA8 = pbdVar4.a();
                    erfVar = (erf) pbdVar4.d;
                    if (erfVar != null) {
                        nrfVarB2 = erfVar.b();
                    } else {
                        nrfVarB2 = null;
                    }
                    ojfVar2.v = pbdVar4;
                    ojfVar2.w = null;
                    ojfVar2.x = arrayList2;
                    ojfVar2.y = j1dVar3;
                    ojfVar2.C = z;
                    ojfVar2.F = 4;
                    jc3Var = jc3Var2;
                    jkfVar = this;
                    objF2 = jkfVar.f(i13, zA8, nrfVarB2, arrayList3, null, null, ojfVar2);
                    if (objF2 != jc3Var) {
                        return jc3Var;
                    }
                    j1dVar4 = j1dVar3;
                    arrayList4 = arrayList2;
                    pbdVar5 = pbdVar4;
                    hjfVar = (hjf) objF2;
                    j1dVar3 = j1dVar4;
                    arrayList2 = arrayList4;
                    pbdVar4 = pbdVar5;
                } else {
                    jc3Var = jc3Var2;
                    jkfVar = this;
                    hjfVar = new hjf(0, 0);
                }
                erfVar3 = (erf) pbdVar4.d;
                if (erfVar3 != null) {
                    nrfVarB4 = erfVar3.b();
                } else {
                    nrfVarB4 = null;
                }
                if (nrfVarB4 != null) {
                    listC = nrfVarB4.c();
                } else {
                    listC = null;
                }
                if (listC == null) {
                    listC = list8;
                }
                if (nrfVarB4 != null) {
                    listB = nrfVarB4.b();
                } else {
                    listB = null;
                }
                if (listB == null) {
                    listB = list8;
                }
                ArrayList arrayListF5 = ql2.f1(listC, listB);
                if (nrfVarB4 != null) {
                    listA = nrfVarB4.a();
                } else {
                    listA = null;
                }
                if (listA != null) {
                    list8 = listA;
                }
                setI2 = z6e.I(ql2.f1(arrayListF5, list8));
                arrayList5 = new ArrayList();
                arrayList6 = new ArrayList();
                size = arrayList2.size();
                i = 0;
                while (i < size) {
                    obj2 = arrayList2.get(i);
                    i++;
                    if (setI2.contains(((fmc) obj2).a().b())) {
                        arrayList5.add(obj2);
                    } else {
                        arrayList6.add(obj2);
                    }
                }
                arrayList7 = new ArrayList(rl2.t0(arrayList5, 10));
                size2 = arrayList5.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj9 = arrayList5.get(i2);
                    i2++;
                    bjb.x(((fmc) obj9).a().g(), arrayList7);
                }
                it = ql2.D0(arrayList7, 900).iterator();
                hjfVar2 = hjfVar;
                list4 = arrayList6;
                j1dVar6 = j1dVar3;
                while (it.hasNext()) {
                    list5 = (List) it.next();
                    ojfVar2.v = null;
                    ojfVar2.w = null;
                    ojfVar2.x = null;
                    ojfVar2.y = j1dVar6;
                    ojfVar2.z = hjfVar2;
                    ojfVar2.A = list4;
                    ojfVar2.B = it;
                    ojfVar2.C = z;
                    ojfVar2.F = 5;
                    if (utgVar.e(list5, ojfVar2) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (j1dVar6.q) {
                    return new hjf(hjfVar2.c(), hjfVar2.a(), true);
                }
                arrayList8 = new ArrayList(rl2.t0(list4, 10));
                it2 = list4.iterator();
                while (it2.hasNext()) {
                    bjb.x(((fmc) it2.next()).a().g(), arrayList8);
                }
                it3 = ql2.D0(arrayList8, 900).iterator();
                while (it3.hasNext()) {
                    list6 = (List) it3.next();
                    ojfVar2.v = null;
                    ojfVar2.w = null;
                    ojfVar2.x = null;
                    ojfVar2.y = null;
                    ojfVar2.z = hjfVar2;
                    ojfVar2.A = list4;
                    ojfVar2.B = it3;
                    ojfVar2.C = z;
                    ojfVar2.F = 6;
                    if (utgVar.w(ojfVar2, "Simkl completed transition failed", list6) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (!list4.isEmpty()) {
                    leg.X0(jkfVar.o.a, null, tb2.k(list4.size(), "Movie completed transition failed — re-queued ", " entries for retry"), false);
                }
                return new hjf(hjfVar2.c(), list4.size() + hjfVar2.a());
            case 3:
                d26.N(objF2);
                return objF2;
            case 4:
                z = ojfVar2.C;
                j1dVar4 = ojfVar2.y;
                arrayList4 = ojfVar2.x;
                pbdVar5 = ojfVar2.v;
                d26.N(objF2);
                jc3Var = jc3Var2;
                hjfVar = (hjf) objF2;
                j1dVar3 = j1dVar4;
                arrayList2 = arrayList4;
                pbdVar4 = pbdVar5;
                erfVar3 = (erf) pbdVar4.d;
                if (erfVar3 != null) {
                    nrfVarB4 = erfVar3.b();
                } else {
                    nrfVarB4 = null;
                }
                if (nrfVarB4 != null) {
                    listC = nrfVarB4.c();
                } else {
                    listC = null;
                }
                if (listC == null) {
                    listC = list8;
                }
                if (nrfVarB4 != null) {
                    listB = nrfVarB4.b();
                } else {
                    listB = null;
                }
                if (listB == null) {
                    listB = list8;
                }
                ArrayList arrayListF6 = ql2.f1(listC, listB);
                if (nrfVarB4 != null) {
                    listA = nrfVarB4.a();
                } else {
                    listA = null;
                }
                if (listA != null) {
                    list8 = listA;
                }
                setI2 = z6e.I(ql2.f1(arrayListF6, list8));
                arrayList5 = new ArrayList();
                arrayList6 = new ArrayList();
                size = arrayList2.size();
                i = 0;
                while (i < size) {
                    obj2 = arrayList2.get(i);
                    i++;
                    if (setI2.contains(((fmc) obj2).a().b())) {
                        arrayList5.add(obj2);
                    } else {
                        arrayList6.add(obj2);
                    }
                }
                arrayList7 = new ArrayList(rl2.t0(arrayList5, 10));
                size2 = arrayList5.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj10 = arrayList5.get(i2);
                    i2++;
                    bjb.x(((fmc) obj10).a().g(), arrayList7);
                }
                it = ql2.D0(arrayList7, 900).iterator();
                hjfVar2 = hjfVar;
                list4 = arrayList6;
                j1dVar6 = j1dVar3;
                while (it.hasNext()) {
                    list5 = (List) it.next();
                    ojfVar2.v = null;
                    ojfVar2.w = null;
                    ojfVar2.x = null;
                    ojfVar2.y = j1dVar6;
                    ojfVar2.z = hjfVar2;
                    ojfVar2.A = list4;
                    ojfVar2.B = it;
                    ojfVar2.C = z;
                    ojfVar2.F = 5;
                    if (utgVar.e(list5, ojfVar2) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (j1dVar6.q) {
                    return new hjf(hjfVar2.c(), hjfVar2.a(), true);
                }
                arrayList8 = new ArrayList(rl2.t0(list4, 10));
                it2 = list4.iterator();
                while (it2.hasNext()) {
                    bjb.x(((fmc) it2.next()).a().g(), arrayList8);
                }
                it3 = ql2.D0(arrayList8, 900).iterator();
                while (it3.hasNext()) {
                    list6 = (List) it3.next();
                    ojfVar2.v = null;
                    ojfVar2.w = null;
                    ojfVar2.x = null;
                    ojfVar2.y = null;
                    ojfVar2.z = hjfVar2;
                    ojfVar2.A = list4;
                    ojfVar2.B = it3;
                    ojfVar2.C = z;
                    ojfVar2.F = 6;
                    if (utgVar.w(ojfVar2, "Simkl completed transition failed", list6) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (!list4.isEmpty()) {
                    leg.X0(jkfVar.o.a, null, tb2.k(list4.size(), "Movie completed transition failed — re-queued ", " entries for retry"), false);
                }
                return new hjf(hjfVar2.c(), list4.size() + hjfVar2.a());
            case 5:
                z = ojfVar2.C;
                it = ojfVar2.B;
                list4 = ojfVar2.A;
                hjfVar2 = ojfVar2.z;
                j1dVar6 = ojfVar2.y;
                d26.N(objF2);
                jc3Var = jc3Var2;
                while (it.hasNext()) {
                    list5 = (List) it.next();
                    ojfVar2.v = null;
                    ojfVar2.w = null;
                    ojfVar2.x = null;
                    ojfVar2.y = j1dVar6;
                    ojfVar2.z = hjfVar2;
                    ojfVar2.A = list4;
                    ojfVar2.B = it;
                    ojfVar2.C = z;
                    ojfVar2.F = 5;
                    if (utgVar.e(list5, ojfVar2) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (j1dVar6.q) {
                    return new hjf(hjfVar2.c(), hjfVar2.a(), true);
                }
                arrayList8 = new ArrayList(rl2.t0(list4, 10));
                it2 = list4.iterator();
                while (it2.hasNext()) {
                    bjb.x(((fmc) it2.next()).a().g(), arrayList8);
                }
                it3 = ql2.D0(arrayList8, 900).iterator();
                while (it3.hasNext()) {
                    list6 = (List) it3.next();
                    ojfVar2.v = null;
                    ojfVar2.w = null;
                    ojfVar2.x = null;
                    ojfVar2.y = null;
                    ojfVar2.z = hjfVar2;
                    ojfVar2.A = list4;
                    ojfVar2.B = it3;
                    ojfVar2.C = z;
                    ojfVar2.F = 6;
                    if (utgVar.w(ojfVar2, "Simkl completed transition failed", list6) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (!list4.isEmpty()) {
                    leg.X0(jkfVar.o.a, null, tb2.k(list4.size(), "Movie completed transition failed — re-queued ", " entries for retry"), false);
                }
                return new hjf(hjfVar2.c(), list4.size() + hjfVar2.a());
            case 6:
                z = ojfVar2.C;
                it3 = ojfVar2.B;
                list4 = ojfVar2.A;
                hjfVar2 = ojfVar2.z;
                d26.N(objF2);
                jc3Var = jc3Var2;
                while (it3.hasNext()) {
                    list6 = (List) it3.next();
                    ojfVar2.v = null;
                    ojfVar2.w = null;
                    ojfVar2.x = null;
                    ojfVar2.y = null;
                    ojfVar2.z = hjfVar2;
                    ojfVar2.A = list4;
                    ojfVar2.B = it3;
                    ojfVar2.C = z;
                    ojfVar2.F = 6;
                    if (utgVar.w(ojfVar2, "Simkl completed transition failed", list6) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (!list4.isEmpty()) {
                    leg.X0(jkfVar.o.a, null, tb2.k(list4.size(), "Movie completed transition failed — re-queued ", " entries for retry"), false);
                }
                return new hjf(hjfVar2.c(), list4.size() + hjfVar2.a());
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x011b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0121 A[Catch: Exception -> 0x0133, CancellationException -> 0x01c5, TRY_ENTER, TryCatch #2 {CancellationException -> 0x01c5, Exception -> 0x0133, blocks: (B:18:0x0051, B:50:0x0130, B:48:0x0121), top: B:70:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x012e, code lost:
    
        if (r1 != r12) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [jkf] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(java.util.List r17, defpackage.la3 r18) {
        /*
            Method dump skipped, instruction units count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkf.i(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:? A[LOOP:0: B:95:0x0209->B:105:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[LOOP:2: B:50:0x0133->B:110:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:? A[LOOP:3: B:32:0x00ce->B:114:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00af A[LOOP:4: B:28:0x00a9->B:30:0x00af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:52:0x0139  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ea A[LOOP:1: B:91:0x01e4->B:93:0x01ea, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x020f  */
    public final Object j(pbd pbdVar, List list, la3 la3Var) {
        qjf qjfVar;
        int i;
        List list2;
        int i2;
        nrf nrfVarA;
        nrf nrfVarA2;
        Iterator it;
        List list3;
        ArrayList arrayList;
        Iterator it2;
        List list4;
        Iterator it3;
        List list5;
        List list6;
        String strC;
        ArrayList arrayList2;
        Iterator it4;
        List list7;
        Iterator it5;
        List list8;
        pbd pbdVar2 = pbdVar;
        List list9 = list;
        if (la3Var instanceof qjf) {
            qjfVar = (qjf) la3Var;
            int i3 = qjfVar.C;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                qjfVar.C = i3 - Integer.MIN_VALUE;
            } else {
                qjfVar = new qjf(this, la3Var);
            }
        } else {
            qjfVar = new qjf(this, la3Var);
        }
        Object obj = qjfVar.A;
        int i4 = qjfVar.C;
        utg utgVar = this.d;
        Object obj2 = jc3.q;
        if (i4 != 0) {
            if (i4 == 1) {
                list3 = qjfVar.w;
                d26.N(obj);
                arrayList = new ArrayList(rl2.t0(list3, 10));
                it2 = list3.iterator();
                while (it2.hasNext()) {
                    bjb.x(((fmc) it2.next()).a().g(), arrayList);
                }
                Iterator it6 = ql2.D0(arrayList, 900).iterator();
                list4 = list3;
                it3 = it6;
            } else {
                if (i4 != 2) {
                    if (i4 == 3) {
                        it = qjfVar.x;
                        List list10 = qjfVar.w;
                        pbd pbdVar3 = qjfVar.v;
                        d26.N(obj);
                        list9 = list10;
                        pbdVar2 = pbdVar3;
                        while (it.hasNext()) {
                            list6 = (List) it.next();
                            strC = bjb.C(pbdVar2.a, "HTTP ");
                            qjfVar.v = pbdVar2;
                            qjfVar.w = list9;
                            qjfVar.x = it;
                            qjfVar.y = null;
                            qjfVar.C = 3;
                            if (utgVar.w(qjfVar, strC, list6) == obj2) {
                            }
                        }
                        return new hjf(0, list9.size());
                    }
                    if (i4 == 4) {
                        i2 = qjfVar.z;
                        list2 = qjfVar.w;
                        d26.N(obj);
                        arrayList2 = new ArrayList(rl2.t0(list2, 10));
                        it4 = list2.iterator();
                        while (it4.hasNext()) {
                            bjb.x(((fmc) it4.next()).a().g(), arrayList2);
                        }
                        Iterator it7 = ql2.D0(arrayList2, 900).iterator();
                        list7 = list2;
                        it5 = it7;
                    } else {
                        if (i4 != 5) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i2 = qjfVar.z;
                        it5 = qjfVar.y;
                        list7 = qjfVar.w;
                        d26.N(obj);
                    }
                    while (it5.hasNext()) {
                        list8 = (List) it5.next();
                        qjfVar.v = null;
                        qjfVar.w = list7;
                        qjfVar.x = null;
                        qjfVar.y = it5;
                        qjfVar.z = i2;
                        qjfVar.C = 5;
                        if (utgVar.e(list8, qjfVar) == obj2) {
                        }
                    }
                    return new hjf(list7.size() - i2, 0);
                }
                it3 = qjfVar.x;
                list4 = qjfVar.w;
                d26.N(obj);
            }
            while (it3.hasNext()) {
                list5 = (List) it3.next();
                qjfVar.v = null;
                qjfVar.w = list4;
                qjfVar.x = it3;
                qjfVar.y = null;
                qjfVar.C = 2;
                if (utgVar.e(list5, qjfVar) == obj2) {
                }
            }
            return new hjf(list4.size(), 0);
        }
        d26.N(obj);
        int i5 = pbdVar2.a;
        if (i5 == 404) {
            qjfVar.v = null;
            qjfVar.w = list9;
            qjfVar.C = 1;
            if (b(list9, qjfVar) != obj2) {
                list3 = list9;
                arrayList = new ArrayList(rl2.t0(list3, 10));
                it2 = list3.iterator();
                while (it2.hasNext()) {
                    bjb.x(((fmc) it2.next()).a().g(), arrayList);
                }
                Iterator it8 = ql2.D0(arrayList, 900).iterator();
                list4 = list3;
                it3 = it8;
                while (it3.hasNext()) {
                    list5 = (List) it3.next();
                    qjfVar.v = null;
                    qjfVar.w = list4;
                    qjfVar.x = it3;
                    qjfVar.y = null;
                    qjfVar.C = 2;
                    if (utgVar.e(list5, qjfVar) == obj2) {
                    }
                }
                return new hjf(list4.size(), 0);
            }
        } else {
            if (i5 == 429) {
                return u();
            }
            if (!pbdVar2.a()) {
                ArrayList arrayList3 = new ArrayList(rl2.t0(list9, 10));
                Iterator it9 = list9.iterator();
                while (it9.hasNext()) {
                    bjb.x(((fmc) it9.next()).a().g(), arrayList3);
                }
                it = ql2.D0(arrayList3, 900).iterator();
                while (it.hasNext()) {
                    list6 = (List) it.next();
                    strC = bjb.C(pbdVar2.a, "HTTP ");
                    qjfVar.v = pbdVar2;
                    qjfVar.w = list9;
                    qjfVar.x = it;
                    qjfVar.y = null;
                    qjfVar.C = 3;
                    if (utgVar.w(qjfVar, strC, list6) == obj2) {
                    }
                }
                return new hjf(0, list9.size());
            }
            qrf qrfVar = (qrf) pbdVar2.d;
            List listC = (qrfVar == null || (nrfVarA2 = qrfVar.a()) == null) ? null : nrfVarA2.c();
            List list11 = mp4.q;
            if (listC == null) {
                listC = list11;
            }
            List listB = (qrfVar == null || (nrfVarA = qrfVar.a()) == null) ? null : nrfVarA.b();
            if (listB != null) {
                list11 = listB;
            }
            Set setI = z6e.I(ql2.f1(listC, list11));
            if (list9 == null || !list9.isEmpty()) {
                Iterator it10 = list9.iterator();
                i = 0;
                while (it10.hasNext()) {
                    if (setI.contains(((fmc) it10.next()).a().b()) && (i = i + 1) < 0) {
                        bn1.a0();
                        throw null;
                    }
                }
            } else {
                i = 0;
            }
            qjfVar.v = null;
            qjfVar.w = list9;
            qjfVar.x = null;
            qjfVar.z = i;
            qjfVar.C = 4;
            if (b(list9, qjfVar) != obj2) {
                list2 = list9;
                i2 = i;
                arrayList2 = new ArrayList(rl2.t0(list2, 10));
                it4 = list2.iterator();
                while (it4.hasNext()) {
                    bjb.x(((fmc) it4.next()).a().g(), arrayList2);
                }
                Iterator it11 = ql2.D0(arrayList2, 900).iterator();
                list7 = list2;
                it5 = it11;
                while (it5.hasNext()) {
                    list8 = (List) it5.next();
                    qjfVar.v = null;
                    qjfVar.w = list7;
                    qjfVar.x = null;
                    qjfVar.y = it5;
                    qjfVar.z = i2;
                    qjfVar.C = 5;
                    if (utgVar.e(list8, qjfVar) == obj2) {
                    }
                }
                return new hjf(list7.size() - i2, 0);
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0288  */
    /* JADX WARN: Code duplicated, block: B:129:0x0108 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x015c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0094  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:38:0x011c  */
    /* JADX WARN: Code duplicated, block: B:40:0x011f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x0165 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x0177  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0200  */
    /* JADX WARN: Code duplicated, block: B:85:0x020d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0213  */
    /* JADX WARN: Code duplicated, block: B:96:0x026f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0279  */
    /* JADX WARN: Code duplicated, block: B:99:0x0280  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Throwable, vtg] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x02a0 -> B:104:0x02a3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(java.util.List r27, defpackage.la3 r28) {
        /*
            Method dump skipped, instruction units count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkf.k(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:40:0x011a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0141  */
    /* JADX WARN: Code duplicated, block: B:54:0x0182  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:0: B:30:0x00d0->B:68:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[LOOP:1: B:24:0x00a5->B:72:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[LOOP:2: B:44:0x013b->B:76:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:? A[LOOP:3: B:38:0x0114->B:80:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[LOOP:4: B:58:0x01a2->B:84:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[LOOP:5: B:52:0x017c->B:88:?, LOOP_END, SYNTHETIC] */
    public final Object l(dlc dlcVar, de6 de6Var, ArrayList arrayList, la3 la3Var) {
        sjf sjfVar;
        List listM;
        List list;
        Iterator it;
        List listM2;
        List list2;
        Iterator it2;
        List list3;
        Iterator it3;
        de6 de6Var2;
        List list4;
        Iterator it4;
        List list5;
        List list6;
        Iterator it5;
        List list7;
        List list8;
        Iterator it6;
        de6 de6Var3;
        List list9;
        List list10;
        wh9 wh9Var;
        List list11;
        wh9 wh9Var2;
        if (la3Var instanceof sjf) {
            sjfVar = (sjf) la3Var;
            int i = sjfVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                sjfVar.B = i - Integer.MIN_VALUE;
            } else {
                sjfVar = new sjf(this, la3Var);
            }
        } else {
            sjfVar = new sjf(this, la3Var);
        }
        Object obj = sjfVar.z;
        int i2 = sjfVar.B;
        mv9 mv9Var = this.h;
        ate ateVar = this.e;
        sc6 sc6Var = this.j;
        woi woiVar = woi.a;
        rza rzaVar = this.m;
        jc3 jc3Var = jc3.q;
        switch (i2) {
            case 0:
                d26.N(obj);
                switch (dlcVar.ordinal()) {
                    case 0:
                        List listM3 = m(arrayList, wh9.u);
                        listM = m(arrayList, wh9.t);
                        list = listM3;
                        it = ql2.D0(listM3, 900).iterator();
                        while (it.hasNext()) {
                            list5 = (List) it.next();
                            sjfVar.v = null;
                            sjfVar.w = list;
                            sjfVar.x = listM;
                            sjfVar.y = it;
                            sjfVar.B = 1;
                            if (ateVar.w(list5, sjfVar) == jc3Var) {
                                return jc3Var;
                            }
                        }
                        it4 = ql2.D0(listM, 900).iterator();
                        while (it4.hasNext()) {
                            list6 = (List) it4.next();
                            sjfVar.v = null;
                            sjfVar.w = list;
                            sjfVar.x = listM;
                            sjfVar.y = it4;
                            sjfVar.B = 2;
                            if (mv9Var.n(list6, sjfVar) == jc3Var) {
                                return jc3Var;
                            }
                        }
                        rzaVar.b(dlc.q, wv0.v, ql2.f1(list, listM));
                        return woiVar;
                    case 1:
                        List listM4 = m(arrayList, wh9.u);
                        listM2 = m(arrayList, wh9.t);
                        list2 = listM4;
                        it2 = ql2.D0(listM4, 900).iterator();
                        while (it2.hasNext()) {
                            list7 = (List) it2.next();
                            sjfVar.v = null;
                            sjfVar.w = list2;
                            sjfVar.x = listM2;
                            sjfVar.y = it2;
                            sjfVar.B = 3;
                            if (ateVar.v(list7, sjfVar) == jc3Var) {
                                return jc3Var;
                            }
                        }
                        it5 = ql2.D0(listM2, 900).iterator();
                        while (it5.hasNext()) {
                            list8 = (List) it5.next();
                            sjfVar.v = null;
                            sjfVar.w = list2;
                            sjfVar.x = listM2;
                            sjfVar.y = it5;
                            sjfVar.B = 4;
                            if (mv9Var.m(list8, sjfVar) == jc3Var) {
                                return jc3Var;
                            }
                        }
                        rzaVar.b(dlc.t, wv0.v, ql2.f1(list2, listM2));
                        return woiVar;
                    case 3:
                        if (de6Var != null) {
                            List listM5 = m(arrayList, wh9.t);
                            List listM6 = m(arrayList, wh9.u);
                            list3 = listM5;
                            it3 = ql2.D0(listM5, 900).iterator();
                            de6Var2 = de6Var;
                            list4 = listM6;
                            while (it3.hasNext()) {
                                list10 = (List) it3.next();
                                wh9Var = wh9.t;
                                sjfVar.v = de6Var2;
                                sjfVar.w = list3;
                                sjfVar.x = list4;
                                sjfVar.y = it3;
                                sjfVar.B = 5;
                                if (sc6Var.j(de6Var2, wh9Var, list10, sjfVar) == jc3Var) {
                                    return jc3Var;
                                }
                            }
                            it6 = ql2.D0(list4, 900).iterator();
                            de6Var3 = de6Var2;
                            list9 = list3;
                            while (it6.hasNext()) {
                                list11 = (List) it6.next();
                                wh9Var2 = wh9.u;
                                sjfVar.v = de6Var3;
                                sjfVar.w = list9;
                                sjfVar.x = list4;
                                sjfVar.y = it6;
                                sjfVar.B = 6;
                                if (sc6Var.j(de6Var3, wh9Var2, list11, sjfVar) == jc3Var) {
                                    return jc3Var;
                                }
                            }
                            rzaVar.b(dlc.v, wv0.v, ql2.f1(list9, list4));
                            break;
                        }
                    case 2:
                    case 4:
                    case 5:
                    case 6:
                        return woiVar;
                    default:
                        qp3.c();
                        return null;
                }
                break;
            case 1:
                it = sjfVar.y;
                listM = sjfVar.x;
                list = sjfVar.w;
                d26.N(obj);
                while (it.hasNext()) {
                    list5 = (List) it.next();
                    sjfVar.v = null;
                    sjfVar.w = list;
                    sjfVar.x = listM;
                    sjfVar.y = it;
                    sjfVar.B = 1;
                    if (ateVar.w(list5, sjfVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                it4 = ql2.D0(listM, 900).iterator();
                while (it4.hasNext()) {
                    list6 = (List) it4.next();
                    sjfVar.v = null;
                    sjfVar.w = list;
                    sjfVar.x = listM;
                    sjfVar.y = it4;
                    sjfVar.B = 2;
                    if (mv9Var.n(list6, sjfVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                rzaVar.b(dlc.q, wv0.v, ql2.f1(list, listM));
                return woiVar;
            case 2:
                it4 = sjfVar.y;
                listM = sjfVar.x;
                list = sjfVar.w;
                d26.N(obj);
                while (it4.hasNext()) {
                    list6 = (List) it4.next();
                    sjfVar.v = null;
                    sjfVar.w = list;
                    sjfVar.x = listM;
                    sjfVar.y = it4;
                    sjfVar.B = 2;
                    if (mv9Var.n(list6, sjfVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                rzaVar.b(dlc.q, wv0.v, ql2.f1(list, listM));
                return woiVar;
            case 3:
                it2 = sjfVar.y;
                listM2 = sjfVar.x;
                list2 = sjfVar.w;
                d26.N(obj);
                while (it2.hasNext()) {
                    list7 = (List) it2.next();
                    sjfVar.v = null;
                    sjfVar.w = list2;
                    sjfVar.x = listM2;
                    sjfVar.y = it2;
                    sjfVar.B = 3;
                    if (ateVar.v(list7, sjfVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                it5 = ql2.D0(listM2, 900).iterator();
                while (it5.hasNext()) {
                    list8 = (List) it5.next();
                    sjfVar.v = null;
                    sjfVar.w = list2;
                    sjfVar.x = listM2;
                    sjfVar.y = it5;
                    sjfVar.B = 4;
                    if (mv9Var.m(list8, sjfVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                rzaVar.b(dlc.t, wv0.v, ql2.f1(list2, listM2));
                return woiVar;
            case 4:
                it5 = sjfVar.y;
                listM2 = sjfVar.x;
                list2 = sjfVar.w;
                d26.N(obj);
                while (it5.hasNext()) {
                    list8 = (List) it5.next();
                    sjfVar.v = null;
                    sjfVar.w = list2;
                    sjfVar.x = listM2;
                    sjfVar.y = it5;
                    sjfVar.B = 4;
                    if (mv9Var.m(list8, sjfVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                rzaVar.b(dlc.t, wv0.v, ql2.f1(list2, listM2));
                return woiVar;
            case 5:
                it3 = sjfVar.y;
                list4 = sjfVar.x;
                List list12 = sjfVar.w;
                de6 de6Var4 = sjfVar.v;
                d26.N(obj);
                list3 = list12;
                de6Var2 = de6Var4;
                while (it3.hasNext()) {
                    list10 = (List) it3.next();
                    wh9Var = wh9.t;
                    sjfVar.v = de6Var2;
                    sjfVar.w = list3;
                    sjfVar.x = list4;
                    sjfVar.y = it3;
                    sjfVar.B = 5;
                    if (sc6Var.j(de6Var2, wh9Var, list10, sjfVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                it6 = ql2.D0(list4, 900).iterator();
                de6Var3 = de6Var2;
                list9 = list3;
                while (it6.hasNext()) {
                    list11 = (List) it6.next();
                    wh9Var2 = wh9.u;
                    sjfVar.v = de6Var3;
                    sjfVar.w = list9;
                    sjfVar.x = list4;
                    sjfVar.y = it6;
                    sjfVar.B = 6;
                    if (sc6Var.j(de6Var3, wh9Var2, list11, sjfVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                rzaVar.b(dlc.v, wv0.v, ql2.f1(list9, list4));
                return woiVar;
            case 6:
                it6 = sjfVar.y;
                list4 = sjfVar.x;
                list9 = sjfVar.w;
                de6Var3 = sjfVar.v;
                d26.N(obj);
                while (it6.hasNext()) {
                    list11 = (List) it6.next();
                    wh9Var2 = wh9.u;
                    sjfVar.v = de6Var3;
                    sjfVar.w = list9;
                    sjfVar.x = list4;
                    sjfVar.y = it6;
                    sjfVar.B = 6;
                    if (sc6Var.j(de6Var3, wh9Var2, list11, sjfVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                rzaVar.b(dlc.v, wv0.v, ql2.f1(list9, list4));
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:102:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:104:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:106:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:108:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:111:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:113:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:115:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:116:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:121:0x0305  */
    /* JADX WARN: Code duplicated, block: B:122:0x0308  */
    /* JADX WARN: Code duplicated, block: B:129:0x0324  */
    /* JADX WARN: Code duplicated, block: B:131:0x0333  */
    /* JADX WARN: Code duplicated, block: B:137:0x035a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0368  */
    /* JADX WARN: Code duplicated, block: B:140:0x0371  */
    /* JADX WARN: Code duplicated, block: B:142:0x0377  */
    /* JADX WARN: Code duplicated, block: B:143:0x0380  */
    /* JADX WARN: Code duplicated, block: B:146:0x0389  */
    /* JADX WARN: Code duplicated, block: B:147:0x0394  */
    /* JADX WARN: Code duplicated, block: B:150:0x039f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x03a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x03a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:158:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:160:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:163:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:164:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:167:0x03db  */
    /* JADX WARN: Code duplicated, block: B:171:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:176:0x0419  */
    /* JADX WARN: Code duplicated, block: B:178:0x0427  */
    /* JADX WARN: Code duplicated, block: B:179:0x042b  */
    /* JADX WARN: Code duplicated, block: B:181:0x0446  */
    /* JADX WARN: Code duplicated, block: B:185:0x0452  */
    /* JADX WARN: Code duplicated, block: B:188:0x0459  */
    /* JADX WARN: Code duplicated, block: B:191:0x0480  */
    /* JADX WARN: Code duplicated, block: B:194:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:195:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:198:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:201:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:203:0x04df  */
    /* JADX WARN: Code duplicated, block: B:204:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:207:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:209:0x0513  */
    /* JADX WARN: Code duplicated, block: B:213:0x053a  */
    /* JADX WARN: Code duplicated, block: B:216:0x054f  */
    /* JADX WARN: Code duplicated, block: B:221:0x0539 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:? A[LOOP:0: B:89:0x026e->B:223:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0311 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0311 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0311 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x0311 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x030d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x030d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x030d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x0348 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x0331 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x03de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x0409 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x03f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x0449 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x022f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x022b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x0539 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:? A[LOOP:9: B:37:0x0138->B:262:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x013e  */
    /* JADX WARN: Code duplicated, block: B:44:0x015f  */
    /* JADX WARN: Code duplicated, block: B:46:0x016a  */
    /* JADX WARN: Code duplicated, block: B:48:0x017d  */
    /* JADX WARN: Code duplicated, block: B:51:0x018f  */
    /* JADX WARN: Code duplicated, block: B:53:0x01a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c7 A[LOOP:6: B:61:0x01c1->B:63:0x01c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:67:0x01df  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:77:0x0207  */
    /* JADX WARN: Code duplicated, block: B:79:0x021f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0224  */
    /* JADX WARN: Code duplicated, block: B:87:0x0245 A[LOOP:8: B:86:0x0243->B:87:0x0245, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x0274  */
    /* JADX WARN: Code duplicated, block: B:97:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:99:0x02c3  */
    public final Object n(la3 la3Var, de6 de6Var, List list) {
        tjf tjfVar;
        de6 de6Var2;
        List list2;
        List list3;
        Iterator it;
        Object objA;
        List list4;
        List list5;
        de6 de6Var3;
        List list6;
        pbd pbdVar;
        Iterable iterable;
        int iQ;
        LinkedHashMap linkedHashMap;
        int i;
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int size;
        int i2;
        List list7;
        List list8;
        List list9;
        Iterator it2;
        brf brfVar;
        String strB;
        Object objZ;
        Map map;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int size2;
        ylf ylfVar;
        int iA;
        ArrayList arrayList6;
        int size3;
        int i3;
        ArrayList arrayList7;
        int size4;
        int i4;
        ArrayList arrayList8;
        int size5;
        int i5;
        ArrayList arrayList9;
        int size6;
        int i6;
        int i7;
        Object objA2;
        jkf jkfVar;
        List list10;
        int i8;
        fmc fmcVar;
        n0a n0aVarC;
        tef tefVar;
        Object obj;
        fmc fmcVar2;
        cze czeVarD;
        Integer numB;
        int iIntValue;
        Integer numI;
        int iIntValue2;
        String str2;
        zef zefVar;
        String strK;
        Object obj2;
        fmc fmcVar3;
        brf brfVar2;
        String strA;
        int iOrdinal;
        n0a n0aVarC2;
        d3j d3jVar;
        cze czeVarD2;
        int iIntValue3;
        cze czeVarD3;
        int iW;
        Integer numI2;
        List list11;
        List list12;
        o3f o3fVar;
        nrf nrfVarA;
        List list13;
        int i9;
        int i10;
        List list14;
        Object objF;
        List list15;
        int i11;
        hjf hjfVar;
        int iC;
        jkf jkfVar2;
        int i12;
        hjf hjfVar2;
        jkf jkfVar3 = this;
        if (la3Var instanceof tjf) {
            tjfVar = (tjf) la3Var;
            int i13 = tjfVar.I;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                tjfVar.I = i13 - Integer.MIN_VALUE;
            } else {
                tjfVar = new tjf(jkfVar3, la3Var);
            }
        } else {
            tjfVar = new tjf(jkfVar3, la3Var);
        }
        Object objF2 = tjfVar.G;
        int i14 = tjfVar.I;
        ylf ylfVar2 = jkfVar3.c;
        vof vofVar = jkfVar3.a;
        String str3 = "plantowatch";
        utg utgVar = jkfVar3.d;
        int i15 = 900;
        jc3 jc3Var = jc3.q;
        switch (i14) {
            case 0:
                ArrayList arrayListV = tb2.v(objF2);
                for (Object obj3 : list) {
                    fmc fmcVar4 = (fmc) obj3;
                    if (fmcVar4.a().j() != wh9.v && (de6Var != de6.t || fmcVar4.a().j() != wh9.u)) {
                        arrayListV.add(obj3);
                    }
                }
                de6Var2 = de6Var;
                List listE1 = ql2.e1(list, ql2.D1(arrayListV));
                ArrayList arrayList10 = new ArrayList(rl2.t0(listE1, 10));
                Iterator it3 = listE1.iterator();
                while (it3.hasNext()) {
                    bjb.x(((fmc) it3.next()).a().g(), arrayList10);
                }
                Iterator it4 = ql2.D0(arrayList10, 900).iterator();
                list2 = arrayListV;
                list3 = listE1;
                it = it4;
                while (it.hasNext()) {
                    list6 = (List) it.next();
                    tjfVar.v = de6Var2;
                    tjfVar.w = list2;
                    tjfVar.x = list3;
                    tjfVar.y = it;
                    tjfVar.z = null;
                    tjfVar.I = 1;
                    if (utgVar.e(list6, tjfVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (list2.isEmpty()) {
                    return new hjf(list3.size(), 0);
                }
                tjfVar.v = de6Var2;
                tjfVar.w = list2;
                tjfVar.x = list3;
                tjfVar.y = null;
                tjfVar.z = null;
                tjfVar.I = 2;
                objA = jkfVar3.a(list2, tjfVar);
                if (objA != jc3Var) {
                    list4 = list3;
                    objF2 = objA;
                    de6 de6Var4 = de6Var2;
                    list5 = list2;
                    de6Var3 = de6Var4;
                    pbdVar = (pbd) objF2;
                    if (pbdVar.a()) {
                        iterable = (List) pbdVar.d;
                        if (iterable == null) {
                            iterable = mp4.q;
                        }
                        iQ = kk8.Q(rl2.t0(iterable, 10));
                        if (iQ < 16) {
                            iQ = 16;
                        }
                        linkedHashMap = new LinkedHashMap(iQ);
                        for (Object obj4 : iterable) {
                            linkedHashMap.put(String.valueOf(((brf) obj4).d()), obj4);
                        }
                        if (de6Var3 == null) {
                            i = -1;
                        } else {
                            i = jjf.a[de6Var3.ordinal()];
                        }
                        if (i == -1) {
                            str = "plantowatch";
                        } else if (i != 2) {
                            str = "dropped";
                        } else {
                            str = "hold";
                        }
                        arrayList = new ArrayList();
                        arrayList2 = new ArrayList();
                        for (Object obj5 : list5) {
                            brfVar = (brf) linkedHashMap.get(((fmc) obj5).a().b());
                            if (brfVar != null) {
                                strB = brfVar.b();
                            } else {
                                strB = null;
                            }
                            if (e77.i(strB, str)) {
                                arrayList.add(obj5);
                            } else {
                                arrayList2.add(obj5);
                            }
                        }
                        arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                        size = arrayList2.size();
                        i2 = 0;
                        while (i2 < size) {
                            Object obj6 = arrayList2.get(i2);
                            i2++;
                            bjb.x(((fmc) obj6).a().g(), arrayList3);
                            arrayList2 = arrayList2;
                            i15 = 900;
                        }
                        Iterator it5 = ql2.D0(arrayList3, i15).iterator();
                        list7 = list4;
                        list8 = arrayList;
                        list9 = arrayList2;
                        it2 = it5;
                        map = linkedHashMap;
                        while (it2.hasNext()) {
                            list11 = (List) it2.next();
                            tjfVar.v = null;
                            tjfVar.w = null;
                            tjfVar.x = list7;
                            tjfVar.y = map;
                            tjfVar.z = list8;
                            tjfVar.A = list9;
                            tjfVar.B = null;
                            tjfVar.C = it2;
                            tjfVar.D = null;
                            tjfVar.I = 4;
                            if (utgVar.e(list11, tjfVar) == jc3Var) {
                            }
                        }
                        arrayList4 = new ArrayList();
                        arrayList5 = new ArrayList();
                        for (Object obj7 : list8) {
                            fmcVar3 = (fmc) obj7;
                            brfVar2 = (brf) map.get(fmcVar3.a().b());
                            if (brfVar2 != null) {
                                strA = brfVar2.a();
                            } else {
                                strA = null;
                            }
                            if (strA != null) {
                                iOrdinal = fmcVar3.a().j().ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal != 1) {
                                        czeVarD2 = fmcVar3.d();
                                        if (czeVarD2 != null || (numI2 = czeVarD2.i()) == null) {
                                            iIntValue3 = 0;
                                        } else {
                                            iIntValue3 = numI2.intValue();
                                        }
                                        if (iIntValue3 > 0) {
                                            czeVarD3 = fmcVar3.d();
                                            if (czeVarD3 != null) {
                                                iW = czeVarD3.w();
                                            } else {
                                                iW = 0;
                                            }
                                            if (iW > 0) {
                                            }
                                        }
                                    }
                                    arrayList5.add(obj7);
                                } else {
                                    n0aVarC2 = fmcVar3.c();
                                    if (n0aVarC2 != null) {
                                        d3jVar = n0aVarC2.h;
                                    } else {
                                        d3jVar = null;
                                    }
                                    if (d3jVar != d3j.u) {
                                        arrayList5.add(obj7);
                                    }
                                }
                            }
                            arrayList4.add(obj7);
                        }
                        size2 = list9.size() + list7.size();
                        if (!arrayList4.isEmpty()) {
                            ylfVar = ylfVar2;
                            iA = 0;
                            list14 = arrayList5;
                            if (!list14.isEmpty()) {
                                ylfVar.getClass();
                                uaf uafVarA = ylf.a(list14);
                                tjfVar.v = null;
                                tjfVar.w = null;
                                tjfVar.x = null;
                                tjfVar.y = null;
                                tjfVar.z = null;
                                tjfVar.A = null;
                                tjfVar.B = null;
                                tjfVar.C = list14;
                                tjfVar.D = jkfVar3;
                                tjfVar.E = size2;
                                tjfVar.F = iA;
                                tjfVar.I = 7;
                                objF = vofVar.f(uafVarA, tjfVar);
                                if (objF != jc3Var) {
                                    list15 = list14;
                                    objF2 = objF;
                                    i11 = size2;
                                    jkfVar2 = jkfVar3;
                                    tjfVar.v = null;
                                    tjfVar.w = null;
                                    tjfVar.x = null;
                                    tjfVar.y = null;
                                    tjfVar.z = null;
                                    tjfVar.A = null;
                                    tjfVar.B = null;
                                    tjfVar.C = null;
                                    tjfVar.D = null;
                                    tjfVar.E = i11;
                                    tjfVar.F = iA;
                                    tjfVar.I = 8;
                                    objF2 = jkfVar2.j((pbd) objF2, list15, tjfVar);
                                    if (objF2 != jc3Var) {
                                        i12 = iA;
                                        hjfVar2 = (hjf) objF2;
                                        size2 = hjfVar2.c() + i11;
                                        iA = hjfVar2.a() + i12;
                                        if (hjfVar2.b()) {
                                            return new hjf(size2, iA, true);
                                        }
                                    }
                                }
                            }
                            return new hjf(size2, iA);
                        }
                        ylfVar2.getClass();
                        arrayList6 = new ArrayList();
                        size3 = arrayList4.size();
                        i3 = 0;
                        while (i3 < size3) {
                            obj2 = arrayList4.get(i3);
                            i3++;
                            if (((fmc) obj2).a().j() == wh9.u) {
                                arrayList6.add(obj2);
                            }
                        }
                        arrayList7 = new ArrayList();
                        size4 = arrayList6.size();
                        i4 = 0;
                        while (i4 < size4) {
                            Object obj8 = arrayList6.get(i4);
                            i4++;
                            fmcVar2 = (fmc) obj8;
                            czeVarD = fmcVar2.d();
                            if (czeVarD == null) {
                                arrayList6 = arrayList6;
                                ylfVar2 = ylfVar2;
                                zefVar = null;
                            } else {
                                numB = czeVarD.b();
                                if (numB != null) {
                                    iIntValue = numB.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                numI = czeVarD.i();
                                if (numI != null) {
                                    iIntValue2 = numI.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                int iW2 = czeVarD.w();
                                if (iIntValue <= 0 && iIntValue2 >= iIntValue) {
                                    str2 = "completed";
                                } else if (iIntValue2 <= 0 || iW2 > 0) {
                                    str2 = "watching";
                                } else {
                                    str2 = str3;
                                }
                                if (str2.equals(str3)) {
                                    str2 = null;
                                }
                                if (str2 == null) {
                                    str2 = "watching";
                                }
                                String strY = czeVarD.y();
                                krf krfVarJ = ylf.j(czeVarD);
                                if (str2.equals("completed")) {
                                    strK = ylf.k(fmcVar2.a().r());
                                } else {
                                    strK = null;
                                }
                                zefVar = new zef(str2, strY, krfVarJ, strK);
                            }
                            if (zefVar != null) {
                                arrayList7.add(zefVar);
                            }
                            arrayList6 = arrayList6;
                            ylfVar2 = ylfVar2;
                            str3 = str3;
                        }
                        ylfVar = ylfVar2;
                        arrayList8 = new ArrayList();
                        size5 = arrayList4.size();
                        i5 = 0;
                        while (i5 < size5) {
                            obj = arrayList4.get(i5);
                            i5++;
                            if (((fmc) obj).a().j() == wh9.t) {
                                arrayList8.add(obj);
                            }
                        }
                        arrayList9 = new ArrayList();
                        size6 = arrayList8.size();
                        i6 = 0;
                        while (i6 < size6) {
                            Object obj9 = arrayList8.get(i6);
                            i6++;
                            fmcVar = (fmc) obj9;
                            n0aVarC = fmcVar.c();
                            if (n0aVarC == null) {
                                tefVar = null;
                            } else {
                                tefVar = new tef("completed", n0aVarC.f, ylf.i(n0aVarC), ylf.k(fmcVar.a().r()));
                            }
                            if (tefVar != null) {
                                arrayList9.add(tefVar);
                            }
                            arrayList8 = arrayList8;
                        }
                        if (arrayList7.isEmpty()) {
                            arrayList7 = null;
                        }
                        if (arrayList9.isEmpty()) {
                            arrayList9 = null;
                        }
                        l3f l3fVar = new l3f(arrayList7, arrayList9);
                        tjfVar.v = null;
                        tjfVar.w = null;
                        tjfVar.x = null;
                        tjfVar.y = null;
                        tjfVar.z = null;
                        tjfVar.A = null;
                        tjfVar.B = arrayList4;
                        tjfVar.C = arrayList5;
                        tjfVar.D = jkfVar3;
                        tjfVar.E = size2;
                        i7 = 0;
                        tjfVar.F = 0;
                        tjfVar.I = 5;
                        objA2 = vofVar.a(l3fVar, tjfVar);
                        if (objA2 != jc3Var) {
                            jkfVar = jkfVar3;
                            list10 = arrayList5;
                            objF2 = objA2;
                            i8 = size2;
                            list12 = arrayList4;
                            List list16 = list12;
                            pbd pbdVar2 = (pbd) objF2;
                            tjfVar.v = null;
                            tjfVar.w = null;
                            tjfVar.x = null;
                            tjfVar.y = null;
                            tjfVar.z = null;
                            tjfVar.A = null;
                            tjfVar.B = null;
                            tjfVar.C = list10;
                            tjfVar.D = null;
                            tjfVar.E = i8;
                            tjfVar.F = i7;
                            tjfVar.I = 6;
                            jkfVar.getClass();
                            int i16 = pbdVar2.a;
                            boolean zA = pbdVar2.a();
                            o3fVar = (o3f) pbdVar2.d;
                            if (o3fVar != null) {
                                nrfVarA = o3fVar.a();
                            } else {
                                nrfVarA = null;
                            }
                            objF2 = jkfVar.f(i16, zA, nrfVarA, list16, null, null, tjfVar);
                            if (objF2 != jc3Var) {
                                list13 = list10;
                                i9 = i8;
                                i10 = i7;
                                tjfVar = tjfVar;
                                hjfVar = (hjf) objF2;
                                iC = hjfVar.c() + i9;
                                iA = hjfVar.a() + i10;
                                if (hjfVar.b()) {
                                    return new hjf(iC, iA, true);
                                }
                                list14 = list13;
                                size2 = iC;
                                if (!list14.isEmpty()) {
                                    ylfVar.getClass();
                                    uaf uafVarA2 = ylf.a(list14);
                                    tjfVar.v = null;
                                    tjfVar.w = null;
                                    tjfVar.x = null;
                                    tjfVar.y = null;
                                    tjfVar.z = null;
                                    tjfVar.A = null;
                                    tjfVar.B = null;
                                    tjfVar.C = list14;
                                    tjfVar.D = jkfVar3;
                                    tjfVar.E = size2;
                                    tjfVar.F = iA;
                                    tjfVar.I = 7;
                                    objF = vofVar.f(uafVarA2, tjfVar);
                                    if (objF != jc3Var) {
                                        list15 = list14;
                                        objF2 = objF;
                                        i11 = size2;
                                        jkfVar2 = jkfVar3;
                                        tjfVar.v = null;
                                        tjfVar.w = null;
                                        tjfVar.x = null;
                                        tjfVar.y = null;
                                        tjfVar.z = null;
                                        tjfVar.A = null;
                                        tjfVar.B = null;
                                        tjfVar.C = null;
                                        tjfVar.D = null;
                                        tjfVar.E = i11;
                                        tjfVar.F = iA;
                                        tjfVar.I = 8;
                                        objF2 = jkfVar2.j((pbd) objF2, list15, tjfVar);
                                        if (objF2 != jc3Var) {
                                            i12 = iA;
                                            hjfVar2 = (hjf) objF2;
                                            size2 = hjfVar2.c() + i11;
                                            iA = hjfVar2.a() + i12;
                                            if (hjfVar2.b()) {
                                                return new hjf(size2, iA, true);
                                            }
                                        }
                                    }
                                }
                                return new hjf(size2, iA);
                            }
                        }
                    } else {
                        int i17 = pbdVar.a;
                        tjfVar.v = null;
                        tjfVar.w = null;
                        tjfVar.x = null;
                        tjfVar.I = 3;
                        objZ = jkfVar3.z(i17, tjfVar, list5);
                        if (objZ != jc3Var) {
                            return objZ;
                        }
                    }
                }
                return jc3Var;
            case 1:
                it = (Iterator) tjfVar.y;
                List list17 = tjfVar.x;
                List list18 = tjfVar.w;
                de6 de6Var5 = tjfVar.v;
                d26.N(objF2);
                list3 = list17;
                list2 = list18;
                de6Var2 = de6Var5;
                while (it.hasNext()) {
                    list6 = (List) it.next();
                    tjfVar.v = de6Var2;
                    tjfVar.w = list2;
                    tjfVar.x = list3;
                    tjfVar.y = it;
                    tjfVar.z = null;
                    tjfVar.I = 1;
                    if (utgVar.e(list6, tjfVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (list2.isEmpty()) {
                    return new hjf(list3.size(), 0);
                }
                tjfVar.v = de6Var2;
                tjfVar.w = list2;
                tjfVar.x = list3;
                tjfVar.y = null;
                tjfVar.z = null;
                tjfVar.I = 2;
                objA = jkfVar3.a(list2, tjfVar);
                if (objA != jc3Var) {
                    list4 = list3;
                    objF2 = objA;
                    de6 de6Var6 = de6Var2;
                    list5 = list2;
                    de6Var3 = de6Var6;
                    pbdVar = (pbd) objF2;
                    if (pbdVar.a()) {
                        int i18 = pbdVar.a;
                        tjfVar.v = null;
                        tjfVar.w = null;
                        tjfVar.x = null;
                        tjfVar.I = 3;
                        objZ = jkfVar3.z(i18, tjfVar, list5);
                        if (objZ != jc3Var) {
                            return objZ;
                        }
                    } else {
                        iterable = (List) pbdVar.d;
                        if (iterable == null) {
                            iterable = mp4.q;
                        }
                        iQ = kk8.Q(rl2.t0(iterable, 10));
                        if (iQ < 16) {
                            iQ = 16;
                        }
                        linkedHashMap = new LinkedHashMap(iQ);
                        while (r1.hasNext()) {
                            linkedHashMap.put(String.valueOf(((brf) obj4).d()), obj4);
                        }
                        if (de6Var3 == null) {
                            i = -1;
                        } else {
                            i = jjf.a[de6Var3.ordinal()];
                        }
                        if (i == -1) {
                            str = "plantowatch";
                        } else if (i != 2) {
                            str = "dropped";
                        } else {
                            str = "hold";
                        }
                        arrayList = new ArrayList();
                        arrayList2 = new ArrayList();
                        while (r12.hasNext()) {
                            brfVar = (brf) linkedHashMap.get(((fmc) obj5).a().b());
                            if (brfVar != null) {
                                strB = brfVar.b();
                            } else {
                                strB = null;
                            }
                            if (e77.i(strB, str)) {
                                arrayList.add(obj5);
                            } else {
                                arrayList2.add(obj5);
                            }
                        }
                        arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                        size = arrayList2.size();
                        i2 = 0;
                        while (i2 < size) {
                            Object obj10 = arrayList2.get(i2);
                            i2++;
                            bjb.x(((fmc) obj10).a().g(), arrayList3);
                            arrayList2 = arrayList2;
                            i15 = 900;
                        }
                        Iterator it6 = ql2.D0(arrayList3, i15).iterator();
                        list7 = list4;
                        list8 = arrayList;
                        list9 = arrayList2;
                        it2 = it6;
                        map = linkedHashMap;
                        while (it2.hasNext()) {
                            list11 = (List) it2.next();
                            tjfVar.v = null;
                            tjfVar.w = null;
                            tjfVar.x = list7;
                            tjfVar.y = map;
                            tjfVar.z = list8;
                            tjfVar.A = list9;
                            tjfVar.B = null;
                            tjfVar.C = it2;
                            tjfVar.D = null;
                            tjfVar.I = 4;
                            if (utgVar.e(list11, tjfVar) == jc3Var) {
                            }
                        }
                        arrayList4 = new ArrayList();
                        arrayList5 = new ArrayList();
                        while (r3.hasNext()) {
                            fmcVar3 = (fmc) obj7;
                            brfVar2 = (brf) map.get(fmcVar3.a().b());
                            if (brfVar2 != null) {
                                strA = brfVar2.a();
                            } else {
                                strA = null;
                            }
                            if (strA != null) {
                                iOrdinal = fmcVar3.a().j().ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal != 1) {
                                        czeVarD2 = fmcVar3.d();
                                        if (czeVarD2 != null) {
                                            iIntValue3 = 0;
                                        } else {
                                            iIntValue3 = 0;
                                        }
                                        if (iIntValue3 > 0) {
                                            czeVarD3 = fmcVar3.d();
                                            if (czeVarD3 != null) {
                                                iW = czeVarD3.w();
                                            } else {
                                                iW = 0;
                                            }
                                            if (iW > 0) {
                                            }
                                        }
                                    }
                                    arrayList5.add(obj7);
                                } else {
                                    n0aVarC2 = fmcVar3.c();
                                    if (n0aVarC2 != null) {
                                        d3jVar = n0aVarC2.h;
                                    } else {
                                        d3jVar = null;
                                    }
                                    if (d3jVar != d3j.u) {
                                        arrayList5.add(obj7);
                                    }
                                }
                            }
                            arrayList4.add(obj7);
                        }
                        size2 = list9.size() + list7.size();
                        if (!arrayList4.isEmpty()) {
                            ylfVar = ylfVar2;
                            iA = 0;
                            list14 = arrayList5;
                            if (!list14.isEmpty()) {
                                ylfVar.getClass();
                                uaf uafVarA3 = ylf.a(list14);
                                tjfVar.v = null;
                                tjfVar.w = null;
                                tjfVar.x = null;
                                tjfVar.y = null;
                                tjfVar.z = null;
                                tjfVar.A = null;
                                tjfVar.B = null;
                                tjfVar.C = list14;
                                tjfVar.D = jkfVar3;
                                tjfVar.E = size2;
                                tjfVar.F = iA;
                                tjfVar.I = 7;
                                objF = vofVar.f(uafVarA3, tjfVar);
                                if (objF != jc3Var) {
                                    list15 = list14;
                                    objF2 = objF;
                                    i11 = size2;
                                    jkfVar2 = jkfVar3;
                                    tjfVar.v = null;
                                    tjfVar.w = null;
                                    tjfVar.x = null;
                                    tjfVar.y = null;
                                    tjfVar.z = null;
                                    tjfVar.A = null;
                                    tjfVar.B = null;
                                    tjfVar.C = null;
                                    tjfVar.D = null;
                                    tjfVar.E = i11;
                                    tjfVar.F = iA;
                                    tjfVar.I = 8;
                                    objF2 = jkfVar2.j((pbd) objF2, list15, tjfVar);
                                    if (objF2 != jc3Var) {
                                        i12 = iA;
                                        hjfVar2 = (hjf) objF2;
                                        size2 = hjfVar2.c() + i11;
                                        iA = hjfVar2.a() + i12;
                                        if (hjfVar2.b()) {
                                            return new hjf(size2, iA, true);
                                        }
                                    }
                                }
                            }
                            return new hjf(size2, iA);
                        }
                        ylfVar2.getClass();
                        arrayList6 = new ArrayList();
                        size3 = arrayList4.size();
                        i3 = 0;
                        while (i3 < size3) {
                            obj2 = arrayList4.get(i3);
                            i3++;
                            if (((fmc) obj2).a().j() == wh9.u) {
                                arrayList6.add(obj2);
                            }
                        }
                        arrayList7 = new ArrayList();
                        size4 = arrayList6.size();
                        i4 = 0;
                        while (i4 < size4) {
                            Object obj11 = arrayList6.get(i4);
                            i4++;
                            fmcVar2 = (fmc) obj11;
                            czeVarD = fmcVar2.d();
                            if (czeVarD == null) {
                                arrayList6 = arrayList6;
                                ylfVar2 = ylfVar2;
                                zefVar = null;
                            } else {
                                numB = czeVarD.b();
                                if (numB != null) {
                                    iIntValue = numB.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                numI = czeVarD.i();
                                if (numI != null) {
                                    iIntValue2 = numI.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                int iW3 = czeVarD.w();
                                if (iIntValue <= 0) {
                                    if (iIntValue2 <= 0) {
                                        str2 = "watching";
                                    } else {
                                        str2 = "watching";
                                    }
                                } else if (iIntValue2 <= 0) {
                                    str2 = "watching";
                                } else {
                                    str2 = "watching";
                                }
                                if (str2.equals(str3)) {
                                    str2 = null;
                                }
                                if (str2 == null) {
                                    str2 = "watching";
                                }
                                String strY2 = czeVarD.y();
                                krf krfVarJ2 = ylf.j(czeVarD);
                                if (str2.equals("completed")) {
                                    strK = ylf.k(fmcVar2.a().r());
                                } else {
                                    strK = null;
                                }
                                zefVar = new zef(str2, strY2, krfVarJ2, strK);
                            }
                            if (zefVar != null) {
                                arrayList7.add(zefVar);
                            }
                            arrayList6 = arrayList6;
                            ylfVar2 = ylfVar2;
                            str3 = str3;
                        }
                        ylfVar = ylfVar2;
                        arrayList8 = new ArrayList();
                        size5 = arrayList4.size();
                        i5 = 0;
                        while (i5 < size5) {
                            obj = arrayList4.get(i5);
                            i5++;
                            if (((fmc) obj).a().j() == wh9.t) {
                                arrayList8.add(obj);
                            }
                        }
                        arrayList9 = new ArrayList();
                        size6 = arrayList8.size();
                        i6 = 0;
                        while (i6 < size6) {
                            Object obj12 = arrayList8.get(i6);
                            i6++;
                            fmcVar = (fmc) obj12;
                            n0aVarC = fmcVar.c();
                            if (n0aVarC == null) {
                                tefVar = null;
                            } else {
                                tefVar = new tef("completed", n0aVarC.f, ylf.i(n0aVarC), ylf.k(fmcVar.a().r()));
                            }
                            if (tefVar != null) {
                                arrayList9.add(tefVar);
                            }
                            arrayList8 = arrayList8;
                        }
                        if (arrayList7.isEmpty()) {
                            arrayList7 = null;
                        }
                        if (arrayList9.isEmpty()) {
                            arrayList9 = null;
                        }
                        l3f l3fVar2 = new l3f(arrayList7, arrayList9);
                        tjfVar.v = null;
                        tjfVar.w = null;
                        tjfVar.x = null;
                        tjfVar.y = null;
                        tjfVar.z = null;
                        tjfVar.A = null;
                        tjfVar.B = arrayList4;
                        tjfVar.C = arrayList5;
                        tjfVar.D = jkfVar3;
                        tjfVar.E = size2;
                        i7 = 0;
                        tjfVar.F = 0;
                        tjfVar.I = 5;
                        objA2 = vofVar.a(l3fVar2, tjfVar);
                        if (objA2 != jc3Var) {
                            jkfVar = jkfVar3;
                            list10 = arrayList5;
                            objF2 = objA2;
                            i8 = size2;
                            list12 = arrayList4;
                            List list19 = list12;
                            pbd pbdVar3 = (pbd) objF2;
                            tjfVar.v = null;
                            tjfVar.w = null;
                            tjfVar.x = null;
                            tjfVar.y = null;
                            tjfVar.z = null;
                            tjfVar.A = null;
                            tjfVar.B = null;
                            tjfVar.C = list10;
                            tjfVar.D = null;
                            tjfVar.E = i8;
                            tjfVar.F = i7;
                            tjfVar.I = 6;
                            jkfVar.getClass();
                            int i19 = pbdVar3.a;
                            boolean zA2 = pbdVar3.a();
                            o3fVar = (o3f) pbdVar3.d;
                            if (o3fVar != null) {
                                nrfVarA = o3fVar.a();
                            } else {
                                nrfVarA = null;
                            }
                            objF2 = jkfVar.f(i19, zA2, nrfVarA, list19, null, null, tjfVar);
                            if (objF2 != jc3Var) {
                                list13 = list10;
                                i9 = i8;
                                i10 = i7;
                                tjfVar = tjfVar;
                                hjfVar = (hjf) objF2;
                                iC = hjfVar.c() + i9;
                                iA = hjfVar.a() + i10;
                                if (hjfVar.b()) {
                                    return new hjf(iC, iA, true);
                                }
                                list14 = list13;
                                size2 = iC;
                                if (!list14.isEmpty()) {
                                    ylfVar.getClass();
                                    uaf uafVarA4 = ylf.a(list14);
                                    tjfVar.v = null;
                                    tjfVar.w = null;
                                    tjfVar.x = null;
                                    tjfVar.y = null;
                                    tjfVar.z = null;
                                    tjfVar.A = null;
                                    tjfVar.B = null;
                                    tjfVar.C = list14;
                                    tjfVar.D = jkfVar3;
                                    tjfVar.E = size2;
                                    tjfVar.F = iA;
                                    tjfVar.I = 7;
                                    objF = vofVar.f(uafVarA4, tjfVar);
                                    if (objF != jc3Var) {
                                        list15 = list14;
                                        objF2 = objF;
                                        i11 = size2;
                                        jkfVar2 = jkfVar3;
                                        tjfVar.v = null;
                                        tjfVar.w = null;
                                        tjfVar.x = null;
                                        tjfVar.y = null;
                                        tjfVar.z = null;
                                        tjfVar.A = null;
                                        tjfVar.B = null;
                                        tjfVar.C = null;
                                        tjfVar.D = null;
                                        tjfVar.E = i11;
                                        tjfVar.F = iA;
                                        tjfVar.I = 8;
                                        objF2 = jkfVar2.j((pbd) objF2, list15, tjfVar);
                                        if (objF2 != jc3Var) {
                                            i12 = iA;
                                            hjfVar2 = (hjf) objF2;
                                            size2 = hjfVar2.c() + i11;
                                            iA = hjfVar2.a() + i12;
                                            if (hjfVar2.b()) {
                                                return new hjf(size2, iA, true);
                                            }
                                        }
                                    }
                                }
                                return new hjf(size2, iA);
                            }
                        }
                    }
                }
                return jc3Var;
            case 2:
                list4 = tjfVar.x;
                list5 = tjfVar.w;
                de6Var3 = tjfVar.v;
                d26.N(objF2);
                pbdVar = (pbd) objF2;
                if (pbdVar.a()) {
                    int i110 = pbdVar.a;
                    tjfVar.v = null;
                    tjfVar.w = null;
                    tjfVar.x = null;
                    tjfVar.I = 3;
                    objZ = jkfVar3.z(i110, tjfVar, list5);
                    if (objZ != jc3Var) {
                        return objZ;
                    }
                } else {
                    iterable = (List) pbdVar.d;
                    if (iterable == null) {
                        iterable = mp4.q;
                    }
                    iQ = kk8.Q(rl2.t0(iterable, 10));
                    if (iQ < 16) {
                        iQ = 16;
                    }
                    linkedHashMap = new LinkedHashMap(iQ);
                    while (r1.hasNext()) {
                        linkedHashMap.put(String.valueOf(((brf) obj4).d()), obj4);
                    }
                    if (de6Var3 == null) {
                        i = -1;
                    } else {
                        i = jjf.a[de6Var3.ordinal()];
                    }
                    if (i == -1) {
                        str = "plantowatch";
                    } else if (i != 2) {
                        str = "dropped";
                    } else {
                        str = "hold";
                    }
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    while (r12.hasNext()) {
                        brfVar = (brf) linkedHashMap.get(((fmc) obj5).a().b());
                        if (brfVar != null) {
                            strB = brfVar.b();
                        } else {
                            strB = null;
                        }
                        if (e77.i(strB, str)) {
                            arrayList.add(obj5);
                        } else {
                            arrayList2.add(obj5);
                        }
                    }
                    arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                    size = arrayList2.size();
                    i2 = 0;
                    while (i2 < size) {
                        Object obj13 = arrayList2.get(i2);
                        i2++;
                        bjb.x(((fmc) obj13).a().g(), arrayList3);
                        arrayList2 = arrayList2;
                        i15 = 900;
                    }
                    Iterator it7 = ql2.D0(arrayList3, i15).iterator();
                    list7 = list4;
                    list8 = arrayList;
                    list9 = arrayList2;
                    it2 = it7;
                    map = linkedHashMap;
                    while (it2.hasNext()) {
                        list11 = (List) it2.next();
                        tjfVar.v = null;
                        tjfVar.w = null;
                        tjfVar.x = list7;
                        tjfVar.y = map;
                        tjfVar.z = list8;
                        tjfVar.A = list9;
                        tjfVar.B = null;
                        tjfVar.C = it2;
                        tjfVar.D = null;
                        tjfVar.I = 4;
                        if (utgVar.e(list11, tjfVar) == jc3Var) {
                        }
                    }
                    arrayList4 = new ArrayList();
                    arrayList5 = new ArrayList();
                    while (r3.hasNext()) {
                        fmcVar3 = (fmc) obj7;
                        brfVar2 = (brf) map.get(fmcVar3.a().b());
                        if (brfVar2 != null) {
                            strA = brfVar2.a();
                        } else {
                            strA = null;
                        }
                        if (strA != null) {
                            iOrdinal = fmcVar3.a().j().ordinal();
                            if (iOrdinal != 0) {
                                if (iOrdinal != 1) {
                                    czeVarD2 = fmcVar3.d();
                                    if (czeVarD2 != null) {
                                        iIntValue3 = 0;
                                    } else {
                                        iIntValue3 = 0;
                                    }
                                    if (iIntValue3 > 0) {
                                        czeVarD3 = fmcVar3.d();
                                        if (czeVarD3 != null) {
                                            iW = czeVarD3.w();
                                        } else {
                                            iW = 0;
                                        }
                                        if (iW > 0) {
                                        }
                                    }
                                }
                                arrayList5.add(obj7);
                            } else {
                                n0aVarC2 = fmcVar3.c();
                                if (n0aVarC2 != null) {
                                    d3jVar = n0aVarC2.h;
                                } else {
                                    d3jVar = null;
                                }
                                if (d3jVar != d3j.u) {
                                    arrayList5.add(obj7);
                                }
                            }
                        }
                        arrayList4.add(obj7);
                    }
                    size2 = list9.size() + list7.size();
                    if (!arrayList4.isEmpty()) {
                        ylfVar = ylfVar2;
                        iA = 0;
                        list14 = arrayList5;
                        if (!list14.isEmpty()) {
                            ylfVar.getClass();
                            uaf uafVarA5 = ylf.a(list14);
                            tjfVar.v = null;
                            tjfVar.w = null;
                            tjfVar.x = null;
                            tjfVar.y = null;
                            tjfVar.z = null;
                            tjfVar.A = null;
                            tjfVar.B = null;
                            tjfVar.C = list14;
                            tjfVar.D = jkfVar3;
                            tjfVar.E = size2;
                            tjfVar.F = iA;
                            tjfVar.I = 7;
                            objF = vofVar.f(uafVarA5, tjfVar);
                            if (objF != jc3Var) {
                                list15 = list14;
                                objF2 = objF;
                                i11 = size2;
                                jkfVar2 = jkfVar3;
                                tjfVar.v = null;
                                tjfVar.w = null;
                                tjfVar.x = null;
                                tjfVar.y = null;
                                tjfVar.z = null;
                                tjfVar.A = null;
                                tjfVar.B = null;
                                tjfVar.C = null;
                                tjfVar.D = null;
                                tjfVar.E = i11;
                                tjfVar.F = iA;
                                tjfVar.I = 8;
                                objF2 = jkfVar2.j((pbd) objF2, list15, tjfVar);
                                if (objF2 != jc3Var) {
                                    i12 = iA;
                                    hjfVar2 = (hjf) objF2;
                                    size2 = hjfVar2.c() + i11;
                                    iA = hjfVar2.a() + i12;
                                    if (hjfVar2.b()) {
                                        return new hjf(size2, iA, true);
                                    }
                                }
                            }
                        }
                        return new hjf(size2, iA);
                    }
                    ylfVar2.getClass();
                    arrayList6 = new ArrayList();
                    size3 = arrayList4.size();
                    i3 = 0;
                    while (i3 < size3) {
                        obj2 = arrayList4.get(i3);
                        i3++;
                        if (((fmc) obj2).a().j() == wh9.u) {
                            arrayList6.add(obj2);
                        }
                    }
                    arrayList7 = new ArrayList();
                    size4 = arrayList6.size();
                    i4 = 0;
                    while (i4 < size4) {
                        Object obj14 = arrayList6.get(i4);
                        i4++;
                        fmcVar2 = (fmc) obj14;
                        czeVarD = fmcVar2.d();
                        if (czeVarD == null) {
                            arrayList6 = arrayList6;
                            ylfVar2 = ylfVar2;
                            zefVar = null;
                        } else {
                            numB = czeVarD.b();
                            if (numB != null) {
                                iIntValue = numB.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            numI = czeVarD.i();
                            if (numI != null) {
                                iIntValue2 = numI.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            int iW4 = czeVarD.w();
                            if (iIntValue <= 0) {
                                if (iIntValue2 <= 0) {
                                    str2 = "watching";
                                } else {
                                    str2 = "watching";
                                }
                            } else if (iIntValue2 <= 0) {
                                str2 = "watching";
                            } else {
                                str2 = "watching";
                            }
                            if (str2.equals(str3)) {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = "watching";
                            }
                            String strY3 = czeVarD.y();
                            krf krfVarJ3 = ylf.j(czeVarD);
                            if (str2.equals("completed")) {
                                strK = ylf.k(fmcVar2.a().r());
                            } else {
                                strK = null;
                            }
                            zefVar = new zef(str2, strY3, krfVarJ3, strK);
                        }
                        if (zefVar != null) {
                            arrayList7.add(zefVar);
                        }
                        arrayList6 = arrayList6;
                        ylfVar2 = ylfVar2;
                        str3 = str3;
                    }
                    ylfVar = ylfVar2;
                    arrayList8 = new ArrayList();
                    size5 = arrayList4.size();
                    i5 = 0;
                    while (i5 < size5) {
                        obj = arrayList4.get(i5);
                        i5++;
                        if (((fmc) obj).a().j() == wh9.t) {
                            arrayList8.add(obj);
                        }
                    }
                    arrayList9 = new ArrayList();
                    size6 = arrayList8.size();
                    i6 = 0;
                    while (i6 < size6) {
                        Object obj15 = arrayList8.get(i6);
                        i6++;
                        fmcVar = (fmc) obj15;
                        n0aVarC = fmcVar.c();
                        if (n0aVarC == null) {
                            tefVar = null;
                        } else {
                            tefVar = new tef("completed", n0aVarC.f, ylf.i(n0aVarC), ylf.k(fmcVar.a().r()));
                        }
                        if (tefVar != null) {
                            arrayList9.add(tefVar);
                        }
                        arrayList8 = arrayList8;
                    }
                    if (arrayList7.isEmpty()) {
                        arrayList7 = null;
                    }
                    if (arrayList9.isEmpty()) {
                        arrayList9 = null;
                    }
                    l3f l3fVar3 = new l3f(arrayList7, arrayList9);
                    tjfVar.v = null;
                    tjfVar.w = null;
                    tjfVar.x = null;
                    tjfVar.y = null;
                    tjfVar.z = null;
                    tjfVar.A = null;
                    tjfVar.B = arrayList4;
                    tjfVar.C = arrayList5;
                    tjfVar.D = jkfVar3;
                    tjfVar.E = size2;
                    i7 = 0;
                    tjfVar.F = 0;
                    tjfVar.I = 5;
                    objA2 = vofVar.a(l3fVar3, tjfVar);
                    if (objA2 != jc3Var) {
                        jkfVar = jkfVar3;
                        list10 = arrayList5;
                        objF2 = objA2;
                        i8 = size2;
                        list12 = arrayList4;
                        List list110 = list12;
                        pbd pbdVar4 = (pbd) objF2;
                        tjfVar.v = null;
                        tjfVar.w = null;
                        tjfVar.x = null;
                        tjfVar.y = null;
                        tjfVar.z = null;
                        tjfVar.A = null;
                        tjfVar.B = null;
                        tjfVar.C = list10;
                        tjfVar.D = null;
                        tjfVar.E = i8;
                        tjfVar.F = i7;
                        tjfVar.I = 6;
                        jkfVar.getClass();
                        int i111 = pbdVar4.a;
                        boolean zA3 = pbdVar4.a();
                        o3fVar = (o3f) pbdVar4.d;
                        if (o3fVar != null) {
                            nrfVarA = o3fVar.a();
                        } else {
                            nrfVarA = null;
                        }
                        objF2 = jkfVar.f(i111, zA3, nrfVarA, list110, null, null, tjfVar);
                        if (objF2 != jc3Var) {
                            list13 = list10;
                            i9 = i8;
                            i10 = i7;
                            tjfVar = tjfVar;
                            hjfVar = (hjf) objF2;
                            iC = hjfVar.c() + i9;
                            iA = hjfVar.a() + i10;
                            if (hjfVar.b()) {
                                return new hjf(iC, iA, true);
                            }
                            list14 = list13;
                            size2 = iC;
                            if (!list14.isEmpty()) {
                                ylfVar.getClass();
                                uaf uafVarA6 = ylf.a(list14);
                                tjfVar.v = null;
                                tjfVar.w = null;
                                tjfVar.x = null;
                                tjfVar.y = null;
                                tjfVar.z = null;
                                tjfVar.A = null;
                                tjfVar.B = null;
                                tjfVar.C = list14;
                                tjfVar.D = jkfVar3;
                                tjfVar.E = size2;
                                tjfVar.F = iA;
                                tjfVar.I = 7;
                                objF = vofVar.f(uafVarA6, tjfVar);
                                if (objF != jc3Var) {
                                    list15 = list14;
                                    objF2 = objF;
                                    i11 = size2;
                                    jkfVar2 = jkfVar3;
                                    tjfVar.v = null;
                                    tjfVar.w = null;
                                    tjfVar.x = null;
                                    tjfVar.y = null;
                                    tjfVar.z = null;
                                    tjfVar.A = null;
                                    tjfVar.B = null;
                                    tjfVar.C = null;
                                    tjfVar.D = null;
                                    tjfVar.E = i11;
                                    tjfVar.F = iA;
                                    tjfVar.I = 8;
                                    objF2 = jkfVar2.j((pbd) objF2, list15, tjfVar);
                                    if (objF2 != jc3Var) {
                                        i12 = iA;
                                        hjfVar2 = (hjf) objF2;
                                        size2 = hjfVar2.c() + i11;
                                        iA = hjfVar2.a() + i12;
                                        if (hjfVar2.b()) {
                                            return new hjf(size2, iA, true);
                                        }
                                    }
                                }
                            }
                            return new hjf(size2, iA);
                        }
                    }
                }
                return jc3Var;
            case 3:
                d26.N(objF2);
                return objF2;
            case 4:
                it2 = (Iterator) tjfVar.C;
                list9 = tjfVar.A;
                list8 = tjfVar.z;
                Map map2 = (Map) tjfVar.y;
                list7 = tjfVar.x;
                d26.N(objF2);
                map = map2;
                while (it2.hasNext()) {
                    list11 = (List) it2.next();
                    tjfVar.v = null;
                    tjfVar.w = null;
                    tjfVar.x = list7;
                    tjfVar.y = map;
                    tjfVar.z = list8;
                    tjfVar.A = list9;
                    tjfVar.B = null;
                    tjfVar.C = it2;
                    tjfVar.D = null;
                    tjfVar.I = 4;
                    if (utgVar.e(list11, tjfVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                arrayList4 = new ArrayList();
                arrayList5 = new ArrayList();
                while (r3.hasNext()) {
                    fmcVar3 = (fmc) obj7;
                    brfVar2 = (brf) map.get(fmcVar3.a().b());
                    if (brfVar2 != null) {
                        strA = brfVar2.a();
                    } else {
                        strA = null;
                    }
                    if (strA != null) {
                        iOrdinal = fmcVar3.a().j().ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                czeVarD2 = fmcVar3.d();
                                if (czeVarD2 != null) {
                                    iIntValue3 = 0;
                                } else {
                                    iIntValue3 = 0;
                                }
                                if (iIntValue3 > 0) {
                                    czeVarD3 = fmcVar3.d();
                                    if (czeVarD3 != null) {
                                        iW = czeVarD3.w();
                                    } else {
                                        iW = 0;
                                    }
                                    if (iW > 0) {
                                    }
                                }
                            }
                            arrayList5.add(obj7);
                        } else {
                            n0aVarC2 = fmcVar3.c();
                            if (n0aVarC2 != null) {
                                d3jVar = n0aVarC2.h;
                            } else {
                                d3jVar = null;
                            }
                            if (d3jVar != d3j.u) {
                                arrayList5.add(obj7);
                            }
                        }
                    }
                    arrayList4.add(obj7);
                }
                size2 = list9.size() + list7.size();
                if (!arrayList4.isEmpty()) {
                    ylfVar = ylfVar2;
                    iA = 0;
                    list14 = arrayList5;
                    if (!list14.isEmpty()) {
                        ylfVar.getClass();
                        uaf uafVarA7 = ylf.a(list14);
                        tjfVar.v = null;
                        tjfVar.w = null;
                        tjfVar.x = null;
                        tjfVar.y = null;
                        tjfVar.z = null;
                        tjfVar.A = null;
                        tjfVar.B = null;
                        tjfVar.C = list14;
                        tjfVar.D = jkfVar3;
                        tjfVar.E = size2;
                        tjfVar.F = iA;
                        tjfVar.I = 7;
                        objF = vofVar.f(uafVarA7, tjfVar);
                        if (objF != jc3Var) {
                            list15 = list14;
                            objF2 = objF;
                            i11 = size2;
                            jkfVar2 = jkfVar3;
                            tjfVar.v = null;
                            tjfVar.w = null;
                            tjfVar.x = null;
                            tjfVar.y = null;
                            tjfVar.z = null;
                            tjfVar.A = null;
                            tjfVar.B = null;
                            tjfVar.C = null;
                            tjfVar.D = null;
                            tjfVar.E = i11;
                            tjfVar.F = iA;
                            tjfVar.I = 8;
                            objF2 = jkfVar2.j((pbd) objF2, list15, tjfVar);
                            if (objF2 != jc3Var) {
                                i12 = iA;
                                hjfVar2 = (hjf) objF2;
                                size2 = hjfVar2.c() + i11;
                                iA = hjfVar2.a() + i12;
                                if (hjfVar2.b()) {
                                    return new hjf(size2, iA, true);
                                }
                            }
                        }
                    }
                    return new hjf(size2, iA);
                }
                ylfVar2.getClass();
                arrayList6 = new ArrayList();
                size3 = arrayList4.size();
                i3 = 0;
                while (i3 < size3) {
                    obj2 = arrayList4.get(i3);
                    i3++;
                    if (((fmc) obj2).a().j() == wh9.u) {
                        arrayList6.add(obj2);
                    }
                }
                arrayList7 = new ArrayList();
                size4 = arrayList6.size();
                i4 = 0;
                while (i4 < size4) {
                    Object obj16 = arrayList6.get(i4);
                    i4++;
                    fmcVar2 = (fmc) obj16;
                    czeVarD = fmcVar2.d();
                    if (czeVarD == null) {
                        arrayList6 = arrayList6;
                        ylfVar2 = ylfVar2;
                        zefVar = null;
                    } else {
                        numB = czeVarD.b();
                        if (numB != null) {
                            iIntValue = numB.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        numI = czeVarD.i();
                        if (numI != null) {
                            iIntValue2 = numI.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        int iW5 = czeVarD.w();
                        if (iIntValue <= 0) {
                            if (iIntValue2 <= 0) {
                                str2 = "watching";
                            } else {
                                str2 = "watching";
                            }
                        } else if (iIntValue2 <= 0) {
                            str2 = "watching";
                        } else {
                            str2 = "watching";
                        }
                        if (str2.equals(str3)) {
                            str2 = null;
                        }
                        if (str2 == null) {
                            str2 = "watching";
                        }
                        String strY4 = czeVarD.y();
                        krf krfVarJ4 = ylf.j(czeVarD);
                        if (str2.equals("completed")) {
                            strK = ylf.k(fmcVar2.a().r());
                        } else {
                            strK = null;
                        }
                        zefVar = new zef(str2, strY4, krfVarJ4, strK);
                    }
                    if (zefVar != null) {
                        arrayList7.add(zefVar);
                    }
                    arrayList6 = arrayList6;
                    ylfVar2 = ylfVar2;
                    str3 = str3;
                }
                ylfVar = ylfVar2;
                arrayList8 = new ArrayList();
                size5 = arrayList4.size();
                i5 = 0;
                while (i5 < size5) {
                    obj = arrayList4.get(i5);
                    i5++;
                    if (((fmc) obj).a().j() == wh9.t) {
                        arrayList8.add(obj);
                    }
                }
                arrayList9 = new ArrayList();
                size6 = arrayList8.size();
                i6 = 0;
                while (i6 < size6) {
                    Object obj17 = arrayList8.get(i6);
                    i6++;
                    fmcVar = (fmc) obj17;
                    n0aVarC = fmcVar.c();
                    if (n0aVarC == null) {
                        tefVar = null;
                    } else {
                        tefVar = new tef("completed", n0aVarC.f, ylf.i(n0aVarC), ylf.k(fmcVar.a().r()));
                    }
                    if (tefVar != null) {
                        arrayList9.add(tefVar);
                    }
                    arrayList8 = arrayList8;
                }
                if (arrayList7.isEmpty()) {
                    arrayList7 = null;
                }
                if (arrayList9.isEmpty()) {
                    arrayList9 = null;
                }
                l3f l3fVar4 = new l3f(arrayList7, arrayList9);
                tjfVar.v = null;
                tjfVar.w = null;
                tjfVar.x = null;
                tjfVar.y = null;
                tjfVar.z = null;
                tjfVar.A = null;
                tjfVar.B = arrayList4;
                tjfVar.C = arrayList5;
                tjfVar.D = jkfVar3;
                tjfVar.E = size2;
                i7 = 0;
                tjfVar.F = 0;
                tjfVar.I = 5;
                objA2 = vofVar.a(l3fVar4, tjfVar);
                if (objA2 != jc3Var) {
                    jkfVar = jkfVar3;
                    list10 = arrayList5;
                    objF2 = objA2;
                    i8 = size2;
                    list12 = arrayList4;
                    List list111 = list12;
                    pbd pbdVar5 = (pbd) objF2;
                    tjfVar.v = null;
                    tjfVar.w = null;
                    tjfVar.x = null;
                    tjfVar.y = null;
                    tjfVar.z = null;
                    tjfVar.A = null;
                    tjfVar.B = null;
                    tjfVar.C = list10;
                    tjfVar.D = null;
                    tjfVar.E = i8;
                    tjfVar.F = i7;
                    tjfVar.I = 6;
                    jkfVar.getClass();
                    int i112 = pbdVar5.a;
                    boolean zA4 = pbdVar5.a();
                    o3fVar = (o3f) pbdVar5.d;
                    if (o3fVar != null) {
                        nrfVarA = o3fVar.a();
                    } else {
                        nrfVarA = null;
                    }
                    objF2 = jkfVar.f(i112, zA4, nrfVarA, list111, null, null, tjfVar);
                    if (objF2 != jc3Var) {
                        list13 = list10;
                        i9 = i8;
                        i10 = i7;
                        tjfVar = tjfVar;
                        hjfVar = (hjf) objF2;
                        iC = hjfVar.c() + i9;
                        iA = hjfVar.a() + i10;
                        if (hjfVar.b()) {
                            return new hjf(iC, iA, true);
                        }
                        list14 = list13;
                        size2 = iC;
                        if (!list14.isEmpty()) {
                            ylfVar.getClass();
                            uaf uafVarA8 = ylf.a(list14);
                            tjfVar.v = null;
                            tjfVar.w = null;
                            tjfVar.x = null;
                            tjfVar.y = null;
                            tjfVar.z = null;
                            tjfVar.A = null;
                            tjfVar.B = null;
                            tjfVar.C = list14;
                            tjfVar.D = jkfVar3;
                            tjfVar.E = size2;
                            tjfVar.F = iA;
                            tjfVar.I = 7;
                            objF = vofVar.f(uafVarA8, tjfVar);
                            if (objF != jc3Var) {
                                list15 = list14;
                                objF2 = objF;
                                i11 = size2;
                                jkfVar2 = jkfVar3;
                                tjfVar.v = null;
                                tjfVar.w = null;
                                tjfVar.x = null;
                                tjfVar.y = null;
                                tjfVar.z = null;
                                tjfVar.A = null;
                                tjfVar.B = null;
                                tjfVar.C = null;
                                tjfVar.D = null;
                                tjfVar.E = i11;
                                tjfVar.F = iA;
                                tjfVar.I = 8;
                                objF2 = jkfVar2.j((pbd) objF2, list15, tjfVar);
                                if (objF2 != jc3Var) {
                                    i12 = iA;
                                    hjfVar2 = (hjf) objF2;
                                    size2 = hjfVar2.c() + i11;
                                    iA = hjfVar2.a() + i12;
                                    if (hjfVar2.b()) {
                                        return new hjf(size2, iA, true);
                                    }
                                }
                            }
                        }
                        return new hjf(size2, iA);
                    }
                }
                return jc3Var;
            case 5:
                int i20 = tjfVar.F;
                i8 = tjfVar.E;
                jkf jkfVar4 = tjfVar.D;
                List list20 = (List) tjfVar.C;
                List list21 = tjfVar.B;
                d26.N(objF2);
                ylfVar = ylfVar2;
                list10 = list20;
                i7 = i20;
                jkfVar = jkfVar4;
                list12 = list21;
                List list112 = list12;
                pbd pbdVar6 = (pbd) objF2;
                tjfVar.v = null;
                tjfVar.w = null;
                tjfVar.x = null;
                tjfVar.y = null;
                tjfVar.z = null;
                tjfVar.A = null;
                tjfVar.B = null;
                tjfVar.C = list10;
                tjfVar.D = null;
                tjfVar.E = i8;
                tjfVar.F = i7;
                tjfVar.I = 6;
                jkfVar.getClass();
                int i113 = pbdVar6.a;
                boolean zA5 = pbdVar6.a();
                o3fVar = (o3f) pbdVar6.d;
                if (o3fVar != null) {
                    nrfVarA = o3fVar.a();
                } else {
                    nrfVarA = null;
                }
                objF2 = jkfVar.f(i113, zA5, nrfVarA, list112, null, null, tjfVar);
                if (objF2 != jc3Var) {
                    list13 = list10;
                    i9 = i8;
                    i10 = i7;
                    tjfVar = tjfVar;
                    hjfVar = (hjf) objF2;
                    iC = hjfVar.c() + i9;
                    iA = hjfVar.a() + i10;
                    if (hjfVar.b()) {
                        return new hjf(iC, iA, true);
                    }
                    list14 = list13;
                    size2 = iC;
                    if (!list14.isEmpty()) {
                        ylfVar.getClass();
                        uaf uafVarA9 = ylf.a(list14);
                        tjfVar.v = null;
                        tjfVar.w = null;
                        tjfVar.x = null;
                        tjfVar.y = null;
                        tjfVar.z = null;
                        tjfVar.A = null;
                        tjfVar.B = null;
                        tjfVar.C = list14;
                        tjfVar.D = jkfVar3;
                        tjfVar.E = size2;
                        tjfVar.F = iA;
                        tjfVar.I = 7;
                        objF = vofVar.f(uafVarA9, tjfVar);
                        if (objF != jc3Var) {
                            list15 = list14;
                            objF2 = objF;
                            i11 = size2;
                            jkfVar2 = jkfVar3;
                            tjfVar.v = null;
                            tjfVar.w = null;
                            tjfVar.x = null;
                            tjfVar.y = null;
                            tjfVar.z = null;
                            tjfVar.A = null;
                            tjfVar.B = null;
                            tjfVar.C = null;
                            tjfVar.D = null;
                            tjfVar.E = i11;
                            tjfVar.F = iA;
                            tjfVar.I = 8;
                            objF2 = jkfVar2.j((pbd) objF2, list15, tjfVar);
                            if (objF2 != jc3Var) {
                                i12 = iA;
                                hjfVar2 = (hjf) objF2;
                                size2 = hjfVar2.c() + i11;
                                iA = hjfVar2.a() + i12;
                                if (hjfVar2.b()) {
                                    return new hjf(size2, iA, true);
                                }
                            }
                        }
                    }
                    return new hjf(size2, iA);
                }
                return jc3Var;
            case 6:
                i10 = tjfVar.F;
                i9 = tjfVar.E;
                List list22 = (List) tjfVar.C;
                d26.N(objF2);
                ylfVar = ylfVar2;
                list13 = list22;
                hjfVar = (hjf) objF2;
                iC = hjfVar.c() + i9;
                iA = hjfVar.a() + i10;
                if (hjfVar.b()) {
                    return new hjf(iC, iA, true);
                }
                list14 = list13;
                size2 = iC;
                if (!list14.isEmpty()) {
                    ylfVar.getClass();
                    uaf uafVarA10 = ylf.a(list14);
                    tjfVar.v = null;
                    tjfVar.w = null;
                    tjfVar.x = null;
                    tjfVar.y = null;
                    tjfVar.z = null;
                    tjfVar.A = null;
                    tjfVar.B = null;
                    tjfVar.C = list14;
                    tjfVar.D = jkfVar3;
                    tjfVar.E = size2;
                    tjfVar.F = iA;
                    tjfVar.I = 7;
                    objF = vofVar.f(uafVarA10, tjfVar);
                    if (objF != jc3Var) {
                        list15 = list14;
                        objF2 = objF;
                        i11 = size2;
                        jkfVar2 = jkfVar3;
                        tjfVar.v = null;
                        tjfVar.w = null;
                        tjfVar.x = null;
                        tjfVar.y = null;
                        tjfVar.z = null;
                        tjfVar.A = null;
                        tjfVar.B = null;
                        tjfVar.C = null;
                        tjfVar.D = null;
                        tjfVar.E = i11;
                        tjfVar.F = iA;
                        tjfVar.I = 8;
                        objF2 = jkfVar2.j((pbd) objF2, list15, tjfVar);
                        if (objF2 != jc3Var) {
                            i12 = iA;
                            hjfVar2 = (hjf) objF2;
                            size2 = hjfVar2.c() + i11;
                            iA = hjfVar2.a() + i12;
                            if (hjfVar2.b()) {
                                return new hjf(size2, iA, true);
                            }
                        }
                    }
                    return jc3Var;
                }
                return new hjf(size2, iA);
            case 7:
                int i21 = tjfVar.F;
                i11 = tjfVar.E;
                jkf jkfVar5 = tjfVar.D;
                List list23 = (List) tjfVar.C;
                d26.N(objF2);
                iA = i21;
                jkfVar2 = jkfVar5;
                list15 = list23;
                tjfVar.v = null;
                tjfVar.w = null;
                tjfVar.x = null;
                tjfVar.y = null;
                tjfVar.z = null;
                tjfVar.A = null;
                tjfVar.B = null;
                tjfVar.C = null;
                tjfVar.D = null;
                tjfVar.E = i11;
                tjfVar.F = iA;
                tjfVar.I = 8;
                objF2 = jkfVar2.j((pbd) objF2, list15, tjfVar);
                if (objF2 != jc3Var) {
                    i12 = iA;
                    hjfVar2 = (hjf) objF2;
                    size2 = hjfVar2.c() + i11;
                    iA = hjfVar2.a() + i12;
                    if (hjfVar2.b()) {
                        return new hjf(size2, iA, true);
                    }
                    return new hjf(size2, iA);
                }
                return jc3Var;
            case 8:
                i12 = tjfVar.F;
                i11 = tjfVar.E;
                d26.N(objF2);
                hjfVar2 = (hjf) objF2;
                size2 = hjfVar2.c() + i11;
                iA = hjfVar2.a() + i12;
                if (hjfVar2.b()) {
                    return new hjf(size2, iA, true);
                }
                return new hjf(size2, iA);
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 29161. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object o(java.util.List r30, defpackage.la3 r31) {
        /*
            Method dump skipped, instruction units count: 2916
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkf.o(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:156:0x043d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0464 A[LOOP:3: B:157:0x045e->B:159:0x0464, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:163:0x0493  */
    /* JADX WARN: Code duplicated, block: B:199:0x04f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:? A[LOOP:2: B:161:0x048d->B:201:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x04f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:? A[LOOP:7: B:99:0x02b9->B:214:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [mp4] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Throwable, java.util.List, pbd] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.lang.Object, java.util.ArrayList, java.util.HashSet, java.util.List, pbd] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.lang.Object, java.util.ArrayList, java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:160:0x0476 -> B:161:0x048d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object p(java.util.List r19, boolean r20, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 1350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkf.p(java.util.List, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x025c  */
    /* JADX WARN: Code duplicated, block: B:105:0x026c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0280  */
    /* JADX WARN: Code duplicated, block: B:108:0x0285  */
    /* JADX WARN: Code duplicated, block: B:112:0x0296  */
    /* JADX WARN: Code duplicated, block: B:117:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:119:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f0 A[LOOP:6: B:122:0x02ee->B:123:0x02f0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x031c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0348  */
    /* JADX WARN: Code duplicated, block: B:141:0x03ac A[LOOP:2: B:139:0x03a6->B:141:0x03ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:150:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:151:0x0407  */
    /* JADX WARN: Code duplicated, block: B:153:0x0427  */
    /* JADX WARN: Code duplicated, block: B:156:0x0462  */
    /* JADX WARN: Code duplicated, block: B:160:0x0485  */
    /* JADX WARN: Code duplicated, block: B:165:0x0484 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:? A[LOOP:0: B:143:0x03cd->B:167:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0484 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[LOOP:1: B:133:0x0342->B:171:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0294 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x02e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x0335 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0331 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x01de A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x012e  */
    /* JADX WARN: Code duplicated, block: B:36:0x013d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x013e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0144  */
    /* JADX WARN: Code duplicated, block: B:42:0x014f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0152  */
    /* JADX WARN: Code duplicated, block: B:46:0x0156  */
    /* JADX WARN: Code duplicated, block: B:49:0x0161  */
    /* JADX WARN: Code duplicated, block: B:51:0x0164  */
    /* JADX WARN: Code duplicated, block: B:54:0x0170  */
    /* JADX WARN: Code duplicated, block: B:55:0x0175  */
    /* JADX WARN: Code duplicated, block: B:57:0x0178  */
    /* JADX WARN: Code duplicated, block: B:61:0x0189  */
    /* JADX WARN: Code duplicated, block: B:63:0x0195  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:89:0x0213  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:93:0x022e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0245 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:96:0x0246  */
    /* JADX WARN: Code duplicated, block: B:98:0x024c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.Object, java.util.ArrayList, java.util.List, java.util.Map, vof] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.Object, java.util.ArrayList, java.util.List, java.util.Map, vof] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.ArrayList, java.util.List, java.util.Map, vof] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.List, vof] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v33, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.String] */
    public final Object q(List list, la3 la3Var) {
        wjf wjfVar;
        Object obj;
        vof vofVar;
        jc3 jc3Var;
        ?? r2;
        Object objE;
        List list2;
        pbd pbdVar;
        h9f h9fVar;
        ?? C;
        ?? B;
        Set setI;
        ?? A;
        ArrayList arrayList;
        Map linkedHashMap;
        ArrayList arrayList2;
        Object objA;
        fmc fmcVar;
        String strK;
        ugf ugfVarB;
        ?? k3bVar;
        krf krfVarA;
        Long lA;
        nrf nrfVarB;
        nrf nrfVarB2;
        Object objZ;
        ArrayList arrayList3;
        ArrayList arrayList4;
        List list3;
        Iterator it;
        Map map;
        List list4;
        ?? r3;
        pbd pbdVar2;
        List<brf> list5;
        int iQ;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList5;
        int size;
        int i;
        ArrayList arrayList6;
        int size2;
        int i2;
        int size3;
        int i3;
        Object obj2;
        Object obj3;
        zb7 zb7VarC;
        ?? D;
        Object objZ2;
        List list6;
        ArrayList arrayList7;
        Iterator it2;
        List list7;
        Iterator it3;
        List listN;
        String str;
        ?? r11;
        Object objC;
        List list8;
        hjf hjfVar;
        List list9;
        ?? r12;
        List list10;
        List list11;
        jkf jkfVar = this;
        List list12 = list;
        if (la3Var instanceof wjf) {
            wjfVar = (wjf) la3Var;
            int i4 = wjfVar.H;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                wjfVar.H = i4 - Integer.MIN_VALUE;
            } else {
                wjfVar = new wjf(jkfVar, la3Var);
            }
        } else {
            wjfVar = new wjf(jkfVar, la3Var);
        }
        wjf wjfVar2 = wjfVar;
        Object objE2 = wjfVar2.F;
        int i5 = wjfVar2.H;
        utg utgVar = jkfVar.d;
        ylf ylfVar = jkfVar.c;
        vof vofVar2 = jkfVar.a;
        List list13 = mp4.q;
        jc3 jc3Var2 = jc3.q;
        switch (i5) {
            case 0:
                d26.N(objE2);
                wjfVar2.v = list12;
                wjfVar2.w = vofVar2;
                wjfVar2.H = 1;
                Object objC2 = ylfVar.c(list12, false, wjfVar2);
                if (objC2 == jc3Var2) {
                    return jc3Var2;
                }
                obj = objC2;
                vofVar = vofVar2;
                wjfVar2.v = list12;
                wjfVar2.w = null;
                wjfVar2.H = 2;
                bm2 bm2Var = vofVar.a;
                qo6 qo6Var = qo6.c;
                sof sofVar = new sof((uaf) obj, (byte) 0);
                dff dffVar = new dff(bm2Var, (byte) 14);
                jc3Var = jc3Var2;
                r2 = 0;
                objE = bm2Var.e(qo6Var, "sync/history/edit-memos", sofVar, dffVar, wjfVar2);
                if (objE == jc3Var) {
                    return jc3Var;
                }
                list2 = list12;
                pbdVar = (pbd) objE;
                if (!pbdVar.a()) {
                    int i6 = pbdVar.a;
                    wjfVar2.v = r2;
                    wjfVar2.w = r2;
                    wjfVar2.H = 3;
                    objZ = jkfVar.z(i6, wjfVar2, list2);
                    if (objZ != jc3Var) {
                        return objZ;
                    }
                    return jc3Var;
                }
                h9fVar = (h9f) pbdVar.d;
                if (h9fVar != null || (nrfVarB2 = h9fVar.b()) == null) {
                    C = r2;
                } else {
                    C = nrfVarB2.c();
                }
                if (C == 0) {
                    C = list13;
                }
                if (h9fVar != null || (nrfVarB = h9fVar.b()) == null) {
                    B = r2;
                } else {
                    B = nrfVarB.b();
                }
                if (B == 0) {
                    B = list13;
                }
                setI = z6e.I(ql2.f1(C, B));
                if (h9fVar != null) {
                    A = h9fVar.a();
                } else {
                    A = r2;
                }
                if (A == 0) {
                    A = list13;
                }
                arrayList = new ArrayList();
                for (b9f b9fVar : A) {
                    ugfVarB = b9fVar.b();
                    if (ugfVarB != null || (krfVarA = ugfVarB.a()) == null || (lA = krfVarA.a()) == null) {
                        k3bVar = r2;
                    } else {
                        String strValueOf = String.valueOf(lA.longValue());
                        e9f e9fVarA = b9fVar.a();
                        ?? A2 = e9fVarA != null ? e9fVarA.a() : r2;
                        if (A2 == 0) {
                            A2 = "";
                        }
                        k3bVar = new k3b(strValueOf, "Simkl refused the note: ".concat(A2));
                    }
                    if (k3bVar != 0) {
                        arrayList.add(k3bVar);
                    }
                }
                linkedHashMap = new LinkedHashMap(jk8.b0(arrayList));
                arrayList2 = new ArrayList();
                for (Object obj4 : list2) {
                    fmcVar = (fmc) obj4;
                    if (!setI.contains(fmcVar.a().b()) && (strK = fmcVar.a().k()) != null && !xcg.X0(strK)) {
                        arrayList2.add(obj4);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    wjfVar2.v = list2;
                    wjfVar2.w = r2;
                    wjfVar2.x = linkedHashMap;
                    wjfVar2.y = arrayList2;
                    wjfVar2.z = r2;
                    wjfVar2.H = 4;
                    objA = jkfVar.a(arrayList2, wjfVar2);
                    r3 = r2;
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                    pbdVar2 = (pbd) objA;
                    if (!pbdVar2.a()) {
                        int i7 = pbdVar2.a;
                        wjfVar2.v = r3;
                        wjfVar2.w = r3;
                        wjfVar2.x = r3;
                        wjfVar2.y = r3;
                        wjfVar2.z = r3;
                        wjfVar2.A = r3;
                        wjfVar2.H = 5;
                        objZ2 = jkfVar.z(i7, wjfVar2, list2);
                        if (objZ2 != jc3Var) {
                            return objZ2;
                        }
                        return jc3Var;
                    }
                    list5 = (List) pbdVar2.d;
                    if (list5 == null) {
                        list5 = list13;
                    }
                    iQ = kk8.Q(rl2.t0(list5, 10));
                    if (iQ < 16) {
                        iQ = 16;
                    }
                    linkedHashMap2 = new LinkedHashMap(iQ);
                    for (brf brfVar : list5) {
                        String strValueOf2 = String.valueOf(brfVar.d());
                        zb7VarC = brfVar.c();
                        if (zb7VarC != null) {
                            D = xa7.d(zb7VarC);
                        } else {
                            D = r3;
                        }
                        linkedHashMap2.put(strValueOf2, D);
                    }
                    arrayList5 = new ArrayList();
                    size = arrayList2.size();
                    i = 0;
                    while (i < size) {
                        obj3 = arrayList2.get(i);
                        i++;
                        if (e77.i(linkedHashMap2.get(((fmc) obj3).a().b()), Boolean.FALSE)) {
                            arrayList5.add(obj3);
                        }
                    }
                    arrayList6 = new ArrayList();
                    size2 = arrayList2.size();
                    i2 = 0;
                    while (i2 < size2) {
                        obj2 = arrayList2.get(i2);
                        i2++;
                        ArrayList arrayList8 = arrayList2;
                        if (e77.i(linkedHashMap2.get(((fmc) obj2).a().b()), Boolean.TRUE)) {
                            arrayList6.add(obj2);
                        }
                        arrayList2 = arrayList8;
                    }
                    size3 = arrayList6.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj5 = arrayList6.get(i3);
                        i3++;
                        linkedHashMap.put(((fmc) obj5).a().b(), "Simkl cannot store this note");
                    }
                    list13 = arrayList5;
                }
                arrayList3 = new ArrayList();
                arrayList4 = new ArrayList();
                for (Object obj6 : list2) {
                    if (linkedHashMap.containsKey(((fmc) obj6).a().b())) {
                        arrayList3.add(obj6);
                    } else {
                        arrayList4.add(obj6);
                    }
                }
                list3 = arrayList3;
                it = arrayList3.iterator();
                map = linkedHashMap;
                list4 = list13;
                list6 = arrayList4;
                while (it.hasNext()) {
                    fmc fmcVar2 = (fmc) it.next();
                    listN = bn1.N(new Long(fmcVar2.a().g()));
                    str = (String) jk8.R(fmcVar2.a().b(), map);
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = map;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = list6;
                    wjfVar2.C = null;
                    wjfVar2.D = it;
                    wjfVar2.E = null;
                    wjfVar2.H = 6;
                    if (utgVar.w(wjfVar2, str, listN) == jc3Var) {
                        return jc3Var;
                    }
                }
                List listE1 = ql2.e1(list6, ql2.D1(list4));
                arrayList7 = new ArrayList(rl2.t0(listE1, 10));
                it2 = listE1.iterator();
                while (it2.hasNext()) {
                    bjb.x(((fmc) it2.next()).a().g(), arrayList7);
                }
                Iterator it4 = ql2.D0(arrayList7, 900).iterator();
                list7 = listE1;
                it3 = it4;
                while (it3.hasNext()) {
                    list9 = (List) it3.next();
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = null;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = null;
                    wjfVar2.C = list7;
                    wjfVar2.D = null;
                    wjfVar2.E = it3;
                    wjfVar2.H = 7;
                    if (utgVar.e(list9, wjfVar2) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (list4.isEmpty()) {
                    hjfVar = new hjf(0, 0);
                } else {
                    r11 = 0;
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = null;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = null;
                    wjfVar2.C = list7;
                    wjfVar2.D = jkfVar;
                    wjfVar2.E = vofVar2;
                    wjfVar2.H = 8;
                    objC = ylfVar.c(list4, true, wjfVar2);
                    if (objC != jc3Var) {
                        return jc3Var;
                    }
                    List list14 = list7;
                    objE2 = objC;
                    list8 = list14;
                    wjfVar2.v = r11;
                    wjfVar2.w = r11;
                    wjfVar2.x = r11;
                    wjfVar2.y = r11;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = r11;
                    wjfVar2.C = list8;
                    wjfVar2.D = jkfVar;
                    wjfVar2.E = r11;
                    wjfVar2.H = 9;
                    bm2 bm2Var2 = vofVar2.a;
                    objE2 = bm2Var2.e(qo6.c, "sync/history", new hyd(objE2, (Object) r11, (byte) 13), new dff(bm2Var2, (byte) 9), wjfVar2);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                    wjfVar2 = wjfVar2;
                    r12 = r11;
                    wjfVar2.v = r12;
                    wjfVar2.w = r12;
                    wjfVar2.x = r12;
                    wjfVar2.y = r12;
                    wjfVar2.z = r12;
                    wjfVar2.A = list3;
                    wjfVar2.B = r12;
                    wjfVar2.C = list8;
                    wjfVar2.D = r12;
                    wjfVar2.H = 10;
                    objE2 = h(jkfVar, (pbd) objE2, list4, wjfVar2, 12);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                    list10 = list8;
                    list11 = list3;
                    hjf hjfVar2 = (hjf) objE2;
                    list7 = list10;
                    hjfVar = hjfVar2;
                    list3 = list11;
                }
                return new hjf(hjfVar.c() + list7.size(), hjfVar.a() + list3.size(), hjfVar.b());
            case 1:
                vof vofVar3 = wjfVar2.w;
                List list15 = wjfVar2.v;
                d26.N(objE2);
                vofVar = vofVar3;
                list12 = list15;
                obj = objE2;
                wjfVar2.v = list12;
                wjfVar2.w = null;
                wjfVar2.H = 2;
                bm2 bm2Var3 = vofVar.a;
                qo6 qo6Var2 = qo6.c;
                sof sofVar2 = new sof((uaf) obj, (byte) 0);
                dff dffVar2 = new dff(bm2Var3, (byte) 14);
                jc3Var = jc3Var2;
                r2 = 0;
                objE = bm2Var3.e(qo6Var2, "sync/history/edit-memos", sofVar2, dffVar2, wjfVar2);
                if (objE == jc3Var) {
                    return jc3Var;
                }
                list2 = list12;
                pbdVar = (pbd) objE;
                if (!pbdVar.a()) {
                    int i8 = pbdVar.a;
                    wjfVar2.v = r2;
                    wjfVar2.w = r2;
                    wjfVar2.H = 3;
                    objZ = jkfVar.z(i8, wjfVar2, list2);
                    if (objZ != jc3Var) {
                        return objZ;
                    }
                    return jc3Var;
                }
                h9fVar = (h9f) pbdVar.d;
                if (h9fVar != null) {
                    C = r2;
                } else {
                    C = r2;
                }
                if (C == 0) {
                    C = list13;
                }
                if (h9fVar != null) {
                    B = r2;
                } else {
                    B = r2;
                }
                if (B == 0) {
                    B = list13;
                }
                setI = z6e.I(ql2.f1(C, B));
                if (h9fVar != null) {
                    A = h9fVar.a();
                } else {
                    A = r2;
                }
                if (A == 0) {
                    A = list13;
                }
                arrayList = new ArrayList();
                while (r1.hasNext()) {
                    ugfVarB = b9fVar.b();
                    if (ugfVarB != null) {
                        k3bVar = r2;
                    } else {
                        k3bVar = r2;
                    }
                    if (k3bVar != 0) {
                        arrayList.add(k3bVar);
                    }
                }
                linkedHashMap = new LinkedHashMap(jk8.b0(arrayList));
                arrayList2 = new ArrayList();
                while (r7.hasNext()) {
                    fmcVar = (fmc) obj4;
                    if (!setI.contains(fmcVar.a().b())) {
                    }
                }
                if (!arrayList2.isEmpty()) {
                    wjfVar2.v = list2;
                    wjfVar2.w = r2;
                    wjfVar2.x = linkedHashMap;
                    wjfVar2.y = arrayList2;
                    wjfVar2.z = r2;
                    wjfVar2.H = 4;
                    objA = jkfVar.a(arrayList2, wjfVar2);
                    r3 = r2;
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                    pbdVar2 = (pbd) objA;
                    if (!pbdVar2.a()) {
                        int i9 = pbdVar2.a;
                        wjfVar2.v = r3;
                        wjfVar2.w = r3;
                        wjfVar2.x = r3;
                        wjfVar2.y = r3;
                        wjfVar2.z = r3;
                        wjfVar2.A = r3;
                        wjfVar2.H = 5;
                        objZ2 = jkfVar.z(i9, wjfVar2, list2);
                        if (objZ2 != jc3Var) {
                            return objZ2;
                        }
                        return jc3Var;
                    }
                    list5 = (List) pbdVar2.d;
                    if (list5 == null) {
                        list5 = list13;
                    }
                    iQ = kk8.Q(rl2.t0(list5, 10));
                    if (iQ < 16) {
                        iQ = 16;
                    }
                    linkedHashMap2 = new LinkedHashMap(iQ);
                    while (r4.hasNext()) {
                        String strValueOf3 = String.valueOf(brfVar.d());
                        zb7VarC = brfVar.c();
                        if (zb7VarC != null) {
                            D = xa7.d(zb7VarC);
                        } else {
                            D = r3;
                        }
                        linkedHashMap2.put(strValueOf3, D);
                    }
                    arrayList5 = new ArrayList();
                    size = arrayList2.size();
                    i = 0;
                    while (i < size) {
                        obj3 = arrayList2.get(i);
                        i++;
                        if (e77.i(linkedHashMap2.get(((fmc) obj3).a().b()), Boolean.FALSE)) {
                            arrayList5.add(obj3);
                        }
                    }
                    arrayList6 = new ArrayList();
                    size2 = arrayList2.size();
                    i2 = 0;
                    while (i2 < size2) {
                        obj2 = arrayList2.get(i2);
                        i2++;
                        ArrayList arrayList9 = arrayList2;
                        if (e77.i(linkedHashMap2.get(((fmc) obj2).a().b()), Boolean.TRUE)) {
                            arrayList6.add(obj2);
                        }
                        arrayList2 = arrayList9;
                    }
                    size3 = arrayList6.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj7 = arrayList6.get(i3);
                        i3++;
                        linkedHashMap.put(((fmc) obj7).a().b(), "Simkl cannot store this note");
                    }
                    list13 = arrayList5;
                }
                arrayList3 = new ArrayList();
                arrayList4 = new ArrayList();
                while (r4.hasNext()) {
                    if (linkedHashMap.containsKey(((fmc) obj6).a().b())) {
                        arrayList3.add(obj6);
                    } else {
                        arrayList4.add(obj6);
                    }
                }
                list3 = arrayList3;
                it = arrayList3.iterator();
                map = linkedHashMap;
                list4 = list13;
                list6 = arrayList4;
                while (it.hasNext()) {
                    fmc fmcVar3 = (fmc) it.next();
                    listN = bn1.N(new Long(fmcVar3.a().g()));
                    str = (String) jk8.R(fmcVar3.a().b(), map);
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = map;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = list6;
                    wjfVar2.C = null;
                    wjfVar2.D = it;
                    wjfVar2.E = null;
                    wjfVar2.H = 6;
                    if (utgVar.w(wjfVar2, str, listN) == jc3Var) {
                        return jc3Var;
                    }
                }
                List listE2 = ql2.e1(list6, ql2.D1(list4));
                arrayList7 = new ArrayList(rl2.t0(listE2, 10));
                it2 = listE2.iterator();
                while (it2.hasNext()) {
                    bjb.x(((fmc) it2.next()).a().g(), arrayList7);
                }
                Iterator it5 = ql2.D0(arrayList7, 900).iterator();
                list7 = listE2;
                it3 = it5;
                while (it3.hasNext()) {
                    list9 = (List) it3.next();
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = null;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = null;
                    wjfVar2.C = list7;
                    wjfVar2.D = null;
                    wjfVar2.E = it3;
                    wjfVar2.H = 7;
                    if (utgVar.e(list9, wjfVar2) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (list4.isEmpty()) {
                    hjfVar = new hjf(0, 0);
                } else {
                    r11 = 0;
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = null;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = null;
                    wjfVar2.C = list7;
                    wjfVar2.D = jkfVar;
                    wjfVar2.E = vofVar2;
                    wjfVar2.H = 8;
                    objC = ylfVar.c(list4, true, wjfVar2);
                    if (objC != jc3Var) {
                        return jc3Var;
                    }
                    List list16 = list7;
                    objE2 = objC;
                    list8 = list16;
                    wjfVar2.v = r11;
                    wjfVar2.w = r11;
                    wjfVar2.x = r11;
                    wjfVar2.y = r11;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = r11;
                    wjfVar2.C = list8;
                    wjfVar2.D = jkfVar;
                    wjfVar2.E = r11;
                    wjfVar2.H = 9;
                    bm2 bm2Var4 = vofVar2.a;
                    objE2 = bm2Var4.e(qo6.c, "sync/history", new hyd(objE2, (Object) r11, (byte) 13), new dff(bm2Var4, (byte) 9), wjfVar2);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                    wjfVar2 = wjfVar2;
                    r12 = r11;
                    wjfVar2.v = r12;
                    wjfVar2.w = r12;
                    wjfVar2.x = r12;
                    wjfVar2.y = r12;
                    wjfVar2.z = r12;
                    wjfVar2.A = list3;
                    wjfVar2.B = r12;
                    wjfVar2.C = list8;
                    wjfVar2.D = r12;
                    wjfVar2.H = 10;
                    objE2 = h(jkfVar, (pbd) objE2, list4, wjfVar2, 12);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                    list10 = list8;
                    list11 = list3;
                    hjf hjfVar3 = (hjf) objE2;
                    list7 = list10;
                    hjfVar = hjfVar3;
                    list3 = list11;
                }
                return new hjf(hjfVar.c() + list7.size(), hjfVar.a() + list3.size(), hjfVar.b());
            case 2:
                list12 = wjfVar2.v;
                d26.N(objE2);
                objE = objE2;
                r2 = 0;
                jc3Var = jc3Var2;
                list2 = list12;
                pbdVar = (pbd) objE;
                if (!pbdVar.a()) {
                    int i10 = pbdVar.a;
                    wjfVar2.v = r2;
                    wjfVar2.w = r2;
                    wjfVar2.H = 3;
                    objZ = jkfVar.z(i10, wjfVar2, list2);
                    if (objZ != jc3Var) {
                        return objZ;
                    }
                    return jc3Var;
                }
                h9fVar = (h9f) pbdVar.d;
                if (h9fVar != null) {
                    C = r2;
                } else {
                    C = r2;
                }
                if (C == 0) {
                    C = list13;
                }
                if (h9fVar != null) {
                    B = r2;
                } else {
                    B = r2;
                }
                if (B == 0) {
                    B = list13;
                }
                setI = z6e.I(ql2.f1(C, B));
                if (h9fVar != null) {
                    A = h9fVar.a();
                } else {
                    A = r2;
                }
                if (A == 0) {
                    A = list13;
                }
                arrayList = new ArrayList();
                while (r1.hasNext()) {
                    ugfVarB = b9fVar.b();
                    if (ugfVarB != null) {
                        k3bVar = r2;
                    } else {
                        k3bVar = r2;
                    }
                    if (k3bVar != 0) {
                        arrayList.add(k3bVar);
                    }
                }
                linkedHashMap = new LinkedHashMap(jk8.b0(arrayList));
                arrayList2 = new ArrayList();
                while (r7.hasNext()) {
                    fmcVar = (fmc) obj4;
                    if (!setI.contains(fmcVar.a().b())) {
                    }
                }
                if (!arrayList2.isEmpty()) {
                    wjfVar2.v = list2;
                    wjfVar2.w = r2;
                    wjfVar2.x = linkedHashMap;
                    wjfVar2.y = arrayList2;
                    wjfVar2.z = r2;
                    wjfVar2.H = 4;
                    objA = jkfVar.a(arrayList2, wjfVar2);
                    r3 = r2;
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                    pbdVar2 = (pbd) objA;
                    if (!pbdVar2.a()) {
                        int i11 = pbdVar2.a;
                        wjfVar2.v = r3;
                        wjfVar2.w = r3;
                        wjfVar2.x = r3;
                        wjfVar2.y = r3;
                        wjfVar2.z = r3;
                        wjfVar2.A = r3;
                        wjfVar2.H = 5;
                        objZ2 = jkfVar.z(i11, wjfVar2, list2);
                        if (objZ2 != jc3Var) {
                            return objZ2;
                        }
                        return jc3Var;
                    }
                    list5 = (List) pbdVar2.d;
                    if (list5 == null) {
                        list5 = list13;
                    }
                    iQ = kk8.Q(rl2.t0(list5, 10));
                    if (iQ < 16) {
                        iQ = 16;
                    }
                    linkedHashMap2 = new LinkedHashMap(iQ);
                    while (r4.hasNext()) {
                        String strValueOf4 = String.valueOf(brfVar.d());
                        zb7VarC = brfVar.c();
                        if (zb7VarC != null) {
                            D = xa7.d(zb7VarC);
                        } else {
                            D = r3;
                        }
                        linkedHashMap2.put(strValueOf4, D);
                    }
                    arrayList5 = new ArrayList();
                    size = arrayList2.size();
                    i = 0;
                    while (i < size) {
                        obj3 = arrayList2.get(i);
                        i++;
                        if (e77.i(linkedHashMap2.get(((fmc) obj3).a().b()), Boolean.FALSE)) {
                            arrayList5.add(obj3);
                        }
                    }
                    arrayList6 = new ArrayList();
                    size2 = arrayList2.size();
                    i2 = 0;
                    while (i2 < size2) {
                        obj2 = arrayList2.get(i2);
                        i2++;
                        ArrayList arrayList10 = arrayList2;
                        if (e77.i(linkedHashMap2.get(((fmc) obj2).a().b()), Boolean.TRUE)) {
                            arrayList6.add(obj2);
                        }
                        arrayList2 = arrayList10;
                    }
                    size3 = arrayList6.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj8 = arrayList6.get(i3);
                        i3++;
                        linkedHashMap.put(((fmc) obj8).a().b(), "Simkl cannot store this note");
                    }
                    list13 = arrayList5;
                }
                arrayList3 = new ArrayList();
                arrayList4 = new ArrayList();
                while (r4.hasNext()) {
                    if (linkedHashMap.containsKey(((fmc) obj6).a().b())) {
                        arrayList3.add(obj6);
                    } else {
                        arrayList4.add(obj6);
                    }
                }
                list3 = arrayList3;
                it = arrayList3.iterator();
                map = linkedHashMap;
                list4 = list13;
                list6 = arrayList4;
                while (it.hasNext()) {
                    fmc fmcVar4 = (fmc) it.next();
                    listN = bn1.N(new Long(fmcVar4.a().g()));
                    str = (String) jk8.R(fmcVar4.a().b(), map);
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = map;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = list6;
                    wjfVar2.C = null;
                    wjfVar2.D = it;
                    wjfVar2.E = null;
                    wjfVar2.H = 6;
                    if (utgVar.w(wjfVar2, str, listN) == jc3Var) {
                        return jc3Var;
                    }
                }
                List listE3 = ql2.e1(list6, ql2.D1(list4));
                arrayList7 = new ArrayList(rl2.t0(listE3, 10));
                it2 = listE3.iterator();
                while (it2.hasNext()) {
                    bjb.x(((fmc) it2.next()).a().g(), arrayList7);
                }
                Iterator it6 = ql2.D0(arrayList7, 900).iterator();
                list7 = listE3;
                it3 = it6;
                while (it3.hasNext()) {
                    list9 = (List) it3.next();
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = null;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = null;
                    wjfVar2.C = list7;
                    wjfVar2.D = null;
                    wjfVar2.E = it3;
                    wjfVar2.H = 7;
                    if (utgVar.e(list9, wjfVar2) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (list4.isEmpty()) {
                    hjfVar = new hjf(0, 0);
                } else {
                    r11 = 0;
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = null;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = null;
                    wjfVar2.C = list7;
                    wjfVar2.D = jkfVar;
                    wjfVar2.E = vofVar2;
                    wjfVar2.H = 8;
                    objC = ylfVar.c(list4, true, wjfVar2);
                    if (objC != jc3Var) {
                        return jc3Var;
                    }
                    List list17 = list7;
                    objE2 = objC;
                    list8 = list17;
                    wjfVar2.v = r11;
                    wjfVar2.w = r11;
                    wjfVar2.x = r11;
                    wjfVar2.y = r11;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = r11;
                    wjfVar2.C = list8;
                    wjfVar2.D = jkfVar;
                    wjfVar2.E = r11;
                    wjfVar2.H = 9;
                    bm2 bm2Var5 = vofVar2.a;
                    objE2 = bm2Var5.e(qo6.c, "sync/history", new hyd(objE2, (Object) r11, (byte) 13), new dff(bm2Var5, (byte) 9), wjfVar2);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                    wjfVar2 = wjfVar2;
                    r12 = r11;
                    wjfVar2.v = r12;
                    wjfVar2.w = r12;
                    wjfVar2.x = r12;
                    wjfVar2.y = r12;
                    wjfVar2.z = r12;
                    wjfVar2.A = list3;
                    wjfVar2.B = r12;
                    wjfVar2.C = list8;
                    wjfVar2.D = r12;
                    wjfVar2.H = 10;
                    objE2 = h(jkfVar, (pbd) objE2, list4, wjfVar2, 12);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                    list10 = list8;
                    list11 = list3;
                    hjf hjfVar4 = (hjf) objE2;
                    list7 = list10;
                    hjfVar = hjfVar4;
                    list3 = list11;
                }
                return new hjf(hjfVar.c() + list7.size(), hjfVar.a() + list3.size(), hjfVar.b());
            case 3:
                d26.N(objE2);
                return objE2;
            case 4:
                arrayList2 = wjfVar2.y;
                Map map2 = wjfVar2.x;
                list2 = wjfVar2.v;
                d26.N(objE2);
                objA = objE2;
                r3 = 0;
                linkedHashMap = map2;
                jc3Var = jc3Var2;
                pbdVar2 = (pbd) objA;
                if (!pbdVar2.a()) {
                    int i12 = pbdVar2.a;
                    wjfVar2.v = r3;
                    wjfVar2.w = r3;
                    wjfVar2.x = r3;
                    wjfVar2.y = r3;
                    wjfVar2.z = r3;
                    wjfVar2.A = r3;
                    wjfVar2.H = 5;
                    objZ2 = jkfVar.z(i12, wjfVar2, list2);
                    if (objZ2 != jc3Var) {
                        return objZ2;
                    }
                    return jc3Var;
                }
                list5 = (List) pbdVar2.d;
                if (list5 == null) {
                    list5 = list13;
                }
                iQ = kk8.Q(rl2.t0(list5, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                linkedHashMap2 = new LinkedHashMap(iQ);
                while (r4.hasNext()) {
                    String strValueOf5 = String.valueOf(brfVar.d());
                    zb7VarC = brfVar.c();
                    if (zb7VarC != null) {
                        D = xa7.d(zb7VarC);
                    } else {
                        D = r3;
                    }
                    linkedHashMap2.put(strValueOf5, D);
                }
                arrayList5 = new ArrayList();
                size = arrayList2.size();
                i = 0;
                while (i < size) {
                    obj3 = arrayList2.get(i);
                    i++;
                    if (e77.i(linkedHashMap2.get(((fmc) obj3).a().b()), Boolean.FALSE)) {
                        arrayList5.add(obj3);
                    }
                }
                arrayList6 = new ArrayList();
                size2 = arrayList2.size();
                i2 = 0;
                while (i2 < size2) {
                    obj2 = arrayList2.get(i2);
                    i2++;
                    ArrayList arrayList11 = arrayList2;
                    if (e77.i(linkedHashMap2.get(((fmc) obj2).a().b()), Boolean.TRUE)) {
                        arrayList6.add(obj2);
                    }
                    arrayList2 = arrayList11;
                }
                size3 = arrayList6.size();
                i3 = 0;
                while (i3 < size3) {
                    Object obj9 = arrayList6.get(i3);
                    i3++;
                    linkedHashMap.put(((fmc) obj9).a().b(), "Simkl cannot store this note");
                }
                list13 = arrayList5;
                arrayList3 = new ArrayList();
                arrayList4 = new ArrayList();
                while (r4.hasNext()) {
                    if (linkedHashMap.containsKey(((fmc) obj6).a().b())) {
                        arrayList3.add(obj6);
                    } else {
                        arrayList4.add(obj6);
                    }
                }
                list3 = arrayList3;
                it = arrayList3.iterator();
                map = linkedHashMap;
                list4 = list13;
                list6 = arrayList4;
                while (it.hasNext()) {
                    fmc fmcVar5 = (fmc) it.next();
                    listN = bn1.N(new Long(fmcVar5.a().g()));
                    str = (String) jk8.R(fmcVar5.a().b(), map);
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = map;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = list6;
                    wjfVar2.C = null;
                    wjfVar2.D = it;
                    wjfVar2.E = null;
                    wjfVar2.H = 6;
                    if (utgVar.w(wjfVar2, str, listN) == jc3Var) {
                        return jc3Var;
                    }
                }
                List listE4 = ql2.e1(list6, ql2.D1(list4));
                arrayList7 = new ArrayList(rl2.t0(listE4, 10));
                it2 = listE4.iterator();
                while (it2.hasNext()) {
                    bjb.x(((fmc) it2.next()).a().g(), arrayList7);
                }
                Iterator it7 = ql2.D0(arrayList7, 900).iterator();
                list7 = listE4;
                it3 = it7;
                while (it3.hasNext()) {
                    list9 = (List) it3.next();
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = null;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = null;
                    wjfVar2.C = list7;
                    wjfVar2.D = null;
                    wjfVar2.E = it3;
                    wjfVar2.H = 7;
                    if (utgVar.e(list9, wjfVar2) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (list4.isEmpty()) {
                    hjfVar = new hjf(0, 0);
                } else {
                    r11 = 0;
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = null;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = null;
                    wjfVar2.C = list7;
                    wjfVar2.D = jkfVar;
                    wjfVar2.E = vofVar2;
                    wjfVar2.H = 8;
                    objC = ylfVar.c(list4, true, wjfVar2);
                    if (objC != jc3Var) {
                        return jc3Var;
                    }
                    List list18 = list7;
                    objE2 = objC;
                    list8 = list18;
                    wjfVar2.v = r11;
                    wjfVar2.w = r11;
                    wjfVar2.x = r11;
                    wjfVar2.y = r11;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = r11;
                    wjfVar2.C = list8;
                    wjfVar2.D = jkfVar;
                    wjfVar2.E = r11;
                    wjfVar2.H = 9;
                    bm2 bm2Var6 = vofVar2.a;
                    objE2 = bm2Var6.e(qo6.c, "sync/history", new hyd(objE2, (Object) r11, (byte) 13), new dff(bm2Var6, (byte) 9), wjfVar2);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                    wjfVar2 = wjfVar2;
                    r12 = r11;
                    wjfVar2.v = r12;
                    wjfVar2.w = r12;
                    wjfVar2.x = r12;
                    wjfVar2.y = r12;
                    wjfVar2.z = r12;
                    wjfVar2.A = list3;
                    wjfVar2.B = r12;
                    wjfVar2.C = list8;
                    wjfVar2.D = r12;
                    wjfVar2.H = 10;
                    objE2 = h(jkfVar, (pbd) objE2, list4, wjfVar2, 12);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                    list10 = list8;
                    list11 = list3;
                    hjf hjfVar5 = (hjf) objE2;
                    list7 = list10;
                    hjfVar = hjfVar5;
                    list3 = list11;
                }
                return new hjf(hjfVar.c() + list7.size(), hjfVar.a() + list3.size(), hjfVar.b());
            case 5:
                d26.N(objE2);
                return objE2;
            case 6:
                it = (Iterator) wjfVar2.D;
                List list19 = wjfVar2.B;
                list3 = wjfVar2.A;
                list4 = wjfVar2.z;
                map = wjfVar2.x;
                d26.N(objE2);
                list6 = list19;
                jc3Var = jc3Var2;
                while (it.hasNext()) {
                    fmc fmcVar6 = (fmc) it.next();
                    listN = bn1.N(new Long(fmcVar6.a().g()));
                    str = (String) jk8.R(fmcVar6.a().b(), map);
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = map;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = list6;
                    wjfVar2.C = null;
                    wjfVar2.D = it;
                    wjfVar2.E = null;
                    wjfVar2.H = 6;
                    if (utgVar.w(wjfVar2, str, listN) == jc3Var) {
                        return jc3Var;
                    }
                }
                List listE5 = ql2.e1(list6, ql2.D1(list4));
                arrayList7 = new ArrayList(rl2.t0(listE5, 10));
                it2 = listE5.iterator();
                while (it2.hasNext()) {
                    bjb.x(((fmc) it2.next()).a().g(), arrayList7);
                }
                Iterator it8 = ql2.D0(arrayList7, 900).iterator();
                list7 = listE5;
                it3 = it8;
                while (it3.hasNext()) {
                    list9 = (List) it3.next();
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = null;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = null;
                    wjfVar2.C = list7;
                    wjfVar2.D = null;
                    wjfVar2.E = it3;
                    wjfVar2.H = 7;
                    if (utgVar.e(list9, wjfVar2) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (list4.isEmpty()) {
                    hjfVar = new hjf(0, 0);
                } else {
                    r11 = 0;
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = null;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = null;
                    wjfVar2.C = list7;
                    wjfVar2.D = jkfVar;
                    wjfVar2.E = vofVar2;
                    wjfVar2.H = 8;
                    objC = ylfVar.c(list4, true, wjfVar2);
                    if (objC != jc3Var) {
                        return jc3Var;
                    }
                    List list110 = list7;
                    objE2 = objC;
                    list8 = list110;
                    wjfVar2.v = r11;
                    wjfVar2.w = r11;
                    wjfVar2.x = r11;
                    wjfVar2.y = r11;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = r11;
                    wjfVar2.C = list8;
                    wjfVar2.D = jkfVar;
                    wjfVar2.E = r11;
                    wjfVar2.H = 9;
                    bm2 bm2Var7 = vofVar2.a;
                    objE2 = bm2Var7.e(qo6.c, "sync/history", new hyd(objE2, (Object) r11, (byte) 13), new dff(bm2Var7, (byte) 9), wjfVar2);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                    wjfVar2 = wjfVar2;
                    r12 = r11;
                    wjfVar2.v = r12;
                    wjfVar2.w = r12;
                    wjfVar2.x = r12;
                    wjfVar2.y = r12;
                    wjfVar2.z = r12;
                    wjfVar2.A = list3;
                    wjfVar2.B = r12;
                    wjfVar2.C = list8;
                    wjfVar2.D = r12;
                    wjfVar2.H = 10;
                    objE2 = h(jkfVar, (pbd) objE2, list4, wjfVar2, 12);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                    list10 = list8;
                    list11 = list3;
                    hjf hjfVar6 = (hjf) objE2;
                    list7 = list10;
                    hjfVar = hjfVar6;
                    list3 = list11;
                }
                return new hjf(hjfVar.c() + list7.size(), hjfVar.a() + list3.size(), hjfVar.b());
            case 7:
                it3 = (Iterator) wjfVar2.E;
                List list20 = wjfVar2.C;
                list3 = wjfVar2.A;
                list4 = wjfVar2.z;
                d26.N(objE2);
                list7 = list20;
                jc3Var = jc3Var2;
                while (it3.hasNext()) {
                    list9 = (List) it3.next();
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = null;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = null;
                    wjfVar2.C = list7;
                    wjfVar2.D = null;
                    wjfVar2.E = it3;
                    wjfVar2.H = 7;
                    if (utgVar.e(list9, wjfVar2) == jc3Var) {
                        return jc3Var;
                    }
                }
                if (list4.isEmpty()) {
                    hjfVar = new hjf(0, 0);
                } else {
                    r11 = 0;
                    wjfVar2.v = null;
                    wjfVar2.w = null;
                    wjfVar2.x = null;
                    wjfVar2.y = null;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = null;
                    wjfVar2.C = list7;
                    wjfVar2.D = jkfVar;
                    wjfVar2.E = vofVar2;
                    wjfVar2.H = 8;
                    objC = ylfVar.c(list4, true, wjfVar2);
                    if (objC != jc3Var) {
                        return jc3Var;
                    }
                    List list111 = list7;
                    objE2 = objC;
                    list8 = list111;
                    wjfVar2.v = r11;
                    wjfVar2.w = r11;
                    wjfVar2.x = r11;
                    wjfVar2.y = r11;
                    wjfVar2.z = list4;
                    wjfVar2.A = list3;
                    wjfVar2.B = r11;
                    wjfVar2.C = list8;
                    wjfVar2.D = jkfVar;
                    wjfVar2.E = r11;
                    wjfVar2.H = 9;
                    bm2 bm2Var8 = vofVar2.a;
                    objE2 = bm2Var8.e(qo6.c, "sync/history", new hyd(objE2, (Object) r11, (byte) 13), new dff(bm2Var8, (byte) 9), wjfVar2);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                    wjfVar2 = wjfVar2;
                    r12 = r11;
                    wjfVar2.v = r12;
                    wjfVar2.w = r12;
                    wjfVar2.x = r12;
                    wjfVar2.y = r12;
                    wjfVar2.z = r12;
                    wjfVar2.A = list3;
                    wjfVar2.B = r12;
                    wjfVar2.C = list8;
                    wjfVar2.D = r12;
                    wjfVar2.H = 10;
                    objE2 = h(jkfVar, (pbd) objE2, list4, wjfVar2, 12);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                    list10 = list8;
                    list11 = list3;
                    hjf hjfVar7 = (hjf) objE2;
                    list7 = list10;
                    hjfVar = hjfVar7;
                    list3 = list11;
                }
                return new hjf(hjfVar.c() + list7.size(), hjfVar.a() + list3.size(), hjfVar.b());
            case 8:
                vofVar2 = (vof) wjfVar2.E;
                jkfVar = (jkf) wjfVar2.D;
                list8 = wjfVar2.C;
                List list21 = wjfVar2.A;
                List list22 = wjfVar2.z;
                d26.N(objE2);
                r11 = 0;
                list4 = list22;
                list3 = list21;
                jc3Var = jc3Var2;
                wjfVar2.v = r11;
                wjfVar2.w = r11;
                wjfVar2.x = r11;
                wjfVar2.y = r11;
                wjfVar2.z = list4;
                wjfVar2.A = list3;
                wjfVar2.B = r11;
                wjfVar2.C = list8;
                wjfVar2.D = jkfVar;
                wjfVar2.E = r11;
                wjfVar2.H = 9;
                bm2 bm2Var9 = vofVar2.a;
                objE2 = bm2Var9.e(qo6.c, "sync/history", new hyd(objE2, (Object) r11, (byte) 13), new dff(bm2Var9, (byte) 9), wjfVar2);
                if (objE2 == jc3Var) {
                    return jc3Var;
                }
                wjfVar2 = wjfVar2;
                r12 = r11;
                wjfVar2.v = r12;
                wjfVar2.w = r12;
                wjfVar2.x = r12;
                wjfVar2.y = r12;
                wjfVar2.z = r12;
                wjfVar2.A = list3;
                wjfVar2.B = r12;
                wjfVar2.C = list8;
                wjfVar2.D = r12;
                wjfVar2.H = 10;
                objE2 = h(jkfVar, (pbd) objE2, list4, wjfVar2, 12);
                if (objE2 == jc3Var) {
                    return jc3Var;
                }
                list10 = list8;
                list11 = list3;
                hjf hjfVar8 = (hjf) objE2;
                list7 = list10;
                hjfVar = hjfVar8;
                list3 = list11;
                return new hjf(hjfVar.c() + list7.size(), hjfVar.a() + list3.size(), hjfVar.b());
            case 9:
                jkfVar = (jkf) wjfVar2.D;
                list8 = wjfVar2.C;
                List list23 = wjfVar2.A;
                List list24 = wjfVar2.z;
                d26.N(objE2);
                r12 = 0;
                list4 = list24;
                list3 = list23;
                jc3Var = jc3Var2;
                wjfVar2.v = r12;
                wjfVar2.w = r12;
                wjfVar2.x = r12;
                wjfVar2.y = r12;
                wjfVar2.z = r12;
                wjfVar2.A = list3;
                wjfVar2.B = r12;
                wjfVar2.C = list8;
                wjfVar2.D = r12;
                wjfVar2.H = 10;
                objE2 = h(jkfVar, (pbd) objE2, list4, wjfVar2, 12);
                if (objE2 == jc3Var) {
                    return jc3Var;
                }
                list10 = list8;
                list11 = list3;
                hjf hjfVar9 = (hjf) objE2;
                list7 = list10;
                hjfVar = hjfVar9;
                list3 = list11;
                return new hjf(hjfVar.c() + list7.size(), hjfVar.a() + list3.size(), hjfVar.b());
            case 10:
                list10 = wjfVar2.C;
                list11 = wjfVar2.A;
                d26.N(objE2);
                hjf hjfVar10 = (hjf) objE2;
                list7 = list10;
                hjfVar = hjfVar10;
                list3 = list11;
                return new hjf(hjfVar.c() + list7.size(), hjfVar.a() + list3.size(), hjfVar.b());
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0294  */
    /* JADX WARN: Code duplicated, block: B:105:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:108:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:111:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:114:0x0313 A[PHI: r1 r2 r3 r6 r7 r14
      0x0313: PHI (r1v22 java.lang.Object) = (r1v21 java.lang.Object), (r1v1 java.lang.Object) binds: [B:113:0x0311, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0313: PHI (r2v20 pbd) = (r2v19 pbd), (r2v30 pbd) binds: [B:113:0x0311, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0313: PHI (r3v19 o1d) = (r3v18 o1d), (r3v23 o1d) binds: [B:113:0x0311, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0313: PHI (r6v24 o1d) = (r6v23 o1d), (r6v28 o1d) binds: [B:113:0x0311, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0313: PHI (r7v37 java.util.List) = (r7v36 java.util.List), (r7v45 java.util.List) binds: [B:113:0x0311, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0313: PHI (r14v10 java.lang.Object) = (r14v8 java.lang.Object), (r14v13 java.lang.Object) binds: [B:113:0x0311, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:116:0x031b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0321  */
    /* JADX WARN: Code duplicated, block: B:121:0x032c  */
    /* JADX WARN: Code duplicated, block: B:123:0x032f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0343  */
    /* JADX WARN: Code duplicated, block: B:129:0x035c  */
    /* JADX WARN: Code duplicated, block: B:134:0x037f  */
    /* JADX WARN: Code duplicated, block: B:141:0x036e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0396 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x037d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x020d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0240 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x0288 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x026f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x02a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0292 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0213  */
    /* JADX WARN: Code duplicated, block: B:89:0x0232  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:95:0x0275  */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.util.List, o1d, pbd] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final Object r(List list, la3 la3Var) {
        xjf xjfVar;
        o1d o1dVar;
        o1d o1dVar2;
        List list2;
        Object obj;
        ?? r2;
        o1d o1dVar3;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int size2;
        int i2;
        Object objE;
        o1d o1dVar4;
        o1d o1dVar5;
        List list3;
        fmc fmcVar;
        n0a n0aVarC;
        fmc fmcVar2;
        cze czeVarD;
        pbd pbdVar;
        hjf hjfVar;
        erf erfVar;
        List listB;
        Set setI;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int size3;
        int i3;
        Map map;
        Object obj2;
        fmc fmcVar3;
        nrf nrfVarB;
        if (la3Var instanceof xjf) {
            xjfVar = (xjf) la3Var;
            int i4 = xjfVar.C;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                xjfVar.C = i4 - Integer.MIN_VALUE;
            } else {
                xjfVar = new xjf(this, la3Var);
            }
        } else {
            xjfVar = new xjf(this, la3Var);
        }
        xjf xjfVar2 = xjfVar;
        Object objH = xjfVar2.A;
        int i5 = xjfVar2.C;
        List list4 = mp4.q;
        vof vofVar = this.a;
        Object obj3 = jc3.q;
        if (i5 != 0) {
            if (i5 == 1) {
                o1d o1dVar6 = xjfVar2.x;
                o1dVar3 = xjfVar2.w;
                List list5 = xjfVar2.v;
                d26.N(objH);
                o1dVar2 = o1dVar6;
                r2 = 0;
                obj = obj3;
                list2 = list5;
            } else {
                if (i5 == 2) {
                    d26.N(objH);
                    return objH;
                }
                if (i5 == 3) {
                    o1d o1dVar7 = xjfVar2.x;
                    o1d o1dVar8 = xjfVar2.w;
                    List list6 = xjfVar2.v;
                    d26.N(objH);
                    obj = obj3;
                    list3 = list6;
                    o1dVar4 = o1dVar8;
                    o1dVar5 = o1dVar7;
                    pbdVar = (pbd) objH;
                    xjfVar2.v = list3;
                    xjfVar2.w = o1dVar4;
                    xjfVar2.x = o1dVar5;
                    xjfVar2.y = pbdVar;
                    xjfVar2.C = 4;
                    objH = h(this, pbdVar, list3, xjfVar2, 8);
                    if (objH != obj) {
                    }
                    return obj;
                }
                if (i5 != 4) {
                    if (i5 != 5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hjf hjfVar2 = xjfVar2.z;
                    d26.N(objH);
                    return hjfVar2;
                }
                pbdVar = xjfVar2.y;
                o1dVar5 = xjfVar2.x;
                o1dVar4 = xjfVar2.w;
                list3 = xjfVar2.v;
                d26.N(objH);
                obj = obj3;
            }
            hjfVar = (hjf) objH;
            if (pbdVar.a()) {
                erfVar = (erf) pbdVar.d;
                if (erfVar != null || (nrfVarB = erfVar.b()) == null) {
                    listB = null;
                } else {
                    listB = nrfVarB.b();
                }
                if (listB != null) {
                    list4 = listB;
                }
                setI = z6e.I(list4);
                arrayList5 = new ArrayList();
                for (Object obj4 : list3) {
                    fmcVar3 = (fmc) obj4;
                    if (!((Map) o1dVar4.q).containsKey(fmcVar3.a().b()) || ((Set) o1dVar5.q).contains(fmcVar3.a().b())) {
                        arrayList5.add(obj4);
                    }
                }
                arrayList6 = new ArrayList();
                size3 = arrayList5.size();
                i3 = 0;
                while (i3 < size3) {
                    obj2 = arrayList5.get(i3);
                    i3++;
                    if (!setI.contains(((fmc) obj2).a().b())) {
                        arrayList6.add(obj2);
                    }
                }
                map = (Map) o1dVar4.q;
                xjfVar2.v = null;
                xjfVar2.w = null;
                xjfVar2.x = null;
                xjfVar2.y = null;
                xjfVar2.z = hjfVar;
                xjfVar2.C = 5;
                if (B(arrayList6, map, xjfVar2) == obj) {
                    return obj;
                }
            }
            return hjfVar;
        }
        ArrayList arrayListV = tb2.v(objH);
        for (Object obj5 : list) {
            if (((fmc) obj5).a().j() == wh9.t) {
                arrayListV.add(obj5);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        int size4 = arrayListV.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj6 = arrayListV.get(i6);
            i6++;
            Long lJ0 = edg.J0(((fmc) obj6).a().b());
            yqf yqfVar = lJ0 != null ? new yqf("movie", lJ0.longValue()) : null;
            if (yqfVar != null) {
                arrayList7.add(yqfVar);
            }
        }
        o1dVar = new o1d();
        o1dVar.q = np4.q;
        o1dVar2 = new o1d();
        o1dVar2.q = tp4.q;
        list2 = list;
        if (arrayList7.isEmpty()) {
            obj = obj3;
            this.c.getClass();
            list2.getClass();
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            for (Object obj7 : list2) {
                if (((fmc) obj7).a().j() == wh9.u) {
                    arrayList2.add(obj7);
                }
            }
            size = arrayList2.size();
            i = 0;
            while (i < size) {
                Object obj8 = arrayList2.get(i);
                i++;
                fmcVar2 = (fmc) obj8;
                czeVarD = fmcVar2.d();
                if (czeVarD != null) {
                    arrayList.add(new flf(czeVarD.y(), ylf.j(czeVarD), czeVarD.C(), fmcVar2.a().o(), 16));
                }
            }
            arrayList3 = new ArrayList();
            arrayList4 = new ArrayList();
            for (Object obj9 : list2) {
                if (((fmc) obj9).a().j() == wh9.t) {
                    arrayList4.add(obj9);
                }
            }
            size2 = arrayList4.size();
            i2 = 0;
            while (i2 < size2) {
                Object obj10 = arrayList4.get(i2);
                i2++;
                fmcVar = (fmc) obj10;
                n0aVarC = fmcVar.c();
                if (n0aVarC != null) {
                    arrayList3.add(new clf(n0aVarC.f, ylf.i(n0aVarC), n0aVarC.i, fmcVar.a().o(), 16));
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList3.isEmpty()) {
                arrayList3 = null;
            }
            ilf ilfVar = new ilf(arrayList, arrayList3);
            xjfVar2.v = list2;
            xjfVar2.w = o1dVar;
            xjfVar2.x = o1dVar2;
            xjfVar2.C = 3;
            bm2 bm2Var = vofVar.a;
            objE = bm2Var.e(qo6.c, "sync/ratings", new uof(ilfVar, (byte) 1), new dff(bm2Var, (byte) 10), xjfVar2);
            if (objE != obj) {
                o1dVar4 = o1dVar;
                objH = objE;
                o1dVar5 = o1dVar2;
                list3 = list2;
                pbdVar = (pbd) objH;
                xjfVar2.v = list3;
                xjfVar2.w = o1dVar4;
                xjfVar2.x = o1dVar5;
                xjfVar2.y = pbdVar;
                xjfVar2.C = 4;
                objH = h(this, pbdVar, list3, xjfVar2, 8);
                if (objH != obj) {
                    hjfVar = (hjf) objH;
                    if (pbdVar.a()) {
                        erfVar = (erf) pbdVar.d;
                        if (erfVar != null) {
                            listB = null;
                        } else {
                            listB = null;
                        }
                        if (listB != null) {
                            list4 = listB;
                        }
                        setI = z6e.I(list4);
                        arrayList5 = new ArrayList();
                        while (r5.hasNext()) {
                            fmcVar3 = (fmc) obj4;
                            if (!((Map) o1dVar4.q).containsKey(fmcVar3.a().b())) {
                            }
                            arrayList5.add(obj4);
                        }
                        arrayList6 = new ArrayList();
                        size3 = arrayList5.size();
                        i3 = 0;
                        while (i3 < size3) {
                            obj2 = arrayList5.get(i3);
                            i3++;
                            if (!setI.contains(((fmc) obj2).a().b())) {
                                arrayList6.add(obj2);
                            }
                        }
                        map = (Map) o1dVar4.q;
                        xjfVar2.v = null;
                        xjfVar2.w = null;
                        xjfVar2.x = null;
                        xjfVar2.y = null;
                        xjfVar2.z = hjfVar;
                        xjfVar2.C = 5;
                        if (B(arrayList6, map, xjfVar2) == obj) {
                        }
                    }
                    return hjfVar;
                }
            }
        } else {
            xjfVar2.v = list2;
            xjfVar2.w = o1dVar;
            xjfVar2.x = o1dVar2;
            xjfVar2.C = 1;
            bm2 bm2Var2 = vofVar.a;
            obj = obj3;
            r2 = 0;
            Object objE2 = bm2Var2.e(qo6.c, "sync/watched", new nu(arrayList7, (byte) 11), new dff(bm2Var2, (byte) 13), xjfVar2);
            if (objE2 != obj) {
                o1dVar3 = o1dVar;
                objH = objE2;
            }
        }
        return obj;
        pbd pbdVar2 = (pbd) objH;
        if (pbdVar2.a()) {
            List list7 = (List) pbdVar2.d;
            if (list7 == null) {
                list7 = list4;
            }
            ArrayList arrayList8 = new ArrayList();
            for (Object obj11 : list7) {
                zb7 zb7VarC = ((brf) obj11).c();
                if (zb7VarC != null ? e77.i(xa7.d(zb7VarC), Boolean.TRUE) : false) {
                    arrayList8.add(obj11);
                }
            }
            int iQ = kk8.Q(rl2.t0(arrayList8, 10));
            if (iQ < 16) {
                iQ = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
            int size5 = arrayList8.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj12 = arrayList8.get(i7);
                i7++;
                brf brfVar = (brf) obj12;
                linkedHashMap.put(String.valueOf(brfVar.d()), brfVar.b());
            }
            o1dVar3.q = linkedHashMap;
            ArrayList arrayList9 = new ArrayList();
            for (Object obj13 : list7) {
                zb7 zb7VarC2 = ((brf) obj13).c();
                if (zb7VarC2 != null ? e77.i(xa7.d(zb7VarC2), Boolean.FALSE) : false) {
                    arrayList9.add(obj13);
                }
            }
            ArrayList arrayList10 = new ArrayList(rl2.t0(arrayList9, 10));
            int size6 = arrayList9.size();
            int i8 = 0;
            while (i8 < size6) {
                Object obj14 = arrayList9.get(i8);
                i8++;
                arrayList10.add(String.valueOf(((brf) obj14).d()));
            }
            o1dVar2.q = ql2.D1(arrayList10);
            o1dVar = o1dVar3;
            this.c.getClass();
            list2.getClass();
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            while (r3.hasNext()) {
                if (((fmc) obj7).a().j() == wh9.u) {
                    arrayList2.add(obj7);
                }
            }
            size = arrayList2.size();
            i = 0;
            while (i < size) {
                Object obj15 = arrayList2.get(i);
                i++;
                fmcVar2 = (fmc) obj15;
                czeVarD = fmcVar2.d();
                if (czeVarD != null) {
                    arrayList.add(new flf(czeVarD.y(), ylf.j(czeVarD), czeVarD.C(), fmcVar2.a().o(), 16));
                }
            }
            arrayList3 = new ArrayList();
            arrayList4 = new ArrayList();
            while (r5.hasNext()) {
                if (((fmc) obj9).a().j() == wh9.t) {
                    arrayList4.add(obj9);
                }
            }
            size2 = arrayList4.size();
            i2 = 0;
            while (i2 < size2) {
                Object obj16 = arrayList4.get(i2);
                i2++;
                fmcVar = (fmc) obj16;
                n0aVarC = fmcVar.c();
                if (n0aVarC != null) {
                    arrayList3.add(new clf(n0aVarC.f, ylf.i(n0aVarC), n0aVarC.i, fmcVar.a().o(), 16));
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList3.isEmpty()) {
                arrayList3 = null;
            }
            ilf ilfVar2 = new ilf(arrayList, arrayList3);
            xjfVar2.v = list2;
            xjfVar2.w = o1dVar;
            xjfVar2.x = o1dVar2;
            xjfVar2.C = 3;
            bm2 bm2Var3 = vofVar.a;
            objE = bm2Var3.e(qo6.c, "sync/ratings", new uof(ilfVar2, (byte) 1), new dff(bm2Var3, (byte) 10), xjfVar2);
            if (objE != obj) {
                o1dVar4 = o1dVar;
                objH = objE;
                o1dVar5 = o1dVar2;
                list3 = list2;
                pbdVar = (pbd) objH;
                xjfVar2.v = list3;
                xjfVar2.w = o1dVar4;
                xjfVar2.x = o1dVar5;
                xjfVar2.y = pbdVar;
                xjfVar2.C = 4;
                objH = h(this, pbdVar, list3, xjfVar2, 8);
                if (objH != obj) {
                    hjfVar = (hjf) objH;
                    if (pbdVar.a()) {
                        erfVar = (erf) pbdVar.d;
                        if (erfVar != null) {
                            listB = null;
                        } else {
                            listB = null;
                        }
                        if (listB != null) {
                            list4 = listB;
                        }
                        setI = z6e.I(list4);
                        arrayList5 = new ArrayList();
                        while (r5.hasNext()) {
                            fmcVar3 = (fmc) obj4;
                            if (!((Map) o1dVar4.q).containsKey(fmcVar3.a().b())) {
                            }
                            arrayList5.add(obj4);
                        }
                        arrayList6 = new ArrayList();
                        size3 = arrayList5.size();
                        i3 = 0;
                        while (i3 < size3) {
                            obj2 = arrayList5.get(i3);
                            i3++;
                            if (!setI.contains(((fmc) obj2).a().b())) {
                                arrayList6.add(obj2);
                            }
                        }
                        map = (Map) o1dVar4.q;
                        xjfVar2.v = null;
                        xjfVar2.w = null;
                        xjfVar2.x = null;
                        xjfVar2.y = null;
                        xjfVar2.z = hjfVar;
                        xjfVar2.C = 5;
                        if (B(arrayList6, map, xjfVar2) == obj) {
                        }
                    }
                    return hjfVar;
                }
            }
        } else {
            int i9 = pbdVar2.a;
            xjfVar2.v = r2;
            xjfVar2.w = r2;
            xjfVar2.x = r2;
            xjfVar2.y = r2;
            xjfVar2.C = 2;
            Object objZ = z(i9, xjfVar2, list2);
            if (objZ != obj) {
                return objZ;
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:? A[LOOP:0: B:75:0x0240->B:105:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x020c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x02f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[LOOP:5: B:33:0x0131->B:124:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:29:0x0101  */
    /* JADX WARN: Code duplicated, block: B:31:0x0111 A[LOOP:6: B:30:0x010f->B:31:0x0111, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0137  */
    /* JADX WARN: Code duplicated, block: B:40:0x015a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0164  */
    /* JADX WARN: Code duplicated, block: B:44:0x0179  */
    /* JADX WARN: Code duplicated, block: B:47:0x0182  */
    /* JADX WARN: Code duplicated, block: B:49:0x0193 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0194  */
    /* JADX WARN: Code duplicated, block: B:52:0x019a  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b8 A[LOOP:2: B:57:0x01b2->B:59:0x01b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x01df  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:73:0x0220 A[LOOP:4: B:72:0x021e->B:73:0x0220, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0246  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x0273  */
    /* JADX WARN: Code duplicated, block: B:84:0x027a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0289  */
    /* JADX WARN: Code duplicated, block: B:89:0x0295  */
    /* JADX WARN: Code duplicated, block: B:90:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:95:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:99:0x02f9  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ef, code lost:
    
        if (r1 != r10) goto L25;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00ef -> B:25:0x00f1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.util.List r23, defpackage.la3 r24) {
        /*
            Method dump skipped, instruction units count: 804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkf.s(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:45:0x010d  */
    /* JADX WARN: Code duplicated, block: B:51:0x013d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0149  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r1v23, types: [ja3, java.lang.Object, java.util.ArrayList, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00ec -> B:39:0x00ee). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x012c -> B:48:0x0131). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0199 -> B:57:0x019c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object t(java.util.List r27, defpackage.la3 r28) {
        /*
            Method dump skipped, instruction units count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkf.t(java.util.List, la3):java.lang.Object");
    }

    public final hjf u() {
        leg.X0(this.o.a, null, "Simkl rate limited (429) — leaving the batch queued and ending the drain", false);
        return new hjf(0, 0, true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(List list, List list2, la3 la3Var) {
        akf akfVar;
        Map map;
        Iterator it;
        krf krfVarA;
        if (la3Var instanceof akf) {
            akfVar = (akf) la3Var;
            int i = akfVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                akfVar.A = i - Integer.MIN_VALUE;
            } else {
                akfVar = new akf(this, la3Var);
            }
        } else {
            akfVar = new akf(this, la3Var);
        }
        Object obj = akfVar.y;
        int i2 = akfVar.A;
        if (i2 == 0) {
            ArrayList arrayListV = tb2.v(obj);
            for (Object obj2 : list2) {
                c3f c3fVarA = ((z2f) obj2).a();
                if (!e77.i(c3fVarA != null ? c3fVarA.b() : null, "movie")) {
                    arrayListV.add(obj2);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = arrayListV.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayListV.get(i3);
                i3++;
                z2f z2fVar = (z2f) obj3;
                c3f c3fVarA2 = z2fVar.a();
                Long lA = (c3fVarA2 == null || (krfVarA = c3fVarA2.a()) == null) ? null : krfVarA.a();
                Object arrayList = linkedHashMap.get(lA);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(lA, arrayList);
                }
                List list3 = (List) arrayList;
                f3f f3fVarB = z2fVar.b();
                list3.add(f3fVarB != null ? f3fVarB.a() : null);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj4 : list) {
                String strB = ((fmc) obj4).a().b();
                Object objU = linkedHashMap2.get(strB);
                if (objU == null) {
                    objU = cg5.u(strB, linkedHashMap2);
                }
                ((List) objU).add(obj4);
            }
            map = linkedHashMap;
            it = linkedHashMap2.entrySet().iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str = akfVar.x;
            it = akfVar.w;
            map = akfVar.v;
            try {
                try {
                    d26.N(obj);
                } catch (Exception e) {
                    leg.X0(this.o.a, e, lra.p("Rewatch reconcile failed for show ", str, " — pull will reconcile"), true);
                }
            } catch (CancellationException e2) {
                throw e2;
            }
        }
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str2 = (String) entry.getKey();
            List list4 = (List) entry.getValue();
            List list5 = (List) map.get(edg.J0(str2));
            if (list5 != null) {
                List listY1 = ql2.y1(ql2.C1(ql2.I0(list5)));
                try {
                    akfVar.v = map;
                    akfVar.w = it;
                    akfVar.x = str2;
                    akfVar.A = 1;
                    Object objY = y(akfVar, str2, list4, listY1);
                    Object obj5 = jc3.q;
                    if (objY == obj5) {
                        return obj5;
                    }
                } catch (Exception e3) {
                    leg.X0(this.o.a, e3, lra.p("Rewatch reconcile failed for show ", str2, " — pull will reconcile"), true);
                }
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x0157  */
    /* JADX WARN: Code duplicated, block: B:69:0x0165  */
    /* JADX WARN: Code duplicated, block: B:71:0x0170  */
    /* JADX WARN: Code duplicated, block: B:73:0x018a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0191  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x009f: MOVE (r10 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:160), block:B:31:0x009b */
    /* JADX WARN: Type inference failed for: r0v27, types: [f3f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v28, types: [f3f] */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r23v0, types: [jkf] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9, types: [fmc] */
    /* JADX WARN: Type inference failed for: r5v11, types: [je0] */
    /* JADX WARN: Type inference failed for: r9v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x022e -> B:63:0x013c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object w(java.util.List r24, defpackage.erf r25, defpackage.la3 r26) {
        /*
            Method dump skipped, instruction units count: 827
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkf.w(java.util.List, erf, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(List list, erf erfVar, la3 la3Var) {
        ckf ckfVar;
        hrf hrfVarA;
        List listA;
        List list2;
        if (la3Var instanceof ckf) {
            ckfVar = (ckf) la3Var;
            int i = ckfVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ckfVar.z = i - Integer.MIN_VALUE;
            } else {
                ckfVar = new ckf(this, la3Var);
            }
        } else {
            ckfVar = new ckf(this, la3Var);
        }
        Object obj = ckfVar.x;
        int i2 = ckfVar.z;
        woi woiVar = woi.a;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            if (erfVar != null && (hrfVarA = erfVar.a()) != null && (listA = hrfVarA.a()) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    fmc fmcVar = (fmc) obj3;
                    if (fmcVar.a().j() == wh9.w) {
                        cze czeVarD = fmcVar.d();
                        String strF = czeVarD != null ? czeVarD.f() : null;
                        cze czeVarD2 = fmcVar.d();
                        if (!o7g.j0(czeVarD2 != null ? czeVarD2.b() : null, strF)) {
                            arrayList.add(obj3);
                        }
                    }
                    arrayList2.add(obj3);
                }
                ckfVar.v = erfVar;
                ckfVar.w = arrayList2;
                ckfVar.z = 1;
                if (v(arrayList, listA, ckfVar) != obj2) {
                    list2 = arrayList2;
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        list2 = ckfVar.w;
        erfVar = ckfVar.v;
        d26.N(obj);
        ckfVar.v = null;
        ckfVar.w = null;
        ckfVar.z = 2;
        return w(list2, erfVar, ckfVar) == obj2 ? obj2 : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(la3 la3Var, String str, List list, List list2) {
        dkf dkfVar;
        Iterator it;
        if (la3Var instanceof dkf) {
            dkfVar = (dkf) la3Var;
            int i = dkfVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                dkfVar.y = i - Integer.MIN_VALUE;
            } else {
                dkfVar = new dkf(this, la3Var);
            }
        } else {
            dkfVar = new dkf(this, la3Var);
        }
        Object obj = dkfVar.w;
        int i2 = dkfVar.y;
        woi woiVar = woi.a;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                fmc fmcVar = (fmc) it2.next();
                arrayList.add(new k3b(fmcVar.a().q(), fmcVar.a().e()));
            }
            if (list2.size() > 1 || ql2.D1(arrayList).size() != arrayList.size()) {
                leg.X0(this.o.a, null, lra.p("Rewatch reconcile for show ", str, " is ambiguous — pull will reconcile"), false);
                return woiVar;
            }
            if (!list2.isEmpty()) {
                long jLongValue = ((Number) ql2.k1(list2)).longValue();
                dkfVar.y = 2;
                return D(list, jLongValue, dkfVar) == obj2 ? obj2 : woiVar;
            }
            it = list.iterator();
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = dkfVar.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            fmc fmcVar2 = (fmc) it.next();
            String strR = fmcVar2.a().r();
            if (strR != null) {
                dkfVar.v = it;
                dkfVar.y = 1;
                if (C(fmcVar2, strR, dkfVar) == obj2) {
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(int i, la3 la3Var, List list) {
        ekf ekfVar;
        Iterator it;
        List list2;
        if (la3Var instanceof ekf) {
            ekfVar = (ekf) la3Var;
            int i2 = ekfVar.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ekfVar.A = i2 - Integer.MIN_VALUE;
            } else {
                ekfVar = new ekf(this, la3Var);
            }
        } else {
            ekfVar = new ekf(this, la3Var);
        }
        Object obj = ekfVar.y;
        int i3 = ekfVar.A;
        if (i3 == 0) {
            d26.N(obj);
            if (i == 429) {
                return u();
            }
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                bjb.x(((fmc) it2.next()).a().g(), arrayList);
            }
            it = ql2.D0(arrayList, 900).iterator();
            list2 = list;
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = ekfVar.v;
            it = ekfVar.x;
            List list3 = ekfVar.w;
            d26.N(obj);
            list2 = list3;
        }
        while (it.hasNext()) {
            List list4 = (List) it.next();
            String strC = bjb.C(i, "HTTP ");
            ekfVar.w = list2;
            ekfVar.x = it;
            ekfVar.v = i;
            ekfVar.A = 1;
            Object objW = this.d.w(ekfVar, strC, list4);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
        }
        return new hjf(0, list2.size());
    }
}
