package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class xzi implements wzi, q76 {
    public final /* synthetic */ uzi q;
    public final /* synthetic */ szi t;
    public final /* synthetic */ vg3 u;
    public final /* synthetic */ Bundle v;

    public xzi(uzi uziVar, szi sziVar, vg3 vg3Var, Bundle bundle) {
        this.q = uziVar;
        this.t = sziVar;
        this.u = vg3Var;
        this.v = bundle;
    }

    @Override // defpackage.q76
    public final szi a() {
        return this.t;
    }

    @Override // defpackage.q76
    public final x2a c() {
        x2a x2aVar = new x2a(this.u);
        bg2 bg2Var = bn1.g;
        Bundle bundleV = jn4.v((k3b[]) Arrays.copyOf(new k3b[0], 0));
        LinkedHashMap linkedHashMap = x2aVar.a;
        Bundle bundle = (Bundle) linkedHashMap.get(bg2Var);
        if (bundle != null) {
            bundleV.putAll(bundle);
        }
        Bundle bundle2 = this.v;
        bundle2.getClass();
        bundleV.putAll(bundle2);
        linkedHashMap.put(bg2Var, bundleV);
        linkedHashMap.put(bn1.f, this);
        return x2aVar;
    }

    @Override // defpackage.wzi
    public final uzi e() {
        return this.q;
    }
}
