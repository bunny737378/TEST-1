package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ExpandedMenuView;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class v48 implements tk9, AdapterView.OnItemClickListener {
    public Context q;
    public LayoutInflater t;
    public uj9 u;
    public ExpandedMenuView v;
    public sk9 w;
    public u48 x;

    public v48(ContextWrapper contextWrapper) {
        this.q = contextWrapper;
        this.t = LayoutInflater.from(contextWrapper);
    }

    @Override // defpackage.tk9
    public final void a(uj9 uj9Var, boolean z) {
        sk9 sk9Var = this.w;
        if (sk9Var != null) {
            sk9Var.a(uj9Var, z);
        }
    }

    public final u48 b() {
        u48 u48Var = this.x;
        if (u48Var != null) {
            return u48Var;
        }
        u48 u48Var2 = new u48(this);
        this.x = u48Var2;
        return u48Var2;
    }

    @Override // defpackage.tk9
    public final boolean c(qdg qdgVar) {
        if (!qdgVar.hasVisibleItems()) {
            return false;
        }
        wj9 wj9Var = new wj9();
        wj9Var.q = qdgVar;
        dm dmVar = new dm(qdgVar.a);
        zl zlVar = (zl) dmVar.b;
        v48 v48Var = new v48(zlVar.a);
        wj9Var.u = v48Var;
        v48Var.w = wj9Var;
        qdgVar.b(v48Var);
        zlVar.g = wj9Var.u.b();
        zlVar.h = wj9Var;
        View view = qdgVar.o;
        if (view != null) {
            zlVar.e = view;
        } else {
            zlVar.c = qdgVar.n;
            zlVar.d = qdgVar.m;
        }
        zlVar.f = wj9Var;
        em emVarD = dmVar.d();
        wj9Var.t = emVarD;
        emVarD.setOnDismissListener(wj9Var);
        WindowManager.LayoutParams attributes = wj9Var.t.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        wj9Var.t.show();
        sk9 sk9Var = this.w;
        if (sk9Var == null) {
            return true;
        }
        sk9Var.n(qdgVar);
        return true;
    }

    @Override // defpackage.tk9
    public final boolean d() {
        return false;
    }

    @Override // defpackage.tk9
    public final boolean e(zj9 zj9Var) {
        return false;
    }

    @Override // defpackage.tk9
    public final void f(sk9 sk9Var) {
        this.w = sk9Var;
    }

    public final vk9 g(ViewGroup viewGroup) {
        if (this.v == null) {
            this.v = (ExpandedMenuView) this.t.inflate(R.layout.abc_expanded_menu_layout, viewGroup, false);
            u48 u48Var = this.x;
            if (u48Var == null) {
                u48Var = new u48(this);
                this.x = u48Var;
            }
            this.v.setAdapter((ListAdapter) u48Var);
            this.v.setOnItemClickListener(this);
        }
        return this.v;
    }

    @Override // defpackage.tk9
    public final boolean h(zj9 zj9Var) {
        return false;
    }

    @Override // defpackage.tk9
    public final void i() {
        u48 u48Var = this.x;
        if (u48Var != null) {
            u48Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.tk9
    public final void k(Context context, uj9 uj9Var) {
        if (this.q != null) {
            this.q = context;
            if (this.t == null) {
                this.t = LayoutInflater.from(context);
            }
        }
        this.u = uj9Var;
        u48 u48Var = this.x;
        if (u48Var != null) {
            u48Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.u.r(this.x.getItem(i), this, 0);
    }
}
