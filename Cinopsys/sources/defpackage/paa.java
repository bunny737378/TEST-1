package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: loaded from: classes2.dex */
public final class paa extends u53 {
    public final ConnectivityManager f;
    public final Object g;
    public volatile boolean h;
    public final j07 i;

    public paa(Context context, pck pckVar) {
        super(context, pckVar);
        Object systemService = this.b.getSystemService("connectivity");
        systemService.getClass();
        this.f = (ConnectivityManager) systemService;
        this.g = new Object();
        this.i = new j07(this);
    }

    @Override // defpackage.u53
    public final Object a() {
        return oaa.b(this.f, this.h);
    }

    @Override // defpackage.u53
    public final void c() {
        try {
            df8.e().a(oaa.a, "Registering network callback");
            ConnectivityManager connectivityManager = this.f;
            j07 j07Var = this.i;
            connectivityManager.getClass();
            j07Var.getClass();
            connectivityManager.registerDefaultNetworkCallback(j07Var);
        } catch (IllegalArgumentException e) {
            df8.e().d(oaa.a, "Received exception while registering network callback", e);
        } catch (SecurityException e2) {
            df8.e().d(oaa.a, "Received exception while registering network callback", e2);
        }
    }

    @Override // defpackage.u53
    public final void d() {
        try {
            df8.e().a(oaa.a, "Unregistering network callback");
            this.f.unregisterNetworkCallback(this.i);
        } catch (IllegalArgumentException e) {
            df8.e().d(oaa.a, "Received exception while unregistering network callback", e);
        } catch (SecurityException e2) {
            df8.e().d(oaa.a, "Received exception while unregistering network callback", e2);
        }
    }
}
