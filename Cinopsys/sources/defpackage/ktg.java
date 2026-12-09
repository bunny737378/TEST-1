package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class ktg extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ utg y;
    public final /* synthetic */ wh9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ktg(utg utgVar, wh9 wh9Var, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = utgVar;
        this.z = wh9Var;
        this.A = str;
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
        return ((ktg) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                ktg ktgVar = new ktg(this.y, this.z, this.A, ja3Var, (byte) 0);
                ktgVar.x = obj;
                return ktgVar;
            default:
                ktg ktgVar2 = new ktg(this.y, this.z, this.A, ja3Var, (byte) 1);
                ktgVar2.x = obj;
                return ktgVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        String str = this.A;
        wh9 wh9Var = this.z;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT COUNT(*) FROM sync_queue\n        WHERE media_type = ?\n        AND backend_id = ?\n    ");
                try {
                    jjdVarF0.A(1, wh9Var.name());
                    jjdVarF0.A(2, str);
                    return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            default:
                utg utgVar = this.y;
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT DISTINCT backend_id FROM sync_queue\n        WHERE operation_type = ?\n        AND media_type = ?\n        AND hidden_section = ?\n    ");
                try {
                    hi2 hi2Var = utgVar.c;
                    jjdVarF1.A(1, "REMOVE_HIDDEN");
                    jjdVarF1.A(2, hi2.j(wh9Var));
                    jjdVarF1.A(3, str);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList.add(jjdVarF1.L(0));
                    }
                    jjdVarF1.close();
                    return arrayList;
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
        }
    }
}
