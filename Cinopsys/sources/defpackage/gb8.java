package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class gb8 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ ob8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gb8(String str, ob8 ob8Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = ob8Var;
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
        return ((gb8) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ob8 ob8Var = this.z;
        String str = this.y;
        switch (b) {
            case 0:
                gb8 gb8Var = new gb8(str, ob8Var, ja3Var, (byte) 0);
                gb8Var.x = obj;
                return gb8Var;
            case 1:
                gb8 gb8Var2 = new gb8(str, ob8Var, ja3Var, (byte) 1);
                gb8Var2.x = obj;
                return gb8Var2;
            default:
                gb8 gb8Var3 = new gb8(str, ob8Var, ja3Var, (byte) 2);
                gb8Var3.x = obj;
                return gb8Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        String str = this.y;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT * FROM local_list_items\n        WHERE list_local_id = ?\n        ORDER BY listed_at DESC\n    ");
                try {
                    jjdVarF0.A(1, str);
                    int iP = dtk.p(jjdVarF0, "id");
                    int iP2 = dtk.p(jjdVarF0, "list_local_id");
                    int iP3 = dtk.p(jjdVarF0, "media_type");
                    int iP4 = dtk.p(jjdVarF0, "backend_id");
                    int iP5 = dtk.p(jjdVarF0, "title");
                    int iP6 = dtk.p(jjdVarF0, "poster_url");
                    int iP7 = dtk.p(jjdVarF0, "year");
                    int iP8 = dtk.p(jjdVarF0, "overview");
                    int iP9 = dtk.p(jjdVarF0, "rating");
                    int iP10 = dtk.p(jjdVarF0, "release_date");
                    int iP11 = dtk.p(jjdVarF0, "runtime");
                    int iP12 = dtk.p(jjdVarF0, "season_number");
                    int iP13 = dtk.p(jjdVarF0, "episode_number");
                    int iP14 = dtk.p(jjdVarF0, "listed_at");
                    int iP15 = dtk.p(jjdVarF0, "rank");
                    int iP16 = dtk.p(jjdVarF0, "list_item_id");
                    int iP17 = dtk.p(jjdVarF0, "imdb_id");
                    int iP18 = dtk.p(jjdVarF0, "tmdb_id");
                    int iP19 = dtk.p(jjdVarF0, "slug");
                    int iP20 = dtk.p(jjdVarF0, "tvdb_id");
                    int iP21 = dtk.p(jjdVarF0, "is_anime");
                    int iP22 = dtk.p(jjdVarF0, "parent_show_backend_id");
                    int iP23 = dtk.p(jjdVarF0, "parent_show_tmdb_id");
                    int iP24 = dtk.p(jjdVarF0, "parent_show_title");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        long j = jjdVarF0.getLong(iP);
                        String strL = jjdVarF0.L(iP2);
                        wh9 wh9VarO = hi2.o(jjdVarF0.L(iP3));
                        String strL2 = jjdVarF0.L(iP4);
                        String strL3 = jjdVarF0.L(iP5);
                        String strL4 = jjdVarF0.isNull(iP6) ? null : jjdVarF0.L(iP6);
                        Integer num = jjdVarF0.isNull(iP7) ? null : new Integer((int) jjdVarF0.getLong(iP7));
                        String strL5 = jjdVarF0.isNull(iP8) ? null : jjdVarF0.L(iP8);
                        Double d = jjdVarF0.isNull(iP9) ? null : new Double(jjdVarF0.getDouble(iP9));
                        String strL6 = jjdVarF0.isNull(iP10) ? null : jjdVarF0.L(iP10);
                        Integer num2 = jjdVarF0.isNull(iP11) ? null : new Integer((int) jjdVarF0.getLong(iP11));
                        Integer num3 = jjdVarF0.isNull(iP12) ? null : new Integer((int) jjdVarF0.getLong(iP12));
                        Integer num4 = jjdVarF0.isNull(iP13) ? null : new Integer((int) jjdVarF0.getLong(iP13));
                        String strL7 = jjdVarF0.L(iP14);
                        int i = iP15;
                        long j2 = jjdVarF0.getLong(i);
                        iP16 = iP16;
                        String strL8 = jjdVarF0.isNull(iP16) ? null : jjdVarF0.L(iP16);
                        iP17 = iP17;
                        String strL9 = jjdVarF0.isNull(iP17) ? null : jjdVarF0.L(iP17);
                        iP15 = i;
                        iP18 = iP18;
                        Integer num5 = jjdVarF0.isNull(iP18) ? null : new Integer((int) jjdVarF0.getLong(iP18));
                        iP19 = iP19;
                        String strL10 = jjdVarF0.isNull(iP19) ? null : jjdVarF0.L(iP19);
                        int i2 = iP20;
                        Integer num6 = jjdVarF0.isNull(i2) ? null : new Integer((int) jjdVarF0.getLong(i2));
                        iP20 = i2;
                        iP21 = iP21;
                        boolean z = ((int) jjdVarF0.getLong(iP21)) != 0;
                        iP22 = iP22;
                        int i3 = iP23;
                        int i4 = iP24;
                        arrayList.add(new pb8(j, strL, wh9VarO, strL2, strL3, strL4, num, strL5, d, strL6, num2, num3, num4, strL7, j2, strL8, strL9, num5, strL10, num6, z, jjdVarF0.isNull(iP22) ? null : jjdVarF0.L(iP22), jjdVarF0.isNull(i3) ? null : new Integer((int) jjdVarF0.getLong(i3)), jjdVarF0.isNull(i4) ? null : jjdVarF0.L(i4)));
                        iP24 = i4;
                        iP23 = i3;
                        iP4 = iP4;
                        iP5 = iP5;
                        iP3 = iP3;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT * FROM local_list_items\n        WHERE list_local_id = ?\n        ORDER BY rank ASC\n    ");
                try {
                    jjdVarF1.A(1, str);
                    int iP25 = dtk.p(jjdVarF1, "id");
                    int iP26 = dtk.p(jjdVarF1, "list_local_id");
                    int iP27 = dtk.p(jjdVarF1, "media_type");
                    int iP28 = dtk.p(jjdVarF1, "backend_id");
                    int iP29 = dtk.p(jjdVarF1, "title");
                    int iP30 = dtk.p(jjdVarF1, "poster_url");
                    int iP31 = dtk.p(jjdVarF1, "year");
                    int iP32 = dtk.p(jjdVarF1, "overview");
                    int iP33 = dtk.p(jjdVarF1, "rating");
                    int iP34 = dtk.p(jjdVarF1, "release_date");
                    int iP35 = dtk.p(jjdVarF1, "runtime");
                    int iP36 = dtk.p(jjdVarF1, "season_number");
                    int iP37 = dtk.p(jjdVarF1, "episode_number");
                    int iP38 = dtk.p(jjdVarF1, "listed_at");
                    int iP39 = dtk.p(jjdVarF1, "rank");
                    int iP40 = dtk.p(jjdVarF1, "list_item_id");
                    int iP41 = dtk.p(jjdVarF1, "imdb_id");
                    int iP42 = dtk.p(jjdVarF1, "tmdb_id");
                    int iP43 = dtk.p(jjdVarF1, "slug");
                    int iP44 = dtk.p(jjdVarF1, "tvdb_id");
                    int iP45 = dtk.p(jjdVarF1, "is_anime");
                    int iP46 = dtk.p(jjdVarF1, "parent_show_backend_id");
                    int iP47 = dtk.p(jjdVarF1, "parent_show_tmdb_id");
                    int iP48 = dtk.p(jjdVarF1, "parent_show_title");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        long j3 = jjdVarF1.getLong(iP25);
                        String strL11 = jjdVarF1.L(iP26);
                        wh9 wh9VarO2 = hi2.o(jjdVarF1.L(iP27));
                        String strL12 = jjdVarF1.L(iP28);
                        String strL13 = jjdVarF1.L(iP29);
                        String strL14 = jjdVarF1.isNull(iP30) ? null : jjdVarF1.L(iP30);
                        Integer num7 = jjdVarF1.isNull(iP31) ? null : new Integer((int) jjdVarF1.getLong(iP31));
                        String strL15 = jjdVarF1.isNull(iP32) ? null : jjdVarF1.L(iP32);
                        Double d2 = jjdVarF1.isNull(iP33) ? null : new Double(jjdVarF1.getDouble(iP33));
                        String strL16 = jjdVarF1.isNull(iP34) ? null : jjdVarF1.L(iP34);
                        Integer num8 = jjdVarF1.isNull(iP35) ? null : new Integer((int) jjdVarF1.getLong(iP35));
                        Integer num9 = jjdVarF1.isNull(iP36) ? null : new Integer((int) jjdVarF1.getLong(iP36));
                        Integer num10 = jjdVarF1.isNull(iP37) ? null : new Integer((int) jjdVarF1.getLong(iP37));
                        String strL17 = jjdVarF1.L(iP38);
                        int i5 = iP39;
                        long j4 = jjdVarF1.getLong(i5);
                        iP40 = iP40;
                        String strL18 = jjdVarF1.isNull(iP40) ? null : jjdVarF1.L(iP40);
                        iP41 = iP41;
                        String strL19 = jjdVarF1.isNull(iP41) ? null : jjdVarF1.L(iP41);
                        iP39 = i5;
                        iP42 = iP42;
                        Integer num11 = jjdVarF1.isNull(iP42) ? null : new Integer((int) jjdVarF1.getLong(iP42));
                        iP43 = iP43;
                        String strL20 = jjdVarF1.isNull(iP43) ? null : jjdVarF1.L(iP43);
                        int i6 = iP44;
                        Integer num12 = jjdVarF1.isNull(i6) ? null : new Integer((int) jjdVarF1.getLong(i6));
                        iP44 = i6;
                        iP45 = iP45;
                        boolean z2 = ((int) jjdVarF1.getLong(iP45)) != 0;
                        iP46 = iP46;
                        int i7 = iP47;
                        int i8 = iP48;
                        arrayList2.add(new pb8(j3, strL11, wh9VarO2, strL12, strL13, strL14, num7, strL15, d2, strL16, num8, num9, num10, strL17, j4, strL18, strL19, num11, strL20, num12, z2, jjdVarF1.isNull(iP46) ? null : jjdVarF1.L(iP46), jjdVarF1.isNull(i7) ? null : new Integer((int) jjdVarF1.getLong(i7)), jjdVarF1.isNull(i8) ? null : jjdVarF1.L(i8)));
                        iP48 = i8;
                        iP47 = i7;
                        iP25 = iP25;
                        iP29 = iP29;
                        iP28 = iP28;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
            default:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("\n        SELECT * FROM local_list_items\n        WHERE list_local_id = ?\n        ORDER BY listed_at DESC\n    ");
                try {
                    jjdVarF2.A(1, str);
                    int iP49 = dtk.p(jjdVarF2, "id");
                    int iP50 = dtk.p(jjdVarF2, "list_local_id");
                    int iP51 = dtk.p(jjdVarF2, "media_type");
                    int iP52 = dtk.p(jjdVarF2, "backend_id");
                    int iP53 = dtk.p(jjdVarF2, "title");
                    int iP54 = dtk.p(jjdVarF2, "poster_url");
                    int iP55 = dtk.p(jjdVarF2, "year");
                    int iP56 = dtk.p(jjdVarF2, "overview");
                    int iP57 = dtk.p(jjdVarF2, "rating");
                    int iP58 = dtk.p(jjdVarF2, "release_date");
                    int iP59 = dtk.p(jjdVarF2, "runtime");
                    int iP60 = dtk.p(jjdVarF2, "season_number");
                    int iP61 = dtk.p(jjdVarF2, "episode_number");
                    int iP62 = dtk.p(jjdVarF2, "listed_at");
                    int iP63 = dtk.p(jjdVarF2, "rank");
                    int iP64 = dtk.p(jjdVarF2, "list_item_id");
                    int iP65 = dtk.p(jjdVarF2, "imdb_id");
                    int iP66 = dtk.p(jjdVarF2, "tmdb_id");
                    int iP67 = dtk.p(jjdVarF2, "slug");
                    int iP68 = dtk.p(jjdVarF2, "tvdb_id");
                    int iP69 = dtk.p(jjdVarF2, "is_anime");
                    int iP70 = dtk.p(jjdVarF2, "parent_show_backend_id");
                    int iP71 = dtk.p(jjdVarF2, "parent_show_tmdb_id");
                    int iP72 = dtk.p(jjdVarF2, "parent_show_title");
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        long j5 = jjdVarF2.getLong(iP49);
                        String strL21 = jjdVarF2.L(iP50);
                        String strL22 = jjdVarF2.L(iP51);
                        int i9 = iP49;
                        int i10 = iP51;
                        hi2 hi2Var = this.z.c;
                        wh9 wh9VarO3 = hi2.o(strL22);
                        String strL23 = jjdVarF2.L(iP52);
                        String strL24 = jjdVarF2.L(iP53);
                        String strL25 = jjdVarF2.isNull(iP54) ? null : jjdVarF2.L(iP54);
                        Integer num13 = jjdVarF2.isNull(iP55) ? null : new Integer((int) jjdVarF2.getLong(iP55));
                        String strL26 = jjdVarF2.isNull(iP56) ? null : jjdVarF2.L(iP56);
                        Double d3 = jjdVarF2.isNull(iP57) ? null : new Double(jjdVarF2.getDouble(iP57));
                        String strL27 = jjdVarF2.isNull(iP58) ? null : jjdVarF2.L(iP58);
                        Integer num14 = jjdVarF2.isNull(iP59) ? null : new Integer((int) jjdVarF2.getLong(iP59));
                        Integer num15 = jjdVarF2.isNull(iP60) ? null : new Integer((int) jjdVarF2.getLong(iP60));
                        Integer num16 = jjdVarF2.isNull(iP61) ? null : new Integer((int) jjdVarF2.getLong(iP61));
                        String strL28 = jjdVarF2.L(iP62);
                        int i11 = iP63;
                        long j6 = jjdVarF2.getLong(i11);
                        iP64 = iP64;
                        String strL29 = jjdVarF2.isNull(iP64) ? null : jjdVarF2.L(iP64);
                        iP65 = iP65;
                        String strL30 = jjdVarF2.isNull(iP65) ? null : jjdVarF2.L(iP65);
                        iP63 = i11;
                        iP66 = iP66;
                        Integer num17 = jjdVarF2.isNull(iP66) ? null : new Integer((int) jjdVarF2.getLong(iP66));
                        iP67 = iP67;
                        String strL31 = jjdVarF2.isNull(iP67) ? null : jjdVarF2.L(iP67);
                        int i12 = iP68;
                        Integer num18 = jjdVarF2.isNull(i12) ? null : new Integer((int) jjdVarF2.getLong(i12));
                        iP68 = i12;
                        iP69 = iP69;
                        boolean z3 = ((int) jjdVarF2.getLong(iP69)) != 0;
                        iP70 = iP70;
                        int i13 = iP71;
                        int i14 = iP72;
                        arrayList3.add(new pb8(j5, strL21, wh9VarO3, strL23, strL24, strL25, num13, strL26, d3, strL27, num14, num15, num16, strL28, j6, strL29, strL30, num17, strL31, num18, z3, jjdVarF2.isNull(iP70) ? null : jjdVarF2.L(iP70), jjdVarF2.isNull(i13) ? null : new Integer((int) jjdVarF2.getLong(i13)), jjdVarF2.isNull(i14) ? null : jjdVarF2.L(i14)));
                        iP72 = i14;
                        iP71 = i13;
                        iP53 = iP53;
                        iP49 = i9;
                        iP51 = i10;
                        iP52 = iP52;
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF2.close();
                }
        }
    }
}
