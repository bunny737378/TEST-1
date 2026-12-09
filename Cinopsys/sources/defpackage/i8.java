package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i8 extends ojg implements gt5 {
    public final /* synthetic */ t8 w;
    public final /* synthetic */ z8 x;
    public final /* synthetic */ ww4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(t8 t8Var, z8 z8Var, ww4 ww4Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = t8Var;
        this.x = z8Var;
        this.y = ww4Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((i8) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new i8(this.w, this.x, this.y, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i;
        d26.N(obj);
        if (((w8) this.x).e) {
            ww4 ww4Var = this.y;
            if (ww4Var.e) {
                i = ww4Var.d != 1 ? 0 : 1;
            }
        }
        x7 x7Var = t8.h;
        this.w.getClass();
        return new Integer(i);
    }
}
