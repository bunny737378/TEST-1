package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wt0 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;

    public /* synthetic */ wt0(List list, byte b) {
        this.q = b;
        this.t = list;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String strName;
        byte b = this.q;
        List list = this.t;
        switch (b) {
            case 0:
                return Integer.valueOf(((bu0) list.get(((Integer) obj).intValue())).a);
            case 1:
                ((kd4) obj).getClass();
                return new za1(list);
            case 2:
                return h38.a((h38) obj, false, false, false, ayc.h0(list), 1);
            case 3:
                return list.get(((Integer) obj).intValue());
            case 4:
                Integer num = (Integer) obj;
                v58 v58Var = (v58) ql2.N0(num.intValue(), list);
                return (v58Var == null || (strName = v58Var.name()) == null) ? num : strName;
            case 5:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7Var.u0(list.size(), new dbc(new ysc((byte) 17), list, (byte) 14), new sac(list, (byte) 15), new cz2(802480018, true, new i6(list, (byte) 1)));
                return woi.a;
            case 6:
                return ((kcc) list.get(((Integer) obj).intValue())).name();
            case 7:
                return list.get(((Integer) obj).intValue());
            case 8:
                return list.get(((Integer) obj).intValue());
            default:
                return list.get(((Integer) obj).intValue());
        }
    }
}
