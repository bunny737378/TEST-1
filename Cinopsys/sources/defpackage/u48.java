package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class u48 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ v48 b;

    public u48(v48 v48Var) {
        this.b = v48Var;
        a();
    }

    public final void a() {
        uj9 uj9Var = this.b.u;
        zj9 zj9Var = uj9Var.v;
        if (zj9Var != null) {
            uj9Var.j();
            ArrayList arrayList = uj9Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((zj9) arrayList.get(i)) == zj9Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final zj9 getItem(int i) {
        uj9 uj9Var = this.b.u;
        uj9Var.j();
        ArrayList arrayList = uj9Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (zj9) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        uj9 uj9Var = this.b.u;
        uj9Var.j();
        int size = uj9Var.j.size();
        return this.a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.t.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((uk9) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
