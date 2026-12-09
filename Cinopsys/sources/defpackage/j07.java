package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: loaded from: classes2.dex */
public final class j07 extends ConnectivityManager.NetworkCallback {
    public static final /* synthetic */ int c = 0;
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public j07(paa paaVar) {
        this.b = paaVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network network, boolean z) {
        switch (this.a) {
            case 1:
                network.getClass();
                if (network.equals(((paa) this.b).f.getActiveNetwork())) {
                    df8.e().a(oaa.a, "Network blocked status changed: " + z);
                    paa paaVar = (paa) this.b;
                    Object objA = paaVar.e;
                    if (objA == null) {
                        objA = paaVar.a();
                    }
                    naa naaVar = (naa) objA;
                    paa paaVar2 = (paa) this.b;
                    synchronized (paaVar2.g) {
                        if (paaVar2.h == z) {
                            return;
                        }
                        paaVar2.h = z;
                        ((paa) this.b).b(new naa(naaVar.a, naaVar.b, naaVar.c, naaVar.d, z));
                        return;
                    }
                }
                return;
            default:
                super.onBlockedStatusChanged(network, z);
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        byte b = this.a;
        network.getClass();
        networkCapabilities.getClass();
        switch (b) {
            case 0:
                df8.e().a(tbk.a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
                ((ju0) this.b).j(k63.a);
                break;
            default:
                df8.e().a(oaa.a, "Network capabilities changed: " + networkCapabilities);
                paa paaVar = (paa) this.b;
                paaVar.b(oaa.b(paaVar.f, paaVar.h));
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        byte b = this.a;
        Object obj = this.b;
        network.getClass();
        switch (b) {
            case 0:
                df8.e().a(tbk.a, "NetworkRequestConstraintController onLost callback");
                ((ju0) obj).j(new l63(7));
                break;
            default:
                df8.e().a(oaa.a, "Network connection lost");
                ((paa) obj).b(new naa(false, false, false, false, false));
                break;
        }
    }

    public j07(ju0 ju0Var) {
        this.b = ju0Var;
    }
}
