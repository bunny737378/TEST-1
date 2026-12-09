package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class y73 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ List x;
    public /* synthetic */ Set y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y73(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 3;
        List list = (List) obj;
        Set set = (Set) obj2;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                y73 y73Var = new y73(i, ja3Var, (byte) 0);
                y73Var.x = list;
                y73Var.y = set;
                return y73Var.x(woiVar);
            case 1:
                y73 y73Var2 = new y73(i, ja3Var, (byte) 1);
                y73Var2.x = list;
                y73Var2.y = set;
                return y73Var2.x(woiVar);
            default:
                y73 y73Var3 = new y73(i, ja3Var, (byte) 2);
                y73Var3.x = list;
                y73Var3.y = set;
                return y73Var3.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                List list = this.x;
                Set set = this.y;
                ArrayList arrayListV = tb2.v(obj);
                for (Object obj2 : list) {
                    if (set.contains((x73) obj2)) {
                        arrayListV.add(obj2);
                    }
                }
                return !arrayListV.isEmpty() ? arrayListV : list;
            case 1:
                List list2 = this.x;
                Set set2 = this.y;
                ArrayList arrayListV2 = tb2.v(obj);
                for (Object obj3 : list2) {
                    if (!set2.contains((uc) obj3)) {
                        arrayListV2.add(obj3);
                    }
                }
                return arrayListV2;
            default:
                List list3 = this.x;
                Set set3 = this.y;
                d26.N(obj);
                return new ouc(ayc.h0(list3), ayc.m0(set3));
        }
    }
}
