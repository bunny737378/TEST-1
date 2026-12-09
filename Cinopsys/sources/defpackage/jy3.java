package defpackage;

import android.util.Log;
import android.view.ViewGroup;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class jy3 {
    public final ViewGroup a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public boolean d = false;

    public jy3(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    public static jy3 d(ViewGroup viewGroup, hi2 hi2Var) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof jy3) {
            return (jy3) tag;
        }
        hi2Var.getClass();
        jy3 jy3Var = new jy3(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, jy3Var);
        return jy3Var;
    }

    public static jy3 e(ViewGroup viewGroup, wq5 wq5Var) {
        return d(viewGroup, wq5Var.D());
    }

    public final void a(ArrayList arrayList, boolean z) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            ((l2g) it.next()).getClass();
            throw null;
        }
        if (wq5.F(2)) {
            Log.v("FragmentManager", "Executing operations from null to null");
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList(arrayList);
        ((l2g) lra.m(1, arrayList)).getClass();
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            ((l2g) it2.next()).getClass();
            throw null;
        }
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            ((l2g) it3.next()).b();
            throw null;
        }
        HashMap map = new HashMap();
        if (arrayList3.size() > 0) {
            ((iy3) arrayList3.get(0)).getClass();
            throw null;
        }
        if (arrayList3.size() > 0) {
            ((iy3) arrayList3.get(0)).getClass();
            map.put(null, Boolean.FALSE);
            throw null;
        }
        boolean zContainsValue = map.containsValue(Boolean.TRUE);
        this.a.getContext();
        ArrayList arrayList5 = new ArrayList();
        if (arrayList2.size() > 0) {
            ((hy3) arrayList2.get(0)).getClass();
            throw null;
        }
        if (arrayList5.size() > 0) {
            ((hy3) arrayList5.get(0)).getClass();
            if (!zContainsValue || !wq5.F(2)) {
                throw null;
            }
            Log.v("FragmentManager", "Ignoring Animation set on null as Animations cannot run alongside Transitions.");
            throw null;
        }
        if (arrayList4.size() > 0) {
            ((l2g) arrayList4.get(0)).getClass();
            throw null;
        }
        arrayList4.clear();
        if (wq5.F(2)) {
            Log.v("FragmentManager", "Completed executing operations from null to null");
        }
    }

    public final void b() {
        ViewGroup viewGroup = this.a;
        WeakHashMap weakHashMap = dzi.a;
        if (!viewGroup.isAttachedToWindow()) {
            c();
            this.d = false;
            return;
        }
        synchronized (this.b) {
            if (!this.b.isEmpty()) {
                ArrayList arrayList = new ArrayList(this.c);
                this.c.clear();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    l2g l2gVar = (l2g) obj;
                    if (wq5.F(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + l2gVar);
                    }
                    l2gVar.a();
                    this.c.add(l2gVar);
                }
                g();
                ArrayList arrayList2 = new ArrayList(this.b);
                this.b.clear();
                this.c.addAll(arrayList2);
                if (wq5.F(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                }
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    ((l2g) obj2).b();
                }
                a(arrayList2, this.d);
                this.d = false;
                if (wq5.F(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                }
            }
        }
    }

    public final void c() {
        String str;
        String str2;
        if (wq5.F(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        ViewGroup viewGroup = this.a;
        WeakHashMap weakHashMap = dzi.a;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.b) {
            g();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((l2g) obj).b();
            }
            ArrayList arrayList2 = new ArrayList(this.c);
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                l2g l2gVar = (l2g) obj2;
                if (wq5.F(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("SpecialEffectsController: ");
                    if (zIsAttachedToWindow) {
                        str2 = "";
                    } else {
                        str2 = "Container " + this.a + " is not attached to window. ";
                    }
                    sb.append(str2);
                    sb.append("Cancelling running operation ");
                    sb.append(l2gVar);
                    Log.v("FragmentManager", sb.toString());
                }
                l2gVar.a();
            }
            ArrayList arrayList3 = new ArrayList(this.b);
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                l2g l2gVar2 = (l2g) obj3;
                if (wq5.F(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: ");
                    if (zIsAttachedToWindow) {
                        str = "";
                    } else {
                        str = "Container " + this.a + " is not attached to window. ";
                    }
                    sb2.append(str);
                    sb2.append("Cancelling pending operation ");
                    sb2.append(l2gVar2);
                    Log.v("FragmentManager", sb2.toString());
                }
                l2gVar2.a();
            }
        }
    }

    public final void f() {
        synchronized (this.b) {
            g();
            int size = this.b.size() - 1;
            if (size >= 0) {
                ((l2g) this.b.get(size)).getClass();
                throw null;
            }
        }
    }

    public final void g() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((l2g) obj).getClass();
        }
    }

    public final void h(boolean z) {
        this.d = z;
    }
}
