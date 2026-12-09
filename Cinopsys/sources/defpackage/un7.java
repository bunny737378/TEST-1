package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class un7 extends znk {
    public final /* synthetic */ pg1 A;
    public final /* synthetic */ qg1 B;
    public final /* synthetic */ int C;
    public final /* synthetic */ int D;
    public final /* synthetic */ long E;
    public final /* synthetic */ do7 F;
    public final nn7 t;
    public final om7 u;
    public final long v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ om7 x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un7(long j, boolean z, nn7 nn7Var, om7 om7Var, int i, int i2, pg1 pg1Var, qg1 qg1Var, int i3, int i4, long j2, do7 do7Var) {
        super((byte) 2);
        this.w = z;
        this.x = om7Var;
        this.y = i;
        this.z = i2;
        this.A = pg1Var;
        this.B = qg1Var;
        this.C = i3;
        this.D = i4;
        this.E = j2;
        this.F = do7Var;
        this.t = nn7Var;
        this.u = om7Var;
        this.v = h63.b(0, z ? g63.h(j) : Integer.MAX_VALUE, 0, z ? Integer.MAX_VALUE : g63.g(j), 5);
    }

    public final xn7 a0(int i, long j) {
        nn7 nn7Var = this.t;
        Object objA = nn7Var.a(i);
        Object objC = nn7Var.b.C(i);
        return new xn7(i, r(this.u, i, j), this.w, this.A, this.B, this.x.t.getLayoutDirection(), this.C, this.D, i == this.y + (-1) ? 0 : this.z, this.E, objA, objC, this.F.n, j);
    }

    @Override // defpackage.znk
    public final pm7 p(int i, int i2, int i3, long j) {
        return a0(i, j);
    }
}
