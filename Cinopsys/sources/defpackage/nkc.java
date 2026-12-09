package defpackage;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nkc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ nkc(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
        this.y = obj6;
        this.z = obj7;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj = this.z;
        Object obj2 = this.y;
        Object obj3 = this.x;
        Object obj4 = this.w;
        Object obj5 = this.v;
        Object obj6 = this.u;
        Object obj7 = this.t;
        switch (b) {
            case 0:
                ((vkc) obj7).j((Set) obj6, (Set) obj5, ql2.f1((List) obj4, (List) obj3), (Date) obj2, (j27) obj);
                break;
            case 1:
                fj3 fj3Var = (fj3) obj7;
                Boolean bool = Boolean.FALSE;
                ((e4a) obj6).setValue(bool);
                ((e4a) obj5).setValue(bool);
                ((e4a) obj4).setValue(bool);
                ((e4a) obj3).setValue(bool);
                ((e4a) obj2).setValue(bool);
                ((e4a) obj).setValue(bool);
                if (fj3Var != null) {
                    fj3Var.f();
                }
                break;
            default:
                q6h q6hVar = (q6h) obj6;
                o7h o7hVar = (o7h) obj5;
                q6h q6hVar2 = (q6h) obj4;
                hc3 hc3Var = (hc3) obj3;
                gt5 gt5Var = (gt5) obj2;
                et5 et5Var = (et5) obj;
                rma rmaVar = (rma) ((Map) obj7).get(q6hVar);
                if (o7hVar == null || rmaVar == null || q6hVar == q6hVar2) {
                    gt5Var.j(q6hVar);
                } else {
                    i53.A(hc3Var, null, null, new y7a(o7hVar, rmaVar, gt5Var, q6hVar, (ja3) null, (byte) 13), 3);
                }
                et5Var.b();
                break;
        }
        return woiVar;
    }
}
