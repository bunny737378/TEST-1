package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u1j extends ojg implements ut5 {
    public final /* synthetic */ long A;
    public final /* synthetic */ long B;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u1j(String str, long j, long j2, long j3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = j;
        this.A = j2;
        this.B = j3;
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
        return ((u1j) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                u1j u1jVar = new u1j(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
                u1jVar.x = obj;
                return u1jVar;
            default:
                u1j u1jVar2 = new u1j(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
                u1jVar2.x = obj;
                return u1jVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        long j = this.B;
        long j2 = this.A;
        long j3 = this.z;
        String str = this.y;
        boolean z = false;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT EXISTS(\n            SELECT 1 FROM watch_history\n            WHERE media_backend_id = ? AND media_type = 'movie'\n            AND provenance IN ('LOCAL','UNBOUND','RESTORED')\n            AND created_at >= ? AND NOT (pushed_at > 0 AND pushed_at >= ? AND pushed_at < ?)\n        )\n    ");
                try {
                    jjdVarF0.A(1, str);
                    jjdVarF0.e(2, j3);
                    jjdVarF0.e(3, j2);
                    jjdVarF0.e(4, j);
                    if (jjdVarF0.Z() && ((int) jjdVarF0.getLong(0)) != 0) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    jjdVarF0.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        SELECT EXISTS(\n            SELECT 1 FROM watch_history\n            WHERE show_backend_id = ? AND provenance IN ('LOCAL','UNBOUND','RESTORED')\n            AND created_at >= ? AND NOT (pushed_at > 0 AND pushed_at >= ? AND pushed_at < ?)\n        )\n    ");
                try {
                    jjdVarF1.A(1, str);
                    jjdVarF1.e(2, j3);
                    jjdVarF1.e(3, j2);
                    jjdVarF1.e(4, j);
                    if (jjdVarF1.Z() && ((int) jjdVarF1.getLong(0)) != 0) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
