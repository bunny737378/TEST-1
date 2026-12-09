package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sb9 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ cd9 u;

    public /* synthetic */ sb9(boolean z, cd9 cd9Var, byte b) {
        this.q = b;
        this.t = z;
        this.u = cd9Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        boolean z = this.t;
        switch (b) {
            case 0:
                List list = (List) obj;
                int iIntValue = ((Integer) obj2).intValue();
                Map map = (Map) obj3;
                list.getClass();
                cd9 cd9Var = this.u;
                if (z) {
                    return cd9.f(iIntValue, cd9Var, list, map);
                }
                cd9Var.getClass();
                return new ba0(new ec9(iIntValue, 4, null, tb9.t, cd9Var, list, map), (byte) 11);
            default:
                List list2 = (List) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                Map map2 = (Map) obj3;
                list2.getClass();
                cd9 cd9Var2 = this.u;
                if (z) {
                    return cd9.e(iIntValue2, cd9Var2, list2, map2);
                }
                cd9Var2.getClass();
                return new ba0(new dc9(iIntValue2, 4, null, tb9.t, cd9Var2, list2, map2), (byte) 11);
        }
    }
}
