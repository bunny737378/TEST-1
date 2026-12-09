package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class tk7 extends znk {
    public final /* synthetic */ long A;
    public final ok7 t;
    public final om7 u;
    public final int v;
    public final /* synthetic */ om7 w;
    public final /* synthetic */ ml7 x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk7(ok7 ok7Var, om7 om7Var, int i, ml7 ml7Var, int i2, int i3, long j) {
        super((byte) 2);
        this.w = om7Var;
        this.x = ml7Var;
        this.y = i2;
        this.z = i3;
        this.A = j;
        this.t = ok7Var;
        this.u = om7Var;
        this.v = i;
    }

    public final yk7 a0(int i, int i2, int i3, int i4, long j) {
        int i5;
        ok7 ok7Var = this.t;
        Object objA = ok7Var.a(i);
        Object objC = ok7Var.b.C(i);
        List listR = r(this.u, i, j);
        if (g63.f(j)) {
            i5 = g63.j(j);
        } else {
            if (!g63.e(j)) {
                m17.a("does not have fixed height");
            }
            i5 = g63.i(j);
        }
        eh7 layoutDirection = this.w.t.getLayoutDirection();
        im7 im7Var = this.x.l;
        return new yk7(i, objA, i5, i4, layoutDirection, this.y, this.z, listR, this.A, objC, im7Var, j, i2, i3);
    }

    @Override // defpackage.znk
    public final pm7 p(int i, int i2, int i3, long j) {
        return a0(i, i2, i3, this.v, j);
    }
}
