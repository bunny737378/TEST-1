package defpackage;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public class h60 extends Exception {
    public final Status q;

    public h60(Status status) {
        int i = status.q;
        String str = status.t;
        str = str == null ? "" : str;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 2 + String.valueOf(str).length());
        sb.append(i);
        sb.append(": ");
        sb.append(str);
        super(sb.toString());
        this.q = status;
    }
}
