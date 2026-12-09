package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class rj9 extends BaseAdapter {
    public final uj9 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public rj9(uj9 uj9Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = uj9Var;
        this.f = i;
        a();
    }

    public final void a() {
        uj9 uj9Var = this.a;
        zj9 zj9Var = uj9Var.v;
        if (zj9Var != null) {
            uj9Var.j();
            ArrayList arrayList = uj9Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((zj9) arrayList.get(i)) == zj9Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final zj9 getItem(int i) {
        ArrayList arrayListM;
        boolean z = this.d;
        uj9 uj9Var = this.a;
        if (z) {
            uj9Var.j();
            arrayListM = uj9Var.j;
        } else {
            arrayListM = uj9Var.m();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (zj9) arrayListM.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListM;
        boolean z = this.d;
        uj9 uj9Var = this.a;
        if (z) {
            uj9Var.j();
            arrayListM = uj9Var.j;
        } else {
            arrayListM = uj9Var.m();
        }
        return this.b < 0 ? arrayListM.size() : arrayListM.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.e.inflate(this.f, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.a.n() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        uk9 uk9Var = (uk9) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        uk9Var.a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
