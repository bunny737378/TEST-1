package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: loaded from: classes.dex */
public final class ut extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ o1d a;
    public final /* synthetic */ vsb b;

    public ut(pe8 pe8Var, o1d o1dVar, vsb vsbVar) {
        this.a = o1dVar;
        this.b = vsbVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        network.getClass();
        networkCapabilities.getClass();
        boolean z = networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
        vsb vsbVar = this.b;
        o1d o1dVar = this.a;
        if (z) {
            o1dVar.q = network;
            vsbVar.j(Boolean.TRUE);
        } else if (network.equals(o1dVar.q)) {
            o1dVar.q = null;
            vsbVar.j(Boolean.FALSE);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        network.getClass();
        o1d o1dVar = this.a;
        if (network.equals(o1dVar.q)) {
            o1dVar.q = null;
            this.b.j(Boolean.FALSE);
        }
    }
}
