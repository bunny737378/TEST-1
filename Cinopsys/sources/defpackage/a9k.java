package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class a9k extends ke implements sj9 {
    public final Context u;
    public final uj9 v;
    public j27 w;
    public WeakReference x;
    public final /* synthetic */ b9k y;

    public a9k(b9k b9kVar, Context context, j27 j27Var) {
        this.y = b9kVar;
        this.u = context;
        this.w = j27Var;
        uj9 uj9Var = new uj9(context);
        uj9Var.l = true;
        this.v = uj9Var;
        uj9Var.e = this;
    }

    @Override // defpackage.ke
    public final void a() {
        b9k b9kVar = this.y;
        if (b9kVar.i != this) {
            return;
        }
        if (b9kVar.p) {
            b9kVar.j = this;
            b9kVar.k = this.w;
        } else {
            this.w.D(this);
        }
        this.w = null;
        b9kVar.a(false);
        ActionBarContextView actionBarContextView = b9kVar.f;
        if (actionBarContextView.C == null) {
            actionBarContextView.e();
        }
        b9kVar.c.setHideOnContentScrollEnabled(b9kVar.u);
        b9kVar.i = null;
    }

    @Override // defpackage.sj9
    public final boolean b(uj9 uj9Var, MenuItem menuItem) {
        j27 j27Var = this.w;
        if (j27Var != null) {
            return ((gi) j27Var.t).c(this, menuItem);
        }
        return false;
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
        return this.v;
    }

    @Override // defpackage.ke
    public final MenuInflater e() {
        return new ggg(this.u);
    }

    @Override // defpackage.ke
    public final CharSequence f() {
        return this.y.f.getSubtitle();
    }

    @Override // defpackage.sj9
    public final void g(uj9 uj9Var) {
        if (this.w != null) {
            i();
            ge geVar = this.y.f.v;
            if (geVar != null) {
                geVar.l();
            }
        }
    }

    @Override // defpackage.ke
    public final CharSequence h() {
        return this.y.f.getTitle();
    }

    @Override // defpackage.ke
    public final void i() {
        if (this.y.i != this) {
            return;
        }
        uj9 uj9Var = this.v;
        uj9Var.z();
        try {
            this.w.E(this, uj9Var);
        } finally {
            uj9Var.y();
        }
    }

    @Override // defpackage.ke
    public final boolean j() {
        return this.y.f.K;
    }

    @Override // defpackage.ke
    public final void k(View view) {
        this.y.f.setCustomView(view);
        this.x = new WeakReference(view);
    }

    @Override // defpackage.ke
    public final void l(int i) {
        m(this.y.a.getResources().getString(i));
    }

    @Override // defpackage.ke
    public final void m(CharSequence charSequence) {
        this.y.f.setSubtitle(charSequence);
    }

    @Override // defpackage.ke
    public final void n(int i) {
        o(this.y.a.getResources().getString(i));
    }

    @Override // defpackage.ke
    public final void o(CharSequence charSequence) {
        this.y.f.setTitle(charSequence);
    }

    @Override // defpackage.ke
    public final void p(boolean z) {
        this.t = z;
        this.y.f.setTitleOptional(z);
    }
}
