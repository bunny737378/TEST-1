package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class jtg extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ utg z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jtg(utg utgVar, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.z = utgVar;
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
            case 1:
                break;
            case 2:
                break;
        }
        return ((jtg) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        utg utgVar = this.z;
        String str = this.y;
        switch (b) {
            case 0:
                jtg jtgVar = new jtg(utgVar, str, ja3Var);
                jtgVar.x = obj;
                return jtgVar;
            case 1:
                jtg jtgVar2 = new jtg(str, utgVar, ja3Var, (byte) 1);
                jtgVar2.x = obj;
                return jtgVar2;
            case 2:
                jtg jtgVar3 = new jtg(str, utgVar, ja3Var, (byte) 2);
                jtgVar3.x = obj;
                return jtgVar3;
            default:
                jtg jtgVar4 = new jtg(str, utgVar, ja3Var, (byte) 3);
                jtgVar4.x = obj;
                return jtgVar4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        String str = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT COUNT(*) FROM sync_queue\n        WHERE operation_type = ?\n        AND backend_id = ?\n    ");
                try {
                    jjdVarF0.A(1, "ADD_HISTORY");
                    jjdVarF0.A(2, str);
                    return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT media_type, backend_id FROM sync_queue\n        WHERE operation_type = 'ADD_LIST_ITEM'\n        AND payload LIKE '%\"listLocalId\":\"' || ? || '\"%'\n    ");
                try {
                    jjdVarF1.A(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList.add(new ebb(hi2.o(jjdVarF1.L(0)), jjdVarF1.L(1)));
                    }
                    jjdVarF1.close();
                    return arrayList;
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
            case 2:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0("\n        SELECT * FROM sync_queue\n        WHERE operation_type = 'CREATE_LIST'\n        AND payload LIKE '%' || ? || '%'\n        ORDER BY created_at ASC\n        LIMIT 1\n    ");
                try {
                    jjdVarF2.A(1, str);
                    int iP = dtk.p(jjdVarF2, "id");
                    int iP2 = dtk.p(jjdVarF2, "operation_type");
                    int iP3 = dtk.p(jjdVarF2, "media_type");
                    int iP4 = dtk.p(jjdVarF2, "backend_id");
                    int iP5 = dtk.p(jjdVarF2, "season_number");
                    int iP6 = dtk.p(jjdVarF2, "episode_number");
                    int iP7 = dtk.p(jjdVarF2, "payload");
                    int iP8 = dtk.p(jjdVarF2, "rated_at");
                    int iP9 = dtk.p(jjdVarF2, "listed_at");
                    int iP10 = dtk.p(jjdVarF2, "watched_at");
                    int iP11 = dtk.p(jjdVarF2, "created_at");
                    int iP12 = dtk.p(jjdVarF2, "retry_count");
                    int iP13 = dtk.p(jjdVarF2, "last_error");
                    int iP14 = dtk.p(jjdVarF2, "hidden_section");
                    int iP15 = dtk.p(jjdVarF2, "note_text");
                    int iP16 = dtk.p(jjdVarF2, "backend_note_id");
                    int iP17 = dtk.p(jjdVarF2, "owner_slug");
                    int iP18 = dtk.p(jjdVarF2, "is_rewatch");
                    Object vtgVar = null;
                    if (jjdVarF2.Z()) {
                        vtgVar = new vtg(jjdVarF2.getLong(iP), hi2.q(jjdVarF2.L(iP2)), hi2.o(jjdVarF2.L(iP3)), jjdVarF2.L(iP4), jjdVarF2.isNull(iP5) ? null : new Integer((int) jjdVarF2.getLong(iP5)), jjdVarF2.isNull(iP6) ? null : new Integer((int) jjdVarF2.getLong(iP6)), jjdVarF2.isNull(iP7) ? null : jjdVarF2.L(iP7), jjdVarF2.isNull(iP8) ? null : jjdVarF2.L(iP8), jjdVarF2.isNull(iP9) ? null : jjdVarF2.L(iP9), jjdVarF2.isNull(iP10) ? null : jjdVarF2.L(iP10), jjdVarF2.getLong(iP11), (int) jjdVarF2.getLong(iP12), jjdVarF2.isNull(iP13) ? null : jjdVarF2.L(iP13), jjdVarF2.isNull(iP14) ? null : jjdVarF2.L(iP14), jjdVarF2.isNull(iP15) ? null : jjdVarF2.L(iP15), jjdVarF2.isNull(iP16) ? null : jjdVarF2.L(iP16), jjdVarF2.isNull(iP17) ? null : jjdVarF2.L(iP17), ((int) jjdVarF2.getLong(iP18)) != 0);
                    }
                    return vtgVar;
                } finally {
                    jjdVarF2.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF3 = bjdVar.f0("\n        SELECT media_type, backend_id FROM sync_queue\n        WHERE operation_type = 'REMOVE_LIST_ITEM'\n        AND payload LIKE '%\"listLocalId\":\"' || ? || '\"%'\n    ");
                try {
                    jjdVarF3.A(1, str);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        arrayList2.add(new ebb(hi2.o(jjdVarF3.L(0)), jjdVarF3.L(1)));
                    }
                    jjdVarF3.close();
                    return arrayList2;
                } catch (Throwable th3) {
                    jjdVarF3.close();
                    throw th3;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jtg(String str, utg utgVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = utgVar;
    }
}
