package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class uc9 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ gt5 B;
    public final /* synthetic */ LinkedHashMap C;
    public final /* synthetic */ ut5 D;
    public final /* synthetic */ wt5 E;
    public final /* synthetic */ String F;
    public final /* synthetic */ ut5 G;
    public final /* synthetic */ i23 H;
    public /* synthetic */ int w;
    public final /* synthetic */ cd9 x;
    public final /* synthetic */ int y;
    public final /* synthetic */ tb9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc9(cd9 cd9Var, int i, tb9 tb9Var, String str, gt5 gt5Var, LinkedHashMap linkedHashMap, ut5 ut5Var, wt5 wt5Var, String str2, ut5 ut5Var2, i23 i23Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = cd9Var;
        this.y = i;
        this.z = tb9Var;
        this.A = str;
        this.B = gt5Var;
        this.C = linkedHashMap;
        this.D = ut5Var;
        this.E = wt5Var;
        this.F = str2;
        this.G = ut5Var2;
        this.H = i23Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((uc9) v((ja3) obj2, Integer.valueOf(((Number) obj).intValue()))).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        uc9 uc9Var = new uc9(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, ja3Var);
        uc9Var.w = ((Number) obj).intValue();
        return uc9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i = this.w;
        d26.N(obj);
        ut5 ut5Var = this.G;
        cd9 cd9Var = this.x;
        int i2 = this.y;
        tb9 tb9Var = this.z;
        String str = this.A;
        gt5 gt5Var = this.B;
        LinkedHashMap linkedHashMap = this.C;
        rg5 rg5VarK = qgl.K(new ba0(new sc9(cd9Var, i2, tb9Var, str, gt5Var, linkedHashMap, i, this.D, this.E, this.F, ut5Var, null), (byte) 11), cd9Var.m);
        un unVar = new un(1, cd9Var, cd9.class, "isRetryableError", "isRetryableError(Ljava/lang/Throwable;)Z", 0, (byte) 29);
        rg5VarK.getClass();
        return new ih5(new ph5(rg5VarK, new o25(unVar, null, (byte) 0), (byte) 0), new tc9(linkedHashMap, i, cd9Var, this.H, null), (byte) 1);
    }
}
