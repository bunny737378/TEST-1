package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class sp6 extends IOException implements ta3 {
    public final String q;
    public final Long t;

    public sp6(String str, Long l, Throwable th) {
        str.getClass();
        StringBuilder sb = new StringBuilder("Request timeout has expired [url=");
        sb.append(str);
        sb.append(", request_timeout=");
        sb.append(l == null ? "unknown" : l);
        sb.append(" ms]");
        super(sb.toString(), th);
        this.q = str;
        this.t = l;
    }

    @Override // defpackage.ta3
    public final Throwable a() {
        return new sp6(this.q, this.t, getCause());
    }
}
