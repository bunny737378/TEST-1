package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hzd extends ojg implements vt5 {
    public final /* synthetic */ wzd A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hzd(byte b, ja3 ja3Var, wzd wzdVar) {
        super(3, ja3Var);
        this.w = b;
        this.A = wzdVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        wzd wzdVar = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                hzd hzdVar = new hzd((byte) 0, ja3Var, wzdVar);
                hzdVar.y = sg5Var;
                hzdVar.z = obj2;
                return hzdVar.x(woiVar);
            case 1:
                hzd hzdVar2 = new hzd((byte) 1, ja3Var, wzdVar);
                hzdVar2.y = sg5Var;
                hzdVar2.z = obj2;
                return hzdVar2.x(woiVar);
            case 2:
                hzd hzdVar3 = new hzd((byte) 2, ja3Var, wzdVar);
                hzdVar3.y = sg5Var;
                hzdVar3.z = obj2;
                return hzdVar3.x(woiVar);
            case 3:
                hzd hzdVar4 = new hzd((byte) 3, ja3Var, wzdVar);
                hzdVar4.y = sg5Var;
                hzdVar4.z = obj2;
                return hzdVar4.x(woiVar);
            case 4:
                hzd hzdVar5 = new hzd((byte) 4, ja3Var, wzdVar);
                hzdVar5.y = sg5Var;
                hzdVar5.z = obj2;
                return hzdVar5.x(woiVar);
            case 5:
                hzd hzdVar6 = new hzd((byte) 5, ja3Var, wzdVar);
                hzdVar6.y = sg5Var;
                hzdVar6.z = obj2;
                return hzdVar6.x(woiVar);
            default:
                hzd hzdVar7 = new hzd((byte) 6, ja3Var, wzdVar);
                hzdVar7.y = sg5Var;
                hzdVar7.z = obj2;
                return hzdVar7.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        rg5 ba0Var;
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        wzd wzdVar = this.A;
        switch (b) {
            case 0:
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
                f42 f42VarU = wzdVar.m.u(((Number) obj2).intValue(), wzdVar.v);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, f42VarU, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                w6j w6jVar = wzdVar.k;
                String str = wzdVar.v;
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
                int iIntValue = ((Number) obj3).intValue();
                ph5 ph5VarO = bv3.o(wzdVar.j.u(iIntValue, str), w6jVar.v(iIntValue, str), w6jVar.w(iIntValue, str), w6jVar.x(iIntValue, str), new bxc(5, null, (byte) 2));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, ph5VarO, this) == jc3Var ? jc3Var : woiVar;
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
                String str2 = (String) obj4;
                if (str2 == null || xcg.X0(str2)) {
                    ba0Var = new ba0(Boolean.FALSE, (byte) 7);
                } else {
                    k65 k65Var = wzdVar.n;
                    k65Var.getClass();
                    ba0Var = ((m45) k65Var.a.t).h(wh9.v, str2);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var3, ba0Var, this) == jc3Var ? jc3Var : woiVar;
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
                int iIntValue2 = ((Number) obj5).intValue();
                vd6 vd6Var = wzdVar.l;
                String str3 = wzdVar.v;
                vd6Var.getClass();
                str3.getClass();
                c83 c83VarN = vd6Var.b.n(de6.u, wh9.v, str3, iIntValue2);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var4, c83VarN, this) == jc3Var ? jc3Var : woiVar;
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
                String str4 = (String) obj6;
                rg5 ba0Var2 = (str4 == null || xcg.X0(str4)) ? new ba0(Boolean.FALSE, (byte) 7) : wzdVar.o.i(wh9.v, str4);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var5, ba0Var2, this) == jc3Var ? jc3Var : woiVar;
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
                int iIntValue3 = ((Number) obj7).intValue();
                kfa kfaVar = wzdVar.m;
                String str5 = wzdVar.v;
                kfaVar.getClass();
                str5.getClass();
                aea aeaVar = kfaVar.b;
                vh9 vh9Var = wh9.Companion;
                aeaVar.getClass();
                c83 c83VarD = jn4.D(aeaVar.a, new String[]{"notes"}, new xda(aeaVar, str5, iIntValue3, null, (byte) 2));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var6, c83VarD, this) == jc3Var ? jc3Var : woiVar;
            default:
                w6j w6jVar2 = wzdVar.k;
                String str6 = wzdVar.v;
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
                int iIntValue4 = ((Number) obj8).intValue();
                lxc lxcVar = wzdVar.j;
                lxcVar.getClass();
                str6.getClass();
                ja3 ja3Var = null;
                f42 f42VarB = di5.b(new ba0(lxcVar.a, (byte) 7), new iwc((byte) 1, iIntValue4, ja3Var, lxcVar, str6));
                ff9 ff9Var = wzdVar.i;
                ff9Var.getClass();
                str6.getClass();
                f42 f42VarB2 = di5.b(new ba0(ff9Var.a, (byte) 7), new re9(ja3Var, ff9Var, str6, iIntValue4, (byte) 0));
                w6jVar2.getClass();
                str6.getClass();
                rg5 rg5VarA0 = leg.a0(di5.b(v8h.a(), new c5j((byte) 3, iIntValue4, ja3Var, w6jVar2, str6)));
                c83 c83VarY = w6jVar2.y(iIntValue4, str6);
                wu4 wu4Var = wzdVar.d;
                wu4Var.getClass();
                str6.getClass();
                ph5 ph5VarN = bv3.n(f42VarB, f42VarB2, rg5VarA0, c83VarY, leg.a0(jn4.D(wu4Var.a, new String[]{"episodes"}, new c7(str6, iIntValue4, (ja3) null, (byte) 19))), new ozd(null));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var7, ph5VarN, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
