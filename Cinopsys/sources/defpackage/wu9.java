package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class wu9 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ mv9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wu9(mv9 mv9Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = mv9Var;
    }

    private final Object A(Object obj) throws Exception {
        wu9 wu9Var = this;
        bjd bjdVar = (bjd) wu9Var.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT * FROM movies WHERE watch_state = 'WATCHED' ORDER BY NULLIF(watched_at, 'unknown') DESC");
        try {
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "backend_id");
            int iP3 = dtk.p(jjdVarF0, "tmdb_id");
            int iP4 = dtk.p(jjdVarF0, "imdb_id");
            int iP5 = dtk.p(jjdVarF0, "slug");
            int iP6 = dtk.p(jjdVarF0, "title");
            int iP7 = dtk.p(jjdVarF0, "year");
            int iP8 = dtk.p(jjdVarF0, "watch_state");
            int iP9 = dtk.p(jjdVarF0, "user_rating");
            int iP10 = dtk.p(jjdVarF0, "user_rating_precise");
            int iP11 = dtk.p(jjdVarF0, "watched_at");
            int iP12 = dtk.p(jjdVarF0, "watchlisted_at");
            int iP13 = dtk.p(jjdVarF0, "rated_at");
            int iP14 = dtk.p(jjdVarF0, "updated_at");
            int iP15 = dtk.p(jjdVarF0, "runtime");
            int iP16 = dtk.p(jjdVarF0, "rating");
            int iP17 = dtk.p(jjdVarF0, "release_date");
            int iP18 = dtk.p(jjdVarF0, "metadata_refreshed_at");
            int iP19 = dtk.p(jjdVarF0, "plays");
            int iP20 = dtk.p(jjdVarF0, "watchlist_remote_confirmed");
            int iP21 = dtk.p(jjdVarF0, "rating_remote_confirmed");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                long j = jjdVarF0.getLong(iP);
                String strL = jjdVarF0.L(iP2);
                Integer num = jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3));
                String strL2 = jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4);
                String strL3 = jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5);
                String strL4 = jjdVarF0.L(iP6);
                Integer num2 = jjdVarF0.isNull(iP7) ? null : new Integer((int) jjdVarF0.getLong(iP7));
                String strL5 = jjdVarF0.L(iP8);
                hi2 hi2Var = wu9Var.y.c;
                d3j d3jVarR = hi2.r(strL5);
                Integer num3 = jjdVarF0.isNull(iP9) ? null : new Integer((int) jjdVarF0.getLong(iP9));
                Double d = jjdVarF0.isNull(iP10) ? null : new Double(jjdVarF0.getDouble(iP10));
                String strL6 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                String strL7 = jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12);
                String strL8 = jjdVarF0.isNull(iP13) ? null : jjdVarF0.L(iP13);
                int i = iP14;
                long j2 = jjdVarF0.getLong(i);
                int i2 = iP15;
                Integer num4 = jjdVarF0.isNull(i2) ? null : new Integer((int) jjdVarF0.getLong(i2));
                int i3 = iP16;
                Double d2 = jjdVarF0.isNull(i3) ? null : new Double(jjdVarF0.getDouble(i3));
                int i4 = iP17;
                String strL9 = jjdVarF0.isNull(i4) ? null : jjdVarF0.L(i4);
                int i5 = iP18;
                Long l = jjdVarF0.isNull(i5) ? null : new Long(jjdVarF0.getLong(i5));
                int i6 = iP19;
                int i7 = iP20;
                int i8 = iP21;
                int i9 = iP5;
                arrayList.add(new n0a(j, strL, num, strL2, strL3, strL4, num2, d3jVarR, num3, d, strL6, strL7, strL8, j2, num4, d2, strL9, l, (int) jjdVarF0.getLong(i6), ((int) jjdVarF0.getLong(i7)) != 0, ((int) jjdVarF0.getLong(i8)) != 0));
                iP4 = iP4;
                iP15 = i2;
                iP5 = i9;
                iP = iP;
                iP20 = i7;
                iP21 = i8;
                iP2 = iP2;
                iP3 = iP3;
                iP14 = i;
                iP16 = i3;
                iP17 = i4;
                iP18 = i5;
                iP19 = i6;
                wu9Var = this;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object B(Object obj) throws Exception {
        wu9 wu9Var = this;
        bjd bjdVar = (bjd) wu9Var.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT m.* FROM movies m\n        LEFT JOIN hidden_items h ON m.backend_id = h.backend_id\n            AND h.section IN ('CALENDAR', 'DROPPED')\n            AND h.media_type = 'MOVIE'\n        WHERE m.watch_state = 'WATCHED'\n        AND h.backend_id IS NULL\n        ORDER BY NULLIF(m.watched_at, 'unknown') DESC\n    ");
        try {
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "backend_id");
            int iP3 = dtk.p(jjdVarF0, "tmdb_id");
            int iP4 = dtk.p(jjdVarF0, "imdb_id");
            int iP5 = dtk.p(jjdVarF0, "slug");
            int iP6 = dtk.p(jjdVarF0, "title");
            int iP7 = dtk.p(jjdVarF0, "year");
            int iP8 = dtk.p(jjdVarF0, "watch_state");
            int iP9 = dtk.p(jjdVarF0, "user_rating");
            int iP10 = dtk.p(jjdVarF0, "user_rating_precise");
            int iP11 = dtk.p(jjdVarF0, "watched_at");
            int iP12 = dtk.p(jjdVarF0, "watchlisted_at");
            int iP13 = dtk.p(jjdVarF0, "rated_at");
            int iP14 = dtk.p(jjdVarF0, "updated_at");
            int iP15 = dtk.p(jjdVarF0, "runtime");
            int iP16 = dtk.p(jjdVarF0, "rating");
            int iP17 = dtk.p(jjdVarF0, "release_date");
            int iP18 = dtk.p(jjdVarF0, "metadata_refreshed_at");
            int iP19 = dtk.p(jjdVarF0, "plays");
            int iP20 = dtk.p(jjdVarF0, "watchlist_remote_confirmed");
            int iP21 = dtk.p(jjdVarF0, "rating_remote_confirmed");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                long j = jjdVarF0.getLong(iP);
                String strL = jjdVarF0.L(iP2);
                Integer num = jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3));
                String strL2 = jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4);
                String strL3 = jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5);
                String strL4 = jjdVarF0.L(iP6);
                Integer num2 = jjdVarF0.isNull(iP7) ? null : new Integer((int) jjdVarF0.getLong(iP7));
                String strL5 = jjdVarF0.L(iP8);
                hi2 hi2Var = wu9Var.y.c;
                d3j d3jVarR = hi2.r(strL5);
                Integer num3 = jjdVarF0.isNull(iP9) ? null : new Integer((int) jjdVarF0.getLong(iP9));
                Double d = jjdVarF0.isNull(iP10) ? null : new Double(jjdVarF0.getDouble(iP10));
                String strL6 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                String strL7 = jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12);
                String strL8 = jjdVarF0.isNull(iP13) ? null : jjdVarF0.L(iP13);
                int i = iP14;
                long j2 = jjdVarF0.getLong(i);
                int i2 = iP15;
                Integer num4 = jjdVarF0.isNull(i2) ? null : new Integer((int) jjdVarF0.getLong(i2));
                int i3 = iP16;
                Double d2 = jjdVarF0.isNull(i3) ? null : new Double(jjdVarF0.getDouble(i3));
                int i4 = iP17;
                String strL9 = jjdVarF0.isNull(i4) ? null : jjdVarF0.L(i4);
                int i5 = iP18;
                Long l = jjdVarF0.isNull(i5) ? null : new Long(jjdVarF0.getLong(i5));
                int i6 = iP19;
                int i7 = iP20;
                int i8 = iP21;
                int i9 = iP5;
                arrayList.add(new n0a(j, strL, num, strL2, strL3, strL4, num2, d3jVarR, num3, d, strL6, strL7, strL8, j2, num4, d2, strL9, l, (int) jjdVarF0.getLong(i6), ((int) jjdVarF0.getLong(i7)) != 0, ((int) jjdVarF0.getLong(i8)) != 0));
                iP4 = iP4;
                iP15 = i2;
                iP5 = i9;
                iP = iP;
                iP20 = i7;
                iP21 = i8;
                iP2 = iP2;
                iP3 = iP3;
                iP14 = i;
                iP16 = i3;
                iP17 = i4;
                iP18 = i5;
                iP19 = i6;
                wu9Var = this;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object C(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT\n            m.backend_id AS backendId, m.tmdb_id AS tmdbId, m.title AS title,\n            m.year AS year, m.imdb_id AS imdbId, m.watch_state AS watchState, m.user_rating AS userRating,\n            m.watched_at AS watchedAt, m.watchlisted_at AS watchlistedAt,\n            m.runtime AS runtime, m.rating AS rating, m.release_date AS releaseDate, m.plays AS plays,\n            mc.title AS cachedTitle, mc.poster_url AS posterUrl, mc.fanart_url AS fanartUrl,\n            mc.poster_colors AS posterColors, mc.overview AS overview,\n            mc.certification AS certification, COALESCE((SELECT GROUP_CONCAT(g.genre_name) FROM genres g WHERE g.tmdb_id = m.tmdb_id AND g.media_type = 'movie'), mc.genres) AS genres,\n            mc.runtime AS cachedRuntime, mc.release_date AS cachedReleaseDate,\n            NULL AS regionalReleaseDate\n        FROM movies m\n        LEFT JOIN media_cache mc ON m.backend_id = mc.backend_id AND mc.media_type = 'MOVIE'\n        LEFT JOIN hidden_items h ON m.backend_id = h.backend_id\n            AND h.section = 'CALENDAR' AND h.media_type = 'MOVIE'\n        WHERE m.watch_state = 'WATCHED' AND h.backend_id IS NULL\n        ORDER BY NULLIF(m.watched_at, 'unknown') DESC\n        ");
        try {
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(0);
                Integer num = jjdVarF0.isNull(1) ? null : new Integer((int) jjdVarF0.getLong(1));
                String strL2 = jjdVarF0.L(2);
                Integer num2 = jjdVarF0.isNull(3) ? null : new Integer((int) jjdVarF0.getLong(3));
                String strL3 = jjdVarF0.isNull(4) ? null : jjdVarF0.L(4);
                String strL4 = jjdVarF0.L(5);
                hi2 hi2Var = this.y.c;
                arrayList.add(new s0a(strL, num, strL2, num2, strL3, hi2.r(strL4), jjdVarF0.isNull(6) ? null : new Integer((int) jjdVarF0.getLong(6)), jjdVarF0.isNull(7) ? null : jjdVarF0.L(7), jjdVarF0.isNull(8) ? null : jjdVarF0.L(8), jjdVarF0.isNull(9) ? null : new Integer((int) jjdVarF0.getLong(9)), jjdVarF0.isNull(10) ? null : new Double(jjdVarF0.getDouble(10)), jjdVarF0.isNull(11) ? null : jjdVarF0.L(11), (int) jjdVarF0.getLong(12), jjdVarF0.isNull(13) ? null : jjdVarF0.L(13), jjdVarF0.isNull(14) ? null : jjdVarF0.L(14), jjdVarF0.isNull(15) ? null : jjdVarF0.L(15), jjdVarF0.isNull(16) ? null : jjdVarF0.L(16), jjdVarF0.isNull(17) ? null : jjdVarF0.L(17), jjdVarF0.isNull(18) ? null : jjdVarF0.L(18), jjdVarF0.isNull(19) ? null : jjdVarF0.L(19), jjdVarF0.isNull(20) ? null : new Integer((int) jjdVarF0.getLong(20)), jjdVarF0.isNull(21) ? null : jjdVarF0.L(21), jjdVarF0.isNull(22) ? null : jjdVarF0.L(22)));
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object E(Object obj) throws Exception {
        wu9 wu9Var = this;
        bjd bjdVar = (bjd) wu9Var.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT * FROM movies WHERE watch_state = 'WATCHLIST' ORDER BY watchlisted_at DESC");
        try {
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "backend_id");
            int iP3 = dtk.p(jjdVarF0, "tmdb_id");
            int iP4 = dtk.p(jjdVarF0, "imdb_id");
            int iP5 = dtk.p(jjdVarF0, "slug");
            int iP6 = dtk.p(jjdVarF0, "title");
            int iP7 = dtk.p(jjdVarF0, "year");
            int iP8 = dtk.p(jjdVarF0, "watch_state");
            int iP9 = dtk.p(jjdVarF0, "user_rating");
            int iP10 = dtk.p(jjdVarF0, "user_rating_precise");
            int iP11 = dtk.p(jjdVarF0, "watched_at");
            int iP12 = dtk.p(jjdVarF0, "watchlisted_at");
            int iP13 = dtk.p(jjdVarF0, "rated_at");
            int iP14 = dtk.p(jjdVarF0, "updated_at");
            int iP15 = dtk.p(jjdVarF0, "runtime");
            int iP16 = dtk.p(jjdVarF0, "rating");
            int iP17 = dtk.p(jjdVarF0, "release_date");
            int iP18 = dtk.p(jjdVarF0, "metadata_refreshed_at");
            int iP19 = dtk.p(jjdVarF0, "plays");
            int iP20 = dtk.p(jjdVarF0, "watchlist_remote_confirmed");
            int iP21 = dtk.p(jjdVarF0, "rating_remote_confirmed");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                long j = jjdVarF0.getLong(iP);
                String strL = jjdVarF0.L(iP2);
                Integer num = jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3));
                String strL2 = jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4);
                String strL3 = jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5);
                String strL4 = jjdVarF0.L(iP6);
                Integer num2 = jjdVarF0.isNull(iP7) ? null : new Integer((int) jjdVarF0.getLong(iP7));
                String strL5 = jjdVarF0.L(iP8);
                hi2 hi2Var = wu9Var.y.c;
                d3j d3jVarR = hi2.r(strL5);
                Integer num3 = jjdVarF0.isNull(iP9) ? null : new Integer((int) jjdVarF0.getLong(iP9));
                Double d = jjdVarF0.isNull(iP10) ? null : new Double(jjdVarF0.getDouble(iP10));
                String strL6 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                String strL7 = jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12);
                String strL8 = jjdVarF0.isNull(iP13) ? null : jjdVarF0.L(iP13);
                int i = iP14;
                long j2 = jjdVarF0.getLong(i);
                int i2 = iP15;
                Integer num4 = jjdVarF0.isNull(i2) ? null : new Integer((int) jjdVarF0.getLong(i2));
                int i3 = iP16;
                Double d2 = jjdVarF0.isNull(i3) ? null : new Double(jjdVarF0.getDouble(i3));
                int i4 = iP17;
                String strL9 = jjdVarF0.isNull(i4) ? null : jjdVarF0.L(i4);
                int i5 = iP18;
                Long l = jjdVarF0.isNull(i5) ? null : new Long(jjdVarF0.getLong(i5));
                int i6 = iP19;
                int i7 = iP20;
                int i8 = iP21;
                int i9 = iP5;
                arrayList.add(new n0a(j, strL, num, strL2, strL3, strL4, num2, d3jVarR, num3, d, strL6, strL7, strL8, j2, num4, d2, strL9, l, (int) jjdVarF0.getLong(i6), ((int) jjdVarF0.getLong(i7)) != 0, ((int) jjdVarF0.getLong(i8)) != 0));
                iP4 = iP4;
                iP15 = i2;
                iP5 = i9;
                iP = iP;
                iP20 = i7;
                iP21 = i8;
                iP2 = iP2;
                iP3 = iP3;
                iP14 = i;
                iP16 = i3;
                iP17 = i4;
                iP18 = i5;
                iP19 = i6;
                wu9Var = this;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object z(Object obj) throws Exception {
        wu9 wu9Var = this;
        bjd bjdVar = (bjd) wu9Var.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT * FROM movies WHERE user_rating IS NOT NULL AND rated_at IS NOT NULL ORDER BY rated_at DESC LIMIT ?");
        try {
            jjdVarF0.e(1, 20L);
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "backend_id");
            int iP3 = dtk.p(jjdVarF0, "tmdb_id");
            int iP4 = dtk.p(jjdVarF0, "imdb_id");
            int iP5 = dtk.p(jjdVarF0, "slug");
            int iP6 = dtk.p(jjdVarF0, "title");
            int iP7 = dtk.p(jjdVarF0, "year");
            int iP8 = dtk.p(jjdVarF0, "watch_state");
            int iP9 = dtk.p(jjdVarF0, "user_rating");
            int iP10 = dtk.p(jjdVarF0, "user_rating_precise");
            int iP11 = dtk.p(jjdVarF0, "watched_at");
            int iP12 = dtk.p(jjdVarF0, "watchlisted_at");
            int iP13 = dtk.p(jjdVarF0, "rated_at");
            int iP14 = dtk.p(jjdVarF0, "updated_at");
            int iP15 = dtk.p(jjdVarF0, "runtime");
            int iP16 = dtk.p(jjdVarF0, "rating");
            int iP17 = dtk.p(jjdVarF0, "release_date");
            int iP18 = dtk.p(jjdVarF0, "metadata_refreshed_at");
            int iP19 = dtk.p(jjdVarF0, "plays");
            int iP20 = dtk.p(jjdVarF0, "watchlist_remote_confirmed");
            int iP21 = dtk.p(jjdVarF0, "rating_remote_confirmed");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                long j = jjdVarF0.getLong(iP);
                String strL = jjdVarF0.L(iP2);
                Integer num = jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3));
                String strL2 = jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4);
                String strL3 = jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5);
                String strL4 = jjdVarF0.L(iP6);
                Integer num2 = jjdVarF0.isNull(iP7) ? null : new Integer((int) jjdVarF0.getLong(iP7));
                String strL5 = jjdVarF0.L(iP8);
                hi2 hi2Var = wu9Var.y.c;
                d3j d3jVarR = hi2.r(strL5);
                Integer num3 = jjdVarF0.isNull(iP9) ? null : new Integer((int) jjdVarF0.getLong(iP9));
                Double d = jjdVarF0.isNull(iP10) ? null : new Double(jjdVarF0.getDouble(iP10));
                String strL6 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                String strL7 = jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12);
                String strL8 = jjdVarF0.isNull(iP13) ? null : jjdVarF0.L(iP13);
                int i = iP14;
                long j2 = jjdVarF0.getLong(i);
                iP15 = iP15;
                Integer num4 = jjdVarF0.isNull(iP15) ? null : new Integer((int) jjdVarF0.getLong(iP15));
                int i2 = iP16;
                Double d2 = jjdVarF0.isNull(i2) ? null : new Double(jjdVarF0.getDouble(i2));
                int i3 = iP17;
                String strL9 = jjdVarF0.isNull(i3) ? null : jjdVarF0.L(i3);
                int i4 = iP18;
                Long l = jjdVarF0.isNull(i4) ? null : new Long(jjdVarF0.getLong(i4));
                int i5 = iP19;
                int i6 = iP20;
                int i7 = iP21;
                arrayList = arrayList;
                arrayList.add(new n0a(j, strL, num, strL2, strL3, strL4, num2, d3jVarR, num3, d, strL6, strL7, strL8, j2, num4, d2, strL9, l, (int) jjdVarF0.getLong(i5), ((int) jjdVarF0.getLong(i6)) != 0, ((int) jjdVarF0.getLong(i7)) != 0));
                iP20 = i6;
                iP4 = iP4;
                iP14 = i;
                iP16 = i2;
                iP21 = i7;
                iP3 = iP3;
                iP17 = i3;
                iP18 = i4;
                iP = iP;
                iP2 = iP2;
                iP19 = i5;
                wu9Var = this;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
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
        }
        return ((wu9) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        mv9 mv9Var = this.y;
        switch (b) {
            case 0:
                wu9 wu9Var = new wu9(mv9Var, ja3Var, (byte) 0);
                wu9Var.x = obj;
                return wu9Var;
            case 1:
                wu9 wu9Var2 = new wu9(mv9Var, ja3Var, (byte) 1);
                wu9Var2.x = obj;
                return wu9Var2;
            case 2:
                wu9 wu9Var3 = new wu9(mv9Var, ja3Var, (byte) 2);
                wu9Var3.x = obj;
                return wu9Var3;
            case 3:
                wu9 wu9Var4 = new wu9(mv9Var, ja3Var, (byte) 3);
                wu9Var4.x = obj;
                return wu9Var4;
            case 4:
                wu9 wu9Var5 = new wu9(mv9Var, ja3Var, (byte) 4);
                wu9Var5.x = obj;
                return wu9Var5;
            case 5:
                wu9 wu9Var6 = new wu9(mv9Var, ja3Var, (byte) 5);
                wu9Var6.x = obj;
                return wu9Var6;
            case 6:
                wu9 wu9Var7 = new wu9(mv9Var, ja3Var, (byte) 6);
                wu9Var7.x = obj;
                return wu9Var7;
            case 7:
                wu9 wu9Var8 = new wu9(mv9Var, ja3Var, (byte) 7);
                wu9Var8.x = obj;
                return wu9Var8;
            default:
                wu9 wu9Var9 = new wu9(mv9Var, ja3Var, (byte) 8);
                wu9Var9.x = obj;
                return wu9Var9;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        switch (this.w) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM movies");
                try {
                    int iP = dtk.p(jjdVarF0, "id");
                    int iP2 = dtk.p(jjdVarF0, "backend_id");
                    int iP3 = dtk.p(jjdVarF0, "tmdb_id");
                    int iP4 = dtk.p(jjdVarF0, "imdb_id");
                    int iP5 = dtk.p(jjdVarF0, "slug");
                    int iP6 = dtk.p(jjdVarF0, "title");
                    int iP7 = dtk.p(jjdVarF0, "year");
                    int iP8 = dtk.p(jjdVarF0, "watch_state");
                    int iP9 = dtk.p(jjdVarF0, "user_rating");
                    int iP10 = dtk.p(jjdVarF0, "user_rating_precise");
                    int iP11 = dtk.p(jjdVarF0, "watched_at");
                    int iP12 = dtk.p(jjdVarF0, "watchlisted_at");
                    int iP13 = dtk.p(jjdVarF0, "rated_at");
                    int iP14 = dtk.p(jjdVarF0, "updated_at");
                    int iP15 = dtk.p(jjdVarF0, "runtime");
                    int iP16 = dtk.p(jjdVarF0, "rating");
                    int iP17 = dtk.p(jjdVarF0, "release_date");
                    int iP18 = dtk.p(jjdVarF0, "metadata_refreshed_at");
                    int iP19 = dtk.p(jjdVarF0, "plays");
                    int iP20 = dtk.p(jjdVarF0, "watchlist_remote_confirmed");
                    int iP21 = dtk.p(jjdVarF0, "rating_remote_confirmed");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        long j = jjdVarF0.getLong(iP);
                        String strL = jjdVarF0.L(iP2);
                        Integer num = jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3));
                        String strL2 = jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4);
                        String strL3 = jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5);
                        String strL4 = jjdVarF0.L(iP6);
                        Integer num2 = jjdVarF0.isNull(iP7) ? null : new Integer((int) jjdVarF0.getLong(iP7));
                        d3j d3jVarR = hi2.r(jjdVarF0.L(iP8));
                        Integer num3 = jjdVarF0.isNull(iP9) ? null : new Integer((int) jjdVarF0.getLong(iP9));
                        Double d = jjdVarF0.isNull(iP10) ? null : new Double(jjdVarF0.getDouble(iP10));
                        String strL5 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                        String strL6 = jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12);
                        int i = iP13;
                        String strL7 = jjdVarF0.isNull(i) ? null : jjdVarF0.L(i);
                        iP14 = iP14;
                        long j2 = jjdVarF0.getLong(iP14);
                        int i2 = iP15;
                        Integer num4 = jjdVarF0.isNull(i2) ? null : new Integer((int) jjdVarF0.getLong(i2));
                        int i3 = iP16;
                        Double d2 = jjdVarF0.isNull(i3) ? null : new Double(jjdVarF0.getDouble(i3));
                        iP17 = iP17;
                        String strL8 = jjdVarF0.isNull(iP17) ? null : jjdVarF0.L(iP17);
                        int i4 = iP18;
                        Long l = jjdVarF0.isNull(i4) ? null : new Long(jjdVarF0.getLong(i4));
                        int i5 = iP19;
                        int i6 = (int) jjdVarF0.getLong(i5);
                        int i7 = iP20;
                        int i8 = iP21;
                        arrayList.add(new n0a(j, strL, num, strL2, strL3, strL4, num2, d3jVarR, num3, d, strL5, strL6, strL7, j2, num4, d2, strL8, l, i6, ((int) jjdVarF0.getLong(i7)) != 0, ((int) jjdVarF0.getLong(i8)) != 0));
                        iP20 = i7;
                        iP3 = iP3;
                        iP18 = i4;
                        iP19 = i5;
                        iP5 = iP5;
                        iP4 = iP4;
                        iP21 = i8;
                        iP15 = i2;
                        iP13 = i;
                        iP16 = i3;
                        iP = iP;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("SELECT * FROM movies WHERE user_rating IS NOT NULL ORDER BY rated_at DESC");
                try {
                    int iP22 = dtk.p(jjdVarF1, "id");
                    int iP23 = dtk.p(jjdVarF1, "backend_id");
                    int iP24 = dtk.p(jjdVarF1, "tmdb_id");
                    int iP25 = dtk.p(jjdVarF1, "imdb_id");
                    int iP26 = dtk.p(jjdVarF1, "slug");
                    int iP27 = dtk.p(jjdVarF1, "title");
                    int iP28 = dtk.p(jjdVarF1, "year");
                    int iP29 = dtk.p(jjdVarF1, "watch_state");
                    int iP30 = dtk.p(jjdVarF1, "user_rating");
                    int iP31 = dtk.p(jjdVarF1, "user_rating_precise");
                    int iP32 = dtk.p(jjdVarF1, "watched_at");
                    int iP33 = dtk.p(jjdVarF1, "watchlisted_at");
                    int iP34 = dtk.p(jjdVarF1, "rated_at");
                    int iP35 = dtk.p(jjdVarF1, "updated_at");
                    int iP36 = dtk.p(jjdVarF1, "runtime");
                    int iP37 = dtk.p(jjdVarF1, "rating");
                    int iP38 = dtk.p(jjdVarF1, "release_date");
                    int iP39 = dtk.p(jjdVarF1, "metadata_refreshed_at");
                    int iP40 = dtk.p(jjdVarF1, "plays");
                    int iP41 = dtk.p(jjdVarF1, "watchlist_remote_confirmed");
                    int iP42 = dtk.p(jjdVarF1, "rating_remote_confirmed");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        long j3 = jjdVarF1.getLong(iP22);
                        String strL9 = jjdVarF1.L(iP23);
                        Integer num5 = jjdVarF1.isNull(iP24) ? null : new Integer((int) jjdVarF1.getLong(iP24));
                        String strL10 = jjdVarF1.isNull(iP25) ? null : jjdVarF1.L(iP25);
                        String strL11 = jjdVarF1.isNull(iP26) ? null : jjdVarF1.L(iP26);
                        String strL12 = jjdVarF1.L(iP27);
                        Integer num6 = jjdVarF1.isNull(iP28) ? null : new Integer((int) jjdVarF1.getLong(iP28));
                        d3j d3jVarR2 = hi2.r(jjdVarF1.L(iP29));
                        Integer num7 = jjdVarF1.isNull(iP30) ? null : new Integer((int) jjdVarF1.getLong(iP30));
                        Double d3 = jjdVarF1.isNull(iP31) ? null : new Double(jjdVarF1.getDouble(iP31));
                        String strL13 = jjdVarF1.isNull(iP32) ? null : jjdVarF1.L(iP32);
                        String strL14 = jjdVarF1.isNull(iP33) ? null : jjdVarF1.L(iP33);
                        int i9 = iP34;
                        String strL15 = jjdVarF1.isNull(i9) ? null : jjdVarF1.L(i9);
                        iP35 = iP35;
                        long j4 = jjdVarF1.getLong(iP35);
                        int i10 = iP36;
                        Integer num8 = jjdVarF1.isNull(i10) ? null : new Integer((int) jjdVarF1.getLong(i10));
                        int i11 = iP37;
                        Double d4 = jjdVarF1.isNull(i11) ? null : new Double(jjdVarF1.getDouble(i11));
                        iP38 = iP38;
                        String strL16 = jjdVarF1.isNull(iP38) ? null : jjdVarF1.L(iP38);
                        int i12 = iP39;
                        Long l2 = jjdVarF1.isNull(i12) ? null : new Long(jjdVarF1.getLong(i12));
                        int i13 = iP40;
                        int i14 = (int) jjdVarF1.getLong(i13);
                        int i15 = iP41;
                        int i16 = iP42;
                        arrayList2.add(new n0a(j3, strL9, num5, strL10, strL11, strL12, num6, d3jVarR2, num7, d3, strL13, strL14, strL15, j4, num8, d4, strL16, l2, i14, ((int) jjdVarF1.getLong(i15)) != 0, ((int) jjdVarF1.getLong(i16)) != 0));
                        iP41 = i15;
                        iP24 = iP24;
                        iP39 = i12;
                        iP40 = i13;
                        iP26 = iP26;
                        iP25 = iP25;
                        iP42 = i16;
                        iP36 = i10;
                        iP34 = i9;
                        iP37 = i11;
                        iP22 = iP22;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("SELECT * FROM movies WHERE watch_state = 'WATCHED' ORDER BY NULLIF(watched_at, 'unknown') DESC");
                try {
                    int iP43 = dtk.p(jjdVarF2, "id");
                    int iP44 = dtk.p(jjdVarF2, "backend_id");
                    int iP45 = dtk.p(jjdVarF2, "tmdb_id");
                    int iP46 = dtk.p(jjdVarF2, "imdb_id");
                    int iP47 = dtk.p(jjdVarF2, "slug");
                    int iP48 = dtk.p(jjdVarF2, "title");
                    int iP49 = dtk.p(jjdVarF2, "year");
                    int iP50 = dtk.p(jjdVarF2, "watch_state");
                    int iP51 = dtk.p(jjdVarF2, "user_rating");
                    int iP52 = dtk.p(jjdVarF2, "user_rating_precise");
                    int iP53 = dtk.p(jjdVarF2, "watched_at");
                    int iP54 = dtk.p(jjdVarF2, "watchlisted_at");
                    int iP55 = dtk.p(jjdVarF2, "rated_at");
                    int iP56 = dtk.p(jjdVarF2, "updated_at");
                    int iP57 = dtk.p(jjdVarF2, "runtime");
                    int iP58 = dtk.p(jjdVarF2, "rating");
                    int iP59 = dtk.p(jjdVarF2, "release_date");
                    int iP60 = dtk.p(jjdVarF2, "metadata_refreshed_at");
                    int iP61 = dtk.p(jjdVarF2, "plays");
                    int iP62 = dtk.p(jjdVarF2, "watchlist_remote_confirmed");
                    int iP63 = dtk.p(jjdVarF2, "rating_remote_confirmed");
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        long j5 = jjdVarF2.getLong(iP43);
                        String strL17 = jjdVarF2.L(iP44);
                        Integer num9 = jjdVarF2.isNull(iP45) ? null : new Integer((int) jjdVarF2.getLong(iP45));
                        String strL18 = jjdVarF2.isNull(iP46) ? null : jjdVarF2.L(iP46);
                        String strL19 = jjdVarF2.isNull(iP47) ? null : jjdVarF2.L(iP47);
                        String strL20 = jjdVarF2.L(iP48);
                        Integer num10 = jjdVarF2.isNull(iP49) ? null : new Integer((int) jjdVarF2.getLong(iP49));
                        String strL21 = jjdVarF2.L(iP50);
                        int i17 = iP43;
                        hi2 hi2Var = this.y.c;
                        d3j d3jVarR3 = hi2.r(strL21);
                        Integer num11 = jjdVarF2.isNull(iP51) ? null : new Integer((int) jjdVarF2.getLong(iP51));
                        Double d5 = jjdVarF2.isNull(iP52) ? null : new Double(jjdVarF2.getDouble(iP52));
                        String strL22 = jjdVarF2.isNull(iP53) ? null : jjdVarF2.L(iP53);
                        String strL23 = jjdVarF2.isNull(iP54) ? null : jjdVarF2.L(iP54);
                        int i18 = iP55;
                        String strL24 = jjdVarF2.isNull(i18) ? null : jjdVarF2.L(i18);
                        int i19 = iP56;
                        long j6 = jjdVarF2.getLong(i19);
                        int i20 = iP57;
                        Integer num12 = jjdVarF2.isNull(i20) ? null : new Integer((int) jjdVarF2.getLong(i20));
                        iP58 = iP58;
                        Double d6 = jjdVarF2.isNull(iP58) ? null : new Double(jjdVarF2.getDouble(iP58));
                        iP59 = iP59;
                        String strL25 = jjdVarF2.isNull(iP59) ? null : jjdVarF2.L(iP59);
                        int i21 = iP60;
                        Long l3 = jjdVarF2.isNull(i21) ? null : new Long(jjdVarF2.getLong(i21));
                        int i22 = iP61;
                        int i23 = (int) jjdVarF2.getLong(i22);
                        int i24 = iP62;
                        int i25 = iP63;
                        arrayList3.add(new n0a(j5, strL17, num9, strL18, strL19, strL20, num10, d3jVarR3, num11, d5, strL22, strL23, strL24, j6, num12, d6, strL25, l3, i23, ((int) jjdVarF2.getLong(i24)) != 0, ((int) jjdVarF2.getLong(i25)) != 0));
                        iP62 = i24;
                        iP45 = iP45;
                        iP60 = i21;
                        iP61 = i22;
                        iP46 = iP46;
                        iP63 = i25;
                        iP57 = i20;
                        iP55 = i18;
                        iP56 = i19;
                        iP43 = i17;
                        iP47 = iP47;
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF2.close();
                }
            case 3:
                return z(obj);
            case 4:
                return A(obj);
            case 5:
                return B(obj);
            case 6:
                return C(obj);
            case 7:
                return E(obj);
            default:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("\n        SELECT\n            m.backend_id AS backendId, m.tmdb_id AS tmdbId, m.title AS title,\n            m.year AS year, m.imdb_id AS imdbId, m.watch_state AS watchState, m.user_rating AS userRating,\n            m.watched_at AS watchedAt, m.watchlisted_at AS watchlistedAt,\n            m.runtime AS runtime, m.rating AS rating, m.release_date AS releaseDate, m.plays AS plays,\n            mc.title AS cachedTitle, mc.poster_url AS posterUrl, mc.fanart_url AS fanartUrl,\n            mc.poster_colors AS posterColors, mc.overview AS overview,\n            mc.certification AS certification, COALESCE((SELECT GROUP_CONCAT(g.genre_name) FROM genres g WHERE g.tmdb_id = m.tmdb_id AND g.media_type = 'movie'), mc.genres) AS genres,\n            mc.runtime AS cachedRuntime, mc.release_date AS cachedReleaseDate,\n            NULL AS regionalReleaseDate\n        FROM movies m\n        LEFT JOIN media_cache mc ON m.backend_id = mc.backend_id AND mc.media_type = 'MOVIE'\n        LEFT JOIN hidden_items h ON m.backend_id = h.backend_id\n            AND h.section = 'CALENDAR' AND h.media_type = 'MOVIE'\n        WHERE m.watch_state = 'WATCHLIST' AND h.backend_id IS NULL\n        ORDER BY m.watchlisted_at DESC\n        ");
                try {
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        String strL26 = jjdVarF3.L(0);
                        Integer num13 = jjdVarF3.isNull(1) ? null : new Integer((int) jjdVarF3.getLong(1));
                        String strL27 = jjdVarF3.L(2);
                        Integer num14 = jjdVarF3.isNull(3) ? null : new Integer((int) jjdVarF3.getLong(3));
                        String strL28 = jjdVarF3.isNull(4) ? null : jjdVarF3.L(4);
                        String strL29 = jjdVarF3.L(5);
                        hi2 hi2Var2 = this.y.c;
                        arrayList4.add(new s0a(strL26, num13, strL27, num14, strL28, hi2.r(strL29), jjdVarF3.isNull(6) ? null : new Integer((int) jjdVarF3.getLong(6)), jjdVarF3.isNull(7) ? null : jjdVarF3.L(7), jjdVarF3.isNull(8) ? null : jjdVarF3.L(8), jjdVarF3.isNull(9) ? null : new Integer((int) jjdVarF3.getLong(9)), jjdVarF3.isNull(10) ? null : new Double(jjdVarF3.getDouble(10)), jjdVarF3.isNull(11) ? null : jjdVarF3.L(11), (int) jjdVarF3.getLong(12), jjdVarF3.isNull(13) ? null : jjdVarF3.L(13), jjdVarF3.isNull(14) ? null : jjdVarF3.L(14), jjdVarF3.isNull(15) ? null : jjdVarF3.L(15), jjdVarF3.isNull(16) ? null : jjdVarF3.L(16), jjdVarF3.isNull(17) ? null : jjdVarF3.L(17), jjdVarF3.isNull(18) ? null : jjdVarF3.L(18), jjdVarF3.isNull(19) ? null : jjdVarF3.L(19), jjdVarF3.isNull(20) ? null : new Integer((int) jjdVarF3.getLong(20)), jjdVarF3.isNull(21) ? null : jjdVarF3.L(21), jjdVarF3.isNull(22) ? null : jjdVarF3.L(22)));
                        break;
                    }
                    return arrayList4;
                } finally {
                    jjdVarF3.close();
                }
        }
    }
}
