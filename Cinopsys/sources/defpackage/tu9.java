package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class tu9 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ long y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tu9(long j, long j2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = j;
        this.z = j2;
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
        return ((tu9) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                tu9 tu9Var = new tu9(this.y, this.z, ja3Var, (byte) 0);
                tu9Var.x = obj;
                return tu9Var;
            case 1:
                tu9 tu9Var2 = new tu9(this.y, this.z, ja3Var, (byte) 1);
                tu9Var2.x = obj;
                return tu9Var2;
            case 2:
                tu9 tu9Var3 = new tu9(this.y, this.z, ja3Var, (byte) 2);
                tu9Var3.x = obj;
                return tu9Var3;
            default:
                tu9 tu9Var4 = new tu9(this.y, this.z, ja3Var, (byte) 3);
                tu9Var4.x = obj;
                return tu9Var4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        long j = this.z;
        long j2 = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT COUNT(*) FROM movies\n        WHERE (\n           metadata_refreshed_at IS NULL\n           OR (\n               (release_date IS NULL OR release_date = '' OR release_date > date('now', '-90 days'))\n               AND metadata_refreshed_at < ?\n           )\n           OR metadata_refreshed_at < ?\n        ) AND (\n    movies.watch_state != 'DEFAULT' OR movies.user_rating IS NOT NULL OR COALESCE(movies.plays, 0) > 0\n    OR EXISTS (SELECT 1 FROM hidden_items h WHERE h.backend_id = movies.backend_id AND h.media_type = 'MOVIE')\n    OR EXISTS (SELECT 1 FROM favourite_items f WHERE f.backend_id = movies.backend_id AND f.item_media_type = 'MOVIE')\n    OR EXISTS (SELECT 1 FROM collected_items c WHERE c.backend_id = movies.backend_id AND c.item_media_type = 'MOVIE')\n    OR EXISTS (SELECT 1 FROM notes n WHERE n.backend_id = movies.backend_id AND n.media_type = 'MOVIE')\n    OR EXISTS (SELECT 1 FROM local_list_items l WHERE l.backend_id = movies.backend_id AND l.media_type = 'MOVIE')\n)\n        ");
                try {
                    jjdVarF0.e(1, j2);
                    jjdVarF0.e(2, j);
                    return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT COUNT(*) FROM shows\n        WHERE (\n           metadata_refreshed_at IS NULL\n           OR (\n               LOWER(COALESCE(status, '')) NOT IN ('ended', 'canceled', 'cancelled')\n               AND metadata_refreshed_at < ?\n           )\n           OR metadata_refreshed_at < ?\n        ) AND (\n    shows.is_in_watchlist = 1 OR COALESCE(shows.plays, 0) > 0 OR COALESCE(shows.completed_episodes, 0) > 0\n    OR shows.last_watched_at IS NOT NULL OR shows.user_rating IS NOT NULL\n    OR EXISTS (SELECT 1 FROM hidden_items h WHERE h.backend_id = shows.backend_id AND h.media_type IN ('SHOW', 'SEASON'))\n    OR EXISTS (SELECT 1 FROM favourite_items f WHERE f.backend_id = shows.backend_id AND f.item_media_type = 'SHOW')\n    OR EXISTS (\n        SELECT 1 FROM favourite_items f JOIN seasons fs ON fs.backend_id = f.backend_id\n        WHERE f.item_media_type = 'SEASON' AND fs.show_backend_id = shows.backend_id\n    )\n    OR EXISTS (\n        SELECT 1 FROM favourite_items f JOIN episodes fe ON fe.backend_id = f.backend_id\n        WHERE f.item_media_type = 'EPISODE' AND fe.show_backend_id = shows.backend_id\n    )\n    OR EXISTS (SELECT 1 FROM collected_items c WHERE c.backend_id = shows.backend_id AND c.item_media_type = 'SHOW')\n    OR EXISTS (SELECT 1 FROM notes n WHERE n.backend_id = shows.backend_id AND n.media_type IN ('SHOW', 'SEASON', 'EPISODE'))\n    OR EXISTS (SELECT 1 FROM local_list_items l WHERE l.backend_id = shows.backend_id AND l.media_type = 'SHOW')\n    OR EXISTS (SELECT 1 FROM episodes e WHERE e.show_backend_id = shows.backend_id AND (e.is_watched = 1 OR e.user_rating IS NOT NULL))\n    OR EXISTS (SELECT 1 FROM seasons s WHERE s.show_backend_id = shows.backend_id AND (s.user_rating IS NOT NULL OR s.is_in_watchlist = 1))\n)\n        ");
                try {
                    jjdVarF1.e(1, j2);
                    jjdVarF1.e(2, j);
                    return lra.l(jjdVarF1, jjdVarF1.Z() ? (int) jjdVarF1.getLong(0) : 0);
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
            case 2:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0("\n        SELECT * FROM shows\n        WHERE (\n           metadata_refreshed_at IS NULL\n           OR (\n               LOWER(COALESCE(status, '')) NOT IN ('ended', 'canceled', 'cancelled')\n               AND metadata_refreshed_at < ?\n           )\n           OR metadata_refreshed_at < ?\n        ) AND (\n    shows.is_in_watchlist = 1 OR COALESCE(shows.plays, 0) > 0 OR COALESCE(shows.completed_episodes, 0) > 0\n    OR shows.last_watched_at IS NOT NULL OR shows.user_rating IS NOT NULL\n    OR EXISTS (SELECT 1 FROM hidden_items h WHERE h.backend_id = shows.backend_id AND h.media_type IN ('SHOW', 'SEASON'))\n    OR EXISTS (SELECT 1 FROM favourite_items f WHERE f.backend_id = shows.backend_id AND f.item_media_type = 'SHOW')\n    OR EXISTS (\n        SELECT 1 FROM favourite_items f JOIN seasons fs ON fs.backend_id = f.backend_id\n        WHERE f.item_media_type = 'SEASON' AND fs.show_backend_id = shows.backend_id\n    )\n    OR EXISTS (\n        SELECT 1 FROM favourite_items f JOIN episodes fe ON fe.backend_id = f.backend_id\n        WHERE f.item_media_type = 'EPISODE' AND fe.show_backend_id = shows.backend_id\n    )\n    OR EXISTS (SELECT 1 FROM collected_items c WHERE c.backend_id = shows.backend_id AND c.item_media_type = 'SHOW')\n    OR EXISTS (SELECT 1 FROM notes n WHERE n.backend_id = shows.backend_id AND n.media_type IN ('SHOW', 'SEASON', 'EPISODE'))\n    OR EXISTS (SELECT 1 FROM local_list_items l WHERE l.backend_id = shows.backend_id AND l.media_type = 'SHOW')\n    OR EXISTS (SELECT 1 FROM episodes e WHERE e.show_backend_id = shows.backend_id AND (e.is_watched = 1 OR e.user_rating IS NOT NULL))\n    OR EXISTS (SELECT 1 FROM seasons s WHERE s.show_backend_id = shows.backend_id AND (s.user_rating IS NOT NULL OR s.is_in_watchlist = 1))\n)\n        ORDER BY\n            CASE\n                WHEN COALESCE(completed_episodes, 0) > 0\n                     AND (aired_episodes IS NULL OR completed_episodes < aired_episodes) THEN 0\n                WHEN LOWER(COALESCE(status, '')) IN\n                     ('returning series', 'airing', 'in production', 'planned', 'upcoming') THEN 0\n                WHEN COALESCE(completed_episodes, 0) > 0 THEN 1\n                ELSE 2\n            END,\n            metadata_refreshed_at IS NOT NULL,\n            COALESCE(metadata_refreshed_at, 0),\n            backend_id\n        LIMIT ?\n        ");
                try {
                    jjdVarF2.e(1, j2);
                    jjdVarF2.e(2, j);
                    jjdVarF2.e(3, 100L);
                    int iP = dtk.p(jjdVarF2, "id");
                    int iP2 = dtk.p(jjdVarF2, "backend_id");
                    int iP3 = dtk.p(jjdVarF2, "tmdb_id");
                    int iP4 = dtk.p(jjdVarF2, "imdb_id");
                    int iP5 = dtk.p(jjdVarF2, "tvdb_id");
                    int iP6 = dtk.p(jjdVarF2, "slug");
                    int iP7 = dtk.p(jjdVarF2, "title");
                    int iP8 = dtk.p(jjdVarF2, "english_title");
                    int iP9 = dtk.p(jjdVarF2, "year");
                    int iP10 = dtk.p(jjdVarF2, "first_aired");
                    int iP11 = dtk.p(jjdVarF2, "airs_timezone");
                    int iP12 = dtk.p(jjdVarF2, "airs_day");
                    int iP13 = dtk.p(jjdVarF2, "airs_time");
                    int iP14 = dtk.p(jjdVarF2, "is_in_watchlist");
                    int iP15 = dtk.p(jjdVarF2, "is_anime");
                    int iP16 = dtk.p(jjdVarF2, "user_rating");
                    int iP17 = dtk.p(jjdVarF2, "user_rating_precise");
                    int iP18 = dtk.p(jjdVarF2, "aired_episodes");
                    int iP19 = dtk.p(jjdVarF2, "completed_episodes");
                    int iP20 = dtk.p(jjdVarF2, "specials_completed");
                    int iP21 = dtk.p(jjdVarF2, "last_watched_at");
                    int iP22 = dtk.p(jjdVarF2, "watchlisted_at");
                    int iP23 = dtk.p(jjdVarF2, "rated_at");
                    int iP24 = dtk.p(jjdVarF2, "backend_last_updated_at");
                    int iP25 = dtk.p(jjdVarF2, "updated_at");
                    int iP26 = dtk.p(jjdVarF2, "metadata_refreshed_at");
                    int iP27 = dtk.p(jjdVarF2, "runtime");
                    int iP28 = dtk.p(jjdVarF2, "rating");
                    int iP29 = dtk.p(jjdVarF2, "plays");
                    int iP30 = dtk.p(jjdVarF2, "status");
                    int iP31 = dtk.p(jjdVarF2, "anime_type");
                    int iP32 = dtk.p(jjdVarF2, "external_ids_json");
                    int iP33 = dtk.p(jjdVarF2, "watchlist_remote_confirmed");
                    int iP34 = dtk.p(jjdVarF2, "rating_remote_confirmed");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF2.Z()) {
                        long j3 = jjdVarF2.getLong(iP);
                        String strL = jjdVarF2.L(iP2);
                        Integer num = jjdVarF2.isNull(iP3) ? null : new Integer((int) jjdVarF2.getLong(iP3));
                        String strL2 = jjdVarF2.isNull(iP4) ? null : jjdVarF2.L(iP4);
                        Integer num2 = jjdVarF2.isNull(iP5) ? null : new Integer((int) jjdVarF2.getLong(iP5));
                        String strL3 = jjdVarF2.isNull(iP6) ? null : jjdVarF2.L(iP6);
                        String strL4 = jjdVarF2.L(iP7);
                        String strL5 = jjdVarF2.isNull(iP8) ? null : jjdVarF2.L(iP8);
                        Integer num3 = jjdVarF2.isNull(iP9) ? null : new Integer((int) jjdVarF2.getLong(iP9));
                        String strL6 = jjdVarF2.isNull(iP10) ? null : jjdVarF2.L(iP10);
                        String strL7 = jjdVarF2.isNull(iP11) ? null : jjdVarF2.L(iP11);
                        String strL8 = jjdVarF2.isNull(iP12) ? null : jjdVarF2.L(iP12);
                        String strL9 = jjdVarF2.isNull(iP13) ? null : jjdVarF2.L(iP13);
                        boolean z = ((int) jjdVarF2.getLong(iP14)) != 0;
                        int i = iP15;
                        int i2 = iP3;
                        boolean z2 = ((int) jjdVarF2.getLong(i)) != 0;
                        int i3 = iP16;
                        Integer num4 = jjdVarF2.isNull(i3) ? null : new Integer((int) jjdVarF2.getLong(i3));
                        int i4 = iP17;
                        Double d = jjdVarF2.isNull(i4) ? null : new Double(jjdVarF2.getDouble(i4));
                        int i5 = iP18;
                        Integer num5 = jjdVarF2.isNull(i5) ? null : new Integer((int) jjdVarF2.getLong(i5));
                        int i6 = iP19;
                        Integer num6 = jjdVarF2.isNull(i6) ? null : new Integer((int) jjdVarF2.getLong(i6));
                        iP19 = i6;
                        iP20 = iP20;
                        int i7 = (int) jjdVarF2.getLong(iP20);
                        iP21 = iP21;
                        String strL10 = jjdVarF2.isNull(iP21) ? null : jjdVarF2.L(iP21);
                        int i8 = iP22;
                        String strL11 = jjdVarF2.isNull(i8) ? null : jjdVarF2.L(i8);
                        iP22 = i8;
                        int i9 = iP23;
                        String strL12 = jjdVarF2.isNull(i9) ? null : jjdVarF2.L(i9);
                        iP23 = i9;
                        int i10 = iP24;
                        String strL13 = jjdVarF2.isNull(i10) ? null : jjdVarF2.L(i10);
                        iP24 = i10;
                        int i11 = iP25;
                        long j4 = jjdVarF2.getLong(i11);
                        iP25 = i11;
                        iP26 = iP26;
                        Long l = jjdVarF2.isNull(iP26) ? null : new Long(jjdVarF2.getLong(iP26));
                        int i12 = iP27;
                        Integer num7 = jjdVarF2.isNull(i12) ? null : new Integer((int) jjdVarF2.getLong(i12));
                        int i13 = iP28;
                        Double d2 = jjdVarF2.isNull(i13) ? null : new Double(jjdVarF2.getDouble(i13));
                        int i14 = iP29;
                        int i15 = (int) jjdVarF2.getLong(i14);
                        int i16 = iP30;
                        String strL14 = jjdVarF2.isNull(i16) ? null : jjdVarF2.L(i16);
                        iP29 = i14;
                        int i17 = iP31;
                        String strL15 = jjdVarF2.isNull(i17) ? null : jjdVarF2.L(i17);
                        iP31 = i17;
                        iP32 = iP32;
                        int i18 = iP34;
                        arrayList.add(new cze(j3, strL, num, strL2, num2, strL3, strL4, strL5, num3, strL6, strL7, strL8, strL9, z, z2, num4, d, num5, num6, i7, strL10, strL11, strL12, strL13, j4, l, num7, d2, i15, strL14, strL15, jjdVarF2.isNull(iP32) ? null : jjdVarF2.L(iP32), ((int) jjdVarF2.getLong(iP33)) != 0, ((int) jjdVarF2.getLong(i18)) != 0));
                        iP3 = i2;
                        iP4 = iP4;
                        iP34 = i18;
                        iP16 = i3;
                        iP15 = i;
                        iP18 = i5;
                        iP27 = i12;
                        iP28 = i13;
                        iP30 = i16;
                        iP2 = iP2;
                        iP17 = i4;
                        iP33 = iP33;
                        iP = iP;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF2.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF3 = bjdVar.f0("SELECT * FROM shows WHERE (\n    metadata_refreshed_at IS NULL\n    OR ((status IS NULL OR status NOT IN ('ended', 'canceled', 'cancelled', 'released'))\n        AND metadata_refreshed_at < ?)\n    OR metadata_refreshed_at < ?\n) AND (\n    shows.is_in_watchlist = 1 OR COALESCE(shows.plays, 0) > 0 OR COALESCE(shows.completed_episodes, 0) > 0\n    OR shows.last_watched_at IS NOT NULL OR shows.user_rating IS NOT NULL\n    OR EXISTS (SELECT 1 FROM hidden_items h WHERE h.backend_id = shows.backend_id AND h.media_type IN ('SHOW', 'SEASON'))\n    OR EXISTS (SELECT 1 FROM favourite_items f WHERE f.backend_id = shows.backend_id AND f.item_media_type = 'SHOW')\n    OR EXISTS (\n        SELECT 1 FROM favourite_items f JOIN seasons fs ON fs.backend_id = f.backend_id\n        WHERE f.item_media_type = 'SEASON' AND fs.show_backend_id = shows.backend_id\n    )\n    OR EXISTS (\n        SELECT 1 FROM favourite_items f JOIN episodes fe ON fe.backend_id = f.backend_id\n        WHERE f.item_media_type = 'EPISODE' AND fe.show_backend_id = shows.backend_id\n    )\n    OR EXISTS (SELECT 1 FROM collected_items c WHERE c.backend_id = shows.backend_id AND c.item_media_type = 'SHOW')\n    OR EXISTS (SELECT 1 FROM notes n WHERE n.backend_id = shows.backend_id AND n.media_type IN ('SHOW', 'SEASON', 'EPISODE'))\n    OR EXISTS (SELECT 1 FROM local_list_items l WHERE l.backend_id = shows.backend_id AND l.media_type = 'SHOW')\n    OR EXISTS (SELECT 1 FROM episodes e WHERE e.show_backend_id = shows.backend_id AND (e.is_watched = 1 OR e.user_rating IS NOT NULL))\n    OR EXISTS (SELECT 1 FROM seasons s WHERE s.show_backend_id = shows.backend_id AND (s.user_rating IS NOT NULL OR s.is_in_watchlist = 1))\n)");
                try {
                    jjdVarF3.e(1, j2);
                    jjdVarF3.e(2, j);
                    int iP35 = dtk.p(jjdVarF3, "id");
                    int iP36 = dtk.p(jjdVarF3, "backend_id");
                    int iP37 = dtk.p(jjdVarF3, "tmdb_id");
                    int iP38 = dtk.p(jjdVarF3, "imdb_id");
                    int iP39 = dtk.p(jjdVarF3, "tvdb_id");
                    int iP40 = dtk.p(jjdVarF3, "slug");
                    int iP41 = dtk.p(jjdVarF3, "title");
                    int iP42 = dtk.p(jjdVarF3, "english_title");
                    int iP43 = dtk.p(jjdVarF3, "year");
                    int iP44 = dtk.p(jjdVarF3, "first_aired");
                    int iP45 = dtk.p(jjdVarF3, "airs_timezone");
                    int iP46 = dtk.p(jjdVarF3, "airs_day");
                    int iP47 = dtk.p(jjdVarF3, "airs_time");
                    int iP48 = dtk.p(jjdVarF3, "is_in_watchlist");
                    int iP49 = dtk.p(jjdVarF3, "is_anime");
                    int iP50 = dtk.p(jjdVarF3, "user_rating");
                    int iP51 = dtk.p(jjdVarF3, "user_rating_precise");
                    int iP52 = dtk.p(jjdVarF3, "aired_episodes");
                    int iP53 = dtk.p(jjdVarF3, "completed_episodes");
                    int iP54 = dtk.p(jjdVarF3, "specials_completed");
                    int iP55 = dtk.p(jjdVarF3, "last_watched_at");
                    int iP56 = dtk.p(jjdVarF3, "watchlisted_at");
                    int iP57 = dtk.p(jjdVarF3, "rated_at");
                    int iP58 = dtk.p(jjdVarF3, "backend_last_updated_at");
                    int iP59 = dtk.p(jjdVarF3, "updated_at");
                    int iP60 = dtk.p(jjdVarF3, "metadata_refreshed_at");
                    int iP61 = dtk.p(jjdVarF3, "runtime");
                    int iP62 = dtk.p(jjdVarF3, "rating");
                    int iP63 = dtk.p(jjdVarF3, "plays");
                    int iP64 = dtk.p(jjdVarF3, "status");
                    int iP65 = dtk.p(jjdVarF3, "anime_type");
                    int iP66 = dtk.p(jjdVarF3, "external_ids_json");
                    int iP67 = dtk.p(jjdVarF3, "watchlist_remote_confirmed");
                    int iP68 = dtk.p(jjdVarF3, "rating_remote_confirmed");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        long j5 = jjdVarF3.getLong(iP35);
                        String strL16 = jjdVarF3.L(iP36);
                        Integer num8 = jjdVarF3.isNull(iP37) ? null : new Integer((int) jjdVarF3.getLong(iP37));
                        String strL17 = jjdVarF3.isNull(iP38) ? null : jjdVarF3.L(iP38);
                        Integer num9 = jjdVarF3.isNull(iP39) ? null : new Integer((int) jjdVarF3.getLong(iP39));
                        String strL18 = jjdVarF3.isNull(iP40) ? null : jjdVarF3.L(iP40);
                        String strL19 = jjdVarF3.L(iP41);
                        String strL20 = jjdVarF3.isNull(iP42) ? null : jjdVarF3.L(iP42);
                        Integer num10 = jjdVarF3.isNull(iP43) ? null : new Integer((int) jjdVarF3.getLong(iP43));
                        String strL21 = jjdVarF3.isNull(iP44) ? null : jjdVarF3.L(iP44);
                        String strL22 = jjdVarF3.isNull(iP45) ? null : jjdVarF3.L(iP45);
                        String strL23 = jjdVarF3.isNull(iP46) ? null : jjdVarF3.L(iP46);
                        String strL24 = jjdVarF3.isNull(iP47) ? null : jjdVarF3.L(iP47);
                        boolean z3 = ((int) jjdVarF3.getLong(iP48)) != 0;
                        int i19 = iP49;
                        int i20 = iP37;
                        boolean z4 = ((int) jjdVarF3.getLong(i19)) != 0;
                        int i21 = iP50;
                        Integer num11 = jjdVarF3.isNull(i21) ? null : new Integer((int) jjdVarF3.getLong(i21));
                        int i22 = iP51;
                        Double d3 = jjdVarF3.isNull(i22) ? null : new Double(jjdVarF3.getDouble(i22));
                        int i23 = iP52;
                        Integer num12 = jjdVarF3.isNull(i23) ? null : new Integer((int) jjdVarF3.getLong(i23));
                        int i24 = iP53;
                        Integer num13 = jjdVarF3.isNull(i24) ? null : new Integer((int) jjdVarF3.getLong(i24));
                        iP53 = i24;
                        iP54 = iP54;
                        int i25 = (int) jjdVarF3.getLong(iP54);
                        iP55 = iP55;
                        String strL25 = jjdVarF3.isNull(iP55) ? null : jjdVarF3.L(iP55);
                        int i26 = iP56;
                        String strL26 = jjdVarF3.isNull(i26) ? null : jjdVarF3.L(i26);
                        iP56 = i26;
                        int i27 = iP57;
                        String strL27 = jjdVarF3.isNull(i27) ? null : jjdVarF3.L(i27);
                        iP57 = i27;
                        int i28 = iP58;
                        String strL28 = jjdVarF3.isNull(i28) ? null : jjdVarF3.L(i28);
                        iP58 = i28;
                        int i29 = iP59;
                        long j6 = jjdVarF3.getLong(i29);
                        iP59 = i29;
                        iP60 = iP60;
                        Long l2 = jjdVarF3.isNull(iP60) ? null : new Long(jjdVarF3.getLong(iP60));
                        int i30 = iP61;
                        Integer num14 = jjdVarF3.isNull(i30) ? null : new Integer((int) jjdVarF3.getLong(i30));
                        int i31 = iP62;
                        Double d4 = jjdVarF3.isNull(i31) ? null : new Double(jjdVarF3.getDouble(i31));
                        int i32 = iP63;
                        int i33 = (int) jjdVarF3.getLong(i32);
                        int i34 = iP64;
                        String strL29 = jjdVarF3.isNull(i34) ? null : jjdVarF3.L(i34);
                        iP63 = i32;
                        int i35 = iP65;
                        String strL30 = jjdVarF3.isNull(i35) ? null : jjdVarF3.L(i35);
                        iP65 = i35;
                        iP66 = iP66;
                        int i36 = iP68;
                        arrayList2.add(new cze(j5, strL16, num8, strL17, num9, strL18, strL19, strL20, num10, strL21, strL22, strL23, strL24, z3, z4, num11, d3, num12, num13, i25, strL25, strL26, strL27, strL28, j6, l2, num14, d4, i33, strL29, strL30, jjdVarF3.isNull(iP66) ? null : jjdVarF3.L(iP66), ((int) jjdVarF3.getLong(iP67)) != 0, ((int) jjdVarF3.getLong(i36)) != 0));
                        iP37 = i20;
                        iP38 = iP38;
                        iP68 = i36;
                        iP50 = i21;
                        iP49 = i19;
                        iP52 = i23;
                        iP61 = i30;
                        iP62 = i31;
                        iP64 = i34;
                        iP36 = iP36;
                        iP51 = i22;
                        iP67 = iP67;
                        iP35 = iP35;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF3.close();
                }
        }
    }
}
