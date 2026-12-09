package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class bc9 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Map y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bc9(Map map, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = map;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = (List) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((bc9) v(ja3Var, list)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                bc9 bc9Var = new bc9(this.y, ja3Var, (byte) 0);
                bc9Var.x = obj;
                return bc9Var;
            default:
                bc9 bc9Var2 = new bc9(this.y, ja3Var, (byte) 1);
                bc9Var2.x = obj;
                return bc9Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        Map map = this.y;
        List<String> list = (List) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                for (String str : list) {
                    arrayList.add(new oy6((Integer) map.get(str), str));
                }
                return arrayList;
            default:
                d26.N(obj);
                ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
                for (String str2 : list) {
                    arrayList2.add(new oy6((Integer) map.get(str2), str2));
                }
                return arrayList2;
        }
    }
}
