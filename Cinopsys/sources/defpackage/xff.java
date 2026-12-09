package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class xff extends ojg implements ut5 {
    public final /* synthetic */ ol9 A;
    public final /* synthetic */ gt5 B;
    public final /* synthetic */ ut5 C;
    public final /* synthetic */ AtomicInteger D;
    public final /* synthetic */ AtomicInteger E;
    public final /* synthetic */ gt5 F;
    public final /* synthetic */ kgf G;
    public final /* synthetic */ z25 H;
    public final /* synthetic */ ut5 I;
    public /* synthetic */ Object w;
    public final /* synthetic */ List x;
    public final /* synthetic */ q8e y;
    public final /* synthetic */ vt5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xff(List list, q8e q8eVar, vt5 vt5Var, ol9 ol9Var, gt5 gt5Var, ut5 ut5Var, AtomicInteger atomicInteger, AtomicInteger atomicInteger2, gt5 gt5Var2, kgf kgfVar, z25 z25Var, ut5 ut5Var2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = list;
        this.y = q8eVar;
        this.z = vt5Var;
        this.A = ol9Var;
        this.B = gt5Var;
        this.C = ut5Var;
        this.D = atomicInteger;
        this.E = atomicInteger2;
        this.F = gt5Var2;
        this.G = kgfVar;
        this.H = z25Var;
        this.I = ut5Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        xff xffVar = (xff) v((ja3) obj2, (hc3) obj);
        woi woiVar = woi.a;
        xffVar.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        xff xffVar = new xff(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, ja3Var);
        xffVar.w = obj;
        return xffVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        hc3 hc3Var = (hc3) this.w;
        d26.N(obj);
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            i53.A(hc3Var, null, null, new wff(this.y, this.z, this.A, this.B, it.next(), this.C, this.D, this.E, this.F, this.G, this.H, this.I, null), 3);
        }
        return woi.a;
    }
}
