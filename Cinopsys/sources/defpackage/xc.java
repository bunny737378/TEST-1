package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class xc extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xc(byte b) {
        super(2, null);
        this.w = b;
    }

    private final Object A(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT COUNT(DISTINCT show_backend_id) FROM episodes WHERE is_watched = 1 AND show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie')");
        try {
            return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object B(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT show_backend_id, season_number, episode_number, title FROM episodes WHERE title LIKE '%&%;%'");
        try {
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new px4(jjdVarF0.L(0), (int) jjdVarF0.getLong(1), (int) jjdVarF0.getLong(2), jjdVarF0.isNull(3) ? null : jjdVarF0.L(3)));
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object C(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT show_backend_id AS showBackendId, season_number AS seasonNumber, episode_number AS episodeNumber, watched_at AS watchedAt FROM episodes WHERE is_watched = 1 AND watched_remote_confirmed = 0 AND NOT EXISTS (SELECT 1 FROM watch_history wh WHERE wh.media_type = 'episode' AND wh.show_backend_id = episodes.show_backend_id AND wh.season_number = episodes.season_number AND wh.episode_number = episodes.episode_number AND wh.provenance IN ('LOCAL','UNBOUND','RESTORED')) AND NOT EXISTS (SELECT 1 FROM watch_history wm WHERE wm.media_type = 'movie' AND wm.media_backend_id = episodes.show_backend_id)");
        try {
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new vw4(jjdVarF0.L(0), (int) jjdVarF0.getLong(1), (int) jjdVarF0.getLong(2), jjdVarF0.isNull(3) ? null : jjdVarF0.L(3)));
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object E(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT COUNT(*) FROM episodes WHERE is_watched = 1 AND show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie')");
        try {
            return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object F(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT COUNT(*) FROM episodes e\n        LEFT JOIN hidden_items hs ON e.show_backend_id = hs.backend_id\n            AND hs.section IN ('CALENDAR', 'DROPPED')\n            AND hs.media_type = 'SHOW'\n        LEFT JOIN hidden_items hss ON e.show_backend_id = hss.backend_id\n            AND e.season_number = hss.season_number\n            AND hss.section IN ('CALENDAR', 'DROPPED')\n            AND hss.media_type = 'SEASON'\n        WHERE e.is_watched = 1\n        AND hs.backend_id IS NULL\n        AND hss.backend_id IS NULL\n        AND e.show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie')\n    ");
        try {
            return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object G(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT COALESCE(SUM(COALESCE(e.runtime, sh.runtime, 45) * MAX(e.plays, 1)), 0) FROM episodes e\n        LEFT JOIN shows sh ON sh.backend_id = e.show_backend_id\n        WHERE e.is_watched = 1\n        AND e.show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie')\n    ");
        try {
            return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object H(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT COALESCE(SUM(COALESCE(e.runtime, sh.runtime, 45) * MAX(e.plays, 1)), 0) FROM episodes e\n        LEFT JOIN shows sh ON sh.backend_id = e.show_backend_id\n        LEFT JOIN hidden_items hs ON e.show_backend_id = hs.backend_id\n            AND hs.section IN ('CALENDAR', 'DROPPED')\n            AND hs.media_type = 'SHOW'\n        LEFT JOIN hidden_items hss ON e.show_backend_id = hss.backend_id\n            AND e.season_number = hss.season_number\n            AND hss.section IN ('CALENDAR', 'DROPPED')\n            AND hss.media_type = 'SEASON'\n        WHERE e.is_watched = 1\n        AND hs.backend_id IS NULL\n        AND hss.backend_id IS NULL\n        AND e.show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie')\n    ");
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
        jjd jjdVarF0 = bjdVar.f0("SELECT show_backend_id, season_number, episode_number, watched_at FROM episodes WHERE is_watched = 1");
        try {
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new m3j(jjdVarF0.L(0), (int) jjdVarF0.getLong(1), (int) jjdVarF0.getLong(2), jjdVarF0.isNull(3) ? null : jjdVarF0.L(3)));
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
                ((xc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((xc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 2:
                ((xc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 3:
                ((xc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 4:
                return ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 5:
                ((xc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 6:
                ((xc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 7:
                ((xc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 8:
                ((xc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 9:
                ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 10:
                return ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 11:
                return ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 12:
                ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 14:
                return ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 15:
                ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 16:
                ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 17:
                ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 18:
                return ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 19:
                return ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 20:
                return ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 21:
                return ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 22:
                return ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 23:
                return ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 24:
                return ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 25:
                return ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 26:
                return ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 27:
                return ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 28:
                return ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                return ((xc) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                xc xcVar = new xc(2, ja3Var, (byte) 0);
                xcVar.x = obj;
                return xcVar;
            case 1:
                xc xcVar2 = new xc(2, ja3Var, (byte) 1);
                xcVar2.x = obj;
                return xcVar2;
            case 2:
                xc xcVar3 = new xc(2, ja3Var, (byte) 2);
                xcVar3.x = obj;
                return xcVar3;
            case 3:
                xc xcVar4 = new xc(2, ja3Var, (byte) 3);
                xcVar4.x = obj;
                return xcVar4;
            case 4:
                xc xcVar5 = new xc(2, ja3Var, (byte) 4);
                xcVar5.x = obj;
                return xcVar5;
            case 5:
                xc xcVar6 = new xc(2, ja3Var, (byte) 5);
                xcVar6.x = obj;
                return xcVar6;
            case 6:
                xc xcVar7 = new xc(2, ja3Var, (byte) 6);
                xcVar7.x = obj;
                return xcVar7;
            case 7:
                xc xcVar8 = new xc(2, ja3Var, (byte) 7);
                xcVar8.x = obj;
                return xcVar8;
            case 8:
                xc xcVar9 = new xc(2, ja3Var, (byte) 8);
                xcVar9.x = obj;
                return xcVar9;
            case 9:
                xc xcVar10 = new xc(2, ja3Var, (byte) 9);
                xcVar10.x = obj;
                return xcVar10;
            case 10:
                xc xcVar11 = new xc(2, ja3Var, (byte) 10);
                xcVar11.x = obj;
                return xcVar11;
            case 11:
                xc xcVar12 = new xc(2, ja3Var, (byte) 11);
                xcVar12.x = obj;
                return xcVar12;
            case 12:
                xc xcVar13 = new xc(2, ja3Var, (byte) 12);
                xcVar13.x = obj;
                return xcVar13;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                xc xcVar14 = new xc(2, ja3Var, (byte) 13);
                xcVar14.x = obj;
                return xcVar14;
            case 14:
                xc xcVar15 = new xc(2, ja3Var, (byte) 14);
                xcVar15.x = obj;
                return xcVar15;
            case 15:
                xc xcVar16 = new xc(2, ja3Var, (byte) 15);
                xcVar16.x = obj;
                return xcVar16;
            case 16:
                xc xcVar17 = new xc(2, ja3Var, (byte) 16);
                xcVar17.x = obj;
                return xcVar17;
            case 17:
                xc xcVar18 = new xc(2, ja3Var, (byte) 17);
                xcVar18.x = obj;
                return xcVar18;
            case 18:
                xc xcVar19 = new xc(2, ja3Var, (byte) 18);
                xcVar19.x = obj;
                return xcVar19;
            case 19:
                xc xcVar20 = new xc(2, ja3Var, (byte) 19);
                xcVar20.x = obj;
                return xcVar20;
            case 20:
                xc xcVar21 = new xc(2, ja3Var, (byte) 20);
                xcVar21.x = obj;
                return xcVar21;
            case 21:
                xc xcVar22 = new xc(2, ja3Var, (byte) 21);
                xcVar22.x = obj;
                return xcVar22;
            case 22:
                xc xcVar23 = new xc(2, ja3Var, (byte) 22);
                xcVar23.x = obj;
                return xcVar23;
            case 23:
                xc xcVar24 = new xc(2, ja3Var, (byte) 23);
                xcVar24.x = obj;
                return xcVar24;
            case 24:
                xc xcVar25 = new xc(2, ja3Var, (byte) 24);
                xcVar25.x = obj;
                return xcVar25;
            case 25:
                xc xcVar26 = new xc(2, ja3Var, (byte) 25);
                xcVar26.x = obj;
                return xcVar26;
            case 26:
                xc xcVar27 = new xc(2, ja3Var, (byte) 26);
                xcVar27.x = obj;
                return xcVar27;
            case 27:
                xc xcVar28 = new xc(2, ja3Var, (byte) 27);
                xcVar28.x = obj;
                return xcVar28;
            case 28:
                xc xcVar29 = new xc(2, ja3Var, (byte) 28);
                xcVar29.x = obj;
                return xcVar29;
            default:
                xc xcVar30 = new xc(2, ja3Var, (byte) 29);
                xcVar30.x = obj;
                return xcVar30;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                Iterator it = bn1.O(id.d, id.e, id.f, id.g, id.h, id.i).iterator();
                while (it.hasNext()) {
                    t3aVar.d((qpb) it.next());
                }
                return woiVar;
            case 1:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                qpb qpbVar = y90.i;
                gu3 gu3Var = gu3.a;
                b3.s(gu3.A(), t3aVar2, qpbVar);
                return woiVar;
            case 2:
                t3a t3aVar3 = (t3a) this.x;
                d26.N(obj);
                t3aVar3.d(ya0.c);
                return woiVar;
            case 3:
                t3a t3aVar4 = (t3a) this.x;
                d26.N(obj);
                qpb qpbVar2 = ya0.c;
                t3aVar4.e(ya0.c, Boolean.TRUE);
                return woiVar;
            case 4:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT tmdb_id, media_type, monetization, provider_id, country_code FROM availability_notifications");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new ss0((int) jjdVarF0.getLong(0), (int) jjdVarF0.getLong(3), jjdVarF0.L(1), jjdVarF0.L(2), jjdVarF0.L(4)));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 5:
                t3a t3aVar5 = (t3a) this.x;
                d26.N(obj);
                t3aVar5.d(n61.p);
                t3aVar5.d(n61.q);
                t3aVar5.d(n61.r);
                t3aVar5.d(n61.s);
                t3aVar5.d(n61.t);
                t3aVar5.d(n61.u);
                t3aVar5.d(n61.v);
                t3aVar5.d(n61.w);
                t3aVar5.d(n61.x);
                return woiVar;
            case 6:
                t3a t3aVar6 = (t3a) this.x;
                d26.N(obj);
                t3aVar6.d(n61.u);
                t3aVar6.d(n61.v);
                t3aVar6.d(n61.w);
                t3aVar6.d(n61.x);
                return woiVar;
            case 7:
                t3a t3aVar7 = (t3a) this.x;
                d26.N(obj);
                t3aVar7.e(n61.D, Boolean.TRUE);
                return woiVar;
            case 8:
                t3a t3aVar8 = (t3a) this.x;
                d26.N(obj);
                t3aVar8.d(o72.e);
                t3aVar8.d(o72.f);
                t3aVar8.d(o72.g);
                t3aVar8.d(o72.h);
                t3aVar8.d(o72.i);
                t3aVar8.d(o72.j);
                t3aVar8.d(o72.k);
                t3aVar8.d(o72.l);
                t3aVar8.d(o72.m);
                t3aVar8.d(o72.n);
                t3aVar8.d(o72.o);
                t3aVar8.d(o72.p);
                t3aVar8.d(o72.q);
                t3aVar8.d(o72.r);
                t3aVar8.d(o72.s);
                t3aVar8.d(o72.t);
                return woiVar;
            case 9:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("UPDATE collected_items SET remote_confirmed = 1");
                try {
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            case 10:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("\n        SELECT s.* FROM collected_items ci\n        INNER JOIN shows s ON ci.backend_id = s.backend_id\n        WHERE ci.item_media_type = 'SHOW'\n        ORDER BY ci.collected_at DESC\n    ");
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
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        long j = jjdVarF2.getLong(iP);
                        String strL = jjdVarF2.L(iP2);
                        Integer num = jjdVarF2.isNull(iP3) ? null : new Integer((int) jjdVarF2.getLong(iP3));
                        String strL2 = jjdVarF2.isNull(iP4) ? null : jjdVarF2.L(iP4);
                        Integer num2 = jjdVarF2.isNull(iP5) ? null : new Integer((int) jjdVarF2.getLong(iP5));
                        String strL3 = jjdVarF2.isNull(iP6) ? null : jjdVarF2.L(iP6);
                        int i = iP7;
                        String strL4 = jjdVarF2.L(i);
                        int i2 = iP8;
                        String strL5 = jjdVarF2.isNull(i2) ? null : jjdVarF2.L(i2);
                        Integer num3 = jjdVarF2.isNull(iP9) ? null : new Integer((int) jjdVarF2.getLong(iP9));
                        int i3 = iP10;
                        String strL6 = jjdVarF2.isNull(i3) ? null : jjdVarF2.L(i3);
                        int i4 = iP11;
                        String strL7 = jjdVarF2.isNull(i4) ? null : jjdVarF2.L(i4);
                        int i5 = iP;
                        int i6 = iP12;
                        String strL8 = jjdVarF2.isNull(i6) ? null : jjdVarF2.L(i6);
                        iP12 = i6;
                        iP13 = iP13;
                        String strL9 = jjdVarF2.isNull(iP13) ? null : jjdVarF2.L(iP13);
                        boolean z = ((int) jjdVarF2.getLong(iP14)) != 0;
                        boolean z2 = ((int) jjdVarF2.getLong(iP15)) != 0;
                        Integer num4 = jjdVarF2.isNull(iP16) ? null : new Integer((int) jjdVarF2.getLong(iP16));
                        int i7 = iP17;
                        Double d = jjdVarF2.isNull(i7) ? null : new Double(jjdVarF2.getDouble(i7));
                        int i8 = iP18;
                        Integer num5 = jjdVarF2.isNull(i8) ? null : new Integer((int) jjdVarF2.getLong(i8));
                        int i9 = iP19;
                        Integer num6 = jjdVarF2.isNull(i9) ? null : new Integer((int) jjdVarF2.getLong(i9));
                        iP19 = i9;
                        int i10 = iP20;
                        int i11 = (int) jjdVarF2.getLong(i10);
                        iP21 = iP21;
                        String strL10 = jjdVarF2.isNull(iP21) ? null : jjdVarF2.L(iP21);
                        String strL11 = jjdVarF2.isNull(iP22) ? null : jjdVarF2.L(iP22);
                        int i12 = iP23;
                        String strL12 = jjdVarF2.isNull(i12) ? null : jjdVarF2.L(i12);
                        iP23 = i12;
                        int i13 = iP24;
                        String strL13 = jjdVarF2.isNull(i13) ? null : jjdVarF2.L(i13);
                        iP24 = i13;
                        iP25 = iP25;
                        long j2 = jjdVarF2.getLong(iP25);
                        Long l = jjdVarF2.isNull(iP26) ? null : new Long(jjdVarF2.getLong(iP26));
                        Integer num7 = jjdVarF2.isNull(iP27) ? null : new Integer((int) jjdVarF2.getLong(iP27));
                        int i14 = iP28;
                        Double d2 = jjdVarF2.isNull(i14) ? null : new Double(jjdVarF2.getDouble(i14));
                        int i15 = iP29;
                        int i16 = (int) jjdVarF2.getLong(i15);
                        iP30 = iP30;
                        String strL14 = jjdVarF2.isNull(iP30) ? null : jjdVarF2.L(iP30);
                        iP29 = i15;
                        int i17 = iP31;
                        String strL15 = jjdVarF2.isNull(i17) ? null : jjdVarF2.L(i17);
                        iP31 = i17;
                        iP32 = iP32;
                        int i18 = iP34;
                        int i19 = iP9;
                        arrayList2.add(new cze(j, strL, num, strL2, num2, strL3, strL4, strL5, num3, strL6, strL7, strL8, strL9, z, z2, num4, d, num5, num6, i11, strL10, strL11, strL12, strL13, j2, l, num7, d2, i16, strL14, strL15, jjdVarF2.isNull(iP32) ? null : jjdVarF2.L(iP32), ((int) jjdVarF2.getLong(iP33)) != 0, ((int) jjdVarF2.getLong(i18)) != 0));
                        iP5 = iP5;
                        iP7 = i;
                        iP8 = i2;
                        iP17 = i7;
                        iP9 = i19;
                        iP34 = i18;
                        iP20 = i10;
                        iP16 = iP16;
                        iP18 = i8;
                        iP33 = iP33;
                        iP = i5;
                        iP10 = i3;
                        iP11 = i4;
                        iP28 = i14;
                        iP14 = iP14;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF2.close();
                }
            case 11:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("SELECT COUNT(*) FROM collected_items");
                try {
                    return lra.l(jjdVarF3, jjdVarF3.Z() ? (int) jjdVarF3.getLong(0) : 0);
                } catch (Throwable th2) {
                    jjdVarF3.close();
                    throw th2;
                }
            case 12:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("UPDATE collected_items SET remote_confirmed = 0 WHERE remote_confirmed = 1");
                try {
                    jjdVarF4.Z();
                    return woiVar;
                } finally {
                    jjdVarF4.close();
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0("DELETE FROM comment_reactions");
                try {
                    jjdVarF5.Z();
                    return woiVar;
                } finally {
                    jjdVarF5.close();
                }
            case 14:
                bjd bjdVar7 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF6 = bjdVar7.f0("SELECT * FROM comment_reactions");
                try {
                    int iP35 = dtk.p(jjdVarF6, "comment_id");
                    int iP36 = dtk.p(jjdVarF6, "reaction_type");
                    int iP37 = dtk.p(jjdVarF6, "reacted_at");
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF6.Z()) {
                        arrayList3.add(new kq2(jjdVarF6.getLong(iP35), jjdVarF6.L(iP36), jjdVarF6.L(iP37)));
                    }
                    jjdVarF6.close();
                    return arrayList3;
                } catch (Throwable th3) {
                    jjdVarF6.close();
                    throw th3;
                }
            case 15:
                bjd bjdVar8 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF7 = bjdVar8.f0("DELETE FROM credits");
                try {
                    jjdVarF7.Z();
                    return woiVar;
                } finally {
                    jjdVarF7.close();
                }
            case 16:
                bjd bjdVar9 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF8 = bjdVar9.f0("UPDATE episodes SET watched_remote_confirmed = 1 WHERE is_watched = 1 AND (EXISTS (SELECT 1 FROM watch_history wh WHERE wh.media_type = 'episode' AND wh.show_backend_id = episodes.show_backend_id AND wh.season_number = episodes.season_number AND wh.episode_number = episodes.episode_number AND wh.provenance = 'SYNCED') OR EXISTS (SELECT 1 FROM watch_history wm WHERE wm.media_type = 'movie' AND wm.media_backend_id = episodes.show_backend_id AND wm.provenance = 'SYNCED'))");
                try {
                    jjdVarF8.Z();
                    return woiVar;
                } finally {
                    jjdVarF8.close();
                }
            case 17:
                bjd bjdVar10 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF9 = bjdVar10.f0("UPDATE episodes SET rating_remote_confirmed = 1 WHERE user_rating IS NOT NULL");
                try {
                    jjdVarF9.Z();
                    return woiVar;
                } finally {
                    jjdVarF9.close();
                }
            case 18:
                bjd bjdVar11 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF10 = bjdVar11.f0("SELECT * FROM episodes");
                try {
                    int iP38 = dtk.p(jjdVarF10, "id");
                    int iP39 = dtk.p(jjdVarF10, "show_backend_id");
                    int iP40 = dtk.p(jjdVarF10, "season_number");
                    int iP41 = dtk.p(jjdVarF10, "episode_number");
                    int iP42 = dtk.p(jjdVarF10, "backend_id");
                    int iP43 = dtk.p(jjdVarF10, "tmdb_id");
                    int iP44 = dtk.p(jjdVarF10, "imdb_id");
                    int iP45 = dtk.p(jjdVarF10, "first_aired");
                    int iP46 = dtk.p(jjdVarF10, "title");
                    int iP47 = dtk.p(jjdVarF10, "is_watched");
                    int iP48 = dtk.p(jjdVarF10, "watched_at");
                    int iP49 = dtk.p(jjdVarF10, "user_rating");
                    int iP50 = dtk.p(jjdVarF10, "user_rating_precise");
                    int iP51 = dtk.p(jjdVarF10, "rated_at");
                    int iP52 = dtk.p(jjdVarF10, "runtime");
                    int iP53 = dtk.p(jjdVarF10, "rating");
                    int iP54 = dtk.p(jjdVarF10, "plays");
                    int iP55 = dtk.p(jjdVarF10, "episode_type");
                    int iP56 = dtk.p(jjdVarF10, "tvdb_id");
                    int iP57 = dtk.p(jjdVarF10, "still_url");
                    int iP58 = dtk.p(jjdVarF10, "rating_remote_confirmed");
                    int iP59 = dtk.p(jjdVarF10, "watched_remote_confirmed");
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF10.Z()) {
                        long j3 = jjdVarF10.getLong(iP38);
                        int i20 = iP38;
                        int i21 = iP39;
                        String strL16 = jjdVarF10.L(i21);
                        iP39 = i21;
                        ArrayList arrayList5 = arrayList4;
                        int i22 = iP40;
                        int i23 = iP57;
                        int i24 = (int) jjdVarF10.getLong(i22);
                        int i25 = (int) jjdVarF10.getLong(iP41);
                        String strL17 = jjdVarF10.isNull(iP42) ? null : jjdVarF10.L(iP42);
                        Integer num8 = jjdVarF10.isNull(iP43) ? null : new Integer((int) jjdVarF10.getLong(iP43));
                        String strL18 = jjdVarF10.isNull(iP44) ? null : jjdVarF10.L(iP44);
                        String strL19 = jjdVarF10.isNull(iP45) ? null : jjdVarF10.L(iP45);
                        int i26 = iP46;
                        String strL20 = jjdVarF10.isNull(i26) ? null : jjdVarF10.L(i26);
                        int i27 = iP44;
                        int i28 = iP47;
                        int i29 = iP45;
                        int i30 = iP54;
                        int i31 = iP56;
                        iP54 = i30;
                        int i32 = iP59;
                        int i33 = iP55;
                        arrayList5.add(new lv4(j3, strL16, i24, i25, strL17, num8, strL18, strL19, strL20, ((int) jjdVarF10.getLong(i28)) != 0, jjdVarF10.isNull(iP48) ? null : jjdVarF10.L(iP48), jjdVarF10.isNull(iP49) ? null : new Integer((int) jjdVarF10.getLong(iP49)), jjdVarF10.isNull(iP50) ? null : new Double(jjdVarF10.getDouble(iP50)), jjdVarF10.isNull(iP51) ? null : jjdVarF10.L(iP51), jjdVarF10.isNull(iP52) ? null : new Integer((int) jjdVarF10.getLong(iP52)), jjdVarF10.isNull(iP53) ? null : new Double(jjdVarF10.getDouble(iP53)), (int) jjdVarF10.getLong(i30), jjdVarF10.isNull(iP55) ? null : jjdVarF10.L(iP55), jjdVarF10.isNull(i31) ? null : jjdVarF10.L(i31), jjdVarF10.isNull(i23) ? null : jjdVarF10.L(i23), ((int) jjdVarF10.getLong(iP58)) != 0, ((int) jjdVarF10.getLong(i32)) != 0));
                        iP59 = i32;
                        arrayList4 = arrayList5;
                        iP55 = i33;
                        iP56 = i31;
                        iP44 = i27;
                        iP46 = i26;
                        iP57 = i23;
                        iP45 = i29;
                        iP47 = i28;
                        iP40 = i22;
                        iP58 = iP58;
                        iP38 = i20;
                        break;
                    }
                    return arrayList4;
                } finally {
                    jjdVarF10.close();
                }
            case 19:
                bjd bjdVar12 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF11 = bjdVar12.f0("SELECT show_backend_id, season_number, episode_number, user_rating, user_rating_precise FROM episodes WHERE user_rating IS NOT NULL");
                try {
                    ArrayList arrayList6 = new ArrayList();
                    while (jjdVarF11.Z()) {
                        arrayList6.add(new cw4(jjdVarF11.L(0), (int) jjdVarF11.getLong(1), (int) jjdVarF11.getLong(2), (int) jjdVarF11.getLong(3), jjdVarF11.isNull(4) ? null : new Double(jjdVarF11.getDouble(4))));
                        break;
                    }
                    return arrayList6;
                } finally {
                    jjdVarF11.close();
                }
            case 20:
                return z(obj);
            case 21:
                bjd bjdVar13 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF12 = bjdVar13.f0("SELECT show_backend_id || ':' || season_number || ':' || episode_number FROM episodes WHERE user_rating IS NOT NULL AND rating_remote_confirmed = 1");
                try {
                    ArrayList arrayList7 = new ArrayList();
                    while (jjdVarF12.Z()) {
                        arrayList7.add(jjdVarF12.L(0));
                    }
                    jjdVarF12.close();
                    return arrayList7;
                } catch (Throwable th4) {
                    jjdVarF12.close();
                    throw th4;
                }
            case 22:
                return A(obj);
            case 23:
                return B(obj);
            case 24:
                return C(obj);
            case 25:
                return E(obj);
            case 26:
                return F(obj);
            case 27:
                return G(obj);
            case 28:
                return H(obj);
            default:
                bjd bjdVar14 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF13 = bjdVar14.f0("\n        SELECT show_backend_id, season_number, episode_number, user_rating, user_rating_precise, rated_at, title, rating\n        FROM episodes\n        WHERE user_rating IS NOT NULL\n        ORDER BY rated_at DESC\n        ");
                try {
                    ArrayList arrayList8 = new ArrayList();
                    while (jjdVarF13.Z()) {
                        arrayList8.add(new zv4(jjdVarF13.L(0), (int) jjdVarF13.getLong(1), (int) jjdVarF13.getLong(2), (int) jjdVarF13.getLong(3), jjdVarF13.isNull(4) ? null : new Double(jjdVarF13.getDouble(4)), jjdVarF13.isNull(5) ? null : jjdVarF13.L(5), jjdVarF13.isNull(6) ? null : jjdVarF13.L(6), jjdVarF13.isNull(7) ? null : new Double(jjdVarF13.getDouble(7))));
                        break;
                    }
                    return arrayList8;
                } finally {
                    jjdVarF13.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xc(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xc(ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
    }
}
