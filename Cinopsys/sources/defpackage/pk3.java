package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pk3 extends ojg implements ut5 {
    public final /* synthetic */ qk3 A;
    public final /* synthetic */ wh9 B;
    public final /* synthetic */ int C;
    public final /* synthetic */ String D;
    public /* synthetic */ Object w;
    public final /* synthetic */ String x;
    public final /* synthetic */ String y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk3(String str, String str2, long j, qk3 qk3Var, wh9 wh9Var, int i, String str3, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = str;
        this.y = str2;
        this.z = j;
        this.A = qk3Var;
        this.B = wh9Var;
        this.C = i;
        this.D = str3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        pk3 pk3Var = (pk3) v((ja3) obj2, (bjd) obj);
        woi woiVar = woi.a;
        pk3Var.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        pk3 pk3Var = new pk3(this.x, this.y, this.z, this.A, this.B, this.C, this.D, ja3Var);
        pk3Var.w = obj;
        return pk3Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("UPDATE custom_media_images SET custom_poster_url = ?, custom_backdrop_url = ?, updated_at = ? WHERE media_type = ? AND tmdb_id = ? AND entity_backend_id = ?");
        try {
            String str = this.x;
            if (str == null) {
                jjdVarF0.j(1);
            } else {
                jjdVarF0.A(1, str);
            }
            String str2 = this.y;
            if (str2 == null) {
                jjdVarF0.j(2);
            } else {
                jjdVarF0.A(2, str2);
            }
            jjdVarF0.e(3, this.z);
            jjdVarF0.A(4, hi2.j(this.B));
            jjdVarF0.e(5, this.C);
            jjdVarF0.A(6, this.D);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }
}
