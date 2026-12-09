package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class jb8 extends ojg implements ut5 {
    public /* synthetic */ Object w;
    public final /* synthetic */ long x;
    public final /* synthetic */ ob8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb8(long j, ob8 ob8Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = j;
        this.y = ob8Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((jb8) v((ja3) obj2, (bjd) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        jb8 jb8Var = new jb8(this.x, this.y, ja3Var);
        jb8Var.w = obj;
        return jb8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        jb8 jb8Var = this;
        bjd bjdVar = (bjd) jb8Var.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT i.* FROM local_list_items i\n        INNER JOIN local_lists l ON l.local_id = i.list_local_id\n        WHERE i.list_item_id IS NULL AND l.backend_id IS NOT NULL AND l.is_dynamic = 0 AND i.id > ?\n        ORDER BY i.id ASC\n        LIMIT ?\n    ");
        try {
            jjdVarF0.e(1, jb8Var.x);
            jjdVarF0.e(2, 500L);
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
                String strL2 = jjdVarF0.L(iP3);
                int i = iP;
                hi2 hi2Var = jb8Var.y.c;
                wh9 wh9VarO = hi2.o(strL2);
                String strL3 = jjdVarF0.L(iP4);
                String strL4 = jjdVarF0.L(iP5);
                String strL5 = jjdVarF0.isNull(iP6) ? null : jjdVarF0.L(iP6);
                Integer num = jjdVarF0.isNull(iP7) ? null : new Integer((int) jjdVarF0.getLong(iP7));
                String strL6 = jjdVarF0.isNull(iP8) ? null : jjdVarF0.L(iP8);
                Double d = jjdVarF0.isNull(iP9) ? null : new Double(jjdVarF0.getDouble(iP9));
                String strL7 = jjdVarF0.isNull(iP10) ? null : jjdVarF0.L(iP10);
                Integer num2 = jjdVarF0.isNull(iP11) ? null : new Integer((int) jjdVarF0.getLong(iP11));
                Integer num3 = jjdVarF0.isNull(iP12) ? null : new Integer((int) jjdVarF0.getLong(iP12));
                Integer num4 = jjdVarF0.isNull(iP13) ? null : new Integer((int) jjdVarF0.getLong(iP13));
                int i2 = iP14;
                String strL8 = jjdVarF0.L(i2);
                iP15 = iP15;
                long j2 = jjdVarF0.getLong(iP15);
                iP16 = iP16;
                String strL9 = jjdVarF0.isNull(iP16) ? null : jjdVarF0.L(iP16);
                iP14 = i2;
                int i3 = iP17;
                String strL10 = jjdVarF0.isNull(i3) ? null : jjdVarF0.L(i3);
                iP17 = i3;
                int i4 = iP18;
                Integer num5 = jjdVarF0.isNull(i4) ? null : new Integer((int) jjdVarF0.getLong(i4));
                int i5 = iP19;
                String strL11 = jjdVarF0.isNull(i5) ? null : jjdVarF0.L(i5);
                int i6 = iP20;
                Integer num6 = jjdVarF0.isNull(i6) ? null : new Integer((int) jjdVarF0.getLong(i6));
                iP20 = i6;
                iP21 = iP21;
                boolean z = ((int) jjdVarF0.getLong(iP21)) != 0;
                int i7 = iP22;
                int i8 = iP23;
                int i9 = iP24;
                arrayList.add(new pb8(j, strL, wh9VarO, strL3, strL4, strL5, num, strL6, d, strL7, num2, num3, num4, strL8, j2, strL9, strL10, num5, strL11, num6, z, jjdVarF0.isNull(i7) ? null : jjdVarF0.L(i7), jjdVarF0.isNull(i8) ? null : new Integer((int) jjdVarF0.getLong(i8)), jjdVarF0.isNull(i9) ? null : jjdVarF0.L(i9)));
                iP23 = i8;
                iP24 = i9;
                iP3 = iP3;
                iP4 = iP4;
                iP19 = i5;
                iP2 = iP2;
                iP18 = i4;
                iP22 = i7;
                iP = i;
                jb8Var = this;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }
}
