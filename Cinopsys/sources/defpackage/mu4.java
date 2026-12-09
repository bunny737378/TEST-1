package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class mu4 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu4() {
        super(2, null);
        this.w = (byte) 21;
    }

    private final Object A(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT list_backend_id FROM liked_lists");
        try {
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

    private final Object B(Object obj) {
        yqe yqeVar = (yqe) this.x;
        d26.N(obj);
        return Boolean.valueOf(yqeVar == yqe.t);
    }

    private final Object C(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT COUNT(*) FROM local_lists");
        try {
            return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object E(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT COUNT(*) FROM local_lists WHERE backend_id IS NOT NULL AND list_type IS NULL");
        try {
            return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object z(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT list_backend_id FROM liked_lists");
        try {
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

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 1:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 2:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 3:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 4:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 5:
                ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 6:
                ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 7:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 8:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 9:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 10:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 11:
                ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 12:
                return ((mu4) v((ja3) obj2, (m7h) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 14:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 15:
                ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 16:
                ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 17:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 18:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 19:
                ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 20:
                ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 21:
                ((mu4) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 22:
                ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 23:
                ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 24:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 25:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 26:
                return ((mu4) v((ja3) obj2, (yqe) obj)).x(woiVar);
            case 27:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 28:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                return ((mu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                mu4 mu4Var = new mu4(2, ja3Var, (byte) 0);
                mu4Var.x = obj;
                return mu4Var;
            case 1:
                mu4 mu4Var2 = new mu4(2, ja3Var, (byte) 1);
                mu4Var2.x = obj;
                return mu4Var2;
            case 2:
                mu4 mu4Var3 = new mu4(2, ja3Var, (byte) 2);
                mu4Var3.x = obj;
                return mu4Var3;
            case 3:
                mu4 mu4Var4 = new mu4(2, ja3Var, (byte) 3);
                mu4Var4.x = obj;
                return mu4Var4;
            case 4:
                mu4 mu4Var5 = new mu4(2, ja3Var, (byte) 4);
                mu4Var5.x = obj;
                return mu4Var5;
            case 5:
                mu4 mu4Var6 = new mu4(2, ja3Var, (byte) 5);
                mu4Var6.x = obj;
                return mu4Var6;
            case 6:
                mu4 mu4Var7 = new mu4(2, ja3Var, (byte) 6);
                mu4Var7.x = obj;
                return mu4Var7;
            case 7:
                mu4 mu4Var8 = new mu4(2, ja3Var, (byte) 7);
                mu4Var8.x = obj;
                return mu4Var8;
            case 8:
                mu4 mu4Var9 = new mu4(2, ja3Var, (byte) 8);
                mu4Var9.x = obj;
                return mu4Var9;
            case 9:
                mu4 mu4Var10 = new mu4(2, ja3Var, (byte) 9);
                mu4Var10.x = obj;
                return mu4Var10;
            case 10:
                mu4 mu4Var11 = new mu4(2, ja3Var, (byte) 10);
                mu4Var11.x = obj;
                return mu4Var11;
            case 11:
                mu4 mu4Var12 = new mu4(2, ja3Var, (byte) 11);
                mu4Var12.x = obj;
                return mu4Var12;
            case 12:
                mu4 mu4Var13 = new mu4(2, ja3Var, (byte) 12);
                mu4Var13.x = obj;
                return mu4Var13;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                mu4 mu4Var14 = new mu4(2, ja3Var, (byte) 13);
                mu4Var14.x = obj;
                return mu4Var14;
            case 14:
                mu4 mu4Var15 = new mu4(2, ja3Var, (byte) 14);
                mu4Var15.x = obj;
                return mu4Var15;
            case 15:
                mu4 mu4Var16 = new mu4(2, ja3Var, (byte) 15);
                mu4Var16.x = obj;
                return mu4Var16;
            case 16:
                mu4 mu4Var17 = new mu4(2, ja3Var, (byte) 16);
                mu4Var17.x = obj;
                return mu4Var17;
            case 17:
                mu4 mu4Var18 = new mu4(2, ja3Var, (byte) 17);
                mu4Var18.x = obj;
                return mu4Var18;
            case 18:
                mu4 mu4Var19 = new mu4(2, ja3Var, (byte) 18);
                mu4Var19.x = obj;
                return mu4Var19;
            case 19:
                mu4 mu4Var20 = new mu4(2, ja3Var, (byte) 19);
                mu4Var20.x = obj;
                return mu4Var20;
            case 20:
                mu4 mu4Var21 = new mu4(2, ja3Var, (byte) 20);
                mu4Var21.x = obj;
                return mu4Var21;
            case 21:
                mu4 mu4Var22 = new mu4(2, ja3Var, (byte) 21);
                mu4Var22.x = obj;
                return mu4Var22;
            case 22:
                mu4 mu4Var23 = new mu4(2, ja3Var, (byte) 22);
                mu4Var23.x = obj;
                return mu4Var23;
            case 23:
                mu4 mu4Var24 = new mu4(2, ja3Var, (byte) 23);
                mu4Var24.x = obj;
                return mu4Var24;
            case 24:
                mu4 mu4Var25 = new mu4(2, ja3Var, (byte) 24);
                mu4Var25.x = obj;
                return mu4Var25;
            case 25:
                mu4 mu4Var26 = new mu4(2, ja3Var, (byte) 25);
                mu4Var26.x = obj;
                return mu4Var26;
            case 26:
                mu4 mu4Var27 = new mu4(2, ja3Var, (byte) 26);
                mu4Var27.x = obj;
                return mu4Var27;
            case 27:
                mu4 mu4Var28 = new mu4(2, ja3Var, (byte) 27);
                mu4Var28.x = obj;
                return mu4Var28;
            case 28:
                mu4 mu4Var29 = new mu4(2, ja3Var, (byte) 28);
                mu4Var29.x = obj;
                return mu4Var29;
            default:
                mu4 mu4Var30 = new mu4(2, ja3Var, (byte) 29);
                mu4Var30.x = obj;
                return mu4Var30;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT user_rating AS rating, COUNT(*) AS count\n        FROM episodes\n        WHERE user_rating IS NOT NULL\n        GROUP BY user_rating\n        ");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new rtc((int) jjdVarF0.getLong(0), (int) jjdVarF0.getLong(1)));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("SELECT COUNT(*) FROM episodes WHERE is_watched = 1 AND show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie')");
                try {
                    return lra.l(jjdVarF1, jjdVarF1.Z() ? (int) jjdVarF1.getLong(0) : 0);
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
            case 2:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("\n        SELECT COUNT(*) FROM episodes e\n        LEFT JOIN hidden_items hs ON e.show_backend_id = hs.backend_id\n            AND hs.section IN ('CALENDAR', 'DROPPED')\n            AND hs.media_type = 'SHOW'\n        LEFT JOIN hidden_items hss ON e.show_backend_id = hss.backend_id\n            AND e.season_number = hss.season_number\n            AND hss.section IN ('CALENDAR', 'DROPPED')\n            AND hss.media_type = 'SEASON'\n        WHERE e.is_watched = 1\n        AND hs.backend_id IS NULL\n        AND hss.backend_id IS NULL\n        AND e.show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie')\n    ");
                try {
                    return lra.l(jjdVarF2, jjdVarF2.Z() ? (int) jjdVarF2.getLong(0) : 0);
                } catch (Throwable th3) {
                    jjdVarF2.close();
                    throw th3;
                }
            case 3:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("\n        SELECT COALESCE(SUM(COALESCE(e.runtime, sh.runtime, 45) * MAX(e.plays, 1)), 0) FROM episodes e\n        LEFT JOIN shows sh ON sh.backend_id = e.show_backend_id\n        WHERE e.is_watched = 1\n        AND e.show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie')\n    ");
                try {
                    return lra.l(jjdVarF3, jjdVarF3.Z() ? (int) jjdVarF3.getLong(0) : 0);
                } catch (Throwable th4) {
                    jjdVarF3.close();
                    throw th4;
                }
            case 4:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("\n        SELECT COALESCE(SUM(COALESCE(e.runtime, sh.runtime, 45) * MAX(e.plays, 1)), 0) FROM episodes e\n        LEFT JOIN shows sh ON sh.backend_id = e.show_backend_id\n        LEFT JOIN hidden_items hs ON e.show_backend_id = hs.backend_id\n            AND hs.section IN ('CALENDAR', 'DROPPED')\n            AND hs.media_type = 'SHOW'\n        LEFT JOIN hidden_items hss ON e.show_backend_id = hss.backend_id\n            AND e.season_number = hss.season_number\n            AND hss.section IN ('CALENDAR', 'DROPPED')\n            AND hss.media_type = 'SEASON'\n        WHERE e.is_watched = 1\n        AND hs.backend_id IS NULL\n        AND hss.backend_id IS NULL\n        AND e.show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie')\n    ");
                try {
                    return lra.l(jjdVarF4, jjdVarF4.Z() ? (int) jjdVarF4.getLong(0) : 0);
                } catch (Throwable th5) {
                    jjdVarF4.close();
                    throw th5;
                }
            case 5:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0("UPDATE episodes SET rating_remote_confirmed = 0, watched_remote_confirmed = 0 WHERE rating_remote_confirmed = 1 OR watched_remote_confirmed = 1");
                try {
                    jjdVarF5.Z();
                    return woiVar;
                } finally {
                    jjdVarF5.close();
                }
            case 6:
                bjd bjdVar7 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF6 = bjdVar7.f0("UPDATE favourite_items SET remote_confirmed = 1");
                try {
                    jjdVarF6.Z();
                    return woiVar;
                } finally {
                    jjdVarF6.close();
                }
            case 7:
                bjd bjdVar8 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF7 = bjdVar8.f0("\n        SELECT fi.backend_id AS backendId, ep.show_backend_id AS showBackendId, sh.title AS showTitle,\n               sh.year AS showYear, sh.tmdb_id AS showTmdbId, ep.season_number AS seasonNumber,\n               ep.episode_number AS episodeNumber, fi.listed_at AS listedAt, fi.notes AS notes, fi.rank AS `rank`,\n               fi.list_item_id AS listItemId,\n               ep.is_watched AS isWatched, 0 AS isWatching, 0 AS inWatchlist,\n               ep.user_rating AS userRating, ep.user_rating_precise AS userRatingPrecise\n        FROM favourite_items fi\n        INNER JOIN episodes ep ON fi.backend_id = ep.backend_id\n        INNER JOIN shows sh ON ep.show_backend_id = sh.backend_id\n        WHERE fi.item_media_type = 'EPISODE'\n        ORDER BY fi.rank ASC, fi.listed_at DESC\n        ");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF7.Z()) {
                        arrayList2.add(new v35(jjdVarF7.L(0), jjdVarF7.L(1), jjdVarF7.L(2), jjdVarF7.isNull(3) ? null : new Integer((int) jjdVarF7.getLong(3)), jjdVarF7.isNull(4) ? null : new Integer((int) jjdVarF7.getLong(4)), (int) jjdVarF7.getLong(5), jjdVarF7.isNull(6) ? null : new Integer((int) jjdVarF7.getLong(6)), jjdVarF7.L(7), jjdVarF7.isNull(8) ? null : jjdVarF7.L(8), (int) jjdVarF7.getLong(9), jjdVarF7.isNull(10) ? null : new Long(jjdVarF7.getLong(10)), ((int) jjdVarF7.getLong(11)) != 0, ((int) jjdVarF7.getLong(12)) != 0, ((int) jjdVarF7.getLong(13)) != 0, jjdVarF7.isNull(14) ? null : new Integer((int) jjdVarF7.getLong(14)), jjdVarF7.isNull(15) ? null : new Double(jjdVarF7.getDouble(15))));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF7.close();
                }
            case 8:
                bjd bjdVar9 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF8 = bjdVar9.f0("\n        SELECT p.* FROM favourite_items fi\n        INNER JOIN people p ON fi.backend_id = p.backend_id\n        WHERE fi.item_media_type = 'PERSON'\n        ORDER BY fi.rank ASC, fi.listed_at DESC\n        ");
                try {
                    int iP = dtk.p(jjdVarF8, "id");
                    int iP2 = dtk.p(jjdVarF8, "backend_id");
                    int iP3 = dtk.p(jjdVarF8, "tmdb_id");
                    int iP4 = dtk.p(jjdVarF8, "imdb_id");
                    int iP5 = dtk.p(jjdVarF8, "slug");
                    int iP6 = dtk.p(jjdVarF8, "name");
                    int iP7 = dtk.p(jjdVarF8, "headshot_url");
                    int iP8 = dtk.p(jjdVarF8, "known_for");
                    int iP9 = dtk.p(jjdVarF8, "birthday");
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF8.Z()) {
                        arrayList3.add(new jgb(jjdVarF8.getLong(iP), jjdVarF8.isNull(iP2) ? null : jjdVarF8.L(iP2), jjdVarF8.isNull(iP3) ? null : new Integer((int) jjdVarF8.getLong(iP3)), jjdVarF8.isNull(iP4) ? null : jjdVarF8.L(iP4), jjdVarF8.isNull(iP5) ? null : jjdVarF8.L(iP5), jjdVarF8.L(iP6), jjdVarF8.isNull(iP7) ? null : jjdVarF8.L(iP7), jjdVarF8.isNull(iP8) ? null : jjdVarF8.L(iP8), jjdVarF8.isNull(iP9) ? null : jjdVarF8.L(iP9)));
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF8.close();
                }
            case 9:
                bjd bjdVar10 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF9 = bjdVar10.f0("\n        SELECT fi.backend_id AS backendId, se.show_backend_id AS showBackendId, sh.title AS showTitle,\n               sh.year AS showYear, sh.tmdb_id AS showTmdbId, se.season_number AS seasonNumber,\n               NULL AS episodeNumber, fi.listed_at AS listedAt, fi.notes AS notes, fi.rank AS `rank`,\n               fi.list_item_id AS listItemId,\n               COALESCE(se.aired_episodes, 0) > 0 AND COALESCE(se.completed_episodes, 0) >= se.aired_episodes AS isWatched,\n               COALESCE(se.completed_episodes, 0) > 0 AND COALESCE(se.completed_episodes, 0) < COALESCE(se.aired_episodes, 0) AS isWatching,\n               se.is_in_watchlist AS inWatchlist, se.user_rating AS userRating, se.user_rating_precise AS userRatingPrecise\n        FROM favourite_items fi\n        INNER JOIN seasons se ON fi.backend_id = se.backend_id\n        INNER JOIN shows sh ON se.show_backend_id = sh.backend_id\n        WHERE fi.item_media_type = 'SEASON'\n        ORDER BY fi.rank ASC, fi.listed_at DESC\n        ");
                try {
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF9.Z()) {
                        arrayList4.add(new v35(jjdVarF9.L(0), jjdVarF9.L(1), jjdVarF9.L(2), jjdVarF9.isNull(3) ? null : new Integer((int) jjdVarF9.getLong(3)), jjdVarF9.isNull(4) ? null : new Integer((int) jjdVarF9.getLong(4)), (int) jjdVarF9.getLong(5), jjdVarF9.isNull(6) ? null : new Integer((int) jjdVarF9.getLong(6)), jjdVarF9.L(7), jjdVarF9.isNull(8) ? null : jjdVarF9.L(8), (int) jjdVarF9.getLong(9), jjdVarF9.isNull(10) ? null : new Long(jjdVarF9.getLong(10)), ((int) jjdVarF9.getLong(11)) != 0, ((int) jjdVarF9.getLong(12)) != 0, ((int) jjdVarF9.getLong(13)) != 0, jjdVarF9.isNull(14) ? null : new Integer((int) jjdVarF9.getLong(14)), jjdVarF9.isNull(15) ? null : new Double(jjdVarF9.getDouble(15))));
                        break;
                    }
                    return arrayList4;
                } finally {
                    jjdVarF9.close();
                }
            case 10:
                bjd bjdVar11 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF10 = bjdVar11.f0("\n        SELECT s.* FROM favourite_items fi\n        INNER JOIN shows s ON fi.backend_id = s.backend_id\n        WHERE fi.item_media_type = 'SHOW'\n        ORDER BY fi.rank ASC, fi.listed_at DESC\n        ");
                try {
                    int iP10 = dtk.p(jjdVarF10, "id");
                    int iP11 = dtk.p(jjdVarF10, "backend_id");
                    int iP12 = dtk.p(jjdVarF10, "tmdb_id");
                    int iP13 = dtk.p(jjdVarF10, "imdb_id");
                    int iP14 = dtk.p(jjdVarF10, "tvdb_id");
                    int iP15 = dtk.p(jjdVarF10, "slug");
                    int iP16 = dtk.p(jjdVarF10, "title");
                    int iP17 = dtk.p(jjdVarF10, "english_title");
                    int iP18 = dtk.p(jjdVarF10, "year");
                    int iP19 = dtk.p(jjdVarF10, "first_aired");
                    int iP20 = dtk.p(jjdVarF10, "airs_timezone");
                    int iP21 = dtk.p(jjdVarF10, "airs_day");
                    int iP22 = dtk.p(jjdVarF10, "airs_time");
                    int iP23 = dtk.p(jjdVarF10, "is_in_watchlist");
                    int iP24 = dtk.p(jjdVarF10, "is_anime");
                    int iP25 = dtk.p(jjdVarF10, "user_rating");
                    int iP26 = dtk.p(jjdVarF10, "user_rating_precise");
                    int iP27 = dtk.p(jjdVarF10, "aired_episodes");
                    int iP28 = dtk.p(jjdVarF10, "completed_episodes");
                    int iP29 = dtk.p(jjdVarF10, "specials_completed");
                    int iP30 = dtk.p(jjdVarF10, "last_watched_at");
                    int iP31 = dtk.p(jjdVarF10, "watchlisted_at");
                    int iP32 = dtk.p(jjdVarF10, "rated_at");
                    int iP33 = dtk.p(jjdVarF10, "backend_last_updated_at");
                    int iP34 = dtk.p(jjdVarF10, "updated_at");
                    int iP35 = dtk.p(jjdVarF10, "metadata_refreshed_at");
                    int iP36 = dtk.p(jjdVarF10, "runtime");
                    int iP37 = dtk.p(jjdVarF10, "rating");
                    int iP38 = dtk.p(jjdVarF10, "plays");
                    int iP39 = dtk.p(jjdVarF10, "status");
                    int iP40 = dtk.p(jjdVarF10, "anime_type");
                    int iP41 = dtk.p(jjdVarF10, "external_ids_json");
                    int iP42 = dtk.p(jjdVarF10, "watchlist_remote_confirmed");
                    int iP43 = dtk.p(jjdVarF10, "rating_remote_confirmed");
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF10.Z()) {
                        long j = jjdVarF10.getLong(iP10);
                        String strL = jjdVarF10.L(iP11);
                        Integer num = jjdVarF10.isNull(iP12) ? null : new Integer((int) jjdVarF10.getLong(iP12));
                        String strL2 = jjdVarF10.isNull(iP13) ? null : jjdVarF10.L(iP13);
                        Integer num2 = jjdVarF10.isNull(iP14) ? null : new Integer((int) jjdVarF10.getLong(iP14));
                        String strL3 = jjdVarF10.isNull(iP15) ? null : jjdVarF10.L(iP15);
                        String strL4 = jjdVarF10.L(iP16);
                        String strL5 = jjdVarF10.isNull(iP17) ? null : jjdVarF10.L(iP17);
                        Integer num3 = jjdVarF10.isNull(iP18) ? null : new Integer((int) jjdVarF10.getLong(iP18));
                        String strL6 = jjdVarF10.isNull(iP19) ? null : jjdVarF10.L(iP19);
                        String strL7 = jjdVarF10.isNull(iP20) ? null : jjdVarF10.L(iP20);
                        String strL8 = jjdVarF10.isNull(iP21) ? null : jjdVarF10.L(iP21);
                        String strL9 = jjdVarF10.isNull(iP22) ? null : jjdVarF10.L(iP22);
                        int i = iP12;
                        iP23 = iP23;
                        int i2 = iP13;
                        boolean z = ((int) jjdVarF10.getLong(iP23)) != 0;
                        int i3 = iP24;
                        int i4 = iP11;
                        boolean z2 = ((int) jjdVarF10.getLong(i3)) != 0;
                        int i5 = iP25;
                        Integer num4 = jjdVarF10.isNull(i5) ? null : new Integer((int) jjdVarF10.getLong(i5));
                        int i6 = iP26;
                        Double d = jjdVarF10.isNull(i6) ? null : new Double(jjdVarF10.getDouble(i6));
                        int i7 = iP27;
                        Integer num5 = jjdVarF10.isNull(i7) ? null : new Integer((int) jjdVarF10.getLong(i7));
                        int i8 = iP28;
                        Integer num6 = jjdVarF10.isNull(i8) ? null : new Integer((int) jjdVarF10.getLong(i8));
                        int i9 = iP29;
                        int i10 = (int) jjdVarF10.getLong(i9);
                        int i11 = iP30;
                        String strL10 = jjdVarF10.isNull(i11) ? null : jjdVarF10.L(i11);
                        int i12 = iP31;
                        String strL11 = jjdVarF10.isNull(i12) ? null : jjdVarF10.L(i12);
                        iP31 = i12;
                        int i13 = iP32;
                        String strL12 = jjdVarF10.isNull(i13) ? null : jjdVarF10.L(i13);
                        iP32 = i13;
                        int i14 = iP33;
                        String strL13 = jjdVarF10.isNull(i14) ? null : jjdVarF10.L(i14);
                        iP33 = i14;
                        int i15 = iP34;
                        long j2 = jjdVarF10.getLong(i15);
                        iP34 = i15;
                        int i16 = iP35;
                        Long l = jjdVarF10.isNull(i16) ? null : new Long(jjdVarF10.getLong(i16));
                        iP36 = iP36;
                        Integer num7 = jjdVarF10.isNull(iP36) ? null : new Integer((int) jjdVarF10.getLong(iP36));
                        iP37 = iP37;
                        Double d2 = jjdVarF10.isNull(iP37) ? null : new Double(jjdVarF10.getDouble(iP37));
                        int i17 = iP38;
                        int i18 = (int) jjdVarF10.getLong(i17);
                        int i19 = iP39;
                        String strL14 = jjdVarF10.isNull(i19) ? null : jjdVarF10.L(i19);
                        iP38 = i17;
                        int i20 = iP40;
                        String strL15 = jjdVarF10.isNull(i20) ? null : jjdVarF10.L(i20);
                        iP40 = i20;
                        iP41 = iP41;
                        iP39 = i19;
                        int i21 = iP43;
                        cze czeVar = new cze(j, strL, num, strL2, num2, strL3, strL4, strL5, num3, strL6, strL7, strL8, strL9, z, z2, num4, d, num5, num6, i10, strL10, strL11, strL12, strL13, j2, l, num7, d2, i18, strL14, strL15, jjdVarF10.isNull(iP41) ? null : jjdVarF10.L(iP41), ((int) jjdVarF10.getLong(iP42)) != 0, ((int) jjdVarF10.getLong(i21)) != 0);
                        ArrayList arrayList6 = arrayList5;
                        arrayList6.add(czeVar);
                        iP42 = iP42;
                        iP43 = i21;
                        iP12 = i;
                        iP13 = i2;
                        iP10 = iP10;
                        arrayList5 = arrayList6;
                        iP11 = i4;
                        iP24 = i3;
                        iP28 = i8;
                        iP30 = i11;
                        iP14 = iP14;
                        iP25 = i5;
                        iP26 = i6;
                        iP27 = i7;
                        iP29 = i9;
                        iP35 = i16;
                        break;
                    }
                    return arrayList5;
                } finally {
                    jjdVarF10.close();
                }
            case 11:
                bjd bjdVar12 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF11 = bjdVar12.f0("UPDATE favourite_items SET remote_confirmed = 0 WHERE remote_confirmed = 1");
                try {
                    jjdVarF11.Z();
                    return woiVar;
                } finally {
                    jjdVarF11.close();
                }
            case 12:
                m7h m7hVar = (m7h) this.x;
                d26.N(obj);
                return Boolean.valueOf(m7hVar.g);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                bjd bjdVar13 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF12 = bjdVar13.f0("DELETE FROM followed_lists");
                try {
                    jjdVarF12.Z();
                    return woiVar;
                } finally {
                    jjdVarF12.close();
                }
            case 14:
                bjd bjdVar14 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF13 = bjdVar14.f0("SELECT list_backend_id FROM followed_lists");
                try {
                    ArrayList arrayList7 = new ArrayList();
                    while (jjdVarF13.Z()) {
                        arrayList7.add(jjdVarF13.L(0));
                    }
                    jjdVarF13.close();
                    return arrayList7;
                } catch (Throwable th6) {
                    jjdVarF13.close();
                    throw th6;
                }
            case 15:
                bjd bjdVar15 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF14 = bjdVar15.f0("DELETE FROM friend_activity_items");
                try {
                    jjdVarF14.Z();
                    return woiVar;
                } finally {
                    jjdVarF14.close();
                }
            case 16:
                bjd bjdVar16 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF15 = bjdVar16.f0("DELETE FROM genres");
                try {
                    jjdVarF15.Z();
                    return woiVar;
                } finally {
                    jjdVarF15.close();
                }
            case 17:
                bjd bjdVar17 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF16 = bjdVar17.f0("\n        SELECT DISTINCT g.genre_name\n        FROM genres g\n        INNER JOIN movies m ON g.tmdb_id = m.tmdb_id AND g.media_type = 'movie'\n        WHERE m.watch_state != 'DEFAULT'\n        ORDER BY g.genre_name\n    ");
                try {
                    ArrayList arrayList8 = new ArrayList();
                    while (jjdVarF16.Z()) {
                        arrayList8.add(jjdVarF16.L(0));
                    }
                    jjdVarF16.close();
                    return arrayList8;
                } catch (Throwable th7) {
                    jjdVarF16.close();
                    throw th7;
                }
            case 18:
                bjd bjdVar18 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF17 = bjdVar18.f0("\n        SELECT DISTINCT g.genre_name\n        FROM genres g\n        INNER JOIN shows s ON g.tmdb_id = s.tmdb_id AND g.media_type = 'show'\n        WHERE s.is_in_watchlist = 1 OR s.completed_episodes > 0\n        ORDER BY g.genre_name\n    ");
                try {
                    ArrayList arrayList9 = new ArrayList();
                    while (jjdVarF17.Z()) {
                        arrayList9.add(jjdVarF17.L(0));
                    }
                    jjdVarF17.close();
                    return arrayList9;
                } catch (Throwable th8) {
                    jjdVarF17.close();
                    throw th8;
                }
            case 19:
                bjd bjdVar19 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF18 = bjdVar19.f0("UPDATE hidden_items SET remote_confirmed = 1");
                try {
                    jjdVarF18.Z();
                    return woiVar;
                } finally {
                    jjdVarF18.close();
                }
            case 20:
                bjd bjdVar20 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF19 = bjdVar20.f0("UPDATE hidden_items SET remote_confirmed = 0 WHERE remote_confirmed = 1");
                try {
                    jjdVarF19.Z();
                    return woiVar;
                } finally {
                    jjdVarF19.close();
                }
            case 21:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                t3aVar.e(s77.d, Boolean.TRUE);
                return woiVar;
            case 22:
                bjd bjdVar21 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF20 = bjdVar21.f0("DELETE FROM liked_lists WHERE list_backend_id NOT IN (SELECT backend_id FROM sync_queue WHERE operation_type = 'LIKE_LIST')");
                try {
                    jjdVarF20.Z();
                    return woiVar;
                } finally {
                    jjdVarF20.close();
                }
            case 23:
                bjd bjdVar22 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF21 = bjdVar22.f0("DELETE FROM liked_lists WHERE list_backend_id IN (SELECT backend_id FROM sync_queue WHERE operation_type = 'UNLIKE_LIST')");
                try {
                    jjdVarF21.Z();
                    return woiVar;
                } finally {
                    jjdVarF21.close();
                }
            case 24:
                return z(obj);
            case 25:
                return A(obj);
            case 26:
                return B(obj);
            case 27:
                return C(obj);
            case 28:
                return E(obj);
            default:
                bjd bjdVar23 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF22 = bjdVar23.f0("SELECT COUNT(*) FROM local_lists WHERE backend_id IS NOT NULL AND list_type = 'regular' AND media_type IS NULL");
                try {
                    return lra.l(jjdVarF22, jjdVarF22.Z() ? (int) jjdVarF22.getLong(0) : 0);
                } catch (Throwable th9) {
                    jjdVarF22.close();
                    throw th9;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mu4(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mu4(ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
    }
}
