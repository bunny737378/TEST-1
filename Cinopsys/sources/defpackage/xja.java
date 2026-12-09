package defpackage;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class xja extends ProxySelector {
    public static final xja a = new xja();

    @Override // java.net.ProxySelector
    public final List select(URI uri) {
        if (uri != null) {
            return bn1.N(Proxy.NO_PROXY);
        }
        ds.i("uri must not be null");
        return null;
    }

    @Override // java.net.ProxySelector
    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }
}
