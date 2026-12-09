package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class yzi implements wzi, q76, cnd {
    public final /* synthetic */ pq6 q;
    public final /* synthetic */ uzi t;
    public final /* synthetic */ ss7 u;
    public final /* synthetic */ szi v;
    public final /* synthetic */ vg3 w;
    public final /* synthetic */ Bundle x;

    public yzi(pq6 pq6Var, uzi uziVar, ss7 ss7Var, szi sziVar, vg3 vg3Var, Bundle bundle) {
        this.q = pq6Var;
        this.t = uziVar;
        this.u = ss7Var;
        this.v = sziVar;
        this.w = vg3Var;
        this.x = bundle;
        if (pq6Var.z("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            bn1.A(this);
        }
    }

    @Override // defpackage.q76
    public final szi a() {
        return this.v;
    }

    @Override // defpackage.q76
    public final x2a c() {
        x2a x2aVar = new x2a(this.w);
        bg2 bg2Var = bn1.g;
        Bundle bundleV = jn4.v((k3b[]) Arrays.copyOf(new k3b[0], 0));
        LinkedHashMap linkedHashMap = x2aVar.a;
        Bundle bundle = (Bundle) linkedHashMap.get(bg2Var);
        if (bundle != null) {
            bundleV.putAll(bundle);
        }
        Bundle bundle2 = this.x;
        bundle2.getClass();
        bundleV.putAll(bundle2);
        linkedHashMap.put(bg2Var, bundleV);
        linkedHashMap.put(bn1.e, this);
        linkedHashMap.put(bn1.f, this);
        return x2aVar;
    }

    @Override // defpackage.wzi
    public final uzi e() {
        return this.t;
    }

    @Override // defpackage.cnd
    public final pq6 f() {
        return this.q;
    }

    @Override // defpackage.ns7
    public final ss7 h() {
        return this.u;
    }
}
