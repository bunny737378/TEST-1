package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class hwc extends ojg implements vt5 {
    public final /* synthetic */ lxc A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hwc(ja3 ja3Var, lxc lxcVar, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = lxcVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        lxc lxcVar = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                hwc hwcVar = new hwc(ja3Var, lxcVar, (byte) 0);
                hwcVar.y = sg5Var;
                hwcVar.z = obj2;
                return hwcVar.x(woiVar);
            case 1:
                hwc hwcVar2 = new hwc(ja3Var, lxcVar, (byte) 1);
                hwcVar2.y = sg5Var;
                hwcVar2.z = obj2;
                return hwcVar2.x(woiVar);
            case 2:
                hwc hwcVar3 = new hwc(ja3Var, lxcVar, (byte) 2);
                hwcVar3.y = sg5Var;
                hwcVar3.z = obj2;
                return hwcVar3.x(woiVar);
            case 3:
                hwc hwcVar4 = new hwc(ja3Var, lxcVar, (byte) 3);
                hwcVar4.y = sg5Var;
                hwcVar4.z = obj2;
                return hwcVar4.x(woiVar);
            case 4:
                hwc hwcVar5 = new hwc(ja3Var, lxcVar, (byte) 4);
                hwcVar5.y = sg5Var;
                hwcVar5.z = obj2;
                return hwcVar5.x(woiVar);
            case 5:
                hwc hwcVar6 = new hwc(ja3Var, lxcVar, (byte) 5);
                hwcVar6.y = sg5Var;
                hwcVar6.z = obj2;
                return hwcVar6.x(woiVar);
            case 6:
                hwc hwcVar7 = new hwc(ja3Var, lxcVar, (byte) 6);
                hwcVar7.y = sg5Var;
                hwcVar7.z = obj2;
                return hwcVar7.x(woiVar);
            case 7:
                hwc hwcVar8 = new hwc(ja3Var, lxcVar, (byte) 7);
                hwcVar8.y = sg5Var;
                hwcVar8.z = obj2;
                return hwcVar8.x(woiVar);
            case 8:
                hwc hwcVar9 = new hwc(ja3Var, lxcVar, (byte) 8);
                hwcVar9.y = sg5Var;
                hwcVar9.z = obj2;
                return hwcVar9.x(woiVar);
            case 9:
                hwc hwcVar10 = new hwc(ja3Var, lxcVar, (byte) 9);
                hwcVar10.y = sg5Var;
                hwcVar10.z = obj2;
                return hwcVar10.x(woiVar);
            case 10:
                hwc hwcVar11 = new hwc(ja3Var, lxcVar, (byte) 10);
                hwcVar11.y = sg5Var;
                hwcVar11.z = obj2;
                return hwcVar11.x(woiVar);
            default:
                hwc hwcVar12 = new hwc(ja3Var, lxcVar, (byte) 11);
                hwcVar12.y = sg5Var;
                hwcVar12.z = obj2;
                return hwcVar12.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        rg5 uwcVar;
        byte b = this.w;
        byte b2 = 29;
        mp4 mp4Var = mp4.q;
        byte b3 = 10;
        byte b4 = 0;
        int i = 2;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        lxc lxcVar = this.A;
        byte b5 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                mv9 mv9Var = lxcVar.e;
                sg5 sg5Var = this.y;
                Object obj2 = this.z;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                c83 c83VarD = jn4.D(mv9Var.a, new String[]{"movies"}, new p90(i, ja3Var, (byte) 21));
                c83 c83VarD2 = jn4.D(mv9Var.a, new String[]{"movies"}, new p90(i, ja3Var, (byte) 20));
                byte b6 = 3;
                wj1 wj1Var = new wj1(b6, ja3Var, b6);
                this.y = null;
                this.z = null;
                this.x = true;
                s06.L(sg5Var);
                Object objM = d26.m(this, sg5Var, z63.u, new ci5((Object) wj1Var, ja3Var, (byte) 4), new rg5[]{c83VarD, c83VarD2});
                if (objM != jc3Var) {
                    objM = woiVar;
                }
                if (objM != jc3Var) {
                    objM = woiVar;
                }
                return objM == jc3Var ? jc3Var : woiVar;
            case 1:
                ate ateVar = lxcVar.f;
                sg5 sg5Var2 = this.y;
                Object obj3 = this.z;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                byte b7 = 4;
                c83 c83VarD3 = jn4.D(ateVar.a, new String[]{"shows"}, new tse(i, ja3Var, b7));
                byte b8 = 3;
                c83 c83VarD4 = jn4.D(ateVar.a, new String[]{"shows"}, new tse(i, ja3Var, b8));
                wj1 wj1Var2 = new wj1(b8, ja3Var, b7);
                this.y = null;
                this.z = null;
                this.x = true;
                s06.L(sg5Var2);
                Object objM2 = d26.m(this, sg5Var2, z63.u, new ci5(wj1Var2, ja3Var, b7), new rg5[]{c83VarD3, c83VarD4});
                if (objM2 != jc3Var) {
                    objM2 = woiVar;
                }
                if (objM2 != jc3Var) {
                    objM2 = woiVar;
                }
                return objM2 == jc3Var ? jc3Var : woiVar;
            case 2:
                sg5 sg5Var3 = this.y;
                Object obj4 = this.z;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                mv9 mv9Var2 = lxcVar.e;
                rg5 rg5VarA0 = leg.a0(new c83(jn4.D(mv9Var2.a, new String[]{"movies"}, new wu9(mv9Var2, ja3Var, (byte) 3)), jn4.D(lxcVar.f.a, new String[]{"shows"}, new pse(i, ja3Var, (byte) 12)), new qwc(lxcVar, null), (byte) 1));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var3, rg5VarA0, this) == jc3Var ? jc3Var : woiVar;
            case 3:
                sg5 sg5Var4 = this.y;
                Object obj5 = this.z;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                f42 f42VarB = di5.b(jn4.D(lxcVar.h.a, new String[]{"episodes"}, new xc(i, ja3Var, b2)), new hwc(ja3Var, lxcVar, (byte) 4));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var4, f42VarB, this) == jc3Var ? jc3Var : woiVar;
            case 4:
                sg5 sg5Var5 = this.y;
                Object obj6 = this.z;
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                List list = (List) obj6;
                if (list.isEmpty()) {
                    uwcVar = new ba0(mp4Var, (byte) 7);
                } else {
                    ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((zv4) it.next()).a);
                    }
                    uwcVar = new uwc(lxcVar.i.e(ql2.y1(ql2.C1(arrayList)), wh9.u), list, (byte) 0);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var5, uwcVar, this) == jc3Var ? jc3Var : woiVar;
            case 5:
                sg5 sg5Var6 = this.y;
                Object obj7 = this.z;
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                mv9 mv9Var3 = lxcVar.e;
                f42 f42VarB2 = di5.b(jn4.D(mv9Var3.a, new String[]{"movies"}, new wu9(mv9Var3, ja3Var, b5)), new hwc(ja3Var, lxcVar, (byte) 6));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var6, f42VarB2, this) == jc3Var ? jc3Var : woiVar;
            case 6:
                sg5 sg5Var7 = this.y;
                Object obj8 = this.z;
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                List list2 = (List) obj8;
                ArrayList arrayList2 = new ArrayList(rl2.t0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((n0a) it2.next()).b);
                }
                rg5 ba0Var = arrayList2.isEmpty() ? new ba0(mp4Var, (byte) 7) : new uwc(lxcVar.i.e(arrayList2, wh9.t), list2, (byte) 1);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var7, ba0Var, this) == jc3Var ? jc3Var : woiVar;
            case 7:
                sg5 sg5Var8 = this.y;
                Object obj9 = this.z;
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                f42 f42VarB3 = di5.b(jn4.D(lxcVar.g.a, new String[]{"seasons"}, new fv9(i, ja3Var, (byte) 21)), new hwc(ja3Var, lxcVar, (byte) 8));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var8, f42VarB3, this) == jc3Var ? jc3Var : woiVar;
            case 8:
                sg5 sg5Var9 = this.y;
                Object obj10 = this.z;
                boolean z9 = this.x;
                if (z9) {
                    if (z9) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                List list3 = (List) obj10;
                ArrayList arrayList3 = new ArrayList(rl2.t0(list3, 10));
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((xzd) it3.next()).b);
                }
                List listY1 = ql2.y1(ql2.C1(arrayList3));
                rg5 ba0Var2 = listY1.isEmpty() ? new ba0(mp4Var, (byte) 7) : new uwc(lxcVar.i.e(listY1, wh9.u), list3, (byte) 2);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var9, ba0Var2, this) == jc3Var ? jc3Var : woiVar;
            case 9:
                sg5 sg5Var10 = this.y;
                Object obj11 = this.z;
                boolean z10 = this.x;
                if (z10) {
                    if (z10) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                f42 f42VarB4 = di5.b(jn4.D(lxcVar.f.a, new String[]{"shows"}, new pse(ja3Var, (byte) 6)), new hwc(ja3Var, lxcVar, b3));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var10, f42VarB4, this) == jc3Var ? jc3Var : woiVar;
            case 10:
                sg5 sg5Var11 = this.y;
                Object obj12 = this.z;
                boolean z11 = this.x;
                if (z11) {
                    if (z11) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                List list4 = (List) obj12;
                ArrayList arrayList4 = new ArrayList(rl2.t0(list4, 10));
                Iterator it4 = list4.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(((cze) it4.next()).b);
                }
                rg5 ba0Var3 = arrayList4.isEmpty() ? new ba0(mp4Var, (byte) 7) : new uwc(lxcVar.i.e(arrayList4, wh9.u), list4, (byte) 3);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var11, ba0Var3, this) == jc3Var ? jc3Var : woiVar;
            default:
                sg5 sg5Var12 = this.y;
                Object obj13 = this.z;
                boolean z12 = this.x;
                if (z12) {
                    if (z12) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ph5 ph5VarO = bv3.o(jn4.D(lxcVar.e.a, new String[]{"movies"}, new va8(i, ja3Var, b2)), jn4.D(lxcVar.f.a, new String[]{"shows"}, new pse(i, ja3Var, (byte) 13)), jn4.D(lxcVar.g.a, new String[]{"seasons"}, new fv9(i, ja3Var, (byte) 22)), jn4.D(lxcVar.h.a, new String[]{"episodes"}, new mu4(i, ja3Var, b4)), new bxc(5, ja3Var, b4));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var12, ph5VarO, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
