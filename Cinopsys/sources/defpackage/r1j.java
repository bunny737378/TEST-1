package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class r1j extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r1j(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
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
        return ((r1j) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                r1j r1jVar = new r1j(2, ja3Var, (byte) 0);
                r1jVar.x = obj;
                return r1jVar;
            case 1:
                r1j r1jVar2 = new r1j(2, ja3Var, (byte) 1);
                r1jVar2.x = obj;
                return r1jVar2;
            case 2:
                r1j r1jVar3 = new r1j(2, ja3Var, (byte) 2);
                r1jVar3.x = obj;
                return r1jVar3;
            default:
                r1j r1jVar4 = new r1j(2, ja3Var, (byte) 3);
                r1jVar4.x = obj;
                return r1jVar4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT media_backend_id AS id, COUNT(*) AS count FROM watch_history WHERE media_type = 'movie' AND provenance IN ('SYNCED','UNKNOWN') GROUP BY media_backend_id");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new ge6(jjdVarF0.L(0), (int) jjdVarF0.getLong(1)));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT m.backend_id FROM movies m\n        JOIN (\n            SELECT media_backend_id AS mid,\n                MAX(CASE WHEN watched_at != 'unknown' AND watched_at NOT LIKE '1970-01-01%' THEN watched_at END) AS mx\n            FROM watch_history\n            WHERE media_type = 'movie' AND provenance = 'SYNCED'\n            GROUP BY media_backend_id\n        ) h ON h.mid = m.backend_id\n        WHERE m.plays > 0\n            AND IFNULL(substr(h.mx, 1, 16), 'unknown') !=\n                CASE WHEN m.watched_at IS NULL OR m.watched_at = 'unknown' OR m.watched_at LIKE '1970-01-01%'\n                    THEN 'unknown' ELSE substr(m.watched_at, 1, 16) END\n        ");
                try {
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
            case 2:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0("SELECT show_backend_id AS id, COUNT(*) AS count FROM watch_history WHERE show_backend_id IS NOT NULL AND provenance IN ('SYNCED','UNKNOWN') GROUP BY show_backend_id");
                try {
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        arrayList3.add(new ge6(jjdVarF2.L(0), (int) jjdVarF2.getLong(1)));
                    }
                    jjdVarF2.close();
                    return arrayList3;
                } catch (Throwable th3) {
                    jjdVarF2.close();
                    throw th3;
                }
            default:
                d26.N(obj);
                jjd jjdVarF3 = bjdVar.f0("\n        SELECT DISTINCT e.show_backend_id FROM episodes e\n        JOIN (\n            SELECT show_backend_id AS sid, season_number AS sn, episode_number AS en, COUNT(*) AS c,\n                MAX(CASE WHEN watched_at != 'unknown' AND watched_at NOT LIKE '1970-01-01%' THEN watched_at END) AS m\n            FROM watch_history\n            WHERE media_type = 'episode' AND provenance = 'SYNCED'\n                AND show_backend_id IS NOT NULL AND season_number IS NOT NULL AND episode_number IS NOT NULL\n            GROUP BY show_backend_id, season_number, episode_number\n        ) h ON h.sid = e.show_backend_id AND h.sn = e.season_number AND h.en = e.episode_number\n        WHERE e.is_watched = 1 AND e.plays > 0\n            AND (e.plays != h.c\n                OR IFNULL(substr(h.m, 1, 16), 'unknown') !=\n                    CASE WHEN e.watched_at IS NULL OR e.watched_at = 'unknown' OR e.watched_at LIKE '1970-01-01%'\n                        THEN 'unknown' ELSE substr(e.watched_at, 1, 16) END)\n        ");
                try {
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        arrayList4.add(jjdVarF3.L(0));
                    }
                    jjdVarF3.close();
                    return arrayList4;
                } catch (Throwable th4) {
                    jjdVarF3.close();
                    throw th4;
                }
        }
    }
}
