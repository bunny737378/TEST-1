package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class mq4 extends t {
    public final String v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq4(String str) {
        super("/v1/config/%s", "remote_config", null);
        str.getClass();
        this.v = str;
    }

    @Override // defpackage.t
    public final boolean d() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mq4) && e77.i(this.v, ((mq4) obj).v);
    }

    @Override // defpackage.t
    public final String f(boolean z) {
        return String.format((String) this.q, Arrays.copyOf(new Object[]{Uri.encode(this.v)}, 1));
    }

    public final int hashCode() {
        return this.v.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("GetRemoteConfig(domain="), this.v, ')');
    }
}
