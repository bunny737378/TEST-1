package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class sse extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sse(String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
    }

    private final Object A(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("DELETE FROM watch_history WHERE backend_history_id = ?");
        try {
            jjdVarF0.A(1, this.y);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object z(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT * FROM unsynced_item WHERE item_key = ?");
        try {
            jjdVarF0.A(1, this.y);
            int iP = dtk.p(jjdVarF0, "item_key");
            int iP2 = dtk.p(jjdVarF0, "kind");
            int iP3 = dtk.p(jjdVarF0, "reason");
            int iP4 = dtk.p(jjdVarF0, "source");
            int iP5 = dtk.p(jjdVarF0, "is_movie");
            int iP6 = dtk.p(jjdVarF0, "tmdb_id");
            int iP7 = dtk.p(jjdVarF0, "title");
            int iP8 = dtk.p(jjdVarF0, "year");
            int iP9 = dtk.p(jjdVarF0, "poster_url");
            int iP10 = dtk.p(jjdVarF0, "intent_json");
            int iP11 = dtk.p(jjdVarF0, "override_backend_id");
            int iP12 = dtk.p(jjdVarF0, "override_is_anime");
            int iP13 = dtk.p(jjdVarF0, "attempts");
            int iP14 = dtk.p(jjdVarF0, "first_failed_at");
            int iP15 = dtk.p(jjdVarF0, "last_failed_at");
            int iP16 = dtk.p(jjdVarF0, "override_season");
            int iP17 = dtk.p(jjdVarF0, "override_episode");
            int iP18 = dtk.p(jjdVarF0, "held_because");
            Object oqiVar = null;
            if (jjdVarF0.Z()) {
                oqiVar = new oqi(jjdVarF0.L(iP), jjdVarF0.L(iP2), jjdVarF0.L(iP3), jjdVarF0.L(iP4), ((int) jjdVarF0.getLong(iP5)) != 0, (int) jjdVarF0.getLong(iP6), jjdVarF0.L(iP7), jjdVarF0.isNull(iP8) ? null : new Integer((int) jjdVarF0.getLong(iP8)), jjdVarF0.isNull(iP9) ? null : jjdVarF0.L(iP9), jjdVarF0.L(iP10), jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11), ((int) jjdVarF0.getLong(iP12)) != 0, (int) jjdVarF0.getLong(iP13), jjdVarF0.getLong(iP14), jjdVarF0.getLong(iP15), jjdVarF0.isNull(iP16) ? null : new Integer((int) jjdVarF0.getLong(iP16)), jjdVarF0.isNull(iP17) ? null : new Integer((int) jjdVarF0.getLong(iP17)), jjdVarF0.isNull(iP18) ? null : jjdVarF0.L(iP18));
            }
            return oqiVar;
        } finally {
            jjdVarF0.close();
        }
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 1:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 2:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 3:
                ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 4:
                ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 5:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 6:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 7:
                ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 8:
                ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 9:
                ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 10:
                ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 11:
                ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 12:
                ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 14:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 15:
                ((sse) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 16:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 17:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 18:
                ((sse) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 19:
                ((sse) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 20:
                ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 21:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 22:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 23:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 24:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 25:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 26:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 27:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 28:
                ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            default:
                return ((sse) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.y;
        switch (b) {
            case 0:
                sse sseVar = new sse(str, ja3Var, (byte) 0);
                sseVar.x = obj;
                return sseVar;
            case 1:
                sse sseVar2 = new sse(str, ja3Var, (byte) 1);
                sseVar2.x = obj;
                return sseVar2;
            case 2:
                sse sseVar3 = new sse(str, ja3Var, (byte) 2);
                sseVar3.x = obj;
                return sseVar3;
            case 3:
                sse sseVar4 = new sse(str, ja3Var, (byte) 3);
                sseVar4.x = obj;
                return sseVar4;
            case 4:
                sse sseVar5 = new sse(str, ja3Var, (byte) 4);
                sseVar5.x = obj;
                return sseVar5;
            case 5:
                sse sseVar6 = new sse(str, ja3Var, (byte) 5);
                sseVar6.x = obj;
                return sseVar6;
            case 6:
                sse sseVar7 = new sse(str, ja3Var, (byte) 6);
                sseVar7.x = obj;
                return sseVar7;
            case 7:
                sse sseVar8 = new sse(str, ja3Var, (byte) 7);
                sseVar8.x = obj;
                return sseVar8;
            case 8:
                sse sseVar9 = new sse(str, ja3Var, (byte) 8);
                sseVar9.x = obj;
                return sseVar9;
            case 9:
                sse sseVar10 = new sse(str, ja3Var, (byte) 9);
                sseVar10.x = obj;
                return sseVar10;
            case 10:
                sse sseVar11 = new sse(str, ja3Var, (byte) 10);
                sseVar11.x = obj;
                return sseVar11;
            case 11:
                sse sseVar12 = new sse(str, ja3Var, (byte) 11);
                sseVar12.x = obj;
                return sseVar12;
            case 12:
                sse sseVar13 = new sse(str, ja3Var, (byte) 12);
                sseVar13.x = obj;
                return sseVar13;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                sse sseVar14 = new sse(str, ja3Var, (byte) 13);
                sseVar14.x = obj;
                return sseVar14;
            case 14:
                sse sseVar15 = new sse(str, ja3Var, (byte) 14);
                sseVar15.x = obj;
                return sseVar15;
            case 15:
                sse sseVar16 = new sse(str, ja3Var, (byte) 15);
                sseVar16.x = obj;
                return sseVar16;
            case 16:
                sse sseVar17 = new sse(str, ja3Var, (byte) 16);
                sseVar17.x = obj;
                return sseVar17;
            case 17:
                sse sseVar18 = new sse(str, ja3Var, (byte) 17);
                sseVar18.x = obj;
                return sseVar18;
            case 18:
                sse sseVar19 = new sse(str, ja3Var, (byte) 18);
                sseVar19.x = obj;
                return sseVar19;
            case 19:
                sse sseVar20 = new sse(str, ja3Var, (byte) 19);
                sseVar20.x = obj;
                return sseVar20;
            case 20:
                sse sseVar21 = new sse(str, ja3Var, (byte) 20);
                sseVar21.x = obj;
                return sseVar21;
            case 21:
                sse sseVar22 = new sse(str, ja3Var, (byte) 21);
                sseVar22.x = obj;
                return sseVar22;
            case 22:
                sse sseVar23 = new sse(str, ja3Var, (byte) 22);
                sseVar23.x = obj;
                return sseVar23;
            case 23:
                sse sseVar24 = new sse(str, ja3Var, (byte) 23);
                sseVar24.x = obj;
                return sseVar24;
            case 24:
                sse sseVar25 = new sse(str, ja3Var, (byte) 24);
                sseVar25.x = obj;
                return sseVar25;
            case 25:
                sse sseVar26 = new sse(str, ja3Var, (byte) 25);
                sseVar26.x = obj;
                return sseVar26;
            case 26:
                sse sseVar27 = new sse(str, ja3Var, (byte) 26);
                sseVar27.x = obj;
                return sseVar27;
            case 27:
                sse sseVar28 = new sse(str, ja3Var, (byte) 27);
                sseVar28.x = obj;
                return sseVar28;
            case 28:
                sse sseVar29 = new sse(str, ja3Var, (byte) 28);
                sseVar29.x = obj;
                return sseVar29;
            default:
                sse sseVar30 = new sse(str, ja3Var, (byte) 29);
                sseVar30.x = obj;
                return sseVar30;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        dze dzeVar;
        gse gseVar;
        Integer num;
        cze czeVar;
        jwf jwfVar;
        byte b = this.w;
        woi woiVar = woi.a;
        boolean z = false;
        z = false;
        String str = this.y;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT tmdb_id, tvdb_id, imdb_id FROM shows WHERE backend_id = ? LIMIT 1");
                try {
                    jjdVarF0.A(1, str);
                    if (jjdVarF0.Z()) {
                        dzeVar = new dze(jjdVarF0.isNull(0) ? null : new Integer((int) jjdVarF0.getLong(0)), jjdVarF0.isNull(1) ? null : new Integer((int) jjdVarF0.getLong(1)), jjdVarF0.isNull(2) ? null : jjdVarF0.L(2));
                    } else {
                        dzeVar = null;
                    }
                    return dzeVar;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT s.backend_id, s.tmdb_id, COALESCE(mc.title, s.title) as title, mc.fanart_url, mc.poster_url, s.last_watched_at as watched_at,\n               s.anime_type, s.aired_episodes\n        FROM shows s LEFT JOIN media_cache mc ON s.backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        WHERE s.backend_id = ?\n        LIMIT 1\n        ");
                try {
                    jjdVarF1.A(1, str);
                    if (jjdVarF1.Z()) {
                        gseVar = new gse(jjdVarF1.L(0), jjdVarF1.isNull(1) ? null : new Integer((int) jjdVarF1.getLong(1)), jjdVarF1.L(2), jjdVarF1.isNull(3) ? null : jjdVarF1.L(3), jjdVarF1.isNull(4) ? null : jjdVarF1.L(4), jjdVarF1.isNull(5) ? null : jjdVarF1.L(5), jjdVarF1.isNull(6) ? null : jjdVarF1.L(6), jjdVarF1.isNull(7) ? null : new Integer((int) jjdVarF1.getLong(7)));
                        break;
                    } else {
                        gseVar = null;
                    }
                    return gseVar;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("SELECT tmdb_id FROM shows WHERE backend_id = ?");
                try {
                    jjdVarF2.A(1, str);
                    if (jjdVarF2.Z() && !jjdVarF2.isNull(0)) {
                        num = new Integer((int) jjdVarF2.getLong(0));
                        break;
                    } else {
                        num = null;
                    }
                    return num;
                } finally {
                    jjdVarF2.close();
                }
            case 3:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("UPDATE shows SET completed_episodes = COALESCE(completed_episodes, 0) + 1 WHERE backend_id = ?");
                try {
                    jjdVarF3.A(1, str);
                    jjdVarF3.Z();
                    return woiVar;
                } finally {
                    jjdVarF3.close();
                }
            case 4:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("UPDATE shows SET specials_completed = COALESCE(specials_completed, 0) + 1 WHERE backend_id = ?");
                try {
                    jjdVarF4.A(1, str);
                    jjdVarF4.Z();
                    return woiVar;
                } finally {
                    jjdVarF4.close();
                }
            case 5:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0("SELECT NOT EXISTS (SELECT 1 FROM shows WHERE backend_id = ? AND NOT (\n        is_in_watchlist = 0\n        AND user_rating IS NULL\n        AND last_watched_at IS NULL\n        AND IFNULL(completed_episodes, 0) = 0\n        AND plays = 0\n        AND NOT EXISTS (SELECT 1 FROM collected_items ci\n                        WHERE ci.backend_id = shows.backend_id AND ci.item_media_type = 'SHOW')\n        AND NOT EXISTS (SELECT 1 FROM favourite_items fi\n                        WHERE fi.backend_id = shows.backend_id AND fi.item_media_type = 'SHOW')\n        AND NOT EXISTS (SELECT 1 FROM favourite_items fi JOIN seasons fs ON fs.backend_id = fi.backend_id\n                        WHERE fi.item_media_type = 'SEASON' AND fs.show_backend_id = shows.backend_id)\n        AND NOT EXISTS (SELECT 1 FROM favourite_items fi JOIN episodes fe ON fe.backend_id = fi.backend_id\n                        WHERE fi.item_media_type = 'EPISODE' AND fe.show_backend_id = shows.backend_id)\n        AND NOT EXISTS (SELECT 1 FROM notes n\n                        WHERE n.backend_id = shows.backend_id AND n.media_type IN ('SHOW', 'SEASON', 'EPISODE'))\n        AND NOT EXISTS (SELECT 1 FROM hidden_items h\n                        WHERE h.backend_id = shows.backend_id AND h.media_type IN ('SHOW', 'SEASON'))\n        AND NOT EXISTS (SELECT 1 FROM seasons s\n                        WHERE s.show_backend_id = shows.backend_id AND s.user_rating IS NOT NULL)\n        AND NOT EXISTS (SELECT 1 FROM episodes e\n                        WHERE e.show_backend_id = shows.backend_id\n                        AND (e.is_watched = 1 OR e.user_rating IS NOT NULL))\n))");
                try {
                    jjdVarF5.A(1, str);
                    return Boolean.valueOf(jjdVarF5.Z() && ((int) jjdVarF5.getLong(0)) != 0);
                } finally {
                    jjdVarF5.close();
                }
            case 6:
                bjd bjdVar7 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF6 = bjdVar7.f0("SELECT * FROM shows WHERE backend_id = ?");
                try {
                    jjdVarF6.A(1, str);
                    int iP = dtk.p(jjdVarF6, "id");
                    int iP2 = dtk.p(jjdVarF6, "backend_id");
                    int iP3 = dtk.p(jjdVarF6, "tmdb_id");
                    int iP4 = dtk.p(jjdVarF6, "imdb_id");
                    int iP5 = dtk.p(jjdVarF6, "tvdb_id");
                    int iP6 = dtk.p(jjdVarF6, "slug");
                    int iP7 = dtk.p(jjdVarF6, "title");
                    int iP8 = dtk.p(jjdVarF6, "english_title");
                    int iP9 = dtk.p(jjdVarF6, "year");
                    int iP10 = dtk.p(jjdVarF6, "first_aired");
                    int iP11 = dtk.p(jjdVarF6, "airs_timezone");
                    int iP12 = dtk.p(jjdVarF6, "airs_day");
                    int iP13 = dtk.p(jjdVarF6, "airs_time");
                    int iP14 = dtk.p(jjdVarF6, "is_in_watchlist");
                    int iP15 = dtk.p(jjdVarF6, "is_anime");
                    int iP16 = dtk.p(jjdVarF6, "user_rating");
                    int iP17 = dtk.p(jjdVarF6, "user_rating_precise");
                    int iP18 = dtk.p(jjdVarF6, "aired_episodes");
                    int iP19 = dtk.p(jjdVarF6, "completed_episodes");
                    int iP20 = dtk.p(jjdVarF6, "specials_completed");
                    int iP21 = dtk.p(jjdVarF6, "last_watched_at");
                    int iP22 = dtk.p(jjdVarF6, "watchlisted_at");
                    int iP23 = dtk.p(jjdVarF6, "rated_at");
                    int iP24 = dtk.p(jjdVarF6, "backend_last_updated_at");
                    int iP25 = dtk.p(jjdVarF6, "updated_at");
                    int iP26 = dtk.p(jjdVarF6, "metadata_refreshed_at");
                    int iP27 = dtk.p(jjdVarF6, "runtime");
                    int iP28 = dtk.p(jjdVarF6, "rating");
                    int iP29 = dtk.p(jjdVarF6, "plays");
                    int iP30 = dtk.p(jjdVarF6, "status");
                    int iP31 = dtk.p(jjdVarF6, "anime_type");
                    int iP32 = dtk.p(jjdVarF6, "external_ids_json");
                    int iP33 = dtk.p(jjdVarF6, "watchlist_remote_confirmed");
                    int iP34 = dtk.p(jjdVarF6, "rating_remote_confirmed");
                    if (jjdVarF6.Z()) {
                        czeVar = new cze(jjdVarF6.getLong(iP), jjdVarF6.L(iP2), jjdVarF6.isNull(iP3) ? null : new Integer((int) jjdVarF6.getLong(iP3)), jjdVarF6.isNull(iP4) ? null : jjdVarF6.L(iP4), jjdVarF6.isNull(iP5) ? null : new Integer((int) jjdVarF6.getLong(iP5)), jjdVarF6.isNull(iP6) ? null : jjdVarF6.L(iP6), jjdVarF6.L(iP7), jjdVarF6.isNull(iP8) ? null : jjdVarF6.L(iP8), jjdVarF6.isNull(iP9) ? null : new Integer((int) jjdVarF6.getLong(iP9)), jjdVarF6.isNull(iP10) ? null : jjdVarF6.L(iP10), jjdVarF6.isNull(iP11) ? null : jjdVarF6.L(iP11), jjdVarF6.isNull(iP12) ? null : jjdVarF6.L(iP12), jjdVarF6.isNull(iP13) ? null : jjdVarF6.L(iP13), ((int) jjdVarF6.getLong(iP14)) != 0, ((int) jjdVarF6.getLong(iP15)) != 0, jjdVarF6.isNull(iP16) ? null : new Integer((int) jjdVarF6.getLong(iP16)), jjdVarF6.isNull(iP17) ? null : new Double(jjdVarF6.getDouble(iP17)), jjdVarF6.isNull(iP18) ? null : new Integer((int) jjdVarF6.getLong(iP18)), jjdVarF6.isNull(iP19) ? null : new Integer((int) jjdVarF6.getLong(iP19)), (int) jjdVarF6.getLong(iP20), jjdVarF6.isNull(iP21) ? null : jjdVarF6.L(iP21), jjdVarF6.isNull(iP22) ? null : jjdVarF6.L(iP22), jjdVarF6.isNull(iP23) ? null : jjdVarF6.L(iP23), jjdVarF6.isNull(iP24) ? null : jjdVarF6.L(iP24), jjdVarF6.getLong(iP25), jjdVarF6.isNull(iP26) ? null : new Long(jjdVarF6.getLong(iP26)), jjdVarF6.isNull(iP27) ? null : new Integer((int) jjdVarF6.getLong(iP27)), jjdVarF6.isNull(iP28) ? null : new Double(jjdVarF6.getDouble(iP28)), (int) jjdVarF6.getLong(iP29), jjdVarF6.isNull(iP30) ? null : jjdVarF6.L(iP30), jjdVarF6.isNull(iP31) ? null : jjdVarF6.L(iP31), jjdVarF6.isNull(iP32) ? null : jjdVarF6.L(iP32), ((int) jjdVarF6.getLong(iP33)) != 0, ((int) jjdVarF6.getLong(iP34)) != 0);
                    } else {
                        czeVar = null;
                    }
                    return czeVar;
                } finally {
                    jjdVarF6.close();
                }
            case 7:
                bjd bjdVar8 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF7 = bjdVar8.f0("UPDATE shows SET plays = (SELECT COALESCE(SUM(e.plays), 0) FROM episodes e WHERE e.show_backend_id = shows.backend_id AND e.is_watched = 1) WHERE backend_id = ? AND plays < (SELECT COALESCE(SUM(e.plays), 0) FROM episodes e WHERE e.show_backend_id = shows.backend_id AND e.is_watched = 1)");
                try {
                    jjdVarF7.A(1, str);
                    jjdVarF7.Z();
                    return woiVar;
                } finally {
                    jjdVarF7.close();
                }
            case 8:
                bjd bjdVar9 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF8 = bjdVar9.f0("\n        UPDATE shows SET plays = (\n            SELECT COALESCE(SUM(plays), 0) FROM episodes\n            WHERE show_backend_id = ? AND is_watched = 1\n        ) WHERE backend_id = ?\n    ");
                try {
                    jjdVarF8.A(1, str);
                    jjdVarF8.A(2, str);
                    jjdVarF8.Z();
                    return woiVar;
                } finally {
                    jjdVarF8.close();
                }
            case 9:
                bjd bjdVar10 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF9 = bjdVar10.f0("\n        UPDATE shows\n        SET specials_completed = (\n            SELECT COUNT(*) FROM episodes\n            WHERE show_backend_id = ?\n              AND season_number = 0\n              AND is_watched = 1\n        )\n        WHERE backend_id = ?\n    ");
                try {
                    jjdVarF9.A(1, str);
                    jjdVarF9.A(2, str);
                    jjdVarF9.Z();
                    return woiVar;
                } finally {
                    jjdVarF9.close();
                }
            case 10:
                bjd bjdVar11 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF10 = bjdVar11.f0("UPDATE shows SET is_in_watchlist = 0, watchlisted_at = NULL, watchlist_remote_confirmed = 0 WHERE backend_id = ? AND is_in_watchlist = 1");
                try {
                    jjdVarF10.A(1, str);
                    jjdVarF10.Z();
                    return woiVar;
                } finally {
                    jjdVarF10.close();
                }
            case 11:
                bjd bjdVar12 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF11 = bjdVar12.f0("DELETE FROM shown_notifications WHERE shown_at < ?");
                try {
                    jjdVarF11.A(1, str);
                    jjdVarF11.Z();
                    return woiVar;
                } finally {
                    jjdVarF11.close();
                }
            case 12:
                bjd bjdVar13 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF12 = bjdVar13.f0("DELETE FROM smart_lists WHERE local_id = ?");
                try {
                    jjdVarF12.A(1, str);
                    jjdVarF12.Z();
                    return woiVar;
                } finally {
                    jjdVarF12.close();
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                bjd bjdVar14 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF13 = bjdVar14.f0("SELECT * FROM smart_lists WHERE local_id = ?");
                try {
                    jjdVarF13.A(1, str);
                    int iP35 = dtk.p(jjdVarF13, "id");
                    int iP36 = dtk.p(jjdVarF13, "local_id");
                    int iP37 = dtk.p(jjdVarF13, "backend_id");
                    int iP38 = dtk.p(jjdVarF13, "rank");
                    int iP39 = dtk.p(jjdVarF13, "name");
                    int iP40 = dtk.p(jjdVarF13, "source");
                    int iP41 = dtk.p(jjdVarF13, "media_type");
                    int iP42 = dtk.p(jjdVarF13, "filters");
                    int iP43 = dtk.p(jjdVarF13, "privacy");
                    int iP44 = dtk.p(jjdVarF13, "updated_at");
                    if (jjdVarF13.Z()) {
                        jwfVar = new jwf(jjdVarF13.getLong(iP35), jjdVarF13.L(iP36), jjdVarF13.isNull(iP37) ? null : jjdVarF13.L(iP37), (int) jjdVarF13.getLong(iP38), jjdVarF13.L(iP39), jjdVarF13.L(iP40), jjdVarF13.L(iP41), jjdVarF13.L(iP42), jjdVarF13.L(iP43), jjdVarF13.L(iP44));
                    } else {
                        jwfVar = null;
                    }
                    return jwfVar;
                } finally {
                    jjdVarF13.close();
                }
            case 14:
                bjd bjdVar15 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF14 = bjdVar15.f0("SELECT EXISTS(SELECT 1 FROM social_relationships WHERE relationship_type = 'FOLLOWING' AND user_slug = ?)");
                try {
                    jjdVarF14.A(1, str);
                    if (jjdVarF14.Z() && ((int) jjdVarF14.getLong(0)) != 0) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    jjdVarF14.close();
                }
            case 15:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                Object objC = t3aVar.c(bjg.x);
                Boolean bool = Boolean.TRUE;
                if (!e77.i(objC, bool) && ql2.E0(bjg.y, t3aVar.c(bjg.v))) {
                    t3aVar.e(bjg.w, bool);
                }
                t3aVar.e(bjg.m, bool);
                qpb qpbVar = bjg.u;
                Integer num2 = (Integer) t3aVar.c(qpbVar);
                t3aVar.e(qpbVar, new Integer((num2 != null ? num2.intValue() : 0) + 1));
                t3aVar.e(bjg.v, str);
                return woiVar;
            case 16:
                bjd bjdVar16 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF15 = bjdVar16.f0("\n        SELECT COUNT(*) FROM sync_queue\n        WHERE operation_type = 'CREATE_LIST'\n        AND payload LIKE '%' || ? || '%'\n    ");
                try {
                    jjdVarF15.A(1, str);
                    return lra.l(jjdVarF15, jjdVarF15.Z() ? (int) jjdVarF15.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF15.close();
                    throw th;
                }
            case 17:
                bjd bjdVar17 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF16 = bjdVar17.f0("\n        SELECT COUNT(*) FROM sync_queue\n        WHERE operation_type = 'REORDER_LIST'\n        AND payload LIKE '%\"listLocalId\":\"' || ? || '\"%'\n    ");
                try {
                    jjdVarF16.A(1, str);
                    return lra.l(jjdVarF16, jjdVarF16.Z() ? (int) jjdVarF16.getLong(0) : 0);
                } catch (Throwable th2) {
                    jjdVarF16.close();
                    throw th2;
                }
            case 18:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                t3aVar2.e(l7h.m, str);
                return woiVar;
            case 19:
                t3a t3aVar3 = (t3a) this.x;
                d26.N(obj);
                qpb qpbVar2 = rch.c;
                Set set = (Set) t3aVar3.c(qpbVar2);
                if (set == null) {
                    set = tp4.q;
                }
                t3aVar3.f(qpbVar2, cce.o0(set, str));
                return woiVar;
            case 20:
                bjd bjdVar18 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF17 = bjdVar18.f0("DELETE FROM unsynced_item WHERE item_key = ?");
                try {
                    jjdVarF17.A(1, str);
                    jjdVarF17.Z();
                    return woiVar;
                } finally {
                    jjdVarF17.close();
                }
            case 21:
                return z(obj);
            case 22:
                bjd bjdVar19 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF18 = bjdVar19.f0("SELECT COUNT(*) FROM watch_history WHERE media_backend_id = ? AND media_type = 'movie'");
                try {
                    jjdVarF18.A(1, str);
                    return lra.l(jjdVarF18, jjdVarF18.Z() ? (int) jjdVarF18.getLong(0) : 0);
                } catch (Throwable th3) {
                    jjdVarF18.close();
                    throw th3;
                }
            case 23:
                bjd bjdVar20 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF19 = bjdVar20.f0("SELECT COUNT(*) FROM watch_history WHERE media_backend_id = ? AND media_type = 'movie' AND (backend_history_id LIKE 'simkl\\_rw\\_%' ESCAPE '\\' OR provenance IN ('LOCAL','UNBOUND','RESTORED'))");
                try {
                    jjdVarF19.A(1, str);
                    return lra.l(jjdVarF19, jjdVarF19.Z() ? (int) jjdVarF19.getLong(0) : 0);
                } catch (Throwable th4) {
                    jjdVarF19.close();
                    throw th4;
                }
            case 24:
                bjd bjdVar21 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF20 = bjdVar21.f0("SELECT COUNT(*) FROM watch_history WHERE media_backend_id = ? AND media_type = 'movie' AND provenance IN ('SYNCED','UNKNOWN')");
                try {
                    jjdVarF20.A(1, str);
                    return lra.l(jjdVarF20, jjdVarF20.Z() ? (int) jjdVarF20.getLong(0) : 0);
                } catch (Throwable th5) {
                    jjdVarF20.close();
                    throw th5;
                }
            case 25:
                bjd bjdVar22 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF21 = bjdVar22.f0("SELECT COUNT(*) FROM watch_history WHERE media_type = 'episode' AND show_backend_id = ? AND provenance IN ('SYNCED','UNKNOWN')");
                try {
                    jjdVarF21.A(1, str);
                    return lra.l(jjdVarF21, jjdVarF21.Z() ? (int) jjdVarF21.getLong(0) : 0);
                } catch (Throwable th6) {
                    jjdVarF21.close();
                    throw th6;
                }
            case 26:
                bjd bjdVar23 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF22 = bjdVar23.f0("\n        SELECT COUNT(*) FROM watch_history\n        WHERE provenance IN ('LOCAL','UNBOUND','RESTORED')\n        AND media_type = 'movie'\n        AND media_backend_id = ?\n        AND NOT EXISTS (\n            SELECT 1 FROM sync_queue q\n            WHERE q.operation_type = 'ADD_HISTORY'\n            AND q.watched_at = watch_history.watched_at\n            AND q.media_type = 'MOVIE'\n            AND q.backend_id = watch_history.media_backend_id\n        )\n    ");
                try {
                    jjdVarF22.A(1, str);
                    return lra.l(jjdVarF22, jjdVarF22.Z() ? (int) jjdVarF22.getLong(0) : 0);
                } catch (Throwable th7) {
                    jjdVarF22.close();
                    throw th7;
                }
            case 27:
                bjd bjdVar24 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF23 = bjdVar24.f0("SELECT COUNT(*) FROM watch_history WHERE media_backend_id = ? AND media_type = 'movie' AND provenance = 'LOCAL'");
                try {
                    jjdVarF23.A(1, str);
                    return lra.l(jjdVarF23, jjdVarF23.Z() ? (int) jjdVarF23.getLong(0) : 0);
                } catch (Throwable th8) {
                    jjdVarF23.close();
                    throw th8;
                }
            case 28:
                return A(obj);
            default:
                bjd bjdVar25 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF24 = bjdVar25.f0("SELECT DISTINCT season_number || ':' || episode_number FROM watch_history WHERE media_type = 'episode' AND show_backend_id = ? AND season_number IS NOT NULL AND episode_number IS NOT NULL AND provenance = 'SYNCED'");
                try {
                    jjdVarF24.A(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF24.Z()) {
                        arrayList.add(jjdVarF24.L(0));
                    }
                    jjdVarF24.close();
                    return arrayList;
                } catch (Throwable th9) {
                    jjdVarF24.close();
                    throw th9;
                }
        }
    }
}
