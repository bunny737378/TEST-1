package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class n8 extends ojg implements ut5 {
    public boolean A;
    public Object B;
    public Object C;
    public final /* synthetic */ Object D;
    public Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ byte w = 1;
    public byte x;
    public int y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8(p4g p4gVar, qk8 qk8Var, bze bzeVar, nx4 nx4Var, int i, String str, boolean z, cte cteVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = p4gVar;
        this.C = qk8Var;
        this.D = bzeVar;
        this.E = nx4Var;
        this.y = i;
        this.z = str;
        this.A = z;
        this.F = cteVar;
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
        return ((n8) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.F;
        Object obj3 = this.D;
        switch (b) {
            case 0:
                return new n8((t8) obj2, (s6) obj3, ja3Var);
            default:
                return new n8((p4g) this.B, (qk8) this.C, (bze) obj3, (nx4) this.E, this.y, this.z, this.A, (cte) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0364  */
    /* JADX WARN: Code duplicated, block: B:101:0x0371  */
    /* JADX WARN: Code duplicated, block: B:107:0x0395  */
    /* JADX WARN: Code duplicated, block: B:108:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:116:0x03de A[LOOP:0: B:114:0x03d8->B:116:0x03de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x0432 A[LOOP:9: B:122:0x042c->B:124:0x0432, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x0490  */
    /* JADX WARN: Code duplicated, block: B:137:0x04b7 A[LOOP:11: B:136:0x04b5->B:137:0x04b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:172:0x062f  */
    /* JADX WARN: Code duplicated, block: B:176:0x063f A[LOOP:5: B:174:0x0639->B:176:0x063f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:182:0x0676  */
    /* JADX WARN: Code duplicated, block: B:185:0x068f  */
    /* JADX WARN: Code duplicated, block: B:190:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:195:0x06de  */
    /* JADX WARN: Code duplicated, block: B:196:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:206:0x072c  */
    /* JADX WARN: Code duplicated, block: B:208:0x0734  */
    /* JADX WARN: Code duplicated, block: B:219:0x0761  */
    /* JADX WARN: Code duplicated, block: B:221:0x0764 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:222:0x0766  */
    /* JADX WARN: Code duplicated, block: B:224:0x0769  */
    /* JADX WARN: Code duplicated, block: B:226:0x0776  */
    /* JADX WARN: Code duplicated, block: B:241:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:255:0x069a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x0689 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x06bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x06a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x04a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x048a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x028e  */
    /* JADX WARN: Code duplicated, block: B:77:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:81:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:83:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x02eb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r1v113, types: [ku3] */
    /* JADX WARN: Type inference failed for: r1v114 */
    /* JADX WARN: Type inference failed for: r1v115, types: [qh3] */
    /* JADX WARN: Type inference failed for: r1v116, types: [ku3] */
    /* JADX WARN: Type inference failed for: r1v119, types: [ph3] */
    /* JADX WARN: Type inference failed for: r1v120, types: [nh3] */
    /* JADX WARN: Type inference failed for: r1v124 */
    /* JADX WARN: Type inference failed for: r1v125, types: [oh3] */
    /* JADX WARN: Type inference failed for: r1v126 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v68 */
    /* JADX WARN: Type inference failed for: r4v75 */
    /* JADX WARN: Type inference failed for: r4v76 */
    /* JADX WARN: Type inference failed for: r5v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r5v19, types: [int] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r5v27, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r7v18, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v56, types: [java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v57 */
    /* JADX WARN: Type inference failed for: r8v58, types: [java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v59 */
    /* JADX WARN: Type inference failed for: r8v64 */
    /* JADX WARN: Type inference failed for: r8v65 */
    /* JADX WARN: Type inference failed for: r8v83 */
    /* JADX WARN: Type inference failed for: r8v84 */
    /* JADX WARN: Type inference failed for: r8v85 */
    /* JADX WARN: Type inference failed for: r8v86 */
    /* JADX WARN: Type inference failed for: r8v87 */
    /* JADX WARN: Type inference failed for: r8v88 */
    /* JADX WARN: Type inference failed for: r8v89 */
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
        boolean z;
        Object objM0;
        t8 t8Var;
        s6 s6Var;
        Object objM1;
        int i;
        boolean z2;
        String str;
        Object objM2;
        t8 t8Var2;
        s6 s6Var2;
        boolean z3;
        Object objM3;
        t8 t8Var3;
        s6 s6Var3;
        boolean z4;
        Object objM4;
        t8 t8Var4;
        s6 s6Var4;
        Object objM5;
        t8 t8Var5;
        t8 t8Var6;
        s6 s6Var5;
        boolean z5;
        Object objM6;
        t8 t8Var7;
        s6 s6Var6;
        Object objA;
        t8 t8Var8;
        s6 s6Var7;
        Object objA2;
        t8 t8Var9;
        s6 s6Var8;
        Object objV;
        t8 t8Var10;
        t8 t8Var11;
        s6 s6Var9;
        Object objM7;
        t8 t8Var12;
        s6 s6Var10;
        Object objM8;
        t8 t8Var13;
        s6 s6Var11;
        ?? r8;
        Object objM9;
        ?? r9;
        Object objM10;
        boolean z6;
        Object objM11;
        t8 t8Var14;
        s6 s6Var12;
        boolean z7;
        Object objM12;
        t8 t8Var15;
        s6 s6Var13;
        Object objM13;
        t8 t8Var16;
        s6 s6Var14;
        boolean z8;
        Object objM14;
        t8 t8Var17;
        s6 s6Var15;
        ArrayList arrayListE;
        HashSet hashSet;
        ?? arrayList;
        ArrayList arrayList2;
        int size;
        ?? r4;
        ArrayList arrayList3;
        ?? r10;
        List list;
        ArrayList arrayList4;
        Iterator it;
        long j;
        int i2;
        int size2;
        String str2;
        ku3 ku3Var;
        mu3 mu3Var;
        String str3;
        int iQ;
        Map linkedHashMap;
        Object objD;
        List list2;
        ArrayList arrayList5;
        Iterator it2;
        int iIntValue;
        ArrayList arrayList6;
        ArrayList arrayList7;
        int size3;
        int i3;
        bte bteVar;
        ku3 ku3Var2;
        bte bteVar2;
        String str4;
        ?? ku3Var3;
        String str5;
        ?? ku3Var4;
        List<??> listE;
        ArrayList arrayList8;
        ?? ValueOf;
        ?? nh3Var;
        String str6;
        String str7;
        o37 o37VarT;
        List listE2;
        ArrayList arrayList9;
        Integer num;
        String strX0;
        Integer num2;
        Double d;
        String strP;
        Integer numX;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        Object obj2 = this.F;
        Object obj3 = this.D;
        byte b2 = 2;
        byte b3 = 1;
        switch (b) {
            case 0:
                s6 s6Var16 = (s6) obj3;
                t8 t8Var18 = (t8) obj2;
                ?? r5 = 0;
                int i4 = 0;
                switch (this.x) {
                    case 0:
                        d26.N(obj);
                        l0f l0fVar = t8Var18.f;
                        k7 k7Var = t8Var18.e;
                        boolean zBooleanValue = ((Boolean) l0fVar.c.q.getValue()).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) t8Var18.f.b.q.getValue()).booleanValue();
                        gu3 gu3Var = gu3.a;
                        String strB = gu3.B();
                        byte b4 = 12;
                        byte b5 = 11;
                        String str8 = "";
                        switch (s6Var16.ordinal()) {
                            case 0:
                                z = false;
                                this.z = null;
                                this.B = t8Var18;
                                this.C = s6Var16;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 11;
                                objM0 = leg.M0(this, new f7(zBooleanValue2, strB, (ja3) (false ? 1 : 0), (byte) r5), k7Var.a, true, false);
                                if (objM0 == jc3Var) {
                                    return jc3Var;
                                }
                                t8Var = t8Var18;
                                s6Var = s6Var16;
                                x7 x7Var = t8.h;
                                t8Var.getClass();
                                listE = t8.e(s6Var, (List) objM0);
                                r4 = z;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                for (?? r1 : listE) {
                                    if (r1 != 0 || (str7 = r1.a) == null) {
                                        ValueOf = r4;
                                    } else {
                                        int length = str7.length();
                                        ?? r6 = str7;
                                        if (length <= 0) {
                                            r6 = r4;
                                        }
                                        if (r6 != 0) {
                                            x7 x7Var2 = t8.h;
                                            t8Var18.getClass();
                                            gu3 gu3Var2 = gu3.a;
                                            ea8 ea8VarF = gu3.F(r6);
                                            if (ea8VarF == null || (o37VarT = rn3.t(ea8VarF, gu3.J())) == null) {
                                                ValueOf = r4;
                                            } else {
                                                ValueOf = Long.valueOf(o37VarT.e());
                                            }
                                        } else {
                                            ValueOf = r4;
                                        }
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var3 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num3 = r1.c;
                                            Integer num4 = r1.d;
                                            if (str6 != null || xcg.X0(str6)) {
                                                nh3Var = r4;
                                            } else if (s6Var16 == s6.y && num3 != null) {
                                                nh3Var = new oh3(str6, num3.intValue());
                                            } else if (s6Var16 != s6.L || num3 == null || num4 == null) {
                                                nh3Var = s6Var16 == s6.C ? new nh3(str6) : new ph3(str6);
                                            } else {
                                                nh3Var = new ph3(lra.p(str6, " ", lt4.x(num3.intValue(), num4.intValue())));
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case 1:
                                this.z = strB;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 15;
                                objM1 = leg.M0(this, new e7(zBooleanValue2, zBooleanValue ? 1 : 0, strB, (ja3) null), k7Var.a, true, false);
                                if (objM1 == jc3Var) {
                                    return jc3Var;
                                }
                                i = zBooleanValue ? 1 : 0;
                                z2 = zBooleanValue2;
                                str = strB;
                                Iterable iterable = (Iterable) objM1;
                                iQ = kk8.Q(rl2.t0(iterable, 10));
                                if (iQ < 16) {
                                    iQ = 16;
                                }
                                linkedHashMap = new LinkedHashMap(iQ);
                                for (Object obj4 : iterable) {
                                    linkedHashMap.put(((bte) obj4).a, obj4);
                                }
                                this.z = null;
                                this.B = linkedHashMap;
                                this.y = i;
                                this.A = z2;
                                this.x = (byte) 16;
                                x7 x7Var4 = t8.h;
                                objD = t8Var18.d(i, this, str);
                                if (objD == jc3Var) {
                                    return jc3Var;
                                }
                                list2 = (List) objD;
                                List list3 = s6Var16.q;
                                arrayList5 = new ArrayList(rl2.t0(list3, 10));
                                it2 = list3.iterator();
                                while (it2.hasNext()) {
                                    iIntValue = ((Number) it2.next()).intValue();
                                    arrayList6 = new ArrayList();
                                    for (Object obj5 : list2) {
                                        if (((uf8) obj5).b >= iIntValue) {
                                            arrayList6.add(obj5);
                                        }
                                    }
                                    arrayList7 = new ArrayList();
                                    size3 = arrayList6.size();
                                    i3 = 0;
                                    while (i3 < size3) {
                                        Object obj6 = arrayList6.get(i3);
                                        i3++;
                                        bteVar2 = (bte) linkedHashMap.get(((uf8) obj6).a);
                                        if (bteVar2 != null) {
                                            arrayList7.add(bteVar2);
                                        }
                                    }
                                    bteVar = (bte) ql2.c1(arrayList7, v76.y(new k5((byte) 6), new k5((byte) 7)));
                                    if (bteVar != null) {
                                        ku3Var2 = new ku3(null, null, bteVar.b, bteVar.c);
                                    } else {
                                        ku3Var2 = null;
                                    }
                                    arrayList5.add(ku3Var2);
                                }
                                arrayListE = arrayList5;
                                r4 = 0;
                                listE = arrayListE;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var5 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num5 = r1.c;
                                            Integer num6 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case 2:
                                this.z = null;
                                this.B = t8Var18;
                                this.C = s6Var16;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 3;
                                objM2 = leg.M0(this, new c7(strB, zBooleanValue ? 1 : 0, (ja3) null, (byte) 4), k7Var.a, true, false);
                                if (objM2 == jc3Var) {
                                    return jc3Var;
                                }
                                t8Var2 = t8Var18;
                                s6Var2 = s6Var16;
                                x7 x7Var6 = t8.h;
                                t8Var2.getClass();
                                arrayListE = t8.e(s6Var2, (List) objM2);
                                r4 = 0;
                                listE = arrayListE;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var7 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num7 = r1.c;
                                            Integer num8 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case 3:
                                z3 = false;
                                this.z = null;
                                this.B = t8Var18;
                                this.C = s6Var16;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 4;
                                objM3 = leg.M0(this, new a7(zBooleanValue ? 1 : 0, false ? 1 : 0, (byte) 9), k7Var.a, true, false);
                                if (objM3 == jc3Var) {
                                    return jc3Var;
                                }
                                t8Var3 = t8Var18;
                                s6Var3 = s6Var16;
                                x7 x7Var8 = t8.h;
                                t8Var3.getClass();
                                listE2 = t8.e(s6Var3, (List) objM3);
                                r10 = z3;
                                r4 = r10;
                                listE = listE2;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var9 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num9 = r1.c;
                                            Integer num10 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case 4:
                                z4 = false;
                                this.z = null;
                                this.B = t8Var18;
                                this.C = s6Var16;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 5;
                                objM4 = leg.M0(this, new a7(zBooleanValue ? 1 : 0, false ? 1 : 0, (byte) 4), k7Var.a, true, false);
                                if (objM4 == jc3Var) {
                                    return jc3Var;
                                }
                                t8Var4 = t8Var18;
                                s6Var4 = s6Var16;
                                x7 x7Var10 = t8.h;
                                t8Var4.getClass();
                                listE2 = t8.e(s6Var4, (List) objM4);
                                r10 = z4;
                                r4 = r10;
                                listE = listE2;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var11 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num11 = r1.c;
                                            Integer num12 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case 5:
                                this.z = null;
                                this.B = t8Var18;
                                this.C = s6Var16;
                                this.E = t8Var18;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 6;
                                objM5 = leg.M0(this, new a7(zBooleanValue ? 1 : 0, null, (byte) 7), k7Var.a, true, false);
                                if (objM5 == jc3Var) {
                                    return jc3Var;
                                }
                                t8Var5 = t8Var18;
                                t8Var6 = t8Var5;
                                s6Var5 = s6Var16;
                                x7 x7Var12 = t8.h;
                                t8Var5.getClass();
                                ArrayList arrayListF = t8.f(10, (List) objM5);
                                t8Var6.getClass();
                                arrayListE = t8.e(s6Var5, arrayListF);
                                r4 = 0;
                                listE = arrayListE;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var13 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num13 = r1.c;
                                            Integer num14 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case 6:
                                z5 = false;
                                this.z = null;
                                this.B = t8Var18;
                                this.C = s6Var16;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 7;
                                objM6 = leg.M0(this, new a7(zBooleanValue ? 1 : 0, false ? 1 : 0, b3), k7Var.a, true, false);
                                if (objM6 == jc3Var) {
                                    return jc3Var;
                                }
                                t8Var7 = t8Var18;
                                s6Var6 = s6Var16;
                                x7 x7Var14 = t8.h;
                                t8Var7.getClass();
                                listE2 = t8.e(s6Var6, (List) objM6);
                                r10 = z5;
                                r4 = r10;
                                listE = listE2;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var15 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num15 = r1.c;
                                            Integer num16 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case 7:
                                x7 x7Var16 = t8.h;
                                this.z = null;
                                this.B = t8Var18;
                                this.C = s6Var16;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 8;
                                objA = t8Var18.a(x7Var16, zBooleanValue ? 1 : 0, this);
                                if (objA == jc3Var) {
                                    return jc3Var;
                                }
                                t8Var8 = t8Var18;
                                s6Var7 = s6Var16;
                                x7 x7Var17 = t8.h;
                                t8Var8.getClass();
                                arrayListE = t8.e(s6Var7, (List) objA);
                                r4 = 0;
                                listE = arrayListE;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var18 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num17 = r1.c;
                                            Integer num18 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case 8:
                                x7 x7Var19 = t8.i;
                                this.z = null;
                                this.B = t8Var18;
                                this.C = s6Var16;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 9;
                                objA2 = t8Var18.a(x7Var19, zBooleanValue ? 1 : 0, this);
                                if (objA2 == jc3Var) {
                                    return jc3Var;
                                }
                                t8Var9 = t8Var18;
                                s6Var8 = s6Var16;
                                x7 x7Var20 = t8.h;
                                t8Var9.getClass();
                                arrayListE = t8.e(s6Var8, (List) objA2);
                                r4 = 0;
                                listE = arrayListE;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var110 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num19 = r1.c;
                                            Integer num110 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case 9:
                                this.z = null;
                                this.B = t8Var18;
                                this.C = s6Var16;
                                this.E = t8Var18;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 12;
                                objV = bf3.v(t8Var18.d.A(zBooleanValue ? 1 : 0), this);
                                if (objV == jc3Var) {
                                    return jc3Var;
                                }
                                t8Var10 = t8Var18;
                                t8Var11 = t8Var10;
                                s6Var9 = s6Var16;
                                x7 x7Var21 = t8.h;
                                t8Var10.getClass();
                                List listG = t8.g((List) objV);
                                hashSet = new HashSet();
                                arrayList = new ArrayList();
                                for (Object obj7 : listG) {
                                    if (hashSet.add(xcg.x1(7, ((gn3) obj7).a))) {
                                        arrayList.add(obj7);
                                    }
                                }
                                arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                                size = arrayList.size();
                                while (r5 < size) {
                                    String str9 = ((gn3) arrayList.get(r5)).a;
                                    t8Var18.getClass();
                                    arrayList2.add(new ku3(null, null, str9, null));
                                    r5++;
                                }
                                t8Var11.getClass();
                                ArrayList arrayListE2 = t8.e(s6Var9, arrayList2);
                                r4 = 0;
                                listE = arrayListE2;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var111 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num111 = r1.c;
                                            Integer num112 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case 10:
                                this.z = null;
                                this.B = t8Var18;
                                this.C = s6Var16;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 13;
                                objM7 = leg.M0(this, new c7(zBooleanValue ? 1 : 0, str8, (ja3) null, b3), k7Var.a, true, false);
                                if (objM7 == jc3Var) {
                                    return jc3Var;
                                }
                                t8Var12 = t8Var18;
                                s6Var10 = s6Var16;
                                Iterable<String> iterable2 = (Iterable) objM7;
                                arrayList3 = new ArrayList(rl2.t0(iterable2, 10));
                                for (String str10 : iterable2) {
                                    x7 x7Var22 = t8.h;
                                    t8Var18.getClass();
                                    arrayList3.add(new ku3(null, null, str10, null));
                                }
                                r10 = 0;
                                x7 x7Var23 = t8.h;
                                t8Var12.getClass();
                                listE2 = t8.e(s6Var10, arrayList3);
                                r4 = r10;
                                listE = listE2;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var112 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num113 = r1.c;
                                            Integer num114 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case 11:
                                this.z = null;
                                this.B = t8Var18;
                                this.C = s6Var16;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 19;
                                objM8 = leg.M0(this, new a7(zBooleanValue ? 1 : 0, null, (byte) 3), k7Var.a, true, false);
                                if (objM8 == jc3Var) {
                                    return jc3Var;
                                }
                                t8Var13 = t8Var18;
                                s6Var11 = s6Var16;
                                Iterable<String> iterable3 = (Iterable) objM8;
                                arrayList9 = new ArrayList(rl2.t0(iterable3, 10));
                                for (String str11 : iterable3) {
                                    x7 x7Var24 = t8.h;
                                    t8Var18.getClass();
                                    arrayList9.add(new ku3(null, null, str11, null));
                                }
                                r10 = 0;
                                x7 x7Var25 = t8.h;
                                t8Var13.getClass();
                                listE2 = t8.e(s6Var11, arrayList9);
                                r4 = r10;
                                listE = listE2;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var113 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num115 = r1.c;
                                            Integer num116 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case 12:
                                r8 = 0;
                                this.z = null;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 17;
                                objM9 = leg.M0(this, new c7(zBooleanValue ? 1 : 0, str8, (ja3) (false ? 1 : 0), (byte) 6), k7Var.a, true, false);
                                if (objM9 == jc3Var) {
                                    return jc3Var;
                                }
                                str4 = (String) objM9;
                                if (str4 != null) {
                                    x7 x7Var26 = t8.h;
                                    t8Var18.getClass();
                                    ku3Var3 = new ku3(r8, r8, str4, r8);
                                } else {
                                    ku3Var3 = r8;
                                }
                                listE2 = bn1.N(ku3Var3);
                                r10 = r8;
                                r4 = r10;
                                listE = listE2;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var114 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num117 = r1.c;
                                            Integer num118 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                r9 = 0;
                                this.z = null;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 18;
                                objM10 = leg.M0(this, new c7(zBooleanValue ? 1 : 0, str8, (ja3) (false ? 1 : 0), b2), k7Var.a, true, false);
                                if (objM10 == jc3Var) {
                                    return jc3Var;
                                }
                                str5 = (String) objM10;
                                if (str5 != null) {
                                    x7 x7Var27 = t8.h;
                                    t8Var18.getClass();
                                    ku3Var4 = new ku3(r9, r9, str5, r9);
                                } else {
                                    ku3Var4 = r9;
                                }
                                listE2 = bn1.N(ku3Var4);
                                r10 = r9;
                                r4 = r10;
                                listE = listE2;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var115 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num119 = r1.c;
                                            Integer num1110 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case 14:
                                z6 = false;
                                this.z = null;
                                this.B = t8Var18;
                                this.C = s6Var16;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 1;
                                objM11 = leg.M0(this, new a7(zBooleanValue ? 1 : 0, false ? 1 : 0, (byte) 6), k7Var.a, true, false);
                                if (objM11 == jc3Var) {
                                    return jc3Var;
                                }
                                t8Var14 = t8Var18;
                                s6Var12 = s6Var16;
                                x7 x7Var28 = t8.h;
                                t8Var14.getClass();
                                listE2 = t8.e(s6Var12, (List) objM11);
                                r10 = z6;
                                r4 = r10;
                                listE = listE2;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var116 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num1111 = r1.c;
                                            Integer num1112 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case 15:
                                z7 = false;
                                this.z = null;
                                this.B = t8Var18;
                                this.C = s6Var16;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 2;
                                objM12 = leg.M0(this, new a7(zBooleanValue ? 1 : 0, false ? 1 : 0, (byte) 5), k7Var.a, true, false);
                                if (objM12 == jc3Var) {
                                    return jc3Var;
                                }
                                t8Var15 = t8Var18;
                                s6Var13 = s6Var16;
                                x7 x7Var29 = t8.h;
                                t8Var15.getClass();
                                listE2 = t8.e(s6Var13, (List) objM12);
                                r10 = z7;
                                r4 = r10;
                                listE = listE2;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var117 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num1113 = r1.c;
                                            Integer num1114 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case 16:
                                this.z = null;
                                this.B = t8Var18;
                                this.C = s6Var16;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 14;
                                objM13 = leg.M0(this, new a7(zBooleanValue ? 1 : 0, null, b4), k7Var.a, true, false);
                                if (objM13 == jc3Var) {
                                    return jc3Var;
                                }
                                t8Var16 = t8Var18;
                                s6Var14 = s6Var16;
                                list = (List) objM13;
                                x7 x7Var30 = t8.h;
                                t8Var16.getClass();
                                List list4 = s6Var14.q;
                                arrayList4 = new ArrayList(rl2.t0(list4, 10));
                                it = list4.iterator();
                                j = 0;
                                i2 = 0;
                                while (it.hasNext()) {
                                    int iIntValue2 = ((Number) it.next()).intValue();
                                    while (i2 < list.size() && j < iIntValue2) {
                                        j += ((mu3) list.get(i2)).b;
                                        i2++;
                                    }
                                    mu3Var = (mu3) ql2.N0(i2 - 1, list);
                                    if (mu3Var != null || (str3 = mu3Var.a) == null || j < iIntValue2) {
                                        str3 = null;
                                    }
                                    arrayList4.add(str3);
                                }
                                arrayListE = new ArrayList(rl2.t0(arrayList4, 10));
                                size2 = arrayList4.size();
                                while (i4 < size2) {
                                    Object obj8 = arrayList4.get(i4);
                                    i4++;
                                    str2 = (String) obj8;
                                    if (str2 != null) {
                                        t8Var18.getClass();
                                        ku3Var = new ku3(null, null, str2, null);
                                    } else {
                                        ku3Var = null;
                                    }
                                    arrayListE.add(ku3Var);
                                }
                                r4 = 0;
                                listE = arrayListE;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var118 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num1115 = r1.c;
                                            Integer num1116 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            case 17:
                                z8 = false;
                                this.z = null;
                                this.B = t8Var18;
                                this.C = s6Var16;
                                this.y = zBooleanValue ? 1 : 0;
                                this.A = zBooleanValue2;
                                this.x = (byte) 10;
                                objM14 = leg.M0(this, new a7(zBooleanValue ? 1 : 0, false ? 1 : 0, b5), k7Var.a, true, false);
                                if (objM14 == jc3Var) {
                                    return jc3Var;
                                }
                                t8Var17 = t8Var18;
                                s6Var15 = s6Var16;
                                x7 x7Var31 = t8.h;
                                t8Var17.getClass();
                                listE = t8.e(s6Var15, (List) objM14);
                                r4 = z8;
                                arrayList8 = new ArrayList(rl2.t0(listE, 10));
                                while (r0.hasNext()) {
                                    if (r1 != 0) {
                                        ValueOf = r4;
                                    } else {
                                        ValueOf = r4;
                                    }
                                    if (r1 == 0) {
                                        nh3Var = r4;
                                    } else {
                                        if (ValueOf == 0) {
                                            r1 = r4;
                                        }
                                        if (r1 != 0) {
                                            x7 x7Var119 = t8.h;
                                            t8Var18.getClass();
                                            str6 = r1.b;
                                            Integer num1117 = r1.c;
                                            Integer num1118 = r1.d;
                                            if (str6 != null) {
                                                nh3Var = r4;
                                            } else {
                                                nh3Var = r4;
                                            }
                                        } else {
                                            nh3Var = r4;
                                        }
                                    }
                                    arrayList8.add(new pq7(ValueOf, nh3Var));
                                }
                                return arrayList8;
                            default:
                                qp3.c();
                                return null;
                        }
                    case 1:
                        s6 s6Var17 = (s6) this.C;
                        t8 t8Var19 = (t8) this.B;
                        d26.N(obj);
                        t8Var14 = t8Var19;
                        z6 = false;
                        s6Var12 = s6Var17;
                        objM11 = obj;
                        x7 x7Var210 = t8.h;
                        t8Var14.getClass();
                        listE2 = t8.e(s6Var12, (List) objM11);
                        r10 = z6;
                        r4 = r10;
                        listE = listE2;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var1110 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num1119 = r1.c;
                                    Integer num11110 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 2:
                        s6 s6Var18 = (s6) this.C;
                        t8 t8Var20 = (t8) this.B;
                        d26.N(obj);
                        t8Var15 = t8Var20;
                        z7 = false;
                        s6Var13 = s6Var18;
                        objM12 = obj;
                        x7 x7Var211 = t8.h;
                        t8Var15.getClass();
                        listE2 = t8.e(s6Var13, (List) objM12);
                        r10 = z7;
                        r4 = r10;
                        listE = listE2;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var1111 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num11111 = r1.c;
                                    Integer num11112 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 3:
                        s6 s6Var19 = (s6) this.C;
                        t8 t8Var21 = (t8) this.B;
                        d26.N(obj);
                        t8Var2 = t8Var21;
                        s6Var2 = s6Var19;
                        objM2 = obj;
                        x7 x7Var32 = t8.h;
                        t8Var2.getClass();
                        arrayListE = t8.e(s6Var2, (List) objM2);
                        r4 = 0;
                        listE = arrayListE;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var1112 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num11113 = r1.c;
                                    Integer num11114 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 4:
                        s6 s6Var20 = (s6) this.C;
                        t8 t8Var22 = (t8) this.B;
                        d26.N(obj);
                        t8Var3 = t8Var22;
                        z3 = false;
                        s6Var3 = s6Var20;
                        objM3 = obj;
                        x7 x7Var33 = t8.h;
                        t8Var3.getClass();
                        listE2 = t8.e(s6Var3, (List) objM3);
                        r10 = z3;
                        r4 = r10;
                        listE = listE2;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var1113 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num11115 = r1.c;
                                    Integer num11116 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 5:
                        s6 s6Var21 = (s6) this.C;
                        t8 t8Var23 = (t8) this.B;
                        d26.N(obj);
                        t8Var4 = t8Var23;
                        z4 = false;
                        s6Var4 = s6Var21;
                        objM4 = obj;
                        x7 x7Var120 = t8.h;
                        t8Var4.getClass();
                        listE2 = t8.e(s6Var4, (List) objM4);
                        r10 = z4;
                        r4 = r10;
                        listE = listE2;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var1114 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num11117 = r1.c;
                                    Integer num11118 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 6:
                        t8 t8Var24 = (t8) this.E;
                        s6 s6Var22 = (s6) this.C;
                        t8 t8Var25 = (t8) this.B;
                        d26.N(obj);
                        t8Var6 = t8Var25;
                        s6Var5 = s6Var22;
                        t8Var5 = t8Var24;
                        objM5 = obj;
                        x7 x7Var121 = t8.h;
                        t8Var5.getClass();
                        ArrayList arrayListF2 = t8.f(10, (List) objM5);
                        t8Var6.getClass();
                        arrayListE = t8.e(s6Var5, arrayListF2);
                        r4 = 0;
                        listE = arrayListE;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var1115 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num11119 = r1.c;
                                    Integer num111110 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 7:
                        s6 s6Var23 = (s6) this.C;
                        t8 t8Var26 = (t8) this.B;
                        d26.N(obj);
                        t8Var7 = t8Var26;
                        z5 = false;
                        s6Var6 = s6Var23;
                        objM6 = obj;
                        x7 x7Var122 = t8.h;
                        t8Var7.getClass();
                        listE2 = t8.e(s6Var6, (List) objM6);
                        r10 = z5;
                        r4 = r10;
                        listE = listE2;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var1116 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num111111 = r1.c;
                                    Integer num111112 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 8:
                        s6 s6Var24 = (s6) this.C;
                        t8 t8Var27 = (t8) this.B;
                        d26.N(obj);
                        t8Var8 = t8Var27;
                        s6Var7 = s6Var24;
                        objA = obj;
                        x7 x7Var123 = t8.h;
                        t8Var8.getClass();
                        arrayListE = t8.e(s6Var7, (List) objA);
                        r4 = 0;
                        listE = arrayListE;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var1117 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num111113 = r1.c;
                                    Integer num111114 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 9:
                        s6 s6Var25 = (s6) this.C;
                        t8 t8Var28 = (t8) this.B;
                        d26.N(obj);
                        t8Var9 = t8Var28;
                        s6Var8 = s6Var25;
                        objA2 = obj;
                        x7 x7Var212 = t8.h;
                        t8Var9.getClass();
                        arrayListE = t8.e(s6Var8, (List) objA2);
                        r4 = 0;
                        listE = arrayListE;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var1118 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num111115 = r1.c;
                                    Integer num111116 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 10:
                        s6 s6Var26 = (s6) this.C;
                        t8 t8Var29 = (t8) this.B;
                        d26.N(obj);
                        t8Var17 = t8Var29;
                        z8 = false;
                        s6Var15 = s6Var26;
                        objM14 = obj;
                        x7 x7Var34 = t8.h;
                        t8Var17.getClass();
                        listE = t8.e(s6Var15, (List) objM14);
                        r4 = z8;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var1119 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num111117 = r1.c;
                                    Integer num111118 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 11:
                        s6 s6Var27 = (s6) this.C;
                        t8 t8Var30 = (t8) this.B;
                        d26.N(obj);
                        t8Var = t8Var30;
                        z = false;
                        s6Var = s6Var27;
                        objM0 = obj;
                        x7 x7Var35 = t8.h;
                        t8Var.getClass();
                        listE = t8.e(s6Var, (List) objM0);
                        r4 = z;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var11110 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num111119 = r1.c;
                                    Integer num1111110 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 12:
                        t8 t8Var31 = (t8) this.E;
                        s6 s6Var28 = (s6) this.C;
                        t8 t8Var32 = (t8) this.B;
                        d26.N(obj);
                        t8Var11 = t8Var32;
                        s6Var9 = s6Var28;
                        t8Var10 = t8Var31;
                        objV = obj;
                        x7 x7Var213 = t8.h;
                        t8Var10.getClass();
                        List listG2 = t8.g((List) objV);
                        hashSet = new HashSet();
                        arrayList = new ArrayList();
                        while (r0.hasNext()) {
                            if (hashSet.add(xcg.x1(7, ((gn3) obj7).a))) {
                                arrayList.add(obj7);
                            }
                        }
                        arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                        size = arrayList.size();
                        while (r5 < size) {
                            String str12 = ((gn3) arrayList.get(r5)).a;
                            t8Var18.getClass();
                            arrayList2.add(new ku3(null, null, str12, null));
                            r5++;
                        }
                        t8Var11.getClass();
                        ArrayList arrayListE3 = t8.e(s6Var9, arrayList2);
                        r4 = 0;
                        listE = arrayListE3;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var11111 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num1111111 = r1.c;
                                    Integer num1111112 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        s6 s6Var29 = (s6) this.C;
                        t8 t8Var33 = (t8) this.B;
                        d26.N(obj);
                        t8Var12 = t8Var33;
                        s6Var10 = s6Var29;
                        objM7 = obj;
                        Iterable<String> iterable4 = (Iterable) objM7;
                        arrayList3 = new ArrayList(rl2.t0(iterable4, 10));
                        while (r0.hasNext()) {
                            x7 x7Var214 = t8.h;
                            t8Var18.getClass();
                            arrayList3.add(new ku3(null, null, str10, null));
                        }
                        r10 = 0;
                        x7 x7Var215 = t8.h;
                        t8Var12.getClass();
                        listE2 = t8.e(s6Var10, arrayList3);
                        r4 = r10;
                        listE = listE2;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var11112 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num1111113 = r1.c;
                                    Integer num1111114 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 14:
                        s6 s6Var30 = (s6) this.C;
                        t8 t8Var34 = (t8) this.B;
                        d26.N(obj);
                        t8Var16 = t8Var34;
                        s6Var14 = s6Var30;
                        objM13 = obj;
                        list = (List) objM13;
                        x7 x7Var36 = t8.h;
                        t8Var16.getClass();
                        List list5 = s6Var14.q;
                        arrayList4 = new ArrayList(rl2.t0(list5, 10));
                        it = list5.iterator();
                        j = 0;
                        i2 = 0;
                        while (it.hasNext()) {
                            int iIntValue3 = ((Number) it.next()).intValue();
                            while (i2 < list.size()) {
                                j += ((mu3) list.get(i2)).b;
                                i2++;
                            }
                            mu3Var = (mu3) ql2.N0(i2 - 1, list);
                            if (mu3Var != null) {
                                str3 = null;
                            } else {
                                str3 = null;
                            }
                            arrayList4.add(str3);
                        }
                        arrayListE = new ArrayList(rl2.t0(arrayList4, 10));
                        size2 = arrayList4.size();
                        while (i4 < size2) {
                            Object obj9 = arrayList4.get(i4);
                            i4++;
                            str2 = (String) obj9;
                            if (str2 != null) {
                                t8Var18.getClass();
                                ku3Var = new ku3(null, null, str2, null);
                            } else {
                                ku3Var = null;
                            }
                            arrayListE.add(ku3Var);
                        }
                        r4 = 0;
                        listE = arrayListE;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var11113 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num1111115 = r1.c;
                                    Integer num1111116 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 15:
                        z2 = this.A;
                        int i5 = this.y;
                        str = this.z;
                        d26.N(obj);
                        i = i5;
                        objM1 = obj;
                        Iterable iterable5 = (Iterable) objM1;
                        iQ = kk8.Q(rl2.t0(iterable5, 10));
                        if (iQ < 16) {
                            iQ = 16;
                        }
                        linkedHashMap = new LinkedHashMap(iQ);
                        while (r1.hasNext()) {
                            linkedHashMap.put(((bte) obj4).a, obj4);
                        }
                        this.z = null;
                        this.B = linkedHashMap;
                        this.y = i;
                        this.A = z2;
                        this.x = (byte) 16;
                        x7 x7Var37 = t8.h;
                        objD = t8Var18.d(i, this, str);
                        if (objD == jc3Var) {
                            return jc3Var;
                        }
                        list2 = (List) objD;
                        List list6 = s6Var16.q;
                        arrayList5 = new ArrayList(rl2.t0(list6, 10));
                        it2 = list6.iterator();
                        while (it2.hasNext()) {
                            iIntValue = ((Number) it2.next()).intValue();
                            arrayList6 = new ArrayList();
                            while (r11.hasNext()) {
                                if (((uf8) obj5).b >= iIntValue) {
                                    arrayList6.add(obj5);
                                }
                            }
                            arrayList7 = new ArrayList();
                            size3 = arrayList6.size();
                            i3 = 0;
                            while (i3 < size3) {
                                Object obj10 = arrayList6.get(i3);
                                i3++;
                                bteVar2 = (bte) linkedHashMap.get(((uf8) obj10).a);
                                if (bteVar2 != null) {
                                    arrayList7.add(bteVar2);
                                }
                            }
                            bteVar = (bte) ql2.c1(arrayList7, v76.y(new k5((byte) 6), new k5((byte) 7)));
                            if (bteVar != null) {
                                ku3Var2 = new ku3(null, null, bteVar.b, bteVar.c);
                            } else {
                                ku3Var2 = null;
                            }
                            arrayList5.add(ku3Var2);
                        }
                        arrayListE = arrayList5;
                        r4 = 0;
                        listE = arrayListE;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var11114 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num1111117 = r1.c;
                                    Integer num1111118 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 16:
                        Map map = (Map) this.B;
                        d26.N(obj);
                        linkedHashMap = map;
                        objD = obj;
                        list2 = (List) objD;
                        List list7 = s6Var16.q;
                        arrayList5 = new ArrayList(rl2.t0(list7, 10));
                        it2 = list7.iterator();
                        while (it2.hasNext()) {
                            iIntValue = ((Number) it2.next()).intValue();
                            arrayList6 = new ArrayList();
                            while (r11.hasNext()) {
                                if (((uf8) obj5).b >= iIntValue) {
                                    arrayList6.add(obj5);
                                }
                            }
                            arrayList7 = new ArrayList();
                            size3 = arrayList6.size();
                            i3 = 0;
                            while (i3 < size3) {
                                Object obj11 = arrayList6.get(i3);
                                i3++;
                                bteVar2 = (bte) linkedHashMap.get(((uf8) obj11).a);
                                if (bteVar2 != null) {
                                    arrayList7.add(bteVar2);
                                }
                            }
                            bteVar = (bte) ql2.c1(arrayList7, v76.y(new k5((byte) 6), new k5((byte) 7)));
                            if (bteVar != null) {
                                ku3Var2 = new ku3(null, null, bteVar.b, bteVar.c);
                            } else {
                                ku3Var2 = null;
                            }
                            arrayList5.add(ku3Var2);
                        }
                        arrayListE = arrayList5;
                        r4 = 0;
                        listE = arrayListE;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var11115 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num1111119 = r1.c;
                                    Integer num11111110 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 17:
                        d26.N(obj);
                        objM9 = obj;
                        r8 = 0;
                        str4 = (String) objM9;
                        if (str4 != null) {
                            x7 x7Var216 = t8.h;
                            t8Var18.getClass();
                            ku3Var3 = new ku3(r8, r8, str4, r8);
                        } else {
                            ku3Var3 = r8;
                        }
                        listE2 = bn1.N(ku3Var3);
                        r10 = r8;
                        r4 = r10;
                        listE = listE2;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var11116 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num11111111 = r1.c;
                                    Integer num11111112 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 18:
                        d26.N(obj);
                        objM10 = obj;
                        r9 = 0;
                        str5 = (String) objM10;
                        if (str5 != null) {
                            x7 x7Var217 = t8.h;
                            t8Var18.getClass();
                            ku3Var4 = new ku3(r9, r9, str5, r9);
                        } else {
                            ku3Var4 = r9;
                        }
                        listE2 = bn1.N(ku3Var4);
                        r10 = r9;
                        r4 = r10;
                        listE = listE2;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var11117 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num11111113 = r1.c;
                                    Integer num11111114 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    case 19:
                        s6 s6Var31 = (s6) this.C;
                        t8 t8Var35 = (t8) this.B;
                        d26.N(obj);
                        t8Var13 = t8Var35;
                        s6Var11 = s6Var31;
                        objM8 = obj;
                        Iterable<String> iterable6 = (Iterable) objM8;
                        arrayList9 = new ArrayList(rl2.t0(iterable6, 10));
                        while (r0.hasNext()) {
                            x7 x7Var218 = t8.h;
                            t8Var18.getClass();
                            arrayList9.add(new ku3(null, null, str11, null));
                        }
                        r10 = 0;
                        x7 x7Var219 = t8.h;
                        t8Var13.getClass();
                        listE2 = t8.e(s6Var11, arrayList9);
                        r4 = r10;
                        listE = listE2;
                        arrayList8 = new ArrayList(rl2.t0(listE, 10));
                        while (r0.hasNext()) {
                            if (r1 != 0) {
                                ValueOf = r4;
                            } else {
                                ValueOf = r4;
                            }
                            if (r1 == 0) {
                                nh3Var = r4;
                            } else {
                                if (ValueOf == 0) {
                                    r1 = r4;
                                }
                                if (r1 != 0) {
                                    x7 x7Var11118 = t8.h;
                                    t8Var18.getClass();
                                    str6 = r1.b;
                                    Integer num11111115 = r1.c;
                                    Integer num11111116 = r1.d;
                                    if (str6 != null) {
                                        nh3Var = r4;
                                    } else {
                                        nh3Var = r4;
                                    }
                                } else {
                                    nh3Var = r4;
                                }
                            }
                            arrayList8.add(new pq7(ValueOf, nh3Var));
                        }
                        return arrayList8;
                    default:
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            default:
                bze bzeVar = (bze) obj3;
                cte cteVar = (cte) obj2;
                byte b6 = this.x;
                if (b6 != 0) {
                    if (b6 == 1) {
                        d26.N(obj);
                    } else {
                        if (b6 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return woi.a;
                }
                d26.N(obj);
                p4g p4gVar = (p4g) this.B;
                this.x = (byte) 1;
                if (p4gVar.v(this) == jc3Var) {
                    return jc3Var;
                }
                qk8 qk8Var = (qk8) this.C;
                if (qk8Var != null) {
                    w6j w6jVar = bzeVar.l;
                    String str13 = bzeVar.F;
                    int i6 = ((nx4) this.E).e;
                    int i7 = this.y;
                    String str14 = this.z;
                    boolean z9 = this.A;
                    if (cteVar != null) {
                        strX0 = bzeVar.x0(cteVar);
                        num2 = cteVar.c;
                        Integer numW = h7e.W(cteVar);
                        strP = h7e.P(cteVar);
                        numX = h7e.X(cteVar);
                        d = cteVar.h;
                        num = numW;
                    } else {
                        num = null;
                        strX0 = null;
                        num2 = null;
                        d = null;
                        strP = null;
                        numX = null;
                    }
                    Boolean bool = bzeVar.G;
                    Boolean boolValueOf = bool == null ? cteVar != null ? Boolean.valueOf(cteVar.q) : null : bool;
                    this.x = (byte) 2;
                    if (w6jVar.k(str13, i6, i7, qk8Var, str14, z9, strX0, num2, num, strP, numX, d, boolValueOf, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woi.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8(t8 t8Var, s6 s6Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.F = t8Var;
        this.D = s6Var;
    }
}
