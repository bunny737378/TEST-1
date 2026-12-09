package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class du4 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du4(int i, int i2, List list, ea8 ea8Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 25;
        this.z = i;
        this.A = i2;
        this.x = list;
        this.y = ea8Var;
    }

    private final Object A(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT COUNT(*) FROM watch_history WHERE show_backend_id = ? AND season_number = ? AND episode_number = ? AND (backend_history_id LIKE 'simkl\\_rwep\\_%' ESCAPE '\\' OR provenance IN ('LOCAL','UNBOUND','RESTORED'))");
        try {
            jjdVarF0.A(1, (String) this.y);
            jjdVarF0.e(2, this.z);
            jjdVarF0.e(3, this.A);
            return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object B(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT COUNT(*) FROM watch_history WHERE media_type = 'episode' AND show_backend_id = ? AND season_number = ? AND episode_number = ? AND provenance IN ('SYNCED','UNKNOWN')");
        try {
            jjdVarF0.A(1, (String) this.y);
            jjdVarF0.e(2, this.z);
            jjdVarF0.e(3, this.A);
            return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object C(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        DELETE FROM watch_history\n        WHERE media_type = 'episode'\n        AND show_backend_id = ?\n        AND season_number = ?\n        AND episode_number = ?\n        AND provenance IN ('LOCAL','UNBOUND','RESTORED')\n    ");
        try {
            jjdVarF0.A(1, (String) this.y);
            jjdVarF0.e(2, this.z);
            jjdVarF0.e(3, this.A);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object E(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT backend_history_id FROM watch_history\n        WHERE show_backend_id = ? AND season_number = ?\n        AND episode_number = ?\n        AND backend_history_id NOT LIKE 'local_%' AND backend_history_id != ''\n        ORDER BY id\n    ");
        try {
            jjdVarF0.A(1, (String) this.y);
            jjdVarF0.e(2, this.z);
            jjdVarF0.e(3, this.A);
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

    private final Object F(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT\n            wh.backend_history_id AS backendHistoryId,\n            wh.watched_at AS watchedAt,\n            wh.media_action AS mediaAction,\n            wh.media_type AS mediaType,\n            wh.media_backend_id AS mediaBackendId,\n            wh.media_year AS mediaYear,\n            wh.show_backend_id AS showBackendId,\n            wh.season_number AS seasonNumber,\n            wh.episode_number AS episodeNumber,\n            wh.runtime AS runtime,\n            wh.still_url AS stillUrl,\n            wh.media_tmdb_id AS mediaTmdbId,\n            wh.media_title AS mediaTitle,\n            COALESCE(wh.show_tmdb_id, s.tmdb_id) AS showTmdbId,\n            COALESCE(mc_s.title, wh.show_title) AS showTitle,\n            mc_s.poster_url AS posterUrl,\n            mc_s.fanart_url AS fanartUrl,\n            ep_r.rating AS rating,\n            COALESCE(s.is_anime, 0) AS isAnime,\n            s.english_title AS englishTitle,\n            s.anime_type AS animeType,\n            s.aired_episodes AS airedEpisodes\n        FROM (\n            SELECT * FROM watch_history wh\n            WHERE wh.show_backend_id = ? AND wh.season_number = ?\n            ORDER BY NULLIF(wh.watched_at, 'unknown') DESC\n            LIMIT ?\n        ) wh\n        LEFT JOIN shows s ON wh.show_backend_id = s.backend_id\n        LEFT JOIN media_cache mc_s ON wh.show_backend_id = mc_s.backend_id AND mc_s.media_type = 'SHOW'\n        LEFT JOIN episodes ep_r ON ep_r.show_backend_id = wh.show_backend_id\n            AND ep_r.season_number = wh.season_number AND ep_r.episode_number = wh.episode_number\n        ORDER BY NULLIF(wh.watched_at, 'unknown') DESC\n        ");
        try {
            int i = 1;
            jjdVarF0.A(1, (String) this.y);
            int i2 = 2;
            jjdVarF0.e(2, this.z);
            jjdVarF0.e(3, this.A);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(0);
                String strL2 = jjdVarF0.L(i);
                String strL3 = jjdVarF0.L(i2);
                String strL4 = jjdVarF0.L(3);
                String strL5 = jjdVarF0.L(4);
                Integer num = jjdVarF0.isNull(5) ? null : new Integer((int) jjdVarF0.getLong(5));
                String strL6 = jjdVarF0.isNull(6) ? null : jjdVarF0.L(6);
                Integer num2 = jjdVarF0.isNull(7) ? null : new Integer((int) jjdVarF0.getLong(7));
                Integer num3 = jjdVarF0.isNull(8) ? null : new Integer((int) jjdVarF0.getLong(8));
                Integer num4 = jjdVarF0.isNull(9) ? null : new Integer((int) jjdVarF0.getLong(9));
                String strL7 = jjdVarF0.isNull(10) ? null : jjdVarF0.L(10);
                arrayList.add(new ne6(strL, strL2, strL3, strL4, strL5, jjdVarF0.isNull(11) ? null : new Integer((int) jjdVarF0.getLong(11)), jjdVarF0.isNull(12) ? null : jjdVarF0.L(12), num, strL6, jjdVarF0.isNull(13) ? null : new Integer((int) jjdVarF0.getLong(13)), jjdVarF0.isNull(14) ? null : jjdVarF0.L(14), jjdVarF0.isNull(19) ? null : jjdVarF0.L(19), num2, num3, num4, strL7, jjdVarF0.isNull(15) ? null : jjdVarF0.L(15), jjdVarF0.isNull(16) ? null : jjdVarF0.L(16), jjdVarF0.isNull(17) ? null : new Double(jjdVarF0.getDouble(17)), ((int) jjdVarF0.getLong(18)) != 0, jjdVarF0.isNull(20) ? null : jjdVarF0.L(20), jjdVarF0.isNull(21) ? null : new Integer((int) jjdVarF0.getLong(21))));
                i2 = 2;
                i = 1;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object z(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("UPDATE seasons SET completed_episodes = ? WHERE show_backend_id = ? AND season_number = ?");
        try {
            jjdVarF0.e(1, this.z);
            jjdVarF0.A(2, (String) this.y);
            jjdVarF0.e(3, this.A);
            jjdVarF0.Z();
            return woi.a;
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
                ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 2:
                return ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 3:
                return ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 4:
                return ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 5:
                ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 6:
                return ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 7:
                return ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 8:
                return ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 9:
                return ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 10:
                ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 11:
                ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 12:
                ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 14:
                ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 15:
                ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 16:
                ((du4) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 17:
                return ((du4) v((ja3) obj2, (lcc) obj)).x(woiVar);
            case 18:
                ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 19:
                ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 20:
                return ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 21:
                return ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 22:
                ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 23:
                return ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 24:
                return ((du4) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                return ((du4) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                du4 du4Var = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 0);
                du4Var.x = obj;
                return du4Var;
            case 1:
                du4 du4Var2 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 1);
                du4Var2.x = obj;
                return du4Var2;
            case 2:
                du4 du4Var3 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 2);
                du4Var3.x = obj;
                return du4Var3;
            case 3:
                du4 du4Var4 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 3);
                du4Var4.x = obj;
                return du4Var4;
            case 4:
                du4 du4Var5 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 4);
                du4Var5.x = obj;
                return du4Var5;
            case 5:
                du4 du4Var6 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 5);
                du4Var6.x = obj;
                return du4Var6;
            case 6:
                du4 du4Var7 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 6);
                du4Var7.x = obj;
                return du4Var7;
            case 7:
                du4 du4Var8 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 7);
                du4Var8.x = obj;
                return du4Var8;
            case 8:
                du4 du4Var9 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 8);
                du4Var9.x = obj;
                return du4Var9;
            case 9:
                du4 du4Var10 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 9);
                du4Var10.x = obj;
                return du4Var10;
            case 10:
                du4 du4Var11 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 10);
                du4Var11.x = obj;
                return du4Var11;
            case 11:
                du4 du4Var12 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 11);
                du4Var12.x = obj;
                return du4Var12;
            case 12:
                du4 du4Var13 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 12);
                du4Var13.x = obj;
                return du4Var13;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                du4 du4Var14 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 13);
                du4Var14.x = obj;
                return du4Var14;
            case 14:
                du4 du4Var15 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 14);
                du4Var15.x = obj;
                return du4Var15;
            case 15:
                du4 du4Var16 = new du4(this.z, (String) obj2, this.A, ja3Var, (byte) 15);
                du4Var16.x = obj;
                return du4Var16;
            case 16:
                du4 du4Var17 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 16);
                du4Var17.x = obj;
                return du4Var17;
            case 17:
                du4 du4Var18 = new du4(this.z, this.A, ja3Var, (String) obj2);
                du4Var18.x = obj;
                return du4Var18;
            case 18:
                du4 du4Var19 = new du4(this.z, (String) obj2, this.A, ja3Var, (byte) 18);
                du4Var19.x = obj;
                return du4Var19;
            case 19:
                du4 du4Var20 = new du4(this.z, (String) obj2, this.A, ja3Var, (byte) 19);
                du4Var20.x = obj;
                return du4Var20;
            case 20:
                du4 du4Var21 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 20);
                du4Var21.x = obj;
                return du4Var21;
            case 21:
                du4 du4Var22 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 21);
                du4Var22.x = obj;
                return du4Var22;
            case 22:
                du4 du4Var23 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 22);
                du4Var23.x = obj;
                return du4Var23;
            case 23:
                du4 du4Var24 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 23);
                du4Var24.x = obj;
                return du4Var24;
            case 24:
                du4 du4Var25 = new du4((String) obj2, this.z, this.A, ja3Var, (byte) 24);
                du4Var25.x = obj;
                return du4Var25;
            default:
                return new du4(this.z, this.A, (List) this.x, (ea8) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x02bb  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v41 java.lang.Object, still in use, count: 2, list:
          (r1v41 java.lang.Object) from 0x02b7: PHI (r1 I:??) = (r1v38 java.lang.Object), (r1v41 java.lang.Object) binds: [B:102:0x02b6, B:400:0x02b7] A[DONT_GENERATE, DONT_INLINE]
          (r1v41 java.lang.Object) from 0x02ab: CHECK_CAST (l1f) (r1v41 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r50) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 2090
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.du4.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du4(int i, int i2, ja3 ja3Var, String str) {
        super(2, ja3Var);
        this.w = (byte) 17;
        this.z = i;
        this.A = i2;
        this.y = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ du4(int i, String str, int i2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = i;
        this.y = str;
        this.A = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ du4(String str, int i, int i2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = i;
        this.A = i2;
    }
}
