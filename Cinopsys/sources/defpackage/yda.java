package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class yda extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ aea y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yda(aea aeaVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = aeaVar;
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
        return ((yda) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        aea aeaVar = this.y;
        switch (b) {
            case 0:
                yda ydaVar = new yda(aeaVar, ja3Var, (byte) 0);
                ydaVar.x = obj;
                return ydaVar;
            default:
                yda ydaVar2 = new yda(aeaVar, ja3Var, (byte) 1);
                ydaVar2.x = obj;
                return ydaVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        switch (this.w) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM notes");
                try {
                    int iP = dtk.p(jjdVarF0, "id");
                    int iP2 = dtk.p(jjdVarF0, "backend_note_id");
                    int iP3 = dtk.p(jjdVarF0, "media_type");
                    int iP4 = dtk.p(jjdVarF0, "backend_id");
                    int iP5 = dtk.p(jjdVarF0, "season_number");
                    int iP6 = dtk.p(jjdVarF0, "episode_number");
                    int iP7 = dtk.p(jjdVarF0, "note_text");
                    int iP8 = dtk.p(jjdVarF0, "created_at");
                    int iP9 = dtk.p(jjdVarF0, "updated_at");
                    int iP10 = dtk.p(jjdVarF0, "local_updated_at");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        int i = iP2;
                        arrayList.add(new cea(jjdVarF0.getLong(iP), jjdVarF0.isNull(iP2) ? null : jjdVarF0.L(iP2), hi2.o(jjdVarF0.L(iP3)), jjdVarF0.L(iP4), (int) jjdVarF0.getLong(iP5), (int) jjdVarF0.getLong(iP6), jjdVarF0.L(iP7), jjdVarF0.isNull(iP8) ? null : jjdVarF0.L(iP8), jjdVarF0.isNull(iP9) ? null : jjdVarF0.L(iP9), jjdVarF0.getLong(iP10)));
                        iP2 = i;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            default:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT n.id, n.media_type, n.backend_id, n.season_number, n.episode_number,\n               n.note_text, n.updated_at, n.local_updated_at,\n               COALESCE(m.title, s.title, p.name) AS title,\n               s.english_title AS english_title,\n               COALESCE(mcm.poster_url, mcs.poster_url, p.headshot_url) AS poster_url,\n               COALESCE(m.tmdb_id, s.tmdb_id, p.tmdb_id) AS tmdb_id\n        FROM notes n\n        LEFT JOIN movies m ON n.media_type = 'MOVIE' AND m.backend_id = n.backend_id\n        LEFT JOIN shows s ON n.media_type IN ('SHOW', 'SEASON', 'EPISODE') AND s.backend_id = n.backend_id\n        LEFT JOIN media_cache mcm ON n.media_type = 'MOVIE' AND mcm.backend_id = n.backend_id AND mcm.media_type = 'MOVIE'\n        LEFT JOIN media_cache mcs ON n.media_type IN ('SHOW', 'SEASON', 'EPISODE') AND mcs.backend_id = n.backend_id AND mcs.media_type = 'SHOW'\n        LEFT JOIN people p ON n.media_type = 'PERSON' AND p.backend_id = n.backend_id\n        ORDER BY n.local_updated_at DESC\n        ");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        long j = jjdVarF1.getLong(0);
                        String strL = jjdVarF1.L(1);
                        hi2 hi2Var = this.y.c;
                        arrayList2.add(new rfa(j, hi2.o(strL), jjdVarF1.L(2), (int) jjdVarF1.getLong(3), (int) jjdVarF1.getLong(4), jjdVarF1.L(5), jjdVarF1.isNull(6) ? null : jjdVarF1.L(6), jjdVarF1.getLong(7), jjdVarF1.isNull(8) ? null : jjdVarF1.L(8), jjdVarF1.isNull(9) ? null : jjdVarF1.L(9), jjdVarF1.isNull(10) ? null : jjdVarF1.L(10), jjdVarF1.isNull(11) ? null : new Integer((int) jjdVarF1.getLong(11))));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
