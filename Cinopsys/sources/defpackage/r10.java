package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r10 implements et5 {
    public final /* synthetic */ byte q = 4;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ r10(zm1 zm1Var, boolean z, et5 et5Var, et5 et5Var2) {
        this.u = zm1Var;
        this.t = z;
        this.v = et5Var;
        this.w = et5Var2;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = this.t;
        Object obj = this.w;
        Object obj2 = this.v;
        Object obj3 = this.u;
        switch (b) {
            case 0:
                et5 et5Var = (et5) obj2;
                et5 et5Var2 = (et5) obj;
                ((zm1) obj3).a();
                if (!z) {
                    et5Var2.b();
                } else {
                    et5Var.b();
                }
                break;
            case 1:
                ((x95) obj).a(!z);
                ((zm1) obj3).a();
                ((et5) obj2).b();
                break;
            case 2:
                gt5 gt5Var = (gt5) obj3;
                ha0 ha0Var = (ha0) obj;
                et5 et5Var3 = (et5) obj2;
                if (!z) {
                    et5Var3.b();
                } else {
                    gt5Var.j(ha0Var);
                }
                break;
            case 3:
                hc3 hc3Var = (hc3) obj3;
                et5 et5Var4 = (et5) obj2;
                yz yzVar = (yz) obj;
                if (!z) {
                    i53.A(hc3Var, null, null, new cm1(yzVar, null, (byte) 0), 3);
                }
                et5Var4.b();
                break;
            default:
                ((gt5) obj3).j(dr4.W((List) obj2, (String) obj, z));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ r10(x95 x95Var, boolean z, zm1 zm1Var, et5 et5Var) {
        this.w = x95Var;
        this.t = z;
        this.u = zm1Var;
        this.v = et5Var;
    }

    public /* synthetic */ r10(gt5 gt5Var, List list, String str, boolean z) {
        this.u = gt5Var;
        this.v = list;
        this.w = str;
        this.t = z;
    }

    public /* synthetic */ r10(boolean z, hc3 hc3Var, et5 et5Var, yz yzVar) {
        this.t = z;
        this.u = hc3Var;
        this.v = et5Var;
        this.w = yzVar;
    }

    public /* synthetic */ r10(boolean z, gt5 gt5Var, ha0 ha0Var, et5 et5Var) {
        this.t = z;
        this.u = gt5Var;
        this.w = ha0Var;
        this.v = et5Var;
    }
}
