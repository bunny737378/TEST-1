package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class mqi extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mqi(ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
    }

    private final Object A(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT\n            date(datetime(wh.watched_at, 'localtime')) AS dayKey,\n            COALESCE(SUM(CASE WHEN wh.media_type = 'movie'   THEN COALESCE(wh.runtime, (SELECT s.runtime FROM shows s WHERE s.backend_id = wh.media_backend_id AND s.anime_type = 'movie'), 0) ELSE 0 END), 0) AS movieMinutes,\n            COALESCE(SUM(CASE WHEN wh.media_type = 'episode' THEN COALESCE(wh.runtime, sh.runtime, 0) ELSE 0 END), 0) AS episodeMinutes,\n            SUM(CASE WHEN wh.media_type = 'movie'   THEN 1 ELSE 0 END) AS movieCount,\n            SUM(CASE WHEN wh.media_type = 'episode' THEN 1 ELSE 0 END) AS episodeCount\n        FROM watch_history wh\n        LEFT JOIN shows sh ON wh.media_type = 'episode' AND sh.backend_id = wh.show_backend_id\n        WHERE wh.watched_at != 'unknown'\n        AND date(datetime(wh.watched_at, 'localtime')) IS NOT NULL\n        GROUP BY dayKey\n    ");
        try {
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new gn3(jjdVarF0.L(0), (int) jjdVarF0.getLong(1), (int) jjdVarF0.getLong(2), (int) jjdVarF0.getLong(3), (int) jjdVarF0.getLong(4)));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object z(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT * FROM user_comments ORDER BY created_at DESC LIMIT ?");
        try {
            jjdVarF0.e(1, 10L);
            int iP = dtk.p(jjdVarF0, "comment_id");
            int iP2 = dtk.p(jjdVarF0, "parent_id");
            int iP3 = dtk.p(jjdVarF0, "comment_text");
            int iP4 = dtk.p(jjdVarF0, "spoiler");
            int iP5 = dtk.p(jjdVarF0, "review");
            int iP6 = dtk.p(jjdVarF0, "user_rating");
            int iP7 = dtk.p(jjdVarF0, "likes");
            int iP8 = dtk.p(jjdVarF0, "reply_count");
            int iP9 = dtk.p(jjdVarF0, "language");
            int iP10 = dtk.p(jjdVarF0, "created_at");
            int iP11 = dtk.p(jjdVarF0, "updated_at");
            int iP12 = dtk.p(jjdVarF0, "item_type");
            int iP13 = dtk.p(jjdVarF0, "item_trakt_id");
            int iP14 = dtk.p(jjdVarF0, "item_title");
            int iP15 = dtk.p(jjdVarF0, "item_year");
            int iP16 = dtk.p(jjdVarF0, "tmdb_id");
            int iP17 = dtk.p(jjdVarF0, "show_trakt_id");
            int iP18 = dtk.p(jjdVarF0, "show_title");
            int iP19 = dtk.p(jjdVarF0, "season_number");
            int iP20 = dtk.p(jjdVarF0, "episode_number");
            int iP21 = dtk.p(jjdVarF0, "episode_title");
            int iP22 = dtk.p(jjdVarF0, "list_slug");
            int iP23 = dtk.p(jjdVarF0, "list_owner_slug");
            int iP24 = dtk.p(jjdVarF0, "poster_url");
            int iP25 = dtk.p(jjdVarF0, "gif_url");
            int iP26 = dtk.p(jjdVarF0, "gif_width");
            int iP27 = dtk.p(jjdVarF0, "gif_height");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                long j = jjdVarF0.getLong(iP);
                long j2 = jjdVarF0.getLong(iP2);
                String strL = jjdVarF0.L(iP3);
                int i = iP;
                int i2 = iP2;
                boolean z = ((int) jjdVarF0.getLong(iP4)) != 0;
                int i3 = iP3;
                boolean z2 = ((int) jjdVarF0.getLong(iP5)) != 0;
                Integer num = jjdVarF0.isNull(iP6) ? null : new Integer((int) jjdVarF0.getLong(iP6));
                int i4 = (int) jjdVarF0.getLong(iP7);
                int i5 = iP4;
                int i6 = (int) jjdVarF0.getLong(iP8);
                String strL2 = jjdVarF0.isNull(iP9) ? null : jjdVarF0.L(iP9);
                String strL3 = jjdVarF0.L(iP10);
                String strL4 = jjdVarF0.L(iP11);
                String strL5 = jjdVarF0.L(iP12);
                long j3 = jjdVarF0.getLong(iP13);
                String strL6 = jjdVarF0.isNull(iP14) ? null : jjdVarF0.L(iP14);
                int i7 = iP15;
                Integer num2 = jjdVarF0.isNull(i7) ? null : new Integer((int) jjdVarF0.getLong(i7));
                iP16 = iP16;
                Integer num3 = jjdVarF0.isNull(iP16) ? null : new Integer((int) jjdVarF0.getLong(iP16));
                iP17 = iP17;
                Long l = jjdVarF0.isNull(iP17) ? null : new Long(jjdVarF0.getLong(iP17));
                int i8 = iP18;
                String strL7 = jjdVarF0.isNull(i8) ? null : jjdVarF0.L(i8);
                iP19 = iP19;
                Integer num4 = jjdVarF0.isNull(iP19) ? null : new Integer((int) jjdVarF0.getLong(iP19));
                iP20 = iP20;
                Integer num5 = jjdVarF0.isNull(iP20) ? null : new Integer((int) jjdVarF0.getLong(iP20));
                int i9 = iP21;
                String strL8 = jjdVarF0.isNull(i9) ? null : jjdVarF0.L(i9);
                iP22 = iP22;
                String strL9 = jjdVarF0.isNull(iP22) ? null : jjdVarF0.L(iP22);
                iP21 = i9;
                int i10 = iP23;
                String strL10 = jjdVarF0.isNull(i10) ? null : jjdVarF0.L(i10);
                iP23 = i10;
                int i11 = iP24;
                String strL11 = jjdVarF0.isNull(i11) ? null : jjdVarF0.L(i11);
                iP24 = i11;
                int i12 = iP25;
                String strL12 = jjdVarF0.isNull(i12) ? null : jjdVarF0.L(i12);
                iP25 = i12;
                int i13 = iP26;
                int i14 = iP27;
                arrayList.add(new rti(j, j2, strL, z, z2, num, i4, i6, strL2, strL3, strL4, strL5, j3, strL6, num2, num3, l, strL7, num4, num5, strL8, strL9, strL10, strL11, strL12, jjdVarF0.isNull(i13) ? null : new Integer((int) jjdVarF0.getLong(i13)), jjdVarF0.isNull(i14) ? null : new Integer((int) jjdVarF0.getLong(i14))));
                iP3 = i3;
                iP27 = i14;
                iP15 = i7;
                iP18 = i8;
                iP2 = i2;
                iP4 = i5;
                iP26 = i13;
                iP = i;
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
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((mqi) v(ja3Var, bjdVar)).x(woiVar);
            case 1:
                return ((mqi) v(ja3Var, bjdVar)).x(woiVar);
            case 2:
                ((mqi) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 3:
                ((mqi) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 4:
                return ((mqi) v(ja3Var, bjdVar)).x(woiVar);
            case 5:
                return ((mqi) v(ja3Var, bjdVar)).x(woiVar);
            case 6:
                return ((mqi) v(ja3Var, bjdVar)).x(woiVar);
            case 7:
                return ((mqi) v(ja3Var, bjdVar)).x(woiVar);
            case 8:
                return ((mqi) v(ja3Var, bjdVar)).x(woiVar);
            case 9:
                ((mqi) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 10:
                return ((mqi) v(ja3Var, bjdVar)).x(woiVar);
            case 11:
                return ((mqi) v(ja3Var, bjdVar)).x(woiVar);
            case 12:
                return ((mqi) v(ja3Var, bjdVar)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((mqi) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 14:
                return ((mqi) v(ja3Var, bjdVar)).x(woiVar);
            case 15:
                return ((mqi) v(ja3Var, bjdVar)).x(woiVar);
            case 16:
                ((mqi) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            default:
                ((mqi) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                mqi mqiVar = new mqi(2, ja3Var, (byte) 0);
                mqiVar.x = obj;
                return mqiVar;
            case 1:
                mqi mqiVar2 = new mqi(2, ja3Var, (byte) 1);
                mqiVar2.x = obj;
                return mqiVar2;
            case 2:
                mqi mqiVar3 = new mqi(2, ja3Var, (byte) 2);
                mqiVar3.x = obj;
                return mqiVar3;
            case 3:
                mqi mqiVar4 = new mqi(2, ja3Var, (byte) 3);
                mqiVar4.x = obj;
                return mqiVar4;
            case 4:
                mqi mqiVar5 = new mqi(2, ja3Var, (byte) 4);
                mqiVar5.x = obj;
                return mqiVar5;
            case 5:
                mqi mqiVar6 = new mqi(2, ja3Var, (byte) 5);
                mqiVar6.x = obj;
                return mqiVar6;
            case 6:
                mqi mqiVar7 = new mqi(2, ja3Var, (byte) 6);
                mqiVar7.x = obj;
                return mqiVar7;
            case 7:
                mqi mqiVar8 = new mqi(2, ja3Var, (byte) 7);
                mqiVar8.x = obj;
                return mqiVar8;
            case 8:
                mqi mqiVar9 = new mqi(2, ja3Var, (byte) 8);
                mqiVar9.x = obj;
                return mqiVar9;
            case 9:
                mqi mqiVar10 = new mqi(2, ja3Var, (byte) 9);
                mqiVar10.x = obj;
                return mqiVar10;
            case 10:
                mqi mqiVar11 = new mqi(2, ja3Var, (byte) 10);
                mqiVar11.x = obj;
                return mqiVar11;
            case 11:
                mqi mqiVar12 = new mqi(2, ja3Var, (byte) 11);
                mqiVar12.x = obj;
                return mqiVar12;
            case 12:
                mqi mqiVar13 = new mqi(2, ja3Var, (byte) 12);
                mqiVar13.x = obj;
                return mqiVar13;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                mqi mqiVar14 = new mqi(2, ja3Var, (byte) 13);
                mqiVar14.x = obj;
                return mqiVar14;
            case 14:
                mqi mqiVar15 = new mqi(2, ja3Var, (byte) 14);
                mqiVar15.x = obj;
                return mqiVar15;
            case 15:
                mqi mqiVar16 = new mqi(2, ja3Var, (byte) 15);
                mqiVar16.x = obj;
                return mqiVar16;
            case 16:
                mqi mqiVar17 = new mqi(2, ja3Var, (byte) 16);
                mqiVar17.x = obj;
                return mqiVar17;
            default:
                mqi mqiVar18 = new mqi(2, ja3Var, (byte) 17);
                mqiVar18.x = obj;
                return mqiVar18;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        boolean z = false;
        z = false;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM unsynced_item ORDER BY last_failed_at DESC");
                try {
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
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        String strL = jjdVarF0.L(iP);
                        String strL2 = jjdVarF0.L(iP2);
                        String strL3 = jjdVarF0.L(iP3);
                        String strL4 = jjdVarF0.L(iP4);
                        int i = iP3;
                        int i2 = iP4;
                        boolean z2 = ((int) jjdVarF0.getLong(iP5)) != 0;
                        int i3 = (int) jjdVarF0.getLong(iP6);
                        String strL5 = jjdVarF0.L(iP7);
                        Integer num = jjdVarF0.isNull(iP8) ? null : new Integer((int) jjdVarF0.getLong(iP8));
                        String strL6 = jjdVarF0.isNull(iP9) ? null : jjdVarF0.L(iP9);
                        String strL7 = jjdVarF0.L(iP10);
                        String strL8 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                        boolean z3 = ((int) jjdVarF0.getLong(iP12)) != 0;
                        int i4 = (int) jjdVarF0.getLong(iP13);
                        long j = jjdVarF0.getLong(iP14);
                        int i5 = iP15;
                        long j2 = jjdVarF0.getLong(i5);
                        int i6 = iP16;
                        int i7 = iP17;
                        int i8 = iP18;
                        arrayList.add(new oqi(strL, strL2, strL3, strL4, z2, i3, strL5, num, strL6, strL7, strL8, z3, i4, j, j2, jjdVarF0.isNull(i6) ? null : new Integer((int) jjdVarF0.getLong(i6)), jjdVarF0.isNull(i7) ? null : new Integer((int) jjdVarF0.getLong(i7)), jjdVarF0.isNull(i8) ? null : jjdVarF0.L(i8)));
                        iP = iP;
                        iP16 = i6;
                        iP17 = i7;
                        iP18 = i8;
                        iP3 = i;
                        iP4 = i2;
                        iP6 = iP6;
                        iP14 = iP14;
                        iP15 = i5;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("SELECT COUNT(DISTINCT tmdb_id || ':' || is_movie) FROM unsynced_item WHERE reason != 'UNREACHABLE'");
                try {
                    return lra.l(jjdVarF1, jjdVarF1.Z() ? (int) jjdVarF1.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF1.close();
                    throw th;
                }
            case 2:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("DELETE FROM unsynced_item WHERE item_key NOT IN (SELECT item_key FROM unsynced_item ORDER BY last_failed_at DESC LIMIT ?)");
                try {
                    jjdVarF2.e(1, 500L);
                    jjdVarF2.Z();
                    return woiVar;
                } finally {
                    jjdVarF2.close();
                }
            case 3:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("DELETE FROM user_comments");
                try {
                    jjdVarF3.Z();
                    return woiVar;
                } finally {
                    jjdVarF3.close();
                }
            case 4:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("SELECT * FROM user_comments");
                try {
                    int iP19 = dtk.p(jjdVarF4, "comment_id");
                    int iP20 = dtk.p(jjdVarF4, "parent_id");
                    int iP21 = dtk.p(jjdVarF4, "comment_text");
                    int iP22 = dtk.p(jjdVarF4, "spoiler");
                    int iP23 = dtk.p(jjdVarF4, "review");
                    int iP24 = dtk.p(jjdVarF4, "user_rating");
                    int iP25 = dtk.p(jjdVarF4, "likes");
                    int iP26 = dtk.p(jjdVarF4, "reply_count");
                    int iP27 = dtk.p(jjdVarF4, "language");
                    int iP28 = dtk.p(jjdVarF4, "created_at");
                    int iP29 = dtk.p(jjdVarF4, "updated_at");
                    int iP30 = dtk.p(jjdVarF4, "item_type");
                    int iP31 = dtk.p(jjdVarF4, "item_trakt_id");
                    int iP32 = dtk.p(jjdVarF4, "item_title");
                    int iP33 = dtk.p(jjdVarF4, "item_year");
                    int iP34 = dtk.p(jjdVarF4, "tmdb_id");
                    int iP35 = dtk.p(jjdVarF4, "show_trakt_id");
                    int iP36 = dtk.p(jjdVarF4, "show_title");
                    int iP37 = dtk.p(jjdVarF4, "season_number");
                    int iP38 = dtk.p(jjdVarF4, "episode_number");
                    int iP39 = dtk.p(jjdVarF4, "episode_title");
                    int iP40 = dtk.p(jjdVarF4, "list_slug");
                    int iP41 = dtk.p(jjdVarF4, "list_owner_slug");
                    int iP42 = dtk.p(jjdVarF4, "poster_url");
                    int iP43 = dtk.p(jjdVarF4, "gif_url");
                    int iP44 = dtk.p(jjdVarF4, "gif_width");
                    int iP45 = dtk.p(jjdVarF4, "gif_height");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF4.Z()) {
                        long j3 = jjdVarF4.getLong(iP19);
                        long j4 = jjdVarF4.getLong(iP20);
                        String strL9 = jjdVarF4.L(iP21);
                        int i9 = iP21;
                        int i10 = iP20;
                        boolean z4 = ((int) jjdVarF4.getLong(iP22)) != 0;
                        boolean z5 = ((int) jjdVarF4.getLong(iP23)) != 0;
                        Integer num2 = jjdVarF4.isNull(iP24) ? null : new Integer((int) jjdVarF4.getLong(iP24));
                        int i11 = (int) jjdVarF4.getLong(iP25);
                        int i12 = iP25;
                        int i13 = iP24;
                        int i14 = (int) jjdVarF4.getLong(iP26);
                        String strL10 = jjdVarF4.isNull(iP27) ? null : jjdVarF4.L(iP27);
                        String strL11 = jjdVarF4.L(iP28);
                        String strL12 = jjdVarF4.L(iP29);
                        String strL13 = jjdVarF4.L(iP30);
                        long j5 = jjdVarF4.getLong(iP31);
                        String strL14 = jjdVarF4.isNull(iP32) ? null : jjdVarF4.L(iP32);
                        int i15 = iP33;
                        Integer num3 = jjdVarF4.isNull(i15) ? null : new Integer((int) jjdVarF4.getLong(i15));
                        int i16 = iP34;
                        Integer num4 = jjdVarF4.isNull(i16) ? null : new Integer((int) jjdVarF4.getLong(i16));
                        int i17 = iP35;
                        Long l = jjdVarF4.isNull(i17) ? null : new Long(jjdVarF4.getLong(i17));
                        int i18 = iP36;
                        String strL15 = jjdVarF4.isNull(i18) ? null : jjdVarF4.L(i18);
                        iP37 = iP37;
                        Integer num5 = jjdVarF4.isNull(iP37) ? null : new Integer((int) jjdVarF4.getLong(iP37));
                        iP38 = iP38;
                        Integer num6 = jjdVarF4.isNull(iP38) ? null : new Integer((int) jjdVarF4.getLong(iP38));
                        int i19 = iP39;
                        String strL16 = jjdVarF4.isNull(i19) ? null : jjdVarF4.L(i19);
                        int i20 = iP40;
                        String strL17 = jjdVarF4.isNull(i20) ? null : jjdVarF4.L(i20);
                        iP39 = i19;
                        int i21 = iP41;
                        String strL18 = jjdVarF4.isNull(i21) ? null : jjdVarF4.L(i21);
                        iP41 = i21;
                        int i22 = iP42;
                        String strL19 = jjdVarF4.isNull(i22) ? null : jjdVarF4.L(i22);
                        iP42 = i22;
                        int i23 = iP43;
                        String strL20 = jjdVarF4.isNull(i23) ? null : jjdVarF4.L(i23);
                        iP43 = i23;
                        iP44 = iP44;
                        int i24 = iP45;
                        arrayList2.add(new rti(j3, j4, strL9, z4, z5, num2, i11, i14, strL10, strL11, strL12, strL13, j5, strL14, num3, num4, l, strL15, num5, num6, strL16, strL17, strL18, strL19, strL20, jjdVarF4.isNull(iP44) ? null : new Integer((int) jjdVarF4.getLong(iP44)), jjdVarF4.isNull(i24) ? null : new Integer((int) jjdVarF4.getLong(i24))));
                        iP30 = iP30;
                        iP34 = i16;
                        iP36 = i18;
                        iP40 = i20;
                        iP19 = iP19;
                        iP45 = i24;
                        iP33 = i15;
                        iP24 = i13;
                        iP31 = iP31;
                        iP20 = i10;
                        iP21 = i9;
                        iP25 = i12;
                        iP32 = iP32;
                        iP35 = i17;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF4.close();
                }
            case 5:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0("SELECT comment_id FROM user_comments");
                try {
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF5.Z()) {
                        arrayList3.add(new Long(jjdVarF5.getLong(0)));
                    }
                    jjdVarF5.close();
                    return arrayList3;
                } catch (Throwable th2) {
                    jjdVarF5.close();
                    throw th2;
                }
            case 6:
                bjd bjdVar7 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF6 = bjdVar7.f0("SELECT * FROM user_comments ORDER BY created_at DESC");
                try {
                    int iP46 = dtk.p(jjdVarF6, "comment_id");
                    int iP47 = dtk.p(jjdVarF6, "parent_id");
                    int iP48 = dtk.p(jjdVarF6, "comment_text");
                    int iP49 = dtk.p(jjdVarF6, "spoiler");
                    int iP50 = dtk.p(jjdVarF6, "review");
                    int iP51 = dtk.p(jjdVarF6, "user_rating");
                    int iP52 = dtk.p(jjdVarF6, "likes");
                    int iP53 = dtk.p(jjdVarF6, "reply_count");
                    int iP54 = dtk.p(jjdVarF6, "language");
                    int iP55 = dtk.p(jjdVarF6, "created_at");
                    int iP56 = dtk.p(jjdVarF6, "updated_at");
                    int iP57 = dtk.p(jjdVarF6, "item_type");
                    int iP58 = dtk.p(jjdVarF6, "item_trakt_id");
                    int iP59 = dtk.p(jjdVarF6, "item_title");
                    int iP60 = dtk.p(jjdVarF6, "item_year");
                    int iP61 = dtk.p(jjdVarF6, "tmdb_id");
                    int iP62 = dtk.p(jjdVarF6, "show_trakt_id");
                    int iP63 = dtk.p(jjdVarF6, "show_title");
                    int iP64 = dtk.p(jjdVarF6, "season_number");
                    int iP65 = dtk.p(jjdVarF6, "episode_number");
                    int iP66 = dtk.p(jjdVarF6, "episode_title");
                    int iP67 = dtk.p(jjdVarF6, "list_slug");
                    int iP68 = dtk.p(jjdVarF6, "list_owner_slug");
                    int iP69 = dtk.p(jjdVarF6, "poster_url");
                    int iP70 = dtk.p(jjdVarF6, "gif_url");
                    int iP71 = dtk.p(jjdVarF6, "gif_width");
                    int iP72 = dtk.p(jjdVarF6, "gif_height");
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF6.Z()) {
                        long j6 = jjdVarF6.getLong(iP46);
                        long j7 = jjdVarF6.getLong(iP47);
                        String strL21 = jjdVarF6.L(iP48);
                        int i25 = iP48;
                        int i26 = iP47;
                        boolean z6 = ((int) jjdVarF6.getLong(iP49)) != 0;
                        boolean z7 = ((int) jjdVarF6.getLong(iP50)) != 0;
                        Integer num7 = jjdVarF6.isNull(iP51) ? null : new Integer((int) jjdVarF6.getLong(iP51));
                        int i27 = (int) jjdVarF6.getLong(iP52);
                        int i28 = iP52;
                        int i29 = iP51;
                        int i30 = (int) jjdVarF6.getLong(iP53);
                        String strL22 = jjdVarF6.isNull(iP54) ? null : jjdVarF6.L(iP54);
                        String strL23 = jjdVarF6.L(iP55);
                        String strL24 = jjdVarF6.L(iP56);
                        String strL25 = jjdVarF6.L(iP57);
                        long j8 = jjdVarF6.getLong(iP58);
                        String strL26 = jjdVarF6.isNull(iP59) ? null : jjdVarF6.L(iP59);
                        int i31 = iP60;
                        Integer num8 = jjdVarF6.isNull(i31) ? null : new Integer((int) jjdVarF6.getLong(i31));
                        int i32 = iP61;
                        Integer num9 = jjdVarF6.isNull(i32) ? null : new Integer((int) jjdVarF6.getLong(i32));
                        int i33 = iP62;
                        Long l2 = jjdVarF6.isNull(i33) ? null : new Long(jjdVarF6.getLong(i33));
                        int i34 = iP63;
                        String strL27 = jjdVarF6.isNull(i34) ? null : jjdVarF6.L(i34);
                        iP64 = iP64;
                        Integer num10 = jjdVarF6.isNull(iP64) ? null : new Integer((int) jjdVarF6.getLong(iP64));
                        int i35 = iP65;
                        Integer num11 = jjdVarF6.isNull(i35) ? null : new Integer((int) jjdVarF6.getLong(i35));
                        int i36 = iP66;
                        String strL28 = jjdVarF6.isNull(i36) ? null : jjdVarF6.L(i36);
                        int i37 = iP67;
                        String strL29 = jjdVarF6.isNull(i37) ? null : jjdVarF6.L(i37);
                        int i38 = iP68;
                        String strL30 = jjdVarF6.isNull(i38) ? null : jjdVarF6.L(i38);
                        iP68 = i38;
                        int i39 = iP69;
                        String strL31 = jjdVarF6.isNull(i39) ? null : jjdVarF6.L(i39);
                        iP69 = i39;
                        int i40 = iP70;
                        String strL32 = jjdVarF6.isNull(i40) ? null : jjdVarF6.L(i40);
                        iP70 = i40;
                        int i41 = iP71;
                        int i42 = iP72;
                        arrayList4.add(new rti(j6, j7, strL21, z6, z7, num7, i27, i30, strL22, strL23, strL24, strL25, j8, strL26, num8, num9, l2, strL27, num10, num11, strL28, strL29, strL30, strL31, strL32, jjdVarF6.isNull(i41) ? null : new Integer((int) jjdVarF6.getLong(i41)), jjdVarF6.isNull(i42) ? null : new Integer((int) jjdVarF6.getLong(i42))));
                        iP57 = iP57;
                        iP56 = iP56;
                        iP72 = i42;
                        iP61 = i32;
                        iP60 = i31;
                        iP51 = i29;
                        iP55 = iP55;
                        iP62 = i33;
                        iP63 = i34;
                        iP65 = i35;
                        iP66 = i36;
                        iP67 = i37;
                        iP47 = i26;
                        iP48 = i25;
                        iP52 = i28;
                        iP58 = iP58;
                        iP71 = i41;
                        iP46 = iP46;
                        break;
                    }
                    return arrayList4;
                } finally {
                    jjdVarF6.close();
                }
            case 7:
                return z(obj);
            case 8:
                bjd bjdVar8 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF7 = bjdVar8.f0("\n        SELECT EXISTS(SELECT 1 FROM watch_history)\n            OR EXISTS(SELECT 1 FROM movies WHERE watchlisted_at IS NOT NULL OR user_rating IS NOT NULL OR plays > 0)\n            OR EXISTS(SELECT 1 FROM shows WHERE watchlisted_at IS NOT NULL OR is_in_watchlist = 1 OR user_rating IS NOT NULL OR plays > 0 OR completed_episodes > 0)\n            OR EXISTS(SELECT 1 FROM episodes WHERE is_watched = 1 OR user_rating IS NOT NULL)\n            OR EXISTS(SELECT 1 FROM local_lists)\n            OR EXISTS(SELECT 1 FROM collected_items)\n            OR EXISTS(SELECT 1 FROM favourite_items)\n        ");
                try {
                    if (jjdVarF7.Z() && ((int) jjdVarF7.getLong(0)) != 0) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    jjdVarF7.close();
                }
            case 9:
                bjd bjdVar9 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF8 = bjdVar9.f0("DELETE FROM watch_history WHERE provenance = 'SYNCED' AND EXISTS (SELECT 1 FROM watch_history w2 WHERE w2.backend_history_id IN ('local_u_' || watch_history.backend_history_id, 'local_r_' || watch_history.backend_history_id))");
                try {
                    jjdVarF8.Z();
                    return woiVar;
                } finally {
                    jjdVarF8.close();
                }
            case 10:
                bjd bjdVar10 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF9 = bjdVar10.f0("\n        SELECT show_backend_id AS showBackendId, season_number AS seasonNumber,\n            episode_number AS episodeNumber, MAX(watched_at) AS maxWatchedAt\n        FROM watch_history\n        WHERE media_type = 'episode' AND watched_at != 'unknown' AND watched_at NOT LIKE '1970-01-01%'\n            AND show_backend_id IS NOT NULL AND season_number IS NOT NULL AND episode_number IS NOT NULL\n        GROUP BY show_backend_id, season_number, episode_number\n        ");
                try {
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF9.Z()) {
                        arrayList5.add(new pv4(jjdVarF9.L(0), (int) jjdVarF9.getLong(1), (int) jjdVarF9.getLong(2), jjdVarF9.L(3)));
                    }
                    jjdVarF9.close();
                    return arrayList5;
                } catch (Throwable th3) {
                    jjdVarF9.close();
                    throw th3;
                }
            case 11:
                bjd bjdVar11 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF10 = bjdVar11.f0("SELECT id, media_title AS mediaTitle, show_title AS showTitle FROM watch_history WHERE media_title LIKE '%&%;%' OR show_title LIKE '%&%;%'");
                try {
                    ArrayList arrayList6 = new ArrayList();
                    while (jjdVarF10.Z()) {
                        arrayList6.add(new oe6(jjdVarF10.getLong(0), jjdVarF10.isNull(1) ? null : jjdVarF10.L(1), jjdVarF10.isNull(2) ? null : jjdVarF10.L(2)));
                        break;
                    }
                    return arrayList6;
                } finally {
                    jjdVarF10.close();
                }
            case 12:
                bjd bjdVar12 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF11 = bjdVar12.f0("SELECT COUNT(*) FROM watch_history");
                try {
                    return lra.l(jjdVarF11, jjdVarF11.Z() ? (int) jjdVarF11.getLong(0) : 0);
                } catch (Throwable th4) {
                    jjdVarF11.close();
                    throw th4;
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                bjd bjdVar13 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF12 = bjdVar13.f0("UPDATE watch_history SET backend_history_id = 'local_u_' || backend_history_id, provenance = 'UNBOUND' WHERE provenance = 'SYNCED'");
                try {
                    jjdVarF12.Z();
                    return woiVar;
                } finally {
                    jjdVarF12.close();
                }
            case 14:
                bjd bjdVar14 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF13 = bjdVar14.f0("SELECT COUNT(*) FROM watch_history");
                try {
                    return lra.l(jjdVarF13, jjdVarF13.Z() ? (int) jjdVarF13.getLong(0) : 0);
                } catch (Throwable th5) {
                    jjdVarF13.close();
                    throw th5;
                }
            case 15:
                return A(obj);
            case 16:
                bjd bjdVar15 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF14 = bjdVar15.f0("UPDATE watch_history SET seed_attempts = 0 WHERE seed_attempts > 0");
                try {
                    jjdVarF14.Z();
                    return woiVar;
                } finally {
                    jjdVarF14.close();
                }
            default:
                bjd bjdVar16 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF15 = bjdVar16.f0("DELETE FROM watch_providers");
                try {
                    jjdVarF15.Z();
                    return woiVar;
                } finally {
                    jjdVarF15.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mqi(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}
