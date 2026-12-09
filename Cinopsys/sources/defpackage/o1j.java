package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class o1j extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o1j(String str, ja3 ja3Var, byte b) {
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
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
        }
        return ((o1j) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.y;
        switch (b) {
            case 0:
                o1j o1jVar = new o1j(str, ja3Var, (byte) 0);
                o1jVar.x = obj;
                return o1jVar;
            case 1:
                o1j o1jVar2 = new o1j(str, ja3Var, (byte) 1);
                o1jVar2.x = obj;
                return o1jVar2;
            case 2:
                o1j o1jVar3 = new o1j(str, ja3Var, (byte) 2);
                o1jVar3.x = obj;
                return o1jVar3;
            case 3:
                o1j o1jVar4 = new o1j(str, ja3Var, (byte) 3);
                o1jVar4.x = obj;
                return o1jVar4;
            case 4:
                o1j o1jVar5 = new o1j(str, ja3Var, (byte) 4);
                o1jVar5.x = obj;
                return o1jVar5;
            case 5:
                o1j o1jVar6 = new o1j(str, ja3Var, (byte) 5);
                o1jVar6.x = obj;
                return o1jVar6;
            case 6:
                o1j o1jVar7 = new o1j(str, ja3Var, (byte) 6);
                o1jVar7.x = obj;
                return o1jVar7;
            case 7:
                o1j o1jVar8 = new o1j(str, ja3Var, (byte) 7);
                o1jVar8.x = obj;
                return o1jVar8;
            case 8:
                o1j o1jVar9 = new o1j(str, ja3Var, (byte) 8);
                o1jVar9.x = obj;
                return o1jVar9;
            case 9:
                o1j o1jVar10 = new o1j(str, ja3Var, (byte) 9);
                o1jVar10.x = obj;
                return o1jVar10;
            case 10:
                o1j o1jVar11 = new o1j(str, ja3Var, (byte) 10);
                o1jVar11.x = obj;
                return o1jVar11;
            default:
                o1j o1jVar12 = new o1j(str, ja3Var, (byte) 11);
                o1jVar12.x = obj;
                return o1jVar12;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        String strL = null;
        String str = this.y;
        boolean z = false;
        boolean z2 = false;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT COUNT(*) FROM watch_history WHERE media_type = 'movie' AND media_backend_id = ?");
                try {
                    jjdVarF0.A(1, str);
                    return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("SELECT season_number, episode_number, watched_at FROM watch_history WHERE show_backend_id = ? AND media_type = 'episode' AND season_number IS NOT NULL AND episode_number IS NOT NULL");
                try {
                    jjdVarF1.A(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList.add(new vv4((int) jjdVarF1.getLong(0), (int) jjdVarF1.getLong(1), jjdVarF1.L(2)));
                    }
                    jjdVarF1.close();
                    return arrayList;
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
            case 2:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0("SELECT DISTINCT season_number || ':' || episode_number FROM watch_history WHERE media_type = 'episode' AND show_backend_id = ? AND season_number IS NOT NULL AND episode_number IS NOT NULL AND provenance IN ('LOCAL','UNBOUND','RESTORED')");
                try {
                    jjdVarF2.A(1, str);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        arrayList2.add(jjdVarF2.L(0));
                    }
                    jjdVarF2.close();
                    return arrayList2;
                } catch (Throwable th3) {
                    jjdVarF2.close();
                    throw th3;
                }
            case 3:
                d26.N(obj);
                jjd jjdVarF3 = bjdVar.f0("SELECT backend_history_id FROM watch_history WHERE media_type = ? AND provenance = 'SYNCED'");
                try {
                    jjdVarF3.A(1, str);
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        arrayList3.add(jjdVarF3.L(0));
                    }
                    jjdVarF3.close();
                    return arrayList3;
                } catch (Throwable th4) {
                    jjdVarF3.close();
                    throw th4;
                }
            case 4:
                d26.N(obj);
                jjd jjdVarF4 = bjdVar.f0("\n        SELECT backend_history_id FROM watch_history\n        WHERE media_backend_id = ? AND media_type = 'movie'\n        AND backend_history_id NOT LIKE 'local_%' AND backend_history_id != ''\n        ORDER BY id\n    ");
                try {
                    jjdVarF4.A(1, str);
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF4.Z()) {
                        arrayList4.add(jjdVarF4.L(0));
                    }
                    jjdVarF4.close();
                    return arrayList4;
                } catch (Throwable th5) {
                    jjdVarF4.close();
                    throw th5;
                }
            case 5:
                d26.N(obj);
                jjd jjdVarF5 = bjdVar.f0("\n        SELECT backend_history_id FROM watch_history\n        WHERE show_backend_id = ?\n        AND backend_history_id NOT LIKE 'local_%' AND backend_history_id != ''\n        ORDER BY id\n    ");
                try {
                    jjdVarF5.A(1, str);
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF5.Z()) {
                        arrayList5.add(jjdVarF5.L(0));
                    }
                    jjdVarF5.close();
                    return arrayList5;
                } catch (Throwable th6) {
                    jjdVarF5.close();
                    throw th6;
                }
            case 6:
                d26.N(obj);
                jjd jjdVarF6 = bjdVar.f0("SELECT DISTINCT season_number, episode_number FROM watch_history WHERE show_backend_id = ? AND media_type = 'episode' AND provenance = 'LOCAL'");
                try {
                    jjdVarF6.A(1, str);
                    ArrayList arrayList6 = new ArrayList();
                    while (jjdVarF6.Z()) {
                        arrayList6.add(new tpi((int) jjdVarF6.getLong(0), (int) jjdVarF6.getLong(1)));
                    }
                    jjdVarF6.close();
                    return arrayList6;
                } catch (Throwable th7) {
                    jjdVarF6.close();
                    throw th7;
                }
            case 7:
                d26.N(obj);
                jjd jjdVarF7 = bjdVar.f0("SELECT watched_at FROM watch_history WHERE backend_history_id = ? LIMIT 1");
                try {
                    jjdVarF7.A(1, str);
                    if (jjdVarF7.Z() && !jjdVarF7.isNull(0)) {
                        strL = jjdVarF7.L(0);
                        break;
                    }
                    return strL;
                } finally {
                    jjdVarF7.close();
                }
            case 8:
                d26.N(obj);
                jjd jjdVarF8 = bjdVar.f0("SELECT watched_at FROM watch_history WHERE media_backend_id = ? AND media_type = 'movie'");
                try {
                    jjdVarF8.A(1, str);
                    ArrayList arrayList7 = new ArrayList();
                    while (jjdVarF8.Z()) {
                        arrayList7.add(jjdVarF8.L(0));
                    }
                    jjdVarF8.close();
                    return arrayList7;
                } catch (Throwable th8) {
                    jjdVarF8.close();
                    throw th8;
                }
            case 9:
                d26.N(obj);
                jjd jjdVarF9 = bjdVar.f0("\n        SELECT EXISTS(\n            SELECT 1 FROM watch_history\n            WHERE media_backend_id = ? AND media_type = 'movie'\n            AND provenance IN ('LOCAL','UNBOUND','RESTORED')\n        )\n    ");
                try {
                    jjdVarF9.A(1, str);
                    if (jjdVarF9.Z()) {
                        z2 = ((int) jjdVarF9.getLong(0)) != 0;
                    }
                    return Boolean.valueOf(z2);
                } finally {
                    jjdVarF9.close();
                }
            case 10:
                d26.N(obj);
                jjd jjdVarF10 = bjdVar.f0("\n        SELECT EXISTS(\n            SELECT 1 FROM watch_history\n            WHERE show_backend_id = ? AND provenance IN ('LOCAL','UNBOUND','RESTORED')\n        )\n    ");
                try {
                    jjdVarF10.A(1, str);
                    if (jjdVarF10.Z()) {
                        z = ((int) jjdVarF10.getLong(0)) != 0;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    jjdVarF10.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF11 = bjdVar.f0("\n        SELECT MAX(watched_at) FROM watch_history\n        WHERE media_type = 'movie' AND media_backend_id = ?\n        AND watched_at != 'unknown' AND watched_at NOT LIKE '1970-01-01%'\n        ");
                try {
                    jjdVarF11.A(1, str);
                    if (jjdVarF11.Z() && !jjdVarF11.isNull(0)) {
                        strL = jjdVarF11.L(0);
                        break;
                    }
                    return strL;
                } finally {
                    jjdVarF11.close();
                }
        }
    }
}
