package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class i3a extends cj8 implements cd7 {
    public final wdb v;
    public bw7 w;
    public final int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3a(wdb wdbVar, Object obj, bw7 bw7Var) {
        super(obj, bw7Var.a, (byte) 1);
        wdbVar.getClass();
        this.v = wdbVar;
        this.w = bw7Var;
        this.x = wdbVar.v.x;
    }

    @Override // defpackage.cj8, java.util.Map.Entry
    public final Object getValue() {
        return this.w.a;
    }

    @Override // defpackage.cj8, java.util.Map.Entry
    public final Object setValue(Object obj) {
        bw7 bw7Var = this.w;
        Object obj2 = bw7Var.a;
        bw7 bw7Var2 = new bw7(obj, bw7Var.b, bw7Var.c);
        this.w = bw7Var2;
        wdb wdbVar = this.v;
        bdb bdbVar = wdbVar.v;
        int i = bdbVar.x;
        int i2 = this.x;
        Object obj3 = this.t;
        if (i == i2) {
            wdbVar.q = null;
            bdbVar.put(obj3, bw7Var2);
            return obj2;
        }
        if (bdbVar.containsKey(obj3)) {
            wdbVar.put(obj3, obj);
        }
        return obj2;
    }
}
