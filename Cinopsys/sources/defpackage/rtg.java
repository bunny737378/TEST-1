package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class rtg extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ utg y;
    public final /* synthetic */ rmg z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rtg(utg utgVar, rmg rmgVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        switch (b) {
            case 1:
                vh9 vh9Var = wh9.Companion;
                this.y = utgVar;
                this.z = rmgVar;
                super(2, ja3Var);
                break;
            default:
                vh9 vh9Var2 = wh9.Companion;
                this.y = utgVar;
                this.z = rmgVar;
                break;
        }
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((rtg) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        rmg rmgVar = this.z;
        utg utgVar = this.y;
        switch (b) {
            case 0:
                vh9 vh9Var = wh9.Companion;
                rtg rtgVar = new rtg(utgVar, rmgVar, ja3Var, (byte) 0);
                rtgVar.x = obj;
                return rtgVar;
            default:
                vh9 vh9Var2 = wh9.Companion;
                rtg rtgVar2 = new rtg(utgVar, rmgVar, ja3Var, (byte) 1);
                rtgVar2.x = obj;
                return rtgVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        rmg rmgVar = this.z;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT DISTINCT backend_id || ':' || season_number || ':' || episode_number FROM sync_queue\n        WHERE operation_type = ?\n        AND media_type = ?\n        AND season_number IS NOT NULL\n        AND episode_number IS NOT NULL\n    ");
                try {
                    jjdVarF0.A(1, rmgVar.name());
                    vh9 vh9Var = wh9.Companion;
                    jjdVarF0.A(2, "EPISODE");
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
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT DISTINCT backend_id || ':' || season_number FROM sync_queue\n        WHERE operation_type = ?\n        AND media_type = ?\n        AND season_number IS NOT NULL\n    ");
                try {
                    jjdVarF1.A(1, rmgVar.name());
                    vh9 vh9Var2 = wh9.Companion;
                    jjdVarF1.A(2, "SEASON");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList2.add(jjdVarF1.L(0));
                    }
                    jjdVarF1.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
        }
    }
}
