package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class xmd implements and {
    public final pq6 a;
    public boolean b;
    public Bundle c;
    public final cvg d;

    public xmd(pq6 pq6Var, wzi wziVar) {
        pq6Var.getClass();
        this.a = pq6Var;
        this.d = new cvg(new qs7(wziVar, (byte) 20));
    }

    @Override // defpackage.and
    public final Bundle a() {
        Bundle bundleV = jn4.v((k3b[]) Arrays.copyOf(new k3b[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleV.putAll(bundle);
        }
        for (Map.Entry entry : ((ymd) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((iw2) ((tmd) entry.getValue()).b.x).a();
            if (!bundleA.isEmpty()) {
                str.getClass();
                bundleV.putBundle(str, bundleA);
            }
        }
        this.b = false;
        return bundleV;
    }

    public final void b() {
        if (this.b) {
            return;
        }
        Bundle bundleO = this.a.o("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundleV = jn4.v((k3b[]) Arrays.copyOf(new k3b[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleV.putAll(bundle);
        }
        if (bundleO != null) {
            bundleV.putAll(bundleO);
        }
        this.c = bundleV;
        this.b = true;
    }
}
