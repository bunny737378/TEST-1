package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class yq5 extends pzi {
    public static final wy3 h = new wy3(1);
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public yq5(boolean z) {
        this.e = z;
    }

    @Override // defpackage.pzi
    public final void d() {
        if (wq5.F(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public final void e(iq5 iq5Var) {
        if (wq5.F(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + iq5Var);
        }
        f(iq5Var.w);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yq5.class != obj.getClass()) {
            return false;
        }
        yq5 yq5Var = (yq5) obj;
        return this.b.equals(yq5Var.b) && this.c.equals(yq5Var.c) && this.d.equals(yq5Var.d);
    }

    public final void f(String str) {
        HashMap map = this.c;
        yq5 yq5Var = (yq5) map.get(str);
        if (yq5Var != null) {
            yq5Var.d();
            map.remove(str);
        }
        HashMap map2 = this.d;
        uzi uziVar = (uzi) map2.get(str);
        if (uziVar != null) {
            uziVar.a();
            map2.remove(str);
        }
    }

    public final void g(iq5 iq5Var) {
        if (this.g) {
            if (wq5.F(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.b.remove(iq5Var.w) == null || !wq5.F(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + iq5Var);
        }
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
