package defpackage;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class kq5 extends ayc implements wzi, ioa, dh, cnd, zq5 {
    public final lq5 u;
    public final Context v;
    public final Handler w;
    public final wq5 x;
    public final /* synthetic */ lq5 y;

    public kq5(lq5 lq5Var) {
        this.y = lq5Var;
        Handler handler = new Handler();
        this.x = new wq5();
        this.u = lq5Var;
        this.v = lq5Var;
        this.w = handler;
    }

    @Override // defpackage.ayc
    public final View R(int i) {
        return this.y.findViewById(i);
    }

    @Override // defpackage.ayc
    public final boolean T() {
        Window window = this.y.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // defpackage.ioa
    public final goa b() {
        return this.y.b();
    }

    @Override // defpackage.dh
    public final nw2 d() {
        return this.y.A;
    }

    @Override // defpackage.wzi
    public final uzi e() {
        return this.y.e();
    }

    @Override // defpackage.cnd
    public final pq6 f() {
        return (pq6) this.y.v.u;
    }

    @Override // defpackage.ns7
    public final ss7 h() {
        return this.y.O;
    }

    @Override // defpackage.zq5
    public final void a() {
    }
}
