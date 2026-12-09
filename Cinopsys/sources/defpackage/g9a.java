package defpackage;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class g9a extends yq6 {
    public static final String[] c;
    public final vjk b;

    static {
        String[] strArr = {"DELETE", "GET", "HEAD", "OPTIONS", "POST", "PUT", "TRACE"};
        c = strArr;
        Arrays.sort(strArr);
    }

    public g9a() {
        this.b = System.getProperty("com.google.api.client.should_use_proxy") != null ? new vjk(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(System.getProperty("https.proxyHost"), Integer.parseInt(System.getProperty("https.proxyPort"))))) : new vjk((Object) null);
    }
}
