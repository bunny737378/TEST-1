package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class lu4 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lu4(String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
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
        return ((lu4) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.y;
        switch (b) {
            case 0:
                lu4 lu4Var = new lu4(str, ja3Var, (byte) 0);
                lu4Var.x = obj;
                return lu4Var;
            default:
                lu4 lu4Var2 = new lu4(str, ja3Var, (byte) 1);
                lu4Var2.x = obj;
                return lu4Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        String str = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT\n            e.show_backend_id AS showBackendId,\n            COUNT(*) AS totalAired\n        FROM episodes e\n        LEFT JOIN hidden_items h ON e.show_backend_id = h.backend_id\n            AND e.season_number = h.season_number\n            AND h.section = 'PROGRESS_WATCHED'\n            AND h.media_type = 'SEASON'\n        WHERE e.season_number > 0\n        AND e.first_aired IS NOT NULL\n        AND e.first_aired <= ?\n        AND h.backend_id IS NULL\n        GROUP BY e.show_backend_id\n    ");
                try {
                    jjdVarF0.A(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new st4(jjdVarF0.L(0), (int) jjdVarF0.getLong(1)));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT e.show_backend_id AS showBackendId,\n               COUNT(*) AS totalWatched,\n               SUM(CASE WHEN e.first_aired IS NOT NULL AND e.first_aired <= ? THEN 1 ELSE 0 END) AS airedWatched\n        FROM episodes e\n        LEFT JOIN hidden_items h ON e.show_backend_id = h.backend_id\n            AND e.season_number = h.season_number\n            AND h.section = 'PROGRESS_WATCHED'\n            AND h.media_type = 'SEASON'\n        WHERE e.is_watched = 1\n          AND e.season_number > 0\n          AND h.backend_id IS NULL\n        GROUP BY e.show_backend_id\n    ");
                try {
                    jjdVarF1.A(1, str);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList2.add(new tt4((int) jjdVarF1.getLong(1), (int) jjdVarF1.getLong(2), jjdVarF1.L(0)));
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
