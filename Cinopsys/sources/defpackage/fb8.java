package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class fb8 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ ob8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fb8(ob8 ob8Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = ob8Var;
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
        }
        return ((fb8) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ob8 ob8Var = this.y;
        switch (b) {
            case 0:
                fb8 fb8Var = new fb8(ob8Var, ja3Var, (byte) 0);
                fb8Var.x = obj;
                return fb8Var;
            default:
                fb8 fb8Var2 = new fb8(ob8Var, ja3Var, (byte) 1);
                fb8Var2.x = obj;
                return fb8Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM local_list_items");
                try {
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
                        int i2 = iP16;
                        String strL8 = jjdVarF0.isNull(i2) ? null : jjdVarF0.L(i2);
                        int i3 = iP17;
                        String strL9 = jjdVarF0.isNull(i3) ? null : jjdVarF0.L(i3);
                        iP15 = i;
                        int i4 = iP18;
                        Integer num5 = jjdVarF0.isNull(i4) ? null : new Integer((int) jjdVarF0.getLong(i4));
                        int i5 = iP19;
                        String strL10 = jjdVarF0.isNull(i5) ? null : jjdVarF0.L(i5);
                        int i6 = iP20;
                        Integer num6 = jjdVarF0.isNull(i6) ? null : new Integer((int) jjdVarF0.getLong(i6));
                        iP20 = i6;
                        iP21 = iP21;
                        boolean z = ((int) jjdVarF0.getLong(iP21)) != 0;
                        int i7 = iP22;
                        int i8 = iP23;
                        int i9 = iP24;
                        arrayList.add(new pb8(j, strL, wh9VarO, strL2, strL3, strL4, num, strL5, d, strL6, num2, num3, num4, strL7, j2, strL8, strL9, num5, strL10, num6, z, jjdVarF0.isNull(i7) ? null : jjdVarF0.L(i7), jjdVarF0.isNull(i8) ? null : new Integer((int) jjdVarF0.getLong(i8)), jjdVarF0.isNull(i9) ? null : jjdVarF0.L(i9)));
                        iP23 = i8;
                        iP24 = i9;
                        iP14 = iP14;
                        iP17 = i3;
                        iP19 = i5;
                        iP2 = iP2;
                        iP3 = iP3;
                        iP22 = i7;
                        iP13 = iP13;
                        iP16 = i2;
                        iP18 = i4;
                        iP = iP;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("SELECT i.list_local_id, i.media_type, i.backend_id, CASE WHEN i.media_type = 'MOVIE' THEN i.runtime END AS runtime FROM local_list_items i WHERE i.media_type IN ('MOVIE', 'SHOW') AND i.list_local_id NOT IN (SELECT local_id FROM local_lists WHERE list_type IN ('auto', 'recommendations', 'recommendation', 'favorite', 'dynamic', 'external'))");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        String strL11 = jjdVarF1.L(0);
                        arrayList2.add(new s48(hi2.o(jjdVarF1.L(1)), jjdVarF1.isNull(3) ? null : new Integer((int) jjdVarF1.getLong(3)), strL11, jjdVarF1.L(2)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
