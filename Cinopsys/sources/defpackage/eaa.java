package defpackage;

import android.net.NetworkRequest;

/* JADX INFO: loaded from: classes.dex */
public final class eaa {
    public static final String b = df8.g("NetworkRequestCompat");
    public final NetworkRequest a;

    public eaa(NetworkRequest networkRequest) {
        this.a = networkRequest;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof eaa) && e77.i(this.a, ((eaa) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        NetworkRequest networkRequest = this.a;
        if (networkRequest == null) {
            return 0;
        }
        return networkRequest.hashCode();
    }

    public final String toString() {
        return "NetworkRequestCompat(wrapped=" + this.a + ")";
    }
}
