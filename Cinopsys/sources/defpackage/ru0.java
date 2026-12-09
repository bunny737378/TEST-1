package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ru0 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ qt5 u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ ru0(d28 d28Var, a6a a6aVar, ut5 ut5Var, ut5 ut5Var2, gt5 gt5Var, e4a e4aVar, vt5 vt5Var) {
        this.q = (byte) 2;
        this.v = d28Var;
        this.w = a6aVar;
        this.x = ut5Var;
        this.y = ut5Var2;
        this.u = gt5Var;
        this.t = e4aVar;
        this.z = vt5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        byte b2 = 3;
        Object obj2 = this.z;
        qt5 qt5Var = this.u;
        Object obj3 = this.t;
        Object obj4 = this.y;
        Object obj5 = this.x;
        Object obj6 = this.w;
        Object obj7 = this.v;
        switch (b) {
            case 0:
                omb ombVar = (omb) obj7;
                List list = (List) obj3;
                gt5 gt5Var = (gt5) qt5Var;
                Integer num = (Integer) obj2;
                xlb xlbVarR = h8e.R((int) (((vjg) ombVar).Q >> 32), (int) (((vjg) ombVar).Q & 4294967295L), (kwi) obj6, (c5h) obj5, (t5h) obj4);
                int iIntBitsToFloat = (int) ((Float.intBitsToFloat((int) (((rma) obj).a >> 32)) - xlbVarR.a) / (xlbVarR.c / list.size()));
                gt5Var.j((iIntBitsToFloat < 0 || iIntBitsToFloat >= list.size() || (num != null && iIntBitsToFloat == num.intValue())) ? null : Integer.valueOf(iIntBitsToFloat));
                break;
            case 1:
                List list2 = (List) obj3;
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7Var.u0(list2.size(), new gl5(new sp5((byte) 4), list2, b2), new h6(list2, (byte) 18), new cz2(802480018, true, new j93(list2, (gt5) qt5Var, (a6a) obj7, (gt5) obj6, (wt5) obj5, (gt5) obj4, (gt5) obj2, (byte) 2)));
                break;
            case 2:
                d28 d28Var = (d28) obj7;
                a6a a6aVar = (a6a) obj6;
                ut5 ut5Var = (ut5) obj5;
                ut5 ut5Var2 = (ut5) obj4;
                gt5 gt5Var2 = (gt5) qt5Var;
                vt5 vt5Var = (vt5) obj2;
                pz7 pz7Var = (pz7) obj;
                pz7Var.getClass();
                Integer num2 = pz7Var.s;
                String str = pz7Var.u;
                String str2 = pz7Var.a;
                if (!((d18) ((e4a) obj3).getValue()).J) {
                    int iOrdinal = pz7Var.b.ordinal();
                    if (iOrdinal == 0) {
                        rh9.a(a6aVar, pz7Var.a, wh9.t, pz7Var.d, false, pz7Var.e, pz7Var.f, pz7Var.g, pz7Var.h, pz7Var.i, null, null, pz7Var.j, null, null, null, pz7Var.p, pz7Var.o, pz7Var.r, false, 292360);
                        ut5Var.p(str2, null);
                    } else if (iOrdinal == 1) {
                        rh9.a(a6aVar, pz7Var.a, wh9.u, pz7Var.d, false, pz7Var.e, pz7Var.f, pz7Var.g, pz7Var.h, pz7Var.i, null, null, pz7Var.j, null, null, null, pz7Var.p, pz7Var.o, pz7Var.r, false, 292360);
                        ut5Var2.p(str2, null);
                    } else if (iOrdinal == 2) {
                        if (str != null) {
                            vt5Var.g(str, Integer.valueOf(num2 != null ? num2.intValue() : 0), pz7Var.v);
                        }
                    } else if (iOrdinal == 3) {
                        if (str != null) {
                            int iIntValue = num2 != null ? num2.intValue() : 0;
                            Integer num3 = pz7Var.t;
                            int iIntValue2 = num3 != null ? num3.intValue() : 0;
                            Integer num4 = pz7Var.v;
                            String str3 = pz7Var.w;
                            if (str3 == null) {
                                str3 = pz7Var.d;
                            }
                            d28Var.q(new by7(iIntValue, iIntValue2, num4, str, str3, pz7Var.f));
                        }
                    } else if (iOrdinal == 6 && gt5Var2 != null) {
                        gt5Var2.j(str2);
                    }
                } else {
                    d28Var.q(new az7(pz7Var));
                }
                break;
            case 3:
                hc3 hc3Var = (hc3) obj7;
                e4a e4aVar = (e4a) obj6;
                igb igbVar = (igb) obj5;
                Context context = (Context) obj4;
                a6a a6aVar2 = (a6a) obj3;
                ut5 ut5Var3 = (ut5) qt5Var;
                ut5 ut5Var4 = (ut5) obj2;
                gc5 gc5Var = (gc5) obj;
                gc5Var.getClass();
                if (!((Boolean) e4aVar.getValue()).booleanValue()) {
                    e4aVar.setValue(Boolean.TRUE);
                    i53.A(hc3Var, null, null, new i18(igbVar, gc5Var, context, a6aVar2, ut5Var3, ut5Var4, e4aVar, (ja3) null), 3);
                }
                break;
            case 4:
                hc3 hc3Var2 = (hc3) obj7;
                e4a e4aVar2 = (e4a) obj6;
                igb igbVar2 = (igb) obj5;
                ut5 ut5Var5 = (ut5) obj4;
                ut5 ut5Var6 = (ut5) obj3;
                gt5 gt5Var3 = (gt5) qt5Var;
                Context context2 = (Context) obj2;
                String str4 = (String) obj;
                str4.getClass();
                if (!((Boolean) e4aVar2.getValue()).booleanValue()) {
                    e4aVar2.setValue(Boolean.TRUE);
                    i53.A(hc3Var2, null, null, new i18(igbVar2, str4, ut5Var5, ut5Var6, gt5Var3, context2, e4aVar2, (ja3) null), 3);
                }
                break;
            default:
                k1d k1dVar = (k1d) obj3;
                gt5 gt5Var4 = (gt5) qt5Var;
                jmb jmbVar = (jmb) obj;
                float fFloatValue = ((Number) ((h97) obj7).j(Float.valueOf(zsk.t(Float.intBitsToFloat((int) (jmbVar.c >> 32)), 0.0f, (int) (((ujg) obj6).w.Q >> 32))))).floatValue();
                i53.A((hc3) obj5, null, null, new wy0((yz) obj2, fFloatValue, ja3Var, b2), 3);
                double dDoubleValue = ((Number) ((h97) obj4).j(Float.valueOf(fFloatValue))).doubleValue();
                if (dDoubleValue != k1dVar.q) {
                    k1dVar.q = dDoubleValue;
                    gt5Var4.j(Double.valueOf(dDoubleValue));
                }
                jmbVar.a();
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ru0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, qt5 qt5Var, Object obj6, byte b) {
        this.q = b;
        this.v = obj;
        this.w = obj2;
        this.x = obj3;
        this.y = obj4;
        this.t = obj5;
        this.u = qt5Var;
        this.z = obj6;
    }

    public /* synthetic */ ru0(List list, gt5 gt5Var, a6a a6aVar, gt5 gt5Var2, wt5 wt5Var, gt5 gt5Var3, gt5 gt5Var4) {
        this.q = (byte) 1;
        this.t = list;
        this.u = gt5Var;
        this.v = a6aVar;
        this.w = gt5Var2;
        this.x = wt5Var;
        this.y = gt5Var3;
        this.z = gt5Var4;
    }
}
