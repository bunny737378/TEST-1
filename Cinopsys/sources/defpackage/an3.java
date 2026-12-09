package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class an3 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;
    public final /* synthetic */ String u;

    public an3(sg5 sg5Var, String str) {
        this.q = (byte) 1;
        this.t = sg5Var;
        this.u = str;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00de  */
    /* JADX WARN: Code duplicated, block: B:69:0x0120  */
    /* JADX WARN: Code duplicated, block: B:86:0x015d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        zm3 zm3Var;
        Integer numH0;
        t18 t18Var;
        uvb uvbVar;
        pnf pnfVar;
        unf unfVar;
        wnf wnfVar;
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.u;
        sg5 sg5Var = this.t;
        jc3 jc3Var = jc3.q;
        a3d a3dVar = null;
        switch (b) {
            case 0:
                if (ja3Var instanceof zm3) {
                    zm3Var = (zm3) ja3Var;
                    int i = zm3Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        zm3Var.w = i - Integer.MIN_VALUE;
                    } else {
                        zm3Var = new zm3(this, ja3Var);
                    }
                } else {
                    zm3Var = new zm3(this, ja3Var);
                }
                Object obj2 = zm3Var.v;
                int i2 = zm3Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                String str2 = (String) tb2.j((t3a) obj, bjb.p("daily_quota_", str));
                if (str2 != null) {
                    List listM1 = xcg.m1(str2, new String[]{","}, 6);
                    if (listM1.size() == 3 && (numH0 = edg.H0((String) listM1.get(0))) != null) {
                        int iIntValue = numH0.intValue();
                        Integer numH1 = edg.H0((String) listM1.get(1));
                        if (numH1 != null) {
                            int iIntValue2 = numH1.intValue();
                            Long lJ0 = edg.J0((String) listM1.get(2));
                            if (lJ0 != null) {
                                a3dVar = new a3d(iIntValue, iIntValue2, lJ0.longValue());
                            }
                        }
                    }
                }
                zm3Var.w = 1;
                return sg5Var.m(a3dVar, zm3Var) == jc3Var ? jc3Var : woiVar;
            case 1:
                if (ja3Var instanceof t18) {
                    t18Var = (t18) ja3Var;
                    int i3 = t18Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        t18Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        t18Var = new t18(this, ja3Var);
                    }
                } else {
                    t18Var = new t18(this, ja3Var);
                }
                Object obj3 = t18Var.v;
                int i4 = t18Var.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                if (!e77.i((String) obj, str)) {
                    return woiVar;
                }
                t18Var.w = 1;
                return sg5Var.m(obj, t18Var) == jc3Var ? jc3Var : woiVar;
            case 2:
                if (ja3Var instanceof uvb) {
                    uvbVar = (uvb) ja3Var;
                    int i5 = uvbVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        uvbVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        uvbVar = new uvb(this, ja3Var);
                    }
                } else {
                    uvbVar = new uvb(this, ja3Var);
                }
                Object obj4 = uvbVar.v;
                int i6 = uvbVar.w;
                if (i6 != 0) {
                    if (i6 == 1) {
                        d26.N(obj4);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj4);
                qpb qpbVar = jwb.d;
                Object objJ = tb2.j((t3a) obj, "profile_rail_tab_".concat(str));
                uvbVar.w = 1;
                return sg5Var.m(objJ, uvbVar) == jc3Var ? jc3Var : woiVar;
            case 3:
                if (ja3Var instanceof pnf) {
                    pnfVar = (pnf) ja3Var;
                    int i7 = pnfVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        pnfVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        pnfVar = new pnf(this, ja3Var);
                    }
                } else {
                    pnfVar = new pnf(this, ja3Var);
                }
                Object obj5 = pnfVar.v;
                int i8 = pnfVar.w;
                if (i8 == 0) {
                    d26.N(obj5);
                    Object objC = ((t3a) obj).c(cof.h(str));
                    pnfVar.w = 1;
                    return sg5Var.m(objC, pnfVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj5);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (ja3Var instanceof unf) {
                    unfVar = (unf) ja3Var;
                    int i9 = unfVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        unfVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        unfVar = new unf(this, ja3Var);
                    }
                } else {
                    unfVar = new unf(this, ja3Var);
                }
                Object obj6 = unfVar.v;
                int i10 = unfVar.w;
                if (i10 == 0) {
                    d26.N(obj6);
                    Object objC2 = ((t3a) obj).c(cof.b(str));
                    unfVar.w = 1;
                    return sg5Var.m(objC2, unfVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i10 == 1) {
                    d26.N(obj6);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof wnf) {
                    wnfVar = (wnf) ja3Var;
                    int i11 = wnfVar.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        wnfVar.w = i11 - Integer.MIN_VALUE;
                    } else {
                        wnfVar = new wnf(this, ja3Var);
                    }
                } else {
                    wnfVar = new wnf(this, ja3Var);
                }
                Object obj7 = wnfVar.v;
                int i12 = wnfVar.w;
                if (i12 == 0) {
                    d26.N(obj7);
                    Object objC3 = ((t3a) obj).c(cof.c(str));
                    wnfVar.w = 1;
                    return sg5Var.m(objC3, wnfVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i12 == 1) {
                    d26.N(obj7);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public /* synthetic */ an3(sg5 sg5Var, Object obj, String str, byte b) {
        this.q = b;
        this.t = sg5Var;
        this.u = str;
    }
}
