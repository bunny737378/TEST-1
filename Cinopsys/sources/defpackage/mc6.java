package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class mc6 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ sc6 y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mc6(sc6 sc6Var, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = sc6Var;
        this.z = str;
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
        return ((mc6) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.z;
        sc6 sc6Var = this.y;
        switch (b) {
            case 0:
                mc6 mc6Var = new mc6(sc6Var, str, ja3Var, (byte) 0);
                mc6Var.x = obj;
                return mc6Var;
            default:
                mc6 mc6Var2 = new mc6(sc6Var, str, ja3Var, (byte) 1);
                mc6Var2.x = obj;
                return mc6Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        String str = this.z;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT season_number FROM hidden_items\n        WHERE section = ?\n        AND media_type = 'SEASON'\n        AND backend_id = ?\n    ");
                try {
                    jjdVarF0.A(1, "PROGRESS_WATCHED");
                    jjdVarF0.A(2, str);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new Integer((int) jjdVarF0.getLong(0)));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            default:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT season_number FROM hidden_items\n        WHERE section = ?\n        AND media_type = 'SEASON'\n        AND backend_id = ?\n    ");
                try {
                    hi2 hi2Var = this.y.c;
                    jjdVarF1.A(1, "PROGRESS_WATCHED");
                    jjdVarF1.A(2, str);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList2.add(new Integer((int) jjdVarF1.getLong(0)));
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
