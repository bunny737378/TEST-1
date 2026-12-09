package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class vch extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ Set B;
    public final /* synthetic */ e4a C;
    public final /* synthetic */ wch w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ e4a z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vch(wch wchVar, boolean z, boolean z2, e4a e4aVar, boolean z3, Set set, e4a e4aVar2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = wchVar;
        this.x = z;
        this.y = z2;
        this.z = e4aVar;
        this.A = z3;
        this.B = set;
        this.C = e4aVar2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        vch vchVar = (vch) v((ja3) obj2, (hc3) obj);
        woi woiVar = woi.a;
        vchVar.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new vch(this.w, this.x, this.y, this.z, this.A, this.B, this.C, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        d26.N(obj);
        ybh ybhVar = (ybh) this.z.getValue();
        if (ybhVar != null && this.A && ((m9) this.C.getValue()) == null) {
            if (!this.B.contains(ybhVar.a)) {
                ybhVar = null;
            }
        } else {
            ybhVar = null;
        }
        wch wchVar = this.w;
        if (ybhVar == null) {
            wchVar.b.b0(Boolean.FALSE);
        } else {
            ybh ybhVarA = wchVar.a();
            f4a f4aVar = wchVar.b;
            if (ybhVar.equals(ybhVarA)) {
                f4aVar.b0(Boolean.TRUE);
            } else if (this.x && !this.y) {
                wchVar.a.setValue(ybhVar);
                f4aVar.b0(Boolean.TRUE);
            }
        }
        return woi.a;
    }
}
