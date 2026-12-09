package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class dv9 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ mv9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dv9(mv9 mv9Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = mv9Var;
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
        return ((dv9) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                dv9 dv9Var = new dv9(this.y, ja3Var, (byte) 0);
                dv9Var.x = obj;
                return dv9Var;
            case 1:
                dv9 dv9Var2 = new dv9(this.y, ja3Var, (byte) 1);
                dv9Var2.x = obj;
                return dv9Var2;
            default:
                dv9 dv9Var3 = new dv9(this.y, ja3Var, (byte) 2);
                dv9Var3.x = obj;
                return dv9Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        switch (this.w) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM movies WHERE user_rating IS NOT NULL AND rating_remote_confirmed = 0");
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
                        int i = iP;
                        hi2 hi2Var = this.y.c;
                        d3j d3jVarR = hi2.r(strL5);
                        Integer num3 = jjdVarF0.isNull(iP9) ? null : new Integer((int) jjdVarF0.getLong(iP9));
                        Double d = jjdVarF0.isNull(iP10) ? null : new Double(jjdVarF0.getDouble(iP10));
                        String strL6 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                        String strL7 = jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12);
                        int i2 = iP13;
                        String strL8 = jjdVarF0.isNull(i2) ? null : jjdVarF0.L(i2);
                        int i3 = iP14;
                        long j2 = jjdVarF0.getLong(i3);
                        iP15 = iP15;
                        Integer num4 = jjdVarF0.isNull(iP15) ? null : new Integer((int) jjdVarF0.getLong(iP15));
                        iP16 = iP16;
                        Double d2 = jjdVarF0.isNull(iP16) ? null : new Double(jjdVarF0.getDouble(iP16));
                        iP17 = iP17;
                        String strL9 = jjdVarF0.isNull(iP17) ? null : jjdVarF0.L(iP17);
                        int i4 = iP18;
                        Long l = jjdVarF0.isNull(i4) ? null : new Long(jjdVarF0.getLong(i4));
                        int i5 = iP19;
                        int i6 = (int) jjdVarF0.getLong(i5);
                        int i7 = iP20;
                        int i8 = iP21;
                        arrayList.add(new n0a(j, strL, num, strL2, strL3, strL4, num2, d3jVarR, num3, d, strL6, strL7, strL8, j2, num4, d2, strL9, l, i6, ((int) jjdVarF0.getLong(i7)) != 0, ((int) jjdVarF0.getLong(i8)) != 0));
                        iP20 = i7;
                        iP3 = iP3;
                        iP18 = i4;
                        iP19 = i5;
                        iP21 = i8;
                        iP5 = iP5;
                        iP13 = i2;
                        iP14 = i3;
                        iP = i;
                        iP4 = iP4;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("SELECT * FROM movies WHERE watch_state = 'WATCHLIST' AND watchlist_remote_confirmed = 0");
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
                        String strL10 = jjdVarF1.L(iP23);
                        Integer num5 = jjdVarF1.isNull(iP24) ? null : new Integer((int) jjdVarF1.getLong(iP24));
                        String strL11 = jjdVarF1.isNull(iP25) ? null : jjdVarF1.L(iP25);
                        String strL12 = jjdVarF1.isNull(iP26) ? null : jjdVarF1.L(iP26);
                        String strL13 = jjdVarF1.L(iP27);
                        Integer num6 = jjdVarF1.isNull(iP28) ? null : new Integer((int) jjdVarF1.getLong(iP28));
                        String strL14 = jjdVarF1.L(iP29);
                        int i9 = iP22;
                        hi2 hi2Var2 = this.y.c;
                        d3j d3jVarR2 = hi2.r(strL14);
                        Integer num7 = jjdVarF1.isNull(iP30) ? null : new Integer((int) jjdVarF1.getLong(iP30));
                        Double d3 = jjdVarF1.isNull(iP31) ? null : new Double(jjdVarF1.getDouble(iP31));
                        String strL15 = jjdVarF1.isNull(iP32) ? null : jjdVarF1.L(iP32);
                        String strL16 = jjdVarF1.isNull(iP33) ? null : jjdVarF1.L(iP33);
                        int i10 = iP34;
                        String strL17 = jjdVarF1.isNull(i10) ? null : jjdVarF1.L(i10);
                        int i11 = iP35;
                        long j4 = jjdVarF1.getLong(i11);
                        int i12 = iP36;
                        Integer num8 = jjdVarF1.isNull(i12) ? null : new Integer((int) jjdVarF1.getLong(i12));
                        iP37 = iP37;
                        Double d4 = jjdVarF1.isNull(iP37) ? null : new Double(jjdVarF1.getDouble(iP37));
                        iP38 = iP38;
                        String strL18 = jjdVarF1.isNull(iP38) ? null : jjdVarF1.L(iP38);
                        int i13 = iP39;
                        Long l2 = jjdVarF1.isNull(i13) ? null : new Long(jjdVarF1.getLong(i13));
                        int i14 = iP40;
                        int i15 = (int) jjdVarF1.getLong(i14);
                        int i16 = iP41;
                        int i17 = iP42;
                        arrayList2.add(new n0a(j3, strL10, num5, strL11, strL12, strL13, num6, d3jVarR2, num7, d3, strL15, strL16, strL17, j4, num8, d4, strL18, l2, i15, ((int) jjdVarF1.getLong(i16)) != 0, ((int) jjdVarF1.getLong(i17)) != 0));
                        iP41 = i16;
                        iP24 = iP24;
                        iP39 = i13;
                        iP40 = i14;
                        iP25 = iP25;
                        iP42 = i17;
                        iP36 = i12;
                        iP34 = i10;
                        iP35 = i11;
                        iP22 = i9;
                        iP26 = iP26;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
            default:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("\n        SELECT * FROM movies\n        WHERE watch_state != 'DEFAULT' OR user_rating IS NOT NULL\n    ");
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
                        String strL19 = jjdVarF2.L(iP44);
                        Integer num9 = jjdVarF2.isNull(iP45) ? null : new Integer((int) jjdVarF2.getLong(iP45));
                        String strL20 = jjdVarF2.isNull(iP46) ? null : jjdVarF2.L(iP46);
                        String strL21 = jjdVarF2.isNull(iP47) ? null : jjdVarF2.L(iP47);
                        String strL22 = jjdVarF2.L(iP48);
                        Integer num10 = jjdVarF2.isNull(iP49) ? null : new Integer((int) jjdVarF2.getLong(iP49));
                        String strL23 = jjdVarF2.L(iP50);
                        int i18 = iP43;
                        hi2 hi2Var3 = this.y.c;
                        d3j d3jVarR3 = hi2.r(strL23);
                        Integer num11 = jjdVarF2.isNull(iP51) ? null : new Integer((int) jjdVarF2.getLong(iP51));
                        Double d5 = jjdVarF2.isNull(iP52) ? null : new Double(jjdVarF2.getDouble(iP52));
                        String strL24 = jjdVarF2.isNull(iP53) ? null : jjdVarF2.L(iP53);
                        String strL25 = jjdVarF2.isNull(iP54) ? null : jjdVarF2.L(iP54);
                        int i19 = iP55;
                        String strL26 = jjdVarF2.isNull(i19) ? null : jjdVarF2.L(i19);
                        int i20 = iP56;
                        long j6 = jjdVarF2.getLong(i20);
                        int i21 = iP57;
                        Integer num12 = jjdVarF2.isNull(i21) ? null : new Integer((int) jjdVarF2.getLong(i21));
                        iP58 = iP58;
                        Double d6 = jjdVarF2.isNull(iP58) ? null : new Double(jjdVarF2.getDouble(iP58));
                        iP59 = iP59;
                        String strL27 = jjdVarF2.isNull(iP59) ? null : jjdVarF2.L(iP59);
                        int i22 = iP60;
                        Long l3 = jjdVarF2.isNull(i22) ? null : new Long(jjdVarF2.getLong(i22));
                        int i23 = iP61;
                        int i24 = (int) jjdVarF2.getLong(i23);
                        int i25 = iP62;
                        int i26 = iP63;
                        arrayList3.add(new n0a(j5, strL19, num9, strL20, strL21, strL22, num10, d3jVarR3, num11, d5, strL24, strL25, strL26, j6, num12, d6, strL27, l3, i24, ((int) jjdVarF2.getLong(i25)) != 0, ((int) jjdVarF2.getLong(i26)) != 0));
                        iP62 = i25;
                        iP45 = iP45;
                        iP60 = i22;
                        iP61 = i23;
                        iP46 = iP46;
                        iP63 = i26;
                        iP57 = i21;
                        iP55 = i19;
                        iP56 = i20;
                        iP43 = i18;
                        iP47 = iP47;
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF2.close();
                }
        }
    }
}
