package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g45 extends ojg implements ut5 {
    public final /* synthetic */ wh9 A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ m45 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g45(String str, m45 m45Var, wh9 wh9Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = m45Var;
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
                ((g45) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            default:
                return ((g45) v(ja3Var, bjdVar)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                g45 g45Var = new g45(this.y, this.z, this.A, ja3Var, (byte) 0);
                g45Var.x = obj;
                return g45Var;
            default:
                g45 g45Var2 = new g45(this.y, this.z, this.A, ja3Var, (byte) 1);
                g45Var2.x = obj;
                return g45Var2;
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
                jjd jjdVarF0 = bjdVar.f0("DELETE FROM favourite_items WHERE backend_id = ? AND item_media_type = ?");
                try {
                    jjdVarF0.A(1, str);
                    jjdVarF0.A(2, hi2.j(wh9Var));
                    jjdVarF0.Z();
                    return woi.a;
                } finally {
                    jjdVarF0.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("SELECT EXISTS(SELECT 1 FROM favourite_items WHERE backend_id = ? AND item_media_type = ?)");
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
