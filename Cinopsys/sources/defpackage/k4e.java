package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k4e extends ojg implements ut5 {
    public /* synthetic */ Object w;
    public final /* synthetic */ long x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4e(long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((k4e) v((ja3) obj2, (bjd) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        k4e k4eVar = new k4e(this.x, ja3Var);
        k4eVar.w = obj;
        return k4eVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT ledger_key FROM seed_ledger WHERE rejected = 1 AND recorded_at > ?");
        try {
            jjdVarF0.e(1, this.x);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(jjdVarF0.L(0));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }
}
