package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d7 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ int B;
    public /* synthetic */ Object w;
    public final /* synthetic */ int x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(int i, String str, String str2, int i2, int i3, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = i;
        this.y = str;
        this.z = str2;
        this.A = i2;
        this.B = i3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((d7) v((ja3) obj2, (bjd) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        d7 d7Var = new d7(this.x, this.y, this.z, this.A, this.B, ja3Var);
        d7Var.w = obj;
        return d7Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        ww4 ww4Var;
        int i = this.x;
        bjd bjdVar = (bjd) this.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT CASE WHEN e.is_watched = 1 AND e.show_backend_id NOT IN (SELECT backend_id FROM shows WHERE anime_type = 'movie') AND (? = 0 OR (e.show_backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')) AND NOT EXISTS (SELECT 1 FROM hidden_items hss WHERE hss.media_type = 'SEASON' AND hss.section IN ('CALENDAR', 'DROPPED') AND hss.backend_id = e.show_backend_id AND hss.season_number = e.season_number))) THEN 1 ELSE 0 END AS counted,\n               CASE WHEN e.first_aired IS NOT NULL AND e.first_aired <= ? THEN 1 ELSE 0 END AS aired,\n               COALESCE(e.runtime, sh.runtime, 45) AS minutes,\n               (SELECT COUNT(*) FROM episodes w WHERE w.show_backend_id = e.show_backend_id AND w.is_watched = 1) AS show_watched,\n               EXISTS (SELECT 1 FROM shows s WHERE s.backend_id = e.show_backend_id AND s.user_rating IS NOT NULL\n                       AND COALESCE(s.anime_type, '') != 'movie' AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))) AS show_rated\n        FROM episodes e LEFT JOIN shows sh ON sh.backend_id = e.show_backend_id\n        WHERE e.show_backend_id = ? AND e.season_number = ? AND e.episode_number = ?\n    ");
        long j = i;
        try {
            jjdVarF0.e(1, j);
            jjdVarF0.A(2, this.y);
            jjdVarF0.e(3, j);
            jjdVarF0.A(4, this.z);
            jjdVarF0.e(5, this.A);
            jjdVarF0.e(6, this.B);
            if (jjdVarF0.Z()) {
                ww4Var = new ww4(((int) jjdVarF0.getLong(0)) != 0, ((int) jjdVarF0.getLong(1)) != 0, (int) jjdVarF0.getLong(2), (int) jjdVarF0.getLong(3), ((int) jjdVarF0.getLong(4)) != 0);
            } else {
                ww4Var = null;
            }
            return ww4Var;
        } finally {
            jjdVarF0.close();
        }
    }
}
