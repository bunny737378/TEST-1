package defpackage;

import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class es3 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ es3(uw4 uw4Var, String str, boolean z, Integer num, String str2, List list) {
        this.q = (byte) 3;
        this.u = uw4Var;
        this.v = str;
        this.t = z;
        this.w = num;
        this.x = str2;
        this.y = list;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        boolean z = this.t;
        woi woiVar = woi.a;
        Object obj = this.y;
        Object obj2 = this.x;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.u;
        switch (b) {
            case 0:
                return new vs3((Long) obj5, (Long) obj4, (u47) obj3, this.t ? 1 : 0, (er3) obj2, (Locale) obj);
            case 1:
                vt5 vt5Var = (vt5) obj5;
                et5 et5Var = (et5) obj4;
                e4a e4aVar = (e4a) obj3;
                e4a e4aVar2 = (e4a) obj2;
                e4a e4aVar3 = (e4a) obj;
                if (z) {
                    vt5Var.g(xcg.y1((String) e4aVar.getValue()).toString(), xcg.y1((String) e4aVar2.getValue()).toString(), xcg.y1((String) e4aVar3.getValue()).toString());
                }
                et5Var.b();
                return woiVar;
            case 2:
                ut5 ut5Var = (ut5) obj5;
                i4 i4Var = (i4) obj4;
                gt5 gt5Var = (gt5) obj3;
                e4a e4aVar4 = (e4a) obj2;
                e4a e4aVar5 = (e4a) obj;
                if (z) {
                    ut5Var.p((wv0) e4aVar4.getValue(), i4Var);
                } else {
                    gt5Var.j(i4Var);
                    e4aVar5.setValue(Boolean.FALSE);
                }
                return woiVar;
            default:
                uw4 uw4Var = (uw4) obj5;
                String str = (String) obj4;
                Integer num = (Integer) obj3;
                String str2 = (String) obj2;
                List list = (List) obj;
                n5g n5gVar = uw4Var.g;
                str.getClass();
                list.getClass();
                if (!e77.i(uw4Var.i, str)) {
                    p4g p4gVar = uw4Var.j;
                    if (p4gVar != null) {
                        p4gVar.l(null);
                    }
                    uw4Var.j = null;
                    uw4Var.i = str;
                    n5gVar.n(null, new rw4());
                }
                if (((rw4) n5gVar.getValue()).a == null && !((rw4) n5gVar.getValue()).b) {
                    uw4Var.j = i53.A(e9e.r(uw4Var), null, null, new sw4(uw4Var, this.t, num, str2, str, list, (ja3) null), 3);
                }
                return woiVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ es3(Long l, Long l2, u47 u47Var, int i, er3 er3Var, Locale locale) {
        this.q = (byte) 0;
        this.u = l;
        this.v = l2;
        this.w = u47Var;
        this.t = i;
        this.x = er3Var;
        this.y = locale;
    }

    public /* synthetic */ es3(boolean z, qt5 qt5Var, Object obj, Object obj2, e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.t = z;
        this.u = qt5Var;
        this.v = obj;
        this.w = obj2;
        this.x = e4aVar;
        this.y = e4aVar2;
    }
}
