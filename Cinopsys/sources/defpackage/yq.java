package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class yq extends ojg implements vt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq(kd kdVar, dr drVar, ja3 ja3Var) {
        super(3, ja3Var);
        this.w = (byte) 0;
        this.z = kdVar;
        this.A = drVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj4 = this.A;
        switch (b) {
            case 0:
                yq yqVar = new yq((kd) this.z, (dr) obj4, (ja3) obj3);
                yqVar.y = (ir) obj;
                return yqVar.x(woiVar);
            case 1:
                yq yqVar2 = new yq((ja3) obj3, obj4, (byte) 1);
                yqVar2.y = (sg5) obj;
                yqVar2.z = obj2;
                return yqVar2.x(woiVar);
            case 2:
                yq yqVar3 = new yq((ja3) obj3, obj4, (byte) 2);
                yqVar3.y = (sg5) obj;
                yqVar3.z = obj2;
                return yqVar3.x(woiVar);
            case 3:
                yq yqVar4 = new yq((ja3) obj3, obj4, (byte) 3);
                yqVar4.y = (sg5) obj;
                yqVar4.z = obj2;
                return yqVar4.x(woiVar);
            case 4:
                yq yqVar5 = new yq((ja3) obj3, obj4, (byte) 4);
                yqVar5.y = (sg5) obj;
                yqVar5.z = obj2;
                return yqVar5.x(woiVar);
            case 5:
                yq yqVar6 = new yq((ja3) obj3, obj4, (byte) 5);
                yqVar6.y = (sg5) obj;
                yqVar6.z = obj2;
                return yqVar6.x(woiVar);
            case 6:
                yq yqVar7 = new yq((ja3) obj3, obj4, (byte) 6);
                yqVar7.y = (sg5) obj;
                yqVar7.z = obj2;
                return yqVar7.x(woiVar);
            case 7:
                yq yqVar8 = new yq((ja3) obj3, obj4, (byte) 7);
                yqVar8.y = (sg5) obj;
                yqVar8.z = obj2;
                return yqVar8.x(woiVar);
            case 8:
                yq yqVar9 = new yq((ja3) obj3, obj4, (byte) 8);
                yqVar9.y = (sg5) obj;
                yqVar9.z = (Object[]) obj2;
                return yqVar9.x(woiVar);
            case 9:
                yq yqVar10 = new yq((ja3) obj3, obj4, (byte) 9);
                yqVar10.y = (sg5) obj;
                yqVar10.z = obj2;
                return yqVar10.x(woiVar);
            case 10:
                yq yqVar11 = new yq((ja3) obj3, obj4, (byte) 10);
                yqVar11.y = (sg5) obj;
                yqVar11.z = obj2;
                return yqVar11.x(woiVar);
            case 11:
                yq yqVar12 = new yq((ja3) obj3, obj4, (byte) 11);
                yqVar12.y = (sg5) obj;
                yqVar12.z = obj2;
                return yqVar12.x(woiVar);
            case 12:
                yq yqVar13 = new yq((u3g) obj4, (ja3) obj3);
                yqVar13.y = (sg5) obj;
                yqVar13.z = (Throwable) obj2;
                return yqVar13.x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                yq yqVar14 = new yq((ja3) obj3, obj4, (byte) 13);
                yqVar14.y = (sg5) obj;
                yqVar14.z = obj2;
                return yqVar14.x(woiVar);
            default:
                yq yqVar15 = new yq((ja3) obj3, obj4, (byte) 14);
                yqVar15.y = (sg5) obj;
                yqVar15.z = obj2;
                return yqVar15.x(woiVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x028e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0292  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:259:? A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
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
        rg5 ba0Var;
        rg5 my0Var;
        rg5 rg5VarO;
        String str;
        Long l;
        rb9 rb9Var;
        String str2;
        rb9 rb9Var2;
        rb9 rb9Var3;
        byte b = this.w;
        char c = 16;
        Iterable iterable = mp4.q;
        byte b2 = 5;
        byte b3 = 3;
        byte b4 = 2;
        byte b5 = 0;
        byte b6 = 7;
        Object obj2 = woi.a;
        Object obj3 = this.A;
        Object obj4 = jc3.q;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                ir irVar = (ir) this.y;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                kd kdVar = (kd) this.z;
                z zVar = new z((dr) obj3, irVar, (byte) 11);
                this.y = null;
                this.x = true;
                return kdVar.p(zVar, this) == obj4 ? obj4 : obj2;
            case 1:
                sg5 sg5Var = (sg5) this.y;
                Object obj5 = this.z;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                qu2 qu2Var = (qu2) obj5;
                if (qu2Var.a()) {
                    cv2 cv2Var = (cv2) obj3;
                    l5g l5gVarC = cv2Var.i.c(cv2Var.h);
                    rg5 rg5VarX = ((xq2) qu2Var.b.t).x();
                    yu2 yu2Var = new yu2(b3, ja3Var, (byte) 0);
                    z = true;
                    ba0Var = new c83(rg5VarX, l5gVarC, yu2Var, (byte) 1);
                } else {
                    z = true;
                    ba0Var = new ba0(Boolean.FALSE, b6);
                }
                this.y = null;
                this.z = null;
                this.x = z;
                return ual.y(sg5Var, ba0Var, this) == obj4 ? obj4 : obj2;
            case 2:
                i83 i83Var = ((p93) obj3).c;
                sg5 sg5Var2 = (sg5) this.y;
                Object obj6 = this.z;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                wv0 wv0Var = (wv0) obj6;
                g83 g83VarB = i83Var.b(wv0Var);
                c83 c83VarA = i83Var.a(wv0Var);
                o93 o93Var = new o93(b3, ja3Var, (byte) 0);
                this.y = null;
                this.z = null;
                this.x = true;
                s06.L(sg5Var2);
                Object objM = d26.m(this, sg5Var2, z63.u, new ci5((Object) o93Var, ja3Var, (byte) 4), new rg5[]{g83VarB, c83VarA});
                if (objM != obj4) {
                    objM = obj2;
                }
                if (objM != obj4) {
                    objM = obj2;
                }
                return objM == obj4 ? obj4 : obj2;
            case 3:
                sg5 sg5Var3 = (sg5) this.y;
                Object obj7 = this.z;
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                c83 c83VarB = ((x75) obj3).f.b();
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var3, c83VarB, this) == obj4 ? obj4 : obj2;
            case 4:
                sg5 sg5Var4 = (sg5) this.y;
                Object obj8 = this.z;
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Map map = (Map) obj8;
                if (map.isEmpty()) {
                    my0Var = new ba0(new k3b(map, np4.q), b6);
                } else {
                    jbb jbbVar = ((zm5) obj3).d;
                    List listY1 = ql2.y1(map.keySet());
                    jbbVar.getClass();
                    StringBuilder sb = new StringBuilder();
                    sb.append("SELECT * FROM people WHERE tmdb_id IN (");
                    my0Var = new my0(jn4.D(jbbVar.a, new String[]{"people"}, new nw1(lra.q(")", sb, listY1), listY1, ja3Var, (byte) 28)), map, b2);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var4, my0Var, this) == obj4 ? obj4 : obj2;
            case 5:
                w6j w6jVar = ((d28) obj3).d;
                sg5 sg5Var5 = (sg5) this.y;
                Object obj9 = this.z;
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                mx6 mx6Var = (mx6) obj9;
                if (mx6Var != null) {
                    iterable = mx6Var;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj10 : iterable) {
                    pz7 pz7Var = (pz7) obj10;
                    wh9 wh9Var = pz7Var.b;
                    if (wh9Var == wh9.v || wh9Var == wh9.w) {
                        if (pz7Var.u != null) {
                            arrayList.add(obj10);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    deb debVar = deb.v;
                    rg5VarO = new ba0(new h18(debVar, debVar, debVar), b6);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj11 = arrayList.get(i);
                        i++;
                        String str3 = ((pz7) obj11).u;
                        if (str3 != null) {
                            arrayList2.add(str3);
                        }
                    }
                    List listY2 = ql2.y1(ql2.C1(arrayList2));
                    w6jVar.getClass();
                    rg5 rg5VarA0 = leg.a0(new kya(di5.b(new ba0(w6jVar.a, b6), new n5j(ja3Var, listY2, w6jVar, b5)), (byte) 1));
                    w6jVar.getClass();
                    rg5 rg5VarA1 = leg.a0(di5.b(new ba0(w6jVar.a, b6), new n5j(ja3Var, listY2, w6jVar, b4)));
                    w6jVar.getClass();
                    rg5 rg5VarA2 = leg.a0(new kya(di5.b(new ba0(w6jVar.a, b6), new n5j(ja3Var, listY2, w6jVar, (byte) 0)), (byte) 2));
                    w6jVar.getClass();
                    rg5VarO = bv3.o(rg5VarA0, rg5VarA1, rg5VarA2, leg.a0(di5.b(new ba0(w6jVar.a, b6), new n5j(ja3Var, listY2, w6jVar, b3))), new y18(arrayList, null));
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var5, rg5VarO, this) == obj4 ? obj4 : obj2;
            case 6:
                sg5 sg5Var6 = (sg5) this.y;
                Object obj12 = this.z;
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                List list = (List) obj12;
                g38 g38Var = (g38) obj3;
                g38Var.getClass();
                k3b k3bVarQ = g38.q(list);
                List list2 = (List) k3bVarQ.q;
                List list3 = (List) k3bVarQ.t;
                rg5 ba0Var2 = (list2.isEmpty() && list3.isEmpty()) ? new ba0(list, b6) : new c83(g38Var.j(list2, wh9.t), g38Var.j(list3, wh9.u), new s28(list, g38Var, null), (byte) 1);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var6, ba0Var2, this) == obj4 ? obj4 : obj2;
            case 7:
                fua fuaVar = (fua) obj3;
                sg5 sg5Var7 = (sg5) this.y;
                Object obj13 = this.z;
                boolean z9 = this.x;
                if (z9) {
                    if (z9) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                bq2 bq2Var = fuaVar.l;
                String strName = fuaVar.b.name();
                List listT = fuaVar.t();
                bq2Var.getClass();
                strName.getClass();
                zp2 zp2Var = new zp2(jn4.D(bq2Var.b.a, new String[]{"blocked_users"}, new va8(b4, ja3Var, c)), bq2Var, strName, listT, (byte) 0);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var7, zp2Var, this) == obj4 ? obj4 : obj2;
            case 8:
                sg5 sg5Var8 = (sg5) this.y;
                Object[] objArr = (Object[]) this.z;
                boolean z10 = this.x;
                if (z10) {
                    if (z10) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ArrayList arrayList3 = new ArrayList();
                for (List list4 : (List[]) objArr) {
                    vl2.x0(arrayList3, list4);
                }
                int iQ = kk8.Q(rl2.t0(arrayList3, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ >= 16 ? iQ : 16);
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj14 = arrayList3.get(i2);
                    i2++;
                    rb9 rb9Var4 = (rb9) obj14;
                    linkedHashMap.put(new k3b(rb9Var4.f, rb9Var4.b), obj14);
                }
                List<rti> list5 = (List) obj3;
                ArrayList arrayList4 = new ArrayList(rl2.t0(list5, 10));
                for (rti rtiVar : list5) {
                    String str4 = rtiVar.l;
                    long j = rtiVar.m;
                    switch (str4.hashCode()) {
                        case -1544438277:
                            if (str4.equals("episode")) {
                                l = rtiVar.q;
                                if (l != null) {
                                    rb9Var = (rb9) linkedHashMap.get(new k3b(wh9.u, String.valueOf(l.longValue())));
                                    if (rb9Var != null) {
                                        str2 = rb9Var.g;
                                    } else {
                                        str2 = null;
                                    }
                                    str = str2;
                                } else {
                                    str = null;
                                }
                            } else {
                                str = null;
                            }
                            break;
                        case -906335517:
                            if (str4.equals("season")) {
                                l = rtiVar.q;
                                if (l != null) {
                                    rb9Var = (rb9) linkedHashMap.get(new k3b(wh9.u, String.valueOf(l.longValue())));
                                    if (rb9Var != null) {
                                        str2 = rb9Var.g;
                                    } else {
                                        str2 = null;
                                    }
                                    str = str2;
                                } else {
                                    str = null;
                                }
                            } else {
                                str = null;
                            }
                            break;
                        case 3529469:
                            if (!str4.equals("show") || (rb9Var2 = (rb9) linkedHashMap.get(new k3b(wh9.u, String.valueOf(j)))) == null) {
                                str = null;
                            } else {
                                str2 = rb9Var2.g;
                                str = str2;
                            }
                            break;
                        case 104087344:
                            if (!str4.equals("movie") || (rb9Var3 = (rb9) linkedHashMap.get(new k3b(wh9.t, String.valueOf(j)))) == null) {
                                str = null;
                            } else {
                                str2 = rb9Var3.g;
                                str = str2;
                            }
                            break;
                        default:
                            str = null;
                            break;
                    }
                    qti qtiVarT = nsh.t(rtiVar);
                    if (str != null) {
                        qtiVarT = qti.a(qtiVarT, null, str, qtiVarT.q != null ? str : null, null, 16709631);
                    }
                    arrayList4.add(qtiVarT);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return sg5Var8.m(arrayList4, this) == obj4 ? obj4 : obj2;
            case 9:
                sg5 sg5Var9 = (sg5) this.y;
                Object obj15 = this.z;
                boolean z11 = this.x;
                if (z11) {
                    if (z11) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rg5 ba0Var3 = ((wv0) obj15) == wv0.v ? (rg5) obj3 : new ba0(iterable, b6);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var9, ba0Var3, this) == obj4 ? obj4 : obj2;
            case 10:
                sg5 sg5Var10 = (sg5) this.y;
                Object obj16 = this.z;
                boolean z12 = this.x;
                if (z12) {
                    if (z12) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                l5g l5gVarC2 = ((i7d) obj3).d.c((wv0) obj16);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var10, l5gVarC2, this) == obj4 ? obj4 : obj2;
            case 11:
                w1j w1jVar = (w1j) ((w1) obj3).t;
                sg5 sg5Var11 = (sg5) this.y;
                Object obj17 = this.z;
                boolean z13 = this.x;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                boolean zBooleanValue = ((Boolean) obj17).booleanValue();
                gu3 gu3Var = gu3.a;
                ea8 ea8VarN = gu3.N();
                c83 c83VarA2 = w1jVar.A(zBooleanValue ? 1 : 0);
                c83 c83VarD = jn4.D(w1jVar.a, new String[]{"watch_history", "hidden_items", "shows"}, new nud(tl8.A(ea8VarN, new zq3(b5, b5, 6, b3)).toString(), zBooleanValue ? 1 : 0, ja3Var, (byte) 27));
                wj1 wj1Var = new wj1(b3, ja3Var, b2);
                this.y = null;
                this.z = null;
                this.x = true;
                s06.L(sg5Var11);
                Object objM2 = d26.m(this, sg5Var11, z63.u, new ci5((Object) wj1Var, ja3Var, (byte) 4), new rg5[]{c83VarA2, c83VarD});
                if (objM2 != obj4) {
                    objM2 = obj2;
                }
                if (objM2 != obj4) {
                    objM2 = obj2;
                }
                return objM2 == obj4 ? obj4 : obj2;
            case 12:
                sg5 sg5Var12 = (sg5) this.y;
                Throwable th = (Throwable) this.z;
                boolean z14 = this.x;
                if (z14) {
                    if (z14) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                leg.X0(((u3g) obj3).d.a, th, "preferences read failed; emitting DEFAULT", true);
                this.y = null;
                this.z = null;
                this.x = true;
                return sg5Var12.m(a3g.f, this) == obj4 ? obj4 : obj2;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                sg5 sg5Var13 = (sg5) this.y;
                Object obj18 = this.z;
                boolean z15 = this.x;
                if (z15) {
                    if (z15) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                p28 p28Var = new p28(((ibg) obj3).a.A(((Boolean) obj18).booleanValue() ? 1 : 0), (byte) 14);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var13, p28Var, this) == obj4 ? obj4 : obj2;
            default:
                sg5 sg5Var14 = (sg5) this.y;
                Object obj19 = this.z;
                boolean z16 = this.x;
                if (z16) {
                    if (z16) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                String str5 = (String) obj19;
                pgc pgcVar = ((dcg) obj3).b;
                pgcVar.getClass();
                str5.getClass();
                mgc mgcVar = pgcVar.b;
                mgcVar.getClass();
                c83 c83VarD2 = jn4.D(mgcVar.a, new String[]{"provider_catalog"}, new rbc(str5, ja3Var, b6));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var14, c83VarD2, this) == obj4 ? obj4 : obj2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yq(ja3 ja3Var, Object obj, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq(u3g u3gVar, ja3 ja3Var) {
        super(3, ja3Var);
        this.w = (byte) 12;
        this.A = u3gVar;
    }
}
