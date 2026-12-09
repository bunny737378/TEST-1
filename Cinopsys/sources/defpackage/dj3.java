package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class dj3 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ fj3 t;

    public /* synthetic */ dj3(fj3 fj3Var, byte b) {
        this.q = b;
        this.t = fj3Var;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        Object value;
        Object value2;
        yj3 yj3Var;
        boolean zB;
        boolean zB2;
        boolean zB3;
        boolean zB4;
        boolean zB5;
        boolean zB6;
        wv0 wv0Var;
        Object value3;
        byte b = this.q;
        woi woiVar = woi.a;
        fj3 fj3Var = this.t;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                n5g n5gVar = fj3Var.i;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, false, null, null, null, null, zBooleanValue, false, false, false, false, false, false, false, null, null, null, 33538047)));
                return woiVar;
            case 1:
                wv0 wv0Var2 = (wv0) obj;
                gw0 gw0Var = fj3Var.e;
                n5g n5gVar2 = fj3Var.i;
                do {
                    value2 = n5gVar2.getValue();
                    yj3Var = (yj3) value2;
                    Set set = gw0.b;
                    zB = gw0Var.b(wv0Var2, ty1.P, null);
                    zB2 = gw0Var.b(wv0Var2, ty1.Q, null);
                    zB3 = gw0Var.b(wv0Var2, ty1.R, null);
                    zB4 = gw0Var.b(wv0Var2, ty1.S, null);
                    zB5 = gw0Var.b(wv0Var2, ty1.E, null);
                    zB6 = gw0Var.b(wv0Var2, ty1.G, null);
                    wv0Var = wv0.v;
                } while (!n5gVar2.i(value2, yj3.a(yj3Var, false, null, null, null, null, false, false, false, false, null, null, null, null, false, zB, zB2, zB3, zB4, zB5, zB6, wv0Var2 == wv0Var, null, wv0Var2 == wv0Var ? m58.w : m58.t, null, 21004287)));
                return woiVar;
            case 2:
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (List) obj) {
                    if (!((za8) obj2).p) {
                        arrayList.add(obj2);
                    }
                }
                fj3Var.k = ql2.n1(arrayList, v76.y(new xd2((byte) 14), new xd2((byte) 15), new xd2((byte) 16)));
                Object objJ = fj3Var.j(ja3Var);
                return objJ == jc3.q ? objJ : woiVar;
            default:
                String str = (String) obj;
                n5g n5gVar3 = fj3Var.i;
                do {
                    value3 = n5gVar3.getValue();
                } while (!n5gVar3.i(value3, yj3.a((yj3) value3, false, null, null, null, null, false, false, false, false, null, null, str, null, false, false, false, false, false, false, false, false, null, null, null, 33550335)));
                return woiVar;
        }
    }
}
