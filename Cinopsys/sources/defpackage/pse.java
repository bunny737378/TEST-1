package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class pse extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pse(byte b) {
        super(2, null);
        this.w = b;
    }

    private final Object A(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT s.backend_id AS backendId, COALESCE(s.english_title, s.title) AS title, s.year AS year, s.tmdb_id AS tmdbId,\n            s.imdb_id AS imdbId, s.tvdb_id AS tvdbId, s.slug AS slug, s.rating AS rating, s.first_aired AS releaseDate,\n            s.is_anime AS isAnime, mc.poster_url AS posterUrl, mc.overview AS overview\n        FROM shows s\n        LEFT JOIN media_cache mc ON s.backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        WHERE s.is_in_watchlist = 1\n        ORDER BY s.watchlisted_at DESC\n        ");
        try {
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(0);
                String strL2 = jjdVarF0.L(1);
                String strL3 = null;
                Integer num = jjdVarF0.isNull(2) ? null : new Integer((int) jjdVarF0.getLong(2));
                Integer num2 = jjdVarF0.isNull(3) ? null : new Integer((int) jjdVarF0.getLong(3));
                String strL4 = jjdVarF0.isNull(4) ? null : jjdVarF0.L(4);
                Integer num3 = jjdVarF0.isNull(5) ? null : new Integer((int) jjdVarF0.getLong(5));
                String strL5 = jjdVarF0.isNull(6) ? null : jjdVarF0.L(6);
                Double d = jjdVarF0.isNull(7) ? null : new Double(jjdVarF0.getDouble(7));
                String strL6 = jjdVarF0.isNull(8) ? null : jjdVarF0.L(8);
                boolean z = ((int) jjdVarF0.getLong(9)) != 0;
                String strL7 = jjdVarF0.isNull(10) ? null : jjdVarF0.L(10);
                if (!jjdVarF0.isNull(11)) {
                    strL3 = jjdVarF0.L(11);
                }
                arrayList.add(new d8j(strL, strL2, num, num2, strL4, num3, strL5, d, strL6, z, strL7, strL3));
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object B(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT * FROM shows WHERE user_rating IS NOT NULL AND rated_at IS NOT NULL ORDER BY rated_at DESC LIMIT ?");
        try {
            jjdVarF0.e(1, 20L);
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "backend_id");
            int iP3 = dtk.p(jjdVarF0, "tmdb_id");
            int iP4 = dtk.p(jjdVarF0, "imdb_id");
            int iP5 = dtk.p(jjdVarF0, "tvdb_id");
            int iP6 = dtk.p(jjdVarF0, "slug");
            int iP7 = dtk.p(jjdVarF0, "title");
            int iP8 = dtk.p(jjdVarF0, "english_title");
            int iP9 = dtk.p(jjdVarF0, "year");
            int iP10 = dtk.p(jjdVarF0, "first_aired");
            int iP11 = dtk.p(jjdVarF0, "airs_timezone");
            int iP12 = dtk.p(jjdVarF0, "airs_day");
            int iP13 = dtk.p(jjdVarF0, "airs_time");
            int iP14 = dtk.p(jjdVarF0, "is_in_watchlist");
            int iP15 = dtk.p(jjdVarF0, "is_anime");
            int iP16 = dtk.p(jjdVarF0, "user_rating");
            int iP17 = dtk.p(jjdVarF0, "user_rating_precise");
            int iP18 = dtk.p(jjdVarF0, "aired_episodes");
            int iP19 = dtk.p(jjdVarF0, "completed_episodes");
            int iP20 = dtk.p(jjdVarF0, "specials_completed");
            int iP21 = dtk.p(jjdVarF0, "last_watched_at");
            int iP22 = dtk.p(jjdVarF0, "watchlisted_at");
            int iP23 = dtk.p(jjdVarF0, "rated_at");
            int iP24 = dtk.p(jjdVarF0, "backend_last_updated_at");
            int iP25 = dtk.p(jjdVarF0, "updated_at");
            int iP26 = dtk.p(jjdVarF0, "metadata_refreshed_at");
            int iP27 = dtk.p(jjdVarF0, "runtime");
            int iP28 = dtk.p(jjdVarF0, "rating");
            int iP29 = dtk.p(jjdVarF0, "plays");
            int iP30 = dtk.p(jjdVarF0, "status");
            int iP31 = dtk.p(jjdVarF0, "anime_type");
            int iP32 = dtk.p(jjdVarF0, "external_ids_json");
            int iP33 = dtk.p(jjdVarF0, "watchlist_remote_confirmed");
            int iP34 = dtk.p(jjdVarF0, "rating_remote_confirmed");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                long j = jjdVarF0.getLong(iP);
                String strL = jjdVarF0.L(iP2);
                Integer num = jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3));
                String strL2 = jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4);
                Integer num2 = jjdVarF0.isNull(iP5) ? null : new Integer((int) jjdVarF0.getLong(iP5));
                String strL3 = jjdVarF0.isNull(iP6) ? null : jjdVarF0.L(iP6);
                String strL4 = jjdVarF0.L(iP7);
                String strL5 = jjdVarF0.isNull(iP8) ? null : jjdVarF0.L(iP8);
                Integer num3 = jjdVarF0.isNull(iP9) ? null : new Integer((int) jjdVarF0.getLong(iP9));
                String strL6 = jjdVarF0.isNull(iP10) ? null : jjdVarF0.L(iP10);
                String strL7 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                String strL8 = jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12);
                String strL9 = jjdVarF0.isNull(iP13) ? null : jjdVarF0.L(iP13);
                boolean z = ((int) jjdVarF0.getLong(iP14)) != 0;
                int i = iP15;
                int i2 = iP3;
                boolean z2 = ((int) jjdVarF0.getLong(i)) != 0;
                int i3 = iP16;
                Integer num4 = jjdVarF0.isNull(i3) ? null : new Integer((int) jjdVarF0.getLong(i3));
                int i4 = iP17;
                Double d = jjdVarF0.isNull(i4) ? null : new Double(jjdVarF0.getDouble(i4));
                int i5 = iP18;
                Integer num5 = jjdVarF0.isNull(i5) ? null : new Integer((int) jjdVarF0.getLong(i5));
                int i6 = iP19;
                Integer num6 = jjdVarF0.isNull(i6) ? null : new Integer((int) jjdVarF0.getLong(i6));
                iP19 = i6;
                iP20 = iP20;
                int i7 = (int) jjdVarF0.getLong(iP20);
                iP21 = iP21;
                String strL10 = jjdVarF0.isNull(iP21) ? null : jjdVarF0.L(iP21);
                int i8 = iP22;
                String strL11 = jjdVarF0.isNull(i8) ? null : jjdVarF0.L(i8);
                iP22 = i8;
                int i9 = iP23;
                String strL12 = jjdVarF0.isNull(i9) ? null : jjdVarF0.L(i9);
                iP23 = i9;
                int i10 = iP24;
                String strL13 = jjdVarF0.isNull(i10) ? null : jjdVarF0.L(i10);
                iP24 = i10;
                int i11 = iP25;
                long j2 = jjdVarF0.getLong(i11);
                iP25 = i11;
                iP26 = iP26;
                Long l = jjdVarF0.isNull(iP26) ? null : new Long(jjdVarF0.getLong(iP26));
                int i12 = iP27;
                Integer num7 = jjdVarF0.isNull(i12) ? null : new Integer((int) jjdVarF0.getLong(i12));
                int i13 = iP28;
                Double d2 = jjdVarF0.isNull(i13) ? null : new Double(jjdVarF0.getDouble(i13));
                int i14 = iP29;
                int i15 = (int) jjdVarF0.getLong(i14);
                int i16 = iP30;
                String strL14 = jjdVarF0.isNull(i16) ? null : jjdVarF0.L(i16);
                iP29 = i14;
                int i17 = iP31;
                String strL15 = jjdVarF0.isNull(i17) ? null : jjdVarF0.L(i17);
                iP31 = i17;
                int i18 = iP32;
                String strL16 = jjdVarF0.isNull(i18) ? null : jjdVarF0.L(i18);
                iP32 = i18;
                int i19 = iP33;
                int i20 = iP34;
                arrayList.add(new cze(j, strL, num, strL2, num2, strL3, strL4, strL5, num3, strL6, strL7, strL8, strL9, z, z2, num4, d, num5, num6, i7, strL10, strL11, strL12, strL13, j2, l, num7, d2, i15, strL14, strL15, strL16, ((int) jjdVarF0.getLong(i19)) != 0, ((int) jjdVarF0.getLong(i20)) != 0));
                iP3 = i2;
                iP34 = i20;
                iP4 = iP4;
                iP15 = i;
                iP18 = i5;
                iP27 = i12;
                iP28 = i13;
                iP30 = i16;
                iP2 = iP2;
                iP16 = i3;
                iP17 = i4;
                iP33 = i19;
                iP = iP;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object C(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT s.*, MAX(\n            COALESCE(w.watched_count, 0),\n            COALESCE(s.completed_episodes, 0) + s.specials_completed\n        ) as watched_count\n        FROM shows s\n        LEFT JOIN (\n            SELECT show_backend_id, COUNT(*) as watched_count\n            FROM episodes\n            WHERE is_watched = 1\n              AND show_backend_id IN (SELECT backend_id FROM shows WHERE plays > 0)\n            GROUP BY show_backend_id\n        ) w ON w.show_backend_id = s.backend_id\n        WHERE s.plays > 0\n        ORDER BY NULLIF(s.last_watched_at, 'unknown') DESC\n    ");
        try {
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "backend_id");
            int iP3 = dtk.p(jjdVarF0, "tmdb_id");
            int iP4 = dtk.p(jjdVarF0, "imdb_id");
            int iP5 = dtk.p(jjdVarF0, "tvdb_id");
            int iP6 = dtk.p(jjdVarF0, "slug");
            int iP7 = dtk.p(jjdVarF0, "title");
            int iP8 = dtk.p(jjdVarF0, "english_title");
            int iP9 = dtk.p(jjdVarF0, "year");
            int iP10 = dtk.p(jjdVarF0, "first_aired");
            int iP11 = dtk.p(jjdVarF0, "airs_timezone");
            int iP12 = dtk.p(jjdVarF0, "airs_day");
            int iP13 = dtk.p(jjdVarF0, "airs_time");
            int iP14 = dtk.p(jjdVarF0, "is_in_watchlist");
            int iP15 = dtk.p(jjdVarF0, "is_anime");
            int iP16 = dtk.p(jjdVarF0, "user_rating");
            int iP17 = dtk.p(jjdVarF0, "user_rating_precise");
            int iP18 = dtk.p(jjdVarF0, "aired_episodes");
            int iP19 = dtk.p(jjdVarF0, "completed_episodes");
            int iP20 = dtk.p(jjdVarF0, "specials_completed");
            int iP21 = dtk.p(jjdVarF0, "last_watched_at");
            int iP22 = dtk.p(jjdVarF0, "watchlisted_at");
            int iP23 = dtk.p(jjdVarF0, "rated_at");
            int iP24 = dtk.p(jjdVarF0, "backend_last_updated_at");
            int iP25 = dtk.p(jjdVarF0, "updated_at");
            int iP26 = dtk.p(jjdVarF0, "metadata_refreshed_at");
            int iP27 = dtk.p(jjdVarF0, "runtime");
            int iP28 = dtk.p(jjdVarF0, "rating");
            int iP29 = dtk.p(jjdVarF0, "plays");
            int iP30 = dtk.p(jjdVarF0, "status");
            int iP31 = dtk.p(jjdVarF0, "anime_type");
            int iP32 = dtk.p(jjdVarF0, "external_ids_json");
            int iP33 = dtk.p(jjdVarF0, "watchlist_remote_confirmed");
            int iP34 = dtk.p(jjdVarF0, "rating_remote_confirmed");
            int iP35 = dtk.p(jjdVarF0, "watched_count");
            int i = iP14;
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                int i2 = iP13;
                ArrayList arrayList2 = arrayList;
                int i3 = (int) jjdVarF0.getLong(iP35);
                long j = jjdVarF0.getLong(iP);
                String strL = jjdVarF0.L(iP2);
                Integer num = jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3));
                String strL2 = jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4);
                Integer num2 = jjdVarF0.isNull(iP5) ? null : new Integer((int) jjdVarF0.getLong(iP5));
                String strL3 = jjdVarF0.isNull(iP6) ? null : jjdVarF0.L(iP6);
                String strL4 = jjdVarF0.L(iP7);
                String strL5 = jjdVarF0.isNull(iP8) ? null : jjdVarF0.L(iP8);
                Integer num3 = jjdVarF0.isNull(iP9) ? null : new Integer((int) jjdVarF0.getLong(iP9));
                String strL6 = jjdVarF0.isNull(iP10) ? null : jjdVarF0.L(iP10);
                String strL7 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                String strL8 = jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12);
                String strL9 = jjdVarF0.isNull(i2) ? null : jjdVarF0.L(i2);
                int i4 = iP3;
                int i5 = i;
                int i6 = iP2;
                boolean z = true;
                boolean z2 = ((int) jjdVarF0.getLong(i5)) != 0;
                int i7 = iP15;
                int i8 = iP4;
                if (((int) jjdVarF0.getLong(i7)) == 0) {
                    z = false;
                }
                int i9 = iP16;
                Integer num4 = jjdVarF0.isNull(i9) ? null : new Integer((int) jjdVarF0.getLong(i9));
                int i10 = iP17;
                Double d = jjdVarF0.isNull(i10) ? null : new Double(jjdVarF0.getDouble(i10));
                int i11 = iP18;
                Integer num5 = jjdVarF0.isNull(i11) ? null : new Integer((int) jjdVarF0.getLong(i11));
                int i12 = iP19;
                Integer num6 = jjdVarF0.isNull(i12) ? null : new Integer((int) jjdVarF0.getLong(i12));
                int i13 = iP20;
                int i14 = (int) jjdVarF0.getLong(i13);
                int i15 = iP21;
                String strL10 = jjdVarF0.isNull(i15) ? null : jjdVarF0.L(i15);
                Double d2 = d;
                int i16 = iP22;
                String strL11 = jjdVarF0.isNull(i16) ? null : jjdVarF0.L(i16);
                iP22 = i16;
                int i17 = iP23;
                String strL12 = jjdVarF0.isNull(i17) ? null : jjdVarF0.L(i17);
                iP23 = i17;
                int i18 = iP24;
                String strL13 = jjdVarF0.isNull(i18) ? null : jjdVarF0.L(i18);
                iP24 = i18;
                int i19 = iP25;
                long j2 = jjdVarF0.getLong(i19);
                iP25 = i19;
                int i20 = iP26;
                Long l = jjdVarF0.isNull(i20) ? null : new Long(jjdVarF0.getLong(i20));
                int i21 = iP27;
                Integer num7 = jjdVarF0.isNull(i21) ? null : new Integer((int) jjdVarF0.getLong(i21));
                int i22 = iP28;
                Double d3 = jjdVarF0.isNull(i22) ? null : new Double(jjdVarF0.getDouble(i22));
                int i23 = iP29;
                int i24 = (int) jjdVarF0.getLong(i23);
                int i25 = iP30;
                String strL14 = jjdVarF0.isNull(i25) ? null : jjdVarF0.L(i25);
                iP29 = i23;
                int i26 = iP31;
                String strL15 = jjdVarF0.isNull(i26) ? null : jjdVarF0.L(i26);
                iP31 = i26;
                int i27 = iP32;
                String strL16 = jjdVarF0.isNull(i27) ? null : jjdVarF0.L(i27);
                iP32 = i27;
                int i28 = iP33;
                int i29 = iP34;
                arrayList2.add(new fse(new cze(j, strL, num, strL2, num2, strL3, strL4, strL5, num3, strL6, strL7, strL8, strL9, z2, z, num4, d2, num5, num6, i14, strL10, strL11, strL12, strL13, j2, l, num7, d3, i24, strL14, strL15, strL16, ((int) jjdVarF0.getLong(i28)) != 0, ((int) jjdVarF0.getLong(i29)) != 0), i3));
                iP4 = i8;
                iP34 = i29;
                iP13 = i2;
                iP15 = i7;
                iP17 = i10;
                iP19 = i12;
                iP21 = i15;
                iP20 = i13;
                iP27 = i21;
                iP28 = i22;
                iP30 = i25;
                iP2 = i6;
                iP26 = i20;
                iP33 = i28;
                arrayList = arrayList2;
                iP18 = i11;
                i = i5;
                iP3 = i4;
                iP35 = iP35;
                iP = iP;
                iP5 = iP5;
                iP16 = i9;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object E(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT s.*, MAX(\n            COALESCE(w.watched_count, 0),\n            COALESCE(s.completed_episodes, 0) + s.specials_completed\n        ) as watched_count\n        FROM shows s\n        LEFT JOIN hidden_items h ON s.backend_id = h.backend_id\n            AND h.section IN ('CALENDAR', 'DROPPED')\n            AND h.media_type = 'SHOW'\n        LEFT JOIN (\n            SELECT show_backend_id, COUNT(*) as watched_count\n            FROM episodes\n            WHERE is_watched = 1\n              AND show_backend_id IN (SELECT backend_id FROM shows WHERE plays > 0)\n            GROUP BY show_backend_id\n        ) w ON w.show_backend_id = s.backend_id\n        WHERE s.plays > 0\n        AND h.backend_id IS NULL\n        ORDER BY NULLIF(s.last_watched_at, 'unknown') DESC\n    ");
        try {
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "backend_id");
            int iP3 = dtk.p(jjdVarF0, "tmdb_id");
            int iP4 = dtk.p(jjdVarF0, "imdb_id");
            int iP5 = dtk.p(jjdVarF0, "tvdb_id");
            int iP6 = dtk.p(jjdVarF0, "slug");
            int iP7 = dtk.p(jjdVarF0, "title");
            int iP8 = dtk.p(jjdVarF0, "english_title");
            int iP9 = dtk.p(jjdVarF0, "year");
            int iP10 = dtk.p(jjdVarF0, "first_aired");
            int iP11 = dtk.p(jjdVarF0, "airs_timezone");
            int iP12 = dtk.p(jjdVarF0, "airs_day");
            int iP13 = dtk.p(jjdVarF0, "airs_time");
            int iP14 = dtk.p(jjdVarF0, "is_in_watchlist");
            int iP15 = dtk.p(jjdVarF0, "is_anime");
            int iP16 = dtk.p(jjdVarF0, "user_rating");
            int iP17 = dtk.p(jjdVarF0, "user_rating_precise");
            int iP18 = dtk.p(jjdVarF0, "aired_episodes");
            int iP19 = dtk.p(jjdVarF0, "completed_episodes");
            int iP20 = dtk.p(jjdVarF0, "specials_completed");
            int iP21 = dtk.p(jjdVarF0, "last_watched_at");
            int iP22 = dtk.p(jjdVarF0, "watchlisted_at");
            int iP23 = dtk.p(jjdVarF0, "rated_at");
            int iP24 = dtk.p(jjdVarF0, "backend_last_updated_at");
            int iP25 = dtk.p(jjdVarF0, "updated_at");
            int iP26 = dtk.p(jjdVarF0, "metadata_refreshed_at");
            int iP27 = dtk.p(jjdVarF0, "runtime");
            int iP28 = dtk.p(jjdVarF0, "rating");
            int iP29 = dtk.p(jjdVarF0, "plays");
            int iP30 = dtk.p(jjdVarF0, "status");
            int iP31 = dtk.p(jjdVarF0, "anime_type");
            int iP32 = dtk.p(jjdVarF0, "external_ids_json");
            int iP33 = dtk.p(jjdVarF0, "watchlist_remote_confirmed");
            int iP34 = dtk.p(jjdVarF0, "rating_remote_confirmed");
            int iP35 = dtk.p(jjdVarF0, "watched_count");
            int i = iP14;
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                int i2 = iP13;
                ArrayList arrayList2 = arrayList;
                int i3 = (int) jjdVarF0.getLong(iP35);
                long j = jjdVarF0.getLong(iP);
                String strL = jjdVarF0.L(iP2);
                Integer num = jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3));
                String strL2 = jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4);
                Integer num2 = jjdVarF0.isNull(iP5) ? null : new Integer((int) jjdVarF0.getLong(iP5));
                String strL3 = jjdVarF0.isNull(iP6) ? null : jjdVarF0.L(iP6);
                String strL4 = jjdVarF0.L(iP7);
                String strL5 = jjdVarF0.isNull(iP8) ? null : jjdVarF0.L(iP8);
                Integer num3 = jjdVarF0.isNull(iP9) ? null : new Integer((int) jjdVarF0.getLong(iP9));
                String strL6 = jjdVarF0.isNull(iP10) ? null : jjdVarF0.L(iP10);
                String strL7 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                String strL8 = jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12);
                String strL9 = jjdVarF0.isNull(i2) ? null : jjdVarF0.L(i2);
                int i4 = iP3;
                int i5 = i;
                int i6 = iP2;
                boolean z = true;
                boolean z2 = ((int) jjdVarF0.getLong(i5)) != 0;
                int i7 = iP15;
                int i8 = iP4;
                if (((int) jjdVarF0.getLong(i7)) == 0) {
                    z = false;
                }
                int i9 = iP16;
                Integer num4 = jjdVarF0.isNull(i9) ? null : new Integer((int) jjdVarF0.getLong(i9));
                int i10 = iP17;
                Double d = jjdVarF0.isNull(i10) ? null : new Double(jjdVarF0.getDouble(i10));
                int i11 = iP18;
                Integer num5 = jjdVarF0.isNull(i11) ? null : new Integer((int) jjdVarF0.getLong(i11));
                int i12 = iP19;
                Integer num6 = jjdVarF0.isNull(i12) ? null : new Integer((int) jjdVarF0.getLong(i12));
                int i13 = iP20;
                int i14 = (int) jjdVarF0.getLong(i13);
                int i15 = iP21;
                String strL10 = jjdVarF0.isNull(i15) ? null : jjdVarF0.L(i15);
                Double d2 = d;
                int i16 = iP22;
                String strL11 = jjdVarF0.isNull(i16) ? null : jjdVarF0.L(i16);
                iP22 = i16;
                int i17 = iP23;
                String strL12 = jjdVarF0.isNull(i17) ? null : jjdVarF0.L(i17);
                iP23 = i17;
                int i18 = iP24;
                String strL13 = jjdVarF0.isNull(i18) ? null : jjdVarF0.L(i18);
                iP24 = i18;
                int i19 = iP25;
                long j2 = jjdVarF0.getLong(i19);
                iP25 = i19;
                int i20 = iP26;
                Long l = jjdVarF0.isNull(i20) ? null : new Long(jjdVarF0.getLong(i20));
                int i21 = iP27;
                Integer num7 = jjdVarF0.isNull(i21) ? null : new Integer((int) jjdVarF0.getLong(i21));
                int i22 = iP28;
                Double d3 = jjdVarF0.isNull(i22) ? null : new Double(jjdVarF0.getDouble(i22));
                int i23 = iP29;
                int i24 = (int) jjdVarF0.getLong(i23);
                int i25 = iP30;
                String strL14 = jjdVarF0.isNull(i25) ? null : jjdVarF0.L(i25);
                iP29 = i23;
                int i26 = iP31;
                String strL15 = jjdVarF0.isNull(i26) ? null : jjdVarF0.L(i26);
                iP31 = i26;
                int i27 = iP32;
                String strL16 = jjdVarF0.isNull(i27) ? null : jjdVarF0.L(i27);
                iP32 = i27;
                int i28 = iP33;
                int i29 = iP34;
                arrayList2.add(new fse(new cze(j, strL, num, strL2, num2, strL3, strL4, strL5, num3, strL6, strL7, strL8, strL9, z2, z, num4, d2, num5, num6, i14, strL10, strL11, strL12, strL13, j2, l, num7, d3, i24, strL14, strL15, strL16, ((int) jjdVarF0.getLong(i28)) != 0, ((int) jjdVarF0.getLong(i29)) != 0), i3));
                iP4 = i8;
                iP34 = i29;
                iP13 = i2;
                iP15 = i7;
                iP17 = i10;
                iP19 = i12;
                iP21 = i15;
                iP20 = i13;
                iP27 = i21;
                iP28 = i22;
                iP30 = i25;
                iP2 = i6;
                iP26 = i20;
                iP33 = i28;
                arrayList = arrayList2;
                iP18 = i11;
                i = i5;
                iP3 = i4;
                iP35 = iP35;
                iP = iP;
                iP5 = iP5;
                iP16 = i9;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object F(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT * FROM smart_lists\n        ORDER BY CASE WHEN backend_id IS NULL THEN 1 ELSE 0 END ASC, rank ASC, updated_at DESC\n        ");
        try {
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "local_id");
            int iP3 = dtk.p(jjdVarF0, "backend_id");
            int iP4 = dtk.p(jjdVarF0, "rank");
            int iP5 = dtk.p(jjdVarF0, "name");
            int iP6 = dtk.p(jjdVarF0, "source");
            int iP7 = dtk.p(jjdVarF0, "media_type");
            int iP8 = dtk.p(jjdVarF0, "filters");
            int iP9 = dtk.p(jjdVarF0, "privacy");
            int iP10 = dtk.p(jjdVarF0, "updated_at");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new jwf(jjdVarF0.getLong(iP), jjdVarF0.L(iP2), jjdVarF0.isNull(iP3) ? null : jjdVarF0.L(iP3), (int) jjdVarF0.getLong(iP4), jjdVarF0.L(iP5), jjdVarF0.L(iP6), jjdVarF0.L(iP7), jjdVarF0.L(iP8), jjdVarF0.L(iP9), jjdVarF0.L(iP10)));
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object G(Object obj) {
        t3a t3aVar = (t3a) this.x;
        d26.N(obj);
        qpb qpbVar = qwf.d;
        Boolean bool = Boolean.FALSE;
        t3aVar.e(qpbVar, bool);
        t3aVar.e(qwf.e, bool);
        t3aVar.e(qwf.f, bool);
        t3aVar.e(qwf.g, bool);
        t3aVar.e(qwf.h, bool);
        return woi.a;
    }

    private final Object H(Object obj) {
        t3a t3aVar = (t3a) this.x;
        d26.N(obj);
        t3aVar.e(bjg.r, Boolean.TRUE);
        return woi.a;
    }

    private final Object I(Object obj) {
        t3a t3aVar = (t3a) this.x;
        d26.N(obj);
        t3aVar.e(bjg.s, Boolean.TRUE);
        return woi.a;
    }

    private final Object J(Object obj) {
        t3a t3aVar = (t3a) this.x;
        d26.N(obj);
        qpb qpbVar = bjg.w;
        Boolean bool = Boolean.TRUE;
        t3aVar.e(qpbVar, bool);
        t3aVar.e(bjg.x, bool);
        return woi.a;
    }

    private final Object K(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("DELETE FROM sync_metadata");
        try {
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object L(Object obj) {
        int i;
        t3a t3aVar = (t3a) this.x;
        d26.N(obj);
        Set setKeySet = t3aVar.a().keySet();
        ArrayList arrayList = new ArrayList();
        Iterator it = setKeySet.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (edg.E0(((qpb) next).a, "refresh_ckpt_", false)) {
                arrayList.add(next);
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            t3aVar.d((qpb) obj2);
        }
        t3aVar.e(zsg.v, Boolean.TRUE);
        return woi.a;
    }

    private final Object M(Object obj) {
        t3a t3aVar = (t3a) this.x;
        d26.N(obj);
        t3aVar.e(zsg.C, Boolean.TRUE);
        return woi.a;
    }

    private final Object N(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT COUNT(*) FROM sync_queue WHERE operation_type NOT IN ('CREATE_SAVED_FILTER', 'UPDATE_SAVED_FILTER', 'DELETE_SAVED_FILTER')");
        try {
            return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object O(Object obj) {
        t3a t3aVar = (t3a) this.x;
        d26.N(obj);
        t3aVar.d(l7h.i);
        ws4 ws4Var = wv0.z;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        while (g2VarE.hasNext()) {
            wv0 wv0Var = (wv0) g2VarE.next();
            qpb qpbVar = l7h.h;
            t3aVar.d(s06.d(wv0Var));
        }
        return woi.a;
    }

    private final Object z(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT s.*, MAX(\n            COALESCE(w.watched_count, 0),\n            COALESCE(s.completed_episodes, 0) + s.specials_completed\n        ) as watched_count\n        FROM shows s\n        LEFT JOIN (\n            SELECT show_backend_id, COUNT(*) as watched_count\n            FROM episodes\n            WHERE is_watched = 1\n              AND show_backend_id IN (SELECT backend_id FROM shows WHERE plays > 0)\n            GROUP BY show_backend_id\n        ) w ON w.show_backend_id = s.backend_id\n        WHERE s.plays > 0\n        ORDER BY NULLIF(s.last_watched_at, 'unknown') DESC\n    ");
        try {
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "backend_id");
            int iP3 = dtk.p(jjdVarF0, "tmdb_id");
            int iP4 = dtk.p(jjdVarF0, "imdb_id");
            int iP5 = dtk.p(jjdVarF0, "tvdb_id");
            int iP6 = dtk.p(jjdVarF0, "slug");
            int iP7 = dtk.p(jjdVarF0, "title");
            int iP8 = dtk.p(jjdVarF0, "english_title");
            int iP9 = dtk.p(jjdVarF0, "year");
            int iP10 = dtk.p(jjdVarF0, "first_aired");
            int iP11 = dtk.p(jjdVarF0, "airs_timezone");
            int iP12 = dtk.p(jjdVarF0, "airs_day");
            int iP13 = dtk.p(jjdVarF0, "airs_time");
            int iP14 = dtk.p(jjdVarF0, "is_in_watchlist");
            int iP15 = dtk.p(jjdVarF0, "is_anime");
            int iP16 = dtk.p(jjdVarF0, "user_rating");
            int iP17 = dtk.p(jjdVarF0, "user_rating_precise");
            int iP18 = dtk.p(jjdVarF0, "aired_episodes");
            int iP19 = dtk.p(jjdVarF0, "completed_episodes");
            int iP20 = dtk.p(jjdVarF0, "specials_completed");
            int iP21 = dtk.p(jjdVarF0, "last_watched_at");
            int iP22 = dtk.p(jjdVarF0, "watchlisted_at");
            int iP23 = dtk.p(jjdVarF0, "rated_at");
            int iP24 = dtk.p(jjdVarF0, "backend_last_updated_at");
            int iP25 = dtk.p(jjdVarF0, "updated_at");
            int iP26 = dtk.p(jjdVarF0, "metadata_refreshed_at");
            int iP27 = dtk.p(jjdVarF0, "runtime");
            int iP28 = dtk.p(jjdVarF0, "rating");
            int iP29 = dtk.p(jjdVarF0, "plays");
            int iP30 = dtk.p(jjdVarF0, "status");
            int iP31 = dtk.p(jjdVarF0, "anime_type");
            int iP32 = dtk.p(jjdVarF0, "external_ids_json");
            int iP33 = dtk.p(jjdVarF0, "watchlist_remote_confirmed");
            int iP34 = dtk.p(jjdVarF0, "rating_remote_confirmed");
            int iP35 = dtk.p(jjdVarF0, "watched_count");
            int i = iP14;
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                int i2 = iP13;
                ArrayList arrayList2 = arrayList;
                int i3 = (int) jjdVarF0.getLong(iP35);
                long j = jjdVarF0.getLong(iP);
                String strL = jjdVarF0.L(iP2);
                Integer num = jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3));
                String strL2 = jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4);
                Integer num2 = jjdVarF0.isNull(iP5) ? null : new Integer((int) jjdVarF0.getLong(iP5));
                String strL3 = jjdVarF0.isNull(iP6) ? null : jjdVarF0.L(iP6);
                String strL4 = jjdVarF0.L(iP7);
                String strL5 = jjdVarF0.isNull(iP8) ? null : jjdVarF0.L(iP8);
                Integer num3 = jjdVarF0.isNull(iP9) ? null : new Integer((int) jjdVarF0.getLong(iP9));
                String strL6 = jjdVarF0.isNull(iP10) ? null : jjdVarF0.L(iP10);
                String strL7 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                String strL8 = jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12);
                String strL9 = jjdVarF0.isNull(i2) ? null : jjdVarF0.L(i2);
                int i4 = iP3;
                int i5 = i;
                int i6 = iP2;
                boolean z = true;
                boolean z2 = ((int) jjdVarF0.getLong(i5)) != 0;
                int i7 = iP15;
                int i8 = iP4;
                if (((int) jjdVarF0.getLong(i7)) == 0) {
                    z = false;
                }
                int i9 = iP16;
                Integer num4 = jjdVarF0.isNull(i9) ? null : new Integer((int) jjdVarF0.getLong(i9));
                int i10 = iP17;
                Double d = jjdVarF0.isNull(i10) ? null : new Double(jjdVarF0.getDouble(i10));
                int i11 = iP18;
                Integer num5 = jjdVarF0.isNull(i11) ? null : new Integer((int) jjdVarF0.getLong(i11));
                int i12 = iP19;
                Integer num6 = jjdVarF0.isNull(i12) ? null : new Integer((int) jjdVarF0.getLong(i12));
                int i13 = iP20;
                int i14 = (int) jjdVarF0.getLong(i13);
                int i15 = iP21;
                String strL10 = jjdVarF0.isNull(i15) ? null : jjdVarF0.L(i15);
                Double d2 = d;
                int i16 = iP22;
                String strL11 = jjdVarF0.isNull(i16) ? null : jjdVarF0.L(i16);
                iP22 = i16;
                int i17 = iP23;
                String strL12 = jjdVarF0.isNull(i17) ? null : jjdVarF0.L(i17);
                iP23 = i17;
                int i18 = iP24;
                String strL13 = jjdVarF0.isNull(i18) ? null : jjdVarF0.L(i18);
                iP24 = i18;
                int i19 = iP25;
                long j2 = jjdVarF0.getLong(i19);
                iP25 = i19;
                int i20 = iP26;
                Long l = jjdVarF0.isNull(i20) ? null : new Long(jjdVarF0.getLong(i20));
                int i21 = iP27;
                Integer num7 = jjdVarF0.isNull(i21) ? null : new Integer((int) jjdVarF0.getLong(i21));
                int i22 = iP28;
                Double d3 = jjdVarF0.isNull(i22) ? null : new Double(jjdVarF0.getDouble(i22));
                int i23 = iP29;
                int i24 = (int) jjdVarF0.getLong(i23);
                int i25 = iP30;
                String strL14 = jjdVarF0.isNull(i25) ? null : jjdVarF0.L(i25);
                iP29 = i23;
                int i26 = iP31;
                String strL15 = jjdVarF0.isNull(i26) ? null : jjdVarF0.L(i26);
                iP31 = i26;
                int i27 = iP32;
                String strL16 = jjdVarF0.isNull(i27) ? null : jjdVarF0.L(i27);
                iP32 = i27;
                int i28 = iP33;
                int i29 = iP34;
                arrayList2.add(new fse(new cze(j, strL, num, strL2, num2, strL3, strL4, strL5, num3, strL6, strL7, strL8, strL9, z2, z, num4, d2, num5, num6, i14, strL10, strL11, strL12, strL13, j2, l, num7, d3, i24, strL14, strL15, strL16, ((int) jjdVarF0.getLong(i28)) != 0, ((int) jjdVarF0.getLong(i29)) != 0), i3));
                iP4 = i8;
                iP34 = i29;
                iP13 = i2;
                iP15 = i7;
                iP17 = i10;
                iP19 = i12;
                iP21 = i15;
                iP20 = i13;
                iP27 = i21;
                iP28 = i22;
                iP30 = i25;
                iP2 = i6;
                iP26 = i20;
                iP33 = i28;
                arrayList = arrayList2;
                iP18 = i11;
                i = i5;
                iP3 = i4;
                iP35 = iP35;
                iP = iP;
                iP5 = iP5;
                iP16 = i9;
            }
            return arrayList;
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
                ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 2:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 3:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 4:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 5:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 6:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 7:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 8:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 9:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 10:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 11:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 12:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 14:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 15:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 16:
                ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 17:
                return ((pse) v((ja3) obj2, (nxe) obj)).x(woiVar);
            case 18:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 19:
                ((pse) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 20:
                ((pse) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 21:
                ((pse) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 22:
                ((pse) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 23:
                ((pse) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 24:
                ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 25:
                ((pse) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 26:
                ((pse) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 27:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 28:
                ((pse) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            default:
                return ((pse) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                pse pseVar = new pse(2, ja3Var, (byte) 0);
                pseVar.x = obj;
                return pseVar;
            case 1:
                pse pseVar2 = new pse(2, ja3Var, (byte) 1);
                pseVar2.x = obj;
                return pseVar2;
            case 2:
                pse pseVar3 = new pse(2, ja3Var, (byte) 2);
                pseVar3.x = obj;
                return pseVar3;
            case 3:
                pse pseVar4 = new pse(2, ja3Var, (byte) 3);
                pseVar4.x = obj;
                return pseVar4;
            case 4:
                pse pseVar5 = new pse(2, ja3Var, (byte) 4);
                pseVar5.x = obj;
                return pseVar5;
            case 5:
                pse pseVar6 = new pse(2, ja3Var, (byte) 5);
                pseVar6.x = obj;
                return pseVar6;
            case 6:
                pse pseVar7 = new pse(2, ja3Var, (byte) 6);
                pseVar7.x = obj;
                return pseVar7;
            case 7:
                pse pseVar8 = new pse(2, ja3Var, (byte) 7);
                pseVar8.x = obj;
                return pseVar8;
            case 8:
                pse pseVar9 = new pse(2, ja3Var, (byte) 8);
                pseVar9.x = obj;
                return pseVar9;
            case 9:
                pse pseVar10 = new pse(2, ja3Var, (byte) 9);
                pseVar10.x = obj;
                return pseVar10;
            case 10:
                pse pseVar11 = new pse(2, ja3Var, (byte) 10);
                pseVar11.x = obj;
                return pseVar11;
            case 11:
                pse pseVar12 = new pse(2, ja3Var, (byte) 11);
                pseVar12.x = obj;
                return pseVar12;
            case 12:
                pse pseVar13 = new pse(2, ja3Var, (byte) 12);
                pseVar13.x = obj;
                return pseVar13;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                pse pseVar14 = new pse(2, ja3Var, (byte) 13);
                pseVar14.x = obj;
                return pseVar14;
            case 14:
                pse pseVar15 = new pse(2, ja3Var, (byte) 14);
                pseVar15.x = obj;
                return pseVar15;
            case 15:
                pse pseVar16 = new pse(2, ja3Var, (byte) 15);
                pseVar16.x = obj;
                return pseVar16;
            case 16:
                pse pseVar17 = new pse(2, ja3Var, (byte) 16);
                pseVar17.x = obj;
                return pseVar17;
            case 17:
                pse pseVar18 = new pse(2, ja3Var, (byte) 17);
                pseVar18.x = obj;
                return pseVar18;
            case 18:
                pse pseVar19 = new pse(2, ja3Var, (byte) 18);
                pseVar19.x = obj;
                return pseVar19;
            case 19:
                pse pseVar20 = new pse(2, ja3Var, (byte) 19);
                pseVar20.x = obj;
                return pseVar20;
            case 20:
                pse pseVar21 = new pse(2, ja3Var, (byte) 20);
                pseVar21.x = obj;
                return pseVar21;
            case 21:
                pse pseVar22 = new pse(2, ja3Var, (byte) 21);
                pseVar22.x = obj;
                return pseVar22;
            case 22:
                pse pseVar23 = new pse(2, ja3Var, (byte) 22);
                pseVar23.x = obj;
                return pseVar23;
            case 23:
                pse pseVar24 = new pse(2, ja3Var, (byte) 23);
                pseVar24.x = obj;
                return pseVar24;
            case 24:
                pse pseVar25 = new pse(2, ja3Var, (byte) 24);
                pseVar25.x = obj;
                return pseVar25;
            case 25:
                pse pseVar26 = new pse(2, ja3Var, (byte) 25);
                pseVar26.x = obj;
                return pseVar26;
            case 26:
                pse pseVar27 = new pse(2, ja3Var, (byte) 26);
                pseVar27.x = obj;
                return pseVar27;
            case 27:
                pse pseVar28 = new pse(2, ja3Var, (byte) 27);
                pseVar28.x = obj;
                return pseVar28;
            case 28:
                pse pseVar29 = new pse(2, ja3Var, (byte) 28);
                pseVar29.x = obj;
                return pseVar29;
            default:
                pse pseVar30 = new pse(2, ja3Var, (byte) 29);
                pseVar30.x = obj;
                return pseVar30;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 1;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("UPDATE shows SET rating_remote_confirmed = 1 WHERE user_rating IS NOT NULL");
                try {
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("UPDATE shows SET watchlist_remote_confirmed = 1 WHERE is_in_watchlist = 1");
                try {
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("SELECT * FROM shows");
                try {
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
                        long j = jjdVarF2.getLong(iP);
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
                        int i2 = iP13;
                        String strL9 = jjdVarF2.isNull(i2) ? null : jjdVarF2.L(i2);
                        int i3 = iP;
                        int i4 = iP14;
                        int i5 = iP4;
                        boolean z = ((int) jjdVarF2.getLong(i4)) != 0;
                        int i6 = iP15;
                        int i7 = iP3;
                        boolean z2 = ((int) jjdVarF2.getLong(i6)) != 0;
                        int i8 = iP16;
                        Integer num4 = jjdVarF2.isNull(i8) ? null : new Integer((int) jjdVarF2.getLong(i8));
                        int i9 = iP17;
                        Double d = jjdVarF2.isNull(i9) ? null : new Double(jjdVarF2.getDouble(i9));
                        int i10 = iP18;
                        Integer num5 = jjdVarF2.isNull(i10) ? null : new Integer((int) jjdVarF2.getLong(i10));
                        int i11 = iP19;
                        Integer num6 = jjdVarF2.isNull(i11) ? null : new Integer((int) jjdVarF2.getLong(i11));
                        iP19 = i11;
                        iP20 = iP20;
                        int i12 = (int) jjdVarF2.getLong(iP20);
                        iP21 = iP21;
                        String strL10 = jjdVarF2.isNull(iP21) ? null : jjdVarF2.L(iP21);
                        int i13 = iP22;
                        String strL11 = jjdVarF2.isNull(i13) ? null : jjdVarF2.L(i13);
                        iP22 = i13;
                        int i14 = iP23;
                        String strL12 = jjdVarF2.isNull(i14) ? null : jjdVarF2.L(i14);
                        iP23 = i14;
                        int i15 = iP24;
                        String strL13 = jjdVarF2.isNull(i15) ? null : jjdVarF2.L(i15);
                        iP24 = i15;
                        int i16 = iP25;
                        long j2 = jjdVarF2.getLong(i16);
                        iP25 = i16;
                        iP26 = iP26;
                        Long l = jjdVarF2.isNull(iP26) ? null : new Long(jjdVarF2.getLong(iP26));
                        int i17 = iP27;
                        Integer num7 = jjdVarF2.isNull(i17) ? null : new Integer((int) jjdVarF2.getLong(i17));
                        int i18 = iP28;
                        Double d2 = jjdVarF2.isNull(i18) ? null : new Double(jjdVarF2.getDouble(i18));
                        int i19 = iP29;
                        int i20 = (int) jjdVarF2.getLong(i19);
                        int i21 = iP30;
                        String strL14 = jjdVarF2.isNull(i21) ? null : jjdVarF2.L(i21);
                        iP29 = i19;
                        int i22 = iP31;
                        String strL15 = jjdVarF2.isNull(i22) ? null : jjdVarF2.L(i22);
                        iP31 = i22;
                        iP32 = iP32;
                        int i23 = iP34;
                        arrayList.add(new cze(j, strL, num, strL2, num2, strL3, strL4, strL5, num3, strL6, strL7, strL8, strL9, z, z2, num4, d, num5, num6, i12, strL10, strL11, strL12, strL13, j2, l, num7, d2, i20, strL14, strL15, jjdVarF2.isNull(iP32) ? null : jjdVarF2.L(iP32), ((int) jjdVarF2.getLong(iP33)) != 0, ((int) jjdVarF2.getLong(i23)) != 0));
                        iP13 = i2;
                        iP14 = i4;
                        iP3 = i7;
                        iP2 = iP2;
                        iP34 = i23;
                        iP15 = i6;
                        iP16 = i8;
                        iP18 = i10;
                        iP27 = i17;
                        iP28 = i18;
                        iP30 = i21;
                        iP4 = i5;
                        iP17 = i9;
                        iP33 = iP33;
                        iP = i3;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF2.close();
                }
            case 3:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("SELECT backend_id FROM shows");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        arrayList2.add(jjdVarF3.L(0));
                    }
                    jjdVarF3.close();
                    return arrayList2;
                } catch (Throwable th) {
                    jjdVarF3.close();
                    throw th;
                }
            case 4:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("SELECT backend_id FROM shows WHERE user_rating IS NOT NULL AND rating_remote_confirmed = 1");
                try {
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF4.Z()) {
                        arrayList3.add(jjdVarF4.L(0));
                    }
                    jjdVarF4.close();
                    return arrayList3;
                } catch (Throwable th2) {
                    jjdVarF4.close();
                    throw th2;
                }
            case 5:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0("SELECT backend_id FROM shows WHERE is_in_watchlist = 1 AND watchlist_remote_confirmed = 1");
                try {
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF5.Z()) {
                        arrayList4.add(jjdVarF5.L(0));
                    }
                    jjdVarF5.close();
                    return arrayList4;
                } catch (Throwable th3) {
                    jjdVarF5.close();
                    throw th3;
                }
            case 6:
                bjd bjdVar7 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF6 = bjdVar7.f0("SELECT * FROM shows WHERE user_rating IS NOT NULL ORDER BY rated_at DESC");
                try {
                    int iP35 = dtk.p(jjdVarF6, "id");
                    int iP36 = dtk.p(jjdVarF6, "backend_id");
                    int iP37 = dtk.p(jjdVarF6, "tmdb_id");
                    int iP38 = dtk.p(jjdVarF6, "imdb_id");
                    int iP39 = dtk.p(jjdVarF6, "tvdb_id");
                    int iP40 = dtk.p(jjdVarF6, "slug");
                    int iP41 = dtk.p(jjdVarF6, "title");
                    int iP42 = dtk.p(jjdVarF6, "english_title");
                    int iP43 = dtk.p(jjdVarF6, "year");
                    int iP44 = dtk.p(jjdVarF6, "first_aired");
                    int iP45 = dtk.p(jjdVarF6, "airs_timezone");
                    int iP46 = dtk.p(jjdVarF6, "airs_day");
                    int iP47 = dtk.p(jjdVarF6, "airs_time");
                    int iP48 = dtk.p(jjdVarF6, "is_in_watchlist");
                    int iP49 = dtk.p(jjdVarF6, "is_anime");
                    int iP50 = dtk.p(jjdVarF6, "user_rating");
                    int iP51 = dtk.p(jjdVarF6, "user_rating_precise");
                    int iP52 = dtk.p(jjdVarF6, "aired_episodes");
                    int iP53 = dtk.p(jjdVarF6, "completed_episodes");
                    int iP54 = dtk.p(jjdVarF6, "specials_completed");
                    int iP55 = dtk.p(jjdVarF6, "last_watched_at");
                    int iP56 = dtk.p(jjdVarF6, "watchlisted_at");
                    int iP57 = dtk.p(jjdVarF6, "rated_at");
                    int iP58 = dtk.p(jjdVarF6, "backend_last_updated_at");
                    int iP59 = dtk.p(jjdVarF6, "updated_at");
                    int iP60 = dtk.p(jjdVarF6, "metadata_refreshed_at");
                    int iP61 = dtk.p(jjdVarF6, "runtime");
                    int iP62 = dtk.p(jjdVarF6, "rating");
                    int iP63 = dtk.p(jjdVarF6, "plays");
                    int iP64 = dtk.p(jjdVarF6, "status");
                    int iP65 = dtk.p(jjdVarF6, "anime_type");
                    int iP66 = dtk.p(jjdVarF6, "external_ids_json");
                    int iP67 = dtk.p(jjdVarF6, "watchlist_remote_confirmed");
                    int iP68 = dtk.p(jjdVarF6, "rating_remote_confirmed");
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF6.Z()) {
                        long j3 = jjdVarF6.getLong(iP35);
                        String strL16 = jjdVarF6.L(iP36);
                        Integer num8 = jjdVarF6.isNull(iP37) ? null : new Integer((int) jjdVarF6.getLong(iP37));
                        String strL17 = jjdVarF6.isNull(iP38) ? null : jjdVarF6.L(iP38);
                        Integer num9 = jjdVarF6.isNull(iP39) ? null : new Integer((int) jjdVarF6.getLong(iP39));
                        String strL18 = jjdVarF6.isNull(iP40) ? null : jjdVarF6.L(iP40);
                        String strL19 = jjdVarF6.L(iP41);
                        String strL20 = jjdVarF6.isNull(iP42) ? null : jjdVarF6.L(iP42);
                        Integer num10 = jjdVarF6.isNull(iP43) ? null : new Integer((int) jjdVarF6.getLong(iP43));
                        String strL21 = jjdVarF6.isNull(iP44) ? null : jjdVarF6.L(iP44);
                        String strL22 = jjdVarF6.isNull(iP45) ? null : jjdVarF6.L(iP45);
                        String strL23 = jjdVarF6.isNull(iP46) ? null : jjdVarF6.L(iP46);
                        int i24 = iP47;
                        String strL24 = jjdVarF6.isNull(i24) ? null : jjdVarF6.L(i24);
                        int i25 = iP35;
                        int i26 = iP48;
                        int i27 = iP38;
                        boolean z3 = ((int) jjdVarF6.getLong(i26)) != 0;
                        int i28 = iP49;
                        int i29 = iP37;
                        boolean z4 = ((int) jjdVarF6.getLong(i28)) != 0;
                        int i30 = iP50;
                        Integer num11 = jjdVarF6.isNull(i30) ? null : new Integer((int) jjdVarF6.getLong(i30));
                        int i31 = iP51;
                        Double d3 = jjdVarF6.isNull(i31) ? null : new Double(jjdVarF6.getDouble(i31));
                        int i32 = iP52;
                        Integer num12 = jjdVarF6.isNull(i32) ? null : new Integer((int) jjdVarF6.getLong(i32));
                        int i33 = iP53;
                        Integer num13 = jjdVarF6.isNull(i33) ? null : new Integer((int) jjdVarF6.getLong(i33));
                        iP53 = i33;
                        iP54 = iP54;
                        int i34 = (int) jjdVarF6.getLong(iP54);
                        iP55 = iP55;
                        String strL25 = jjdVarF6.isNull(iP55) ? null : jjdVarF6.L(iP55);
                        int i35 = iP56;
                        String strL26 = jjdVarF6.isNull(i35) ? null : jjdVarF6.L(i35);
                        iP56 = i35;
                        int i36 = iP57;
                        String strL27 = jjdVarF6.isNull(i36) ? null : jjdVarF6.L(i36);
                        iP57 = i36;
                        int i37 = iP58;
                        String strL28 = jjdVarF6.isNull(i37) ? null : jjdVarF6.L(i37);
                        iP58 = i37;
                        int i38 = iP59;
                        long j4 = jjdVarF6.getLong(i38);
                        iP59 = i38;
                        iP60 = iP60;
                        Long l2 = jjdVarF6.isNull(iP60) ? null : new Long(jjdVarF6.getLong(iP60));
                        int i39 = iP61;
                        Integer num14 = jjdVarF6.isNull(i39) ? null : new Integer((int) jjdVarF6.getLong(i39));
                        int i40 = iP62;
                        Double d4 = jjdVarF6.isNull(i40) ? null : new Double(jjdVarF6.getDouble(i40));
                        int i41 = iP63;
                        int i42 = (int) jjdVarF6.getLong(i41);
                        int i43 = iP64;
                        String strL29 = jjdVarF6.isNull(i43) ? null : jjdVarF6.L(i43);
                        iP63 = i41;
                        int i44 = iP65;
                        String strL30 = jjdVarF6.isNull(i44) ? null : jjdVarF6.L(i44);
                        iP65 = i44;
                        iP66 = iP66;
                        int i45 = iP68;
                        arrayList5.add(new cze(j3, strL16, num8, strL17, num9, strL18, strL19, strL20, num10, strL21, strL22, strL23, strL24, z3, z4, num11, d3, num12, num13, i34, strL25, strL26, strL27, strL28, j4, l2, num14, d4, i42, strL29, strL30, jjdVarF6.isNull(iP66) ? null : jjdVarF6.L(iP66), ((int) jjdVarF6.getLong(iP67)) != 0, ((int) jjdVarF6.getLong(i45)) != 0));
                        iP47 = i24;
                        iP48 = i26;
                        iP37 = i29;
                        iP36 = iP36;
                        iP68 = i45;
                        iP49 = i28;
                        iP50 = i30;
                        iP52 = i32;
                        iP61 = i39;
                        iP62 = i40;
                        iP64 = i43;
                        iP38 = i27;
                        iP51 = i31;
                        iP67 = iP67;
                        iP35 = i25;
                        break;
                    }
                    return arrayList5;
                } finally {
                    jjdVarF6.close();
                }
            case 7:
                bjd bjdVar8 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF7 = bjdVar8.f0("\n        SELECT backend_id FROM shows\n        WHERE completed_episodes > 0\n        OR backend_id IN (SELECT DISTINCT show_backend_id FROM episodes WHERE is_watched = 1)\n    ");
                try {
                    ArrayList arrayList6 = new ArrayList();
                    while (jjdVarF7.Z()) {
                        arrayList6.add(jjdVarF7.L(0));
                    }
                    jjdVarF7.close();
                    return arrayList6;
                } catch (Throwable th4) {
                    jjdVarF7.close();
                    throw th4;
                }
            case 8:
                return z(obj);
            case 9:
                return A(obj);
            case 10:
                bjd bjdVar9 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF8 = bjdVar9.f0("SELECT tmdb_id, backend_id, title, english_title, is_anime FROM shows WHERE is_in_watchlist = 1 AND tmdb_id IS NOT NULL");
                try {
                    ArrayList arrayList7 = new ArrayList();
                    while (jjdVarF8.Z()) {
                        arrayList7.add(new c8j((int) jjdVarF8.getLong(0), jjdVarF8.L(1), jjdVarF8.L(2), jjdVarF8.isNull(3) ? null : jjdVarF8.L(3), ((int) jjdVarF8.getLong(4)) != 0));
                        break;
                    }
                    return arrayList7;
                } finally {
                    jjdVarF8.close();
                }
            case 11:
                bjd bjdVar10 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF9 = bjdVar10.f0("\n        SELECT DISTINCT s.backend_id FROM shows s\n        WHERE s.is_in_watchlist = 1\n           OR s.completed_episodes > 0\n           OR s.user_rating IS NOT NULL\n           OR s.plays > 0\n           OR s.backend_id IN (SELECT DISTINCT show_backend_id FROM episodes WHERE is_watched = 1)\n           OR EXISTS (SELECT 1 FROM collected_items ci\n                      WHERE ci.backend_id = s.backend_id AND ci.item_media_type = 'SHOW')\n           OR EXISTS (SELECT 1 FROM favourite_items fi\n                      WHERE fi.backend_id = s.backend_id AND fi.item_media_type = 'SHOW')\n           OR EXISTS (SELECT 1 FROM favourite_items fi JOIN seasons fs ON fs.backend_id = fi.backend_id\n                      WHERE fi.item_media_type = 'SEASON' AND fs.show_backend_id = s.backend_id)\n           OR EXISTS (SELECT 1 FROM favourite_items fi JOIN episodes fe ON fe.backend_id = fi.backend_id\n                      WHERE fi.item_media_type = 'EPISODE' AND fe.show_backend_id = s.backend_id)\n           OR EXISTS (SELECT 1 FROM local_list_items lli\n                      WHERE lli.backend_id = s.backend_id AND lli.media_type = 'SHOW')\n");
                try {
                    ArrayList arrayList8 = new ArrayList();
                    while (jjdVarF9.Z()) {
                        arrayList8.add(jjdVarF9.L(0));
                    }
                    jjdVarF9.close();
                    return arrayList8;
                } catch (Throwable th5) {
                    jjdVarF9.close();
                    throw th5;
                }
            case 12:
                return B(obj);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                bjd bjdVar11 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF10 = bjdVar11.f0("\n        SELECT user_rating AS rating, COUNT(*) AS count\n        FROM shows\n        WHERE user_rating IS NOT NULL\n        GROUP BY user_rating\n        ");
                try {
                    ArrayList arrayList9 = new ArrayList();
                    while (jjdVarF10.Z()) {
                        arrayList9.add(new rtc((int) jjdVarF10.getLong(0), (int) jjdVarF10.getLong(i)));
                        i = 1;
                    }
                    jjdVarF10.close();
                    return arrayList9;
                } catch (Throwable th6) {
                    jjdVarF10.close();
                    throw th6;
                }
            case 14:
                return C(obj);
            case 15:
                return E(obj);
            case 16:
                bjd bjdVar12 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF11 = bjdVar12.f0("UPDATE shows SET watchlist_remote_confirmed = 0, rating_remote_confirmed = 0 WHERE watchlist_remote_confirmed = 1 OR rating_remote_confirmed = 1");
                try {
                    jjdVarF11.Z();
                    return woiVar;
                } finally {
                    jjdVarF11.close();
                }
            case 17:
                nxe nxeVar = (nxe) this.x;
                d26.N(obj);
                return Boolean.valueOf(!nxeVar.N);
            case 18:
                return F(obj);
            case 19:
                return G(obj);
            case 20:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                t3aVar.d(bjg.p);
                return woiVar;
            case 21:
                return H(obj);
            case 22:
                return I(obj);
            case 23:
                return J(obj);
            case 24:
                return K(obj);
            case 25:
                return L(obj);
            case 26:
                return M(obj);
            case 27:
                return N(obj);
            case 28:
                return O(obj);
            default:
                bjd bjdVar13 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF12 = bjdVar13.f0("SELECT item_key FROM unsynced_item");
                try {
                    ArrayList arrayList10 = new ArrayList();
                    while (jjdVarF12.Z()) {
                        arrayList10.add(jjdVarF12.L(0));
                    }
                    jjdVarF12.close();
                    return arrayList10;
                } catch (Throwable th7) {
                    jjdVarF12.close();
                    throw th7;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pse(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pse(ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
    }
}
