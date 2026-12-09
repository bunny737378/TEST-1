package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class k6i extends ojg implements ut5 {
    public boolean A;
    public byte B;
    public final /* synthetic */ f7i C;
    public final /* synthetic */ boolean D;
    public List E;
    public Object F;
    public final /* synthetic */ byte w = 1;
    public int x;
    public m1d y;
    public LinkedHashSet z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6i(f7i f7iVar, kfa kfaVar, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = f7iVar;
        this.F = kfaVar;
        this.D = z;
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
        return ((k6i) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        boolean z = this.D;
        f7i f7iVar = this.C;
        switch (b) {
            case 0:
                return new k6i(f7iVar, z, ja3Var);
            default:
                return new k6i(f7iVar, (kfa) this.F, z, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02a7 A[Catch: Exception -> 0x031a, CancellationException -> 0x0338, TryCatch #3 {Exception -> 0x031a, blocks: (B:117:0x0307, B:118:0x0309, B:110:0x02e2, B:99:0x0294, B:100:0x02a1, B:102:0x02a7, B:104:0x02b4, B:106:0x02ba, B:107:0x02be, B:96:0x0275, B:92:0x024f, B:83:0x0226, B:86:0x0230, B:88:0x0236, B:93:0x0254, B:111:0x02e8, B:113:0x02f0), top: B:136:0x0226 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x02df  */
    /* JADX WARN: Code duplicated, block: B:111:0x02e8 A[Catch: Exception -> 0x031a, CancellationException -> 0x0338, TryCatch #3 {Exception -> 0x031a, blocks: (B:117:0x0307, B:118:0x0309, B:110:0x02e2, B:99:0x0294, B:100:0x02a1, B:102:0x02a7, B:104:0x02b4, B:106:0x02ba, B:107:0x02be, B:96:0x0275, B:92:0x024f, B:83:0x0226, B:86:0x0230, B:88:0x0236, B:93:0x0254, B:111:0x02e8, B:113:0x02f0), top: B:136:0x0226 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x02f0 A[Catch: Exception -> 0x031a, CancellationException -> 0x0338, TryCatch #3 {Exception -> 0x031a, blocks: (B:117:0x0307, B:118:0x0309, B:110:0x02e2, B:99:0x0294, B:100:0x02a1, B:102:0x02a7, B:104:0x02b4, B:106:0x02ba, B:107:0x02be, B:96:0x0275, B:92:0x024f, B:83:0x0226, B:86:0x0230, B:88:0x0236, B:93:0x0254, B:111:0x02e8, B:113:0x02f0), top: B:136:0x0226 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0303  */
    /* JADX WARN: Code duplicated, block: B:128:0x0333  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x02a1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:35:0x00fc A[ADDED_TO_REGION, Catch: Exception -> 0x010c, CancellationException -> 0x0123, REMOVE, TryCatch #6 {CancellationException -> 0x0123, Exception -> 0x010c, blocks: (B:10:0x002a, B:34:0x00f7, B:36:0x00fe, B:14:0x0041, B:27:0x00d2, B:30:0x00df, B:31:0x00e2, B:35:0x00fc, B:17:0x0050, B:23:0x00b4, B:25:0x00c0, B:20:0x005d), top: B:138:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0221  */
    /* JADX WARN: Code duplicated, block: B:85:0x022e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0230 A[Catch: Exception -> 0x031a, CancellationException -> 0x0338, TryCatch #3 {Exception -> 0x031a, blocks: (B:117:0x0307, B:118:0x0309, B:110:0x02e2, B:99:0x0294, B:100:0x02a1, B:102:0x02a7, B:104:0x02b4, B:106:0x02ba, B:107:0x02be, B:96:0x0275, B:92:0x024f, B:83:0x0226, B:86:0x0230, B:88:0x0236, B:93:0x0254, B:111:0x02e8, B:113:0x02f0), top: B:136:0x0226 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0236 A[Catch: Exception -> 0x031a, CancellationException -> 0x0338, TryCatch #3 {Exception -> 0x031a, blocks: (B:117:0x0307, B:118:0x0309, B:110:0x02e2, B:99:0x0294, B:100:0x02a1, B:102:0x02a7, B:104:0x02b4, B:106:0x02ba, B:107:0x02be, B:96:0x0275, B:92:0x024f, B:83:0x0226, B:86:0x0230, B:88:0x0236, B:93:0x0254, B:111:0x02e8, B:113:0x02f0), top: B:136:0x0226 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0249  */
    /* JADX WARN: Code duplicated, block: B:93:0x0254 A[Catch: Exception -> 0x031a, CancellationException -> 0x0338, TryCatch #3 {Exception -> 0x031a, blocks: (B:117:0x0307, B:118:0x0309, B:110:0x02e2, B:99:0x0294, B:100:0x02a1, B:102:0x02a7, B:104:0x02b4, B:106:0x02ba, B:107:0x02be, B:96:0x0275, B:92:0x024f, B:83:0x0226, B:86:0x0230, B:88:0x0236, B:93:0x0254, B:111:0x02e8, B:113:0x02f0), top: B:136:0x0226 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x026f  */
    /* JADX WARN: Code duplicated, block: B:98:0x028f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v2, types: [ja3, java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r5v14, types: [ja3, java.lang.Object, java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.LinkedHashSet, java.util.List] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        f7i f7iVar;
        List arrayList;
        LinkedHashSet linkedHashSet;
        Object objF;
        int i;
        m1d m1dVar;
        List list;
        m1d m1dVar2;
        LinkedHashSet linkedHashSet2;
        ?? r12;
        Object objF2;
        int i2;
        m1d m1dVar3;
        List list2;
        boolean zBooleanValue;
        ?? r6;
        boolean z;
        m1d m1dVar4;
        Object objM0;
        boolean z2;
        int i3;
        List list3;
        LinkedHashSet linkedHashSet3;
        m1d m1dVar5;
        boolean z3;
        List list4;
        m1d m1dVar6;
        ?? r13;
        List list5;
        Object objO;
        m1d m1dVar7;
        int i4;
        List list6;
        boolean z4;
        List list7;
        ?? r14;
        List list8;
        ahd ahdVar;
        a71 a71Var;
        List list9;
        boolean z5;
        m1d m1dVar8;
        String str;
        m1d m1dVar9;
        Object objF3;
        int i5;
        ArrayList arrayList2;
        LinkedHashSet linkedHashSet4;
        boolean zBooleanValue2;
        boolean z6;
        m1d m1dVar10;
        k6i k6iVar = this;
        byte b = k6iVar.w;
        boolean z7 = k6iVar.D;
        byte b2 = 4;
        byte b3 = 7;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        byte b4 = 2;
        switch (b) {
            case 0:
                f7i f7iVar2 = k6iVar.C;
                q0b q0bVar = f7iVar2.r;
                sc6 sc6Var = f7iVar2.i;
                ja3 ja3Var2 = null;
                try {
                    try {
                        switch (k6iVar.B) {
                            case 0:
                                d26.N(obj);
                                int iF = f7iVar2.p.f();
                                m1d m1dVar11 = new m1d();
                                arrayList = new ArrayList();
                                linkedHashSet = new LinkedHashSet();
                                k6iVar.y = m1dVar11;
                                k6iVar.E = arrayList;
                                k6iVar.z = linkedHashSet;
                                k6iVar.x = iF;
                                k6iVar.B = (byte) 1;
                                objF = q0bVar.f(k6iVar);
                                if (objF == jc3Var) {
                                    return jc3Var;
                                }
                                i = iF;
                                m1dVar = m1dVar11;
                                LinkedHashSet linkedHashSet5 = linkedHashSet;
                                list = arrayList;
                                Set set = (Set) objF;
                                b6i b6iVar = new b6i(b4, i, ja3Var2, f7iVar2);
                                r5i r5iVar = new r5i(f7iVar2, m1dVar, (byte) 3);
                                m1dVar2 = m1dVar;
                                try {
                                    pgh pghVar = new pgh(m1dVar2, linkedHashSet5, set, f7iVar2, list, null);
                                    linkedHashSet2 = linkedHashSet5;
                                    k6iVar.y = m1dVar2;
                                    k6iVar.E = list;
                                    k6iVar.z = linkedHashSet2;
                                    k6iVar.x = i;
                                    k6iVar.B = (byte) 2;
                                    r12 = 0;
                                    objF2 = f7iVar2.f("hidden seasons", b6iVar, r5iVar, pghVar, k6iVar);
                                    f7iVar = f7iVar2;
                                    if (objF2 != jc3Var) {
                                        return jc3Var;
                                    }
                                    i2 = i;
                                    m1dVar3 = m1dVar2;
                                    list2 = list;
                                    try {
                                        zBooleanValue = ((Boolean) objF2).booleanValue();
                                        if (zBooleanValue) {
                                            r6 = r12;
                                            if (!list2.isEmpty()) {
                                                k6iVar.y = m1dVar3;
                                                k6iVar.E = r6;
                                                k6iVar.z = r6;
                                                k6iVar.x = i2;
                                                k6iVar.A = zBooleanValue;
                                                k6iVar.B = (byte) 7;
                                                if (sc6Var.p(list2, k6iVar) == jc3Var) {
                                                    return jc3Var;
                                                }
                                                z = zBooleanValue;
                                                m1dVar4 = m1dVar3;
                                                m1dVar3 = m1dVar4;
                                                zBooleanValue = z;
                                            }
                                            int i6 = m1dVar3.q;
                                            return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                                        }
                                        if (!z7) {
                                            if (!list2.isEmpty()) {
                                                k6iVar.y = m1dVar3;
                                                k6iVar.E = list2;
                                                k6iVar.z = r12;
                                                k6iVar.x = i2;
                                                k6iVar.A = zBooleanValue;
                                                k6iVar.B = (byte) 3;
                                                if (sc6Var.p(list2, k6iVar) == jc3Var) {
                                                    return jc3Var;
                                                }
                                                z3 = zBooleanValue;
                                                list4 = list2;
                                                m1dVar6 = m1dVar3;
                                                list2 = list4;
                                                m1dVar3 = m1dVar6;
                                                zBooleanValue = z3;
                                            }
                                            list2.size();
                                            return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                                        }
                                        k6iVar.y = m1dVar3;
                                        k6iVar.E = list2;
                                        k6iVar.z = linkedHashSet2;
                                        k6iVar.x = i2;
                                        k6iVar.A = zBooleanValue;
                                        k6iVar.B = (byte) 4;
                                        objM0 = leg.M0(k6iVar, new lc6(sc6Var, r12, b4), sc6Var.a, true, false);
                                        if (objM0 == jc3Var) {
                                            return jc3Var;
                                        }
                                        int i7 = i2;
                                        z2 = zBooleanValue;
                                        i3 = i7;
                                        list3 = list2;
                                        linkedHashSet3 = linkedHashSet2;
                                        m1dVar5 = m1dVar3;
                                        r13 = r12;
                                        list5 = (List) objM0;
                                        k6iVar.y = m1dVar5;
                                        k6iVar.E = list3;
                                        k6iVar.z = linkedHashSet3;
                                        k6iVar.F = list5;
                                        k6iVar.x = i3;
                                        k6iVar.A = z2;
                                        k6iVar.B = (byte) 5;
                                        objO = q0bVar.o(172800000L, k6iVar);
                                        if (objO != jc3Var) {
                                            return jc3Var;
                                        }
                                        m1dVar7 = m1dVar5;
                                        i4 = i3;
                                        list6 = list3;
                                        z4 = z2;
                                        list7 = list5;
                                        r14 = r13;
                                        Set set2 = (Set) objO;
                                        List list10 = list7;
                                        list8 = list6;
                                        ArrayList arrayList3 = new ArrayList();
                                        for (Object obj2 : list10) {
                                            str = (String) obj2;
                                            if (linkedHashSet3.contains(str) && !set2.contains(str)) {
                                                arrayList3.add(obj2);
                                            }
                                        }
                                        ahdVar = f7iVar.a;
                                        ?? r5 = r14;
                                        a71Var = new a71(arrayList3, (Object) list8, (Object) f7iVar, (ja3) r5, (byte) 3);
                                        this.y = m1dVar7;
                                        this.E = list8;
                                        this.z = r5;
                                        this.F = r5;
                                        this.x = i4;
                                        this.A = z4;
                                        this.B = (byte) 6;
                                        if (ahdVar.a(this, a71Var) == jc3Var) {
                                            return jc3Var;
                                        }
                                        list9 = list8;
                                        z5 = z4;
                                        m1dVar8 = m1dVar7;
                                        list9.size();
                                        zBooleanValue = z5;
                                        m1dVar3 = m1dVar8;
                                        return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                                    } catch (Exception e) {
                                        e = e;
                                        leg.g0(f7iVar.u.a, "Failed to pull hidden seasons", e);
                                        String message = e.getMessage();
                                        return new l60(message != null ? message : "Unknown error", e);
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    f7iVar = f7iVar2;
                                    leg.g0(f7iVar.u.a, "Failed to pull hidden seasons", e);
                                    String message2 = e.getMessage();
                                    return new l60(message2 != null ? message2 : "Unknown error", e);
                                }
                            case 1:
                                int i8 = k6iVar.x;
                                linkedHashSet = k6iVar.z;
                                arrayList = k6iVar.E;
                                m1d m1dVar12 = k6iVar.y;
                                d26.N(obj);
                                i = i8;
                                m1dVar = m1dVar12;
                                objF = obj;
                                LinkedHashSet linkedHashSet6 = linkedHashSet;
                                list = arrayList;
                                Set set3 = (Set) objF;
                                b6i b6iVar2 = new b6i(b4, i, ja3Var2, f7iVar2);
                                r5i r5iVar2 = new r5i(f7iVar2, m1dVar, (byte) 3);
                                m1dVar2 = m1dVar;
                                pgh pghVar2 = new pgh(m1dVar2, linkedHashSet6, set3, f7iVar2, list, null);
                                linkedHashSet2 = linkedHashSet6;
                                k6iVar.y = m1dVar2;
                                k6iVar.E = list;
                                k6iVar.z = linkedHashSet2;
                                k6iVar.x = i;
                                k6iVar.B = (byte) 2;
                                r12 = 0;
                                objF2 = f7iVar2.f("hidden seasons", b6iVar2, r5iVar2, pghVar2, k6iVar);
                                f7iVar = f7iVar2;
                                if (objF2 != jc3Var) {
                                    return jc3Var;
                                }
                                i2 = i;
                                m1dVar3 = m1dVar2;
                                list2 = list;
                                zBooleanValue = ((Boolean) objF2).booleanValue();
                                if (zBooleanValue) {
                                    r6 = r12;
                                    if (!list2.isEmpty()) {
                                        k6iVar.y = m1dVar3;
                                        k6iVar.E = r6;
                                        k6iVar.z = r6;
                                        k6iVar.x = i2;
                                        k6iVar.A = zBooleanValue;
                                        k6iVar.B = (byte) 7;
                                        if (sc6Var.p(list2, k6iVar) == jc3Var) {
                                            return jc3Var;
                                        }
                                        z = zBooleanValue;
                                        m1dVar4 = m1dVar3;
                                        m1dVar3 = m1dVar4;
                                        zBooleanValue = z;
                                    }
                                    int i9 = m1dVar3.q;
                                    return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                                }
                                if (!z7) {
                                    if (!list2.isEmpty()) {
                                        k6iVar.y = m1dVar3;
                                        k6iVar.E = list2;
                                        k6iVar.z = r12;
                                        k6iVar.x = i2;
                                        k6iVar.A = zBooleanValue;
                                        k6iVar.B = (byte) 3;
                                        if (sc6Var.p(list2, k6iVar) == jc3Var) {
                                            return jc3Var;
                                        }
                                        z3 = zBooleanValue;
                                        list4 = list2;
                                        m1dVar6 = m1dVar3;
                                        list2 = list4;
                                        m1dVar3 = m1dVar6;
                                        zBooleanValue = z3;
                                    }
                                    list2.size();
                                    return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                                }
                                k6iVar.y = m1dVar3;
                                k6iVar.E = list2;
                                k6iVar.z = linkedHashSet2;
                                k6iVar.x = i2;
                                k6iVar.A = zBooleanValue;
                                k6iVar.B = (byte) 4;
                                objM0 = leg.M0(k6iVar, new lc6(sc6Var, r12, b4), sc6Var.a, true, false);
                                if (objM0 == jc3Var) {
                                    return jc3Var;
                                }
                                int i10 = i2;
                                z2 = zBooleanValue;
                                i3 = i10;
                                list3 = list2;
                                linkedHashSet3 = linkedHashSet2;
                                m1dVar5 = m1dVar3;
                                r13 = r12;
                                list5 = (List) objM0;
                                k6iVar.y = m1dVar5;
                                k6iVar.E = list3;
                                k6iVar.z = linkedHashSet3;
                                k6iVar.F = list5;
                                k6iVar.x = i3;
                                k6iVar.A = z2;
                                k6iVar.B = (byte) 5;
                                objO = q0bVar.o(172800000L, k6iVar);
                                if (objO != jc3Var) {
                                    return jc3Var;
                                }
                                m1dVar7 = m1dVar5;
                                i4 = i3;
                                list6 = list3;
                                z4 = z2;
                                list7 = list5;
                                r14 = r13;
                                Set set4 = (Set) objO;
                                List list11 = list7;
                                list8 = list6;
                                ArrayList arrayList4 = new ArrayList();
                                while (r6.hasNext()) {
                                    str = (String) obj2;
                                    if (linkedHashSet3.contains(str)) {
                                    }
                                }
                                ahdVar = f7iVar.a;
                                ?? r7 = r14;
                                a71Var = new a71(arrayList4, (Object) list8, (Object) f7iVar, (ja3) r7, (byte) 3);
                                this.y = m1dVar7;
                                this.E = list8;
                                this.z = r7;
                                this.F = r7;
                                this.x = i4;
                                this.A = z4;
                                this.B = (byte) 6;
                                if (ahdVar.a(this, a71Var) == jc3Var) {
                                    return jc3Var;
                                }
                                list9 = list8;
                                z5 = z4;
                                m1dVar8 = m1dVar7;
                                list9.size();
                                zBooleanValue = z5;
                                m1dVar3 = m1dVar8;
                                return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                            case 2:
                                int i11 = k6iVar.x;
                                LinkedHashSet linkedHashSet7 = k6iVar.z;
                                list2 = k6iVar.E;
                                m1dVar3 = k6iVar.y;
                                d26.N(obj);
                                linkedHashSet2 = linkedHashSet7;
                                r12 = 0;
                                f7iVar = f7iVar2;
                                i2 = i11;
                                objF2 = obj;
                                zBooleanValue = ((Boolean) objF2).booleanValue();
                                if (zBooleanValue) {
                                    r6 = r12;
                                    if (!list2.isEmpty()) {
                                        k6iVar.y = m1dVar3;
                                        k6iVar.E = r6;
                                        k6iVar.z = r6;
                                        k6iVar.x = i2;
                                        k6iVar.A = zBooleanValue;
                                        k6iVar.B = (byte) 7;
                                        if (sc6Var.p(list2, k6iVar) == jc3Var) {
                                            return jc3Var;
                                        }
                                        z = zBooleanValue;
                                        m1dVar4 = m1dVar3;
                                        m1dVar3 = m1dVar4;
                                        zBooleanValue = z;
                                    }
                                    int i12 = m1dVar3.q;
                                    return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                                }
                                if (!z7) {
                                    if (!list2.isEmpty()) {
                                        k6iVar.y = m1dVar3;
                                        k6iVar.E = list2;
                                        k6iVar.z = r12;
                                        k6iVar.x = i2;
                                        k6iVar.A = zBooleanValue;
                                        k6iVar.B = (byte) 3;
                                        if (sc6Var.p(list2, k6iVar) == jc3Var) {
                                            return jc3Var;
                                        }
                                        z3 = zBooleanValue;
                                        list4 = list2;
                                        m1dVar6 = m1dVar3;
                                        list2 = list4;
                                        m1dVar3 = m1dVar6;
                                        zBooleanValue = z3;
                                    }
                                    list2.size();
                                    return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                                }
                                k6iVar.y = m1dVar3;
                                k6iVar.E = list2;
                                k6iVar.z = linkedHashSet2;
                                k6iVar.x = i2;
                                k6iVar.A = zBooleanValue;
                                k6iVar.B = (byte) 4;
                                objM0 = leg.M0(k6iVar, new lc6(sc6Var, r12, b4), sc6Var.a, true, false);
                                if (objM0 == jc3Var) {
                                    return jc3Var;
                                }
                                int i13 = i2;
                                z2 = zBooleanValue;
                                i3 = i13;
                                list3 = list2;
                                linkedHashSet3 = linkedHashSet2;
                                m1dVar5 = m1dVar3;
                                r13 = r12;
                                list5 = (List) objM0;
                                k6iVar.y = m1dVar5;
                                k6iVar.E = list3;
                                k6iVar.z = linkedHashSet3;
                                k6iVar.F = list5;
                                k6iVar.x = i3;
                                k6iVar.A = z2;
                                k6iVar.B = (byte) 5;
                                objO = q0bVar.o(172800000L, k6iVar);
                                if (objO != jc3Var) {
                                    return jc3Var;
                                }
                                m1dVar7 = m1dVar5;
                                i4 = i3;
                                list6 = list3;
                                z4 = z2;
                                list7 = list5;
                                r14 = r13;
                                Set set5 = (Set) objO;
                                List list12 = list7;
                                list8 = list6;
                                ArrayList arrayList5 = new ArrayList();
                                while (r6.hasNext()) {
                                    str = (String) obj2;
                                    if (linkedHashSet3.contains(str)) {
                                    }
                                }
                                ahdVar = f7iVar.a;
                                ?? r8 = r14;
                                a71Var = new a71(arrayList5, (Object) list8, (Object) f7iVar, (ja3) r8, (byte) 3);
                                this.y = m1dVar7;
                                this.E = list8;
                                this.z = r8;
                                this.F = r8;
                                this.x = i4;
                                this.A = z4;
                                this.B = (byte) 6;
                                if (ahdVar.a(this, a71Var) == jc3Var) {
                                    return jc3Var;
                                }
                                list9 = list8;
                                z5 = z4;
                                m1dVar8 = m1dVar7;
                                list9.size();
                                zBooleanValue = z5;
                                m1dVar3 = m1dVar8;
                                return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                            case 3:
                                z3 = k6iVar.A;
                                list4 = k6iVar.E;
                                m1dVar6 = k6iVar.y;
                                d26.N(obj);
                                f7iVar = f7iVar2;
                                list2 = list4;
                                m1dVar3 = m1dVar6;
                                zBooleanValue = z3;
                                list2.size();
                                return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                            case 4:
                                boolean z8 = k6iVar.A;
                                int i14 = k6iVar.x;
                                linkedHashSet3 = k6iVar.z;
                                list3 = k6iVar.E;
                                m1dVar5 = k6iVar.y;
                                d26.N(obj);
                                z2 = z8;
                                i3 = i14;
                                r13 = 0;
                                f7iVar = f7iVar2;
                                k6iVar = k6iVar;
                                objM0 = obj;
                                list5 = (List) objM0;
                                k6iVar.y = m1dVar5;
                                k6iVar.E = list3;
                                k6iVar.z = linkedHashSet3;
                                k6iVar.F = list5;
                                k6iVar.x = i3;
                                k6iVar.A = z2;
                                k6iVar.B = (byte) 5;
                                objO = q0bVar.o(172800000L, k6iVar);
                                if (objO != jc3Var) {
                                    return jc3Var;
                                }
                                m1dVar7 = m1dVar5;
                                i4 = i3;
                                list6 = list3;
                                z4 = z2;
                                list7 = list5;
                                r14 = r13;
                                Set set6 = (Set) objO;
                                List list13 = list7;
                                list8 = list6;
                                ArrayList arrayList6 = new ArrayList();
                                while (r6.hasNext()) {
                                    str = (String) obj2;
                                    if (linkedHashSet3.contains(str)) {
                                    }
                                }
                                ahdVar = f7iVar.a;
                                ?? r9 = r14;
                                a71Var = new a71(arrayList6, (Object) list8, (Object) f7iVar, (ja3) r9, (byte) 3);
                                this.y = m1dVar7;
                                this.E = list8;
                                this.z = r9;
                                this.F = r9;
                                this.x = i4;
                                this.A = z4;
                                this.B = (byte) 6;
                                if (ahdVar.a(this, a71Var) == jc3Var) {
                                    return jc3Var;
                                }
                                list9 = list8;
                                z5 = z4;
                                m1dVar8 = m1dVar7;
                                list9.size();
                                zBooleanValue = z5;
                                m1dVar3 = m1dVar8;
                                return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                            case 5:
                                boolean z9 = k6iVar.A;
                                int i15 = k6iVar.x;
                                list7 = (List) k6iVar.F;
                                linkedHashSet3 = k6iVar.z;
                                List list14 = k6iVar.E;
                                m1d m1dVar13 = k6iVar.y;
                                d26.N(obj);
                                r14 = 0;
                                m1dVar7 = m1dVar13;
                                f7iVar = f7iVar2;
                                i4 = i15;
                                list6 = list14;
                                z4 = z9;
                                objO = obj;
                                Set set7 = (Set) objO;
                                List list15 = list7;
                                list8 = list6;
                                ArrayList arrayList7 = new ArrayList();
                                while (r6.hasNext()) {
                                    str = (String) obj2;
                                    if (linkedHashSet3.contains(str)) {
                                    }
                                }
                                ahdVar = f7iVar.a;
                                ?? r10 = r14;
                                a71Var = new a71(arrayList7, (Object) list8, (Object) f7iVar, (ja3) r10, (byte) 3);
                                this.y = m1dVar7;
                                this.E = list8;
                                this.z = r10;
                                this.F = r10;
                                this.x = i4;
                                this.A = z4;
                                this.B = (byte) 6;
                                if (ahdVar.a(this, a71Var) == jc3Var) {
                                    return jc3Var;
                                }
                                list9 = list8;
                                z5 = z4;
                                m1dVar8 = m1dVar7;
                                list9.size();
                                zBooleanValue = z5;
                                m1dVar3 = m1dVar8;
                                return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                            case 6:
                                z5 = k6iVar.A;
                                list9 = k6iVar.E;
                                m1dVar8 = k6iVar.y;
                                d26.N(obj);
                                f7iVar = f7iVar2;
                                list9.size();
                                zBooleanValue = z5;
                                m1dVar3 = m1dVar8;
                                return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                            case 7:
                                z = k6iVar.A;
                                m1dVar4 = k6iVar.y;
                                d26.N(obj);
                                f7iVar = f7iVar2;
                                m1dVar3 = m1dVar4;
                                zBooleanValue = z;
                                int i16 = m1dVar3.q;
                                return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                            default:
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        f7iVar = f7iVar2;
                    }
                } catch (CancellationException e4) {
                    throw e4;
                }
                break;
            default:
                kfa kfaVar = (kfa) k6iVar.F;
                byte b5 = k6iVar.B;
                f7i f7iVar3 = k6iVar.C;
                try {
                    if (b5 != 0) {
                        if (b5 == 1) {
                            int i17 = k6iVar.x;
                            ArrayList arrayList8 = (ArrayList) k6iVar.E;
                            LinkedHashSet linkedHashSet8 = k6iVar.z;
                            m1d m1dVar14 = k6iVar.y;
                            d26.N(obj);
                            m1dVar9 = m1dVar14;
                            linkedHashSet4 = linkedHashSet8;
                            arrayList2 = arrayList8;
                            i5 = i17;
                            objF3 = obj;
                        } else {
                            if (b5 == 2) {
                                zBooleanValue2 = k6iVar.A;
                                i5 = k6iVar.x;
                                arrayList2 = (ArrayList) k6iVar.E;
                                linkedHashSet4 = k6iVar.z;
                                m1dVar9 = k6iVar.y;
                                d26.N(obj);
                                m1dVar9.q += arrayList2.size();
                                if (zBooleanValue2 && z7) {
                                    k6iVar.y = m1dVar9;
                                    k6iVar.z = null;
                                    k6iVar.E = null;
                                    k6iVar.x = i5;
                                    k6iVar.A = zBooleanValue2;
                                    k6iVar.B = (byte) 3;
                                    if (kfaVar.w(linkedHashSet4, k6iVar) == jc3Var) {
                                        return jc3Var;
                                    }
                                    z6 = zBooleanValue2;
                                    m1dVar10 = m1dVar9;
                                } else {
                                    int i18 = m1dVar9.q;
                                }
                                return new m60(new z0j(m1dVar9.q, !zBooleanValue2));
                            }
                            if (b5 != 3) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z6 = k6iVar.A;
                            m1dVar10 = k6iVar.y;
                            d26.N(obj);
                        }
                        int i19 = m1dVar10.q;
                        m1dVar9 = m1dVar10;
                        zBooleanValue2 = z6;
                        return new m60(new z0j(m1dVar9.q, !zBooleanValue2));
                    }
                    d26.N(obj);
                    int iF2 = f7iVar3.p.f();
                    m1d m1dVar15 = new m1d();
                    LinkedHashSet linkedHashSet9 = new LinkedHashSet();
                    ArrayList arrayList9 = new ArrayList();
                    b6i b6iVar3 = new b6i(b3, iF2, ja3Var, f7iVar3);
                    r5i r5iVar3 = new r5i(f7iVar3, m1dVar15, b2);
                    ha haVar = new ha(arrayList9, (kfa) k6iVar.F, m1dVar15, linkedHashSet9, null, (byte) 26);
                    m1dVar9 = m1dVar15;
                    k6iVar.y = m1dVar9;
                    k6iVar.z = linkedHashSet9;
                    k6iVar.E = arrayList9;
                    k6iVar.x = iF2;
                    k6iVar.B = (byte) 1;
                    objF3 = f7iVar3.f("notes", b6iVar3, r5iVar3, haVar, k6iVar);
                    if (objF3 == jc3Var) {
                        return jc3Var;
                    }
                    i5 = iF2;
                    arrayList2 = arrayList9;
                    linkedHashSet4 = linkedHashSet9;
                    zBooleanValue2 = ((Boolean) objF3).booleanValue();
                    if (!arrayList2.isEmpty()) {
                        k6iVar.y = m1dVar9;
                        k6iVar.z = linkedHashSet4;
                        k6iVar.E = arrayList2;
                        k6iVar.x = i5;
                        k6iVar.A = zBooleanValue2;
                        k6iVar.B = (byte) 2;
                        if (kfaVar.E(arrayList2, k6iVar) == jc3Var) {
                            return jc3Var;
                        }
                        m1dVar9.q += arrayList2.size();
                        if (zBooleanValue2) {
                            int i110 = m1dVar9.q;
                        } else {
                            int i20 = m1dVar9.q;
                        }
                    } else if (zBooleanValue2) {
                        int i111 = m1dVar9.q;
                    } else {
                        int i21 = m1dVar9.q;
                    }
                    return new m60(new z0j(m1dVar9.q, !zBooleanValue2));
                } catch (CancellationException e5) {
                    throw e5;
                } catch (Exception e6) {
                    leg.g0(f7iVar3.u.a, "Failed to pull notes", e6);
                    String message3 = e6.getMessage();
                    return new l60(message3 != null ? message3 : "Unknown error", e6);
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6i(f7i f7iVar, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = f7iVar;
        this.D = z;
    }
}
