package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class fn6 implements fp6 {
    public final qo6 q;
    public final psi t;
    public final j23 u;
    public final ua6 v;

    public fn6(ip6 ip6Var) {
        this.q = ip6Var.b;
        this.t = ip6Var.a.b();
        this.u = ip6Var.f;
        this.v = new ua6((Map) ip6Var.c.q, true);
    }

    @Override // defpackage.fp6
    public final ln6 N() {
        throw new IllegalStateException("Call is not initialized");
    }

    @Override // defpackage.po6
    public final qa6 a() {
        return this.v;
    }

    @Override // defpackage.fp6
    public final qo6 g() {
        return this.q;
    }

    @Override // defpackage.fp6
    public final j23 getAttributes() {
        return this.u;
    }

    @Override // defpackage.fp6
    public final psi y() {
        return this.t;
    }
}
