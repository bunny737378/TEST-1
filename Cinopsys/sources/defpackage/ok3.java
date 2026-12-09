package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ok3 extends ojg implements ut5 {
    public final /* synthetic */ wh9 A;
    public final /* synthetic */ int B;
    public final /* synthetic */ String C;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ long y;
    public final /* synthetic */ qk3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ok3(byte b, int i, long j, ja3 ja3Var, qk3 qk3Var, wh9 wh9Var, String str) {
        super(2, ja3Var);
        this.w = b;
        this.y = j;
        this.z = qk3Var;
        this.A = wh9Var;
        this.B = i;
        this.C = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((ok3) v(ja3Var, bjdVar)).x(woiVar);
                break;
            default:
                ((ok3) v(ja3Var, bjdVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                ok3 ok3Var = new ok3((byte) 0, this.B, this.y, ja3Var, this.z, this.A, this.C);
                ok3Var.x = obj;
                return ok3Var;
            default:
                ok3 ok3Var2 = new ok3((byte) 1, this.B, this.y, ja3Var, this.z, this.A, this.C);
                ok3Var2.x = obj;
                return ok3Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.C;
        int i = this.B;
        wh9 wh9Var = this.A;
        long j = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("UPDATE custom_media_images SET custom_backdrop_url = ?, updated_at = ? WHERE media_type = ? AND tmdb_id = ? AND entity_backend_id IN (?, '')");
                try {
                    jjdVarF0.j(1);
                    jjdVarF0.e(2, j);
                    jjdVarF0.A(3, hi2.j(wh9Var));
                    jjdVarF0.e(4, i);
                    jjdVarF0.A(5, str);
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("UPDATE custom_media_images SET custom_poster_url = ?, updated_at = ? WHERE media_type = ? AND tmdb_id = ? AND entity_backend_id IN (?, '')");
                try {
                    jjdVarF1.j(1);
                    jjdVarF1.e(2, j);
                    jjdVarF1.A(3, hi2.j(wh9Var));
                    jjdVarF1.e(4, i);
                    jjdVarF1.A(5, str);
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
