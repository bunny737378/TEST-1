package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kk2 extends ojg implements ut5 {
    public final /* synthetic */ wh9 A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ ok2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kk2(String str, ok2 ok2Var, wh9 wh9Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = ok2Var;
        this.A = wh9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((kk2) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            default:
                return ((kk2) v(ja3Var, bjdVar)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                kk2 kk2Var = new kk2(this.y, this.z, this.A, ja3Var, (byte) 0);
                kk2Var.x = obj;
                return kk2Var;
            default:
                kk2 kk2Var2 = new kk2(this.y, this.z, this.A, ja3Var, (byte) 1);
                kk2Var2.x = obj;
                return kk2Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        wh9 wh9Var = this.A;
        String str = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("DELETE FROM collected_items WHERE backend_id = ? AND item_media_type = ?");
                try {
                    jjdVarF0.A(1, str);
                    jjdVarF0.A(2, wh9Var.name());
                    jjdVarF0.Z();
                    return woi.a;
                } finally {
                    jjdVarF0.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("SELECT EXISTS(SELECT 1 FROM collected_items WHERE backend_id = ? AND item_media_type = ?)");
                try {
                    jjdVarF1.A(1, str);
                    jjdVarF1.A(2, wh9Var.name());
                    boolean z = false;
                    if (jjdVarF1.Z()) {
                        z = ((int) jjdVarF1.getLong(0)) != 0;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
