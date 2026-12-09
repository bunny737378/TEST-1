package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class mk2 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ ok2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mk2(ok2 ok2Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = ok2Var;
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
        }
        return ((mk2) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ok2 ok2Var = this.y;
        switch (b) {
            case 0:
                mk2 mk2Var = new mk2(ok2Var, ja3Var, (byte) 0);
                mk2Var.x = obj;
                return mk2Var;
            case 1:
                mk2 mk2Var2 = new mk2(ok2Var, ja3Var, (byte) 1);
                mk2Var2.x = obj;
                return mk2Var2;
            default:
                mk2 mk2Var3 = new mk2(ok2Var, ja3Var, (byte) 2);
                mk2Var3.x = obj;
                return mk2Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        ok2 ok2Var = this.y;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM collected_items");
                try {
                    int iP = dtk.p(jjdVarF0, "backend_id");
                    int iP2 = dtk.p(jjdVarF0, "item_media_type");
                    int iP3 = dtk.p(jjdVarF0, "collected_at");
                    int iP4 = dtk.p(jjdVarF0, "updated_at");
                    int iP5 = dtk.p(jjdVarF0, "collected_episode_count");
                    int iP6 = dtk.p(jjdVarF0, "collected_season_count");
                    int iP7 = dtk.p(jjdVarF0, "remote_confirmed");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new pk2(jjdVarF0.L(iP), hi2.o(jjdVarF0.L(iP2)), jjdVarF0.L(iP3), jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4), jjdVarF0.isNull(iP5) ? null : new Integer((int) jjdVarF0.getLong(iP5)), jjdVarF0.isNull(iP6) ? null : new Integer((int) jjdVarF0.getLong(iP6)), ((int) jjdVarF0.getLong(iP7)) != 0));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("SELECT backend_id AS backendId, item_media_type AS itemMediaType, collected_at AS collectedAt FROM collected_items WHERE item_media_type IN ('MOVIE', 'SHOW')");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        String strL = jjdVarF1.L(0);
                        String strL2 = jjdVarF1.L(1);
                        hi2 hi2Var = ok2Var.c;
                        arrayList2.add(new bk2(strL, hi2.o(strL2), jjdVarF1.L(2)));
                    }
                    jjdVarF1.close();
                    return arrayList2;
                } catch (Throwable th) {
                    jjdVarF1.close();
                    throw th;
                }
            default:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("\n        SELECT m.* FROM collected_items ci\n        INNER JOIN movies m ON ci.backend_id = m.backend_id\n        WHERE ci.item_media_type = 'MOVIE'\n        ORDER BY ci.collected_at DESC\n    ");
                try {
                    int iP8 = dtk.p(jjdVarF2, "id");
                    int iP9 = dtk.p(jjdVarF2, "backend_id");
                    int iP10 = dtk.p(jjdVarF2, "tmdb_id");
                    int iP11 = dtk.p(jjdVarF2, "imdb_id");
                    int iP12 = dtk.p(jjdVarF2, "slug");
                    int iP13 = dtk.p(jjdVarF2, "title");
                    int iP14 = dtk.p(jjdVarF2, "year");
                    int iP15 = dtk.p(jjdVarF2, "watch_state");
                    int iP16 = dtk.p(jjdVarF2, "user_rating");
                    int iP17 = dtk.p(jjdVarF2, "user_rating_precise");
                    int iP18 = dtk.p(jjdVarF2, "watched_at");
                    int iP19 = dtk.p(jjdVarF2, "watchlisted_at");
                    int iP20 = dtk.p(jjdVarF2, "rated_at");
                    int iP21 = dtk.p(jjdVarF2, "updated_at");
                    int iP22 = dtk.p(jjdVarF2, "runtime");
                    int iP23 = dtk.p(jjdVarF2, "rating");
                    int iP24 = dtk.p(jjdVarF2, "release_date");
                    int iP25 = dtk.p(jjdVarF2, "metadata_refreshed_at");
                    int iP26 = dtk.p(jjdVarF2, "plays");
                    int iP27 = dtk.p(jjdVarF2, "watchlist_remote_confirmed");
                    int iP28 = dtk.p(jjdVarF2, "rating_remote_confirmed");
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        long j = jjdVarF2.getLong(iP8);
                        String strL3 = jjdVarF2.L(iP9);
                        Integer num = jjdVarF2.isNull(iP10) ? null : new Integer((int) jjdVarF2.getLong(iP10));
                        String strL4 = jjdVarF2.isNull(iP11) ? null : jjdVarF2.L(iP11);
                        String strL5 = jjdVarF2.isNull(iP12) ? null : jjdVarF2.L(iP12);
                        String strL6 = jjdVarF2.L(iP13);
                        Integer num2 = jjdVarF2.isNull(iP14) ? null : new Integer((int) jjdVarF2.getLong(iP14));
                        String strL7 = jjdVarF2.L(iP15);
                        hi2 hi2Var2 = ok2Var.c;
                        d3j d3jVarR = hi2.r(strL7);
                        Integer num3 = jjdVarF2.isNull(iP16) ? null : new Integer((int) jjdVarF2.getLong(iP16));
                        Double d = jjdVarF2.isNull(iP17) ? null : new Double(jjdVarF2.getDouble(iP17));
                        String strL8 = jjdVarF2.isNull(iP18) ? null : jjdVarF2.L(iP18);
                        String strL9 = jjdVarF2.isNull(iP19) ? null : jjdVarF2.L(iP19);
                        String strL10 = jjdVarF2.isNull(iP20) ? null : jjdVarF2.L(iP20);
                        int i = iP21;
                        long j2 = jjdVarF2.getLong(i);
                        int i2 = iP22;
                        Integer num4 = jjdVarF2.isNull(i2) ? null : new Integer((int) jjdVarF2.getLong(i2));
                        int i3 = iP23;
                        Double d2 = jjdVarF2.isNull(i3) ? null : new Double(jjdVarF2.getDouble(i3));
                        int i4 = iP24;
                        String strL11 = jjdVarF2.isNull(i4) ? null : jjdVarF2.L(i4);
                        int i5 = iP25;
                        Long l = jjdVarF2.isNull(i5) ? null : new Long(jjdVarF2.getLong(i5));
                        int i6 = iP26;
                        int i7 = (int) jjdVarF2.getLong(i6);
                        int i8 = iP27;
                        boolean z = ((int) jjdVarF2.getLong(i8)) != 0;
                        int i9 = iP28;
                        ArrayList arrayList4 = arrayList3;
                        arrayList4.add(new n0a(j, strL3, num, strL4, strL5, strL6, num2, d3jVarR, num3, d, strL8, strL9, strL10, j2, num4, d2, strL11, l, i7, z, ((int) jjdVarF2.getLong(i9)) != 0));
                        iP19 = iP19;
                        iP22 = i2;
                        iP27 = i8;
                        arrayList3 = arrayList4;
                        iP28 = i9;
                        iP9 = iP9;
                        iP18 = iP18;
                        iP21 = i;
                        iP23 = i3;
                        iP24 = i4;
                        iP25 = i5;
                        iP26 = i6;
                        iP8 = iP8;
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF2.close();
                }
        }
    }
}
