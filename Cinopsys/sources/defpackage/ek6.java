package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class ek6 extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w = 2;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ek6(String str, boolean z, int i, boolean z2, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = str;
        this.x = z;
        this.z = i;
        this.A = z2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((ek6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((ek6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((ek6) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        boolean z = this.A;
        boolean z2 = this.z;
        Object obj2 = this.B;
        switch (b) {
            case 0:
                ek6 ek6Var = new ek6(z2, (rk6) obj2, z, ja3Var);
                ek6Var.y = obj;
                return ek6Var;
            case 1:
                ek6 ek6Var2 = new ek6((yec) obj2, z2, z, ja3Var);
                ek6Var2.y = obj;
                return ek6Var2;
            default:
                boolean z3 = this.x;
                boolean z4 = this.z;
                ek6 ek6Var3 = new ek6((String) obj2, z3, z4 ? 1 : 0, this.A, ja3Var);
                ek6Var3.y = obj;
                return ek6Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:141:0x02f8  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Object acdVar;
        Object value;
        uj6 uj6Var;
        Object value2;
        uj6 uj6Var2;
        a3b a3bVar;
        v2 v2VarB;
        b3b b3bVar;
        Object objU;
        Object value3;
        uj6 uj6Var3;
        a3b a3bVar2;
        boolean z;
        Object objR;
        Iterable iterable;
        Object value4;
        Object value5;
        Map mapB0;
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        boolean z2 = this.A;
        int i = 0;
        boolean z3 = this.z;
        Object obj2 = this.B;
        switch (b) {
            case 0:
                rk6 rk6Var = (rk6) obj2;
                n5g n5gVar = rk6Var.u;
                boolean z4 = this.x;
                try {
                    if (!z4) {
                        d26.N(obj);
                        if (!z3) {
                            do {
                                value3 = n5gVar.getValue();
                                uj6Var3 = (uj6) value3;
                                a3bVar2 = uj6Var3.c;
                                z = this.A;
                            } while (!n5gVar.i(value3, uj6.a(uj6Var3, null, null, a3b.a(a3bVar2, null, !z, false, z, null, null, 37), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -5, -1, 63)));
                        }
                        uj6 uj6Var4 = (uj6) n5gVar.getValue();
                        w73 w73VarE = rk6Var.e();
                        e84 e84Var = uj6Var4.g;
                        ga4 ga4Var = new ga4(uj6Var4.o, uj6Var4.q, null, uj6Var4.j.q, 4);
                        boolean z5 = z2 || z3;
                        this.y = null;
                        this.x = true;
                        objU = w73VarE.u(e84Var, 1, ga4Var, z5, this);
                        if (objU == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z4) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objU = obj;
                    }
                    acdVar = (o73) objU;
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                if (!(acdVar instanceof acd)) {
                    o73 o73Var = (o73) acdVar;
                    do {
                        value2 = n5gVar.getValue();
                        uj6Var2 = (uj6) value2;
                        a3bVar = uj6Var2.c;
                        v2VarB = z3 ? rk6.B(a3bVar.a, o73Var.a, new sp5((byte) 24)) : ayc.k0(o73Var.a);
                        if (!z3 || (b3bVar = uj6Var2.c.f) == null) {
                            b3bVar = o73Var.b;
                        }
                    } while (!n5gVar.i(value2, uj6.a(uj6Var2, null, null, a3b.a(a3bVar, v2VarB, false, false, false, null, b3bVar, 20), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -5, -1, 63)));
                    rk6Var.I();
                    if (!z3) {
                        rk6Var.D();
                    }
                }
                Throwable thA = dcd.a(acdVar);
                if (thA == null) {
                    return woiVar;
                }
                if (thA instanceof CancellationException) {
                    throw thA;
                }
                if (z3) {
                    return woiVar;
                }
                do {
                    value = n5gVar.getValue();
                    uj6Var = (uj6) value;
                } while (!n5gVar.i(value, uj6.a(uj6Var, null, null, a3b.a(uj6Var.c, null, false, false, false, gk7.L(thA), null, 37), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -5, -1, 63)));
                return woiVar;
            case 1:
                yec yecVar = (yec) obj2;
                n5g n5gVar2 = yecVar.R;
                hhi hhiVar = yecVar.p;
                hc3 hc3Var = (hc3) this.y;
                boolean z6 = this.x;
                boolean z7 = this.A;
                if (!z6) {
                    d26.N(obj);
                    gu3 gu3Var = gu3.a;
                    ea8 ea8VarN = gu3.N();
                    this.y = hc3Var;
                    this.x = true;
                    objR = yecVar.r(z3, ea8VarN, z7, this);
                    if (objR == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objR = obj;
                }
                List<k1f> list = (List) objR;
                if (hhiVar.i()) {
                    Iterable<k1f> iterable2 = z7 ? ((lcc) n5gVar2.getValue()).k : ((lcc) n5gVar2.getValue()).e;
                    if (iterable2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (k1f k1fVar : iterable2) {
                            oba obaVar = k1fVar.h;
                            k3b k3bVar = obaVar == null ? null : new k3b(lra.n(obaVar.a, obaVar.b, k1fVar.a, "-", "-"), obaVar.c);
                            if (k3bVar != null) {
                                arrayList.add(k3bVar);
                            }
                        }
                        mapB0 = jk8.b0(arrayList);
                    } else {
                        mapB0 = np4.q;
                    }
                    if (mapB0.isEmpty()) {
                        iterable = list;
                    } else {
                        ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
                        for (k1f k1fVarA : list) {
                            oba obaVar2 = k1fVarA.h;
                            if (obaVar2 != null) {
                                String str = (String) mapB0.get(lra.n(obaVar2.a, obaVar2.b, k1fVarA.a, "-", "-"));
                                if (str != null) {
                                    k1fVarA = k1f.a(k1fVarA, null, null, null, oba.a(obaVar2, str), null, null, null, false, 524031);
                                }
                            }
                            arrayList2.add(k1fVarA);
                        }
                        iterable = arrayList2;
                    }
                } else {
                    iterable = list;
                }
                if (z7) {
                    do {
                        value5 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value5, lcc.b((lcc) value5, false, null, null, null, null, null, false, false, null, null, ayc.k0(iterable), null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1025, -1, -1, -1, 7)));
                } else {
                    do {
                        value4 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value4, lcc.b((lcc) value4, false, null, null, null, ayc.k0(iterable), null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -17, -1, -1, -1, 7)));
                }
                if (!hhiVar.i() || list.isEmpty()) {
                    return woiVar;
                }
                i53.A(hc3Var, null, null, new sj2((pzi) yecVar, (Object) list, z7, (ja3) null, (byte) 8), 3);
                return woiVar;
            default:
                String str2 = (String) obj2;
                bjd bjdVar = (bjd) this.y;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT\n            s.backend_id AS backendId, s.tmdb_id AS tmdbId, s.title AS title,\n            s.year AS year, s.imdb_id AS imdbId, s.rating AS rating, s.user_rating AS userRating,\n            s.runtime AS runtime, s.last_watched_at AS lastWatchedAt, COALESCE(ep.total_plays, 0) AS plays,\n            s.first_aired AS firstAired, s.is_anime AS isAnime, s.anime_type AS animeType,\n            mc.title AS cachedTitle, s.english_title AS englishTitle, mc.poster_url AS posterUrl, mc.fanart_url AS fanartUrl,\n            mc.poster_colors AS posterColors, mc.overview AS overview,\n            mc.certification AS certification, COALESCE(gj.genre_names, mc.genres) AS genres,\n            mc.runtime AS cachedRuntime, mc.network AS network,\n            mc.first_aired AS cachedFirstAired,\n            CASE\n                WHEN COALESCE(ep.total_aired, 0) = 0 AND COALESCE(ep.total_completed, 0) > 0\n                THEN COALESCE(ep.total_completed, 0)\n                ELSE COALESCE(ep.total_watched_aired, 0)\n            END AS calculatedCompleted,\n            CASE\n                WHEN COALESCE(ep.total_aired, 0) = 0 AND COALESCE(ep.total_completed, 0) > 0\n                THEN COALESCE(ep.total_episodes, 0)\n                ELSE COALESCE(ep.total_aired, 0)\n            END AS calculatedAired,\n            COALESCE(ep.total_unaired, 0) AS calculatedUnaired\n        FROM shows s\n        LEFT JOIN show_genre_concat gj ON gj.tmdb_id = s.tmdb_id\n        LEFT JOIN media_cache mc ON s.backend_id = mc.backend_id AND mc.media_type = 'SHOW'\n        LEFT JOIN hidden_items h_dropped ON s.backend_id = h_dropped.backend_id\n            AND h_dropped.section = 'DROPPED' AND h_dropped.media_type = 'SHOW'\n        LEFT JOIN hidden_items h_calendar ON s.backend_id = h_calendar.backend_id\n            AND h_calendar.section = 'CALENDAR' AND h_calendar.media_type = 'SHOW'\n        LEFT JOIN (\n            SELECT e.show_backend_id,\n                SUM(CASE WHEN e.is_watched = 1 THEN 1 ELSE 0 END) AS total_completed,\n                SUM(CASE WHEN e.is_watched = 1 AND e.first_aired IS NOT NULL AND e.first_aired <= ? THEN 1 ELSE 0 END) AS total_watched_aired,\n                SUM(CASE WHEN e.first_aired IS NOT NULL AND e.first_aired <= ? THEN 1 ELSE 0 END) AS total_aired,\n                COUNT(*) AS total_episodes,\n                SUM(CASE WHEN e.first_aired IS NOT NULL AND e.first_aired != '' AND e.first_aired > ? THEN 1 ELSE 0 END) AS total_unaired,\n                SUM(e.plays) AS total_plays\n            FROM episodes e\n            LEFT JOIN hidden_items hs ON e.show_backend_id = hs.backend_id\n                AND hs.season_number = e.season_number\n                AND hs.section = 'PROGRESS_WATCHED'\n                AND hs.media_type = 'SEASON'\n            WHERE (? = 1 OR e.season_number > 0)\n              AND hs.backend_id IS NULL\n            GROUP BY e.show_backend_id\n        ) ep ON s.backend_id = ep.show_backend_id\n        WHERE h_dropped.backend_id IS NULL\n          AND h_calendar.backend_id IS NULL\n          AND COALESCE(s.is_anime, 0) = ?\n          AND (COALESCE(ep.total_completed, 0) > 0\n               OR (? = 1 AND s.is_in_watchlist = 1 AND COALESCE(ep.total_aired, 0) > 0))\n          AND (\n              (COALESCE(ep.total_aired, 0) > 0 AND COALESCE(ep.total_watched_aired, 0) < COALESCE(ep.total_aired, 0))\n              OR\n              (COALESCE(ep.total_aired, 0) = 0 AND COALESCE(ep.total_completed, 0) > 0\n               AND (COALESCE(ep.total_episodes, 0) = 0 OR COALESCE(ep.total_completed, 0) < COALESCE(ep.total_episodes, 0)))\n          )\n        ORDER BY NULLIF(s.last_watched_at, 'unknown') DESC\n        LIMIT 300\n        ");
                try {
                    jjdVarF0.A(1, str2);
                    jjdVarF0.A(2, str2);
                    jjdVarF0.A(3, str2);
                    jjdVarF0.e(4, this.x ? 1L : 0L);
                    long j = z3 ? 1L : 0L;
                    int i2 = 5;
                    jjdVarF0.e(5, j);
                    jjdVarF0.e(6, z2 ? 1L : 0L);
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList3.add(new p1f(jjdVarF0.L(i), jjdVarF0.isNull(1) ? null : new Integer((int) jjdVarF0.getLong(1)), jjdVarF0.L(2), jjdVarF0.isNull(3) ? null : new Integer((int) jjdVarF0.getLong(3)), jjdVarF0.isNull(4) ? null : jjdVarF0.L(4), jjdVarF0.isNull(i2) ? null : new Double(jjdVarF0.getDouble(i2)), jjdVarF0.isNull(6) ? null : new Integer((int) jjdVarF0.getLong(6)), jjdVarF0.isNull(7) ? null : new Integer((int) jjdVarF0.getLong(7)), jjdVarF0.isNull(8) ? null : jjdVarF0.L(8), (int) jjdVarF0.getLong(9), jjdVarF0.isNull(10) ? null : jjdVarF0.L(10), ((int) jjdVarF0.getLong(11)) != 0 ? 1 : i, jjdVarF0.isNull(12) ? null : jjdVarF0.L(12), jjdVarF0.isNull(13) ? null : jjdVarF0.L(13), jjdVarF0.isNull(15) ? null : jjdVarF0.L(15), jjdVarF0.isNull(16) ? null : jjdVarF0.L(16), jjdVarF0.isNull(17) ? null : jjdVarF0.L(17), jjdVarF0.isNull(18) ? null : jjdVarF0.L(18), jjdVarF0.isNull(19) ? null : jjdVarF0.L(19), jjdVarF0.isNull(20) ? null : jjdVarF0.L(20), jjdVarF0.isNull(21) ? null : new Integer((int) jjdVarF0.getLong(21)), jjdVarF0.isNull(22) ? null : jjdVarF0.L(22), jjdVarF0.isNull(23) ? null : jjdVarF0.L(23), (int) jjdVarF0.getLong(24), (int) jjdVarF0.getLong(25), jjdVarF0.isNull(26) ? null : new Integer((int) jjdVarF0.getLong(26)), jjdVarF0.isNull(14) ? null : jjdVarF0.L(14), null));
                        i = 0;
                        i2 = 5;
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF0.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek6(yec yecVar, boolean z, boolean z2, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = yecVar;
        this.z = z;
        this.A = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek6(boolean z, rk6 rk6Var, boolean z2, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = z;
        this.B = rk6Var;
        this.A = z2;
    }
}
