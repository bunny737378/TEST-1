package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class o4g extends ke implements sj9 {
    public final Context u;
    public final ActionBarContextView v;
    public final j27 w;
    public WeakReference x;
    public boolean y;
    public final uj9 z;

    public o4g(Context context, ActionBarContextView actionBarContextView, j27 j27Var) {
        this.u = context;
        this.v = actionBarContextView;
        this.w = j27Var;
        uj9 uj9Var = new uj9(actionBarContextView.getContext());
        uj9Var.l = true;
        this.z = uj9Var;
        uj9Var.e = this;
    }

    @Override // defpackage.ke
    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        this.w.D(this);
    }

    @Override // defpackage.sj9
    public final boolean b(uj9 uj9Var, MenuItem menuItem) {
        return ((gi) this.w.t).c(this, menuItem);
    }

    @Override // defpackage.ke
    public final View c() {
        WeakReference weakReference = this.x;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.ke
    public final uj9 d() {
        return this.z;
    }

    @Override // defpackage.ke
    public final MenuInflater e() {
        return new ggg(this.v.getContext());
    }

    @Override // defpackage.ke
    public final CharSequence f() {
        return this.v.getSubtitle();
    }

    @Override // defpackage.sj9
    public final void g(uj9 uj9Var) {
        i();
        ge geVar = this.v.v;
        if (geVar != null) {
            geVar.l();
        }
    }

    @Override // defpackage.ke
    public final CharSequence h() {
        return this.v.getTitle();
    }

    @Override // defpackage.ke
    public final void i() {
        this.w.E(this, this.z);
    }

    @Override // defpackage.ke
    public final boolean j() {
        return this.v.K;
    }

    @Override // defpackage.ke
    public final void k(View view) {
        this.v.setCustomView(view);
        this.x = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.ke
    public final void l(int i) {
        m(this.u.getString(i));
    }

    @Override // defpackage.ke
    public final void m(CharSequence charSequence) {
        this.v.setSubtitle(charSequence);
    }

    @Override // defpackage.ke
    public final void n(int i) {
        o(this.u.getString(i));
    }

    @Override // defpackage.ke
    public final void o(CharSequence charSequence) {
        this.v.setTitle(charSequence);
    }

    @Override // defpackage.ke
    public final void p(boolean z) {
        this.t = z;
        this.v.setTitleOptional(z);
    }
}
