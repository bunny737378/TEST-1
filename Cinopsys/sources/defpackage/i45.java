package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class i45 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ m45 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i45(m45 m45Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = m45Var;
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
        return ((i45) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        m45 m45Var = this.y;
        switch (b) {
            case 0:
                i45 i45Var = new i45(m45Var, ja3Var, (byte) 0);
                i45Var.x = obj;
                return i45Var;
            case 1:
                i45 i45Var2 = new i45(m45Var, ja3Var, (byte) 1);
                i45Var2.x = obj;
                return i45Var2;
            default:
                i45 i45Var3 = new i45(m45Var, ja3Var, (byte) 2);
                i45Var3.x = obj;
                return i45Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        m45 m45Var = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM favourite_items ORDER BY rank ASC, listed_at DESC");
                try {
                    int iP = dtk.p(jjdVarF0, "backend_id");
                    int iP2 = dtk.p(jjdVarF0, "item_media_type");
                    int iP3 = dtk.p(jjdVarF0, "listed_at");
                    int iP4 = dtk.p(jjdVarF0, "notes");
                    int iP5 = dtk.p(jjdVarF0, "rank");
                    int iP6 = dtk.p(jjdVarF0, "list_item_id");
                    int iP7 = dtk.p(jjdVarF0, "remote_confirmed");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new n45(jjdVarF0.L(iP), hi2.o(jjdVarF0.L(iP2)), jjdVarF0.L(iP3), jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4), (int) jjdVarF0.getLong(iP5), jjdVarF0.isNull(iP6) ? null : new Long(jjdVarF0.getLong(iP6)), ((int) jjdVarF0.getLong(iP7)) != 0));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("SELECT * FROM favourite_items ORDER BY rank ASC, listed_at DESC");
                try {
                    int iP8 = dtk.p(jjdVarF1, "backend_id");
                    int iP9 = dtk.p(jjdVarF1, "item_media_type");
                    int iP10 = dtk.p(jjdVarF1, "listed_at");
                    int iP11 = dtk.p(jjdVarF1, "notes");
                    int iP12 = dtk.p(jjdVarF1, "rank");
                    int iP13 = dtk.p(jjdVarF1, "list_item_id");
                    int iP14 = dtk.p(jjdVarF1, "remote_confirmed");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        String strL = jjdVarF1.L(iP8);
                        String strL2 = jjdVarF1.L(iP9);
                        hi2 hi2Var = m45Var.c;
                        arrayList2.add(new n45(strL, hi2.o(strL2), jjdVarF1.L(iP10), jjdVarF1.isNull(iP11) ? null : jjdVarF1.L(iP11), (int) jjdVarF1.getLong(iP12), jjdVarF1.isNull(iP13) ? null : new Long(jjdVarF1.getLong(iP13)), ((int) jjdVarF1.getLong(iP14)) != 0));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0("\n        SELECT m.* FROM favourite_items fi\n        INNER JOIN movies m ON fi.backend_id = m.backend_id\n        WHERE fi.item_media_type = 'MOVIE'\n        ORDER BY fi.rank ASC, fi.listed_at DESC\n        ");
                try {
                    int iP15 = dtk.p(jjdVarF2, "id");
                    int iP16 = dtk.p(jjdVarF2, "backend_id");
                    int iP17 = dtk.p(jjdVarF2, "tmdb_id");
                    int iP18 = dtk.p(jjdVarF2, "imdb_id");
                    int iP19 = dtk.p(jjdVarF2, "slug");
                    int iP20 = dtk.p(jjdVarF2, "title");
                    int iP21 = dtk.p(jjdVarF2, "year");
                    int iP22 = dtk.p(jjdVarF2, "watch_state");
                    int iP23 = dtk.p(jjdVarF2, "user_rating");
                    int iP24 = dtk.p(jjdVarF2, "user_rating_precise");
                    int iP25 = dtk.p(jjdVarF2, "watched_at");
                    int iP26 = dtk.p(jjdVarF2, "watchlisted_at");
                    int iP27 = dtk.p(jjdVarF2, "rated_at");
                    int iP28 = dtk.p(jjdVarF2, "updated_at");
                    int iP29 = dtk.p(jjdVarF2, "runtime");
                    int iP30 = dtk.p(jjdVarF2, "rating");
                    int iP31 = dtk.p(jjdVarF2, "release_date");
                    int iP32 = dtk.p(jjdVarF2, "metadata_refreshed_at");
                    int iP33 = dtk.p(jjdVarF2, "plays");
                    int iP34 = dtk.p(jjdVarF2, "watchlist_remote_confirmed");
                    int iP35 = dtk.p(jjdVarF2, "rating_remote_confirmed");
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        long j = jjdVarF2.getLong(iP15);
                        String strL3 = jjdVarF2.L(iP16);
                        Integer num = jjdVarF2.isNull(iP17) ? null : new Integer((int) jjdVarF2.getLong(iP17));
                        String strL4 = jjdVarF2.isNull(iP18) ? null : jjdVarF2.L(iP18);
                        String strL5 = jjdVarF2.isNull(iP19) ? null : jjdVarF2.L(iP19);
                        String strL6 = jjdVarF2.L(iP20);
                        Integer num2 = jjdVarF2.isNull(iP21) ? null : new Integer((int) jjdVarF2.getLong(iP21));
                        String strL7 = jjdVarF2.L(iP22);
                        hi2 hi2Var2 = m45Var.c;
                        d3j d3jVarR = hi2.r(strL7);
                        Integer num3 = jjdVarF2.isNull(iP23) ? null : new Integer((int) jjdVarF2.getLong(iP23));
                        Double d = jjdVarF2.isNull(iP24) ? null : new Double(jjdVarF2.getDouble(iP24));
                        String strL8 = jjdVarF2.isNull(iP25) ? null : jjdVarF2.L(iP25);
                        String strL9 = jjdVarF2.isNull(iP26) ? null : jjdVarF2.L(iP26);
                        int i = iP27;
                        String strL10 = jjdVarF2.isNull(i) ? null : jjdVarF2.L(i);
                        int i2 = iP28;
                        long j2 = jjdVarF2.getLong(i2);
                        int i3 = iP29;
                        Integer num4 = jjdVarF2.isNull(i3) ? null : new Integer((int) jjdVarF2.getLong(i3));
                        int i4 = iP30;
                        Double d2 = jjdVarF2.isNull(i4) ? null : new Double(jjdVarF2.getDouble(i4));
                        int i5 = iP31;
                        String strL11 = jjdVarF2.isNull(i5) ? null : jjdVarF2.L(i5);
                        int i6 = iP32;
                        int i7 = iP33;
                        int i8 = iP34;
                        int i9 = iP35;
                        ArrayList arrayList4 = arrayList3;
                        arrayList4.add(new n0a(j, strL3, num, strL4, strL5, strL6, num2, d3jVarR, num3, d, strL8, strL9, strL10, j2, num4, d2, strL11, jjdVarF2.isNull(i6) ? null : new Long(jjdVarF2.getLong(i6)), (int) jjdVarF2.getLong(i7), ((int) jjdVarF2.getLong(i8)) != 0, ((int) jjdVarF2.getLong(i9)) != 0));
                        iP34 = i8;
                        iP19 = iP19;
                        iP31 = i5;
                        iP32 = i6;
                        iP17 = iP17;
                        iP35 = i9;
                        iP29 = i3;
                        iP16 = iP16;
                        arrayList3 = arrayList4;
                        iP28 = i2;
                        iP18 = iP18;
                        iP30 = i4;
                        iP27 = i;
                        iP33 = i7;
                        iP15 = iP15;
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF2.close();
                }
        }
    }
}
