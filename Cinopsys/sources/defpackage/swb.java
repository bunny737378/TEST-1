package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class swb extends ojg implements vt5 {
    public final /* synthetic */ ixb A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ swb(ja3 ja3Var, ixb ixbVar, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = ixbVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        ixb ixbVar = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                swb swbVar = new swb(ja3Var, ixbVar, (byte) 0);
                swbVar.y = sg5Var;
                swbVar.z = obj2;
                return swbVar.x(woiVar);
            case 1:
                swb swbVar2 = new swb(ja3Var, ixbVar, (byte) 1);
                swbVar2.y = sg5Var;
                swbVar2.z = obj2;
                return swbVar2.x(woiVar);
            case 2:
                swb swbVar3 = new swb(ja3Var, ixbVar, (byte) 2);
                swbVar3.y = sg5Var;
                swbVar3.z = obj2;
                return swbVar3.x(woiVar);
            case 3:
                swb swbVar4 = new swb(ja3Var, ixbVar, (byte) 3);
                swbVar4.y = sg5Var;
                swbVar4.z = obj2;
                return swbVar4.x(woiVar);
            case 4:
                swb swbVar5 = new swb(ja3Var, ixbVar, (byte) 4);
                swbVar5.y = sg5Var;
                swbVar5.z = obj2;
                return swbVar5.x(woiVar);
            default:
                swb swbVar6 = new swb(ja3Var, ixbVar, (byte) 5);
                swbVar6.y = sg5Var;
                swbVar6.z = obj2;
                return swbVar6.x(woiVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00dd  */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r10v14 */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        ?? r10;
        c83 c83VarD;
        c83 c83VarD2;
        ljd ljdVar;
        c83 c83VarD3;
        c83 c83VarD4;
        woi woiVar;
        rg5 my0Var;
        Long l;
        byte b = this.w;
        woi woiVar2 = woi.a;
        jc3 jc3Var = jc3.q;
        ixb ixbVar = this.A;
        byte b2 = 2;
        switch (b) {
            case 0:
                ok2 ok2Var = ixbVar.i;
                sg5 sg5Var = this.y;
                Object obj2 = this.z;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    my0 my0Var2 = new my0(bv3.p(jn4.D(ok2Var.a, new String[]{"collected_items", "movies"}, new mk2(ok2Var, null, (byte) 2)), jn4.D(ok2Var.a, new String[]{"collected_items", "shows"}, new xc(2, null, (byte) 10)), jn4.D(ok2Var.a, new String[]{"collected_items"}, new mk2(ok2Var, null, (byte) 1)), new aya(4, null, (byte) 1)), ixbVar, (byte) 16);
                    this.y = null;
                    this.z = null;
                    this.x = true;
                    if (ual.y(sg5Var, my0Var2, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar2;
            case 1:
                sg5 sg5Var2 = this.y;
                Object obj3 = this.z;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    f42 f42VarB = di5.b(ixbVar.d.c, new swb(null, ixbVar, b2));
                    this.y = null;
                    this.z = null;
                    this.x = true;
                    if (ual.y(sg5Var2, f42VarB, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar2;
            case 2:
                wu4 wu4Var = ixbVar.h;
                sg5 sg5Var3 = this.y;
                Object obj4 = this.z;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                    rg5 rg5VarA0 = leg.a0(new p28(jn4.D(ixbVar.f.a, new String[]{"movies", "shows", "hidden_items"}, new a7(zBooleanValue ? 1 : 0, null, (byte) 22)), (byte) 7));
                    if (zBooleanValue) {
                        c83VarD = jn4.D(wu4Var.a, new String[]{"episodes", "hidden_items", "shows"}, new mu4(2, null, (byte) 2));
                        c83VarD2 = jn4.D(wu4Var.a, new String[]{"episodes", "shows", "hidden_items"}, new mu4(2, null, (byte) 4));
                        r10 = 1;
                    } else {
                        r10 = 1;
                        c83VarD = jn4.D(wu4Var.a, new String[]{"episodes", "shows"}, new mu4(2, null, (byte) 1));
                        c83VarD2 = jn4.D(wu4Var.a, new String[]{"episodes", "shows"}, new mu4(2, null, (byte) 3));
                    }
                    ph5 ph5VarP = bv3.p(rg5VarA0, c83VarD, c83VarD2, new m6(4, null, r10));
                    this.y = null;
                    this.z = null;
                    this.x = r10;
                    if (ual.y(sg5Var3, ph5VarP, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar2;
            case 3:
                sg5 sg5Var4 = this.y;
                Object obj5 = this.z;
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    f42 f42VarB2 = di5.b(ixbVar.d.c, new swb(null, ixbVar, (byte) 4));
                    this.y = null;
                    this.z = null;
                    this.x = true;
                    if (ual.y(sg5Var4, f42VarB2, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar2;
            case 4:
                sg5 sg5Var5 = this.y;
                Object obj6 = this.z;
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    if (((Boolean) obj6).booleanValue()) {
                        ljdVar = null;
                        c83VarD3 = jn4.D(ixbVar.g.a, new String[]{"shows", "hidden_items", "episodes"}, new pse(2, null, (byte) 15));
                        mv9 mv9Var = ixbVar.f;
                        c83VarD4 = jn4.D(mv9Var.a, new String[]{"movies", "hidden_items"}, new wu9(mv9Var, null, (byte) 5));
                    } else {
                        ljdVar = null;
                        c83VarD3 = jn4.D(ixbVar.g.a, new String[]{"shows", "episodes"}, new pse(2, null, (byte) 14));
                        mv9 mv9Var2 = ixbVar.f;
                        c83VarD4 = jn4.D(mv9Var2.a, new String[]{"movies"}, new wu9(mv9Var2, null, (byte) 4));
                    }
                    xwb xwbVar = new xwb(ixbVar, ljdVar);
                    this.y = ljdVar;
                    this.z = ljdVar;
                    this.x = true;
                    s06.L(sg5Var5);
                    Object objM = d26.m(this, sg5Var5, z63.u, new ci5(xwbVar, ljdVar, (byte) 4), new rg5[]{c83VarD3, c83VarD4});
                    if (objM != jc3Var) {
                        objM = woiVar2;
                    }
                    if (objM != jc3Var) {
                        objM = woiVar2;
                    }
                    if (objM == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar2;
            default:
                qb9 qb9Var = ixbVar.j;
                sg5 sg5Var6 = this.y;
                Object obj7 = this.z;
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    List<rti> list = (List) obj7;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj8 : list) {
                        if (e77.i(((rti) obj8).l, "movie")) {
                            arrayList.add(obj8);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj9 = arrayList.get(i);
                        i++;
                        arrayList2.add(String.valueOf(((rti) obj9).m));
                        woiVar2 = woiVar2;
                    }
                    woiVar = woiVar2;
                    List listY1 = ql2.y1(ql2.C1(arrayList2));
                    ArrayList arrayList3 = new ArrayList();
                    for (rti rtiVar : list) {
                        String str = rtiVar.l;
                        int iHashCode = str.hashCode();
                        if (iHashCode != -1544438277) {
                            if (iHashCode != -906335517) {
                                if (iHashCode == 3529469 && str.equals("show")) {
                                    l = new Long(rtiVar.m);
                                }
                            } else if (str.equals("season")) {
                                l = rtiVar.q;
                            }
                            l = null;
                        } else if (str.equals("episode")) {
                            l = rtiVar.q;
                        } else {
                            l = null;
                        }
                        if (l != null) {
                            arrayList3.add(l);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                    int size2 = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj10 = arrayList3.get(i2);
                        i2++;
                        arrayList4.add(String.valueOf(((Number) obj10).longValue()));
                    }
                    List listY2 = ql2.y1(ql2.C1(arrayList4));
                    ArrayList arrayListD0 = ql2.D0(listY1, 900);
                    ArrayList arrayList5 = new ArrayList(rl2.t0(arrayListD0, 10));
                    int size3 = arrayListD0.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj11 = arrayListD0.get(i3);
                        i3++;
                        arrayList5.add(qb9Var.e((List) obj11, wh9.t));
                    }
                    ArrayList arrayListD1 = ql2.D0(listY2, 900);
                    ArrayList arrayList6 = new ArrayList(rl2.t0(arrayListD1, 10));
                    int size4 = arrayListD1.size();
                    int i4 = 0;
                    while (i4 < size4) {
                        Object obj12 = arrayListD1.get(i4);
                        i4++;
                        arrayList6.add(qb9Var.e((List) obj12, wh9.u));
                    }
                    ArrayList arrayListF1 = ql2.f1(arrayList5, arrayList6);
                    if (arrayListF1.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList(rl2.t0(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList7.add(nsh.t((rti) it.next()));
                        }
                        my0Var = new ba0(arrayList7, (byte) 7);
                    } else {
                        my0Var = new my0((rg5[]) ql2.y1(arrayListF1).toArray(new rg5[0]), list, (byte) 17);
                    }
                    this.y = null;
                    this.z = null;
                    this.x = true;
                    if (ual.y(sg5Var6, my0Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    woiVar = woiVar2;
                }
                return woiVar;
        }
    }
}
