package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class gu4 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ int B;
    public final /* synthetic */ int C;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu4(boolean z, String str, String str2, int i, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.z = z;
        this.y = str;
        this.A = str2;
        this.B = i;
        this.C = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((gu4) v(ja3Var, bjdVar)).x(woiVar);
            case 1:
                return ((gu4) v(ja3Var, bjdVar)).x(woiVar);
            default:
                ((gu4) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                gu4 gu4Var = new gu4(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 0);
                gu4Var.x = obj;
                return gu4Var;
            case 1:
                gu4 gu4Var2 = new gu4(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 1);
                gu4Var2.x = obj;
                return gu4Var2;
            default:
                gu4 gu4Var3 = new gu4(this.z, this.y, this.A, this.B, this.C, ja3Var);
                gu4Var3.x = obj;
                return gu4Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        int i = this.C;
        int i2 = this.B;
        String str = this.A;
        String str2 = this.y;
        boolean z = this.z;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT e.season_number, COUNT(*) AS unwatched_count\n        FROM episodes e\n        LEFT JOIN hidden_items h ON e.show_backend_id = h.backend_id\n            AND e.season_number = h.season_number\n            AND h.media_type = 'SEASON'\n            AND h.section IN ('PROGRESS_WATCHED', 'DROPPED', 'CALENDAR')\n        WHERE e.show_backend_id = ?\n        AND (? OR e.season_number > 0)\n        AND e.is_watched = 0\n        AND e.first_aired IS NOT NULL\n        AND e.first_aired <= ?\n        AND h.backend_id IS NULL\n        AND (\n            e.season_number < ?\n            OR (e.season_number = ? AND e.episode_number < ?)\n        )\n        GROUP BY e.season_number\n        ORDER BY e.season_number\n        ");
                try {
                    jjdVarF0.A(1, str2);
                    jjdVarF0.e(2, z ? 1L : 0L);
                    jjdVarF0.A(3, str);
                    long j = i2;
                    jjdVarF0.e(4, j);
                    jjdVarF0.e(5, j);
                    jjdVarF0.e(6, i);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new g0e((int) jjdVarF0.getLong(0), (int) jjdVarF0.getLong(1)));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT e.* FROM episodes e\n        LEFT JOIN hidden_items h ON e.show_backend_id = h.backend_id\n            AND e.season_number = h.season_number\n            AND h.media_type = 'SEASON'\n            AND h.section IN ('PROGRESS_WATCHED', 'DROPPED', 'CALENDAR')\n        WHERE e.show_backend_id = ?\n        AND (? OR e.season_number > 0)\n        AND e.is_watched = 0\n        AND e.first_aired IS NOT NULL\n        AND e.first_aired <= ?\n        AND h.backend_id IS NULL\n        AND (\n            e.season_number < ?\n            OR (e.season_number = ? AND e.episode_number < ?)\n        )\n        ORDER BY e.season_number, e.episode_number\n        ");
                try {
                    jjdVarF1.A(1, str2);
                    jjdVarF1.e(2, z ? 1L : 0L);
                    jjdVarF1.A(3, str);
                    long j2 = i2;
                    jjdVarF1.e(4, j2);
                    jjdVarF1.e(5, j2);
                    jjdVarF1.e(6, i);
                    int iP = dtk.p(jjdVarF1, "id");
                    int iP2 = dtk.p(jjdVarF1, "show_backend_id");
                    int iP3 = dtk.p(jjdVarF1, "season_number");
                    int iP4 = dtk.p(jjdVarF1, "episode_number");
                    int iP5 = dtk.p(jjdVarF1, "backend_id");
                    int iP6 = dtk.p(jjdVarF1, "tmdb_id");
                    int iP7 = dtk.p(jjdVarF1, "imdb_id");
                    int iP8 = dtk.p(jjdVarF1, "first_aired");
                    int iP9 = dtk.p(jjdVarF1, "title");
                    int iP10 = dtk.p(jjdVarF1, "is_watched");
                    int iP11 = dtk.p(jjdVarF1, "watched_at");
                    int iP12 = dtk.p(jjdVarF1, "user_rating");
                    int iP13 = dtk.p(jjdVarF1, "user_rating_precise");
                    int iP14 = dtk.p(jjdVarF1, "rated_at");
                    int iP15 = dtk.p(jjdVarF1, "runtime");
                    int iP16 = dtk.p(jjdVarF1, "rating");
                    int iP17 = dtk.p(jjdVarF1, "plays");
                    int iP18 = dtk.p(jjdVarF1, "episode_type");
                    int iP19 = dtk.p(jjdVarF1, "tvdb_id");
                    int iP20 = dtk.p(jjdVarF1, "still_url");
                    int iP21 = dtk.p(jjdVarF1, "rating_remote_confirmed");
                    int iP22 = dtk.p(jjdVarF1, "watched_remote_confirmed");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        long j3 = jjdVarF1.getLong(iP);
                        String strL = jjdVarF1.L(iP2);
                        int i3 = iP2;
                        int i4 = iP14;
                        int i5 = (int) jjdVarF1.getLong(iP3);
                        int i6 = (int) jjdVarF1.getLong(iP4);
                        String strL2 = jjdVarF1.isNull(iP5) ? null : jjdVarF1.L(iP5);
                        Integer num = jjdVarF1.isNull(iP6) ? null : new Integer((int) jjdVarF1.getLong(iP6));
                        String strL3 = jjdVarF1.isNull(iP7) ? null : jjdVarF1.L(iP7);
                        String strL4 = jjdVarF1.isNull(iP8) ? null : jjdVarF1.L(iP8);
                        String strL5 = jjdVarF1.isNull(iP9) ? null : jjdVarF1.L(iP9);
                        boolean z2 = ((int) jjdVarF1.getLong(iP10)) != 0;
                        String strL6 = jjdVarF1.isNull(iP11) ? null : jjdVarF1.L(iP11);
                        Integer num2 = jjdVarF1.isNull(iP12) ? null : new Integer((int) jjdVarF1.getLong(iP12));
                        Double d = jjdVarF1.isNull(iP13) ? null : new Double(jjdVarF1.getDouble(iP13));
                        String strL7 = jjdVarF1.isNull(i4) ? null : jjdVarF1.L(i4);
                        int i7 = iP15;
                        Integer num3 = jjdVarF1.isNull(i7) ? null : new Integer((int) jjdVarF1.getLong(i7));
                        int i8 = iP16;
                        Double d2 = jjdVarF1.isNull(i8) ? null : new Double(jjdVarF1.getDouble(i8));
                        int i9 = iP17;
                        int i10 = (int) jjdVarF1.getLong(i9);
                        int i11 = iP18;
                        String strL8 = jjdVarF1.isNull(i11) ? null : jjdVarF1.L(i11);
                        iP17 = i9;
                        int i12 = iP19;
                        String strL9 = jjdVarF1.isNull(i12) ? null : jjdVarF1.L(i12);
                        iP19 = i12;
                        int i13 = iP20;
                        String strL10 = jjdVarF1.isNull(i13) ? null : jjdVarF1.L(i13);
                        iP20 = i13;
                        int i14 = iP21;
                        int i15 = iP22;
                        arrayList2.add(new lv4(j3, strL, i5, i6, strL2, num, strL3, strL4, strL5, z2, strL6, num2, d, strL7, num3, d2, i10, strL8, strL9, strL10, ((int) jjdVarF1.getLong(i14)) != 0, ((int) jjdVarF1.getLong(i15)) != 0));
                        iP3 = iP3;
                        iP22 = i15;
                        iP15 = i7;
                        iP2 = i3;
                        iP14 = i4;
                        iP18 = i11;
                        iP4 = iP4;
                        iP16 = i8;
                        iP21 = i14;
                        iP = iP;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0("UPDATE episodes SET is_watched = ?, watched_at = ? WHERE show_backend_id = ? AND season_number = ? AND episode_number = ?");
                try {
                    jjdVarF2.e(1, z ? 1L : 0L);
                    if (str2 == null) {
                        jjdVarF2.j(2);
                    } else {
                        jjdVarF2.A(2, str2);
                    }
                    jjdVarF2.A(3, str);
                    jjdVarF2.e(4, i2);
                    jjdVarF2.e(5, i);
                    jjdVarF2.Z();
                    return woi.a;
                } finally {
                    jjdVarF2.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gu4(String str, boolean z, String str2, int i, int i2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = z;
        this.A = str2;
        this.B = i;
        this.C = i2;
    }
}
