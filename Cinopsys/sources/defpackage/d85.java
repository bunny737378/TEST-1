package defpackage;

import android.content.IntentSender;

/* JADX INFO: loaded from: classes2.dex */
public final class d85 implements dd0 {
    public int q;
    public int t;
    public final Object u;

    public d85(int i, int i2, jw6 jw6Var) {
        jw6Var.getClass();
        this.q = i;
        this.t = i2;
        this.u = jw6Var;
    }

    @Override // defpackage.dd0
    public final void C(ut5 ut5Var, Object obj) {
        ((dd0) this.u).C(ut5Var, obj);
    }

    @Override // defpackage.dd0
    public final void a(int i, Object obj) {
        ((dd0) this.u).a(i + (this.t == 0 ? this.q : 0), obj);
    }

    @Override // defpackage.dd0
    public final void b(Object obj) {
        this.t++;
        ((dd0) this.u).b(obj);
    }

    public final q57 c() {
        return new q57((IntentSender) this.u, null, this.q, this.t);
    }

    public final int d() {
        return this.t;
    }

    @Override // defpackage.dd0
    public final void e() {
        ((dd0) this.u).e();
    }

    public final et5 f() {
        return (et5) this.u;
    }

    @Override // defpackage.dd0
    public final void g(int i, int i2, int i3) {
        int i4 = this.t == 0 ? this.q : 0;
        ((dd0) this.u).g(i + i4, i2 + i4, i3);
    }

    @Override // defpackage.dd0
    public final void h(int i, int i2) {
        ((dd0) this.u).h(i + (this.t == 0 ? this.q : 0), i2);
    }

    public final int i() {
        return this.q;
    }

    public final void j(int i, int i2) {
        this.t = i;
        this.q = i2;
    }

    @Override // defpackage.dd0
    public final void p() {
        if (this.t <= 0) {
            g13.a("OffsetApplier up called with no corresponding down");
        }
        this.t--;
        ((dd0) this.u).p();
    }

    @Override // defpackage.dd0
    public final void v(int i, Object obj) {
        ((dd0) this.u).v(i + (this.t == 0 ? this.q : 0), obj);
    }

    @Override // defpackage.dd0
    public final Object y() {
        return ((dd0) this.u).y();
    }

    public d85(IntentSender intentSender) {
        intentSender.getClass();
        this.u = intentSender;
    }

    public d85(dd0 dd0Var, int i) {
        this.u = dd0Var;
        this.q = i;
    }

    public d85(int i, int i2, et5 et5Var) {
        this.q = i;
        this.t = i2;
        this.u = et5Var;
    }
}
