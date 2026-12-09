package defpackage;

import android.R;
import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ay {
    public final cy a;
    public final xx b;
    public final xx c;
    public final View d;

    public ay(cy cyVar, xx xxVar, xx xxVar2, View view) {
        this.a = cyVar;
        this.b = xxVar;
        this.c = xxVar2;
        this.d = view;
    }

    public final boolean a(Menu menu) {
        int i;
        pzg pzgVar = (pzg) this.b.b();
        if (e77.i(pzgVar, null)) {
            return false;
        }
        menu.clear();
        List list = pzgVar.a;
        int size = list.size();
        int i2 = 1;
        int i3 = 1;
        for (int i4 = 0; i4 < size; i4++) {
            ozg ozgVar = (ozg) list.get(i4);
            if (ozgVar instanceof a0h) {
                int i5 = i2 + 1;
                Object obj = ozgVar.a;
                if (e77.i(obj, o7g.b)) {
                    i = R.id.cut;
                } else if (e77.i(obj, o7g.c)) {
                    i = R.id.copy;
                } else if (e77.i(obj, o7g.d)) {
                    i = R.id.paste;
                } else if (e77.i(obj, o7g.e)) {
                    i = R.id.selectAll;
                } else {
                    i = e77.i(obj, o7g.f) ? R.id.autofill : i2;
                }
                final a0h a0hVar = (a0h) ozgVar;
                MenuItem menuItemAdd = menu.add(i3, i, i2, a0hVar.b);
                menuItemAdd.setShowAsAction(2);
                menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: zx
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        a0hVar.d.j(this.a);
                        return true;
                    }
                });
                i2 = i5;
            } else if (ozgVar instanceof g0h) {
                if (Build.VERSION.SDK_INT >= 28) {
                    g0h g0hVar = (g0h) ozgVar;
                    l50.a(menu, i2, this.d.getContext(), g0hVar.b, g0hVar.c, g0hVar.d);
                    i2++;
                }
            } else if (ozgVar instanceof e0h) {
                i3++;
            }
        }
        return true;
    }
}
