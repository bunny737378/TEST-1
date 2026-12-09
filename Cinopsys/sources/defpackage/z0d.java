package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class z0d implements and {
    public final LinkedHashSet a = new LinkedHashSet();

    public z0d(pq6 pq6Var) {
        pq6Var.H("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.and
    public final Bundle a() {
        Bundle bundleV = jn4.v((k3b[]) Arrays.copyOf(new k3b[0], 0));
        List listY1 = ql2.y1(this.a);
        bundleV.putStringArrayList("classes_to_restore", listY1 instanceof ArrayList ? (ArrayList) listY1 : new ArrayList<>(listY1));
        return bundleV;
    }

    public final void b(String str) {
        this.a.add(str);
    }
}
