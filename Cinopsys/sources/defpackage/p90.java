package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p90 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p90(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    private final Object A(Object obj) throws Exception {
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

    private final Object B(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT DISTINCT parent_show_backend_id || ':' || season_number || ':' || COALESCE(episode_number, -1)\n        FROM local_list_items\n        WHERE media_type IN ('SEASON', 'EPISODE')\n        AND parent_show_backend_id IS NOT NULL\n        AND season_number IS NOT NULL\n        AND list_local_id NOT IN (SELECT local_id FROM local_lists WHERE list_type IN ('auto', 'recommendations', 'recommendation', 'favorite', 'dynamic', 'external'))\n        ");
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

    private final Object C(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT backend_id, plays FROM movies WHERE plays > 0");
        try {
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new eu9(jjdVarF0.L(0), (int) jjdVarF0.getLong(1)));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object E(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT backend_id, watched_at FROM movies WHERE watched_at IS NOT NULL");
        try {
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new gu9(jjdVarF0.L(0), jjdVarF0.L(1)));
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
        jjd jjdVarF0 = bjdVar.f0("SELECT backend_id, plays FROM movies WHERE plays > 0");
        try {
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new eu9(jjdVarF0.L(0), (int) jjdVarF0.getLong(1)));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object G(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT backend_id, user_rating_precise FROM movies WHERE user_rating_precise IS NOT NULL");
        try {
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new apb(jjdVarF0.L(0), jjdVarF0.getDouble(1)));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object H(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT backend_id, user_rating FROM movies WHERE user_rating IS NOT NULL");
        try {
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new fu9(jjdVarF0.L(0), (int) jjdVarF0.getLong(1)));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object I(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT COUNT(*) FROM movies WHERE watch_state = 'WATCHLIST'");
        try {
            return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object J(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT backend_id || ':' || season_number || ':' || episode_number FROM notes\n        WHERE media_type IN ('SEASON', 'EPISODE')\n        ");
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

    private final Object K(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT * FROM people");
        try {
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "backend_id");
            int iP3 = dtk.p(jjdVarF0, "tmdb_id");
            int iP4 = dtk.p(jjdVarF0, "imdb_id");
            int iP5 = dtk.p(jjdVarF0, "slug");
            int iP6 = dtk.p(jjdVarF0, "name");
            int iP7 = dtk.p(jjdVarF0, "headshot_url");
            int iP8 = dtk.p(jjdVarF0, "known_for");
            int iP9 = dtk.p(jjdVarF0, "birthday");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new jgb(jjdVarF0.getLong(iP), jjdVarF0.isNull(iP2) ? null : jjdVarF0.L(iP2), jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3)), jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4), jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5), jjdVarF0.L(iP6), jjdVarF0.isNull(iP7) ? null : jjdVarF0.L(iP7), jjdVarF0.isNull(iP8) ? null : jjdVarF0.L(iP8), jjdVarF0.isNull(iP9) ? null : jjdVarF0.L(iP9)));
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object L(Object obj) {
        j0d j0dVar = (j0d) this.x;
        d26.N(obj);
        return Boolean.valueOf(j0dVar == j0d.q);
    }

    private final Object M(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT * FROM seasons WHERE user_rating IS NOT NULL AND rating_remote_confirmed = 0");
        try {
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "show_backend_id");
            int iP3 = dtk.p(jjdVarF0, "season_number");
            int iP4 = dtk.p(jjdVarF0, "backend_id");
            int iP5 = dtk.p(jjdVarF0, "tmdb_id");
            int iP6 = dtk.p(jjdVarF0, "aired_episodes");
            int iP7 = dtk.p(jjdVarF0, "completed_episodes");
            int iP8 = dtk.p(jjdVarF0, "is_in_watchlist");
            int iP9 = dtk.p(jjdVarF0, "watchlisted_at");
            int iP10 = dtk.p(jjdVarF0, "last_watched_at");
            int iP11 = dtk.p(jjdVarF0, "user_rating");
            int iP12 = dtk.p(jjdVarF0, "user_rating_precise");
            int iP13 = dtk.p(jjdVarF0, "rated_at");
            int iP14 = dtk.p(jjdVarF0, "tvdb_id");
            int iP15 = dtk.p(jjdVarF0, "rating_remote_confirmed");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                long j = jjdVarF0.getLong(iP);
                String strL = jjdVarF0.L(iP2);
                int i = iP14;
                ArrayList arrayList2 = arrayList;
                int i2 = iP15;
                arrayList2.add(new xzd(j, strL, (int) jjdVarF0.getLong(iP3), jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4), jjdVarF0.isNull(iP5) ? null : new Integer((int) jjdVarF0.getLong(iP5)), jjdVarF0.isNull(iP6) ? null : new Integer((int) jjdVarF0.getLong(iP6)), jjdVarF0.isNull(iP7) ? null : new Integer((int) jjdVarF0.getLong(iP7)), ((int) jjdVarF0.getLong(iP8)) != 0, jjdVarF0.isNull(iP9) ? null : jjdVarF0.L(iP9), jjdVarF0.isNull(iP10) ? null : jjdVarF0.L(iP10), jjdVarF0.isNull(iP11) ? null : new Integer((int) jjdVarF0.getLong(iP11)), jjdVarF0.isNull(iP12) ? null : new Double(jjdVarF0.getDouble(iP12)), jjdVarF0.isNull(iP13) ? null : jjdVarF0.L(iP13), jjdVarF0.isNull(i) ? null : jjdVarF0.L(i), ((int) jjdVarF0.getLong(i2)) != 0));
                iP14 = i;
                iP15 = i2;
                iP2 = iP2;
                iP3 = iP3;
                iP = iP;
                arrayList = arrayList2;
                iP4 = iP4;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object N(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT * FROM shows WHERE user_rating IS NOT NULL AND rating_remote_confirmed = 0");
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
                int i = iP2;
                iP14 = iP14;
                int i2 = iP3;
                boolean z = true;
                boolean z2 = ((int) jjdVarF0.getLong(iP14)) != 0;
                int i3 = iP15;
                int i4 = iP4;
                if (((int) jjdVarF0.getLong(i3)) == 0) {
                    z = false;
                }
                int i5 = iP16;
                Integer num4 = jjdVarF0.isNull(i5) ? null : new Integer((int) jjdVarF0.getLong(i5));
                int i6 = iP17;
                Double d = jjdVarF0.isNull(i6) ? null : new Double(jjdVarF0.getDouble(i6));
                int i7 = iP18;
                Integer num5 = jjdVarF0.isNull(i7) ? null : new Integer((int) jjdVarF0.getLong(i7));
                int i8 = iP19;
                Integer num6 = jjdVarF0.isNull(i8) ? null : new Integer((int) jjdVarF0.getLong(i8));
                int i9 = iP20;
                int i10 = (int) jjdVarF0.getLong(i9);
                int i11 = iP21;
                String strL10 = jjdVarF0.isNull(i11) ? null : jjdVarF0.L(i11);
                Double d2 = d;
                int i12 = iP22;
                String strL11 = jjdVarF0.isNull(i12) ? null : jjdVarF0.L(i12);
                iP22 = i12;
                int i13 = iP23;
                String strL12 = jjdVarF0.isNull(i13) ? null : jjdVarF0.L(i13);
                iP23 = i13;
                int i14 = iP24;
                String strL13 = jjdVarF0.isNull(i14) ? null : jjdVarF0.L(i14);
                iP24 = i14;
                int i15 = iP25;
                long j2 = jjdVarF0.getLong(i15);
                iP25 = i15;
                int i16 = iP26;
                Long l = jjdVarF0.isNull(i16) ? null : new Long(jjdVarF0.getLong(i16));
                int i17 = iP27;
                Integer num7 = jjdVarF0.isNull(i17) ? null : new Integer((int) jjdVarF0.getLong(i17));
                int i18 = iP28;
                Double d3 = jjdVarF0.isNull(i18) ? null : new Double(jjdVarF0.getDouble(i18));
                int i19 = iP29;
                int i20 = (int) jjdVarF0.getLong(i19);
                int i21 = iP30;
                String strL14 = jjdVarF0.isNull(i21) ? null : jjdVarF0.L(i21);
                iP29 = i19;
                int i22 = iP31;
                String strL15 = jjdVarF0.isNull(i22) ? null : jjdVarF0.L(i22);
                iP31 = i22;
                int i23 = iP32;
                String strL16 = jjdVarF0.isNull(i23) ? null : jjdVarF0.L(i23);
                iP32 = i23;
                int i24 = iP33;
                int i25 = iP34;
                ArrayList arrayList2 = arrayList;
                arrayList2.add(new cze(j, strL, num, strL2, num2, strL3, strL4, strL5, num3, strL6, strL7, strL8, strL9, z2, z, num4, d2, num5, num6, i10, strL10, strL11, strL12, strL13, j2, l, num7, d3, i20, strL14, strL15, strL16, ((int) jjdVarF0.getLong(i24)) != 0, ((int) jjdVarF0.getLong(i25)) != 0));
                iP34 = i25;
                iP2 = i;
                iP19 = i8;
                iP21 = i11;
                iP20 = i9;
                iP27 = i17;
                iP28 = i18;
                iP30 = i21;
                iP3 = i2;
                iP26 = i16;
                iP33 = i24;
                arrayList = arrayList2;
                iP = iP;
                iP4 = i4;
                iP15 = i3;
                iP17 = i6;
                iP18 = i7;
                iP5 = iP5;
                iP16 = i5;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object z(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT * FROM local_lists ORDER BY updated_at DESC");
        try {
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "local_id");
            int iP3 = dtk.p(jjdVarF0, "backend_id");
            int iP4 = dtk.p(jjdVarF0, "slug");
            int iP5 = dtk.p(jjdVarF0, "name");
            int iP6 = dtk.p(jjdVarF0, "description");
            int iP7 = dtk.p(jjdVarF0, "privacy");
            int iP8 = dtk.p(jjdVarF0, "display_numbers");
            int iP9 = dtk.p(jjdVarF0, "allow_comments");
            int iP10 = dtk.p(jjdVarF0, "sort_by");
            int iP11 = dtk.p(jjdVarF0, "sort_how");
            int iP12 = dtk.p(jjdVarF0, "share_link");
            int iP13 = dtk.p(jjdVarF0, "item_count");
            int iP14 = dtk.p(jjdVarF0, "created_at");
            int iP15 = dtk.p(jjdVarF0, "updated_at");
            int iP16 = dtk.p(jjdVarF0, "is_dynamic");
            int iP17 = dtk.p(jjdVarF0, "has_local_order");
            int iP18 = dtk.p(jjdVarF0, "list_type");
            int iP19 = dtk.p(jjdVarF0, "media_type");
            int iP20 = dtk.p(jjdVarF0, "show_progress");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                long j = jjdVarF0.getLong(iP);
                String strL = jjdVarF0.L(iP2);
                String strL2 = jjdVarF0.isNull(iP3) ? null : jjdVarF0.L(iP3);
                String strL3 = jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4);
                String strL4 = jjdVarF0.L(iP5);
                String strL5 = jjdVarF0.isNull(iP6) ? null : jjdVarF0.L(iP6);
                String strL6 = jjdVarF0.L(iP7);
                int i = iP2;
                int i2 = iP3;
                boolean z = ((int) jjdVarF0.getLong(iP8)) != 0;
                boolean z2 = ((int) jjdVarF0.getLong(iP9)) != 0;
                String strL7 = jjdVarF0.L(iP10);
                String strL8 = jjdVarF0.L(iP11);
                String strL9 = jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12);
                int i3 = (int) jjdVarF0.getLong(iP13);
                String strL10 = jjdVarF0.L(iP14);
                int i4 = iP15;
                String strL11 = jjdVarF0.L(i4);
                int i5 = iP;
                int i6 = iP16;
                int i7 = iP17;
                int i8 = iP4;
                int i9 = iP18;
                int i10 = iP19;
                int i11 = iP20;
                arrayList.add(new za8(j, strL, strL2, strL3, strL4, strL5, strL6, z, z2, strL7, strL8, strL9, i3, strL10, strL11, ((int) jjdVarF0.getLong(i6)) != 0, ((int) jjdVarF0.getLong(i7)) != 0, jjdVarF0.isNull(i9) ? null : jjdVarF0.L(i9), jjdVarF0.isNull(i10) ? null : jjdVarF0.L(i10), ((int) jjdVarF0.getLong(i11)) != 0));
                iP = i5;
                iP15 = i4;
                iP16 = i6;
                iP20 = i11;
                iP19 = i10;
                iP4 = i8;
                iP2 = i;
                iP3 = i2;
                iP17 = i7;
                iP18 = i9;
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
        switch (b) {
            case 0:
                ((p90) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((p90) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 2:
                ((p90) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 3:
                ((p90) v((ja3) obj2, (up6) obj)).x(woiVar);
                return null;
            case 4:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 5:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 6:
                return ((p90) v((ja3) obj2, (c5g) obj)).x(woiVar);
            case 7:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 8:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 9:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 10:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 11:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 12:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 14:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 15:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 16:
                return ((p90) v((ja3) obj2, (m7h) obj)).x(woiVar);
            case 17:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 18:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 19:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 20:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 21:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 22:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 23:
                return ((p90) v((ja3) obj2, (a7a) obj)).x(woiVar);
            case 24:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 25:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 26:
                return ((p90) v((ja3) obj2, (j0d) obj)).x(woiVar);
            case 27:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 28:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                return ((p90) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                p90 p90Var = new p90(2, ja3Var, (byte) 0);
                p90Var.x = obj;
                return p90Var;
            case 1:
                p90 p90Var2 = new p90(2, ja3Var, (byte) 1);
                p90Var2.x = obj;
                return p90Var2;
            case 2:
                p90 p90Var3 = new p90(2, ja3Var, (byte) 2);
                p90Var3.x = obj;
                return p90Var3;
            case 3:
                p90 p90Var4 = new p90(2, ja3Var, (byte) 3);
                p90Var4.x = obj;
                return p90Var4;
            case 4:
                p90 p90Var5 = new p90(2, ja3Var, (byte) 4);
                p90Var5.x = obj;
                return p90Var5;
            case 5:
                p90 p90Var6 = new p90(2, ja3Var, (byte) 5);
                p90Var6.x = obj;
                return p90Var6;
            case 6:
                p90 p90Var7 = new p90(2, ja3Var, (byte) 6);
                p90Var7.x = obj;
                return p90Var7;
            case 7:
                p90 p90Var8 = new p90(2, ja3Var, (byte) 7);
                p90Var8.x = obj;
                return p90Var8;
            case 8:
                p90 p90Var9 = new p90(2, ja3Var, (byte) 8);
                p90Var9.x = obj;
                return p90Var9;
            case 9:
                p90 p90Var10 = new p90(2, ja3Var, (byte) 9);
                p90Var10.x = obj;
                return p90Var10;
            case 10:
                p90 p90Var11 = new p90(2, ja3Var, (byte) 10);
                p90Var11.x = obj;
                return p90Var11;
            case 11:
                p90 p90Var12 = new p90(2, ja3Var, (byte) 11);
                p90Var12.x = obj;
                return p90Var12;
            case 12:
                p90 p90Var13 = new p90(2, ja3Var, (byte) 12);
                p90Var13.x = obj;
                return p90Var13;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                p90 p90Var14 = new p90(2, ja3Var, (byte) 13);
                p90Var14.x = obj;
                return p90Var14;
            case 14:
                p90 p90Var15 = new p90(2, ja3Var, (byte) 14);
                p90Var15.x = obj;
                return p90Var15;
            case 15:
                p90 p90Var16 = new p90(2, ja3Var, (byte) 15);
                p90Var16.x = obj;
                return p90Var16;
            case 16:
                p90 p90Var17 = new p90(2, ja3Var, (byte) 16);
                p90Var17.x = obj;
                return p90Var17;
            case 17:
                p90 p90Var18 = new p90(2, ja3Var, (byte) 17);
                p90Var18.x = obj;
                return p90Var18;
            case 18:
                p90 p90Var19 = new p90(2, ja3Var, (byte) 18);
                p90Var19.x = obj;
                return p90Var19;
            case 19:
                p90 p90Var20 = new p90(2, ja3Var, (byte) 19);
                p90Var20.x = obj;
                return p90Var20;
            case 20:
                p90 p90Var21 = new p90(2, ja3Var, (byte) 20);
                p90Var21.x = obj;
                return p90Var21;
            case 21:
                p90 p90Var22 = new p90(2, ja3Var, (byte) 21);
                p90Var22.x = obj;
                return p90Var22;
            case 22:
                p90 p90Var23 = new p90(2, ja3Var, (byte) 22);
                p90Var23.x = obj;
                return p90Var23;
            case 23:
                p90 p90Var24 = new p90(2, ja3Var, (byte) 23);
                p90Var24.x = obj;
                return p90Var24;
            case 24:
                p90 p90Var25 = new p90(2, ja3Var, (byte) 24);
                p90Var25.x = obj;
                return p90Var25;
            case 25:
                p90 p90Var26 = new p90(2, ja3Var, (byte) 25);
                p90Var26.x = obj;
                return p90Var26;
            case 26:
                p90 p90Var27 = new p90(2, ja3Var, (byte) 26);
                p90Var27.x = obj;
                return p90Var27;
            case 27:
                p90 p90Var28 = new p90(2, ja3Var, (byte) 27);
                p90Var28.x = obj;
                return p90Var28;
            case 28:
                p90 p90Var29 = new p90(2, ja3Var, (byte) 28);
                p90Var29.x = obj;
                return p90Var29;
            default:
                p90 p90Var30 = new p90(2, ja3Var, (byte) 29);
                p90Var30.x = obj;
                return p90Var30;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Long l;
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                qpb qpbVar = y90.d;
                if (t3aVar.c(qpbVar) == null || ((l = (Long) t3aVar.c(qpbVar)) != null && l.longValue() == 0)) {
                    gu3 gu3Var = gu3.a;
                    t3aVar.f(qpbVar, new Long(gu3.A()));
                }
                return woiVar;
            case 1:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                qpb qpbVar2 = y90.f;
                Integer num = (Integer) t3aVar2.c(qpbVar2);
                t3aVar2.e(qpbVar2, new Integer((num != null ? num.intValue() : 0) + 1));
                return woiVar;
            case 2:
                t3a t3aVar3 = (t3a) this.x;
                d26.N(obj);
                qpb qpbVar3 = y90.e;
                Integer num2 = (Integer) t3aVar3.c(qpbVar3);
                t3aVar3.e(qpbVar3, new Integer((num2 != null ? num2.intValue() : 0) + 1));
                return woiVar;
            case 3:
                up6 up6Var = (up6) this.x;
                d26.N(obj);
                if (up6Var.N().c().getAttributes().d(wk1.b) != null) {
                    w46.o();
                }
                return null;
            case 4:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT COUNT(*) FROM collected_items ci\n        WHERE ci.item_media_type = 'MOVIE'\n        AND ci.remote_confirmed = 1\n        AND NOT EXISTS (SELECT 1 FROM movies m WHERE m.backend_id = ci.backend_id)\n    ");
                try {
                    return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 5:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT COUNT(*) FROM collected_items ci\n        WHERE ci.item_media_type = 'SHOW'\n        AND ci.remote_confirmed = 1\n        AND NOT EXISTS (SELECT 1 FROM shows s WHERE s.backend_id = ci.backend_id)\n    ");
                try {
                    return lra.l(jjdVarF1, jjdVarF1.Z() ? (int) jjdVarF1.getLong(0) : 0);
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
            case 6:
                c5g c5gVar = (c5g) this.x;
                d26.N(obj);
                return Boolean.valueOf(!(c5gVar instanceof gd5));
            case 7:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("SELECT * FROM episodes WHERE user_rating IS NOT NULL AND rating_remote_confirmed = 0");
                try {
                    int iP = dtk.p(jjdVarF2, "id");
                    int iP2 = dtk.p(jjdVarF2, "show_backend_id");
                    int iP3 = dtk.p(jjdVarF2, "season_number");
                    int iP4 = dtk.p(jjdVarF2, "episode_number");
                    int iP5 = dtk.p(jjdVarF2, "backend_id");
                    int iP6 = dtk.p(jjdVarF2, "tmdb_id");
                    int iP7 = dtk.p(jjdVarF2, "imdb_id");
                    int iP8 = dtk.p(jjdVarF2, "first_aired");
                    int iP9 = dtk.p(jjdVarF2, "title");
                    int iP10 = dtk.p(jjdVarF2, "is_watched");
                    int iP11 = dtk.p(jjdVarF2, "watched_at");
                    int iP12 = dtk.p(jjdVarF2, "user_rating");
                    int iP13 = dtk.p(jjdVarF2, "user_rating_precise");
                    int iP14 = dtk.p(jjdVarF2, "rated_at");
                    int iP15 = dtk.p(jjdVarF2, "runtime");
                    int iP16 = dtk.p(jjdVarF2, "rating");
                    int iP17 = dtk.p(jjdVarF2, "plays");
                    int iP18 = dtk.p(jjdVarF2, "episode_type");
                    int iP19 = dtk.p(jjdVarF2, "tvdb_id");
                    int iP20 = dtk.p(jjdVarF2, "still_url");
                    int iP21 = dtk.p(jjdVarF2, "rating_remote_confirmed");
                    int iP22 = dtk.p(jjdVarF2, "watched_remote_confirmed");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF2.Z()) {
                        long j = jjdVarF2.getLong(iP);
                        int i = iP;
                        int i2 = iP2;
                        String strL = jjdVarF2.L(i2);
                        iP2 = i2;
                        ArrayList arrayList2 = arrayList;
                        int i3 = iP3;
                        int i4 = iP18;
                        int i5 = (int) jjdVarF2.getLong(i3);
                        int i6 = (int) jjdVarF2.getLong(iP4);
                        String strL2 = jjdVarF2.isNull(iP5) ? null : jjdVarF2.L(iP5);
                        Integer num3 = jjdVarF2.isNull(iP6) ? null : new Integer((int) jjdVarF2.getLong(iP6));
                        String strL3 = jjdVarF2.isNull(iP7) ? null : jjdVarF2.L(iP7);
                        String strL4 = jjdVarF2.isNull(iP8) ? null : jjdVarF2.L(iP8);
                        int i7 = iP9;
                        String strL5 = jjdVarF2.isNull(i7) ? null : jjdVarF2.L(i7);
                        int i8 = iP4;
                        int i9 = iP10;
                        boolean z = ((int) jjdVarF2.getLong(i9)) != 0;
                        String strL6 = jjdVarF2.isNull(iP11) ? null : jjdVarF2.L(iP11);
                        Integer num4 = jjdVarF2.isNull(iP12) ? null : new Integer((int) jjdVarF2.getLong(iP12));
                        Double d = jjdVarF2.isNull(iP13) ? null : new Double(jjdVarF2.getDouble(iP13));
                        String strL7 = jjdVarF2.isNull(iP14) ? null : jjdVarF2.L(iP14);
                        Integer num5 = jjdVarF2.isNull(iP15) ? null : new Integer((int) jjdVarF2.getLong(iP15));
                        Double d2 = jjdVarF2.isNull(iP16) ? null : new Double(jjdVarF2.getDouble(iP16));
                        int i10 = iP17;
                        int i11 = (int) jjdVarF2.getLong(i10);
                        String strL8 = jjdVarF2.isNull(i4) ? null : jjdVarF2.L(i4);
                        iP17 = i10;
                        iP19 = iP19;
                        String strL9 = jjdVarF2.isNull(iP19) ? null : jjdVarF2.L(iP19);
                        int i12 = iP21;
                        int i13 = iP22;
                        arrayList2.add(new lv4(j, strL, i5, i6, strL2, num3, strL3, strL4, strL5, z, strL6, num4, d, strL7, num5, d2, i11, strL8, strL9, jjdVarF2.isNull(iP20) ? null : jjdVarF2.L(iP20), ((int) jjdVarF2.getLong(i12)) != 0, ((int) jjdVarF2.getLong(i13)) != 0));
                        iP22 = i13;
                        iP5 = iP5;
                        iP4 = i8;
                        iP9 = i7;
                        iP10 = i9;
                        iP21 = i12;
                        arrayList = arrayList2;
                        iP = i;
                        iP18 = i4;
                        iP3 = i3;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF2.close();
                }
            case 8:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("SELECT show_backend_id, season_number, episode_number, user_rating, user_rating_precise FROM episodes WHERE user_rating IS NOT NULL");
                try {
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        arrayList3.add(new cw4(jjdVarF3.L(0), (int) jjdVarF3.getLong(1), (int) jjdVarF3.getLong(2), (int) jjdVarF3.getLong(3), jjdVarF3.isNull(4) ? null : new Double(jjdVarF3.getDouble(4))));
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF3.close();
                }
            case 9:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("\n        SELECT COUNT(*) FROM favourite_items fi\n        WHERE fi.item_media_type = 'MOVIE'\n        AND fi.remote_confirmed = 1\n        AND NOT EXISTS (SELECT 1 FROM movies m WHERE m.backend_id = fi.backend_id)\n        ");
                try {
                    return lra.l(jjdVarF4, jjdVarF4.Z() ? (int) jjdVarF4.getLong(0) : 0);
                } catch (Throwable th3) {
                    jjdVarF4.close();
                    throw th3;
                }
            case 10:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0("\n        SELECT COUNT(*) FROM favourite_items fi\n        WHERE fi.item_media_type = 'SHOW'\n        AND fi.remote_confirmed = 1\n        AND NOT EXISTS (SELECT 1 FROM shows s WHERE s.backend_id = fi.backend_id)\n        ");
                try {
                    return lra.l(jjdVarF5, jjdVarF5.Z() ? (int) jjdVarF5.getLong(0) : 0);
                } catch (Throwable th4) {
                    jjdVarF5.close();
                    throw th4;
                }
            case 11:
                bjd bjdVar7 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF6 = bjdVar7.f0("SELECT COUNT(*) FROM favourite_items");
                try {
                    return lra.l(jjdVarF6, jjdVarF6.Z() ? (int) jjdVarF6.getLong(0) : 0);
                } catch (Throwable th5) {
                    jjdVarF6.close();
                    throw th5;
                }
            case 12:
                bjd bjdVar8 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF7 = bjdVar8.f0("SELECT * FROM local_lists WHERE backend_id IS NULL ORDER BY created_at ASC");
                try {
                    int iP23 = dtk.p(jjdVarF7, "id");
                    int iP24 = dtk.p(jjdVarF7, "local_id");
                    int iP25 = dtk.p(jjdVarF7, "backend_id");
                    int iP26 = dtk.p(jjdVarF7, "slug");
                    int iP27 = dtk.p(jjdVarF7, "name");
                    int iP28 = dtk.p(jjdVarF7, "description");
                    int iP29 = dtk.p(jjdVarF7, "privacy");
                    int iP30 = dtk.p(jjdVarF7, "display_numbers");
                    int iP31 = dtk.p(jjdVarF7, "allow_comments");
                    int iP32 = dtk.p(jjdVarF7, "sort_by");
                    int iP33 = dtk.p(jjdVarF7, "sort_how");
                    int iP34 = dtk.p(jjdVarF7, "share_link");
                    int iP35 = dtk.p(jjdVarF7, "item_count");
                    int iP36 = dtk.p(jjdVarF7, "created_at");
                    int iP37 = dtk.p(jjdVarF7, "updated_at");
                    int iP38 = dtk.p(jjdVarF7, "is_dynamic");
                    int iP39 = dtk.p(jjdVarF7, "has_local_order");
                    int iP40 = dtk.p(jjdVarF7, "list_type");
                    int iP41 = dtk.p(jjdVarF7, "media_type");
                    int iP42 = dtk.p(jjdVarF7, "show_progress");
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF7.Z()) {
                        long j2 = jjdVarF7.getLong(iP23);
                        String strL10 = jjdVarF7.L(iP24);
                        String strL11 = jjdVarF7.isNull(iP25) ? null : jjdVarF7.L(iP25);
                        String strL12 = jjdVarF7.isNull(iP26) ? null : jjdVarF7.L(iP26);
                        String strL13 = jjdVarF7.L(iP27);
                        String strL14 = jjdVarF7.isNull(iP28) ? null : jjdVarF7.L(iP28);
                        String strL15 = jjdVarF7.L(iP29);
                        int i14 = iP23;
                        int i15 = iP25;
                        boolean z2 = ((int) jjdVarF7.getLong(iP30)) != 0;
                        boolean z3 = ((int) jjdVarF7.getLong(iP31)) != 0;
                        String strL16 = jjdVarF7.L(iP32);
                        String strL17 = jjdVarF7.L(iP33);
                        String strL18 = jjdVarF7.isNull(iP34) ? null : jjdVarF7.L(iP34);
                        int i16 = (int) jjdVarF7.getLong(iP35);
                        String strL19 = jjdVarF7.L(iP36);
                        int i17 = iP37;
                        String strL20 = jjdVarF7.L(i17);
                        int i18 = iP24;
                        int i19 = iP38;
                        boolean z4 = ((int) jjdVarF7.getLong(i19)) != 0;
                        int i20 = iP26;
                        int i21 = iP27;
                        int i22 = iP39;
                        int i23 = iP40;
                        int i24 = iP41;
                        int i25 = iP42;
                        arrayList4.add(new za8(j2, strL10, strL11, strL12, strL13, strL14, strL15, z2, z3, strL16, strL17, strL18, i16, strL19, strL20, z4, ((int) jjdVarF7.getLong(i22)) != 0, jjdVarF7.isNull(i23) ? null : jjdVarF7.L(i23), jjdVarF7.isNull(i24) ? null : jjdVarF7.L(i24), ((int) jjdVarF7.getLong(i25)) != 0));
                        iP26 = i20;
                        iP38 = i19;
                        iP39 = i22;
                        iP40 = i23;
                        iP41 = i24;
                        iP27 = i21;
                        iP24 = i18;
                        iP42 = i25;
                        iP23 = i14;
                        iP25 = i15;
                        iP37 = i17;
                        break;
                    }
                    return arrayList4;
                } finally {
                    jjdVarF7.close();
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return z(obj);
            case 14:
                return A(obj);
            case 15:
                return B(obj);
            case 16:
                m7h m7hVar = (m7h) this.x;
                d26.N(obj);
                return Boolean.valueOf(m7hVar.g);
            case 17:
                return C(obj);
            case 18:
                return E(obj);
            case 19:
                return F(obj);
            case 20:
                return G(obj);
            case 21:
                return H(obj);
            case 22:
                return I(obj);
            case 23:
                a7a a7aVar = (a7a) this.x;
                d26.N(obj);
                return Boolean.valueOf(a7aVar.b);
            case 24:
                return J(obj);
            case 25:
                return K(obj);
            case 26:
                return L(obj);
            case 27:
                return M(obj);
            case 28:
                return N(obj);
            default:
                bjd bjdVar9 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF8 = bjdVar9.f0("SELECT * FROM shows WHERE is_in_watchlist = 1 AND watchlist_remote_confirmed = 0");
                try {
                    int iP43 = dtk.p(jjdVarF8, "id");
                    int iP44 = dtk.p(jjdVarF8, "backend_id");
                    int iP45 = dtk.p(jjdVarF8, "tmdb_id");
                    int iP46 = dtk.p(jjdVarF8, "imdb_id");
                    int iP47 = dtk.p(jjdVarF8, "tvdb_id");
                    int iP48 = dtk.p(jjdVarF8, "slug");
                    int iP49 = dtk.p(jjdVarF8, "title");
                    int iP50 = dtk.p(jjdVarF8, "english_title");
                    int iP51 = dtk.p(jjdVarF8, "year");
                    int iP52 = dtk.p(jjdVarF8, "first_aired");
                    int iP53 = dtk.p(jjdVarF8, "airs_timezone");
                    int iP54 = dtk.p(jjdVarF8, "airs_day");
                    int iP55 = dtk.p(jjdVarF8, "airs_time");
                    int iP56 = dtk.p(jjdVarF8, "is_in_watchlist");
                    int iP57 = dtk.p(jjdVarF8, "is_anime");
                    int iP58 = dtk.p(jjdVarF8, "user_rating");
                    int iP59 = dtk.p(jjdVarF8, "user_rating_precise");
                    int iP60 = dtk.p(jjdVarF8, "aired_episodes");
                    int iP61 = dtk.p(jjdVarF8, "completed_episodes");
                    int iP62 = dtk.p(jjdVarF8, "specials_completed");
                    int iP63 = dtk.p(jjdVarF8, "last_watched_at");
                    int iP64 = dtk.p(jjdVarF8, "watchlisted_at");
                    int iP65 = dtk.p(jjdVarF8, "rated_at");
                    int iP66 = dtk.p(jjdVarF8, "backend_last_updated_at");
                    int iP67 = dtk.p(jjdVarF8, "updated_at");
                    int iP68 = dtk.p(jjdVarF8, "metadata_refreshed_at");
                    int iP69 = dtk.p(jjdVarF8, "runtime");
                    int iP70 = dtk.p(jjdVarF8, "rating");
                    int iP71 = dtk.p(jjdVarF8, "plays");
                    int iP72 = dtk.p(jjdVarF8, "status");
                    int iP73 = dtk.p(jjdVarF8, "anime_type");
                    int iP74 = dtk.p(jjdVarF8, "external_ids_json");
                    int iP75 = dtk.p(jjdVarF8, "watchlist_remote_confirmed");
                    int iP76 = dtk.p(jjdVarF8, "rating_remote_confirmed");
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF8.Z()) {
                        long j3 = jjdVarF8.getLong(iP43);
                        String strL21 = jjdVarF8.L(iP44);
                        Integer num6 = jjdVarF8.isNull(iP45) ? null : new Integer((int) jjdVarF8.getLong(iP45));
                        String strL22 = jjdVarF8.isNull(iP46) ? null : jjdVarF8.L(iP46);
                        Integer num7 = jjdVarF8.isNull(iP47) ? null : new Integer((int) jjdVarF8.getLong(iP47));
                        String strL23 = jjdVarF8.isNull(iP48) ? null : jjdVarF8.L(iP48);
                        String strL24 = jjdVarF8.L(iP49);
                        iP50 = iP50;
                        String strL25 = jjdVarF8.isNull(iP50) ? null : jjdVarF8.L(iP50);
                        Integer num8 = jjdVarF8.isNull(iP51) ? null : new Integer((int) jjdVarF8.getLong(iP51));
                        int i26 = iP52;
                        String strL26 = jjdVarF8.isNull(i26) ? null : jjdVarF8.L(i26);
                        int i27 = iP53;
                        String strL27 = jjdVarF8.isNull(i27) ? null : jjdVarF8.L(i27);
                        iP52 = i26;
                        int i28 = iP54;
                        String strL28 = jjdVarF8.isNull(i28) ? null : jjdVarF8.L(i28);
                        iP54 = i28;
                        iP55 = iP55;
                        String strL29 = jjdVarF8.isNull(iP55) ? null : jjdVarF8.L(iP55);
                        boolean z5 = ((int) jjdVarF8.getLong(iP56)) != 0;
                        boolean z6 = ((int) jjdVarF8.getLong(iP57)) != 0;
                        Integer num9 = jjdVarF8.isNull(iP58) ? null : new Integer((int) jjdVarF8.getLong(iP58));
                        int i29 = iP59;
                        Double d3 = jjdVarF8.isNull(i29) ? null : new Double(jjdVarF8.getDouble(i29));
                        iP60 = iP60;
                        Integer num10 = jjdVarF8.isNull(iP60) ? null : new Integer((int) jjdVarF8.getLong(iP60));
                        int i30 = iP61;
                        Integer num11 = jjdVarF8.isNull(i30) ? null : new Integer((int) jjdVarF8.getLong(i30));
                        int i31 = iP57;
                        int i32 = iP62;
                        int i33 = (int) jjdVarF8.getLong(i32);
                        iP63 = iP63;
                        String strL30 = jjdVarF8.isNull(iP63) ? null : jjdVarF8.L(iP63);
                        String strL31 = jjdVarF8.isNull(iP64) ? null : jjdVarF8.L(iP64);
                        iP62 = i32;
                        int i34 = iP65;
                        String strL32 = jjdVarF8.isNull(i34) ? null : jjdVarF8.L(i34);
                        String strL33 = jjdVarF8.isNull(iP66) ? null : jjdVarF8.L(iP66);
                        iP65 = i34;
                        iP67 = iP67;
                        long j4 = jjdVarF8.getLong(iP67);
                        Long l2 = jjdVarF8.isNull(iP68) ? null : new Long(jjdVarF8.getLong(iP68));
                        Integer num12 = jjdVarF8.isNull(iP69) ? null : new Integer((int) jjdVarF8.getLong(iP69));
                        iP70 = iP70;
                        Double d4 = jjdVarF8.isNull(iP70) ? null : new Double(jjdVarF8.getDouble(iP70));
                        int i35 = iP71;
                        int i36 = (int) jjdVarF8.getLong(i35);
                        iP72 = iP72;
                        String strL34 = jjdVarF8.isNull(iP72) ? null : jjdVarF8.L(iP72);
                        iP71 = i35;
                        int i37 = iP73;
                        String strL35 = jjdVarF8.isNull(i37) ? null : jjdVarF8.L(i37);
                        iP73 = i37;
                        iP74 = iP74;
                        int i38 = iP68;
                        int i39 = iP76;
                        int i40 = iP69;
                        arrayList5.add(new cze(j3, strL21, num6, strL22, num7, strL23, strL24, strL25, num8, strL26, strL27, strL28, strL29, z5, z6, num9, d3, num10, num11, i33, strL30, strL31, strL32, strL33, j4, l2, num12, d4, i36, strL34, strL35, jjdVarF8.isNull(iP74) ? null : jjdVarF8.L(iP74), ((int) jjdVarF8.getLong(iP75)) != 0, ((int) jjdVarF8.getLong(i39)) != 0));
                        iP61 = i30;
                        iP58 = iP58;
                        iP59 = i29;
                        iP57 = i31;
                        iP75 = iP75;
                        iP68 = i38;
                        iP45 = iP45;
                        iP69 = i40;
                        iP53 = i27;
                        iP43 = iP43;
                        iP56 = iP56;
                        iP76 = i39;
                        iP44 = iP44;
                        break;
                    }
                    return arrayList5;
                } finally {
                    jjdVarF8.close();
                }
        }
    }
}
